package com.example.backgrounddemo.service;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;

public class MyService extends Service {
    private static final String TAG = "MyService";
    // Handler para programar tareas en el hilo principal
    private Handler handler;
    // Runnable que contiene el código a ejecutar
    private Runnable runnable;
    // Indicador para saber si el servicio está en ejecución
    private boolean running = false;

    @Override
    public void onCreate() {
        super.onCreate();
        // Inicializa el Handler en el hilo principal
        handler = new Handler(Looper.getMainLooper());
        // Crea un nuevo Runnable
        runnable = new Runnable() {
            @Override
            public void run() {
                // Registra un mensaje de latido
                Log.i(TAG, "MyService heartbeat: " + System.currentTimeMillis());
                // Si el servicio sigue en ejecución, vuelve a programar este runnable para que se ejecute de nuevo después de 5 segundos
                if (running) handler.postDelayed(this, 5000);
            }
        };
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        // Establece el indicador de ejecución a true
        running = true;
        // Publica el runnable para que se ejecute inmediatamente
        handler.post(runnable);
        // Registra que el servicio ha comenzado
        Log.i(TAG, "Service started");
        // Si el servicio se interrumpe, se reiniciará automáticamente
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        // Establece el indicador de ejecución a false
        running = false;
        // Elimina cualquier devolución de llamada pendiente del runnable, deteniendo el latido
        handler.removeCallbacks(runnable);
        // Registra que el servicio ha sido destruido
        Log.i(TAG, "Service destroyed");
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        // Este servicio no proporciona enlace, por lo que devuelve null
        return null;
    }
}
