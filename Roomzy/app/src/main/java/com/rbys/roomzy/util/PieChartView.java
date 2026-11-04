package com.rbys.roomzy.util;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class PieChartView extends View {

    public static class Slice {
        public String label;
        public float value;
        public int color;

        public Slice(String label, float value, int color) {
            this.label = label;
            this.value = value;
            this.color = color;
        }
    }

    public static class PieSlice extends Slice {
        public PieSlice(String label, float value, int color) {
            super(label, value, color);
        }
    }

    private final List<Slice> slices = new ArrayList<>();
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint centerPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF rectF = new RectF();
    private String centerText = "";
    private String centerSubtext = "";

    public PieChartView(Context context) {
        super(context);
        init();
    }

    public PieChartView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public PieChartView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        paint.setStyle(Paint.Style.FILL);
        centerPaint.setColor(Color.WHITE);
        centerPaint.setStyle(Paint.Style.FILL);

        textPaint.setColor(Color.DKGRAY);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setFakeBoldText(true);
    }

    public void setCenterText(String centerText, String centerSubtext) {
        this.centerText = centerText != null ? centerText : "";
        this.centerSubtext = centerSubtext != null ? centerSubtext : "";
        invalidate();
    }

    public void setData(List<? extends Slice> newSlices) {
        this.slices.clear();
        if (newSlices != null) {
            this.slices.addAll(newSlices);
        }
        invalidate();
    }

    public void setData(List<? extends Slice> newSlices, String centerText, String centerSubtext) {
        this.slices.clear();
        if (newSlices != null) {
            this.slices.addAll(newSlices);
        }
        this.centerText = centerText != null ? centerText : "";
        this.centerSubtext = centerSubtext != null ? centerSubtext : "";
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (slices.isEmpty()) return;

        float total = 0f;
        for (Slice s : slices) total += s.value;
        if (total <= 0f) return;

        int width = getWidth();
        int height = getHeight();
        int minSize = Math.min(width, height);
        float padding = minSize * 0.08f;
        float radius = (minSize / 2f) - padding;

        float cx = width / 2f;
        float cy = height / 2f;
        rectF.set(cx - radius, cy - radius, cx + radius, cy + radius);

        float currentAngle = -90f;
        for (Slice s : slices) {
            if (s.value <= 0) continue;
            float sweepAngle = (s.value / total) * 360f;
            paint.setColor(s.color);
            canvas.drawArc(rectF, currentAngle, sweepAngle, true, paint);
            currentAngle += sweepAngle;
        }

        // Draw inner circle for Donut style
        float innerRadius = radius * 0.58f;
        canvas.drawCircle(cx, cy, innerRadius, centerPaint);

        // Center text
        if (!centerText.isEmpty()) {
            textPaint.setTextSize(innerRadius * 0.42f);
            textPaint.setColor(Color.parseColor("#1F2937"));
            float textY = cy + (innerRadius * 0.05f);
            if (!centerSubtext.isEmpty()) {
                textY = cy - (innerRadius * 0.08f);
            }
            canvas.drawText(centerText, cx, textY, textPaint);

            if (!centerSubtext.isEmpty()) {
                Paint subPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
                subPaint.setColor(Color.parseColor("#6B7280"));
                subPaint.setTextSize(innerRadius * 0.24f);
                subPaint.setTextAlign(Paint.Align.CENTER);
                canvas.drawText(centerSubtext, cx, textY + (innerRadius * 0.32f), subPaint);
            }
        }
    }
}
