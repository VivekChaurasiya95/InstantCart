package in.swiggy.android.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

/* JADX INFO: loaded from: classes7.dex */
public final class h extends ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68256a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f68257c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f68258d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f68259e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f68260f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f68261g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f68262h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f68263i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f68264j;

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f2, int i4, int i5, int i6, Paint paint) {
        this.f68259e = i4;
        this.f68260f = i6;
        this.f68261g = f2;
        float fMeasureText = paint.measureText(charSequence, i2, i3) + f2;
        int i7 = this.f68258d;
        this.f68262h = fMeasureText + (i7 * 2);
        Path path = new Path();
        RectF rectF = new RectF(this.f68261g, this.f68259e, this.f68262h, this.f68260f);
        int i8 = this.f68257c;
        int i9 = this.f68263i ? i8 : 0;
        if (!this.f68264j) {
            i8 = 0;
        }
        float f3 = i9;
        float f4 = i8;
        path.addRoundRect(rectF, new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, f3, f4, f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO}, Path.Direction.CW);
        paint.setColor(this.f68256a);
        canvas.drawPath(path, paint);
        paint.setColor(this.b);
        canvas.drawText(charSequence, i2, i3, f2 + i7, i5, paint);
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        return Math.round(paint.measureText(charSequence, i2, i3) + (this.f68258d * 2));
    }
}
