package com.example.backgrounddemo.workmanager;

import android.os.Bundle;
import android.util.Log;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;

import com.example.backgrounddemo.R;

/**
 * Esta actividad demuestra cómo iniciar un trabajo en segundo plano utilizando WorkManager.
 * WorkManager es una biblioteca de Android para administrar trabajos en segundo plano que se pueden aplazar.
 * Es la solución recomendada para trabajos que deben completarse, incluso si la aplicación se cierra o el dispositivo se reinicia.
 */
public class WorkManagerExampleActivity extends AppCompatActivity {
    private static final String TAG = "WorkManagerExample";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workmanager_example);
    }

    /**
     * Este método se invoca cuando el usuario presiona el botón "Run Work".
     * @param v La vista que fue presionada (el botón).
     */
    public void onRunWork(View v) {
        // Se crea una solicitud de trabajo única (OneTimeWorkRequest) para la clase MyWorker.
        // MyWorker contiene la lógica del trabajo que se debe realizar en segundo plano.
        OneTimeWorkRequest work = new OneTimeWorkRequest.Builder(MyWorker.class).build();
        
        // Se obtiene una instancia de WorkManager y se pone en cola la solicitud de trabajo.
        // WorkManager se encargará de ejecutar el trabajo de manera óptima según las restricciones del dispositivo y la aplicación.
        WorkManager.getInstance(this).enqueue(work);
        
        // Se registra un mensaje en Logcat para indicar que el trabajo ha sido puesto en cola.
        Log.i(TAG, "Work enqueued from UI");
    }
}
