package com.example.backgrounddemo;

import android.content.Intent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import com.example.backgrounddemo.service.MyService;
import com.example.backgrounddemo.jobservice.MyJobService;
import com.example.backgrounddemo.workmanager.MyWorker;

/**
 * La actividad principal que sirve como punto de entrada a las diferentes demostraciones de tareas en segundo plano.
 * Cada botón en el diseño de esta actividad inicia un ejemplo diferente.
 */
public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    private static final int JOB_ID = 123;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /**
     * Inicia el MyService cuando se hace clic en el botón correspondiente.
     * @param v La vista en la que se hizo clic.
     */
    public void startServiceExample(View v) {
        Intent i = new Intent(this, MyService.class);
        startService(i);
        Log.i(TAG, "Requested startService");
    }

    /**
     * Detiene el MyService cuando se hace clic en el botón correspondiente.
     * @param v La vista en la que se hizo clic.
     */
    public void stopServiceExample(View v) {
        Intent i = new Intent(this, MyService.class);
        stopService(i);
        Log.i(TAG, "Requested stopService");
    }

    /**
     * Programa un JobService para que se ejecute en segundo plano.
     * @param v La vista en la que se hizo clic.
     */
    public void scheduleJobExample(View v) {
        ComponentName serviceComponent = new ComponentName(this, MyJobService.class);
        JobInfo.Builder builder = new JobInfo.Builder(JOB_ID, serviceComponent);
        // Espera al menos 5 segundos antes de ejecutar
        builder.setMinimumLatency(5 * 1000);
        // Se ejecuta antes de que hayan transcurrido 10 segundos
        builder.setOverrideDeadline(10 * 1000);
        JobScheduler jobScheduler = (JobScheduler) getSystemService(JOB_SCHEDULER_SERVICE);
        jobScheduler.schedule(builder.build());
        Log.i(TAG, "Job scheduled");
    }

    /**
     * Pone en cola un WorkRequest para que lo ejecute WorkManager.
     * @param v La vista en la que se hizo clic.
     */
    public void enqueueWorkExample(View v) {
        OneTimeWorkRequest work = new OneTimeWorkRequest.Builder(MyWorker.class).build();
        WorkManager.getInstance(this).enqueue(work);
        Log.i(TAG, "Work enqueued");
    }

    /**
     * Abre la actividad de ejemplo de Handler.
     * @param v La vista en la que se hizo clic.
     */
    public void openHandlerExample(View v) {
        startActivity(new Intent(this, com.example.backgrounddemo.handler.HandlerExampleActivity.class));
    }

    /**
     * Abre la actividad de ejemplo de Timer.
     * @param v La vista en la que se hizo clic.
     */
    public void openTimerExample(View v) {
        startActivity(new Intent(this, com.example.backgrounddemo.timer.TimerExampleActivity.class));
    }
}
