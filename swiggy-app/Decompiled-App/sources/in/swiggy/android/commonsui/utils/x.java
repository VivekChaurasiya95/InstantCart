package in.swiggy.android.commonsui.utils;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes4.dex */
public final class x extends ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f32684a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f32685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f32686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f32687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f32689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f32690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f32691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RectF f32692j;

    public x(int i2, int i3, int i4, int i5, int i6) {
        this.f32684a = i3;
        this.b = i2;
        this.f32685c = i4;
        this.f32686d = i5;
        this.f32687e = i6;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f2, int i4, int i5, int i6, Paint paint) {
        canvas.getClass();
        charSequence.getClass();
        paint.getClass();
        this.f32688f = i4;
        this.f32689g = i5 + this.f32686d;
        this.f32690h = f2;
        float fMeasureText = paint.measureText(charSequence, i2, i3) + f2;
        int i7 = this.f32687e;
        this.f32691i = fMeasureText + (i7 * 2);
        this.f32692j = new RectF(this.f32690h, this.f32688f, this.f32691i, this.f32689g);
        paint.setColor(this.f32684a);
        RectF rectF = this.f32692j;
        rectF.getClass();
        int i8 = this.f32685c;
        canvas.drawRoundRect(rectF, i8, i8, paint);
        paint.setColor(this.b);
        RectF rectF2 = this.f32692j;
        rectF2.getClass();
        float fHeight = rectF2.height() / 2.0f;
        Rect rect = new Rect();
        paint.getTextBounds(charSequence.toString(), i2, i3, rect);
        canvas.drawText(charSequence, i2, i3, f2 + i7, (rect.height() / 2.0f) + fHeight, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        paint.getClass();
        charSequence.getClass();
        return Math.round(paint.measureText(charSequence, i2, i3) + (this.f32687e * 2));
    }
}
