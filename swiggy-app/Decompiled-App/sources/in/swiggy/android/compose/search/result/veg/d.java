package in.swiggy.android.compose.search.result.veg;

import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.x;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.foundation.text.l1;
import androidx.compose.foundation.text.n;
import androidx.compose.material.b3;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.draw.h;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.platform.u1;
import androidx.compose.ui.q;
import androidx.compose.ui.r;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.w;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.dls.compose.theme.y;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f37193a = new x(20);

    /* JADX WARN: Code duplicated, block: B:66:0x00f2  */
    public static final void a(f fVar, Function0 function0, Function1 function1, Function0 function2, q qVar, androidx.compose.runtime.internal.f fVar2, m mVar, int i2) {
        int i3;
        i0 i0Var;
        boolean z;
        w0 w0Var;
        f fVar3;
        androidx.compose.animation.core.b bVar;
        f fVar4;
        boolean z2 = fVar.f37194a;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(217993902);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(fVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var2.g(qVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var2.i(fVar2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i4 = i3;
        if (i0Var2.Z(i4 & 1, (74899 & i4) != 74898)) {
            Object objU = i0Var2.U();
            w0 w0Var2 = l.f6605a;
            if (objU == w0Var2) {
                objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var2.t0(objU);
            }
            androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU;
            h1 h1VarW = t.w(function1, i0Var2);
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var2) {
                objU2 = j.l(EmptyCoroutineContext.f87364a, i0Var2);
                i0Var2.t0(objU2);
            }
            r rVar = (r) ((d0) objU2).getCoroutineContext().get(androidx.compose.ui.b.p);
            if (((Boolean) i0Var2.k(u1.f8147a)).booleanValue()) {
                z = true;
            } else {
                if (Intrinsics.c(rVar != null ? Float.valueOf(rVar.u()) : null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            boolean z3 = fVar.f37198f;
            Boolean boolValueOf = Boolean.valueOf(z2);
            Boolean boolValueOf2 = Boolean.valueOf(z3);
            Boolean boolValueOf3 = Boolean.valueOf(z);
            int i5 = i4 & 14;
            boolean zI = (i5 == 4) | i0Var2.i(bVar2) | i0Var2.h(z) | i0Var2.g(h1VarW);
            Object objU3 = i0Var2.U();
            if (zI || objU3 == w0Var2) {
                w0Var = w0Var2;
                fVar3 = fVar;
                bVar = bVar2;
                objU3 = new SearchVegModeHeaderKt$SearchVegModeHeader$1$1(fVar3, bVar, z, h1VarW, null);
                i0Var2.t0(objU3);
            } else {
                fVar3 = fVar;
                w0Var = w0Var2;
                bVar = bVar2;
            }
            j.h(boolValueOf, boolValueOf2, boolValueOf3, (Function2) objU3, i0Var2);
            Unit unit = Unit.f87273a;
            boolean zG = i0Var2.g(h1VarW);
            Object objU4 = i0Var2.U();
            if (zG || objU4 == w0Var) {
                objU4 = new n(18, h1VarW);
                i0Var2.t0(objU4);
            }
            j.e(unit, (Function1) objU4, i0Var2);
            q qVarB = androidx.compose.ui.draw.n.b(qVar);
            boolean zI2 = (i5 == 4) | i0Var2.i(bVar);
            Object objU5 = i0Var2.U();
            if (zI2 || objU5 == w0Var) {
                objU5 = new b(0, fVar3, bVar);
                i0Var2.t0(objU5);
            }
            z0 z0Var = (z0) objU5;
            int iHashCode = Long.hashCode(i0Var2.T);
            k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarB);
            g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            j.r(i0Var2, z0Var, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            j.r(i0Var2, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            j.r(i0Var2, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var2, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var2, qVarD, function8);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, true);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            k kVarM2 = i0Var2.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarD2 = androidx.compose.ui.j.d(i0Var2, nVar);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            j.r(i0Var2, z0VarD, function4);
            j.r(i0Var2, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var2, function6, i0Var2, function7);
            j.r(i0Var2, qVarD2, function8);
            w.B((i4 >> 15) & 14, fVar2, i0Var2, true);
            if (z2 || !z3) {
                i0Var2.j0(1385128882);
                boolean zI3 = i0Var2.i(bVar) | (i5 == 4);
                Object objU6 = i0Var2.U();
                if (zI3 || objU6 == w0Var) {
                    fVar4 = fVar;
                    objU6 = new l0(6, fVar4, bVar);
                    i0Var2.t0(objU6);
                } else {
                    fVar4 = fVar;
                }
                i0Var = i0Var2;
                b(fVar4, function0, function2, androidx.compose.ui.graphics.i0.h(nVar, (Function1) objU6), i0Var, (i4 & 126) | ((i4 >> 3) & 896));
                i0Var.s(false);
            } else {
                i0Var2.j0(1380574827);
                i0Var2.s(false);
                i0Var = i0Var2;
            }
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(fVar, function0, function1, function2, qVar, fVar2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c3  */
    public static final void b(f fVar, Function0 function0, Function0 function1, q qVar, m mVar, int i2) {
        int i3;
        q qVar2;
        boolean z;
        boolean z2;
        boolean z3;
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1902386471);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(fVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            qVar2 = qVar;
            i3 |= i0Var.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            qVar2 = qVar;
        }
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = j.l(EmptyCoroutineContext.f87364a, i0Var);
                i0Var.t0(objU2);
            }
            r rVar = (r) ((d0) objU2).getCoroutineContext().get(androidx.compose.ui.b.p);
            if (((Boolean) i0Var.k(u1.f8147a)).booleanValue()) {
                z = true;
            } else {
                if (Intrinsics.c(rVar != null ? Float.valueOf(rVar.u()) : null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            boolean z4 = fVar.f37199g;
            int i5 = fVar.f37196d;
            Boolean boolValueOf = Boolean.valueOf(z4);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            int i6 = i3 & 14;
            boolean zI = i0Var.i(bVar) | (i6 == 4) | i0Var.h(z);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new SearchVegModeHeaderKt$SearchVegModeToggle$1$1(bVar, fVar, z, null);
                i0Var.t0(objU3);
            }
            j.i(boolValueOf, boolValueOf2, (Function2) objU3, i0Var);
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            h1 h1VarW = t.w(function0, i0Var);
            h1 h1VarW2 = t.w(function1, i0Var);
            boolean zG = i0Var.g(h1VarW2) | i0Var.i(view) | i0Var.g(h1VarW);
            Object objU4 = i0Var.U();
            if (zG || objU4 == w0Var) {
                objU4 = new a(view, h1VarW2, h1VarW, i4);
                i0Var.t0(objU4);
            }
            Function0 function2 = (Function0) objU4;
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            float fN0 = dVar.n0(dVar.S(1.0f));
            i0Var.j0(49132942);
            in.swiggy.android.dls.compose.theme.x xVar = (in.swiggy.android.dls.compose.theme.x) i0Var.k(y.f44895a);
            i0Var.s(false);
            xVar.getClass();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(12.0f);
            boolean z5 = fVar.f37197e != SearchVegModeSelection.Off;
            q qVarB = androidx.compose.ui.draw.n.b(qVar2);
            boolean z6 = fVar.f37194a;
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            q qVarI = p.i(qVarB, (androidx.compose.foundation.interaction.l) objU5, null, z6, null, null, function2, 24);
            boolean zG2 = (i6 == 4) | i0Var.g(function2);
            Object objU6 = i0Var.U();
            if (zG2 || objU6 == w0Var) {
                objU6 = new l0(7, fVar, function2);
                i0Var.t0(objU6);
            }
            q qVarJ = in.swiggy.android.widget.compose.kit.e.j(androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU6), "veg_mode_view");
            boolean z7 = i6 == 4;
            Object objU7 = i0Var.U();
            if (z7 || objU7 == w0Var) {
                objU7 = new l1(fVar, 2);
                i0Var.t0(objU7);
            }
            z0 z0Var = (z0) objU7;
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            j.r(i0Var, z0Var, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            j.r(i0Var, qVarD, function8);
            boolean zI2 = i0Var.i(bVar);
            Object objU8 = i0Var.U();
            int i7 = 3;
            if (zI2 || objU8 == w0Var) {
                objU8 = new in.swiggy.android.compose.search.result.overlays.g(bVar, i7);
                i0Var.t0(objU8);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            boolean z8 = z5;
            androidx.compose.foundation.layout.r.a(h.a(nVar, (Function1) objU8), i0Var, 0);
            boolean zG3 = i0Var.g(wVar) | i0Var.i(bVar) | i0Var.d(12.0f);
            Object objU9 = i0Var.U();
            if (zG3 || objU9 == w0Var) {
                objU9 = new l0(8, wVar, bVar);
                i0Var.t0(objU9);
            }
            androidx.compose.foundation.layout.r.a(p.f(p.d(h.c(nVar, (Function1) objU9), wVar.Q1(), fVarB), fN0, wVar.X1(), fVarB), i0Var, 0);
            in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(-1832383061, new in.swiggy.android.commonsui.ui.view.quickfilter.d(fVar, 12), i0Var), i0Var, 48, 1);
            q qVarB2 = androidx.compose.ui.draw.n.b(nVar);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarB2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, function4);
            j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            j.r(i0Var, qVarD2, function8);
            q qVarP = n2.p(nVar, 30.0f, 10.0f);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6881d;
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.foundation.layout.r.a(p.d(wVar2.a(qVarP, gVar2), z8 ? in.swiggy.android.dls.compose.theme.a.f44646d : in.swiggy.android.dls.compose.theme.a.f0, androidx.compose.foundation.shape.g.a(50)), i0Var, 0);
            q qVarA = wVar2.a(n2.o(nVar, 14.0f), gVar);
            boolean zH = i0Var.h(z8);
            Object objU10 = i0Var.U();
            if (zH || objU10 == w0Var) {
                objU10 = new androidx.compose.foundation.k(z8, 3);
                i0Var.t0(objU10);
            }
            q qVarD3 = p.d(androidx.compose.ui.graphics.i0.h(qVarA, (Function1) objU10), wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            k kVarM3 = i0Var.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarD3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD2, function4);
            j.r(i0Var, kVarM3, function5);
            androidx.activity.a.u(iHashCode3, i0Var, function6, i0Var, function7);
            j.r(i0Var, qVarD4, function8);
            if (i5 != 0) {
                i0Var.j0(1342990036);
                z3 = false;
                z2 = true;
                p.a(com.google.android.play.core.appupdate.b.A0(i5, i0Var, 0), null, n2.o(nVar, 14.0f), null, o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            } else {
                z2 = true;
                z3 = false;
                i0Var.j0(1331156251);
            }
            i0Var.s(z3);
            a1.x(i0Var, z2, z2, z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 14, fVar, function0, function1, qVar);
        }
    }
}
