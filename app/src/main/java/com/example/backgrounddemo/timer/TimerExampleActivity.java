package com.example.backgrounddemo.timer;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.backgrounddemo.R;

import java.util.Timer;
import java.util.TimerTask;

/**
 * Esta actividad demuestra el uso de un Timer y TimerTask para realizar tareas repetitivas en un hilo separado.
 * A diferencia de un Handler que se ejecuta en el hilo de la interfaz de usuario, un Timer se ejecuta en su propio hilo en segundo plano.
 * Esto significa que no se puede actualizar directamente la interfaz de usuario desde un TimerTask.
 */
public class TimerExampleActivity extends AppCompatActivity {
    private static final String TAG = "TimerExample";
    // Un Timer es una utilidad que puede programar tareas para su ejecución en un hilo en segundo plano.
    private Timer timer;
    // Un contador para realizar un seguimiento de los segundos transcurridos.
    private int seconds = 0;
    // El TextView que se usará para mostrar el contador de tiempo.
    private TextView tvTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timer_example);
        tvTimer = findViewById(R.id.tvTimerCount);
        // Se crea una nueva instancia de Timer.
        timer = new Timer();
    }

    /**
     * Este método se invoca cuando el usuario presiona el botón "Iniciar temporizador".
     * @param v La vista que fue presionada (el botón).
     */
    public void onStartTimer(View v) {
        // scheduleAtFixedRate() programa una tarea para que se ejecute repetidamente a una velocidad fija.
        // El primer argumento es la TimerTask que se ejecutará.
        // El segundo argumento (0) es el retardo en milisegundos antes de que comience la primera ejecución.
        // El tercer argumento (1000) es el tiempo en milisegundos entre ejecuciones sucesivas.
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                // Incrementa el contador de segundos.
                seconds++;
                // Registra el tick del temporizador en Logcat.
                Log.i(TAG, "Timer tick: " + System.currentTimeMillis() + " sec=" + seconds);
                // Dado que este código se está ejecutando en un hilo en segundo plano, no podemos actualizar
                // la interfaz de usuario directamente. runOnUiThread() se utiliza para publicar una acción en el hilo
                // de la interfaz de usuario para actualizar de forma segura el TextView.
                runOnUiThread(() -> tvTimer.setText("Tiempo: " + seconds));
            }
        }, 0, 1000);
    }

    /**
     * Este método se invoca cuando el usuario presiona el botón "Detener temporizador".
     * @param v La vista que fue presionada (el botón).
     */
    public void onStopTimer(View v) {
        // cancel() termina el temporizador y descarta cualquier tarea programada.
        timer.cancel();
        // Se crea un nuevo temporizador para que se pueda volver a iniciar.
        timer = new Timer();
    }
}
