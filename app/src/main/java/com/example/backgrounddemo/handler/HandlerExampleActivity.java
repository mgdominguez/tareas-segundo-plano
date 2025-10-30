package com.example.backgrounddemo.handler;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.backgrounddemo.R;

/**
 * Esta actividad demuestra el uso de un Handler para realizar tareas repetitivas en el hilo principal (UI).
 * Un Handler permite enviar y procesar objetos Message y Runnable asociados con el Looper de un hilo.
 * En este ejemplo, se utiliza para actualizar un contador en la pantalla cada segundo.
 */
public class HandlerExampleActivity extends AppCompatActivity {

    private static final String TAG = "HandlerExample";

    // Un Handler es un componente que permite programar código para que se ejecute en un hilo específico.
    // En este caso, se asociará con el hilo principal (UI) para poder actualizar la interfaz de usuario.
    private Handler handler;

    // Un Runnable es una tarea que se puede ejecutar. Aquí, contendrá la lógica para incrementar
    // el contador y actualizar el TextView.
    private Runnable runnable;

    // Un simple contador para ilustrar la tarea que se ejecuta en segundo plano.
    private int counter = 0;

    // El TextView que se usará para mostrar el valor actual del contador.
    private TextView tvCounter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_handler_example);

        tvCounter = findViewById(R.id.tvHandlerCounter);

        // Se inicializa el Handler, asociándolo explícitamente con el Looper del hilo principal.
        // Esto asegura que cualquier tarea enviada a este handler se ejecutará en el hilo de la UI.
        handler = new Handler(Looper.getMainLooper());

        // Se define la tarea (Runnable) que se ejecutará repetidamente.
        runnable = new Runnable() {
            @Override
            public void run() {
                // Incrementa el contador en uno.
                counter++;
                // Se registra un mensaje en Logcat para depuración, mostrando el tick del handler y el valor del contador.
                Log.i(TAG, "Handler tick: " + System.currentTimeMillis() + " count=" + counter);
                // Se actualiza el TextView con el nuevo valor del contador. Esta operación es segura porque
                // este código se ejecuta en el hilo principal gracias al Handler.
                tvCounter.setText("Contador: " + counter);
                // El método postDelayed programa la misma tarea (this) para que se ejecute de nuevo
                // después de un retardo de 1000 milisegundos (1 segundo). Esto crea un bucle.
                handler.postDelayed(this, 1000);
            }
        };
    }

    /**
     * Este método se invoca cuando el usuario presiona el botón "Iniciar Handler".
     * @param v La vista que fue presionada (el botón).
     */
    public void onStartHandler(View v) {
        // El método post() del Handler pone el Runnable en la cola de mensajes del hilo para ser
        // ejecutado tan pronto como sea posible. Esto inicia el ciclo de actualización del contador.
        handler.post(runnable);
    }

    /**
     * Este método se invoca cuando el usuario presiona el botón "Detener Handler".
     * @param v La vista que fue presionada (el botón).
     */
    public void onStopHandler(View v) {
        // El método removeCallbacks() elimina todas las publicaciones pendientes del Runnable especificado
        // de la cola de mensajes. Esto detiene eficazmente el bucle de actualización del contador.
        handler.removeCallbacks(runnable);
    }
}
