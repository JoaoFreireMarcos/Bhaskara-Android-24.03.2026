package com.example.bhaskara;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText txtA, txtB, txtC;
    private Button btnCalcular, btnLimpar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        txtA = findViewById(R.id.txtA);
        txtB = findViewById(R.id.txtB);
        txtC = findViewById(R.id.txtC);
        btnCalcular = findViewById(R.id.btnCalcular);
        btnLimpar = findViewById(R.id.btnLimpar);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calcular();
            }
        });

        btnLimpar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                limpar();
            }
        });
    }

    public void calcular() {
        String strA = txtA.getText().toString().trim();
        String strB = txtB.getText().toString().trim();
        String strC = txtC.getText().toString().trim();

        if (strA.isEmpty()) {
            txtA.setError("Digite o valor de A");
            return;
        }
        if (strB.isEmpty()) {
            txtB.setError("Digite o valor de B");
            return;
        }
        if (strC.isEmpty()) {
            txtC.setError("Digite o valor de C");
            return;
        }

        try {
            double a = Double.parseDouble(strA);
            double b = Double.parseDouble(strB);
            double c = Double.parseDouble(strC);

            if (a == 0) {
                Toast.makeText(this, "O valor de 'A' não pode ser zero!", Toast.LENGTH_SHORT).show();
                return;
            }

            double delta = Math.pow(b, 2) - (4 * a * c);

            if (delta < 0) {
                exibirDialogo("Resultado", "A equação não possui raízes reais (Delta negativo).");
            } else {
                double x1 = (-b + Math.sqrt(delta)) / (2 * a);
                double x2 = (-b - Math.sqrt(delta)) / (2 * a);

                String resultado = String.format("Delta: %.2f\nx1: %.2f\nx2: %.2f", delta, x1, x2);
                exibirDialogo("Raízes Encontradas", resultado);
            }

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Erro: Digite apenas números válidos!", Toast.LENGTH_SHORT).show();
        }
    }
    private void exibirDialogo(String titulo, String mensagem) {
        new AlertDialog.Builder(this)
                .setTitle(titulo)
                .setMessage(mensagem)
                .setPositiveButton("OK", null)
                .show();
    }

    public void limpar() {
        txtA.setText("");
        txtB.setText("");
        txtC.setText("");
        txtA.requestFocus();
    }
}