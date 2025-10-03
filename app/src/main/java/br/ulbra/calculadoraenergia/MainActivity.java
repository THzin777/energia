package br.ulbra.calculadoraenergia;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
public class MainActivity extends AppCompatActivity {

    EditText potencia,tempo,custo;
    Button calcular;
    TextView resultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        potencia = findViewById(R.id.potencia);
        tempo = findViewById(R.id.tempo);
        custo = findViewById(R.id.Custo);
        calcular = findViewById(R.id.calcular);
        resultado = findViewById(R.id.resultado);

        calcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                double p = Double.parseDouble(potencia.getText().toString());
                double h = Double.parseDouble(potencia.getText().toString());
                double preco = Double.parseDouble(potencia.getText().toString());

            double ce = ( p * h ) / 1000;
            double c = ce * preco;

            resultado.setText("Consumo:" + ce + "kWh Custo: R$" + c );

            }
        });


    }
}