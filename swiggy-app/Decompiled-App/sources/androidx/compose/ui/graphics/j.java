package androidx.compose.ui.graphics;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f7118a;
    public int b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Shader f7119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b0 f7120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f7121e;

    public j(Paint paint) {
        this.f7118a = paint;
    }

    public final int a() {
        Paint.Cap strokeCap = this.f7118a.getStrokeCap();
        int i2 = strokeCap == null ? -1 : k.f7123a[strokeCap.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 != 2) {
            return i2 != 3 ? 0 : 2;
        }
        return 1;
    }

    public final int b() {
        Paint.Join strokeJoin = this.f7118a.getStrokeJoin();
        int i2 = strokeJoin == null ? -1 : k.b[strokeJoin.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 != 2) {
            return i2 != 3 ? 0 : 1;
        }
        return 2;
    }

    public final void c(float f2) {
        this.f7118a.setAlpha((int) Math.rint(f2 * 255.0f));
    }

    public final void d(int i2) {
        if (this.b == i2) {
            return;
        }
        this.b = i2;
        int i3 = Build.VERSION.SDK_INT;
        Paint paint = this.f7118a;
        if (i3 >= 29) {
            g.b(paint, i2);
        } else {
            paint.setXfermode(new PorterDuffXfermode(b.p(i2)));
        }
    }

    public final void e(long j2) {
        this.f7118a.setColor(i0.o(j2));
    }

    public final void f(b0 b0Var) {
        this.f7120d = b0Var;
        this.f7118a.setColorFilter(b0Var != null ? b0Var.f7022a : null);
    }

    public final void g(int i2) {
        this.f7118a.setFilterBitmap(!(i2 == 0));
    }

    public final void h(m mVar) {
        this.f7118a.setPathEffect(mVar != null ? mVar.a() : null);
        this.f7121e = mVar;
    }

    public final void i(Shader shader) {
        this.f7119c = shader;
        this.f7118a.setShader(shader);
    }

    public final void j(int i2) {
        Paint.Cap cap;
        if (i2 == 2) {
            cap = Paint.Cap.SQUARE;
        } else if (i2 == 1) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = i2 == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        this.f7118a.setStrokeCap(cap);
    }

    public final void k(int i2) {
        Paint.Join join;
        if (i2 == 0) {
            join = Paint.Join.MITER;
        } else if (i2 == 2) {
            join = Paint.Join.BEVEL;
        } else {
            join = i2 == 1 ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        this.f7118a.setStrokeJoin(join);
    }

    public final void l(float f2) {
        this.f7118a.setStrokeWidth(f2);
    }

    public final void m(int i2) {
        this.f7118a.setStyle(i2 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
