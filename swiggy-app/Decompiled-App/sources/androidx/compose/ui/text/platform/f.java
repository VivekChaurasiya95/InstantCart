package androidx.compose.ui.text.platform;

import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import androidx.compose.runtime.t;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.b1;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.w;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.graphics.y0;
import androidx.work.impl.model.p;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f extends TextPaint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.graphics.j f8582a;
    public androidx.compose.ui.text.style.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y0 f8584d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a0 f8585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public w f8586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.compose.runtime.a0 f8587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.compose.ui.geometry.e f8588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public androidx.compose.ui.graphics.drawscope.e f8589i;

    public final androidx.compose.ui.graphics.j a() {
        androidx.compose.ui.graphics.j jVar = this.f8582a;
        if (jVar != null) {
            return jVar;
        }
        androidx.compose.ui.graphics.j jVar2 = new androidx.compose.ui.graphics.j(this);
        this.f8582a = jVar2;
        return jVar2;
    }

    public final void b(int i2) {
        if (i2 == this.f8583c) {
            return;
        }
        a().d(i2);
        this.f8583c = i2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:24:0x0046  */
    public final void c(w wVar, long j2, float f2) {
        boolean z;
        if (wVar == null) {
            this.f8587g = null;
            this.f8586f = null;
            this.f8588h = null;
            setShader(null);
            return;
        }
        if (wVar instanceof b1) {
            d(in.swiggy.android.widget.grid.meals.view.di.a.z(((b1) wVar).f7023a, f2));
            return;
        }
        if (!(wVar instanceof x0)) {
            p.j();
            return;
        }
        if (Intrinsics.e(this.f8586f, wVar)) {
            androidx.compose.ui.geometry.e eVar = this.f8588h;
            if (!(eVar == null ? false : androidx.compose.ui.geometry.e.a(eVar.f7003a, j2))) {
                if (j2 != 9205357640488583168L) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    this.f8586f = wVar;
                    this.f8588h = new androidx.compose.ui.geometry.e(j2);
                    this.f8587g = t.h(new e(wVar, j2, 0));
                }
            }
        } else {
            if (j2 != 9205357640488583168L) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.f8586f = wVar;
                this.f8588h = new androidx.compose.ui.geometry.e(j2);
                this.f8587g = t.h(new e(wVar, j2, 0));
            }
        }
        androidx.compose.ui.graphics.j jVarA = a();
        androidx.compose.runtime.a0 a0Var = this.f8587g;
        jVarA.i(a0Var != null ? (Shader) a0Var.getValue() : null);
        this.f8585e = null;
        in.swiggy.android.swiggylynx.utils.f.L(this, f2);
    }

    public final void d(long j2) {
        a0 a0Var = this.f8585e;
        if (a0Var == null ? false : a0.d(a0Var.f7017a, j2)) {
            return;
        }
        if (j2 != 16) {
            this.f8585e = new a0(j2);
            setColor(i0.o(j2));
            this.f8587g = null;
            this.f8586f = null;
            this.f8588h = null;
            setShader(null);
        }
    }

    public final void e(androidx.compose.ui.graphics.drawscope.e eVar) {
        if (eVar == null || Intrinsics.e(this.f8589i, eVar)) {
            return;
        }
        this.f8589i = eVar;
        if (eVar.equals(androidx.compose.ui.graphics.drawscope.g.f7088a)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(eVar instanceof androidx.compose.ui.graphics.drawscope.h)) {
            p.j();
            return;
        }
        a().m(1);
        androidx.compose.ui.graphics.drawscope.h hVar = (androidx.compose.ui.graphics.drawscope.h) eVar;
        a().l(hVar.f7089a);
        androidx.compose.ui.graphics.j jVarA = a();
        jVarA.f7118a.setStrokeMiter(hVar.b);
        a().k(hVar.f7091d);
        a().j(hVar.f7090c);
        a().h(hVar.f7092e);
    }

    public final void f(y0 y0Var) {
        if (y0Var == null || Intrinsics.e(this.f8584d, y0Var)) {
            return;
        }
        this.f8584d = y0Var;
        if (y0Var.equals(y0.f7445d)) {
            clearShadowLayer();
            return;
        }
        y0 y0Var2 = this.f8584d;
        float f2 = y0Var2.f7447c;
        if (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f2 = Float.MIN_VALUE;
        }
        setShadowLayer(f2, Float.intBitsToFloat((int) (y0Var2.b >> 32)), Float.intBitsToFloat((int) (this.f8584d.b & 4294967295L)), i0.o(this.f8584d.f7446a));
    }

    public final void g(androidx.compose.ui.text.style.k kVar) {
        if (kVar == null || Intrinsics.e(this.b, kVar)) {
            return;
        }
        this.b = kVar;
        int i2 = kVar.f8662a;
        setUnderlineText((i2 | 1) == i2);
        int i3 = this.b.f8662a;
        setStrikeThruText((i3 | 2) == i3);
    }
}
