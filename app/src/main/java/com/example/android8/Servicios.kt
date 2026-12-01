package com.example.android8

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

// ================= EJERCICIO 1: ServicioContador =================
class ServicioContador : Service() {

    @Volatile
    private var ejecutando = false
    private var hilo: Thread? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        ejecutando = true
        hilo = Thread {
            for (i in 1..10) {
                if (!ejecutando) break
                Log.d("ServicioContador", "Valor: $i")
                try {
                    Thread.sleep(1000)
                } catch (_: InterruptedException) {
                    break
                }
            }
            stopSelf(startId)
        }
        hilo?.start()
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        ejecutando = false
        hilo?.interrupt()
        Log.d("ServicioContador", "Servicio detenido en onDestroy()")
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}

// ================= EJERCICIOS 2 y 4: ServicioOperacion =================
class ServicioOperacion : Service() {

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val modo = intent?.getStringExtra("modo") ?: "factorial"
        Thread {
            if (modo == "cuadrado") {
                val numero = intent?.getDoubleExtra("numero", 0.0) ?: 0.0
                val cuadrado = numero * numero
                Log.d("ServicioOperacion", "Cuadrado de $numero = $cuadrado")
            } else {
                val numero = intent?.getIntExtra("numero", 0) ?: 0
                var factorial = 1L
                for (i in 1..numero.coerceAtMost(20)) {
                    factorial *= i
                }
                Log.d("ServicioOperacion", "Factorial de $numero = $factorial")
            }
            stopSelf(startId)
        }.start()
        return START_NOT_STICKY
    }

    override fun onBind(intent: Intent?): IBinder? = null
}

// ================= EJERCICIO 3: ServicioDescarga =================
class ServicioDescarga : Service() {

    @Volatile
    private var activo = false

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        activo = true
        Thread {
            for (i in 1..10) {
                if (!activo) break
                try {
                    Thread.sleep(1000)
                } catch (_: InterruptedException) {
                    break
                }
                Log.d("ServicioDescarga", "Archivo descargado: $i de 10")
            }
            if (activo) {
                Log.d("ServicioDescarga", "Descarga completada")
            }
            stopSelf(startId)
        }.start()
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        activo = false
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
