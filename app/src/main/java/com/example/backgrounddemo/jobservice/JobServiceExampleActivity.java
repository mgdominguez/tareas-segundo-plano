package com.example.backgrounddemo.jobservice;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.backgrounddemo.R;

/**
 * Esta actividad demuestra cómo programar un trabajo en segundo plano utilizando JobScheduler.
 * JobScheduler es una API de Android para programar trabajos en segundo plano que se ejecutan
 * cuando se cumplen ciertas condiciones (por ejemplo, el dispositivo se está cargando o está conectado a una red Wi-Fi).
 */
public class JobServiceExampleActivity extends AppCompatActivity {
    private static final String TAG = "JobServiceExample";
    private static final int JOB_ID = 456;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jobservice_example);
    }

    /**
     * Este método se invoca cuando el usuario presiona el botón "Schedule Job".
     * @param v La vista que fue presionada (el botón).
     */
    public void onScheduleJob(View v) {
        // Se crea un ComponentName que apunta a la clase MyJobService.
        // MyJobService contiene la lógica del trabajo que se debe realizar.
        ComponentName serviceComponent = new ComponentName(this, MyJobService.class);
        
        // Se crea un JobInfo.Builder para construir un objeto JobInfo.
        // El JobInfo especifica las condiciones y los parámetros para el trabajo.
        JobInfo.Builder builder = new JobInfo.Builder(JOB_ID, serviceComponent);
        
        // setMinimumLatency() especifica un retardo mínimo antes de que se pueda ejecutar el trabajo.
        // En este caso, el trabajo se ejecutará como muy pronto en 5 segundos.
        builder.setMinimumLatency(5 * 1000);
        
        // setOverrideDeadline() especifica una fecha límite máxima para la ejecución del trabajo.
        // El trabajo se ejecutará antes de que hayan transcurrido 10 segundos, incluso si no se cumplen otras condiciones.
        builder.setOverrideDeadline(10 * 1000);
        
        // Se obtiene una instancia de JobScheduler y se programa el trabajo.
        JobScheduler jobScheduler = (JobScheduler) getSystemService(JOB_SCHEDULER_SERVICE);
        jobScheduler.schedule(builder.build());
        
        // Se registra un mensaje en Logcat para indicar que el trabajo ha sido programado.
        Log.i(TAG, "Job scheduled from UI");
    }
}
