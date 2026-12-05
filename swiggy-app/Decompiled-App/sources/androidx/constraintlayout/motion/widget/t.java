package androidx.constraintlayout.motion.widget;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float[] f9390a;
    public final int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f9391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Path f9392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f9393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f9394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f9395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f9396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f9397i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f9398j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9399k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rect f9400l = new Rect();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f9401m = 1;
    public final /* synthetic */ MotionLayout n;

    public t(MotionLayout motionLayout) {
        this.n = motionLayout;
        Paint paint = new Paint();
        this.f9393e = paint;
        paint.setAntiAlias(true);
        paint.setColor(-21965);
        paint.setStrokeWidth(2.0f);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = new Paint();
        this.f9394f = paint2;
        paint2.setAntiAlias(true);
        paint2.setColor(-2067046);
        paint2.setStrokeWidth(2.0f);
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f9395g = paint3;
        paint3.setAntiAlias(true);
        paint3.setColor(-13391360);
        paint3.setStrokeWidth(2.0f);
        paint3.setStyle(style);
        Paint paint4 = new Paint();
        this.f9396h = paint4;
        paint4.setAntiAlias(true);
        paint4.setColor(-13391360);
        paint4.setTextSize(motionLayout.getContext().getResources().getDisplayMetrics().density * 12.0f);
        this.f9398j = new float[8];
        Paint paint5 = new Paint();
        this.f9397i = paint5;
        paint5.setAntiAlias(true);
        paint3.setPathEffect(new DashPathEffect(new float[]{4.0f, 8.0f}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.f9391c = new float[100];
        this.b = new int[50];
    }

    public final void a(Canvas canvas, int i2, int i3, p pVar) {
        Canvas canvas2;
        int width;
        int height;
        float f2;
        Paint paint = this.f9395g;
        int[] iArr = this.b;
        boolean z = false;
        int i4 = 4;
        if (i2 == 4) {
            int i5 = 0;
            boolean z2 = false;
            boolean z3 = false;
            while (i5 < this.f9399k) {
                int i6 = iArr[i5];
                boolean z4 = z2;
                if (i6 == 1) {
                    z4 = true;
                }
                if (i6 == 0) {
                    z3 = true;
                }
                i5++;
                z2 = z4;
                z3 = z3;
            }
            if (z2) {
                float[] fArr = this.f9390a;
                canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], paint);
            }
            if (z3) {
                b(canvas);
            }
        }
        if (i2 == 2) {
            float[] fArr2 = this.f9390a;
            float f3 = fArr2[0];
            float f4 = fArr2[1];
            float f5 = fArr2[fArr2.length - 2];
            float f6 = fArr2[fArr2.length - 1];
            canvas2 = canvas;
            canvas2.drawLine(f3, f4, f5, f6, paint);
        } else {
            canvas2 = canvas;
        }
        if (i2 == 3) {
            b(canvas);
        }
        canvas2.drawLines(this.f9390a, this.f9393e);
        View view = pVar.b;
        if (view != null) {
            width = view.getWidth();
            height = pVar.b.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        int i7 = 1;
        while (i7 < i3 - 1) {
            if (i2 != i4 || iArr[i7 - 1] != 0) {
                int i8 = i7 * 2;
                float[] fArr3 = this.f9391c;
                float f7 = fArr3[i8];
                float f8 = fArr3[i8 + 1];
                this.f9392d.reset();
                this.f9392d.moveTo(f7, f8 + 10.0f);
                this.f9392d.lineTo(f7 + 10.0f, f8);
                this.f9392d.lineTo(f7, f8 - 10.0f);
                this.f9392d.lineTo(f7 - 10.0f, f8);
                this.f9392d.close();
                int i9 = i7 - 1;
                Paint paint2 = this.f9397i;
                if (i2 == i4) {
                    int i10 = iArr[i9];
                    if (i10 == 1) {
                        d(canvas2, f7 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f8 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    } else if (i10 == 0) {
                        c(canvas2, f7 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f8 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    } else {
                        if (i10 == 2) {
                            f2 = f8;
                            e(canvas2, f7 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height);
                        }
                        canvas2.drawPath(this.f9392d, paint2);
                    }
                    f2 = f8;
                    canvas2.drawPath(this.f9392d, paint2);
                } else {
                    f2 = f8;
                }
                if (i2 == 2) {
                    d(canvas2, f7 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                if (i2 == 3) {
                    c(canvas2, f7 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                }
                if (i2 == 6) {
                    e(canvas2, f7 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2 - in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, width, height);
                }
                canvas2.drawPath(this.f9392d, paint2);
            }
            i7++;
            z = z;
            i4 = 4;
        }
        boolean z5 = z;
        float[] fArr4 = this.f9390a;
        if (fArr4.length > 1) {
            float f9 = fArr4[z5 ? 1 : 0];
            float f10 = fArr4[1];
            Paint paint3 = this.f9394f;
            canvas2.drawCircle(f9, f10, 8.0f, paint3);
            float[] fArr5 = this.f9390a;
            canvas2.drawCircle(fArr5[fArr5.length - 2], fArr5[fArr5.length - 1], 8.0f, paint3);
        }
    }

    public final void b(Canvas canvas) {
        float[] fArr = this.f9390a;
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[fArr.length - 2];
        float f5 = fArr[fArr.length - 1];
        float fMin = Math.min(f2, f4);
        float fMax = Math.max(f3, f5);
        float fMax2 = Math.max(f2, f4);
        float fMax3 = Math.max(f3, f5);
        Paint paint = this.f9395g;
        canvas.drawLine(fMin, fMax, fMax2, fMax3, paint);
        canvas.drawLine(Math.min(f2, f4), Math.min(f3, f5), Math.min(f2, f4), Math.max(f3, f5), paint);
    }

    public final void c(Canvas canvas, float f2, float f3) {
        float[] fArr = this.f9390a;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[fArr.length - 2];
        float f7 = fArr[fArr.length - 1];
        float fMin = Math.min(f4, f6);
        float fMax = Math.max(f5, f7);
        float fMin2 = f2 - Math.min(f4, f6);
        float fMax2 = Math.max(f5, f7) - f3;
        String str = "" + (((int) (((double) ((fMin2 * 100.0f) / Math.abs(f6 - f4))) + 0.5d)) / 100.0f);
        int length = str.length();
        Paint paint = this.f9396h;
        Rect rect = this.f9400l;
        paint.getTextBounds(str, 0, length, rect);
        canvas.drawText(str, ((fMin2 / 2.0f) - (rect.width() / 2)) + fMin, f3 - 20.0f, paint);
        float fMin3 = Math.min(f4, f6);
        Paint paint2 = this.f9395g;
        canvas.drawLine(f2, f3, fMin3, f3, paint2);
        String str2 = "" + (((int) (((double) ((fMax2 * 100.0f) / Math.abs(f7 - f5))) + 0.5d)) / 100.0f);
        paint.getTextBounds(str2, 0, str2.length(), rect);
        canvas.drawText(str2, f2 + 5.0f, fMax - ((fMax2 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f2, f3, f2, Math.max(f5, f7), paint2);
    }

    public final void d(Canvas canvas, float f2, float f3) {
        float[] fArr = this.f9390a;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[fArr.length - 2];
        float f7 = fArr[fArr.length - 1];
        float fHypot = (float) Math.hypot(f4 - f6, f5 - f7);
        float f8 = f6 - f4;
        float f9 = f7 - f5;
        float f10 = (((f3 - f5) * f9) + ((f2 - f4) * f8)) / (fHypot * fHypot);
        float f11 = (f8 * f10) + f4;
        float f12 = (f10 * f9) + f5;
        Path path = new Path();
        path.moveTo(f2, f3);
        path.lineTo(f11, f12);
        float fHypot2 = (float) Math.hypot(f11 - f2, f12 - f3);
        String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
        int length = str.length();
        Paint paint = this.f9396h;
        Rect rect = this.f9400l;
        paint.getTextBounds(str, 0, length, rect);
        canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (rect.width() / 2), -20.0f, paint);
        canvas.drawLine(f2, f3, f11, f12, this.f9395g);
    }

    public final void e(Canvas canvas, float f2, float f3, int i2, int i3) {
        StringBuilder sb = new StringBuilder("");
        MotionLayout motionLayout = this.n;
        sb.append(((int) (((double) (((f2 - (i2 / 2)) * 100.0f) / (motionLayout.getWidth() - i2))) + 0.5d)) / 100.0f);
        String string = sb.toString();
        int length = string.length();
        Paint paint = this.f9396h;
        Rect rect = this.f9400l;
        paint.getTextBounds(string, 0, length, rect);
        canvas.drawText(string, ((f2 / 2.0f) - (rect.width() / 2)) + in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3 - 20.0f, paint);
        float fMin = Math.min(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        Paint paint2 = this.f9395g;
        canvas.drawLine(f2, f3, fMin, f3, paint2);
        String str = "" + (((int) (((double) (((f3 - (i3 / 2)) * 100.0f) / (motionLayout.getHeight() - i3))) + 0.5d)) / 100.0f);
        paint.getTextBounds(str, 0, str.length(), rect);
        canvas.drawText(str, f2 + 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO - ((f3 / 2.0f) - (rect.height() / 2)), paint);
        canvas.drawLine(f2, f3, f2, Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f), paint2);
    }
}
