package com.example.tp1_pdm_tobaresblas;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

public class CambioModoAvionReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        boolean modoAvionActivado = intent.getBooleanExtra("state", false);

        if(modoAvionActivado){
            Toast.makeText(context,"MODO AVIÓN ACTIVADO", Toast.LENGTH_SHORT).show();

            Intent intentLlamada = new Intent(Intent.ACTION_DIAL);

            intentLlamada.setData(Uri.parse("tel:2664553747"));
            intentLlamada.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

            context.startActivity(intentLlamada);

        } else{
            Toast.makeText(context,"MODO AVIÓN DESACTIVADO", Toast.LENGTH_SHORT).show();
        }
    }
}