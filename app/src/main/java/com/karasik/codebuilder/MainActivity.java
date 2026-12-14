package com.karasik.codebuilder;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        TextView tv = new TextView(this);
        tv.setText("Code Builder — работает");
        tv.setTextSize(20);
        tv.setPadding(40, 120, 40, 40);
        setContentView(tv);
    }
}
