package in.swiggy.android.dls.textview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.style.ImageSpan;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends ImageSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f45204a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f45205c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Drawable drawable, float f2, boolean z) {
        super(drawable, 1);
        drawable.getClass();
        this.f45204a = drawable;
        this.b = f2;
        this.f45205c = z;
    }

    @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f2, int i4, int i5, int i6, Paint paint) {
        int iHeight;
        canvas.getClass();
        paint.getClass();
        canvas.save();
        Drawable drawable = this.f45204a;
        int iHeight2 = (int) (drawable.getBounds().height() * this.b);
        if (this.f45205c) {
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            int i7 = fontMetricsInt.descent;
            iHeight = ((i5 + i7) - ((i7 - fontMetricsInt.ascent) / 2)) - (drawable.getBounds().height() / 2);
        } else {
            iHeight = (i5 - drawable.getBounds().bottom) + iHeight2;
        }
        canvas.translate(f2, iHeight);
        drawable.draw(canvas);
        canvas.restore();
    }
}
