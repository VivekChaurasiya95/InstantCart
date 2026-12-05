package in.swiggy.address.ui.editaddressV2;

import android.content.Context;
import androidx.compose.foundation.c0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.c2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.g0;
import androidx.compose.foundation.p;
import androidx.compose.material.v1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.address.formV2.ui.e0;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.h0;
import in.swiggy.android.dls.compose.superbutton.v;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f28919a = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(9), false, 633775739);

    public static final void a(Function0 function0, Float f2, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        float fJ;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(101139045);
        int i3 = i2 | (i0Var.i(function0) ? 4 : 2) | (i0Var.g(f2) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean z2 = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z2 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new v1(21, function0);
                i0Var.t0(objU);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, p.k(nVar, false, null, null, null, (Function0) objU, 15));
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            j0 j0Var = (j0) i0Var.k(k0.f44780a);
            ThemeType themeType = (ThemeType) i0Var.k(s.f37745a);
            String strD = (f2 == null || f2.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? "Add a new address" : w.D("Add a new address (within ", String.format("%.0f", Arrays.copyOf(new Object[]{f2}, 1)), " km)");
            q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            q qVarP = n2.p(nVar, 48.0f, 28.0f);
            themeType.getClass();
            j0Var.getClass();
            if (themeType == ThemeType.TOING) {
                i0Var.j0(418395775);
                fJ = kotlin.jvm.internal.m.j(i0Var, j0Var.f44773c);
                z = false;
                i0Var.s(false);
            } else {
                z = false;
                i0Var.j0(418398482);
                i0Var.s(false);
                fJ = 6.0f;
            }
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(fJ);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(z);
            c0 c0VarA = com.facebook.appevents.j.a(wVar.X1(), 1.0f);
            q qVarG = p.g(qVarP, c0VarA.f2969a, c0VarA.b, fVarB);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, z);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.address.utils.a.f28926a[themeType.ordinal()] == 1 ? in.swiggy.android.composer.c.ic_address_add_toing : in.swiggy.android.composer.c.ic_address_add, i0Var, 0), "Add Address Icon", null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 124);
            i0Var.s(true);
            x.g(strD, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, new r1(1.0f, true)), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var = i0Var;
            i0Var.s(true);
            q qVarG2 = n2.g(n2.e(nVar, 1.0f), 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            r.a(p.d(qVarG2, wVar2.m1(), androidx.compose.ui.graphics.i0.b), i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(function0, f2, i2, 13);
        }
    }

    public static final void b(String str, Function0 function0, String str2, String str3, q qVar, boolean z, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        boolean z2;
        int i5;
        function0.getClass();
        str2.getClass();
        str3.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(162365117);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.g(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.g(str3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        int i6 = i3 & 32;
        if (i6 != 0) {
            i5 = i4 | 196608;
            z2 = z;
        } else {
            z2 = z;
            i5 = i4 | (i0Var.h(z2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        }
        if (i0Var.Z(i5 & 1, (74899 & i5) != 74898)) {
            if (i6 != 0) {
                z2 = false;
            }
            String strD = StringsKt.T(str) ? "Update delivery address for this order?" : w.D("Update Delivery address to ", str, "?");
            androidx.compose.ui.text.h hVarJ = coil3.svg.internal.a.j(b.f28871a, i0Var);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            int i7 = i5;
            q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.layout.c.a(1.6842105f, n2.e(nVar, 1.0f), false), 4.0f, 4.0f, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.b;
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            String str4 = strD;
            boolean z3 = z2;
            coil.compose.l.a(str2, null, wVar.a(qVarN, gVar2), null, null, o.f7681d, null, i0Var, ((i7 >> 6) & 14) | 1572912, 952);
            q qVarK = androidx.compose.foundation.layout.k.k(n2.f3607c, 16.0f);
            z0 z0VarD2 = r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            q qVarE = n2.e(nVar, 1.0f);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            n1.a(i0Var, n2.g(nVar, 26.0f));
            coil.compose.l.a(str3, null, null, null, null, null, null, i0Var, ((i7 >> 9) & 14) | 48, 1020);
            n1.a(i0Var, n2.g(nVar, 4.0f));
            x.g(str4, TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 3, new androidx.compose.ui.text.style.j(3), 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8072);
            n1.a(i0Var, n2.g(nVar, 8.0f));
            x.d(null, hVarJ, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, null, false, i0Var, 3456, 2001);
            n1.a(i0Var, n2.g(nVar, 24.0f));
            i0Var.s(true);
            in.swiggy.android.instamart_widgets.di.b.i(new y(new in.swiggy.android.dls.compose.superbutton.o(null), in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, z3 ? in.swiggy.android.dls.compose.superbutton.d.f44487a : in.swiggy.android.dls.compose.superbutton.e.f44492a, z3 ? v.f44518a : in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, "Confirm Address", (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function0, 1792), wVar.a(nVar, androidx.compose.ui.b.f6885h), null, null, null, null, i0Var, 0, 60);
            i0Var = i0Var;
            i0Var.s(true);
            i0Var.s(true);
            z2 = z3;
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c(str, function0, str2, str3, qVar, z2, i2, i3, 0);
        }
    }

    public static final void c(Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-681806645);
        int i3 = (i0Var2.g(null) ? 4 : 2) | i2 | (i0Var2.i(function0) ? 32 : 16);
        if (i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            q qVarL = androidx.compose.foundation.layout.k.l(n2.f3607c, 16.0f, 20.0f);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var2, 54);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = androidx.compose.ui.j.d(i0Var2, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function1);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            int iS = ((androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h)).S(76.0f);
            String strM = in.swiggy.android.commons.utils.imageutil.g.m(iS, iS, 480, null, "Track%20screen%20V4/error.png", false, false, false, false);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            coil.compose.l.a(strM, null, n2.o(nVar, 76.0f), null, null, null, null, i0Var2, 432, 1016);
            i0Var2.j0(636582645);
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.address_half_card_generic_error);
            i0Var2.s(false);
            x.g(strA, TextStyleV2.HEADER2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f)), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var2, 3504, 0, 8144);
            n1.a(i0Var2, n2.g(nVar, 24.0f));
            in.swiggy.android.instamart_widgets.di.b.i(new y(new in.swiggy.android.dls.compose.superbutton.p(144.0f, ""), new in.swiggy.android.dls.compose.superbutton.m(h0.f44508c), in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.address_half_card_reload), (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function0, 1792), null, null, null, null, null, i0Var2, 0, 62);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(function0, i2, 0);
        }
    }

    public static final void d(m0 m0Var, m0 m0Var2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z;
        androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-580331080);
        int i4 = i2 | (i0Var.g(m0Var) ? 4 : 2);
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarE = n2.e(nVar, 1.0f);
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA = z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            i3 = 14;
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            q qVarE2 = n2.e(nVar, 1.0f);
            long j2 = androidx.compose.ui.graphics.a0.f7009e;
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            q qVarL = androidx.compose.foundation.layout.k.l(p.d(qVarE2, j2, u0Var), 16.0f, 20.0f);
            a0 a0VarA2 = z.a(dVar, eVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarL);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            int i5 = (i4 & 14) | 48;
            g(m0Var, 44.0f, i0Var, i5);
            i0Var.s(true);
            q qVarO = androidx.compose.foundation.layout.k.o(p.d(n2.e(nVar, 1.0f), j2, u0Var), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f, 2);
            a0 a0VarA3 = z.a(dVar, eVar, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA3, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            g(m0Var, 23.0f, i0Var, i5);
            r.a(p.d(n2.g(com.swiggy.gandalf.widgets.v2.h.l(nVar, 12.0f, i0Var, nVar, 1.0f), 1.0f), androidx.compose.ui.graphics.i0.b(436340236), u0Var), i0Var, 6);
            float f2 = 16.0f;
            n1.a(i0Var, n2.g(nVar, 16.0f));
            i0Var.j0(1050204528);
            int i6 = 0;
            while (i6 < 3) {
                g(m0Var, 40.0f, i0Var, i5);
                if (i6 < 2) {
                    x0.D(i0Var, 1319418627, nVar, f2, i0Var);
                    z = false;
                } else {
                    z = false;
                    i0Var.j0(-2058106499);
                }
                i0Var.s(z);
                i6++;
                f2 = 16.0f;
            }
            i0Var.s(false);
            i0Var.s(true);
            q qVarO2 = androidx.compose.foundation.layout.k.o(p.d(n2.e(nVar, 1.0f), androidx.compose.ui.graphics.a0.f7009e, u0Var), 16.0f, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            a0 a0VarA4 = z.a(dVar, eVar, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function6 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA4, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM4, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
            g(m0Var, 23.0f, i0Var, i5);
            n1.a(i0Var, n2.g(nVar, 20.0f));
            g(m0Var, 40.0f, i0Var, i5);
            n1.a(i0Var, n2.g(nVar, 10.0f));
            g(m0Var, 40.0f, i0Var, i5);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i3 = 14;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.f(m0Var, m0Var2, i2, i3);
        }
    }

    public static final void e(final y2 y2Var, final y2 y2Var2, final y2 y2Var3, final Function1 function1, final Function0 function0, final Function0 function2, final Function0 function3, final Function0 function4, final String str, final String str2, final String str3, final Function1 function5, final Function0 function6, final Float f2, final Integer num, androidx.compose.runtime.m mVar, final int i2) {
        y2Var.getClass();
        y2Var2.getClass();
        y2Var3.getClass();
        function1.getClass();
        function0.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        function5.getClass();
        function6.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-843461868);
        int i3 = i2 | (i0Var.g(y2Var) ? 4 : 2) | (i0Var.g(y2Var2) ? 32 : 16) | (i0Var.g(y2Var3) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function0) ? 16384 : 8192) | (i0Var.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function3) ? 1048576 : 524288) | (i0Var.i(function4) ? 8388608 : 4194304) | (i0Var.g(str) ? 67108864 : 33554432) | (i0Var.g(str2) ? 536870912 : 268435456);
        if (i0Var.Z(i3 & 1, ((i3 & 306783379) == 306783378 && (((((i0Var.g(str3) ? (char) 4 : (char) 2) | (i0Var.i(function5) ? SafeJsonPrimitive.NULL_CHAR : (char) 16)) | (i0Var.g(f2) ? Barcode.FORMAT_PDF417 : 1024)) | (i0Var.g(num) ? 16384 : 8192)) & 9235) == 9234) ? false : true)) {
            in.swiggy.android.dls.bottomhalfcards.h.a(null, 0.75f, androidx.compose.ui.graphics.i0.b(0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, function2, false, com.facebook.appevents.c.E((Context) i0Var.k(AndroidCompositionLocals_androidKt.b)), androidx.compose.runtime.internal.g.d(-618632944, new kotlin.jvm.functions.d() { // from class: in.swiggy.address.ui.editaddressV2.h
                @Override // kotlin.jvm.functions.d
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    in.swiggy.android.composer.feature.addressHalfCard.data.a aVar;
                    Object obj5;
                    Object objI0;
                    i0 i0Var2;
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                    ((androidx.compose.foundation.layout.v) obj).getClass();
                    if ((iIntValue & 48) == 0) {
                        iIntValue |= ((i0) mVar2).h(zBooleanValue) ? 32 : 16;
                    }
                    i0 i0Var3 = (i0) mVar2;
                    if (i0Var3.Z(iIntValue & 1, (iIntValue & 145) != 144)) {
                        in.swiggy.android.composer.feature.poac.ui.event.f fVar = (in.swiggy.android.composer.feature.poac.ui.event.f) y2Var.getValue();
                        boolean z = fVar instanceof in.swiggy.android.composer.feature.poac.ui.event.b;
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        if (z) {
                            i0Var3.j0(10779870);
                            m0 m0VarF = in.swiggy.android.widget.grid.meals.view.di.a.f(0.6f, 1200, androidx.compose.ui.graphics.i0.c(4293980405L), i0Var3);
                            m0 m0VarF2 = in.swiggy.android.widget.grid.meals.view.di.a.f(0.6f, 1200, androidx.compose.ui.graphics.i0.c(4293125097L), i0Var3);
                            q qVarG = n2.g(nVar, 400.0f);
                            z0 z0VarD = r.d(gVar, false);
                            int iHashCode = Long.hashCode(i0Var3.T);
                            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                            q qVarD = androidx.compose.ui.j.d(i0Var3, qVarG);
                            androidx.compose.ui.node.g.N0.getClass();
                            Function0 function7 = androidx.compose.ui.node.f.b;
                            i0Var3.n0();
                            if (i0Var3.S) {
                                i0Var3.l(function7);
                            } else {
                                i0Var3.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var3, z0VarD, androidx.compose.ui.node.f.f7797g);
                            androidx.compose.runtime.j.r(i0Var3, kVarM, androidx.compose.ui.node.f.f7796f);
                            androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                            androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                            androidx.compose.runtime.j.r(i0Var3, qVarD, androidx.compose.ui.node.f.f7794d);
                            n.d(m0VarF, m0VarF2, i0Var3, 0);
                            i0Var3.s(true);
                            i0Var3.s(false);
                        } else {
                            boolean z2 = fVar instanceof in.swiggy.android.composer.feature.poac.ui.event.c;
                            y2 y2Var4 = y2Var2;
                            w0 w0Var = androidx.compose.runtime.l.f6605a;
                            if (z2) {
                                i0Var3.j0(11507657);
                                char c2 = 3;
                                d0 d0VarA = g0.a(0, 0, i0Var3, 3);
                                Object objU = i0Var3.U();
                                if (objU == w0Var) {
                                    objU = t.h(new androidx.compose.foundation.lazy.e(d0VarA, 3));
                                    i0Var3.t0(objU);
                                }
                                y2 y2Var5 = (y2) objU;
                                List list = (List) y2Var4.getValue();
                                if (list != null) {
                                    ArrayList arrayList = new ArrayList();
                                    for (Object obj6 : list) {
                                        char c3 = c2;
                                        if (((in.swiggy.android.composer.feature.addressHalfCard.data.a) obj6).f37794d) {
                                            arrayList.add(obj6);
                                        }
                                        c2 = c3;
                                    }
                                    obj5 = arrayList;
                                } else {
                                    obj5 = EmptyList.f87280a;
                                }
                                List list2 = (List) y2Var4.getValue();
                                if (list2 == null || (objI0 = CollectionsKt.i0(list2, CollectionsKt.I0((Iterable) obj5))) == null) {
                                    objI0 = EmptyList.f87280a;
                                }
                                Collection collection = (Collection) y2Var4.getValue();
                                Function0 function8 = function2;
                                Function0 function9 = function0;
                                if (collection == null || collection.isEmpty()) {
                                    i0Var3.j0(11980345);
                                    com.google.android.gms.ads.y.d(zBooleanValue, function8, function9, i0Var3, (iIntValue >> 3) & 14);
                                    i0Var3.s(false);
                                    i0Var2 = i0Var3;
                                } else {
                                    i0Var3.j0(12294282);
                                    q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                                    a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
                                    Object obj7 = obj5;
                                    int iHashCode2 = Long.hashCode(i0Var3.T);
                                    androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                                    q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarO);
                                    androidx.compose.ui.node.g.N0.getClass();
                                    Function0 function10 = androidx.compose.ui.node.f.b;
                                    i0Var3.n0();
                                    if (i0Var3.S) {
                                        i0Var3.l(function10);
                                    } else {
                                        i0Var3.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var3, a0VarA, androidx.compose.ui.node.f.f7797g);
                                    androidx.compose.runtime.j.r(i0Var3, kVarM2, androidx.compose.ui.node.f.f7796f);
                                    androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                                    androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                                    androidx.compose.runtime.j.r(i0Var3, qVarD2, androidx.compose.ui.node.f.f7794d);
                                    b.b(0, i0Var3, false);
                                    if (((Boolean) y2Var5.getValue()).booleanValue()) {
                                        i0Var3.j0(-32072664);
                                        q qVarA = androidx.compose.ui.draw.a.a(n2.g(n2.e(nVar, 1.0f), 4.0f), 8.0f);
                                        i0Var3.j0(468356887);
                                        z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                                        in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var);
                                        i0Var3.s(false);
                                        androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(wVar.m1(), i0Var3, 468356887);
                                        in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(z2Var);
                                        i0Var3.s(false);
                                        r.a(p.c(qVarA, com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM, new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, wVar2.m1(), 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var3, 0);
                                    } else {
                                        i0Var3.j0(-38014217);
                                    }
                                    i0Var3.s(false);
                                    r1 r1Var = new r1(1.0f, false);
                                    c2 c2VarC = androidx.compose.foundation.layout.k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7);
                                    boolean zG = i0Var3.g(function9);
                                    Float f3 = f2;
                                    boolean zG2 = zG | i0Var3.g(f3) | i0Var3.i(obj7);
                                    Function1 function11 = function1;
                                    boolean zG3 = zG2 | i0Var3.g(function11) | i0Var3.g(function8) | i0Var3.i(objI0);
                                    Object objU2 = i0Var3.U();
                                    if (zG3 || objU2 == w0Var) {
                                        objU2 = new androidx.compose.material.z(obj7, objI0, function9, f3, function11, function8, 1);
                                        i0Var3.t0(objU2);
                                    }
                                    androidx.compose.foundation.lazy.s.a(r1Var, d0VarA, c2VarC, null, null, null, false, null, (Function1) objU2, i0Var3, 384, 504);
                                    i0 i0Var4 = i0Var3;
                                    i0Var4.s(true);
                                    i0Var4.s(false);
                                    i0Var2 = i0Var4;
                                }
                                i0Var2.s(false);
                            } else if (fVar instanceof in.swiggy.android.composer.feature.poac.ui.event.a) {
                                i0Var3.j0(14490291);
                                q qVarG2 = n2.g(nVar, 400.0f);
                                z0 z0VarD2 = r.d(gVar, false);
                                int iHashCode3 = Long.hashCode(i0Var3.T);
                                androidx.compose.runtime.internal.k kVarM3 = i0Var3.m();
                                q qVarD3 = androidx.compose.ui.j.d(i0Var3, qVarG2);
                                androidx.compose.ui.node.g.N0.getClass();
                                Function0 function12 = androidx.compose.ui.node.f.b;
                                i0Var3.n0();
                                if (i0Var3.S) {
                                    i0Var3.l(function12);
                                } else {
                                    i0Var3.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var3, z0VarD2, androidx.compose.ui.node.f.f7797g);
                                androidx.compose.runtime.j.r(i0Var3, kVarM3, androidx.compose.ui.node.f.f7796f);
                                androidx.compose.runtime.j.r(i0Var3, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                                androidx.compose.runtime.j.q(i0Var3, androidx.compose.ui.node.f.f7801k);
                                androidx.compose.runtime.j.r(i0Var3, qVarD3, androidx.compose.ui.node.f.f7794d);
                                n.c(function3, i0Var3, 0);
                                i0Var3.s(true);
                                i0Var3.s(false);
                            } else {
                                boolean z3 = fVar instanceof in.swiggy.android.composer.feature.poac.ui.event.d;
                                Object obj8 = null;
                                String str4 = str2;
                                if (z3) {
                                    i0Var3.j0(14809467);
                                    List list3 = (List) y2Var4.getValue();
                                    if (list3 != null) {
                                        for (Object obj9 : list3) {
                                            if (Intrinsics.e(((in.swiggy.android.composer.feature.addressHalfCard.data.a) obj9).f37792a, ((in.swiggy.android.composer.feature.poac.ui.event.d) fVar).f38126a)) {
                                                obj8 = obj9;
                                                break;
                                            }
                                        }
                                        aVar = (in.swiggy.android.composer.feature.addressHalfCard.data.a) obj8;
                                    } else {
                                        aVar = null;
                                    }
                                    q qVarG3 = n2.g(nVar, 290.0f);
                                    String str5 = aVar != null ? aVar.f37796f : "";
                                    boolean zBooleanValue2 = ((Boolean) y2Var3.getValue()).booleanValue();
                                    Function1 function13 = function5;
                                    boolean zG4 = i0Var3.g(function13) | i0Var3.i(fVar);
                                    Object objU3 = i0Var3.U();
                                    if (zG4 || objU3 == w0Var) {
                                        objU3 = new com.moengage.pushbase.internal.action.b(function13, (in.swiggy.android.composer.feature.poac.ui.event.d) fVar, false, 15);
                                        i0Var3.t0(objU3);
                                    }
                                    n.b(str5, (Function0) objU3, str4, str3, qVarG3, zBooleanValue2, i0Var3, 24576, 0);
                                    i0Var3.s(false);
                                } else {
                                    if (!(fVar instanceof in.swiggy.android.composer.feature.poac.ui.event.e)) {
                                        throw w.y(-1800765899, i0Var3, false);
                                    }
                                    i0Var3.j0(15459413);
                                    b.a(str4, str, num, function4, n2.g(nVar, 290.0f), i0Var3, 24576);
                                    i0Var3.s(false);
                                }
                            }
                        }
                    } else {
                        i0Var3.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, (i3 & 458752) | 100666800, 81);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(y2Var2, y2Var3, function1, function0, function2, function3, function4, str, str2, str3, function5, function6, f2, num, i2) { // from class: in.swiggy.address.ui.editaddressV2.e
                public final /* synthetic */ y2 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ y2 f28882c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function1 f28883d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f28884e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f28885f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function0 f28886g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function0 f28887h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ String f28888i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ String f28889j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ String f28890k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ Function1 f28891l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ Function0 f28892m;
                public final /* synthetic */ Float n;
                public final /* synthetic */ Integer o;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    n.e(this.f28881a, this.b, this.f28882c, this.f28883d, this.f28884e, this.f28885f, this.f28886g, this.f28887h, this.f28888i, this.f28889j, this.f28890k, this.f28891l, this.f28892m, this.n, this.o, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void f(q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-722038586);
        int i4 = i2 | 6;
        if (i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            long j2 = in.swiggy.android.composer.theme.colors.a.f38998e;
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarO = androidx.compose.foundation.layout.k.o(p.d(nVar, j2, u0Var), 16.0f, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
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
            i3 = 1;
            x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.address_outside_delivery), TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_LOW_EMPHASIS, n2.e(nVar, 1.0f), 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i3 = 1;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(qVar2, i2, i3);
        }
    }

    public static final void g(m0 m0Var, float f2, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1178361818);
        int i3 = (i0Var.g(m0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            q qVarG = n2.g(n2.e(nVar, 1.0f), f2);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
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
            r.a(p.c(androidx.compose.ui.draw.n.a(n2.g(n2.e(nVar, 1.0f), f2), androidx.compose.foundation.shape.g.b(40.0f)), m0Var, null, 6), i0Var, 0);
            r.a(p.c(n2.g(n2.e(nVar, 1.0f), f2), com.moengage.pushbase.a.A(new Pair[]{new Pair(Float.valueOf(0.5f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7014j)), new Pair(Float.valueOf(1.0f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7009e))}, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var, 0);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g(m0Var, f2, i2);
        }
    }
}
