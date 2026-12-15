package org.blenderoid.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class MainActivity extends Activity {
    static { System.loadLibrary("blenderoid"); }

    private static native String nativeEngineStatus();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(28, 28, 28, 28);
        root.setBackgroundColor(Color.rgb(28, 30, 36));

        TextView title = new TextView(this);
        title.setText("Blenderoid");
        title.setTextColor(Color.WHITE);
        title.setTextSize(32);
        title.setGravity(Gravity.CENTER);

        TextView version = new TextView(this);
        version.setText("Versão 0.1 • Android ARM64");
        version.setTextColor(Color.LTGRAY);
        version.setTextSize(15);
        version.setGravity(Gravity.CENTER);
        version.setPadding(0, 12, 0, 24);

        TextView status = new TextView(this);
        status.setText(nativeEngineStatus());
        status.setTextColor(Color.rgb(170, 210, 255));
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);

        root.addView(title);
        root.addView(version);
        root.addView(status);
        setContentView(root);
    }
}
