package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v9, types: [boolean, int] */
    public static final void a(j1 j1Var, androidx.compose.ui.c cVar, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        ?? r9;
        j1 j1Var2 = j1Var;
        androidx.compose.ui.c cVar2 = androidx.compose.ui.b.f6885h;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1158706658);
        int i3 = (i0Var.i(j1Var2) ? 4 : 2) | i2 | 48;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.layout.k0 k0Var = androidx.compose.foundation.layout.n2.f3607c;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(cVar2, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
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
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(j1Var2.X2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(j1Var2.h3, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(j1Var2.a3, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7);
            boolean z2 = ((androidx.compose.runtime.w2) j1Var2.d2).getValue() instanceof n7;
            float fN0 = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).n0(((z0) y2VarCollectAsStateWithLifecycle2.getValue()).f35958a);
            boolean z3 = ((b1) y2VarCollectAsStateWithLifecycle.getValue()).f34661a;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            if (z3 || ((b1) y2VarCollectAsStateWithLifecycle.getValue()).f34662c) {
                i0Var.j0(-1050781565);
                b1 b1Var = (b1) y2VarCollectAsStateWithLifecycle.getValue();
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.z2.k(wVar.a(nVar, cVar2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fN0, 7);
                boolean zI = i0Var.i(j1Var2);
                Object objU = i0Var.U();
                androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (zI || objU == w0Var) {
                    z = false;
                    AipPartialCartOverlaysKt$AipPartialCartOverlaysContent$1$1$1 aipPartialCartOverlaysKt$AipPartialCartOverlaysContent$1$1$1 = new AipPartialCartOverlaysKt$AipPartialCartOverlaysContent$1$1$1(0, j1Var2, j1.class, "onAipSavingsFinished", "onAipSavingsFinished()V", 0);
                    i0Var.t0(aipPartialCartOverlaysKt$AipPartialCartOverlaysContent$1$1$1);
                    objU = aipPartialCartOverlaysKt$AipPartialCartOverlaysContent$1$1$1;
                } else {
                    z = false;
                }
                Function0 function1 = (Function0) ((kotlin.reflect.f) objU);
                boolean zI2 = i0Var.i(j1Var2);
                Object objU2 = i0Var.U();
                if (zI2 || objU2 == w0Var) {
                    AipPartialCartOverlaysKt$AipPartialCartOverlaysContent$1$2$1 aipPartialCartOverlaysKt$AipPartialCartOverlaysContent$1$2$1 = new AipPartialCartOverlaysKt$AipPartialCartOverlaysContent$1$2$1(0, j1Var2, j1.class, "trackAipBestOfferFyiImpression", "trackAipBestOfferFyiImpression()V", 0);
                    i0Var.t0(aipPartialCartOverlaysKt$AipPartialCartOverlaysContent$1$2$1);
                    objU2 = aipPartialCartOverlaysKt$AipPartialCartOverlaysContent$1$2$1;
                }
                b(b1Var, qVarO, function1, (Function0) ((kotlin.reflect.f) objU2), i0Var, 0);
                i0Var.s(z);
                r9 = z;
            } else {
                i0Var.j0(-1054945082);
                i0Var.s(false);
                y2VarCollectAsStateWithLifecycle3 = y2VarCollectAsStateWithLifecycle3;
                r9 = 0;
                j1Var2 = j1Var2;
            }
            in.swiggy.android.composer.feature.restaurantclosing.b bVar = (in.swiggy.android.composer.feature.restaurantclosing.b) y2VarCollectAsStateWithLifecycle3.getValue();
            if (bVar == null) {
                i0Var.j0(-1050346264);
            } else {
                i0Var.j0(-1050346263);
                if (z2) {
                    i0Var.j0(-1886250881);
                    in.swiggy.android.composer.feature.restaurantclosing.a.a(bVar, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.z2.k(wVar.a(nVar, cVar2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fN0 + 12.0f, 7), i0Var, r9, r9);
                } else {
                    i0Var.j0(-1890894557);
                }
                i0Var.s(r9);
            }
            i0Var.s(r9);
            i0Var.s(true);
        } else {
            j1Var2 = j1Var2;
            i0Var.c0();
            cVar2 = cVar;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h7(j1Var2, cVar2, i2, 2);
        }
    }

    public static final void b(b1 b1Var, androidx.compose.ui.q qVar, Function0 function0, Function0 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1626086904);
        int i3 = (i0Var.g(b1Var) ? 4 : 2) | i2 | (i0Var.g(qVar) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.foundation.layout.z2.a(androidx.compose.foundation.layout.n2.e(qVar, 1.0f), androidx.compose.ui.b.f6885h, false, androidx.compose.runtime.internal.g.d(1396899826, new c(b1Var, function1, function0, 0), i0Var), i0Var, 3120, 4);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new oa(b1Var, qVar, function0, function1, i2, 1);
        }
    }
}
