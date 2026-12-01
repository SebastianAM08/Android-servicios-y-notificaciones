package com.example.android8

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.os.Build
import android.os.Bundle
import android.text.InputType
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.example.android8.databinding.ActivityDetalleBinding
import com.example.android8.databinding.ActivityServicioControlBinding

private const val CHANNEL_ID = "canal_android8"

private fun crearCanalNotificacion(context: Context) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Notificaciones Android 8",
            NotificationManager.IMPORTANCE_DEFAULT
        )
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.createNotificationChannel(channel)
    }
}

// ================= EJERCICIO 1 =================
class Ej1Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityServicioControlBinding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 1: ServicioContador"

        binding.tvDescripcion.text = "Inicia ServicioContador para contar del 1 al 10 en Logcat (tag: ServicioContador)."
        binding.btnIniciar.text = "Iniciar ServicioContador"
        binding.btnDetener.visibility = View.VISIBLE
        binding.btnDetener.text = "Detener ServicioContador"

        binding.btnIniciar.setOnClickListener {
            startService(Intent(this, ServicioContador::class.java))
            binding.tvEstado.text = "ServicioContador iniciado. Revisa Logcat."
        }
        binding.btnDetener.setOnClickListener {
            stopService(Intent(this, ServicioContador::class.java))
            binding.tvEstado.text = "ServicioContador detenido."
        }
    }
}

// ================= EJERCICIO 2 =================
class Ej2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityServicioControlBinding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 2: Factorial en Servicio"

        binding.tvDescripcion.text = "Envía un entero a ServicioOperacion para calcular su factorial en Logcat."
        binding.etNumero.visibility = View.VISIBLE
        binding.etNumero.inputType = InputType.TYPE_CLASS_NUMBER
        binding.etNumero.setText("5")
        binding.btnIniciar.text = "Calcular Factorial"

        binding.btnIniciar.setOnClickListener {
            val n = binding.etNumero.text.toString().toIntOrNull() ?: 5
            val intent = Intent(this, ServicioOperacion::class.java).apply {
                putExtra("modo", "factorial")
                putExtra("numero", n)
            }
            startService(intent)
            binding.tvEstado.text = "Enviado número=$n a ServicioOperacion. Revisa Logcat."
        }
    }
}

// ================= EJERCICIO 3 =================
class Ej3Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityServicioControlBinding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 3: ServicioDescarga"

        binding.tvDescripcion.text = "Simula descarga de 10 archivos (1 cada segundo) registrando el avance en Logcat."
        binding.btnIniciar.text = "Iniciar ServicioDescarga"
        binding.btnDetener.visibility = View.VISIBLE
        binding.btnDetener.text = "Detener descarga"

        binding.btnIniciar.setOnClickListener {
            startService(Intent(this, ServicioDescarga::class.java))
            binding.tvEstado.text = "Descarga iniciada. Revisa Logcat (tag: ServicioDescarga)."
        }
        binding.btnDetener.setOnClickListener {
            stopService(Intent(this, ServicioDescarga::class.java))
            binding.tvEstado.text = "ServicioDescarga detenido."
        }
    }
}

// ================= EJERCICIO 4 =================
class Ej4Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityServicioControlBinding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 4: Cuadrado en Servicio"

        binding.tvDescripcion.text = "Ingresa un número decimal (Double) para calcular su cuadrado en ServicioOperacion."
        binding.etNumero.visibility = View.VISIBLE
        binding.etNumero.inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        binding.etNumero.setText("4.5")
        binding.btnIniciar.text = "Calcular Cuadrado"

        binding.btnIniciar.setOnClickListener {
            val valor = binding.etNumero.text.toString().toDoubleOrNull() ?: 0.0
            val intent = Intent(this, ServicioOperacion::class.java).apply {
                putExtra("modo", "cuadrado")
                putExtra("numero", valor)
            }
            startService(intent)
            binding.tvEstado.text = "Enviado numero=$valor (Double) a ServicioOperacion. Revisa Logcat."
        }
    }
}

// ================= EJERCICIO 5 =================
class Ej5Activity : AppCompatActivity() {
    private val permisoLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) mostrarNotificacionConAcciones()
        else Toast.makeText(this, "Permiso de notificaciones denegado", Toast.LENGTH_SHORT).show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityServicioControlBinding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 5: Notificación con Acciones"
        crearCanalNotificacion(this)

        binding.tvDescripcion.text = "Envía una notificación con 2 botones de acción: 'Ver detalles' y 'Cancelar'."
        binding.btnIniciar.text = "Enviar notificación con acciones"
        binding.btnIniciar.setOnClickListener {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
            ) {
                permisoLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            } else {
                mostrarNotificacionConAcciones()
            }
        }
    }

    private fun mostrarNotificacionConAcciones() {
        val notifId = 1001
        val detalleIntent = Intent(this, DetalleActivity::class.java)
        val detallePending = PendingIntent.getActivity(
            this, 0, detalleIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val cancelarIntent = Intent(this, CancelarNotificacionReceiver::class.java).apply {
            putExtra("notif_id", notifId)
        }
        val cancelarPending = PendingIntent.getBroadcast(
            this, 1, cancelarIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notif = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notificacion)
            .setContentTitle("Aviso importante")
            .setContentText("Despliega para ver las acciones disponibles.")
            .addAction(R.drawable.ic_notificacion, "Ver detalles", detallePending)
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, "Cancelar", cancelarPending)
            .setAutoCancel(true)
            .build()

        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(notifId, notif)
    }
}

class DetalleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(ActivityDetalleBinding.inflate(layoutInflater).root)
        title = "Detalle de Notificación"
    }
}

// ================= EJERCICIO 6 =================
class Ej6Activity : AppCompatActivity() {
    private val permisoLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) mostrarBigPicture()
        else Toast.makeText(this, "Permiso de notificaciones denegado", Toast.LENGTH_SHORT).show()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityServicioControlBinding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 6: BigPictureStyle"
        crearCanalNotificacion(this)

        binding.tvDescripcion.text = "Muestra una notificación con imagen expandida usando NotificationCompat.BigPictureStyle()."
        binding.btnIniciar.text = "Enviar notificación con imagen"
        binding.btnIniciar.setOnClickListener {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
            ) {
                permisoLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            } else {
                mostrarBigPicture()
            }
        }
    }

    private fun mostrarBigPicture() {
        val bitmap = Bitmap.createBitmap(600, 300, Bitmap.Config.ARGB_8888)
        val canvas = Canvas(bitmap)
        canvas.drawColor(Color.parseColor("#1976D2"))
        val paint = Paint().apply {
            color = Color.WHITE
            textSize = 48f
            isAntiAlias = true
            textAlign = Paint.Align.CENTER
        }
        canvas.drawText("Android 8 - BigPictureStyle", 300f, 165f, paint)

        val notif = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notificacion)
            .setContentTitle("Imagen destacada")
            .setContentText("Expande esta notificación para ver la imagen grande.")
            .setLargeIcon(bitmap)
            .setStyle(NotificationCompat.BigPictureStyle().bigPicture(bitmap))
            .setAutoCancel(true)
            .build()

        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.notify(1002, notif)
    }
}

// ================= EJERCICIO 7 =================
class Ej7Activity : AppCompatActivity() {
    private val receptorCargador = ReceptorCargador()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityServicioControlBinding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 7: ReceptorCargador"

        binding.tvDescripcion.text = "ReceptorCargador está registrado dinámicamente.\nConecta o desconecta el cargador (o cambia el estado de batería en el emulador) para ver el Toast."
        binding.btnIniciar.visibility = View.GONE
        binding.tvEstado.text = "Escuchando ACTION_POWER_CONNECTED y ACTION_POWER_DISCONNECTED..."
    }

    override fun onResume() {
        super.onResume()
        val filter = IntentFilter().apply {
            addAction(Intent.ACTION_POWER_CONNECTED)
            addAction(Intent.ACTION_POWER_DISCONNECTED)
        }
        registerReceiver(receptorCargador, filter)
    }

    override fun onPause() {
        super.onPause()
        unregisterReceiver(receptorCargador)
    }
}

// ================= EJERCICIO 8 =================
class Ej8Activity : AppCompatActivity() {
    private val receptorModoAvion = ReceptorModoAvion()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityServicioControlBinding.inflate(layoutInflater)
        setContentView(binding.root)
        title = "Ej 8: ReceptorModoAvion"

        binding.tvDescripcion.text = "ReceptorModoAvion está registrado dinámicamente.\nActiva o desactiva el Modo Avión del dispositivo/emulador para ver el Toast."
        binding.btnIniciar.visibility = View.GONE
        binding.tvEstado.text = "Escuchando ACTION_AIRPLANE_MODE_CHANGED..."
    }

    override fun onResume() {
        super.onResume()
        registerReceiver(receptorModoAvion, IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED))
    }

    override fun onPause() {
        super.onPause()
        unregisterReceiver(receptorModoAvion)
    }
}
