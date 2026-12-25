package com.shscanner.app;

import android.app.*;
import android.os.*;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.*;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout main, content;
    int purple = Color.rgb(145, 0, 255);
    int white = Color.WHITE;

    public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(Color.rgb(5,5,15));
        getWindow().setNavigationBarColor(Color.BLACK);
        home();
    }

    GradientDrawable bg(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(25);
        d.setStroke(2, purple);
        return d;
    }

    TextView text(String s, int size) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(white);
        t.setPadding(15,15,15,15);
        return t;
    }

    void setup(String title) {
        ScrollView scroll = new ScrollView(this);
        main = new LinearLayout(this);
        main.setOrientation(1);
        main.setPadding(16,20,16,25);
        main.setBackgroundColor(Color.rgb(5,5,18));
        scroll.addView(main);
        setContentView(scroll);

        TextView heading = text("👑 SH CRASH AI",25);
        heading.setTextColor(Color.rgb(190,80,255));
        heading.setTypeface(null,Typeface.BOLD);
        main.addView(heading);

        TextView sub = text(title,17);
        main.addView(sub);
    }

    void addButton(String name, String description,
                   Runnable action) {
        Button b = new Button(this);
        b.setText(name + "\n" + description);
        b.setTextColor(white);
        b.setTextSize(16);
        b.setAllCaps(false);
        b.setBackground(bg(Color.rgb(20,10,45)));

        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(0,8,0,8);
        main.addView(b,p);

        b.setOnClickListener(v -> action.run());
    }

    void home() {
        setup("Floating Style Dashboard");

        TextView status = text(
            "● SYSTEM READY\n\n" +
            "SH CRASH AI\n" +
            "Fairness & Data Analysis",
            18);
        status.setBackground(bg(Color.rgb(18,8,40)));
        main.addView(status);

        addButton("🏠 HOME DASHBOARD",
            "Main Control Panel", () -> home());

        addButton("🔍 SCAN GAME DATA",
            "Educational Demo Scanner", () -> page("SCAN GAME DATA"));

        addButton("🛡 SHA256 VERIFICATION",
            "Verify Revealed Seed", () -> page("SHA256 VERIFICATION"));

        addButton("🕒 ROUND HISTORY",
            "View Saved Demo Rounds", () -> page("ROUND HISTORY"));

        addButton("📊 STATISTICS & AI ANALYSIS",
            "Educational Statistics", () -> page("STATISTICS & AI ANALYSIS"));

        addButton("⚙ SETTINGS",
            "Application Settings", () -> page("SETTINGS"));

        TextView footer = text(
            "\nSH CRASH AI  |  Version 1.0\nPlay Smart ❤️",
            14);
        main.addView(footer);
    }

    void page(String name) {
        setup(name);

        addButton("← BACK TO HOME",
            "Return to Dashboard", () -> home());

        if(name.equals("SCAN GAME DATA")) {
            main.addView(text(
                "Demo Data Scanner\n\n" +
                "এখানে নিজের Demo Game-এর তথ্য যোগ করে পরীক্ষা করা যাবে।",
                17));
        }

        else if(name.equals("SHA256 VERIFICATION")) {
            EditText seed = new EditText(this);
            seed.setHint("Revealed Server Seed");
            seed.setTextColor(white);
            seed.setHintTextColor(Color.GRAY);
            main.addView(seed);

            EditText hash = new EditText(this);
            hash.setHint("Expected SHA256 Hash");
            hash.setTextColor(white);
            hash.setHintTextColor(Color.GRAY);
            main.addView(hash);

            addButton("VERIFY HASH",
                "Check SHA256", () -> {
                    String s = seed.getText().toString();
                    String h = hash.getText().toString().trim();

                    try {
                        java.security.MessageDigest md =
                            java.security.MessageDigest.getInstance("SHA-256");

                        byte[] bytes = md.digest(s.getBytes("UTF-8"));
                        StringBuilder result = new StringBuilder();

                        for(byte x : bytes)
                            result.append(String.format("%02x", x));

                        new AlertDialog.Builder(this)
                            .setTitle("Verification Result")
                            .setMessage(result.toString().equalsIgnoreCase(h)
                                ? "HASH MATCH"
                                : "HASH DOES NOT MATCH")
                            .setPositiveButton("OK",null)
                            .show();

                    } catch(Exception e) {
                        e.printStackTrace();
                    }
                });
        }

        else if(name.equals("ROUND HISTORY")) {
            main.addView(text(
                "No saved demo rounds yet.",17));
        }

        else if(name.equals("STATISTICS & AI ANALYSIS")) {
            main.addView(text(
                "Educational Analysis\n\n" +
                "Total Rounds: 0\n" +
                "Average: Not available\n" +
                "Accuracy: Not measured\n\n" +
                "Historical data cannot guarantee future results.",
                17));
        }

        else if(name.equals("SETTINGS")) {
            main.addView(text(
                "App Version: 1.0\n\n" +
                "Theme: Neon Purple\n" +
                "Mode: Demo\n" +
                "SHA256 Verification: Available",
                17));
        }
    }
}
