package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Rational;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Rational f1317a;

    public final c1 a(float f2, float f3) {
        PointF pointF;
        androidx.camera.view.j jVar = (androidx.camera.view.j) this;
        float[] fArr = {f2, f3};
        synchronized (jVar) {
            try {
                Matrix matrix = jVar.f2011d;
                if (matrix == null) {
                    pointF = androidx.camera.view.j.f2009e;
                } else {
                    matrix.mapPoints(fArr);
                    pointF = new PointF(fArr[0], fArr[1]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        float f4 = pointF.x;
        float f5 = pointF.y;
        Rational rational = this.f1317a;
        c1 c1Var = new c1();
        c1Var.f1314a = f4;
        c1Var.b = f5;
        c1Var.f1315c = rational;
        return c1Var;
    }
}
