package androidx.compose.animation;

import androidx.compose.animation.core.k2;
import androidx.compose.runtime.y2;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends m0 {
    public androidx.compose.animation.core.k1 o;
    public androidx.compose.runtime.h1 p;
    public l q;
    public long r;

    @Override // androidx.compose.ui.p
    public final void U0() {
        this.r = -9223372034707292160L;
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        final long j3;
        final androidx.compose.ui.layout.t1 t1VarR = y0Var.R(j2);
        if (b1Var.M()) {
            j3 = (((long) t1VarR.f7711a) << 32) | (((long) t1VarR.b) & 4294967295L);
        } else {
            androidx.compose.animation.core.k1 k1Var = this.o;
            int i2 = t1VarR.f7711a;
            if (k1Var == null) {
                j3 = (((long) i2) << 32) | (((long) t1VarR.b) & 4294967295L);
                this.r = j3;
            } else {
                final long j4 = (((long) t1VarR.b) & 4294967295L) | (((long) i2) << 32);
                androidx.compose.animation.core.j1 j1VarA = k1Var.a(new Function1<androidx.compose.animation.core.l1, androidx.compose.animation.core.b0>(j4) { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$size$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        y2 y2Var;
                        androidx.compose.animation.core.l1 l1Var = (androidx.compose.animation.core.l1) obj;
                        Object objB = l1Var.b();
                        k kVar = this.b;
                        if (!Intrinsics.e(objB, kVar.q.b()) && (y2Var = (y2) kVar.q.f2806e.g(l1Var.b())) != null) {
                            long j5 = ((androidx.compose.ui.unit.m) y2Var.getValue()).f8737a;
                        }
                        y2 y2Var2 = (y2) kVar.q.f2806e.g(l1Var.a());
                        if (y2Var2 != null) {
                            long j6 = ((androidx.compose.ui.unit.m) y2Var2.getValue()).f8737a;
                        }
                        if (((s1) kVar.p.getValue()) == null) {
                            return androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, null, 5);
                        }
                        androidx.compose.ui.geometry.c cVar = k2.f2589a;
                        return androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, new androidx.compose.ui.unit.m(4294967297L), 1);
                    }
                }, new Function1<Object, androidx.compose.ui.unit.m>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$size$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        long j5;
                        k kVar = this.b;
                        if (Intrinsics.e(obj, kVar.q.b())) {
                            j5 = androidx.compose.ui.unit.m.b(kVar.r, -9223372034707292160L) ? j4 : kVar.r;
                        } else {
                            y2 y2Var = (y2) kVar.q.f2806e.g(obj);
                            j5 = y2Var != null ? ((androidx.compose.ui.unit.m) y2Var.getValue()).f8737a : 0L;
                        }
                        return new androidx.compose.ui.unit.m(j5);
                    }
                });
                this.q.f2807f = j1VarA;
                j3 = ((androidx.compose.ui.unit.m) j1VarA.getValue()).f8737a;
                this.r = ((androidx.compose.ui.unit.m) j1VarA.getValue()).f8737a;
            }
        }
        return b1Var.c0((int) (j3 >> 32), (int) (4294967295L & j3), kotlin.collections.p0.c(), new Function1<androidx.compose.ui.layout.s1, Unit>() { // from class: androidx.compose.animation.AnimatedContentTransitionScopeImpl$SizeModifierNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                androidx.compose.ui.c cVar = this.b.q.b;
                androidx.compose.ui.layout.t1 t1Var = t1VarR;
                androidx.compose.ui.layout.s1.i((androidx.compose.ui.layout.s1) obj, t1Var, cVar.a((((long) t1Var.b) & 4294967295L) | (((long) t1Var.f7711a) << 32), j3, LayoutDirection.Ltr));
                return Unit.f87273a;
            }
        });
    }
}
