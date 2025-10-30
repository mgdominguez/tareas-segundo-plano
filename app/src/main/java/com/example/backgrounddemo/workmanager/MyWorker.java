package com.example.backgrounddemo.workmanager;

import android.content.Context;
import android.util.Log;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

/**
 * Esta clase es una implementación de Worker que realiza un trabajo en segundo plano utilizando WorkManager.
 * WorkManager es la solución recomendada para el trabajo en segundo plano que se puede aplazar y que se ejecuta
 * de forma fiable incluso si la aplicación se cierra o el dispositivo se reinicia.
 */
public class MyWorker extends Worker {
    private static final String TAG = "MyWorker";

    public MyWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    /**
     * Este método se ejecuta en un hilo en segundo plano proporcionado por WorkManager.
     * Aquí es donde se debe colocar la lógica del trabajo que se va a realizar.
     * @return El resultado del trabajo: success(), failure() o retry().
     */
    @NonNull
    @Override
    public Result doWork() {
        Log.i(TAG, "Work started: " + System.currentTimeMillis());
        // Simula un trabajo de sincronización que tarda 1,5 segundos en completarse.
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            // Si se interrumpe el hilo, se considera que el trabajo ha fallado.
            return Result.failure();
        }
        Log.i(TAG, "Work finished");
        // Devuelve success() para indicar que el trabajo se completó correctamente.
        return Result.success();
    }
}
