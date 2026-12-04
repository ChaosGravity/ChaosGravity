package background.work.around;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;

public class StartActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_FULLSCREEN
        );

        FrameLayout rootLayout = new FrameLayout(this);
        rootLayout.setBackgroundColor(Color.parseColor("#80000000"));

        SpinnerView spinnerView = new SpinnerView(this);
        FrameLayout.LayoutParams spinnerParams = new FrameLayout.LayoutParams(160, 160);
        spinnerParams.gravity = Gravity.CENTER;
        rootLayout.addView(spinnerView, spinnerParams);

        Button btnStart = new Button(this);
        btnStart.setText("СТАРТ");
        btnStart.setTextColor(Color.WHITE);
        btnStart.setTextSize(18f);
        btnStart.setTypeface(null, Typeface.BOLD);
        btnStart.setPadding(100, 42, 100, 42);
        btnStart.setVisibility(View.GONE);

        GradientDrawable buttonBackground = new GradientDrawable();
        buttonBackground.setColor(Color.parseColor("#26FFFFFF"));
        buttonBackground.setStroke(4, Color.parseColor("#80FFFFFF"));
        buttonBackground.setCornerRadius(32f);
        btnStart.setBackground(buttonBackground);

        FrameLayout.LayoutParams btnParams = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT,
                FrameLayout.LayoutParams.WRAP_CONTENT
        );
        btnParams.gravity = Gravity.CENTER;
        rootLayout.addView(btnStart, btnParams);

        setContentView(rootLayout);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            spinnerView.stop();
            spinnerView.setVisibility(View.GONE);
            btnStart.setVisibility(View.VISIBLE);
        }, 3000);

        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(StartActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private static class SpinnerView extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final RectF rect = new RectF();
        private final ValueAnimator animator;
        private float angle = 0f;

        public SpinnerView(Context context) {
            super(context);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(14f);
            paint.setColor(Color.parseColor("#007BFF"));
            paint.setStrokeCap(Paint.Cap.ROUND);

            animator = ValueAnimator.ofFloat(0f, 360f);
            animator.setDuration(900);
            animator.setRepeatCount(ValueAnimator.INFINITE);
            animator.setInterpolator(new LinearInterpolator());
            animator.addUpdateListener(animation -> {
                angle = (float) animation.getAnimatedValue();
                invalidate();
            });
            animator.start();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float pad = paint.getStrokeWidth() / 2f + 4f;
            rect.set(pad, pad, getWidth() - pad, getHeight() - pad);
            canvas.drawArc(rect, angle, 270f, false, paint);
        }

        public void stop() {
            animator.cancel();
        }
    }
}
