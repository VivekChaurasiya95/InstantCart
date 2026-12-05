package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: loaded from: classes.dex */
public final class c implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f7024a = d.f7078a;
    public Rect b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f7025c;

    @Override // androidx.compose.ui.graphics.y
    public final void a() {
        this.f7024a.restore();
    }

    @Override // androidx.compose.ui.graphics.y
    public final void b(l lVar) {
        Canvas canvas = this.f7024a;
        if (lVar instanceof l) {
            canvas.clipPath(lVar.f7125a, Region.Op.INTERSECT);
        } else {
            kotlinx.io.a.y("Unable to obtain android.graphics.Path");
        }
    }

    @Override // androidx.compose.ui.graphics.y
    public final void c(float f2, float f3) {
        this.f7024a.scale(f2, f3);
    }

    @Override // androidx.compose.ui.graphics.y
    public final void d(i iVar, j jVar) {
        this.f7024a.drawBitmap(androidx.compose.ui.autofill.s.a(iVar), Float.intBitsToFloat(0), Float.intBitsToFloat(0), jVar.f7118a);
    }

    @Override // androidx.compose.ui.graphics.y
    public final void f(float f2, float f3, float f4, float f5, int i2) {
        this.f7024a.clipRect(f2, f3, f4, f5, i2 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // androidx.compose.ui.graphics.y
    public final void g(float f2, float f3) {
        this.f7024a.translate(f2, f3);
    }

    @Override // androidx.compose.ui.graphics.y
    public final void h() {
        in.swiggy.android.widget.grid.meals.view.di.a.k(this.f7024a, true);
    }

    @Override // androidx.compose.ui.graphics.y
    public final void i(float f2) {
        this.f7024a.rotate(f2);
    }

    @Override // androidx.compose.ui.graphics.y
    public final void j() {
        in.swiggy.android.widget.grid.meals.view.di.a.k(this.f7024a, false);
    }

    @Override // androidx.compose.ui.graphics.y
    public final void k(float f2, float f3, float f4, float f5, float f6, float f7, j jVar) {
        this.f7024a.drawArc(f2, f3, f4, f5, f6, f7, false, jVar.f7118a);
    }

    @Override // androidx.compose.ui.graphics.y
    public final void l(float[] fArr) {
        if (in.swiggy.android.feature.logout.a.K(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        i0.m(matrix, fArr);
        this.f7024a.concat(matrix);
    }

    @Override // androidx.compose.ui.graphics.y
    public final void m(long j2, long j3, j jVar) {
        this.f7024a.drawLine(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), jVar.f7118a);
    }

    @Override // androidx.compose.ui.graphics.y
    public final void n(androidx.compose.ui.geometry.c cVar, j jVar) {
        this.f7024a.saveLayer(cVar.f6993a, cVar.b, cVar.f6994c, cVar.f6995d, jVar.f7118a, 31);
    }

    @Override // androidx.compose.ui.graphics.y
    public final void o(float f2, float f3, float f4, float f5, j jVar) {
        this.f7024a.drawRect(f2, f3, f4, f5, com.facebook.appevents.c.y(jVar));
    }

    @Override // androidx.compose.ui.graphics.y
    public final void p(i iVar, long j2, long j3, long j4, j jVar) {
        if (this.b == null) {
            this.b = new Rect();
            this.f7025c = new Rect();
        }
        Canvas canvas = this.f7024a;
        Bitmap bitmapA = androidx.compose.ui.autofill.s.a(iVar);
        Rect rect = this.b;
        rect.getClass();
        int i2 = (int) (j2 >> 32);
        rect.left = i2;
        int i3 = (int) (j2 & 4294967295L);
        rect.top = i3;
        rect.right = i2 + ((int) (j3 >> 32));
        rect.bottom = i3 + ((int) (j3 & 4294967295L));
        Rect rect2 = this.f7025c;
        rect2.getClass();
        rect2.left = 0;
        rect2.top = 0;
        rect2.right = (int) (j4 >> 32);
        rect2.bottom = (int) (j4 & 4294967295L);
        canvas.drawBitmap(bitmapA, rect, rect2, jVar.f7118a);
    }

    @Override // androidx.compose.ui.graphics.y
    public final void q(float f2, long j2, j jVar) {
        this.f7024a.drawCircle(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), f2, jVar.f7118a);
    }

    @Override // androidx.compose.ui.graphics.y
    public final void r(l lVar, j jVar) {
        Canvas canvas = this.f7024a;
        if (lVar instanceof l) {
            canvas.drawPath(lVar.f7125a, com.facebook.appevents.c.y(jVar));
        } else {
            kotlinx.io.a.y("Unable to obtain android.graphics.Path");
        }
    }

    @Override // androidx.compose.ui.graphics.y
    public final void s(float f2, float f3, float f4, float f5, float f6, float f7, j jVar) {
        this.f7024a.drawRoundRect(f2, f3, f4, f5, f6, f7, jVar.f7118a);
    }

    @Override // androidx.compose.ui.graphics.y
    public final void save() {
        this.f7024a.save();
    }
}
