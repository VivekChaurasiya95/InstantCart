package androidx.compose.material;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 extends androidx.compose.ui.p implements androidx.compose.ui.node.w {
    public q o;
    public androidx.compose.animation.core.g0 p;
    public Orientation q;
    public boolean r;

    @Override // androidx.compose.ui.p
    public final void T0() {
        this.r = false;
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(j2);
        if (!b1Var.M() || !this.r) {
            Pair pair = (Pair) this.p.invoke(new androidx.compose.ui.unit.m((((long) t1VarR.b) & 4294967295L) | (((long) t1VarR.f7711a) << 32)), new androidx.compose.ui.unit.b(j2));
            q qVar = this.o;
            p1 p1Var = (p1) pair.f87263a;
            Object obj = pair.b;
            androidx.compose.runtime.h1 h1Var = qVar.f5866l;
            if (!Intrinsics.e(qVar.d(), p1Var)) {
                ((androidx.compose.runtime.w2) qVar.f5867m).setValue(p1Var);
                kotlinx.coroutines.sync.c cVar = qVar.f5859e.b;
                boolean zG = cVar.g();
                if (zG) {
                    try {
                        n nVar = qVar.n;
                        float fD = qVar.d().d(obj);
                        if (!Float.isNaN(fD)) {
                            q qVar2 = nVar.f5767a;
                            qVar2.f5864j.j(fD);
                            qVar2.f5865k.j(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            ((androidx.compose.runtime.w2) h1Var).setValue(null);
                        }
                        qVar.g(obj);
                        cVar.e(null);
                    } catch (Throwable th) {
                        cVar.e(null);
                        throw th;
                    }
                }
                if (!zG) {
                    ((androidx.compose.runtime.w2) h1Var).setValue(obj);
                }
            }
        }
        this.r = b1Var.M() || this.r;
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new x0(b1Var, this, t1VarR, 0));
    }
}
