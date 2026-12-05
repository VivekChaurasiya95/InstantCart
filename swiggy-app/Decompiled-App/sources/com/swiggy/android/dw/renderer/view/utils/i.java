package com.swiggy.android.dw.renderer.view.utils;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends ImageSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25831a;
    public final int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Drawable drawable, int i2, int i3) {
        super(drawable);
        drawable.getClass();
        this.f25831a = i2;
        this.b = i3;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f2, int i4, int i5, int i6, Paint paint) {
        canvas.getClass();
        charSequence.getClass();
        paint.getClass();
        Drawable drawable = getDrawable();
        canvas.save();
        Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
        canvas.translate(f2, in.swiggy.android.widget.griddishfirst.view.di.a.I(this.f25831a, fontMetricsInt.ascent, fontMetricsInt.descent, drawable.getBounds().bottom - drawable.getBounds().top, this.b) + i5);
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        paint.getClass();
        charSequence.getClass();
        Rect bounds = getDrawable().getBounds();
        bounds.getClass();
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt2 = paint.getFontMetricsInt();
            int i4 = bounds.bottom - bounds.top;
            int I = in.swiggy.android.widget.griddishfirst.view.di.a.I(this.f25831a, fontMetricsInt2.ascent, fontMetricsInt2.descent, i4, this.b);
            int iMin = Math.min(fontMetricsInt2.ascent, I);
            int iMax = Math.max(fontMetricsInt2.descent, I + i4);
            fontMetricsInt.ascent = iMin;
            fontMetricsInt.top = iMin;
            fontMetricsInt.descent = iMax;
            fontMetricsInt.bottom = iMax;
        }
        return bounds.right;
    }
}
