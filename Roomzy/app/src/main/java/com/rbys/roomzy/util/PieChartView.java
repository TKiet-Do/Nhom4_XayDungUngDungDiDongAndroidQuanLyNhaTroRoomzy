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
    private final Paint subTextPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint emptyPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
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

        emptyPaint.setColor(Color.parseColor("#E2E8F0"));
        emptyPaint.setStyle(Paint.Style.FILL);

        textPaint.setColor(Color.parseColor("#1E293B"));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setFakeBoldText(true);

        subTextPaint.setColor(Color.parseColor("#64748B"));
        subTextPaint.setTextAlign(Paint.Align.CENTER);
        subTextPaint.setFakeBoldText(false);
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

        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) return;

        int minSize = Math.min(width, height);
        float padding = minSize * 0.08f;
        float radius = (minSize / 2f) - padding;
        if (radius <= 0) return;

        float cx = width / 2f;
        float cy = height / 2f;
        rectF.set(cx - radius, cy - radius, cx + radius, cy + radius);

        float total = 0f;
        for (Slice s : slices) total += s.value;

        if (slices.isEmpty() || total <= 0f) {
            // Vẽ vòng cung trung tính khi chưa có dữ liệu để không bao giờ bị trắng màn hình
            canvas.drawArc(rectF, 0f, 360f, true, emptyPaint);
        } else {
            float currentAngle = -90f;
            for (Slice s : slices) {
                if (s.value <= 0) continue;
                float sweepAngle = (s.value / total) * 360f;
                paint.setColor(s.color);
                canvas.drawArc(rectF, currentAngle, sweepAngle, true, paint);
                currentAngle += sweepAngle;
            }
        }

        float innerRadius = radius * 0.58f;
        canvas.drawCircle(cx, cy, innerRadius, centerPaint);

        String mainText = !centerText.isEmpty() ? centerText : (total <= 0f ? "0%" : "");
        String subText = !centerSubtext.isEmpty() ? centerSubtext : (total <= 0f ? "Chưa có dữ liệu" : "");

        float maxTextWidth = innerRadius * 1.7f;

        if (!mainText.isEmpty() && !subText.isEmpty()) {
            float mainSize = innerRadius * 0.38f;
            textPaint.setTextSize(mainSize);
            while (textPaint.measureText(mainText) > maxTextWidth && mainSize > 12f) {
                mainSize -= 2f;
                textPaint.setTextSize(mainSize);
            }

            float subSize = Math.max(10f, innerRadius * 0.22f);
            subTextPaint.setTextSize(subSize);
            while (subTextPaint.measureText(subText) > maxTextWidth && subSize > 9f) {
                subSize -= 1f;
                subTextPaint.setTextSize(subSize);
            }

            Paint.FontMetrics fm = textPaint.getFontMetrics();
            Paint.FontMetrics subFm = subTextPaint.getFontMetrics();

            float mainHeight = fm.descent - fm.ascent;
            float subHeight = subFm.descent - subFm.ascent;
            float spacing = 4f;
            float totalHeight = mainHeight + subHeight + spacing;

            float mainBaseline = cy - (totalHeight / 2f) - fm.ascent;
            canvas.drawText(mainText, cx, mainBaseline, textPaint);

            float subBaseline = mainBaseline + fm.descent + spacing - subFm.ascent;
            canvas.drawText(subText, cx, subBaseline, subTextPaint);
        } else if (!mainText.isEmpty()) {
            float mainSize = innerRadius * 0.44f;
            textPaint.setTextSize(mainSize);
            while (textPaint.measureText(mainText) > maxTextWidth && mainSize > 12f) {
                mainSize -= 2f;
                textPaint.setTextSize(mainSize);
            }
            Paint.FontMetrics fm = textPaint.getFontMetrics();
            float textY = cy - ((fm.ascent + fm.descent) / 2f);
            canvas.drawText(mainText, cx, textY, textPaint);
        }
    }
}
