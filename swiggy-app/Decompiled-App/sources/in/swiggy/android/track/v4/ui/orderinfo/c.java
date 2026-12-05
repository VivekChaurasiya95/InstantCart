package in.swiggy.android.track.v4.ui.orderinfo;

import androidx.compose.animation.c0;
import androidx.compose.animation.f0;
import androidx.compose.animation.g0;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.y2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import com.facebook.appevents.codeless.i;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.instamart.discovery.landing.compose.screen.m0;
import in.swiggy.android.track.v4.data.trackactions.n;
import in.swiggy.android.track.v4.data.trackactions.o;
import in.swiggy.android.track.v4.data.trackactions.p;
import in.swiggy.android.track.v4.service.a0;
import in.swiggy.android.track.v4.ui.orderinfo.widgets.e;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {
    public static final void a(p pVar, Function0 function0, Function1 function1, Function1 function2, Function0 function3, boolean z, m mVar, int i2, int i3) {
        int i4;
        Function1 function4;
        Function0 function5;
        int i5;
        boolean z2;
        int i6;
        Function0 function6;
        boolean z3;
        Function0 function7;
        Function0 function8 = function0;
        pVar.getClass();
        function8.getClass();
        function1.getClass();
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1905061748);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(pVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(function8) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            function4 = function2;
            i4 |= i0Var.i(function4) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function4 = function2;
        }
        int i7 = i3 & 16;
        if (i7 != 0) {
            i5 = i4 | 24576;
            function5 = function3;
        } else {
            function5 = function3;
            i5 = i4 | (i0Var.i(function5) ? 16384 : 8192);
        }
        int i8 = i3 & 32;
        if (i8 != 0) {
            i6 = i5 | 196608;
            z2 = z;
        } else {
            z2 = z;
            i6 = i5 | (i0Var.h(z2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        }
        if (i0Var.Z(i6 & 1, (74899 & i6) != 74898)) {
            w0 w0Var = l.f6605a;
            if (i7 != 0) {
                Object objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new a0(1);
                    i0Var.t0(objU);
                }
                function7 = (Function0) objU;
            } else {
                function7 = function5;
            }
            boolean z4 = i8 != 0 ? false : z2;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = t.p(Boolean.FALSE);
                i0Var.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            Boolean bool = (Boolean) h1Var.getValue();
            bool.booleanValue();
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new TrackActionsScreenKt$TrackActionsScreen$2$1(h1Var, null);
                i0Var.t0(objU3);
            }
            j.g(i0Var, bool, (Function2) objU3);
            boolean z5 = (i6 & 896) == 256;
            Object objU4 = i0Var.U();
            if (z5 || objU4 == w0Var) {
                objU4 = new androidx.compose.foundation.text.t(function1, h1Var, 9);
                i0Var.t0(objU4);
            }
            Function1 function9 = (Function1) objU4;
            k0 k0Var = n2.f3607c;
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD = androidx.compose.foundation.p.d(k0Var, wVar.r0(), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            g.N0.getClass();
            Function0 function10 = f.b;
            i0Var.n0();
            int i9 = i6;
            if (i0Var.S) {
                i0Var.l(function10);
            } else {
                i0Var.w0();
            }
            j.r(i0Var, z0VarD, f.f7797g);
            j.r(i0Var, kVarM, f.f7796f);
            j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
            j.q(i0Var, f.f7801k);
            j.r(i0Var, qVarD2, f.f7794d);
            if (pVar.equals(o.f66784a)) {
                i0Var.j0(27417081);
                b(function8, i0Var, (i9 >> 3) & 14);
                i0Var.s(false);
            } else if (pVar instanceof in.swiggy.android.track.v4.data.trackactions.m) {
                i0Var.j0(27420720);
                c((in.swiggy.android.track.v4.data.trackactions.m) pVar, function0, function9, function4, function7, z4, i0Var, i9 & 523390);
                function8 = function0;
                i0Var.s(false);
            } else {
                if (!(pVar instanceof n)) {
                    throw defpackage.w.y(27415645, i0Var, false);
                }
                i0Var.j0(27434080);
                s.g((n) pVar, function8, i0Var, i9 & 126);
                i0Var.s(false);
            }
            boolean zBooleanValue = ((Boolean) h1Var.getValue()).booleanValue();
            f0 f0VarE = c0.e(null, 3);
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = new in.swiggy.android.tejas.feature.tracking.a(14);
                i0Var.t0(objU5);
            }
            f0 f0VarA = f0VarE.a(c0.q((Function1) objU5));
            g0 g0VarF = c0.f(null, 3);
            Object objU6 = i0Var.U();
            if (objU6 == w0Var) {
                objU6 = new in.swiggy.android.tejas.feature.tracking.a(15);
                i0Var.t0(objU6);
            }
            androidx.compose.animation.o.d(zBooleanValue, androidx.compose.foundation.layout.k.o(z2.k(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.ui.n.b, androidx.compose.ui.b.f6885h)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 7), f0VarA, g0VarF.a(c0.t((Function1) objU6)), null, a.f67310a, i0Var, 200064, 16);
            i0Var.s(true);
            function6 = function7;
            z3 = z4;
        } else {
            i0Var.c0();
            function6 = function5;
            z3 = z2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.ui.editaddressV2.c(pVar, function8, function1, function2, function6, z3, i2, i3, 3);
        }
    }

    public static final void b(Function0 function0, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(786133802);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            e.n(function0, i0Var, i3 & 14);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new m0(function0, i2, 1);
        }
    }

    public static final void c(in.swiggy.android.track.v4.data.trackactions.m mVar, Function0 function0, Function1 function1, Function1 function2, Function0 function3, boolean z, m mVar2, int i2) {
        ArrayList arrayList;
        boolean z2;
        int i3;
        boolean z3;
        Function1 function4 = function2;
        i0 i0Var = (i0) mVar2;
        i0Var.l0(723325896);
        int i4 = (i2 & 6) == 0 ? (i0Var.i(mVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.i(function4) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var.i(function3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= i0Var.h(z) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i4 & 1, (74899 & i4) != 74898)) {
            List list = mVar.f66752a;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof in.swiggy.android.track.v4.data.trackactions.k) {
                    arrayList2.add(obj);
                }
            }
            in.swiggy.android.track.v4.data.trackactions.k kVar = (in.swiggy.android.track.v4.data.trackactions.k) CollectionsKt.firstOrNull(arrayList2);
            List list2 = mVar.f66752a;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list2) {
                if (!(((in.swiggy.android.track.v4.data.trackactions.l) obj2) instanceof in.swiggy.android.track.v4.data.trackactions.k)) {
                    arrayList3.add(obj2);
                }
            }
            k0 k0Var = n2.f3607c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
            g.N0.getClass();
            Function0 function5 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function5);
            } else {
                i0Var.w0();
            }
            Function2 function6 = f.f7797g;
            j.r(i0Var, a0VarA, function6);
            Function2 function7 = f.f7796f;
            j.r(i0Var, kVarM, function7);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function8 = f.f7800j;
            j.r(i0Var, numValueOf, function8);
            Function1 function9 = f.f7801k;
            j.q(i0Var, function9);
            Function2 function10 = f.f7794d;
            j.r(i0Var, qVarD, function10);
            if (kVar == null) {
                i0Var.j0(-1763999990);
                i0Var.s(false);
                arrayList = arrayList3;
                z3 = false;
                z2 = true;
                i3 = 131072;
            } else {
                i0Var.j0(-1763999989);
                q qVarL = i.L(androidx.compose.ui.n.b, 1.0f);
                z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                k kVarM2 = i0Var.m();
                q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarL);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function5);
                } else {
                    i0Var.w0();
                }
                j.r(i0Var, z0VarD, function6);
                j.r(i0Var, kVarM2, function7);
                androidx.activity.a.u(iHashCode2, i0Var, function8, i0Var, function9);
                j.r(i0Var, qVarD2, function10);
                String str = kVar.f66750a;
                String str2 = kVar.b;
                List list3 = kVar.f66751c;
                arrayList = arrayList3;
                z2 = true;
                i3 = 131072;
                z3 = false;
                e.f(((i4 << 3) & 896) | ((i4 << 6) & 57344), i0Var, str, str2, list3, function0, function1);
                i0Var.s(true);
                i0Var.s(false);
            }
            i0Var.j0(497302466);
            WeakHashMap weakHashMap = y2.v;
            float fA = z2.h(com.moengage.core.internal.utils.a.q(i0Var).f3696e, i0Var).a();
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(z3);
            d0Var.getClass();
            c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fA + 32.0f, 7);
            i0Var.s(z3);
            boolean zI = i0Var.i(arrayList) | ((i4 & 7168) == 2048 ? z2 : z3) | ((i4 & 57344) == 16384 ? z2 : z3) | ((i4 & 458752) == i3 ? z2 : z3);
            Object objU = i0Var.U();
            if (zI || objU == l.f6605a) {
                function4 = function2;
                objU = new androidx.compose.foundation.text.selection.a(arrayList, function3, function4, z);
                i0Var.t0(objU);
            } else {
                function4 = function2;
            }
            androidx.compose.foundation.lazy.s.a(k0Var, null, c2VarC, null, null, null, false, null, (Function1) objU, i0Var, 6, 506);
            i0Var = i0Var;
            i0Var.s(z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.k(mVar, function0, function1, function4, function3, z, i2);
        }
    }
}
