package com.example.android8

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

// ================= EJERCICIO 5: CancelarNotificacionReceiver =================
class CancelarNotificacionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val notifId = intent.getIntExtra("notif_id", 1001)
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.cancel(notifId)
        Toast.makeText(context, "Notificación cancelada", Toast.LENGTH_SHORT).show()
    }
}

// ================= EJERCICIO 7: ReceptorCargador =================
class ReceptorCargador : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            Intent.ACTION_POWER_CONNECTED ->
                Toast.makeText(context, "Cargador conectado", Toast.LENGTH_SHORT).show()
            Intent.ACTION_POWER_DISCONNECTED ->
                Toast.makeText(context, "Cargador desconectado", Toast.LENGTH_SHORT).show()
        }
    }
}

// ================= EJERCICIO 8: ReceptorModoAvion =================
class ReceptorModoAvion : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action == Intent.ACTION_AIRPLANE_MODE_CHANGED) {
            val activado = intent.getBooleanExtra("state", false)
            val msg = if (activado) "Modo avión activado" else "Modo avión desactivado"
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
        }
    }
}
