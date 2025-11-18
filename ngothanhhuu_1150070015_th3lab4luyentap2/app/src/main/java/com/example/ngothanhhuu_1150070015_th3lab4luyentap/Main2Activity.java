package com.example.ngothanhhuu_1150070015_th3lab4luyentap;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class Main2Activity extends AppCompatActivity {

    private final String[] units = {
            "Hải lý", "Dặm", "Km", "Lý", "Met", "Yard", "Foot", "Inch"
    };

    private final double[][] ratio = {
            {1.00000000, 1.15077945, 1.85200000, 20.25371830, 1852.00000000, 2025.37183000, 6076.11549000, 72913.38583000},
            {0.86897624, 1.00000000, 1.60934400, 17.60000000, 1609.34400000, 1760.00000000, 5280.00000000, 63360.00000000},
            {0.53995680, 0.62137119, 1.00000000, 10.93613300, 1000.00000000, 1093.61330000, 3280.83990000, 39370.07874000},
            {0.04937365, 0.05681818, 0.09144000, 1.00000000, 91.44000000, 100.00000000, 300.00000000, 3600.00000000},
            {0.00053996, 0.00062137, 0.00100000, 0.01093613, 1.00000000, 1.09361330, 3.28083990, 39.37007874},
            {0.00049374, 0.00056818, 0.00091440, 0.01000000, 0.91440000, 1.00000000, 3.00000000, 36.00000000},
            {0.00016458, 0.00018939, 0.00030480, 0.00333333, 0.30480000, 0.33333333, 1.00000000, 12.00000000},
            {0.00001372, 0.00001578, 0.00002540, 0.00027778, 0.02540000, 0.02777778, 0.08333333, 1.00000000}
    };

    private EditText txtLength;
    private Spinner spnLengthUnits;
    private TextView[] lblResults;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        txtLength = findViewById(R.id.txtLength);
        spnLengthUnits = findViewById(R.id.spnLengthUnits);

        lblResults = new TextView[]{
                findViewById(R.id.lblHaiLy),
                findViewById(R.id.lblDam),
                findViewById(R.id.lblKm),
                findViewById(R.id.lblLy),
                findViewById(R.id.lblMet),
                findViewById(R.id.lblYard),
                findViewById(R.id.lblFoot),
                findViewById(R.id.lblInch)
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                units
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spnLengthUnits.setAdapter(adapter);

        spnLengthUnits.setOnItemSelectedListener(new SimpleItemSelectedListener(this::changeLengthUnit));
        txtLength.addTextChangedListener(new SimpleTextWatcher(this::changeLengthUnit));

        changeLengthUnit();
    }

    private void changeLengthUnit() {
        int rowIdx = spnLengthUnits.getSelectedItemPosition();
        if (rowIdx < 0 || rowIdx >= ratio.length) {
            rowIdx = 0;
        }

        String input = txtLength.getText().toString().trim();
        if (input.isEmpty() || ".".equals(input)) {
            input = "0";
        }

        double number;
        try {
            number = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            number = 0;
        }

        for (int i = 0; i < lblResults.length; i++) {
            double temp = number * ratio[rowIdx][i];
            lblResults[i].setText(String.format(Locale.US, "%.4f", temp));
        }
    }

    private static class SimpleTextWatcher implements TextWatcher {
        private final Runnable callback;

        SimpleTextWatcher(Runnable callback) {
            this.callback = callback;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            // no-op
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            callback.run();
        }

        @Override
        public void afterTextChanged(Editable s) {
            // no-op
        }
    }

    private static class SimpleItemSelectedListener implements android.widget.AdapterView.OnItemSelectedListener {
        private final Runnable callback;

        SimpleItemSelectedListener(Runnable callback) {
            this.callback = callback;
        }

        @Override
        public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
            callback.run();
        }

        @Override
        public void onNothingSelected(android.widget.AdapterView<?> parent) {
            callback.run();
        }
    }
}

