package com.example.hilo_descarga;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button boton1;
    private ProgressBar progressBar;
    private TextView textTitulo;
    private Handler handler = new Handler(Looper.getMainLooper());
    private boolean estado = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Asegúrate que los IDs coincidan con tu XML
        boton1 = findViewById(R.id.boton1);
        progressBar = findViewById(R.id.progressBar);
        textTitulo = findViewById(R.id.textTitulo);

        boton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(estado) return;
                estado = true;
                progressBar.setProgress(0);
                textTitulo.setText("Descargando...");  // Texto directo en lugar de recurso

                Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        for(int i = 0; i <= 100; i++) {
                            final int progress = i;

                            try {
                                Thread.sleep(50);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }

                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    progressBar.setProgress(progress);

                                    if(progress == 100) {
                                        textTitulo.setText("Esperando...");  // Texto directo
                                        estado = false;
                                    }
                                }
                            });
                        }
                    }
                });
                thread.start();
            }
        });
    }
}