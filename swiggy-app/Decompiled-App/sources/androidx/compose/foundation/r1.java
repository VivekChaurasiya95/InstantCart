package androidx.compose.foundation;

import androidx.compose.runtime.s2;
import androidx.compose.runtime.w2;
import androidx.compose.ui.focus.FocusStateImpl;

/* JADX INFO: loaded from: classes3.dex */
public final class r1 extends androidx.compose.ui.p implements androidx.compose.ui.node.w, androidx.compose.ui.node.o, androidx.compose.ui.focus.f {
    public int o;
    public float p;
    public kotlinx.coroutines.u1 t;
    public androidx.compose.ui.graphics.layer.b u;
    public final androidx.compose.runtime.h1 v;
    public final androidx.compose.runtime.a0 y;
    public final androidx.compose.runtime.g1 q = androidx.compose.runtime.j.p(0);
    public final androidx.compose.runtime.g1 r = androidx.compose.runtime.j.p(0);
    public final androidx.compose.runtime.h1 s = androidx.compose.runtime.t.p(Boolean.FALSE);
    public final androidx.compose.runtime.h1 w = androidx.compose.runtime.t.p(new m1());
    public final androidx.compose.animation.core.b x = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);

    public r1(int i2, androidx.appcompat.app.c0 c0Var, float f2) {
        this.o = i2;
        this.p = f2;
        this.v = androidx.compose.runtime.t.p(c0Var);
        this.y = androidx.compose.runtime.t.h(new androidx.activity.compose.g(2, c0Var, this));
    }

    @Override // androidx.compose.ui.focus.f
    public final void O(FocusStateImpl focusStateImpl) {
        ((w2) this.s).setValue(Boolean.valueOf(focusStateImpl.getHasFocus()));
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        androidx.compose.ui.graphics.layer.b bVar = this.u;
        androidx.compose.ui.graphics.g0 g0VarH = androidx.compose.ui.node.k.h(this);
        if (bVar != null) {
            g0VarH.b(bVar);
        }
        this.u = g0VarH.a();
        d1();
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        kotlinx.coroutines.u1 u1Var = this.t;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.t = null;
        androidx.compose.ui.graphics.layer.b bVar = this.u;
        if (bVar != null) {
            androidx.compose.ui.node.k.h(this).b(bVar);
            this.u = null;
        }
    }

    public final int a1() {
        return ((s2) this.r).i();
    }

    @Override // androidx.compose.ui.node.w
    public final int b(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return 0;
    }

    public final int b1() {
        return ((s2) this.q).i();
    }

    @Override // androidx.compose.ui.node.o
    public final void c(androidx.compose.ui.node.h0 h0Var) throws Throwable {
        float fB1;
        float fFloatValue;
        int iA1;
        long j2;
        long j3;
        androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
        int iB = androidx.compose.ui.unit.g.b(this.p, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        androidx.compose.animation.core.b bVar2 = this.x;
        if (iB > 0) {
            int i2 = q1.f4452a[h0Var.getLayoutDirection().ordinal()];
            if (i2 == 1) {
                fB1 = ((Number) bVar2.d()).floatValue();
            } else if (i2 != 2) {
                androidx.work.impl.model.p.j();
                return;
            } else {
                fFloatValue = (-((Number) bVar2.d()).floatValue()) + (b1() * 2) + c1();
                iA1 = a1();
                fB1 = fFloatValue - iA1;
            }
        } else {
            int i3 = q1.f4452a[h0Var.getLayoutDirection().ordinal()];
            if (i3 == 1) {
                fB1 = (-((Number) bVar2.d()).floatValue()) + b1() + c1();
            } else if (i3 != 2) {
                androidx.work.impl.model.p.j();
                return;
            } else {
                fFloatValue = ((Number) bVar2.d()).floatValue() + b1();
                iA1 = a1();
                fB1 = fFloatValue - iA1;
            }
        }
        int i4 = 0;
        boolean z = fB1 < ((float) b1());
        boolean z2 = ((float) a1()) + fB1 > ((float) (c1() + b1()));
        float fC1 = c1() + b1();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (bVar.h() & 4294967295L));
        androidx.compose.ui.graphics.layer.b bVar3 = this.u;
        if (bVar3 != null) {
            j2 = 4294967295L;
            h0Var.c((((long) kotlin.math.c.b(fIntBitsToFloat)) & 4294967295L) | (((long) b1()) << 32), bVar3, new o1(h0Var, i4));
        } else {
            j2 = 4294967295L;
        }
        float fA1 = a1();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (bVar.h() & j2));
        androidx.work.impl.model.z zVar = bVar.b;
        long jY = zVar.y();
        zVar.k().save();
        try {
            try {
                ((androidx.appcompat.app.v) zVar.b).g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fA1, fIntBitsToFloat2, 1);
                float f2 = -fB1;
                ((androidx.appcompat.app.v) bVar.b.b).B(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                try {
                    androidx.compose.ui.graphics.layer.b bVar4 = this.u;
                    if (bVar4 != null) {
                        if (z) {
                            com.facebook.appevents.internal.e.o(h0Var, bVar4);
                        }
                        if (z2) {
                            ((androidx.appcompat.app.v) bVar.b.b).B(fC1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            try {
                                com.facebook.appevents.internal.e.o(h0Var, bVar4);
                                ((androidx.appcompat.app.v) bVar.b.b).B(-fC1, -0.0f);
                            } catch (Throwable th) {
                                ((androidx.appcompat.app.v) bVar.b.b).B(-fC1, -0.0f);
                                throw th;
                            }
                        }
                    } else {
                        if (z) {
                            h0Var.a();
                        }
                        if (z2) {
                            ((androidx.appcompat.app.v) bVar.b.b).B(fC1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            try {
                                h0Var.a();
                                ((androidx.appcompat.app.v) bVar.b.b).B(-fC1, -0.0f);
                            } catch (Throwable th2) {
                                ((androidx.appcompat.app.v) bVar.b.b).B(-fC1, -0.0f);
                                throw th2;
                            }
                        }
                    }
                    ((androidx.appcompat.app.v) bVar.b.b).B(-f2, -0.0f);
                    defpackage.w.C(zVar, jY);
                } catch (Throwable th3) {
                    j3 = jY;
                    try {
                        ((androidx.appcompat.app.v) bVar.b.b).B(-f2, -0.0f);
                        throw th3;
                    } catch (Throwable th4) {
                        th = th4;
                        defpackage.w.C(zVar, j3);
                        throw th;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                j3 = jY;
            }
        } catch (Throwable th6) {
            th = th6;
            j3 = jY;
        }
    }

    public final int c1() {
        return ((Number) this.y.getValue()).intValue();
    }

    @Override // androidx.compose.ui.node.w
    public final int d(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return y0Var.y(Integer.MAX_VALUE);
    }

    public final void d1() {
        kotlinx.coroutines.u1 u1Var = this.t;
        if (u1Var != null) {
            u1Var.e(null);
        }
        if (this.n) {
            this.t = kotlinx.coroutines.n.w(O0(), null, null, new MarqueeModifierNode$restartAnimation$1(u1Var, this, null), 3);
        }
    }

    @Override // androidx.compose.ui.node.w
    public final int e(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return y0Var.b(Integer.MAX_VALUE);
    }

    @Override // androidx.compose.ui.node.w
    public final int f(androidx.compose.ui.node.n0 n0Var, androidx.compose.ui.layout.y0 y0Var, int i2) {
        return y0Var.O(i2);
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        androidx.compose.ui.layout.t1 t1VarR = y0Var.R(androidx.compose.ui.unit.b.b(j2, 0, Integer.MAX_VALUE, 0, 0, 13));
        ((s2) this.r).j(androidx.compose.ui.unit.c.g(t1VarR.f7711a, j2));
        ((s2) this.q).j(t1VarR.f7711a);
        return b1Var.c0(a1(), t1VarR.b, kotlin.collections.p0.c(), new p1(t1VarR, 0));
    }
}
