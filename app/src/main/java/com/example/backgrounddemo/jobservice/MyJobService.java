package com.example.backgrounddemo.jobservice;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Log;

/**
 * Esta clase es una implementación de JobService que realiza un trabajo en segundo plano.
 * JobScheduler ejecuta este servicio cuando se cumplen las condiciones especificadas.
 */
public class MyJobService extends JobService {
    private static final String TAG = "MyJobService";

    /**
     * Se le llama cuando el sistema está listo para ejecutar el trabajo. Este método se ejecuta en el hilo principal.
     * @param params Parámetros para identificar el trabajo.
     * @return true si el trabajo se descarga en un hilo separado (lo que permite un trabajo de larga duración),
     * false si el trabajo se completa dentro de este método.
     */
    @Override
    public boolean onStartJob(JobParameters params) {
        Log.i(TAG, "Job started: " + System.currentTimeMillis());
        // El trabajo se realiza en un nuevo hilo para evitar bloquear el hilo principal.
        new Thread(() -> {
            try {
                // Simula un trabajo que tarda 2 segundos en completarse.
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                // Manejar la interrupción del hilo.
            }
            Log.i(TAG, "Job finished work.");
            // jobFinished() debe llamarse para informar al sistema que el trabajo ha finalizado.
            // El segundo parámetro indica si es necesario reprogramar el trabajo.
            jobFinished(params, false);
        }).start();
        // Devuelve true para indicar que el trabajo continúa en un hilo separado.
        return true;
    }

    /**
     * Se llama si el sistema determina que debe detener la ejecución del trabajo antes de que se complete.
     * @param params Parámetros para identificar el trabajo.
     * @return true si el trabajo debe reprogramarse para volver a intentarlo más tarde.
     */
    @Override
    public boolean onStopJob(JobParameters params) {
        Log.i(TAG, "Job stopped");
        // Devuelve true para indicar que el trabajo debe reprogramarse si se interrumpe.
        return true;
    }
}
