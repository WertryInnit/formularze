package dev.isnow.myapplication;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
EditText edimie,edgatunek;
Spinner spinnerGromada;
CheckBox CBwymarle,CBmiensko,CBroslinki;
RadioButton radioButtonDzien,radioButtonNoc;
Button dodaj;
TextView Textkomunikat;
    @SuppressLint("MissingInflatedId")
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
        edimie = findViewById(R.id.editTextText2);
        edgatunek = findViewById(R.id.editTextText3);
        spinnerGromada=findViewById(R.id.spinner);
        CBwymarle=findViewById(R.id.checkBox);
        CBmiensko=findViewById(R.id.checkBox2);
        CBroslinki=findViewById(R.id.checkBox3);
        radioButtonDzien=findViewById(R.id.radioButton);
        radioButtonNoc=findViewById(R.id.radioButton2);
        dodaj=findViewById(R.id.button);
        Textkomunikat=findViewById(R.id.textView3);
        dodaj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String imie=edimie.getText().toString();
                        String gromada=spinnerGromada.getSelectedItem().toString();
                        String gatunek=edgatunek.getText().toString();
                        String wymarle;
                        if (CBwymarle.isChecked()){
                            wymarle=tak;

                        }else{
                            wymarle=nie;
                        }

                    }
                }
        );
    }

}