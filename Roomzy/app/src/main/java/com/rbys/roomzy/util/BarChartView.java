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

public class BarChartView extends View {

    public static class BarItem {
        public String label;
        public float value;
        public boolean isHighlighted;

        public BarItem(String label, float value, boolean isHighlighted) {
            this.label = label;
            this.value = value;
            this.isHighlighted = isHighlighted;
        }
    }

    private final List<BarItem> items = new ArrayList<>();
    private final Paint barPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint highlightPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint labelPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF rectF = new RectF();

    public BarChartView(Context context) {
        super(context);
        init();
    }

    public BarChartView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public BarChartView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        barPaint.setColor(Color.parseColor("#93C5FD"));
        barPaint.setStyle(Paint.Style.FILL);

        highlightPaint.setColor(Color.parseColor("#2563EB"));
        highlightPaint.setStyle(Paint.Style.FILL);

        float density = getResources().getDisplayMetrics().density;
        labelPaint.setColor(Color.parseColor("#64748B"));
        labelPaint.setTextAlign(Paint.Align.CENTER);
        labelPaint.setTextSize(density * 11f);
    }

    public void setData(List<BarItem> newItems) {
        this.items.clear();
        if (newItems != null) {
            this.items.addAll(newItems);
        }
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (items.isEmpty()) {
            items.add(new BarItem("T5", 15f, false));
            items.add(new BarItem("T6", 20f, false));
            items.add(new BarItem("T7", 18f, false));
            items.add(new BarItem("T8", 24f, false));
            items.add(new BarItem("T9", 22f, false));
            items.add(new BarItem("T10", 28f, true));
        }

        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) return;

        float maxVal = 1f;
        for (BarItem item : items) {
            if (item.value > maxVal) maxVal = item.value;
        }

        float density = getResources().getDisplayMetrics().density;
        float bottomMargin = density * 22f;
        float chartHeight = height - bottomMargin - (density * 8f);
        int count = items.size();
        float totalSpacing = width * 0.15f;
        float itemWidth = (width - totalSpacing) / count;
        float barWidth = itemWidth * 0.55f;
        float cornerRadius = barWidth / 2f;

        float startX = (width - (count * itemWidth)) / 2f;

        for (int i = 0; i < count; i++) {
            BarItem item = items.get(i);
            float cx = startX + (i * itemWidth) + (itemWidth / 2f);
            float barHeight = Math.max(12f, (item.value / maxVal) * chartHeight);
            float top = height - bottomMargin - barHeight;
            float bottom = height - bottomMargin;

            rectF.set(cx - (barWidth / 2f), top, cx + (barWidth / 2f), bottom);
            canvas.drawRoundRect(rectF, cornerRadius, cornerRadius, item.isHighlighted ? highlightPaint : barPaint);

            canvas.drawText(item.label, cx, height - (density * 5f), labelPaint);
        }
    }
}

