package com.example.perfil_usuario; // <-- CAMBIA esto por el package real de TU proyecto

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "CicloVida-Main";

    // Referencias a los elementos del layout
    private ImageView imgFoto;
    private EditText etNombre, etEdad, etCorreo, etTelefono;
    private Button btnFoto, btnGuardar;

    // Guarda la foto tomada para poder enviarla a la otra pantalla
    private Bitmap fotoCapturada = null;

    // Launcher que recibe el resultado de la cámara
    private final ActivityResultLauncher<Intent> cameraLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                            Bundle extras = result.getData().getExtras();
                            if (extras != null && extras.get("data") != null) {
                                fotoCapturada = (Bitmap) extras.get("data");
                                imgFoto.setImageBitmap(fotoCapturada);
                            }
                        }
                    });

    // Launcher que solicita el PERMISO de cámara al usuario
    private final ActivityResultLauncher<String> permisoCamaraLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.RequestPermission(),
                    concedido -> {
                        if (concedido) {
                            lanzarCamara();
                        } else {
                            Toast.makeText(this, "Se necesita el permiso de cámara", Toast.LENGTH_SHORT).show();
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate");

        imgFoto    = findViewById(R.id.imgFoto);
        etNombre   = findViewById(R.id.etNombre);
        etEdad     = findViewById(R.id.etEdad);
        etCorreo   = findViewById(R.id.etCorreo);
        etTelefono = findViewById(R.id.etTelefono);
        btnFoto    = findViewById(R.id.btnFoto);
        btnGuardar = findViewById(R.id.btnGuardar);

        // 2. Abrir la cámara (primero pide permiso si hace falta)
        btnFoto.setOnClickListener(v -> abrirCamara());

        // 3. Guardar perfil: enviar datos + foto a la segunda actividad
        btnGuardar.setOnClickListener(v -> guardarPerfil());
    }

    // Revisa el permiso de cámara; si no lo tiene, lo solicita
    private void abrirCamara() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            lanzarCamara();
        } else {
            permisoCamaraLauncher.launch(Manifest.permission.CAMERA);
        }
    }

    // Abre la app de cámara mediante un Android Intent
    private void lanzarCamara() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (intent.resolveActivity(getPackageManager()) != null) {
            cameraLauncher.launch(intent);
        } else {
            Toast.makeText(this, "No se encontró una cámara disponible", Toast.LENGTH_SHORT).show();
        }
    }

    // Valida y envía la información a la pantalla de resumen (Uso de Intent)
    private void guardarPerfil() {
        String nombre   = etNombre.getText().toString().trim();
        String edad     = etEdad.getText().toString().trim();
        String correo   = etCorreo.getText().toString().trim();
        String telefono = etTelefono.getText().toString().trim();

        if (TextUtils.isEmpty(nombre)) {
            etNombre.setError("Ingresa tu nombre completo");
            etNombre.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(edad)) {
            etEdad.setError("Ingresa tu edad");
            etEdad.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(correo) || !Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.setError("Ingresa un correo válido");
            etCorreo.requestFocus();
            return;
        }
        if (TextUtils.isEmpty(telefono)) {
            etTelefono.setError("Ingresa tu número de teléfono");
            etTelefono.requestFocus();
            return;
        }
        if (fotoCapturada == null) {
            Toast.makeText(this, "Toma una foto antes de guardar", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(MainActivity.this, ResumenActivity.class);
        intent.putExtra("nombre", nombre);
        intent.putExtra("edad", edad);
        intent.putExtra("correo", correo);
        intent.putExtra("telefono", telefono);
        intent.putExtra("foto", fotoCapturada);
        startActivity(intent);
        // OJO: no usamos finish(), así los datos siguen aquí para "Regresar y editar"
    }

    // ---- Ciclo de vida básico (requisito técnico) ----
    @Override protected void onStart()   { super.onStart();   Log.d(TAG, "onStart"); }
    @Override protected void onResume()  { super.onResume();  Log.d(TAG, "onResume"); }
    @Override protected void onPause()   { super.onPause();   Log.d(TAG, "onPause"); }
    @Override protected void onStop()    { super.onStop();    Log.d(TAG, "onStop"); }
    @Override protected void onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy"); }
}