package com.example.perfil_usuario; // <-- CAMBIA esto por el package real de TU proyecto

import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResumenActivity extends AppCompatActivity {

    private static final String TAG = "CicloVida-Resumen";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resumen);
        Log.d(TAG, "onCreate");

        ImageView imgResumen = findViewById(R.id.imgResumen);
        TextView tvNombre    = findViewById(R.id.tvNombre);
        TextView tvEdad      = findViewById(R.id.tvEdad);
        TextView tvCorreo    = findViewById(R.id.tvCorreo);
        TextView tvTelefono  = findViewById(R.id.tvTelefono);
        Button btnEditar     = findViewById(R.id.btnEditar);

        // Recuperar los datos que envió MainActivity mediante el Intent
        String nombre   = getIntent().getStringExtra("nombre");
        String edad     = getIntent().getStringExtra("edad");
        String correo   = getIntent().getStringExtra("correo");
        String telefono = getIntent().getStringExtra("telefono");
        Bitmap foto     = getIntent().getParcelableExtra("foto");

        // Mostrar toda la información ingresada
        tvNombre.setText("Nombre: " + nombre);
        tvEdad.setText("Edad: " + edad + " años");
        tvCorreo.setText("Correo: " + correo);
        tvTelefono.setText("Teléfono: " + telefono);

        // Mostrar la fotografía capturada
        if (foto != null) {
            imgResumen.setImageBitmap(foto);
        }

        // Botón para regresar y editar: finish() cierra esta pantalla y
        // vuelve a MainActivity, que conserva los datos ya escritos.
        btnEditar.setOnClickListener(v -> finish());
    }

    // ---- Ciclo de vida básico (requisito técnico) ----
    @Override protected void onStart()   { super.onStart();   Log.d(TAG, "onStart"); }
    @Override protected void onResume()  { super.onResume();  Log.d(TAG, "onResume"); }
    @Override protected void onPause()   { super.onPause();   Log.d(TAG, "onPause"); }
    @Override protected void onStop()    { super.onStop();    Log.d(TAG, "onStop"); }
    @Override protected void onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy"); }
}