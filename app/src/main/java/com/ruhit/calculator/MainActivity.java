package com.ruhit.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * MainActivity handles user input, empty-field validation,
 * addition/subtraction calculation, and displaying the formatted result.
 */
public class MainActivity extends AppCompatActivity {

    // UI references for the input fields, buttons, and result display
    private EditText etFirstNumber;
    private EditText etSecondNumber;
    private Button btnAdd;
    private Button btnSubtract;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Attach the XML layout file (res/layout/activity_main.xml) to this screen
        setContentView(R.layout.activity_main);

        // Link each Java variable to its corresponding view in the XML layout
        etFirstNumber = findViewById(R.id.etFirstNumber);
        etSecondNumber = findViewById(R.id.etSecondNumber);
        btnAdd = findViewById(R.id.btnAdd);
        btnSubtract = findViewById(R.id.btnSubtract);
        tvResult = findViewById(R.id.tvResult);

        // Handle clicks on the Add button
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateResult(true);
            }
        });

        // Handle clicks on the Subtract button
        btnSubtract.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateResult(false);
            }
        });
    }

    /**
     * Reads both inputs, checks for empty fields, computes either the sum
     * or the difference, and shows the formatted result in tvResult.
     *
     * @param isAddition true to add the numbers, false to subtract the second from the first
     */
    private void calculateResult(boolean isAddition) {
        // Get user text from both EditTexts and trim leading/trailing spaces
        String firstText = etFirstNumber.getText().toString().trim();
        String secondText = etSecondNumber.getText().toString().trim();

        // Validate that both fields have been filled before calculating
        if (firstText.isEmpty() || secondText.isEmpty()) {
            Toast.makeText(MainActivity.this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        // Convert the input text into double numbers (supports decimals and negatives)
        double num1;
        double num2;
        try {
            num1 = Double.parseDouble(firstText);
            num2 = Double.parseDouble(secondText);
        } catch (NumberFormatException e) {
            // Prevent crash if user enters only "-" or "."
            Toast.makeText(MainActivity.this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        // Perform the requested arithmetic operation
        double result;
        if (isAddition) {
            result = num1 + num2;
        } else {
            result = num1 - num2;
        }

        // Format the output so whole numbers do not show ".0" and display it
        String formatted = formatResult(result);
        tvResult.setText(getString(R.string.result_format, formatted));
    }

    /**
     * Formats a double result:
     * - Normalizes -0.0 to 0.0
     * - Displays whole numbers without ".0"
     * - Displays decimal numbers cleanly without floating-point trailing noise
     *
     * @param value the computed double value
     * @return clean string representation of the number
     */
    static String formatResult(double value) {
        // Avoid displaying "-0" for zero results
        if (value == 0.0) {
            value = 0.0;
        }

        // If the number has no fractional part and fits in a long, drop ".0"
        if (!Double.isNaN(value) && !Double.isInfinite(value)
                && Math.abs(value) < 9e18
                && value == (long) value) {
            return String.valueOf((long) value);
        }

        // Otherwise keep up to 10 meaningful decimal places using standard dot notation
        DecimalFormat decimalFormat = new DecimalFormat(
                "#.##########",
                DecimalFormatSymbols.getInstance(Locale.US)
        );
        return decimalFormat.format(value);
    }
}
