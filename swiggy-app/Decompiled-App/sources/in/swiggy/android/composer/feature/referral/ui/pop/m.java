package in.swiggy.android.composer.feature.referral.ui.pop;

import android.content.Context;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.r1;
import androidx.compose.foundation.c0;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.b3;
import androidx.compose.material.f0;
import androidx.compose.material.y2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.graphics.y0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import coil.request.CachePolicy;
import com.facebook.internal.x;
import com.google.android.gms.ads.y;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.je;
import in.swiggy.android.compose.search.result.filters.v;
import in.swiggy.android.composer.feature.referral.data.ReferralState;
import in.swiggy.android.composer.feature.referral.data.c1;
import in.swiggy.android.composer.feature.referral.data.e1;
import in.swiggy.android.composer.feature.referral.data.v0;
import in.swiggy.android.composer.feature.referral.ui.p0;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.referral.model.MastheadContactSynWidget;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class m {
    public static final void a(String str, String str2, androidx.compose.runtime.m mVar, int i2) {
        String str3;
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(466528397);
        int i4 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new a(1);
                i0Var.t0(objU);
            }
            in.swiggy.android.composer.feature.referral.data.o oVar = (in.swiggy.android.composer.feature.referral.data.o) i0Var.k(new z2((Function0) objU));
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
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
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.e eVar = androidx.compose.foundation.layout.k.f3589e;
            i2 i2VarA = g2.a(eVar, fVar, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            String str4 = oVar.f38256a;
            float f2 = h.f38518c;
            BusinessLine businessLine = BusinessLine.Food;
            l(str4, null, 18.0f, 18.0f, null, businessLine, i0Var, 1576320, 50);
            n1.a(i0Var, n2.s(nVar, 20.0f));
            String str5 = str == null ? "0" : str;
            e eVar2 = e.f38513d;
            i(y.j(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), str5, eVar2, true, i0Var, 3462, 0);
            n1.a(i0Var, n2.s(nVar, 20.0f));
            l(oVar.f38256a, null, 18.0f, 18.0f, null, businessLine, i0Var, 1576320, 50);
            i0Var.s(true);
            l(str2, w.f3660a.a(nVar, gVar), 147.0f, 75.0f, null, businessLine, i0Var, ((i4 >> 3) & 14) | 1576320, 48);
            str3 = str2;
            i0Var = i0Var;
            i2 i2VarA2 = g2.a(eVar, fVar, i0Var, 54);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            i(null, str == null ? "0" : str, eVar2, true, i0Var, 3456, 1);
            i3 = 1;
            i0Var.s(true);
            i0Var.s(true);
        } else {
            str3 = str2;
            i3 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(str, i2, i3, str3);
        }
    }

    public static final void b(androidx.compose.ui.q qVar, in.swiggy.android.composer.feature.referral.data.b bVar, Function2 function2, String str, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        qVar.getClass();
        bVar.getClass();
        function2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(806865572);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(bVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(str) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function1) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.g("referral-landing") ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            boolean zG = i0Var.g(bVar.f38147d);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                String str2 = bVar.f38147d;
                if (str2 == null) {
                    str2 = "";
                }
                objU = androidx.compose.runtime.t.p(str2);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function7);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            int i4 = i3;
            androidx.compose.ui.q qVarH = a1.h(1.0f, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), true);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var, function5, i0Var, function6);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function7);
            x.g(bVar.f38145a, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, in.swiggy.android.composer.utils.a.d(nVar, "referral_detail_title_test_tag"), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            n1.a(i0Var, n2.g(nVar, 2.0f));
            x.g(bVar.b, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, in.swiggy.android.composer.utils.a.d(nVar, "referral_detail_subtitle_test_tag"), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var = i0Var;
            i0Var.s(true);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3.0f, 5);
            in.swiggy.android.dls.compose.superbutton.p pVar = new in.swiggy.android.dls.compose.superbutton.p(90.0f, "");
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.ON;
            String str3 = (String) h1Var.getValue();
            in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.b;
            boolean zI = ((i4 & 458752) == 131072) | ((i4 & 57344) == 16384) | ((i4 & 896) == 256) | i0Var.i(bVar) | ((i4 & 7168) == 2048) | i0Var.g(h1Var);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                v vVar = new v(function1, function2, bVar, str, h1Var);
                i0Var.t0(vVar);
                objU2 = vVar;
            }
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(pVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.c.f44481c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str3, (String) null, hVar, (Function0) objU2, 1280), qVarO, null, null, null, null, i0Var, 48, 60);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r1(qVar, bVar, function2, str, function1, i2, 6);
        }
    }

    public static final void c(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str) {
        int i3;
        androidx.compose.ui.q qVar2;
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(2006910474);
        int i4 = i2 | (i0Var.g(str) ? 4 : 2) | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(1043118094);
            d0 d0Var2 = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            in.swiggy.android.composer.common.g.d(in.swiggy.android.commonsui.ui.f.divider_color, 6, 0, i0Var, j2.a(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), 1.0f));
            Locale locale = Locale.getDefault();
            locale.getClass();
            String upperCase = str.toUpperCase(locale);
            upperCase.getClass();
            x.g(upperCase, TextStyleV2.OVERLINE_NEUTRAL_BOLD_SPACED, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8152);
            i0Var.j0(1043118094);
            d0 d0Var3 = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var3.getClass();
            qVar2 = nVar;
            i3 = 2;
            in.swiggy.android.composer.common.g.d(in.swiggy.android.commonsui.ui.f.divider_color, 6, 0, i0Var, j2.a(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVar2), 1.0f));
            i0Var.s(true);
        } else {
            i3 = 2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(str, i2, i3, qVar2);
        }
    }

    public static final void d(androidx.compose.ui.q qVar, in.swiggy.android.composer.feature.referral.data.m mVar, boolean z, androidx.compose.runtime.m mVar2, int i2) {
        androidx.compose.ui.n nVar;
        int i3;
        boolean z2;
        i0 i0Var = (i0) mVar2;
        i0Var.l0(142604049);
        int i4 = i2 | (i0Var.g(qVar) ? 4 : 2) | (i0Var.g(mVar) ? 32 : 16) | (i0Var.h(z) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
            androidx.compose.ui.q qVarJ = androidx.compose.animation.o.j(qVar, null, 3);
            boolean z3 = (i4 & 112) == 32;
            Object objU3 = i0Var.U();
            if (z3 || objU3 == w0Var) {
                objU3 = new d(2, mVar, h1Var);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarJ, lVar, null, false, null, null, (Function0) objU3, 28);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarI);
            androidx.compose.ui.node.g.N0.getClass();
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
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            String str = mVar.f38251a;
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            x.g(str, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGH_EMPHASIS, in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11).then(new androidx.compose.foundation.layout.r1(1.0f, true)), "faq_title"), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            in.swiggy.android.dls.icon.compose.b bVar = androidx.transition.o.f12124c;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_down_12dp);
                androidx.transition.o.f12124c = bVar;
            }
            i0Var = i0Var;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "", in.swiggy.android.composer.utils.a.d(androidx.compose.ui.draw.h.d(nVar2, ((Boolean) h1Var.getValue()).booleanValue() ? 180.0f : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), "faq_chevron"), IconColor.TEXT_COLOR_LOW_EMPHASIS, false, i0Var, 3120, 16);
            i0Var.s(true);
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var.j0(-344437199);
                String str2 = mVar.b;
                com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
                nVar = nVar2;
                i3 = -351074361;
                x.g(str2, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, in.swiggy.android.composer.utils.a.d(n2.e(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 36.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), 1.0f), "faq_description"), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
                i0Var = i0Var;
                z2 = false;
            } else {
                nVar = nVar2;
                i3 = -351074361;
                z2 = false;
                i0Var.j0(-351074361);
            }
            i0Var.s(z2);
            if (z) {
                i0Var.j0(-343876223);
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                n1.a(i0Var, in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.p.d(n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 1.0f), com.google.android.gms.dynamite.f.b0(i0Var).w1(), androidx.compose.ui.graphics.i0.b), "faq_divider"));
            } else {
                i0Var.j0(i3);
            }
            i0Var.s(z2);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.j(qVar, mVar, z, i2, 1);
        }
    }

    public static final void e(in.swiggy.android.composer.feature.referral.data.a aVar, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(459658691);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.graphics.a0 a0Var = new androidx.compose.ui.graphics.a0(wVar.I());
            long j2 = in.swiggy.android.composer.theme.colors.a.f39001h;
            androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(j2, i0Var, 468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            f0.c(n2.w(n2.e(androidx.compose.ui.draw.n.e(qVar, 8.0f, androidx.compose.foundation.shape.g.b(20.0f), false, androidx.compose.ui.graphics.a0.c(0.25f, j2, 14), 0L, 20), 1.0f), null, 3), fVarB, 0L, new c0(1.0f, new m0(0, 0L, 9187343241974906880L, null, kotlin.collections.a0.j(a0Var, a0VarM, new androidx.compose.ui.graphics.a0(wVar2.I())))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-1324821376, new b(aVar, function1), i0Var), i0Var, 1572864, 44);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je(aVar, function1, qVar, i2, 6);
        }
    }

    public static final void f(String str, androidx.compose.runtime.m mVar, int i2) {
        String str2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1020665836);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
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
            float f2 = h.f38518c;
            str2 = str;
            l(str2, w.f3660a.a(n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -17.0f, 1, nVar), androidx.compose.ui.b.b), 203.0f, 34.0f, null, BusinessLine.Food, i0Var, (i3 & 14) | 1576320, 48);
            i0Var.s(true);
        } else {
            str2 = str;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str2, i2, 3);
        }
    }

    public static final void g(float f2, float f3, float f4, final int i2, long j2, androidx.compose.runtime.m mVar) {
        final float f5;
        final float f6;
        final float f7;
        final long j3;
        long j4;
        float f8;
        float f9;
        i0 i0Var = (i0) mVar;
        i0Var.l0(631416611);
        int i3 = i2 | 3506;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                long jC = androidx.compose.ui.graphics.a0.c(0.5f, in.swiggy.android.composer.theme.colors.a.f38995a.e(), 14);
                float f10 = h.f38518c;
                f2 = 5.0f;
                j4 = jC;
                f8 = 0.5f;
                f9 = 6.0f;
            } else {
                i0Var.c0();
                f9 = f3;
                f8 = f4;
                j4 = j2;
            }
            float f11 = f2;
            i0Var.t();
            androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.foundation.layout.k.m(h.f38523h, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.ui.n.b), 1.0f), f8);
            boolean zF = i0Var.f(j4);
            Object objU = i0Var.U();
            if (zF || objU == androidx.compose.runtime.l.f6605a) {
                k kVar = new k(f8, f11, f9, 1, j4);
                i0Var.t0(kVar);
                objU = kVar;
            }
            f2.c(qVarG, (Function1) objU, i0Var, 0);
            f7 = f8;
            f5 = f11;
            f6 = f9;
            j3 = j4;
        } else {
            i0Var.c0();
            f5 = f2;
            f6 = f3;
            f7 = f4;
            j3 = j2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(f5, f6, f7, i2, j3) { // from class: in.swiggy.android.composer.feature.referral.ui.pop.i

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ long f38524a;
                public final /* synthetic */ float b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f38525c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f38526d;

                {
                    this.f38524a = j3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    m.g(this.b, this.f38525c, this.f38526d, iT, this.f38524a, (androidx.compose.runtime.m) obj);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void h(final Function0 function0, final float f2, IconColor iconColor, long j2, long j3, final Function0 function1, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        float f3;
        final IconColor iconColor2;
        final long j4;
        final long j5;
        long jC;
        IconColor iconColor3;
        int i4;
        long j6;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1771192229);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(function0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            f3 = f2;
            i3 |= i0Var.d(f3) ? 32 : 16;
        } else {
            f3 = f2;
        }
        int i5 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i5 = i3 | 1408;
        }
        if ((i2 & 24576) == 0) {
            i5 |= 8192;
        }
        if ((196608 & i2) == 0) {
            i5 |= i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i5 & 1, (74899 & i5) != 74898)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                IconColor iconColor4 = IconColor.COLOR_BACKGROUND_PRIMARY;
                androidx.compose.material.c0 c0Var = in.swiggy.android.composer.theme.colors.a.f38995a;
                long jC2 = androidx.compose.ui.graphics.a0.c(0.15f, c0Var.e(), 14);
                jC = androidx.compose.ui.graphics.a0.c(0.05f, c0Var.e(), 14);
                iconColor3 = iconColor4;
                i4 = i5 & (-64513);
                j6 = jC2;
            } else {
                i0Var.c0();
                i4 = i5 & (-64513);
                iconColor3 = iconColor;
                j6 = j2;
                jC = j3;
            }
            i0Var.t();
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(androidx.compose.ui.n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), androidx.compose.foundation.shape.g.b(8.0f)), jC, androidx.compose.ui.graphics.i0.b), 1.0f, j6, androidx.compose.foundation.shape.g.b(8.0f));
            boolean z = (i4 & 14) == 4;
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(16, function0);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.p.k(qVarF, false, null, null, null, (Function0) objU, 15), 10.0f);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            long j7 = jC;
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.dodineoutwidgets.di.a.f46551d;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_info_16dp);
                in.swiggy.android.dodineoutwidgets.di.a.f46551d = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "", null, iconColor3, false, i0Var, ((i4 << 3) & 7168) | 48, 20);
            i0Var.s(true);
            Unit unit = Unit.f87273a;
            boolean z2 = (i4 & 458752) == 131072;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new SnaccReferralMastheadViewKt$InfoIconBox$4$1(function1, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU2);
            j5 = j7;
            j4 = j6;
            iconColor2 = iconColor3;
        } else {
            i0Var.c0();
            iconColor2 = iconColor;
            j4 = j2;
            j5 = j3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.pop.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    m.h(function0, f2, iconColor2, j4, j5, function1, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void i(androidx.compose.ui.q qVar, String str, g gVar, boolean z, androidx.compose.runtime.m mVar, int i2, int i3) {
        androidx.compose.ui.q qVar2;
        int i4;
        androidx.compose.ui.q qVar3;
        str.getClass();
        gVar.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-366499960);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            qVar2 = qVar;
        } else if ((i2 & 6) == 0) {
            qVar2 = qVar;
            i4 = i2 | (i0Var.g(qVar2) ? 4 : 2);
        } else {
            qVar2 = qVar;
            i4 = i2;
        }
        int i6 = i4 | (i0Var.g(str) ? 32 : 16);
        if (i0Var.Z(i6 & 1, (i6 & 1171) != 1170)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            if (i5 != 0) {
                qVar2 = nVar;
            }
            long jF0 = com.google.android.gms.dynamite.f.F0(8589934592L, gVar.b / androidx.compose.ui.unit.o.c(gVar.f38515a));
            boolean zF = i0Var.f(jF0);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zF || objU == w0Var) {
                objU = v(gVar.f38515a, jF0, true, gVar.f38516c, false, 16);
                i0Var.t0(objU);
            }
            b1 b1Var = (b1) objU;
            boolean zF2 = i0Var.f(jF0);
            Object objU2 = i0Var.U();
            if (zF2 || objU2 == w0Var) {
                objU2 = v(gVar.f38515a, jF0, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z, 8);
                i0Var.t0(objU2);
            }
            b1 b1Var2 = (b1) objU2;
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6882e;
            androidx.compose.ui.q qVarW = n2.w(qVar2, null, 1);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar2, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarW);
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
            int i7 = ((i6 >> 3) & 14) | 48;
            in.swiggy.android.commons.utils.c.p(str, n2.w(nVar, null, 3), 0L, 0L, null, 0L, null, 0L, 1, false, 2, 0, null, b1Var, false, i0Var, i7, 3120, 186364);
            in.swiggy.android.commons.utils.c.p(str, n2.w(nVar, null, 3), 0L, 0L, null, 0L, null, 0L, 1, false, 2, 0, null, b1Var2, false, i0Var, i7, 3120, 186364);
            i0Var = i0Var;
            i0Var.s(true);
            qVar3 = qVar2;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.layout.x(qVar3, str, gVar, z, i2, i3);
        }
    }

    public static final void j(c1 c1Var, Context context, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1956894357);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(c1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(context) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String strA = c1Var.a(context, MastheadContactSynWidget.EXPANDED, true);
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(context) | i0Var.g(strA);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new SnaccReferralMastheadViewKt$PreCacheExpandedMastHeadImage$1$1(context, strA, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.e0(c1Var, context, i2, 3);
        }
    }

    public static final void k(v0 v0Var, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-727901132);
        int i3 = (i0Var.g(v0Var) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.foundation.layout.z2.a(n2.f3607c, null, false, androidx.compose.runtime.internal.g.d(-882226914, new androidx.compose.foundation.gestures.v(v0Var, 22), i0Var), i0Var, 3078, 6);
            Unit unit = Unit.f87273a;
            boolean z = (i3 & 14) == 4;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new ReferralTrackerWidgetUIKt$ReferralTrackerWidgetUI$2$1(v0Var, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(v0Var, i2, 24);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x008a  */
    /* JADX WARN: Code duplicated, block: B:48:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:53:0x009a  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:73:0x0104  */
    /* JADX WARN: Code duplicated, block: B:75:0x0136  */
    /* JADX WARN: Code duplicated, block: B:78:0x0142  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public static final void l(String str, androidx.compose.ui.q qVar, float f2, float f3, androidx.compose.ui.layout.p pVar, BusinessLine businessLine, androidx.compose.runtime.m mVar, int i2, int i3) {
        String str2;
        int i4;
        androidx.compose.ui.q qVar2;
        int i5;
        boolean z;
        androidx.compose.ui.layout.p pVar2;
        androidx.compose.ui.q qVar3;
        y1 y1VarW;
        androidx.compose.ui.q qVar4;
        Context context;
        int iS;
        int iS2;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objU;
        int iIntValue;
        Integer num;
        int iOrdinal;
        int i6;
        int i7;
        int i8;
        i0 i0Var = (i0) mVar;
        i0Var.l0(245204615);
        if ((i2 & 6) == 0) {
            str2 = str;
            i4 = (i0Var.g(str2) ? 4 : 2) | i2;
        } else {
            str2 = str;
            i4 = i2;
        }
        int i9 = i3 & 2;
        if (i9 == 0) {
            if ((i2 & 48) == 0) {
                qVar2 = qVar;
                i4 |= i0Var.g(qVar2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (i0Var.d(f2)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i4 |= i8;
            }
            if ((i2 & 3072) == 0) {
                if (i0Var.d(f3)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            i5 = i4 | 221184;
            if ((1572864 & i2) == 0) {
                if (businessLine == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = businessLine.ordinal();
                }
                if (i0Var.e(iOrdinal)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i5 |= i6;
            }
            if ((599187 & i5) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i5 & 1, z)) {
                if (i9 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                z2 z2Var = AndroidCompositionLocals_androidKt.b;
                context = (Context) i0Var.k(z2Var);
                androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
                iS = dVar.S(f2);
                iS2 = dVar.S(f3);
                if ((i5 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i5 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z2 | z3 | ((i5 & 7168) == 2048);
                objU = i0Var.U();
                if (z4 || objU == androidx.compose.runtime.l.f6605a) {
                    objU = in.swiggy.android.commons.utils.imageutil.g.j(context, str2, iS, iS2, false, false, false, businessLine, false, false, 1728);
                    i0Var.t0(objU);
                }
                coil.request.i iVar = new coil.request.i((Context) i0Var.k(z2Var));
                iVar.f13340c = (String) objU;
                iVar.c(0);
                iIntValue = in.swiggy.android.commonsui.ui.h.green_placeholder;
                num = com.bumptech.glide.d.f14991h;
                if (num != null) {
                    iIntValue = num.intValue();
                }
                iVar.g(iIntValue);
                CachePolicy cachePolicy = CachePolicy.ENABLED;
                iVar.p = cachePolicy;
                iVar.q = cachePolicy;
                androidx.compose.ui.layout.n nVar = androidx.compose.ui.layout.o.f7679a;
                coil.compose.l.a(iVar.b(), null, n2.g(n2.s(qVar4, f2), f3), null, null, nVar, null, i0Var, ((i5 >> 12) & 112) | (3670016 & (i5 << 6)), 952);
                qVar3 = qVar4;
                pVar2 = nVar;
            } else {
                i0Var.c0();
                pVar2 = pVar;
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new j(str, qVar3, f2, f3, pVar2, businessLine, i2, i3);
            }
        }
        i4 |= 48;
        qVar2 = qVar;
        if ((i2 & 384) == 0) {
            if (i0Var.d(f2)) {
                i8 = 256;
            } else {
                i8 = 128;
            }
            i4 |= i8;
        }
        if ((i2 & 3072) == 0) {
            if (i0Var.d(f3)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i4 |= i7;
        }
        i5 = i4 | 221184;
        if ((1572864 & i2) == 0) {
            if (businessLine == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = businessLine.ordinal();
            }
            if (i0Var.e(iOrdinal)) {
                i6 = 1048576;
            } else {
                i6 = 524288;
            }
            i5 |= i6;
        }
        if ((599187 & i5) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i5 & 1, z)) {
            if (i9 != 0) {
                qVar4 = androidx.compose.ui.n.b;
            } else {
                qVar4 = qVar2;
            }
            z2 z2Var2 = AndroidCompositionLocals_androidKt.b;
            context = (Context) i0Var.k(z2Var2);
            androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            iS = dVar2.S(f2);
            iS2 = dVar2.S(f3);
            if ((i5 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i5 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z2 | z3 | ((i5 & 7168) == 2048);
            objU = i0Var.U();
            if (z4) {
                objU = in.swiggy.android.commons.utils.imageutil.g.j(context, str2, iS, iS2, false, false, false, businessLine, false, false, 1728);
                i0Var.t0(objU);
            } else {
                objU = in.swiggy.android.commons.utils.imageutil.g.j(context, str2, iS, iS2, false, false, false, businessLine, false, false, 1728);
                i0Var.t0(objU);
            }
            coil.request.i iVar2 = new coil.request.i((Context) i0Var.k(z2Var2));
            iVar2.f13340c = (String) objU;
            iVar2.c(0);
            iIntValue = in.swiggy.android.commonsui.ui.h.green_placeholder;
            num = com.bumptech.glide.d.f14991h;
            if (num != null) {
                iIntValue = num.intValue();
            }
            iVar2.g(iIntValue);
            CachePolicy cachePolicy2 = CachePolicy.ENABLED;
            iVar2.p = cachePolicy2;
            iVar2.q = cachePolicy2;
            androidx.compose.ui.layout.n nVar2 = androidx.compose.ui.layout.o.f7679a;
            coil.compose.l.a(iVar2.b(), null, n2.g(n2.s(qVar4, f2), f3), null, null, nVar2, null, i0Var, ((i5 >> 12) & 112) | (3670016 & (i5 << 6)), 952);
            qVar3 = qVar4;
            pVar2 = nVar2;
        } else {
            i0Var.c0();
            pVar2 = pVar;
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new j(str, qVar3, f2, f3, pVar2, businessLine, i2, i3);
        }
    }

    public static final void m(Function1 function1, String str, Function2 function2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(2116228199);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(function1) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(androidx.compose.ui.n.b, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 28.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 64.0f, 5);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.ON;
            String str2 = str == null ? "" : str;
            in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.b;
            boolean z = ((i3 & 14) == 4) | ((i3 & 896) == 256);
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new d(1, function1, function2);
                i0Var.t0(objU);
            }
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(in.swiggy.android.dls.compose.superbutton.n.f44511e, in.swiggy.android.dls.compose.superbutton.l.b, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str2, (String) null, hVar, (Function0) objU, 1280), null, null, null, null, null, i0Var, 0, 62);
            i0Var.s(true);
            Unit unit = Unit.f87273a;
            boolean z2 = (i3 & 7168) == 2048;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new SnaccContactsViewKt$SeeAllContacts$2$1(function0, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 20, function1, str, function2, function0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0207  */
    public static final void n(e1 e1Var, Function2 function2, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function2 function3;
        Function1 function4;
        i0 i0Var;
        boolean zI;
        Object objU;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(2088890210);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.i(e1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            function3 = function2;
            i3 |= i0Var2.i(function3) ? 32 : 16;
        } else {
            function3 = function2;
        }
        if ((i2 & 384) == 0) {
            function4 = function1;
            i3 |= i0Var2.i(function4) ? 256 : 128;
        } else {
            function4 = function1;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.animation.o.j(in.swiggy.android.composer.utils.a.d(nVar, "contact_tab_view"), null, 3), in.swiggy.android.composer.theme.colors.a.f38995a.e(), androidx.compose.ui.graphics.i0.b);
            int i4 = 1043118094;
            i0Var2.j0(1043118094);
            z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var2, false, (d0) i0Var2.k(z2Var), 1043118094, z2Var);
            i0Var2.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(qVarD, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, androidx.compose.ui.node.f.f7794d);
            Object objU2 = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var2.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            List list = e1Var.f38209l;
            int size = list != null ? list.size() : 0;
            boolean zA = e1Var.a(e1Var.f38205h - 1, size, ((Boolean) h1Var.getValue()).booleanValue());
            i0Var2.j0(1249692632);
            List list2 = e1Var.f38209l;
            if (list2 == null) {
                i0Var2.j0(1829925928);
                i0Var2.s(false);
                i0Var = i0Var2;
            } else {
                i0Var2.j0(1829925929);
                Iterator it = list2.iterator();
                int i5 = 0;
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        androidx.compose.ui.q qVarD3 = in.swiggy.android.composer.utils.a.d(nVar, "contact_detail_view");
                        i0Var2.j0(i4);
                        d0 d0Var2 = (d0) i0Var2.k(e0.f44707a);
                        i0Var2.s(false);
                        d0Var2.getClass();
                        androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.o(qVarD3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f);
                        int i7 = size;
                        int i8 = i4;
                        i0 i0Var3 = i0Var2;
                        int i9 = i5;
                        b(qVarE, (in.swiggy.android.composer.feature.referral.data.b) next, function3, e1Var.f38203f, e1Var.o, i0Var3, ((i3 << 3) & 896) | 196608);
                        if (e1Var.a(i9, i7, ((Boolean) h1Var.getValue()).booleanValue())) {
                            i0Var3.j0(-413480303);
                            m(function4, e1Var.f38204g, e1Var.r, e1Var.s, i0Var3, (i3 >> 6) & 14);
                            i0Var = i0Var3;
                            i0Var.s(false);
                            i0Var.s(false);
                        } else {
                            i0Var3.j0(-418916556);
                            i0Var3.s(false);
                            function4 = function1;
                            size = i7;
                            i0Var2 = i0Var3;
                            i5 = i6;
                            i4 = i8;
                            function3 = function2;
                        }
                    } else {
                        i0Var = i0Var2;
                        i0Var.s(false);
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                    Unit unit = Unit.f87273a;
                    zI = i0Var.i(e1Var);
                    objU = i0Var.U();
                    if (zI || objU == w0Var) {
                        objU = new SnaccContactsViewKt$ShowContactTabView$2$1(e1Var, null);
                        i0Var.t0(objU);
                    }
                    androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU);
                }
            }
            if (zA) {
                i0Var.j0(1825135034);
            } else {
                x0.D(i0Var, 1830811537, nVar, 54.0f, i0Var);
            }
            i0Var.s(false);
            i0Var.s(false);
            i0Var.s(true);
            Unit unit2 = Unit.f87273a;
            zI = i0Var.i(e1Var);
            objU = i0Var.U();
            if (zI) {
                objU = new SnaccContactsViewKt$ShowContactTabView$2$1(e1Var, null);
                i0Var.t0(objU);
            } else {
                objU = new SnaccContactsViewKt$ShowContactTabView$2$1(e1Var, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, unit2, (Function2) objU);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je((Object) e1Var, (Object) function2, (kotlin.f) function1, i2, 7);
        }
    }

    public static final void o(c1 c1Var, h1 h1Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        float f2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(66594631);
        int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(c1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(h1Var) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            String strA = c1Var.a(context, c1Var.f38172e, false);
            float fN0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).n0(c1Var.f38178k);
            coil.request.i iVar = new coil.request.i(context);
            iVar.f13340c = strA;
            iVar.c(0);
            int iIntValue = in.swiggy.android.commonsui.ui.h.green_placeholder;
            Integer num = com.bumptech.glide.d.f14991h;
            if (num != null) {
                iIntValue = num.intValue();
            }
            iVar.g(iIntValue);
            coil.request.k kVarB = iVar.b();
            androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "referral_masthead_image");
            boolean z = !((Boolean) h1Var.getValue()).booleanValue();
            boolean zI = i0Var.i(c1Var) | ((i3 & 112) == 32);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new d(4, c1Var, h1Var);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.p.k(qVarD, z, null, null, null, (Function0) objU, 14), 1.0f);
            if (c1Var.f38169a == ReferralState.DISABLED) {
                i0Var.j0(1326492934);
                i0Var.j0(1043118094);
                com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (d0) i0Var.k(e0.f44707a), false);
                f2 = 24.0f;
            } else {
                i0Var.j0(1326538907);
                i0Var.s(false);
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            coil.compose.l.a(kVarB, "", in.swiggy.android.composer.utils.a.d(n2.g(androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 7), fN0), "referral_masthead_image"), null, null, androidx.compose.ui.layout.o.f7684g, null, i0Var, 1572912, 952);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.e0(c1Var, h1Var, i2, i4);
        }
    }

    public static final void p(h1 h1Var, e1 e1Var, Function0 function0, Function2 function2, Function1 function1, Function1 function3, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        h1Var.getClass();
        e1Var.getClass();
        function0.getClass();
        function2.getClass();
        function1.getClass();
        function3.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1923216803);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(h1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(e1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.i(function1) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            in.swiggy.android.composer.feature.referral.data.j jVar = (in.swiggy.android.composer.feature.referral.data.j) h1Var.getValue();
            if (jVar instanceof in.swiggy.android.composer.feature.referral.data.d) {
                i0Var.j0(-311528028);
                i0Var.j0(1043118094);
                d0 d0Var = (d0) i0Var.k(e0.f44707a);
                i0Var.s(false);
                d0Var.getClass();
                in.swiggy.android.composer.feature.referral.ui.c.p(androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 1, androidx.compose.ui.n.b), 6, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.composer.a.color_referral_shimmer), i0Var, 48, 0);
                i0Var.s(false);
            } else if (jVar instanceof in.swiggy.android.composer.feature.referral.data.h) {
                i0Var.j0(-311261986);
                n(e1Var, function2, function3, i0Var, ((i3 >> 9) & 896) | ((i3 >> 3) & 14) | ((i3 >> 6) & 112));
                i0Var.s(false);
            } else if (jVar instanceof in.swiggy.android.composer.feature.referral.data.c) {
                i0Var.j0(-311107575);
                o.c(function1, e1Var.f38203f, i0Var, (i3 >> 12) & 14);
                i0Var.s(false);
            } else if (jVar instanceof in.swiggy.android.composer.feature.referral.data.g) {
                i0Var.j0(-310930534);
                t(((in.swiggy.android.composer.feature.referral.data.g) jVar).f38214a, function0, i0Var, (i3 >> 3) & 112);
                i0Var.s(false);
            } else {
                i0Var.j0(-310754051);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b3(h1Var, e1Var, function0, function2, function1, function3, i2);
        }
    }

    public static final void q(final in.swiggy.android.composer.feature.referral.data.w wVar, final boolean z, final Function0 function0, final float f2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        final androidx.compose.ui.q qVar2;
        androidx.compose.ui.q qVar3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1325153339);
        int i3 = i2 | (i0Var.i(wVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.d(f2) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                qVar3 = androidx.compose.ui.n.b;
            } else {
                i0Var.c0();
                qVar3 = qVar;
            }
            i0Var.t();
            i0Var.j0(1043118094);
            z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            kotlin.jvm.internal.u.b(null, androidx.compose.foundation.shape.g.c(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.composer.theme.colors.a.f38995a.e(), 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(-638756737, new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.pop.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    androidx.compose.ui.n nVar;
                    boolean z2;
                    float f3;
                    float f4;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    boolean z3 = false;
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, nVar2);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function1 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        Function2 function2 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
                        Function2 function3 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Function2 function4 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                        Function1 function5 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var2, function5);
                        Function2 function6 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var2, qVarD, function6);
                        androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
                        i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.f6888k, i0Var2, 54);
                        int iHashCode2 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarE);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function1);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
                        androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                        androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function5);
                        androidx.compose.runtime.j.r(i0Var2, qVarD2, function6);
                        in.swiggy.android.composer.feature.referral.data.w wVar2 = wVar;
                        String str = wVar2.f38303a;
                        ArrayList arrayList = wVar2.b;
                        com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var2, i0Var2);
                        x.g(str, TextStyleV2.HEADER2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.layout.k.o(nVar2, 16.0f, 20.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), "faq_heading"), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
                        boolean z4 = z;
                        w0 w0Var = androidx.compose.runtime.l.f6605a;
                        float f5 = 32.0f;
                        if (z4) {
                            i0Var2.j0(250117362);
                            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9);
                            nVar = nVar2;
                            com.google.android.gms.dynamite.f.p0(i0Var2).getClass();
                            androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(n2.o(qVarO, 32.0f), com.google.android.gms.dynamite.f.b0(i0Var2).X1(), androidx.compose.foundation.shape.g.f4514a);
                            Function0 function7 = function0;
                            boolean zG = i0Var2.g(function7);
                            Object objU = i0Var2.U();
                            if (zG || objU == w0Var) {
                                objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(13, function7);
                                i0Var2.t0(objU);
                            }
                            androidx.compose.ui.q qVarC = in.swiggy.android.composer.utils.a.c(qVarD3, (Function0) objU);
                            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                            int iHashCode3 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarC);
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function1);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
                            androidx.compose.runtime.j.r(i0Var2, kVarM3, function3);
                            androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function5);
                            androidx.compose.runtime.j.r(i0Var2, qVarD4, function6);
                            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.accounts.utils.b.b;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_close_12dp);
                                in.swiggy.android.accounts.utils.b.b = bVar;
                            }
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, null, IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var2, 3120, 20);
                            z2 = true;
                            i0Var2.s(true);
                        } else {
                            nVar = nVar2;
                            z2 = true;
                            i0Var2.j0(246696233);
                        }
                        i0Var2.s(false);
                        i0Var2.s(z2);
                        int size = arrayList.size();
                        i0Var2.j0(1230185886);
                        int i4 = 0;
                        for (Object obj3 : arrayList) {
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                kotlin.collections.a0.p();
                                throw null;
                            }
                            in.swiggy.android.composer.feature.referral.data.m mVar3 = (in.swiggy.android.composer.feature.referral.data.m) obj3;
                            androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
                            if (i4 == 0) {
                                i0Var2.j0(-396787177);
                                i0Var2.j0(1043118094);
                                com.swiggy.gandalf.widgets.v2.h.u(i0Var2, z3, (d0) i0Var2.k(e0.f44707a), z3);
                                f3 = f5;
                            } else {
                                i0Var2.j0(-396786154);
                                i0Var2.j0(1043118094);
                                com.swiggy.gandalf.widgets.v2.h.u(i0Var2, z3, (d0) i0Var2.k(e0.f44707a), z3);
                                f3 = 12.0f;
                            }
                            i0Var2.j0(1043118094);
                            z2 z2Var2 = e0.f44707a;
                            d0 d0Var2 = (d0) i0Var2.k(z2Var2);
                            i0Var2.s(z3);
                            d0Var2.getClass();
                            int i6 = size - 1;
                            if (i4 == i6) {
                                i0Var2.j0(-396779338);
                                i0Var2.j0(1043118094);
                                com.swiggy.gandalf.widgets.v2.h.u(i0Var2, false, (d0) i0Var2.k(z2Var2), false);
                                f4 = 24.0f;
                            } else {
                                i0Var2.j0(-396778925);
                                i0Var2.s(z3);
                                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            }
                            m.d(androidx.compose.foundation.layout.k.n(qVarE2, 16.0f, f3, f2, f4), mVar3, i4 != i6, i0Var2, 0);
                            z3 = false;
                            i4 = i5;
                            f5 = 32.0f;
                        }
                        i0Var2.s(z3);
                        i0Var2.s(true);
                        Unit unit = Unit.f87273a;
                        boolean zI = i0Var2.i(wVar2);
                        Object objU2 = i0Var2.U();
                        if (zI || objU2 == w0Var) {
                            objU2 = new SnaccFAQViewKt$SnaccFAQView$2$2$1(wVar2, null);
                            i0Var2.t0(objU2);
                        }
                        androidx.compose.runtime.j.g(i0Var2, unit, (Function2) objU2);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 1572864, 57);
            qVar2 = qVar3;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(z, function0, f2, qVar2, i2) { // from class: in.swiggy.android.composer.feature.referral.ui.pop.q
                public final /* synthetic */ boolean b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f38550c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f38551d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f38552e;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(9);
                    m.q(this.f38549a, this.b, this.f38550c, this.f38551d, this.f38552e, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void r(in.swiggy.android.composer.feature.referral.data.c0 c0Var, Function1 function1, Function2 function2, Function0 function0, Function1 function3, androidx.compose.runtime.m mVar, int i2) {
        boolean z;
        boolean z2;
        in.swiggy.android.composer.feature.referral.data.c0 c0Var2 = c0Var;
        in.swiggy.android.composer.feature.referral.data.a aVar = c0Var2.f38166g;
        function1.getClass();
        function2.getClass();
        function0.getClass();
        function3.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-926399739);
        int i3 = i2 | (i0Var.i(c0Var2) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16) | (i0Var.i(function2) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function3) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA = z.a(dVar, eVar, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function9);
            if (aVar != null) {
                i0Var.j0(-1520593220);
                o.b((String) c0Var2.f38168i.getF87262a(), aVar, function1, i0Var, (i3 << 3) & 896);
                z = false;
            } else {
                z = false;
                i0Var.j0(-1523596717);
            }
            i0Var.s(z);
            androidx.compose.ui.q qVarD2 = androidx.compose.foundation.p.d(n2.e(nVar, 1.0f), in.swiggy.android.composer.theme.colors.a.f38995a.e(), androidx.compose.ui.graphics.i0.b);
            a0 a0VarA2 = z.a(dVar, eVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarD2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function9);
            c0Var2 = c0Var;
            e1 e1Var = c0Var2.f38163d;
            if (e1Var == null) {
                i0Var.j0(1261031264);
            } else {
                String str = e1Var.b;
                i0Var.j0(1261031265);
                if (str != null) {
                    i0Var.j0(999516506);
                    c(0, i0Var, null, str);
                    i0Var.j0(1043118094);
                    n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (d0) i0Var.k(e0.f44707a), nVar, 4.0f));
                } else {
                    i0Var.j0(996052814);
                }
                i0Var.s(false);
                if (Intrinsics.e(e1Var.f38208k.getValue(), in.swiggy.android.composer.feature.referral.data.h.f38225a)) {
                    i0Var.j0(999754059);
                    o.g(null, e1Var.f38200c.b, function3, c0Var2.f38164e, c0Var2.f38165f, i0Var, i3 & 57344);
                    i0Var.j0(1043118094);
                    z2 = false;
                    n1.a(i0Var, com.swiggy.gandalf.widgets.v2.h.k(i0Var, false, (d0) i0Var.k(e0.f44707a), nVar, 8.0f));
                } else {
                    z2 = false;
                    i0Var.j0(996052814);
                }
                i0Var.s(z2);
                int i4 = i3 << 3;
                p(e1Var.f38208k, e1Var, function0, function2, function1, function3, i0Var, ((i3 >> 3) & 896) | (i4 & 7168) | ((i3 << 9) & 57344) | (i4 & 458752));
            }
            i0Var.s(false);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(c0Var2, function1, function2, function0, function3, i2, 12);
        }
    }

    public static final void s(c1 c1Var, float f2, Function0 function0, boolean z, Function0 function1, Function0 function2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        Function0 function3;
        androidx.compose.ui.q qVar2;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-2102233537);
        int i3 = i2 | (i0Var.i(c1Var) ? 4 : 2) | (i0Var.d(16.0f) ? 32 : 16) | (i0Var.d(f2) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z) ? 16384 : 8192) | (i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function2) ? 1048576 : 524288) | 12582912;
        if (i0Var.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = com.airbnb.lottie.compose.a.c(!c1Var.f38171d, i0Var);
            }
            h1 h1Var = (h1) objU;
            int i4 = i3 & 14;
            j(c1Var, (Context) i0Var.k(AndroidCompositionLocals_androidKt.b), i0Var, i4);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = androidx.compose.animation.o.j(in.swiggy.android.composer.utils.a.d(nVar, "referral_masthead_view"), null, 3);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function9);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function9);
            o(c1Var, h1Var, i0Var, i4 | 48);
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function6);
            androidx.activity.a.u(iHashCode3, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function9);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, 16.0f, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 4);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU2;
            androidx.compose.material.z2 z2VarA = y2.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 3, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.fifteen_percent_black), false);
            boolean z2 = (i3 & 7168) == 2048;
            Object objU3 = i0Var.U();
            if (z2 || objU3 == w0Var) {
                function3 = function0;
                objU3 = new in.swiggy.android.composer.feature.landing.floatingbottom.d(15, function3);
                i0Var.t0(objU3);
            } else {
                function3 = function0;
            }
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_back_arrow_20dp, i0Var, 0), "", androidx.compose.foundation.p.i(qVarO, lVar, z2VarA, false, null, null, (Function0) objU3, 28), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.q(androidx.compose.ui.graphics.a0.c(0.6f, in.swiggy.android.widget.griddishfirst.view.di.a.n(i0Var, in.swiggy.android.commonsui.ui.f.white), 14), 5), i0Var, 56, 56);
            if (z) {
                i0Var.j0(-1166276565);
                int i5 = (i3 >> 15) & 14;
                int i6 = i3 >> 3;
                h(function1, f2, null, 0L, 0L, function2, i0Var, i5 | (i6 & 112) | (i6 & 458752));
                i0Var = i0Var;
            } else {
                i0Var.j0(-1170567709);
            }
            i0Var.s(false);
            a1.x(i0Var, true, true, true);
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(c1Var);
            Object objU4 = i0Var.U();
            if (zI || objU4 == w0Var) {
                objU4 = new SnaccReferralMastheadViewKt$SnaccReferralMastheadStateView$4$1(c1Var, null);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU4);
            qVar2 = nVar;
        } else {
            function3 = function0;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t(c1Var, f2, function3, z, function1, function2, qVar2, i2);
        }
    }

    public static final void t(in.swiggy.android.composer.feature.referral.data.l lVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1418663197);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(lVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String str = ((in.swiggy.android.composer.feature.referral.data.o) i0Var.k(s.f38558a)).f38257c;
            String str2 = lVar.f38246a;
            String str3 = lVar.b;
            boolean z = false;
            String str4 = lVar.f38247c;
            boolean z2 = (i3 & 112) == 32;
            if ((i3 & 14) == 4) {
                z = true;
            }
            boolean z3 = z2 | z;
            Object objU = i0Var.U();
            if (z3 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new d(6, function0, lVar);
                i0Var.t0(objU);
            }
            o.d(0, 0, i0Var, str, str2, str3, str4, (Function0) objU, lVar.f38248d);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p0(lVar, function0, i2, 1);
        }
    }

    public static final void u(float f2, float f3, float f4, int i2, long j2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        androidx.compose.ui.q qVar2;
        float f5;
        float f6;
        float f7;
        long j3;
        long j4;
        float f8;
        float f9;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1369900640);
        int i3 = i2 | 28048;
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var.e0();
            if ((i2 & 1) == 0 || i0Var.F()) {
                long jC = androidx.compose.ui.graphics.a0.c(0.5f, in.swiggy.android.composer.theme.colors.a.f38995a.e(), 14);
                float f10 = h.f38518c;
                f2 = 5.0f;
                j4 = jC;
                f8 = 0.5f;
                f9 = 6.0f;
            } else {
                i0Var.c0();
                f9 = f3;
                f8 = f4;
                j4 = j2;
            }
            float f11 = f2;
            i0Var.t();
            qVar2 = qVar;
            androidx.compose.ui.q qVarS = n2.s(qVar2, f8);
            boolean zF = i0Var.f(j4);
            Object objU = i0Var.U();
            if (zF || objU == androidx.compose.runtime.l.f6605a) {
                k kVar = new k(f8, f11, f9, 0, j4);
                i0Var.t0(kVar);
                objU = kVar;
            }
            f2.c(qVarS, (Function1) objU, i0Var, 0);
            f7 = f8;
            f5 = f11;
            f6 = f9;
            j3 = j4;
        } else {
            qVar2 = qVar;
            i0Var.c0();
            f5 = f2;
            f6 = f3;
            f7 = f4;
            j3 = j2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new l(qVar2, j3, f5, f6, f7, i2);
        }
    }

    public static b1 v(long j2, long j3, boolean z, float f2, boolean z2, int i2) {
        float f3 = (i2 & 8) != 0 ? 8.0f : f2;
        boolean z3 = (i2 & 16) != 0 ? false : z2;
        androidx.compose.ui.text.font.t tVar = z ? androidx.compose.ui.text.font.t.f8451e : androidx.compose.ui.text.font.t.f8457k;
        androidx.compose.ui.text.font.m mVar = in.swiggy.android.composer.theme.a.f38994a;
        long jE = z ? in.swiggy.android.composer.theme.colors.a.f39001h : in.swiggy.android.composer.theme.colors.a.f38995a.e();
        y0 y0Var = null;
        androidx.compose.ui.graphics.drawscope.h hVar = z ? new androidx.compose.ui.graphics.drawscope.h(f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30) : null;
        if (z3) {
            y0Var = new y0((((long) Float.floatToRawIntBits(10.0f)) << 32) | (((long) Float.floatToRawIntBits(10.0f)) & 4294967295L), 1);
        }
        return new b1(jE, j2, tVar, null, mVar, j3, 0L, y0Var, hVar, 3, j2, null, null, 0, 16588632);
    }
}
