package com.example.tablelayout;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    EditText etName, etPassword, etAddress, etAge, etDob;
    RadioGroup rgGender;
    Spinner spinnerState;
    Button btnSubmit;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etPassword = findViewById(R.id.etPassword);
        etAddress = findViewById(R.id.etAddress);
        etAge = findViewById(R.id.etAge);
        etDob = findViewById(R.id.etDob);
        rgGender = findViewById(R.id.rgGender);
        spinnerState = findViewById(R.id.spinnerState);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvResult = findViewById(R.id.tvResult);

        String[] states = {"Select State", "West Bengal", "Telengana",
                "Karnataka"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                states
        );
        spinnerState.setAdapter(adapter);

        etDob.setOnClickListener(v -> showDatePicker());
        btnSubmit.setOnClickListener(v -> showData());
    }

    private void showDatePicker() {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this,
                (view, year, month, day) ->
                        etDob.setText(day + "/" + (month + 1) + "/" + year),
                c.get(Calendar.YEAR),
                c.get(Calendar.MONTH),
                c.get(Calendar.DAY_OF_MONTH))
                .show();
    }

    private void showData() {
        int id = rgGender.getCheckedRadioButtonId();
        RadioButton rb = findViewById(id);

        String result =
                "Name: " + etName.getText() + "\n" +
                        "Password: " + etPassword.getText() + "\n" +
                        "Address: " + etAddress.getText() + "\n" +
                        "Gender: " + (rb != null ? rb.getText() : "") + "\n" +
                        "Age: " + etAge.getText() + "\n" +
                        "DOB: " + etDob.getText() + "\n" +
                        "State: " + spinnerState.getSelectedItem();

        tvResult.setText(result);
    }
}