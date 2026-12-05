package coil3.compose;

import androidx.appcompat.app.v;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import androidx.compose.ui.graphics.b0;
import kotlin.ranges.r;
import kotlin.time.TimeMark;
import kotlin.time.t;
import kotlin.time.u;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends androidx.compose.ui.graphics.painter.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.ui.graphics.painter.c f13509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.layout.p f13510g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f13511h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f13512i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f13513j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final g1 f13514k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TimeMark f13515l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f13516m;
    public float n;
    public b0 o;
    public androidx.compose.ui.graphics.painter.c p;
    public final long q;

    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    public n(androidx.compose.ui.graphics.painter.c cVar, androidx.compose.ui.graphics.painter.c cVar2, androidx.compose.ui.layout.p pVar, long j2, boolean z, boolean z2) {
        t tVar = t.f87594a;
        this.f13509f = cVar2;
        this.f13510g = pVar;
        this.f13511h = j2;
        this.f13512i = tVar;
        this.f13513j = z;
        this.f13514k = androidx.compose.runtime.j.p(0);
        this.n = 1.0f;
        this.p = cVar;
        long jI = cVar != null ? cVar.i() : 0L;
        long jI2 = cVar2 != null ? cVar2.i() : 0L;
        boolean z3 = jI != 9205357640488583168L;
        boolean z4 = jI2 != 9205357640488583168L;
        if (z2) {
            if (z4) {
                jI = jI2;
            } else if (!z3) {
                if (z3) {
                    jI = 9205357640488583168L;
                } else {
                    jI = 9205357640488583168L;
                }
            }
        } else if (z3 || !z4) {
            jI = 9205357640488583168L;
        } else {
            jI = (((long) Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (jI >> 32)), Float.intBitsToFloat((int) (jI2 >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (jI & 4294967295L)), Float.intBitsToFloat((int) (jI2 & 4294967295L))))) & 4294967295L);
        }
        this.q = jI;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean a(float f2) {
        this.n = f2;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final boolean c(b0 b0Var) {
        this.o = b0Var;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final long i() {
        return this.q;
    }

    @Override // androidx.compose.ui.graphics.painter.c
    public final void j(androidx.compose.ui.graphics.drawscope.d dVar) {
        boolean z = this.f13516m;
        androidx.compose.ui.graphics.painter.c cVar = this.f13509f;
        if (z) {
            k(dVar, cVar, this.n);
            return;
        }
        TimeMark timeMarkA = this.f13515l;
        if (timeMarkA == null) {
            timeMarkA = this.f13512i.a();
            this.f13515l = timeMarkA;
        }
        float fE = kotlin.time.f.e(timeMarkA.a()) / kotlin.time.f.e(this.f13511h);
        float fC = r.c(fE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        float f2 = this.n;
        float f3 = fC * f2;
        if (this.f13513j) {
            f2 -= f3;
        }
        this.f13516m = fE >= 1.0f;
        k(dVar, this.p, f2);
        k(dVar, cVar, f3);
        if (this.f13516m) {
            this.p = null;
        } else {
            s2 s2Var = (s2) this.f13514k;
            s2Var.j(s2Var.i() + 1);
        }
    }

    public final void k(androidx.compose.ui.graphics.drawscope.d dVar, androidx.compose.ui.graphics.painter.c cVar, float f2) {
        if (cVar == null || f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return;
        }
        long jH = dVar.h();
        long jI = cVar.i();
        long jI0 = (jI == 9205357640488583168L || androidx.compose.ui.geometry.e.e(jI) || jH == 9205357640488583168L || androidx.compose.ui.geometry.e.e(jH)) ? jH : com.google.android.gms.dynamite.f.I0(jI, this.f13510g.a(jI, jH));
        if (jH == 9205357640488583168L || androidx.compose.ui.geometry.e.e(jH)) {
            cVar.e(dVar, jI0, f2, this.o);
            return;
        }
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (jH >> 32)) - Float.intBitsToFloat((int) (jI0 >> 32))) / 2.0f;
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (jH & 4294967295L)) - Float.intBitsToFloat((int) (jI0 & 4294967295L))) / 2.0f;
        ((v) dVar.x0().b).q(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat, fIntBitsToFloat2);
        try {
            cVar.e(dVar, jI0, f2, this.o);
        } finally {
            float f3 = -fIntBitsToFloat;
            float f4 = -fIntBitsToFloat2;
            ((v) dVar.x0().b).q(f3, f4, f3, f4);
        }
    }
}
