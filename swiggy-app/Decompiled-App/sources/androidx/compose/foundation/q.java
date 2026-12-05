package androidx.compose.foundation;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class q extends androidx.compose.ui.p implements androidx.compose.ui.node.o, androidx.compose.ui.node.j1, androidx.compose.ui.node.x1 {
    public long o;
    public androidx.compose.ui.graphics.w p;
    public float q;
    public androidx.compose.ui.graphics.z0 r;
    public long s;
    public LayoutDirection t;
    public androidx.compose.ui.graphics.i0 u;
    public androidx.compose.ui.graphics.z0 v;
    public androidx.compose.ui.graphics.i0 w;

    @Override // androidx.compose.ui.node.x1
    public final void I0(androidx.compose.ui.semantics.b0 b0Var) {
        androidx.compose.ui.semantics.y.n(b0Var, this.r);
    }

    @Override // androidx.compose.ui.node.j1
    public final void Q() {
        this.s = 9205357640488583168L;
        this.t = null;
        this.u = null;
        this.v = null;
        androidx.compose.ui.node.k.f(this);
    }

    @Override // androidx.compose.ui.node.o
    public final void c(androidx.compose.ui.node.h0 h0Var) {
        androidx.compose.ui.graphics.i0 i0Var;
        long j2;
        androidx.compose.ui.graphics.l lVar;
        androidx.compose.ui.node.h0 h0Var2 = h0Var;
        androidx.compose.ui.graphics.drawscope.b bVar = h0Var2.f7814a;
        if (this.r == androidx.compose.ui.graphics.i0.b) {
            if (!androidx.compose.ui.graphics.a0.d(this.o, androidx.compose.ui.graphics.a0.f7015k)) {
                androidx.compose.ui.graphics.drawscope.d.j(h0Var2, this.o, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 126);
            }
            androidx.compose.ui.graphics.w wVar = this.p;
            if (wVar != null) {
                androidx.compose.ui.graphics.drawscope.d.A(h0Var, wVar, 0L, 0L, this.q, null, 118);
                h0Var2 = h0Var;
            } else {
                h0Var2 = h0Var;
            }
        } else {
            if (androidx.compose.ui.geometry.e.a(bVar.h(), this.s) && h0Var2.getLayoutDirection() == this.t && Intrinsics.e(this.v, this.r)) {
                i0Var = this.u;
                i0Var.getClass();
            } else {
                androidx.compose.ui.node.c0.g(this, new androidx.compose.animation.core.d(1, this, h0Var2));
                i0Var = this.w;
                this.w = null;
            }
            androidx.compose.ui.graphics.i0 i0Var2 = i0Var;
            this.u = i0Var2;
            this.s = bVar.h();
            this.t = h0Var2.getLayoutDirection();
            this.v = this.r;
            i0Var2.getClass();
            if (!androidx.compose.ui.graphics.a0.d(this.o, androidx.compose.ui.graphics.a0.f7015k)) {
                long j3 = this.o;
                boolean z = i0Var2 instanceof androidx.compose.ui.graphics.p0;
                androidx.compose.ui.graphics.drawscope.g gVar = androidx.compose.ui.graphics.drawscope.g.f7088a;
                if (z) {
                    androidx.compose.ui.geometry.c cVar = ((androidx.compose.ui.graphics.p0) i0Var2).f7200c;
                    float f2 = cVar.f6993a;
                    h0Var2.d0(j3, (((long) Float.floatToRawIntBits(cVar.b)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), com.bumptech.glide.d.B0(cVar), 1.0f, gVar, null, 3);
                    h0Var2 = h0Var;
                } else {
                    if (i0Var2 instanceof androidx.compose.ui.graphics.q0) {
                        androidx.compose.ui.graphics.q0 q0Var = (androidx.compose.ui.graphics.q0) i0Var2;
                        j2 = j3;
                        lVar = q0Var.f7217d;
                        if (lVar == null) {
                            androidx.compose.ui.geometry.d dVar = q0Var.f7216c;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.f7002h >> 32));
                            float f3 = dVar.f6996a;
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(dVar.b)) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32);
                            float fB = dVar.b();
                            h0Var2 = h0Var;
                            h0Var2.A0(j2, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(dVar.a())) & 4294967295L) | (Float.floatToRawIntBits(fB) << 32), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), gVar, 3);
                        }
                    } else if (!(i0Var2 instanceof androidx.compose.ui.graphics.o0)) {
                        androidx.work.impl.model.p.j();
                        return;
                    } else {
                        j2 = j3;
                        lVar = ((androidx.compose.ui.graphics.o0) i0Var2).f7199c;
                    }
                    h0Var2 = h0Var;
                    h0Var2.s(lVar, j2, 1.0f, gVar);
                }
            }
            androidx.compose.ui.graphics.w wVar2 = this.p;
            if (wVar2 != null) {
                com.bumptech.glide.d.G(h0Var2, i0Var2, wVar2, this.q, 56);
            }
        }
        h0Var2.a();
    }

    @Override // androidx.compose.ui.node.x1
    public final boolean k() {
        return false;
    }
}
