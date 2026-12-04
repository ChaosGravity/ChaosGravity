package background.work.around;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ProgressBar;

public class StartActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        super.onCreate(savedInstanceState);

        getWindow().setBackgroundDrawable(new ColorDrawable(android.R.color.transparent));

        FrameLayout rootLayout = new FrameLayout(this);
        rootLayout.setBackgroundColor(Color.parseColor("#80000000"));

        ProgressBar progressBar = new ProgressBar(this);
        progressBar.setIndeterminate(true);
        progressBar.setIndeterminateTintList(ColorStateList.valueOf(Color.parseColor("#007BFF")));

        FrameLayout.LayoutParams progressParams = new FrameLayout.LayoutParams(160, 160);
        progressParams.gravity = Gravity.CENTER;
        rootLayout.addView(progressBar, progressParams);

        Button btnStart = new Button(this);
        btnStart.setText("СТАРТ");
        btnStart.setTextColor(Color.BLACK);
        btnStart.setTextSize(18f);
        btnStart.setTypeface(null, Typeface.BOLD);
        btnStart.setPadding(90, 40, 90, 40);
        btnStart.setVisibility(View.GONE);

        GradientDrawable buttonBackground = new GradientDrawable();
        buttonBackground.setColor(Color.WHITE);
        buttonBackground.setCornerRadius(24f);
        btnStart.setBackground(buttonBackground);

        FrameLayout.LayoutParams btnParams = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
        );
        btnParams.gravity = Gravity.CENTER;
        rootLayout.addView(btnStart, btnParams);

        setContentView(rootLayout);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            progressBar.setVisibility(View.GONE);
            btnStart.setVisibility(View.VISIBLE);
        }, 3000);

        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(StartActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
