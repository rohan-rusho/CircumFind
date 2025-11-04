package com.vk.kpssgenelkltr;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText inputRadius, inputDiameter;
    private CardView resultCardCircumFind;
    private TextView textCircumFindArea, textCircumFindCircumference, textCircumFindDiameter;
    private AppCompatButton btnCalculateCircle, btnCopyCircumFind, btnShareCircumFind, btnResetCircumFind;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputRadius = findViewById(R.id.inputRadius);
        inputDiameter = findViewById(R.id.inputDiameter);
        resultCardCircumFind = findViewById(R.id.resultCardCircumFind);
        textCircumFindArea = findViewById(R.id.textCircumFindArea);
        textCircumFindCircumference = findViewById(R.id.textCircumFindCircumference);
        textCircumFindDiameter = findViewById(R.id.textCircumFindDiameter);
        btnCalculateCircle = findViewById(R.id.btnCalculateCircle);
        btnCopyCircumFind = findViewById(R.id.btnCopyCircumFind);
        btnShareCircumFind = findViewById(R.id.btnShareCircumFind);
        btnResetCircumFind = findViewById(R.id.btnResetCircumFind);

        btnCalculateCircle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateCircle();
            }
        });

        btnCopyCircumFind.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                copyCircleInfo();
            }
        });

        btnShareCircumFind.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                shareCircleInfo();
            }
        });

        btnResetCircumFind.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetForm();
            }
        });
    }

    private void calculateCircle() {
        String radiusStr = inputRadius.getText().toString().trim();
        String diameterStr = inputDiameter.getText().toString().trim();

        double radius = -1;
        double diameter = -1;

        if (!TextUtils.isEmpty(radiusStr)) {
            try {
                radius = Double.parseDouble(radiusStr);
                if (radius <= 0) throw new Exception();
            } catch (Exception e) {
                inputRadius.setError("Enter a valid radius");
                return;
            }
            diameter = 2 * radius;
        } else if (!TextUtils.isEmpty(diameterStr)) {
            try {
                diameter = Double.parseDouble(diameterStr);
                if (diameter <= 0) throw new Exception();
            } catch (Exception e) {
                inputDiameter.setError("Enter a valid diameter");
                return;
            }
            radius = diameter / 2;
        } else {
            inputRadius.setError("Enter at least one value");
            inputDiameter.setError("Enter at least one value");
            return;
        }

        DecimalFormat df = new DecimalFormat("#,##0.####");
        double area = Math.PI * radius * radius;
        double circumference = Math.PI * diameter;

        textCircumFindArea.setText("Area: " + df.format(area));
        textCircumFindCircumference.setText("Circumference: " + df.format(circumference));
        textCircumFindDiameter.setText("Diameter: " + df.format(diameter));

        resultCardCircumFind.setVisibility(View.VISIBLE);
        btnCopyCircumFind.setVisibility(View.VISIBLE);
        btnShareCircumFind.setVisibility(View.VISIBLE);
    }

    private void copyCircleInfo() {
        String result = textCircumFindArea.getText().toString() + "\n"
                + textCircumFindCircumference.getText().toString() + "\n"
                + textCircumFindDiameter.getText().toString();
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("CircumFind Result", result);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied to clipboard!", Toast.LENGTH_SHORT).show();
    }

    private void shareCircleInfo() {
        String result = textCircumFindArea.getText().toString() + "\n"
                + textCircumFindCircumference.getText().toString() + "\n"
                + textCircumFindDiameter.getText().toString();
        Intent sendIntent = new Intent(Intent.ACTION_SEND);
        sendIntent.putExtra(Intent.EXTRA_TEXT, result);
        sendIntent.setType("text/plain");
        Intent shareIntent = Intent.createChooser(sendIntent, "Share via");
        startActivity(shareIntent);
        Toast.makeText(this, "Sharing result...", Toast.LENGTH_SHORT).show();
    }

    private void resetForm() {
        inputRadius.setText("");
        inputDiameter.setText("");
        resultCardCircumFind.setVisibility(View.GONE);
        btnCopyCircumFind.setVisibility(View.GONE);
        btnShareCircumFind.setVisibility(View.GONE);
    }
}