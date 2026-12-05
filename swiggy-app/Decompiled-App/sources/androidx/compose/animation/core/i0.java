package androidx.compose.animation.core;

import androidx.compose.runtime.w2;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.collection.c f2563a = new androidx.compose.runtime.collection.c(new h0[16]);
    public final androidx.compose.runtime.h1 b = androidx.compose.runtime.t.p(Boolean.FALSE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2564c = Long.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.runtime.h1 f2565d = androidx.compose.runtime.t.p(Boolean.TRUE);

    public final void a(androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-318043801);
        int i3 = (i0Var.i(this) ? 4 : 2) | i2;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            if (((Boolean) ((w2) this.f2565d).getValue()).booleanValue() || ((Boolean) ((w2) this.b).getValue()).booleanValue()) {
                i0Var.j0(-144841960);
                boolean zI = i0Var.i(this);
                Object objU2 = i0Var.U();
                if (zI || objU2 == w0Var) {
                    objU2 = new InfiniteTransition$run$1$1(h1Var, this, null);
                    i0Var.t0(objU2);
                }
                androidx.compose.runtime.j.g(i0Var, this, (Function2) objU2);
                i0Var.s(false);
            } else {
                i0Var.j0(-143455237);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g0(this, i2, i4);
        }
    }
}
