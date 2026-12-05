package in.swiggy.android.composer.feature.referral.ui.pop;

import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.b3;
import androidx.compose.material.k1;
import androidx.compose.material.y2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.text.b1;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.composer.feature.referral.data.b0;
import in.swiggy.android.composer.feature.referral.data.e1;
import in.swiggy.android.composer.feature.referral.data.v;
import in.swiggy.android.composer.feature.referral.ui.q0;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class o {
    public static final void a(String str, in.swiggy.android.composer.feature.referral.data.a aVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1492047050);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.i(aVar) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(n2.e(nVar, 1.0f), in.swiggy.android.composer.theme.colors.a.f38995a.e(), androidx.compose.ui.graphics.i0.b);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            if (str != null) {
                i0Var.j0(2031483937);
                m.c(i3 & 14, i0Var, null, str);
            } else {
                i0Var.j0(2027276462);
            }
            i0Var.s(false);
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (d0) i0Var.k(z2Var), nVar, 24.0f));
            in.swiggy.android.widget.list.unserviceable.restaurant.di.b.d(aVar.f38134c, null, 127.0f, 122.0f, null, null, BusinessLine.Food, i0Var, 1576320, 50);
            i0Var.j0(1043118094);
            n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (d0) i0Var.k(z2Var), nVar, 16.0f));
            String str2 = aVar.f38133a;
            i0Var.j0(2031896981);
            x.g(str2, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.m(54.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f)), 2, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 28080, 0, 8128);
            x0.u(i0Var, false, nVar, 3.0f, i0Var);
            String str3 = aVar.b;
            i0Var.j0(2032386812);
            x.g(str3, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.m(54.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f)), 2, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 28080, 0, 8128);
            x0.u(i0Var, false, nVar, 15.0f, i0Var);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 82.0f, 5);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.ON;
            String str4 = aVar.f38136e;
            in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.b;
            boolean zI = i0Var.i(aVar) | ((i3 & 896) == 256);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new d(3, function0, aVar);
                i0Var.t0(objU);
            }
            in.swiggy.android.instamart_widgets.di.b.i(new y(in.swiggy.android.dls.compose.superbutton.n.f44511e, in.swiggy.android.dls.compose.superbutton.l.b, in.swiggy.android.dls.compose.superbutton.c.f44481c, in.swiggy.android.dls.compose.superbutton.e.f44492a, w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str4, (String) null, hVar, (Function0) objU, 1280), qVarO, null, null, null, null, i0Var, 48, 60);
            i0Var = i0Var;
            i0Var.s(true);
            Unit unit = Unit.f87273a;
            boolean zI2 = i0Var.i(aVar);
            Object objU2 = i0Var.U();
            if (zI2 || objU2 == w0Var) {
                objU2 = new SnaccInviteType1CardViewKt$ContactPermissionRequestView$2$1(aVar, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(str, aVar, function0, i2, 10);
        }
    }

    public static final void b(String str, in.swiggy.android.composer.feature.referral.data.a aVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        in.swiggy.android.composer.feature.referral.data.o oVar;
        androidx.compose.ui.n nVar;
        Function0 function0;
        Function2 function2;
        Function2 function3;
        androidx.compose.ui.e eVar;
        Function2 function4;
        Function2 function5;
        boolean z;
        Function0 function6;
        str.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1883176479);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function1) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new a(0);
                i0Var.t0(objU);
            }
            in.swiggy.android.composer.feature.referral.data.o oVar2 = (in.swiggy.android.composer.feature.referral.data.o) i0Var.k(new z2((Function0) objU));
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(n2.e(nVar2, 1.0f), in.swiggy.android.composer.theme.colors.a.f38995a.e(), androidx.compose.ui.graphics.i0.b);
            androidx.compose.ui.e eVar2 = androidx.compose.ui.b.f6890m;
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, eVar2, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function7 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function7);
            } else {
                i0Var.w0();
            }
            Function2 function8 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function9);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function10 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function10);
            Function1 function11 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function12);
            if (str.length() > 0) {
                i0Var.j0(2044815944);
                i4 = i3;
                nVar = nVar2;
                function5 = function12;
                function4 = function10;
                function0 = function7;
                function2 = function9;
                function3 = function8;
                eVar = eVar2;
                z = false;
                oVar = oVar2;
                x.g(str, TextStyleV2.HEADER2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.m(80.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar2, 1.0f)), 2, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, (i4 & 14) | 28080, 0, 8128);
                i0Var = i0Var;
            } else {
                i4 = i3;
                oVar = oVar2;
                nVar = nVar2;
                function0 = function7;
                function2 = function9;
                function3 = function8;
                eVar = eVar2;
                function4 = function10;
                function5 = function12;
                z = false;
                i0Var.j0(2042114263);
            }
            i0Var.s(z);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n1.a(i0Var, n2.g(nVar, 16.0f));
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(26.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.w(n2.e(nVar, 1.0f), null, 3));
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarM);
            i0Var.n0();
            if (i0Var.S) {
                function6 = function0;
                i0Var.l(function6);
            } else {
                function6 = function0;
                i0Var.w0();
            }
            Function2 function13 = function3;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function13);
            Function2 function14 = function2;
            androidx.compose.runtime.j.r(i0Var, kVarM2, function14);
            Function2 function15 = function4;
            androidx.activity.a.u(iHashCode2, i0Var, function15, i0Var, function11);
            Function2 function16 = function5;
            androidx.compose.runtime.j.r(i0Var, qVarD3, function16);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 56.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
            String str2 = oVar.f38256a;
            String str3 = oVar.f38256a;
            BusinessLine businessLine = BusinessLine.Food;
            Function0 function17 = function6;
            in.swiggy.android.widget.list.unserviceable.restaurant.di.b.d(str2, qVarO, 20.0f, 20.0f, null, null, businessLine, i0Var, 1576320, 48);
            m.e(aVar, function1, new r1(1.0f, true), i0Var, (i4 >> 3) & 126);
            androidx.compose.ui.q qVarC = n2.c(nVar, 1.0f);
            a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3591g, eVar, i0Var, 6);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarC);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function17);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function13);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function14);
            androidx.activity.a.u(iHashCode3, i0Var, function15, i0Var, function11);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function16);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            in.swiggy.android.widget.list.unserviceable.restaurant.di.b.d(str3, androidx.compose.foundation.layout.k.o(nVar, 14.0f, 16.0f, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 14.0f, 14.0f, null, null, businessLine, i0Var, 1576320, 48);
            n1.a(i0Var, n2.g(nVar, 213.0f));
            in.swiggy.android.widget.list.unserviceable.restaurant.di.b.d(str3, androidx.compose.foundation.layout.k.o(nVar, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 29.0f, 29.0f, null, null, businessLine, i0Var, 1576368, 48);
            i0Var.s(true);
            i0Var.s(true);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.swiggy.gandalf.widgets.v2.h.D(nVar, 32.0f, i0Var, true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je((Object) str, (Object) aVar, (kotlin.f) function1, i2, 5);
        }
    }

    public static final void c(Function1 function1, String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1324891518);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(function1) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String str2 = ((in.swiggy.android.composer.feature.referral.data.o) i0Var.k(s.f38558a)).b;
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.everyone_on_snacc);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.snacc_share_description);
            String strA3 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.snacc_share_cta);
            boolean z = ((i3 & 112) == 32) | ((i3 & 14) == 4);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new n(function1, str, 0);
                i0Var.t0(objU);
            }
            d(0, 32, i0Var, str2, strA, strA2, strA3, (Function0) objU, null);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.b(function1, str, i2, 1);
        }
    }

    public static final void d(int i2, int i3, androidx.compose.runtime.m mVar, String str, String str2, String str3, String str4, Function0 function0, Function0 function1) {
        Function0 function2;
        int i4;
        i0 i0Var;
        Function0 function3;
        Function0 function4;
        str2.getClass();
        str3.getClass();
        str4.getClass();
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-510428964);
        int i5 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.g(str2) ? 32 : 16) | (i0Var2.g(str3) ? 256 : 128) | (i0Var2.g(str4) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(function0) ? 16384 : 8192);
        int i6 = i3 & 32;
        if (i6 != 0) {
            i4 = i5 | 196608;
            function2 = function1;
        } else {
            function2 = function1;
            i4 = i5 | (i0Var2.i(function2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        }
        if (i0Var2.Z(i4 & 1, (74899 & i4) != 74898)) {
            if (i6 != 0) {
                function2 = null;
            }
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(n2.f3607c, in.swiggy.android.composer.theme.colors.a.f38995a.e(), androidx.compose.ui.graphics.i0.b);
            i0Var2.j0(1043118094);
            z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) i0Var2.k(z2Var);
            i0Var2.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarD, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function5);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
            Function0 function6 = function2;
            int i7 = i4;
            in.swiggy.android.widget.list.unserviceable.restaurant.di.b.d(str, null, 125.0f, 125.0f, null, "Error illustration", BusinessLine.Food, i0Var2, (i4 & 14) | 1772928, 18);
            i0Var2.j0(1043118094);
            d0 d0Var2 = (d0) i0Var2.k(z2Var);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            n1.a(i0Var2, com.swiggy.gandalf.widgets.v2.h.k(i0Var2, false, d0Var2, nVar, 16.0f));
            x.g(str2, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.m(45.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f)), 2, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var2, ((i7 >> 3) & 14) | 28080, 0, 8128);
            i0Var2.j0(1043118094);
            n1.a(i0Var2, com.swiggy.gandalf.widgets.v2.h.k(i0Var2, false, (d0) i0Var2.k(z2Var), nVar, 4.0f));
            x.g(str3, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.m(54.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.e(nVar, 1.0f)), 2, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var2, ((i7 >> 6) & 14) | 28080, 0, 8128);
            n1.a(i0Var2, n2.g(nVar, 15.0f));
            androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 82.0f, 5);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.ON;
            in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.b;
            boolean z = (i7 & 57344) == 16384;
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(12, function0);
                i0Var2.t0(objU);
            }
            in.swiggy.android.instamart_widgets.di.b.i(new y(in.swiggy.android.dls.compose.superbutton.n.f44511e, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.c.f44481c, in.swiggy.android.dls.compose.superbutton.e.f44492a, w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str4, (String) null, hVar, (Function0) objU, 1280), qVarO2, null, null, null, null, i0Var2, 48, 60);
            i0Var = i0Var2;
            i0Var.s(true);
            Unit unit = Unit.f87273a;
            boolean z2 = (i7 & 458752) == 131072;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                function4 = function6;
                objU2 = new SnaccErrorStateViewKt$SnaccErrorStateView$2$1(function4, null);
                i0Var.t0(objU2);
            } else {
                function4 = function6;
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU2);
            function3 = function4;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            function3 = function2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(str, str2, str3, str4, function0, function3, i2, i3, 12);
        }
    }

    public static final void e(b0 b0Var, Function1 function1, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.composer.feature.referral.data.a aVar = b0Var.f38155f;
        function1.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1123420705);
        int i3 = (i0Var.i(b0Var) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, androidx.compose.ui.n.b);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            e1 e1Var = b0Var.f38156g;
            if (aVar != null) {
                i0Var.j0(-1642228574);
                b((String) b0Var.f38158i.getF87262a(), aVar, function1, i0Var, (i3 << 3) & 896);
            } else {
                i0Var.j0(-1645665575);
            }
            i0Var.s(false);
            in.swiggy.android.composer.feature.referral.data.a aVar2 = e1Var != null ? e1Var.f38207j : null;
            if (aVar2 == null) {
                i0Var.j0(-1641965912);
            } else {
                i0Var.j0(-1641965911);
                a(e1Var.b, aVar2, function0, i0Var, i3 & 896);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(b0Var, function1, function0, i2, 9);
        }
    }

    public static final void f(Function0 function0, v vVar, Function1 function1, float f2, Function1 function2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z;
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(133877618);
        int i4 = i2 | (i0Var.i(function0) ? 4 : 2) | (i0Var.i(vVar) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.d(f2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192);
        if (i0Var.Z(i4 & 1, (i4 & 9363) != 9362)) {
            Unit unit = Unit.f87273a;
            boolean z2 = (57344 & i4) == 16384;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var) {
                objU = new SnaccReferralErrorCardKt$SnaccReferralErrorCard$3$1(function2, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU);
            k0 k0Var = n2.f3607c;
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, k0Var), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), in.swiggy.android.composer.theme.colors.a.f38995a.e(), androidx.compose.ui.graphics.i0.b);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
            androidx.compose.material.z2 z2VarA = y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.fifteen_percent_black), false);
            boolean z3 = (i4 & 14) == 4;
            Object objU3 = i0Var.U();
            if (z3 || objU3 == w0Var) {
                objU3 = new in.swiggy.android.composer.feature.landing.floatingbottom.d(14, function0);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(nVar, lVar, z2VarA, false, null, null, (Function0) objU3, 28);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_back_arrow_20dp, i0Var, 0);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            i0Var = i0Var;
            androidx.compose.foundation.p.a(cVarA0, "", qVarI, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.graphics.a0.c(0.6f, wVar.K(), 14), 5), i0Var, 56, 56);
            androidx.compose.ui.q qVarL = com.swiggy.gandalf.widgets.v2.h.l(nVar, 80.0f, i0Var, nVar, 1.0f);
            i0Var.j0(1043118094);
            d0 d0Var2 = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarL);
            a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.n, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarM);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
            String str = vVar.f38285a;
            in.swiggy.android.composer.feature.referral.data.k kVar = vVar.f38287d;
            if (str == null) {
                i0Var.j0(332857678);
                i0Var.s(false);
                i3 = 3;
            } else {
                i0Var.j0(332857679);
                i3 = 3;
                x.g(str, TextStyleV2.HEADER1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8152);
                i0Var = i0Var;
                com.swiggy.gandalf.widgets.v2.h.D(nVar, 100.0f, i0Var, false);
            }
            in.swiggy.android.widget.list.unserviceable.restaurant.di.b.d(vVar.f38286c, null, 170.0f, 170.0f, null, null, BusinessLine.Food, i0Var, 1576320, 50);
            if (vVar.b == null) {
                i0Var.j0(333434557);
            } else {
                x0.D(i0Var, 333434558, nVar, 100.0f, i0Var);
                i0 i0Var2 = i0Var;
                x.g(vVar.b, TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_MED_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(i3), 0, false, null, false, null, null, null, i0Var2, 432, 0, 8152);
                i0Var = i0Var2;
            }
            boolean z4 = false;
            i0Var.s(false);
            n1.a(i0Var, n2.g(nVar, 17.0f));
            String str2 = kVar.b;
            if (str2 == null) {
                i0Var.j0(333896364);
                i0Var.s(false);
                z = true;
            } else {
                i0Var.j0(333896365);
                String str3 = kVar.f38241a;
                if (str3 == null) {
                    i0Var.j0(465525043);
                    i0Var.s(false);
                    z = true;
                } else {
                    i0Var.j0(465525044);
                    in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
                    ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.ON;
                    in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.b;
                    boolean zG = i0Var.g(str2) | ((i4 & 896) == 256);
                    Object objU4 = i0Var.U();
                    if (zG || objU4 == w0Var) {
                        z = true;
                        objU4 = new n(function1, str2, 1);
                        i0Var.t0(objU4);
                    } else {
                        z = true;
                    }
                    i0 i0Var3 = i0Var;
                    in.swiggy.android.instamart_widgets.di.b.i(new y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str3, (String) null, hVar, (Function0) objU4, 1280), null, null, null, null, null, i0Var3, 0, 62);
                    i0Var = i0Var3;
                    z4 = false;
                    i0Var.s(false);
                }
                i0Var.s(z4);
            }
            i0Var.s(z);
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r(function0, vVar, function1, f2, function2, i2, 0);
        }
    }

    public static final void g(androidx.compose.ui.q qVar, String str, Function1 function1, Function0 function0, Function0 function2, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        androidx.compose.ui.q qVar2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1868192292);
        int i3 = i2 | 438 | (i0Var2.g(str) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(function1) ? 16384 : 8192) | (i0Var2.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var2.i(function2) ? 1048576 : 524288) | 918552576;
        if (i0Var2.Z(i3 & 1, (306783379 & i3) != 306783378)) {
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.l(EmptyCoroutineContext.f87364a, i0Var2);
                i0Var2.t0(objU);
            }
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.p("");
                i0Var2.t0(objU2);
            }
            Object objU3 = i0Var2.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.p(null);
                i0Var2.t0(objU3);
            }
            Intrinsics.e(null, q0.f38580a);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.a(com.swiggy.gandalf.widgets.v2.h.j(i0Var2, n2.e(in.swiggy.android.composer.utils.a.d(nVar, "search_bar_place_holder"), 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2), androidx.compose.foundation.shape.g.b(12.0f)), 1.0f, com.google.android.gms.dynamite.f.b0(i0Var2).o1(), androidx.compose.foundation.shape.g.b(12.0f)), com.google.android.gms.dynamite.f.b0(i0Var2).r0(), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function8);
            boolean z = ((57344 & i3) == 16384) | ((3670016 & i3) == 1048576);
            Object objU4 = i0Var2.U();
            if (z || objU4 == w0Var) {
                objU4 = new d(5, function1, function2);
                i0Var2.t0(objU4);
            }
            androidx.compose.ui.q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var2, n2.e(n2.g(androidx.compose.foundation.p.k(nVar, false, null, null, null, (Function0) objU4, 15), 50.0f), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 1);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarJ);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function4);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var2, function6, i0Var2, function7);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function8);
            i0Var2.j0(1170076685);
            qVar2 = nVar;
            com.facebook.appevents.codeless.i.a(str == null ? "" : str, com.swiggy.gandalf.widgets.v2.h.j(i0Var2, j2.a(in.swiggy.android.composer.utils.a.d(nVar, "search_bar_text"), 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2), b1.b(com.google.android.gms.dynamite.f.q0(i0Var2).o, com.google.android.gms.dynamite.f.b0(i0Var2).f(), 0L, null, null, 0L, 0, 0L, null, null, 16777214), 1, null, 2, false, i0Var2, 199680, 208);
            k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_search_20dp, i0Var2, 0), null, com.swiggy.gandalf.widgets.v2.h.j(i0Var2, in.swiggy.android.composer.utils.a.d(qVar2, "search_bar_icon"), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2), com.google.android.gms.dynamite.f.b0(i0Var2).f(), i0Var2, 56, 0);
            i0Var = i0Var2;
            a1.x(i0Var, false, true, true);
            Unit unit = Unit.f87273a;
            boolean z2 = (i3 & 458752) == 131072;
            Object objU5 = i0Var.U();
            if (z2 || objU5 == w0Var) {
                objU5 = new SnaccSearchBarPlaceHolderKt$SnaccSearchBarPlaceHolder$5$1(function0, null);
                i0Var.t0(objU5);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU5);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(qVar2, (Object) str, (Object) function1, (Object) function0, (Object) function2, i2, 13);
        }
    }
}
