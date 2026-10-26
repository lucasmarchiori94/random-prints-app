package br.com.randomprints.financas;

import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(FinNativePlugin.class);
        super.onCreate(savedInstanceState);
        // O botão Voltar do Android é tratado pelo app (fecha a janela aberta, volta ao início etc.)
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (bridge != null) bridge.triggerDocumentJSEvent("finback");
                else moveTaskToBack(true);
            }
        });
    }
}
