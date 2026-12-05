package androidx.compose.material3;

import androidx.compose.foundation.layout.n2;
import androidx.compose.material.i1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.t1;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f6143a = n2.o(n.b, androidx.compose.material3.tokens.d.f6211a);

    /* JADX WARN: Code duplicated, block: B:74:0x0117  */
    public static final void a(androidx.compose.ui.graphics.painter.c cVar, String str, q qVar, long j2, m mVar, int i2) {
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2142239481);
        int i3 = (i0Var.i(cVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.f(j2) ? 2048 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            boolean z = (((i3 & 7168) ^ 3072) > 2048 && i0Var.f(j2)) || (i3 & 3072) == 2048;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = a0.d(j2, a0.f7015k) ? null : new androidx.compose.ui.graphics.q(j2, 5);
                i0Var.t0(objU);
            }
            b0 b0Var = (b0) objU;
            q qVar3 = n.b;
            if (str != null) {
                i0Var.j0(-536990979);
                boolean z2 = (i3 & 112) == 32;
                Object objU2 = i0Var.U();
                if (z2 || objU2 == w0Var) {
                    objU2 = new i1(str, 1);
                    i0Var.t0(objU2);
                }
                q qVarB = r.b(qVar3, false, (Function1) objU2);
                i0Var.s(false);
                qVar2 = qVarB;
            } else {
                i0Var.j0(-536832197);
                i0Var.s(false);
                qVar2 = qVar3;
            }
            Function1 function1 = t1.f8133a;
            if (androidx.compose.ui.geometry.e.a(cVar.i(), 9205357640488583168L)) {
                qVar3 = f6143a;
            } else {
                long jI = cVar.i();
                if (Float.isInfinite(Float.intBitsToFloat((int) (jI >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (jI & 4294967295L)))) {
                    qVar3 = f6143a;
                }
            }
            androidx.compose.foundation.layout.r.a(androidx.compose.ui.draw.n.c(qVar.then(qVar3), cVar, null, o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b0Var, 22).then(qVar2), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e(cVar, str, qVar, j2, i2, 0);
        }
    }
}
