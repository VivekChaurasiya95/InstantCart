package coil.compose;

import android.os.SystemClock;
import androidx.appcompat.app.v;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import androidx.compose.ui.graphics.b0;

/* JADX INFO: loaded from: classes3.dex */
public final class p extends androidx.compose.ui.graphics.painter.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.ui.graphics.painter.c f13103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.graphics.painter.c f13104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.ui.layout.p f13105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f13106i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f13107j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f13110m;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final h1 f13108k = t.p(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f13109l = -1;
    public final h1 n = t.p(Float.valueOf(1.0f));
    public final h1 o = t.p(null);

    public p(androidx.compose.ui.graphics.painter.c cVar, androidx.compose.ui.graphics.painter.c cVar2, androidx.compose.ui.layout.p pVar, int i2, boolean z) {
        this.f13103f = cVar;
        this.f13104g = cVar2;
        this.f13105h = pVar;
        this.f13106i = i2;
        this.f13107j = z;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean a(float f2) {
        ((w2) this.n).setValue(Float.valueOf(f2));
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean c(b0 b0Var) {
        ((w2) this.o).setValue(b0Var);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final long i() {
        androidx.compose.ui.graphics.painter.c cVar = this.f13103f;
        androidx.compose.ui.geometry.e eVar = cVar == null ? null : new androidx.compose.ui.geometry.e(cVar.i());
        long j2 = eVar == null ? 0L : eVar.f7003a;
        androidx.compose.ui.graphics.painter.c cVar2 = this.f13104g;
        androidx.compose.ui.geometry.e eVar2 = cVar2 != null ? new androidx.compose.ui.geometry.e(cVar2.i()) : null;
        long j3 = eVar2 != null ? eVar2.f7003a : 0L;
        boolean z = j2 != 9205357640488583168L;
        boolean z2 = j3 != 9205357640488583168L;
        if (z && z2) {
            return com.bumptech.glide.e.d(Math.max(androidx.compose.ui.geometry.e.d(j2), androidx.compose.ui.geometry.e.d(j3)), Math.max(androidx.compose.ui.geometry.e.b(j2), androidx.compose.ui.geometry.e.b(j3)));
        }
        return 9205357640488583168L;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final void j(androidx.compose.ui.graphics.drawscope.d dVar) {
        boolean z = this.f13110m;
        h1 h1Var = this.n;
        androidx.compose.ui.graphics.painter.c cVar = this.f13104g;
        if (z) {
            k(dVar, cVar, ((Number) ((w2) h1Var).getValue()).floatValue());
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f13109l == -1) {
            this.f13109l = jUptimeMillis;
        }
        float f2 = (jUptimeMillis - this.f13109l) / this.f13106i;
        float fFloatValue = ((Number) ((w2) h1Var).getValue()).floatValue() * kotlin.ranges.r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        float fFloatValue2 = this.f13107j ? ((Number) ((w2) h1Var).getValue()).floatValue() - fFloatValue : ((Number) ((w2) h1Var).getValue()).floatValue();
        this.f13110m = f2 >= 1.0f;
        k(dVar, this.f13103f, fFloatValue2);
        k(dVar, cVar, fFloatValue);
        if (this.f13110m) {
            this.f13103f = null;
        } else {
            w2 w2Var = (w2) this.f13108k;
            w2Var.setValue(Integer.valueOf(((Number) w2Var.getValue()).intValue() + 1));
        }
    }

    public final void k(androidx.compose.ui.graphics.drawscope.d dVar, androidx.compose.ui.graphics.painter.c cVar, float f2) {
        if (cVar == null || f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        long jH = dVar.h();
        long jI = cVar.i();
        long jI0 = (jI == 9205357640488583168L || androidx.compose.ui.geometry.e.e(jI) || jH == 9205357640488583168L || androidx.compose.ui.geometry.e.e(jH)) ? jH : com.google.android.gms.dynamite.f.I0(jI, this.f13105h.a(jI, jH));
        h1 h1Var = this.o;
        if (jH == 9205357640488583168L || androidx.compose.ui.geometry.e.e(jH)) {
            cVar.e(dVar, jI0, f2, (b0) ((w2) h1Var).getValue());
            return;
        }
        float fD = (androidx.compose.ui.geometry.e.d(jH) - androidx.compose.ui.geometry.e.d(jI0)) / 2.0f;
        float fB = (androidx.compose.ui.geometry.e.b(jH) - androidx.compose.ui.geometry.e.b(jI0)) / 2.0f;
        ((v) dVar.x0().b).q(fD, fB, fD, fB);
        cVar.e(dVar, jI0, f2, (b0) ((w2) h1Var).getValue());
        v vVar = (v) dVar.x0().b;
        float f3 = -fD;
        float f4 = -fB;
        vVar.q(f3, f4, f3, f4);
    }
}
