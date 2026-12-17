package com.example.androidzlobek;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        SeekBar seekbar = findViewById(R.id.seekbar);
        EditText sprawdzajaca = findViewById(R.id.sprawdzajaca);
        TextView wartosc = findViewById(R.id.wartosc);
        Button sprawdz = findViewById(R.id.sprawdz);
        CheckBox checkbox = findViewById(R.id.checkbox);

        seekbar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                wartosc.setText(String.valueOf(i));

                if (i < 30){
                    wartosc.setBackgroundColor(Color.GREEN);
                } else if (i > 70){
                    wartosc.setBackgroundColor(Color.YELLOW);
                } else {
                    wartosc.setBackgroundColor(Color.RED);
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        sprawdz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String wartoscEdita = sprawdzajaca.getText().toString();
                if (wartoscEdita.isEmpty()){
                    Toast.makeText(MainActivity.this, "Wpisz liczbe", Toast.LENGTH_SHORT).show();
                    return;
                }

                int wartosc = Integer.parseInt(wartoscEdita);
                int wartoscSeeka = seekbar.getProgress();

                if (wartoscSeeka > wartosc) {
                    Toast.makeText(MainActivity.this, "Za duzo", Toast.LENGTH_SHORT).show();
                } else if (wartoscSeeka < wartosc) {
                    Toast.makeText(MainActivity.this, "Za mało", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Trafiles!", Toast.LENGTH_SHORT).show();
                }

            }
        });

        checkbox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {
                if (b) {
                    wartosc.setVisibility(VISIBLE);
                } else {
                    wartosc.setVisibility(INVISIBLE);
                }
            }
        });
    }
}