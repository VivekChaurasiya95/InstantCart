package in.swiggy.android.widget.commons.tabs;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69627a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f69628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f69629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f69630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f69631f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f69632g = new Path();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f69633h = new Path();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f69634i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f69635j;

    public a(int i2, int i3, float f2, float f3, float f4, int[] iArr, boolean z) {
        this.f69627a = i3;
        this.b = f2;
        this.f69628c = f3;
        this.f69629d = f4;
        this.f69630e = iArr;
        this.f69631f = z;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(i2);
        this.f69634i = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(i3);
        paint2.setStrokeWidth(f4);
        this.f69635j = paint2;
    }

    public static void a(Path path, float f2, float f3, float f4, float f5, float f6, float f7, boolean z) {
        float f8 = f5 - f3;
        float f9 = b.DEFAULT_ASPECT_RATIO;
        if (f8 < b.DEFAULT_ASPECT_RATIO) {
            f8 = 0.0f;
        }
        float f10 = f2 + f6;
        float f11 = f4 - f6;
        if (f8 > b.DEFAULT_ASPECT_RATIO) {
            float f12 = (f6 * f7) / f8;
            if (f12 <= f6) {
                f6 = f12;
            }
            f9 = f6;
        }
        path.moveTo(f2, f5);
        float f13 = f3 + f7;
        path.lineTo(f10 - f9, f13);
        path.quadTo(f10, f3, f10 + f7, f3);
        path.lineTo(f11 - f7, f3);
        path.quadTo(f11, f3, f9 + f11, f13);
        path.lineTo(f4, f5);
        if (z) {
            path.close();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.getClass();
        canvas.drawPath(this.f69632g, this.f69634i);
        if (this.f69629d > b.DEFAULT_ASPECT_RATIO) {
            if (this.f69630e == null && this.f69627a == 0) {
                return;
            }
            canvas.drawPath(this.f69633h, this.f69635j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        rect.getClass();
        super.onBoundsChange(rect);
        float fWidth = rect.width();
        float fHeight = rect.height();
        Path path = this.f69632g;
        path.reset();
        Path path2 = this.f69633h;
        path2.reset();
        if (fWidth > b.DEFAULT_ASPECT_RATIO && fHeight > b.DEFAULT_ASPECT_RATIO) {
            float f2 = this.b;
            if (f2 < b.DEFAULT_ASPECT_RATIO) {
                f2 = 0.0f;
            }
            float f3 = fWidth / 2.0f;
            float f4 = f2 > f3 ? f3 : f2;
            float f5 = fWidth - f4;
            float f6 = fHeight / 2.0f;
            float f7 = this.f69628c;
            if (f7 <= f6) {
                f6 = f7;
            }
            float f8 = (f5 - f4) / 2.0f;
            if (f6 > f8) {
                f6 = f8;
            }
            float f9 = f6 < b.DEFAULT_ASPECT_RATIO ? 0.0f : f6;
            a(path, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, fWidth, fHeight, f4, f9, true);
            float f10 = this.f69629d / 2.0f;
            if (f10 <= b.DEFAULT_ASPECT_RATIO) {
                a(path2, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, fWidth, fHeight, f4, f9, false);
            } else {
                float f11 = f10 * 2.0f;
                float f12 = fWidth - f11;
                if (f12 < b.DEFAULT_ASPECT_RATIO) {
                    f12 = 0.0f;
                }
                float f13 = fHeight - f11;
                if (f13 < b.DEFAULT_ASPECT_RATIO) {
                    f13 = 0.0f;
                }
                float f14 = f12 / 2.0f;
                if (f4 > f14) {
                    f4 = f14;
                }
                float f15 = f4 < b.DEFAULT_ASPECT_RATIO ? 0.0f : f4;
                float f16 = f10 + f15;
                float f17 = fWidth - f10;
                float f18 = f17 - f15;
                float f19 = f13 / 2.0f;
                if (f9 > f19) {
                    f9 = f19;
                }
                float f20 = (f18 - f16) / 2.0f;
                if (f9 > f20) {
                    f9 = f20;
                }
                a(path2, f10, f10, f17, fHeight - f10, f15, f9 < b.DEFAULT_ASPECT_RATIO ? 0.0f : f9, false);
            }
        }
        Paint paint = this.f69635j;
        int[] iArr = this.f69630e;
        if (iArr == null) {
            paint.setShader(null);
        } else {
            float[] fArr = this.f69631f ? new float[]{b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, fWidth, fHeight} : new float[]{fWidth, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, fHeight};
            paint.setShader(new LinearGradient(fArr[0], fArr[1], fArr[2], fArr[3], iArr, new float[]{b.DEFAULT_ASPECT_RATIO, 0.45f, 1.0f}, Shader.TileMode.CLAMP));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f69634i.setAlpha(i2);
        this.f69635j.setAlpha(i2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f69634i.setColorFilter(colorFilter);
        this.f69635j.setColorFilter(colorFilter);
    }
}
