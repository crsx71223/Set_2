package com.onurkeskin.set_2;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

// Name: Onur Keskin
// ID: 54825
// Set 2

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Get the TextView from the layout
        TextView resultsView = findViewById(R.id.testResultsTextView);

        // Run the tests and get the report string
        String report = LampTester.runAllTests();

        // Display the report on the screen
        resultsView.setText(report);
    }
}