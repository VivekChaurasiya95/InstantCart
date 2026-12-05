package in.swiggy.android.searchresults.utils;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f64124a;
    public final int b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f64125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f64126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Drawable f64127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f64128f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f64129g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f64130h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f64131i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f64132j;

    public a(int i2, float f2, float f3, Drawable drawable, float f4, int i3, int i4, int i5, int i6) {
        this.f64124a = i2;
        this.f64125c = f2;
        this.f64126d = f3;
        this.f64127e = drawable;
        this.f64128f = f4;
        this.f64129g = i3;
        this.f64130h = i4;
        this.f64131i = i5;
        this.f64132j = i6;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f2, int i4, int i5, int i6, Paint paint) {
        canvas.getClass();
        charSequence.getClass();
        paint.getClass();
        Rect rect = new Rect();
        paint.getTextBounds(charSequence.toString(), i2, i3, rect);
        paint.setTextSize(this.f64129g);
        float fWidth = rect.width();
        int i7 = this.f64132j;
        float f3 = this.f64126d;
        int i8 = this.f64131i;
        float f4 = this.f64128f;
        RectF rectF = new RectF(f2 + i7, i4, (f3 * 2.0f) + i7 + f2 + fWidth + i8 + f4, i6);
        int color = paint.getColor();
        paint.setColor(this.f64124a);
        float f5 = this.f64125c;
        canvas.drawRoundRect(rectF, f5, f5, paint);
        int i9 = this.b;
        paint.setColor(i9);
        canvas.drawText(charSequence, i2, i3, f2 + f3 + i7, rectF.centerY() - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        Drawable drawable = this.f64127e;
        if (drawable != null) {
            drawable.setTint(i9);
            float fCenterY = rectF.centerY();
            int i10 = this.f64130h;
            int i11 = (int) (fCenterY - (i10 / 2));
            int i12 = (int) (f2 + i7 + fWidth + f3 + f4);
            drawable.setBounds(i12, i11, i8 + i12, i10 + i11);
            drawable.draw(canvas);
        }
        paint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        paint.getClass();
        charSequence.getClass();
        paint.getTextBounds(charSequence.toString(), i2, i3, new Rect());
        paint.setTextSize(this.f64129g);
        return (int) ((this.f64126d * 2.0f) + paint.measureText(charSequence, i2, i3) + this.f64131i + this.f64128f + this.f64132j);
    }
}
