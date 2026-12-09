package br.com.randomprints.gestao2;

import android.content.ActivityNotFoundException;
import android.content.ContentValues;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;

import androidx.core.content.FileProvider;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/** Funções nativas do app Random Prints: salvar arquivos e enviar pelo WhatsApp. */
@CapacitorPlugin(name = "RPNative")
public class RPNativePlugin extends Plugin {

    private static final String FOLDER = "Random Prints";

    private File writeCache(String b64, String name) throws IOException {
        File dir = new File(getContext().getCacheDir(), "share");
        if (!dir.exists() && !dir.mkdirs()) throw new IOException("cache");
        File f = new File(dir, name);
        try (FileOutputStream o = new FileOutputStream(f)) {
            o.write(Base64.decode(b64, Base64.DEFAULT));
        }
        return f;
    }

    private Uri uriFor(File f) {
        return FileProvider.getUriForFile(getContext(), getContext().getPackageName() + ".fileprovider", f);
    }

    /** Salva em Downloads/Random Prints. */
    @PluginMethod
    public void saveFile(PluginCall call) {
        String b64 = call.getString("data");
        String name = call.getString("filename", "arquivo");
        String mime = call.getString("mime", "application/octet-stream");
        if (b64 == null) { call.reject("Sem dados"); return; }
        try {
            byte[] bytes = Base64.decode(b64, Base64.DEFAULT);
            if (Build.VERSION.SDK_INT >= 29) {
                ContentValues v = new ContentValues();
                v.put(MediaStore.MediaColumns.DISPLAY_NAME, name);
                v.put(MediaStore.MediaColumns.MIME_TYPE, mime);
                v.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/" + FOLDER);
                Uri u = getContext().getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, v);
                if (u == null) throw new IOException("Não foi possível criar o arquivo");
                try (OutputStream o = getContext().getContentResolver().openOutputStream(u)) {
                    if (o == null) throw new IOException("Sem acesso ao arquivo");
                    o.write(bytes);
                }
            } else {
                File dir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), FOLDER);
                if (!dir.exists()) dir.mkdirs();
                try (FileOutputStream o = new FileOutputStream(new File(dir, name))) { o.write(bytes); }
            }
            JSObject r = new JSObject();
            r.put("path", "Downloads/" + FOLDER + "/" + name);
            call.resolve(r);
        } catch (Exception e) {
            call.reject("Falha ao salvar: " + e.getMessage());
        }
    }

    /** Abre o menu de compartilhar do Android com um arquivo. */
    @PluginMethod
    public void shareFile(PluginCall call) {
        String b64 = call.getString("data");
        String name = call.getString("filename", "arquivo");
        String mime = call.getString("mime", "application/octet-stream");
        String text = call.getString("text", "");
        try {
            Uri u = uriFor(writeCache(b64, name));
            Intent i = new Intent(Intent.ACTION_SEND);
            i.setType(mime);
            i.putExtra(Intent.EXTRA_STREAM, u);
            if (!text.isEmpty()) i.putExtra(Intent.EXTRA_TEXT, text);
            i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            getActivity().startActivity(Intent.createChooser(i, "Compartilhar"));
            call.resolve();
        } catch (Exception e) {
            call.reject("Falha ao compartilhar: " + e.getMessage());
        }
    }

    private boolean installed(String pkg) {
        try { getContext().getPackageManager().getPackageInfo(pkg, 0); return true; }
        catch (PackageManager.NameNotFoundException e) { return false; }
    }

    /** Quais WhatsApp estão instalados. */
    @PluginMethod
    public void listWhatsApp(PluginCall call) {
        JSObject r = new JSObject();
        r.put("business", installed("com.whatsapp.w4b"));
        r.put("normal", installed("com.whatsapp"));
        call.resolve(r);
    }

    /** Envia a imagem + texto direto para a conversa do número no WhatsApp escolhido. */
    @PluginMethod
    public void shareWhatsApp(PluginCall call) {
        String b64 = call.getString("data");
        String name = call.getString("filename", "orcamento.png");
        String text = call.getString("text", "");
        String phone = call.getString("phone", "");
        String app = call.getString("app", "auto");
        try {
            Uri u = uriFor(writeCache(b64, name));
            String[] pkgs;
            if ("chooser".equals(app)) pkgs = new String[]{};
            else if ("com.whatsapp".equals(app)) pkgs = new String[]{"com.whatsapp", "com.whatsapp.w4b"};
            else pkgs = new String[]{"com.whatsapp.w4b", "com.whatsapp"};
            for (String pkg : pkgs) {
                Intent i = new Intent(Intent.ACTION_SEND);
                i.setType("image/png");
                i.putExtra(Intent.EXTRA_STREAM, u);
                i.putExtra(Intent.EXTRA_TEXT, text);
                if (phone != null && !phone.isEmpty()) i.putExtra("jid", phone + "@s.whatsapp.net");
                i.setPackage(pkg);
                i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                if (!installed(pkg)) continue;
                try {
                    getActivity().startActivity(i);
                    JSObject r = new JSObject();
                    r.put("app", pkg);
                    call.resolve(r);
                    return;
                } catch (ActivityNotFoundException ignored) { }
            }
            Intent i = new Intent(Intent.ACTION_SEND);
            i.setType("image/png");
            i.putExtra(Intent.EXTRA_STREAM, u);
            i.putExtra(Intent.EXTRA_TEXT, text);
            i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            getActivity().startActivity(Intent.createChooser(i, "Enviar orçamento"));
            JSObject r = new JSObject();
            r.put("app", "chooser");
            call.resolve(r);
        } catch (Exception e) {
            call.reject("Falha ao enviar: " + e.getMessage());
        }
    }

    @PluginMethod
    public void exitApp(PluginCall call) {
        call.resolve();
        getActivity().runOnUiThread(() -> getActivity().moveTaskToBack(true));
    }
}
