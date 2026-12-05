package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class i5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.x f35045a = new androidx.compose.animation.core.x(4);

    public static final void a(m5 m5Var, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.animation.g0 g0VarA;
        m5Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1054481846);
        int i3 = (i0Var.i(m5Var) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(m5Var.p, (LifecycleOwner) null, Lifecycle.State.RESUMED, (CoroutineContext) null, i0Var, 384, 5);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(((j5) y2VarCollectAsStateWithLifecycle.getValue()).b);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU;
            in.swiggy.dls.componentkit.basecrouton.models.i iVar = ((j5) y2VarCollectAsStateWithLifecycle.getValue()).b;
            boolean zG = i0Var.g(y2VarCollectAsStateWithLifecycle);
            Object objU2 = i0Var.U();
            if (zG || objU2 == w0Var) {
                objU2 = new LandingCollectionCartCroutonKt$LandingCollectionCartCrouton$1$1(h1Var, y2VarCollectAsStateWithLifecycle, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, iVar, (Function2) objU2);
            i0Var.j0(255241628);
            int iS = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).S(kotlin.jvm.internal.m.j(i0Var, in.swiggy.dls.componentkit.e.dls_ck_dimen_28dp));
            i0Var.s(false);
            if (((j5) y2VarCollectAsStateWithLifecycle.getValue()).f35103d) {
                i0Var.j0(-677284658);
                androidx.compose.animation.core.x xVar = f35045a;
                androidx.compose.animation.g0 g0VarF = androidx.compose.animation.c0.f(androidx.compose.animation.core.c.i(200, 0, xVar, 2), 2);
                androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(200, 0, xVar, 2);
                boolean zE = i0Var.e(iS);
                Object objU3 = i0Var.U();
                if (zE || objU3 == w0Var) {
                    objU3 = new in.swiggy.android.cappingsdk.data.dao.b(iS, 2);
                    i0Var.t0(objU3);
                }
                g0VarA = g0VarF.a(androidx.compose.animation.c0.s(w1VarI, (Function1) objU3));
                i0Var.s(false);
            } else {
                i0Var.j0(-677021995);
                i0Var.s(false);
                g0VarA = androidx.compose.animation.g0.b;
            }
            androidx.compose.animation.g0 g0Var = g0VarA;
            boolean z = ((j5) y2VarCollectAsStateWithLifecycle.getValue()).f35101a && ((in.swiggy.dls.componentkit.basecrouton.models.i) h1Var.getValue()) != null;
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.layout.n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 600.0f, 1, qVar), 1.0f);
            boolean zG2 = i0Var.g(y2VarCollectAsStateWithLifecycle);
            Object objU4 = i0Var.U();
            if (zG2 || objU4 == w0Var) {
                objU4 = new h5(y2VarCollectAsStateWithLifecycle, 0);
                i0Var.t0(objU4);
            }
            androidx.compose.animation.o.d(z, androidx.compose.ui.graphics.i0.h(qVarE, (Function1) objU4), androidx.compose.animation.f0.b, g0Var, null, androidx.compose.runtime.internal.g.d(1882968354, new y6(2, h1Var, y2VarCollectAsStateWithLifecycle), i0Var), i0Var, 196608, 16);
            i0Var = i0Var;
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h7(m5Var, qVar, i2, 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r12v6, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r2v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    public static final void b(final androidx.compose.foundation.layout.v vVar, final m5 m5Var, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        final ?? r2;
        ?? r12;
        com.airbnb.lottie.compose.f fVar;
        Object landingCollectionCartCroutonKt$LandingCollectionEoUnlockOverlay$3$1$1;
        com.airbnb.lottie.j jVar;
        int i4;
        vVar.getClass();
        m5Var.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(271683848);
        if ((i2 & 48) == 0) {
            i3 = (i0Var.i(m5Var) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        final int i5 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 17) != 16)) {
            String str = ((j5) FlowExtKt.collectAsStateWithLifecycle(m5Var.p, (LifecycleOwner) null, Lifecycle.State.RESUMED, (CoroutineContext) null, i0Var, 384, 5).getValue()).f35104e;
            if (str == null) {
                androidx.compose.runtime.y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.g5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i6 = i5;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).intValue();
                            switch (i6) {
                                case 0:
                                    i5.b(vVar, m5Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                                default:
                                    i5.b(vVar, m5Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            androidx.compose.foundation.layout.k0 k0Var = androidx.compose.foundation.layout.n2.f3607c;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new r1(10);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(k0Var, lVar, null, false, null, null, (Function0) objU2, 28);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new in.swiggy.android.commonsui.ui.arch.b(25);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU3);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.g0(-1304038179, str);
            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(str), null, i0Var, 0, 62);
            com.airbnb.lottie.j value = lVarG.getValue();
            com.airbnb.lottie.compose.f fVarA = com.airbnb.lottie.compose.b.a(value, false, false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, i0Var, 1022);
            Boolean boolValueOf = Boolean.valueOf(lVarG.d());
            Float fValueOf = Float.valueOf(((Number) fVarA.getValue()).floatValue());
            boolean zG = i0Var.g(lVarG) | i0Var.i(value) | i0Var.g(fVarA) | i0Var.i(m5Var);
            Object objU4 = i0Var.U();
            if (zG || objU4 == w0Var) {
                fVar = fVarA;
                jVar = value;
                i4 = 1;
                landingCollectionCartCroutonKt$LandingCollectionEoUnlockOverlay$3$1$1 = new LandingCollectionCartCroutonKt$LandingCollectionEoUnlockOverlay$3$1$1(lVarG, jVar, m5Var, fVar, null);
                i0Var.t0(landingCollectionCartCroutonKt$LandingCollectionEoUnlockOverlay$3$1$1);
            } else {
                fVar = fVarA;
                landingCollectionCartCroutonKt$LandingCollectionEoUnlockOverlay$3$1$1 = objU4;
                jVar = value;
                i4 = 1;
            }
            androidx.compose.runtime.j.i(boolValueOf, fValueOf, (Function2) landingCollectionCartCroutonKt$LandingCollectionEoUnlockOverlay$3$1$1, i0Var);
            boolean zG2 = i0Var.g(fVar);
            Object objU5 = i0Var.U();
            if (zG2 || objU5 == w0Var) {
                objU5 = new d(fVar, i4);
                i0Var.t0(objU5);
            }
            ?? r3 = i4;
            com.airbnb.lottie.compose.c.c(jVar, (Function0) objU5, androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.layout.n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 600.0f, i4, androidx.compose.ui.n.b), 1.0f), androidx.compose.ui.b.f6882e), false, false, false, false, null, false, null, null, androidx.compose.ui.layout.o.b, false, false, null, null, false, i0Var, 0, 48, 129016);
            ?? r13 = i0Var;
            r13.s(false);
            r13.s(r3);
            r2 = r3;
            r12 = r13;
        } else {
            r2 = 1;
            i0Var.c0();
            r12 = i0Var;
        }
        androidx.compose.runtime.y1 y1VarW2 = r12.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.g5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i6 = r2;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    ((Integer) obj2).intValue();
                    switch (i6) {
                        case 0:
                            i5.b(vVar, m5Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                        default:
                            i5.b(vVar, m5Var, mVar2, androidx.compose.runtime.j.t(i2 | 1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }
}
