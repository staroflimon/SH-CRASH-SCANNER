package com.shscanner.app;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.view.*;
import android.widget.*;
import java.security.MessageDigest;

public class MainActivity extends Activity {

    EditText seedInput, hashInput;
    TextView result;

    @Override
    public void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(25,30,25,25);
        layout.setBackgroundColor(Color.rgb(5,15,35));

        TextView title = new TextView(this);
        title.setText("SH CRASH SCANNER");
        title.setTextSize(25);
        title.setTextColor(Color.CYAN);
        layout.addView(title);

        TextView info = new TextView(this);
        info.setText("\nSHA256 FAIRNESS VERIFIER\n");
        info.setTextColor(Color.WHITE);
        layout.addView(info);

        seedInput = new EditText(this);
        seedInput.setHint("Revealed Server Seed");
        seedInput.setTextColor(Color.WHITE);
        seedInput.setHintTextColor(Color.GRAY);
        layout.addView(seedInput);

        hashInput = new EditText(this);
        hashInput.setHint("Expected SHA256 Hash");
        hashInput.setTextColor(Color.WHITE);
        hashInput.setHintTextColor(Color.GRAY);
        layout.addView(hashInput);

        Button verify = new Button(this);
        verify.setText("VERIFY HASH");
        layout.addView(verify);

        result = new TextView(this);
        result.setTextColor(Color.WHITE);
        result.setTextSize(16);
        layout.addView(result);

        verify.setOnClickListener(v -> checkHash());

        setContentView(layout);
    }

    void checkHash() {
        try {
            String seed = seedInput.getText().toString();
            String expected = hashInput.getText().toString().trim();

            if(seed.isEmpty() || expected.isEmpty()) {
                result.setText("Please enter both values.");
                return;
            }

            MessageDigest digest =
                MessageDigest.getInstance("SHA-256");

            byte[] bytes = digest.digest(
                seed.getBytes("UTF-8")
            );

            StringBuilder hex = new StringBuilder();

            for(byte x : bytes) {
                hex.append(String.format("%02x", x));
            }

            String actual = hex.toString();

            if(actual.equalsIgnoreCase(expected)) {
                result.setText("MATCH: Hash verified!");
            } else {
                result.setText("NO MATCH: Check the values.");
            }

        } catch(Exception e) {
            result.setText("Error: " + e.getMessage());
        }
    }
}
