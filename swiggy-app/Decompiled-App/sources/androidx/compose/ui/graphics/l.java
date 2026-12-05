package androidx.compose.ui.graphics;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f7125a;
    public RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f7126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Matrix f7127d;

    public l(Path path) {
        this.f7125a = path;
    }

    public static void c(l lVar, androidx.compose.ui.geometry.c cVar) {
        Path$Direction path$Direction = Path$Direction.CounterClockwise;
        float f2 = cVar.f6993a;
        float f3 = cVar.f6995d;
        float f4 = cVar.f6994c;
        float f5 = cVar.b;
        if (Float.isNaN(f2) || Float.isNaN(f5) || Float.isNaN(f4) || Float.isNaN(f3)) {
            p.c("Invalid rectangle, make sure no value is NaN");
        }
        if (lVar.b == null) {
            lVar.b = new RectF();
        }
        RectF rectF = lVar.b;
        rectF.getClass();
        rectF.set(f2, f5, f4, f3);
        Path path = lVar.f7125a;
        RectF rectF2 = lVar.b;
        rectF2.getClass();
        path.addRect(rectF2, p.b(path$Direction));
    }

    public static void d(l lVar, androidx.compose.ui.geometry.d dVar) {
        Path$Direction path$Direction = Path$Direction.CounterClockwise;
        if (lVar.b == null) {
            lVar.b = new RectF();
        }
        RectF rectF = lVar.b;
        rectF.getClass();
        float f2 = dVar.f6996a;
        long j2 = dVar.f7002h;
        long j3 = dVar.f7001g;
        long j4 = dVar.f7000f;
        long j5 = dVar.f6999e;
        rectF.set(f2, dVar.b, dVar.f6997c, dVar.f6998d);
        if (lVar.f7126c == null) {
            lVar.f7126c = new float[8];
        }
        float[] fArr = lVar.f7126c;
        fArr.getClass();
        fArr[0] = Float.intBitsToFloat((int) (j5 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j5 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        Path path = lVar.f7125a;
        RectF rectF2 = lVar.b;
        rectF2.getClass();
        float[] fArr2 = lVar.f7126c;
        fArr2.getClass();
        path.addRoundRect(rectF2, fArr2, p.b(path$Direction));
    }

    public final void a(l lVar, long j2) {
        this.f7125a.addPath(lVar.f7125a, Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public final void e() {
        this.f7125a.close();
    }

    public final void f(float f2, float f3, float f4, float f5, float f6, float f7) {
        this.f7125a.cubicTo(f2, f3, f4, f5, f6, f7);
    }

    public final androidx.compose.ui.geometry.c g() {
        if (this.b == null) {
            this.b = new RectF();
        }
        RectF rectF = this.b;
        rectF.getClass();
        this.f7125a.computeBounds(rectF, true);
        return new androidx.compose.ui.geometry.c(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final void h(float f2, float f3) {
        this.f7125a.lineTo(f2, f3);
    }

    public final void i(float f2, float f3) {
        this.f7125a.moveTo(f2, f3);
    }

    public final boolean j(l lVar, l lVar2, int i2) {
        Path.Op op;
        if (in.swiggy.android.widget.grid.rxcards.view.di.b.C(i2, 0)) {
            op = Path.Op.DIFFERENCE;
        } else if (in.swiggy.android.widget.grid.rxcards.view.di.b.C(i2, 1)) {
            op = Path.Op.INTERSECT;
        } else if (in.swiggy.android.widget.grid.rxcards.view.di.b.C(i2, 4)) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = in.swiggy.android.widget.grid.rxcards.view.di.b.C(i2, 2) ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(lVar instanceof l)) {
            kotlinx.io.a.y("Unable to obtain android.graphics.Path");
            return false;
        }
        Path path = lVar.f7125a;
        if (lVar2 instanceof l) {
            return this.f7125a.op(path, lVar2.f7125a, op);
        }
        kotlinx.io.a.y("Unable to obtain android.graphics.Path");
        return false;
    }

    public final void k(float f2, float f3, float f4, float f5) {
        this.f7125a.quadTo(f2, f3, f4, f5);
    }

    public final void l() {
        this.f7125a.reset();
    }

    public final void m(int i2) {
        this.f7125a.setFillType(i2 == 1 ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    public final void n(long j2) {
        Matrix matrix = this.f7127d;
        if (matrix == null) {
            this.f7127d = new Matrix();
        } else {
            matrix.reset();
        }
        Matrix matrix2 = this.f7127d;
        matrix2.getClass();
        matrix2.setTranslate(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
        Matrix matrix3 = this.f7127d;
        matrix3.getClass();
        this.f7125a.transform(matrix3);
    }
}
