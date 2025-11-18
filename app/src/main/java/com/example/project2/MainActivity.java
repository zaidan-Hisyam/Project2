package com.example.project2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText editText;
    RadioButton radio1, radio2, radio3;
    Button button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editText = findViewById(R.id.edittext1);
        radio1 = findViewById(R.id.radio1);
        radio2 = findViewById(R.id.radio2);
        radio3 = findViewById(R.id.radio3);
        button = findViewById(R.id.button);
        button.setOnClickListener(v -> showText());
    }

    private void showText() {
        String nomor = editText.getText().toString().trim();
        String pilih = "";

        if (radio1.isChecked()) {
            pilih = "Mobile";
        } else if (radio2.isChecked()) {
            pilih = "Telp Rumah";
        } else if (radio3.isChecked()) {
            pilih = "Telp Kantor";
        }

        if (nomor.isEmpty()) {
            Toast.makeText(this, "Nomor belum diisi!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, pilih + ": " + nomor, Toast.LENGTH_SHORT).show();
        }
    }
}