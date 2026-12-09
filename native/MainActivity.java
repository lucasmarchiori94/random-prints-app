package br.com.randomprints.gestao2;

import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(RPNativePlugin.class);
        super.onCreate(savedInstanceState);
        // O botão Voltar do Android é tratado pelo app (fecha o orçamento aberto, volta à lista etc.)
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (bridge != null) bridge.triggerDocumentJSEvent("rpback");
                else moveTaskToBack(true);
            }
        });
    }
}
