package br.ulbra.contadordepassos;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import br.ulbra.contadordepassos.R;

public class MainActivity extends AppCompatActivity {

    private EditText edtPassos;
    private RadioGroup rgOpcoes;
    private CheckBox checkCorrida;
    private TextView txtResultado;
    private Button btnCalcular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // componentes
        edtPassos = findViewById(R.id.edtPassos);
        rgOpcoes = findViewById(R.id.rgOpcoes);
        checkCorrida = findViewById(R.id.checkCorrida);
        txtResultado = findViewById(R.id.txtResultado);
        btnCalcular = findViewById(R.id.btnCalcular);

        // clique do botão
        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcularDistancia();
            }
        });
    }

    private void calcularDistancia() {

        String texto = edtPassos.getText().toString().trim();

        if (texto.isEmpty()) {
            txtResultado.setText("Digite a quantidade de passos!");
            return;
        }

        int passos = Integer.parseInt(texto);

        double tamanhoPasso = 0.7; // padrão médio

        int selecionado = rgOpcoes.getCheckedRadioButtonId();

        if (selecionado == R.id.rbCurto) {
            tamanhoPasso = 0.5;
        }
        else if (selecionado == R.id.rbMedio) {
            tamanhoPasso = 0.7;
        }
        else if (selecionado == R.id.rbLongo) {
            tamanhoPasso = 1.0;
        }

        double distancia = passos * tamanhoPasso;

        // bônus corrida
        if (checkCorrida.isChecked()) {
            distancia = distancia * 1.10;
        }

        txtResultado.setText(String.format("Distância: %.2f metros", distancia));
    }
}