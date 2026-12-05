package androidx.compose.animation;

import androidx.compose.animation.core.k2;
import androidx.compose.runtime.y1;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h1 f2798a;
    public static final androidx.collection.p0 b;

    static {
        androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 400.0f, k2.f2589a, 1);
        f2798a = new h1();
        b = new androidx.collection.p0();
    }

    public static final void a(final androidx.compose.ui.q qVar, final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(646379026);
        int i3 = i2 | 6;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            b(androidx.compose.runtime.internal.g.d(1948801580, new kotlin.jvm.functions.d() { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionLayout$1
                {
                    super(4);
                }

                @Override // kotlin.jvm.functions.d
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    int i4;
                    g1 g1Var = (g1) obj;
                    androidx.compose.ui.q qVar2 = (androidx.compose.ui.q) obj2;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                    int iIntValue = ((Number) obj4).intValue();
                    if ((iIntValue & 6) == 0) {
                        i4 = (((androidx.compose.runtime.i0) mVar2).g(g1Var) ? 4 : 2) | iIntValue;
                    } else {
                        i4 = iIntValue;
                    }
                    if ((iIntValue & 48) == 0) {
                        i4 |= ((androidx.compose.runtime.i0) mVar2).g(qVar2) ? 32 : 16;
                    }
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(i4 & 1, (i4 & 147) != 146)) {
                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVar2);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.n(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                        fVar.invoke(g1Var, i0Var2, Integer.valueOf(i4 & 14));
                        i0Var2.s(true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 6);
            qVar = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(fVar, i2) { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionLayout$2

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.runtime.internal.f f2358c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(49);
                    i1.a(this.b, this.f2358c, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(final androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1908320054);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            androidx.compose.ui.layout.f0.a(androidx.compose.runtime.internal.g.d(2062852661, new kotlin.jvm.functions.c() { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1
                {
                    super(3);
                }

                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.ui.layout.w0 w0Var = (androidx.compose.ui.layout.w0) obj;
                    ((Number) obj3).intValue();
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj2);
                    Object objU = i0Var2.U();
                    androidx.compose.runtime.w0 w0Var2 = androidx.compose.runtime.l.f6605a;
                    if (objU == w0Var2) {
                        objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var2);
                        i0Var2.t0(objU);
                    }
                    kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) objU;
                    Object objU2 = i0Var2.U();
                    if (objU2 == w0Var2) {
                        objU2 = new g1(w0Var, d0Var);
                        i0Var2.t0(objU2);
                    }
                    g1 g1Var = (g1) objU2;
                    fVar.invoke(g1Var, new j1(g1Var), i0Var2, 6);
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 6);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<androidx.compose.runtime.m, Integer, Unit>(i2) { // from class: androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$2
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iT = androidx.compose.runtime.j.t(7);
                    i1.b(this.b, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }
}
