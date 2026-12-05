package in.swiggy.address.formV2.ui.common;

import android.content.Context;
import androidx.appcompat.app.c0;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import coil.request.k;
import com.facebook.appevents.codeless.i;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.address.formV2.statemanagers.l;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dls.compose.inputfield.model.DlsKeyboardType;
import in.swiggy.android.dls.compose.inputfield.model.u;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.v;
import in.swiggy.android.dls.compose.superbutton.w;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e {
    public static final void a(l lVar, Function0 function0, Function0 function1, m mVar, int i2) {
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-798399300);
        int i3 = (i0Var.g(lVar) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            if (lVar != null) {
                i0Var.j0(415505017);
                Object objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new com.swiggy.sand.badges.v1.a(15);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(1472882122, new a(lVar, function0, function1), i0Var), i0Var, 390, 2);
            } else {
                i0Var.j0(412211174);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(lVar, function0, function1, i2, 1);
        }
    }

    public static final void b(l lVar, Function0 function0, Function0 function1, m mVar, int i2) {
        q qVarF;
        Function0 function2;
        Function0 function3;
        l lVar2 = lVar;
        i0 i0Var = (i0) mVar;
        i0Var.l0(792381737);
        int i3 = i2 | (i0Var.g(lVar2) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            ThemeType themeType = (ThemeType) i0Var.k(s.f37745a);
            boolean zF = in.swiggy.android.foodcartcommons.services.c.F(themeType);
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            int iS = dVar.S(312.0f);
            int iS2 = dVar.S(101.0f);
            String str = themeType == ThemeType.DINEOUT_DARK ? "android/static-assets/images/address/address_confirmation_dialog_v3_dark.png" : "android/static-assets/images/address/address_confirmation_dialog_v3.png";
            boolean zG = i0Var.g(context) | i0Var.g(str) | i0Var.e(iS) | i0Var.e(iS2);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = in.swiggy.android.menupage.fragment.g.g(iS, iS2, context, str);
                i0Var.t0(objU);
            }
            k kVar = (k) objU;
            long jQ1 = com.google.android.gms.dynamite.f.b0(i0Var).Q1();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(24.0f);
            n nVar = n.b;
            q qVarD = p.d(nVar, jQ1, fVarB);
            if (zF) {
                i0Var.j0(705400905);
                long jM = com.google.android.gms.dynamite.f.b0(i0Var).m();
                com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                qVarF = p.f(nVar, 1.0f, jM, androidx.compose.foundation.shape.g.b(24.0f));
                i0Var.s(false);
            } else {
                i0Var.j0(705669737);
                i0Var.s(false);
                qVarF = nVar;
            }
            q qVarS = n2.s(qVarD.then(qVarF), 312.0f);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA = z.a(dVar2, eVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarS);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, function9);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            z0 z0VarD = r.d(gVar, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD3 = j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function9);
            q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var, n2.g(n2.e(nVar, 1.0f), 101.0f), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarO = androidx.compose.foundation.layout.k.o(qVarJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
            q qVarD4 = p.d(androidx.compose.ui.draw.n.a(qVarO, androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), com.google.android.gms.dynamite.f.b0(i0Var).Q1(), androidx.compose.ui.graphics.i0.b);
            z0 z0VarD2 = r.d(gVar, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            q qVarD5 = j.d(i0Var, qVarD4);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function6);
            androidx.activity.a.u(iHashCode3, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD5, function9);
            coil.compose.l.a(kVar, "Change Address", n2.f3607c, null, null, o.f7684g, null, i0Var, 1573296, 952);
            i0Var.s(true);
            a0 a0VarA2 = z.a(dVar2, eVar, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            q qVarD6 = j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function6);
            androidx.activity.a.u(iHashCode4, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD6, function9);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarO2 = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 28.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            lVar.getClass();
            i0Var = i0Var;
            x.g("Confirm Details", TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, qVarO2, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            q qVarO3 = androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.j(i0Var, n2.e(nVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 18.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            q qVarD7 = j.d(i0Var, qVarO3);
            i0Var.n0();
            if (i0Var.S) {
                function2 = function4;
                i0Var.l(function2);
            } else {
                function2 = function4;
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function6);
            androidx.activity.a.u(iHashCode5, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD7, function9);
            Function0 function10 = function2;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(new in.swiggy.android.dls.icon.compose.b(lVar.f28050a.getResId()), "Address Icon", null, zF ? IconColor.COLOR_PRIMARY : IconColor.SPECIAL_BUTTON_TEXT, false, i0Var, 48, 20);
            q qVarH = i.H(com.mixpanel.android.sessionreplay.extensions.a.a(androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14)));
            String str2 = lVar.b;
            TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            x.g(str2, textStyleV2, textColor, qVarH, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            i0Var.s(true);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            x.g(lVar.f28051c, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, i.H(com.mixpanel.android.sessionreplay.extensions.a.a(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar))), 4, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarO4 = androidx.compose.foundation.layout.k.o(qVarM, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA2 = g2.a(fVar2, androidx.compose.ui.b.f6887j, i0Var, 48);
            int iHashCode6 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM6 = i0Var.m();
            q qVarD8 = j.d(i0Var, qVarO4);
            i0Var.n0();
            if (i0Var.S) {
                function3 = function10;
                i0Var.l(function3);
            } else {
                function3 = function10;
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM6, function6);
            androidx.activity.a.u(iHashCode6, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD8, function9);
            q qVarK = androidx.compose.foundation.layout.k.k(nVar, 2.0f);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.widget.list.expandable.cta.di.a.f74594c;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_call_16dp);
                in.swiggy.android.widget.list.expandable.cta.di.a.f74594c = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "Receiver Details", qVarK, zF ? IconColor.COLOR_PRIMARY : IconColor.SPECIAL_BUTTON_TEXT, false, i0Var, 432, 16);
            Function0 function11 = function3;
            x.g(lVar.f28052d, textStyleV2, textColor, i.H(com.mixpanel.android.sessionreplay.extensions.a.a(androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14))), 2, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
            i0Var.s(true);
            i0Var.s(true);
            i0Var.s(true);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarM2 = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            q qVarO5 = androidx.compose.foundation.layout.k.o(qVarM2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 28.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5);
            i2 i2VarA3 = g2.a(new androidx.compose.foundation.layout.h(12.0f, true, new c0(false)), fVar, i0Var, 54);
            int iHashCode7 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM7 = i0Var.m();
            q qVarD9 = j.d(i0Var, qVarO5);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function11);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA3, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM7, function6);
            androidx.activity.a.u(iHashCode7, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD9, function9);
            lVar2 = lVar;
            h1 h1VarD = t.d(lVar2.f28053e, i0Var, 0);
            q qVarA = j2.a(nVar, 1.0f);
            in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
            boolean zBooleanValue = ((Boolean) h1VarD.getValue()).booleanValue();
            in.swiggy.android.dls.compose.superbutton.e eVar2 = in.swiggy.android.dls.compose.superbutton.e.f44492a;
            in.swiggy.android.dls.compose.superbutton.f fVar3 = zBooleanValue ? in.swiggy.android.dls.compose.superbutton.d.f44487a : eVar2;
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.f44504c;
            in.swiggy.android.dls.compose.superbutton.l lVar3 = in.swiggy.android.dls.compose.superbutton.l.b;
            in.swiggy.android.dls.compose.superbutton.b bVar2 = in.swiggy.android.dls.compose.superbutton.b.f44479c;
            in.swiggy.android.dls.compose.superbutton.x xVar = w.f44519a;
            in.swiggy.android.dls.compose.superbutton.r rVar = in.swiggy.android.dls.compose.superbutton.r.b;
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar, lVar3, bVar2, fVar3, xVar, rVar, buttonElevationConfig, "Edit details", (String) null, hVar, function0, 1024), qVarA, null, null, null, null, i0Var, 0, 60);
            q qVarA2 = j2.a(nVar, 1.0f);
            in.swiggy.android.dls.compose.superbutton.o oVar2 = new in.swiggy.android.dls.compose.superbutton.o(null);
            if (((Boolean) h1VarD.getValue()).booleanValue()) {
                xVar = v.f44518a;
            }
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar2, in.swiggy.android.dls.compose.superbutton.k.b, bVar2, eVar2, xVar, rVar, buttonElevationConfig, "Confirm", (String) null, hVar, function1, 1024), qVarA2, null, null, null, null, i0Var, 0, 60);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(lVar2, function0, function1, i2, 2);
        }
    }

    public static final void c(q qVar, in.swiggy.address.formV2.statemanagers.common.a aVar, in.swiggy.android.dls.compose.inputfield.model.p pVar, Function1 function1, Function1 function2, Function1 function3, m mVar, int i2) {
        in.swiggy.address.formV2.statemanagers.common.a aVar2;
        i0 i0Var;
        q qVar2;
        boolean z;
        Object cVar;
        h1 h1Var;
        androidx.compose.ui.focus.r rVar;
        int i3;
        Object wVar;
        DlsKeyboardType dlsKeyboardType = pVar.f44416a;
        aVar.getClass();
        String str = aVar.f27961a;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1641812230);
        int i4 = i2 | (i0Var2.g(qVar) ? 4 : 2) | (i0Var2.g(aVar) ? 32 : 16) | (i0Var2.g(pVar) ? 256 : 128) | (i0Var2.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(function2) ? 16384 : 8192) | (i0Var2.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var2.Z(i4 & 1, (74899 & i4) != 74898)) {
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = defpackage.w.d(i0Var2);
            }
            androidx.compose.ui.focus.r rVar2 = (androidx.compose.ui.focus.r) objU;
            boolean zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var2.k(s.f37745a));
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = t.p(Boolean.FALSE);
                i0Var2.t0(objU2);
            }
            h1 h1Var2 = (h1) objU2;
            int i5 = i4 & 896;
            boolean z2 = i5 == 256;
            Object objU3 = i0Var2.U();
            if (z2 || objU3 == w0Var) {
                objU3 = Boolean.valueOf(dlsKeyboardType == DlsKeyboardType.Number);
                i0Var2.t0(objU3);
            }
            boolean zBooleanValue = ((Boolean) objU3).booleanValue();
            boolean z3 = i5 == 256;
            Object objU4 = i0Var2.U();
            if (z3 || objU4 == w0Var) {
                objU4 = Boolean.valueOf(dlsKeyboardType == DlsKeyboardType.Default);
                i0Var2.t0(objU4);
            }
            boolean zBooleanValue2 = ((Boolean) objU4).booleanValue();
            int i6 = i4 & 112;
            boolean zH = (i6 == 32) | i0Var2.h(zBooleanValue) | ((i4 & 7168) == 2048) | i0Var2.h(zBooleanValue2);
            Object objU5 = i0Var2.U();
            if (zH || objU5 == w0Var) {
                z = zBooleanValue;
                h1Var = h1Var2;
                aVar2 = aVar;
                cVar = new c(aVar2, z, function1, zBooleanValue2, h1Var);
                i0Var2.t0(cVar);
            } else {
                h1Var = h1Var2;
                aVar2 = aVar;
                cVar = objU5;
                z = zBooleanValue;
            }
            Function1 function4 = (Function1) cVar;
            boolean z4 = (i4 & 57344) == 16384;
            Object objU6 = i0Var2.U();
            if (z4 || objU6 == w0Var) {
                objU6 = new androidx.compose.foundation.text.t(function2, h1Var, 3);
                i0Var2.t0(objU6);
            }
            Function1 function5 = (Function1) objU6;
            boolean z5 = aVar2.f27963d;
            String str2 = aVar2.b;
            boolean z6 = z;
            com.facebook.appevents.ml.g gVar = aVar2.f27967h;
            in.swiggy.address.formV2.statemanagers.common.e eVar = aVar2.f27968i;
            Boolean boolValueOf = Boolean.valueOf(z5);
            boolean z7 = i6 == 32;
            Object objU7 = i0Var2.U();
            if (z7 || objU7 == w0Var) {
                objU7 = new AddressFormTextFieldKt$AddressFormTextField$1$1(aVar2, rVar2, null);
                i0Var2.t0(objU7);
            }
            androidx.compose.runtime.j.g(i0Var2, boolValueOf, (Function2) objU7);
            boolean zG = i0Var2.g(eVar) | i0Var2.h(zF);
            Object objU8 = i0Var2.U();
            if (zG || objU8 == w0Var) {
                if (Intrinsics.e(eVar, in.swiggy.address.formV2.statemanagers.common.b.f27970a)) {
                    rVar = rVar2;
                    i3 = 0;
                    objU8 = new in.swiggy.android.dls.compose.inputfield.model.t(new in.swiggy.android.dls.icon.compose.b(zF ? in.swiggy.android.address.b.ic_dineout_contact_picker : in.swiggy.android.commonsui.ui.h.ic_address_book_icon), zF ? IconColor.TEXT_COLOR_HIGHEST_EMPHASIS : IconColor.TEXT_COLOR_MED_EMPHASIS, new in.swiggy.android.dls.a("Contact Picker", "Pick Contact"), new d(i3, function3));
                } else {
                    rVar = rVar2;
                    i3 = 0;
                    if (eVar instanceof in.swiggy.address.formV2.statemanagers.common.c) {
                        String str3 = ((in.swiggy.address.formV2.statemanagers.common.c) eVar).f27972a;
                        objU8 = new u(str3, new com.moengage.pushbase.internal.action.b(function3, aVar2, false, 11), new in.swiggy.android.dls.a(str3, str3));
                    } else {
                        if (!Intrinsics.e(eVar, in.swiggy.address.formV2.statemanagers.common.d.f27974a)) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        objU8 = null;
                    }
                }
                i0Var2.t0(objU8);
            } else {
                rVar = rVar2;
                i3 = 0;
            }
            in.swiggy.android.dls.compose.inputfield.model.v vVar = (in.swiggy.android.dls.compose.inputfield.model.v) objU8;
            boolean zH2 = i0Var2.h(((Boolean) h1Var.getValue()).booleanValue()) | i0Var2.g(str) | i0Var2.g(gVar);
            Object objU9 = i0Var2.U();
            if (zH2 || objU9 == w0Var) {
                if (((Boolean) h1Var.getValue()).booleanValue() && z6) {
                    wVar = new in.swiggy.android.dls.compose.inputfield.model.x(null, vVar, false, null, 12);
                } else if (((Boolean) h1Var.getValue()).booleanValue()) {
                    wVar = gVar instanceof in.swiggy.address.formV2.statemanagers.common.x ? new in.swiggy.android.dls.compose.inputfield.model.x(((in.swiggy.address.formV2.statemanagers.common.x) gVar).f27997a, vVar, true, null, 8) : new in.swiggy.android.dls.compose.inputfield.model.x(null, vVar, false, null, 12);
                } else if (gVar instanceof in.swiggy.address.formV2.statemanagers.common.x) {
                    wVar = new in.swiggy.android.dls.compose.inputfield.model.w(((in.swiggy.address.formV2.statemanagers.common.x) gVar).f27997a, aVar2.f27964e, vVar, true, null, 16);
                } else {
                    int i7 = str.length() > 0 ? 1 : i3;
                    boolean z8 = aVar2.f27964e;
                    if (i7 != 0) {
                        wVar = new in.swiggy.android.dls.compose.inputfield.model.w(null, z8, vVar, false, null, 16);
                    } else {
                        objU9 = new in.swiggy.android.dls.compose.inputfield.model.y(null, z8, vVar);
                    }
                    i0Var2.t0(objU9);
                }
                objU9 = wVar;
                i0Var2.t0(objU9);
            }
            in.swiggy.android.dls.compose.inputfield.model.z zVar = (in.swiggy.android.dls.compose.inputfield.model.z) objU9;
            boolean zG2 = i0Var2.g(str2) | i0Var2.g(str) | i0Var2.g(zVar);
            Object objU10 = i0Var2.U();
            if (zG2 || objU10 == w0Var) {
                objU10 = new in.swiggy.android.dls.compose.inputfield.model.q(str2, str, zVar, pVar);
                i0Var2.t0(objU10);
            }
            in.swiggy.android.dls.compose.inputfield.model.q qVar3 = (in.swiggy.android.dls.compose.inputfield.model.q) objU10;
            Object objU11 = i0Var2.U();
            if (objU11 == w0Var) {
                int length = str.length();
                objU11 = t.p(new androidx.compose.ui.text.input.y(4, str, com.facebook.appevents.j.e(length, length)));
                i0Var2.t0(objU11);
            }
            h1 h1Var3 = (h1) objU11;
            Boolean bool = (Boolean) h1Var.getValue();
            bool.getClass();
            int i8 = i6 == 32 ? 1 : i3;
            Object objU12 = i0Var2.U();
            if (i8 != 0 || objU12 == w0Var) {
                objU12 = new AddressFormTextFieldKt$AddressFormTextField$2$1(aVar2, h1Var3, h1Var, null);
                i0Var2.t0(objU12);
            }
            androidx.compose.runtime.j.g(i0Var2, bool, (Function2) objU12);
            int i9 = i6 == 32 ? 1 : i3;
            Object objU13 = i0Var2.U();
            if (i9 != 0 || objU13 == w0Var) {
                objU13 = new AddressFormTextFieldKt$AddressFormTextField$3$1(h1Var3, aVar2, null);
                i0Var2.t0(objU13);
            }
            androidx.compose.runtime.j.g(i0Var2, str, (Function2) objU13);
            qVar2 = qVar;
            i0Var = i0Var2;
            com.bumptech.glide.e.b(qVar3, androidx.compose.ui.focus.t.c(qVar2, rVar), function4, function5, null, h1Var3, false, i0Var, 196608, 208);
        } else {
            aVar2 = aVar;
            i0Var = i0Var2;
            qVar2 = qVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.f(qVar2, aVar2, pVar, function1, function2, function3, i2);
        }
    }

    public static final void d(boolean z, String str, List list, Function1 function1, Function0 function0, m mVar, int i2) {
        list.getClass();
        function1.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-840804202);
        int i3 = (i0Var.h(z) ? 4 : 2) | i2 | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function0) ? 16384 : 8192);
        if (!i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            i0Var.c0();
        } else {
            if (list.size() != 3) {
                com.google.gson.internal.c.t("Provide 3 steps for walkthrough");
                return;
            }
            if (z) {
                i0Var.j0(-148406902);
                Object objU = i0Var.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = new com.swiggy.sand.badges.v1.a(16);
                    i0Var.t0(objU);
                }
                androidx.compose.ui.window.c.a((Function0) objU, null, androidx.compose.runtime.internal.g.d(-719434936, new f(str, list, function1, function0), i0Var), i0Var, 390, 2);
            } else {
                i0Var.j0(-150771892);
            }
            i0Var.s(false);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.l(z, str, list, function1, function0, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v6 */
    public static final void e(String str, List list, Function1 function1, Function0 function0, m mVar, int i2) {
        i0 i0Var;
        ?? r15;
        Object obj;
        Object obj2;
        list.getClass();
        function1.getClass();
        function0.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(493663251);
        int i3 = i2 | (i0Var2.g(str) ? 4 : 2) | (i0Var2.i(list) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128) | (i0Var2.i(function0) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            i0Var2.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var2.s(false);
            long jQ1 = wVar.Q1();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(20.0f);
            n nVar = n.b;
            q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.k.o(p.d(nVar, jQ1, fVarB), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5));
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            q qVarD = j.d(i0Var2, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            Function2 function3 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function3);
            Function2 function4 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function4);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function5 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function5);
            Function1 function6 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function7);
            q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 7);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, 48);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            q qVarD2 = j.d(i0Var2, qVarO);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function4);
            androidx.activity.a.u(iHashCode2, i0Var2, function5, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function7);
            x.g(str, TextStyleV2.HEADER1_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(j2.a(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 0, null, 0, false, null, false, null, null, null, i0Var2, (i3 & 14) | 432, 0, 8176);
            int i4 = i3 & 896;
            boolean z = i4 == 256;
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                r15 = 1;
                d dVar = new d(true ? 1 : 0, function1);
                i0Var2.t0(dVar);
                obj = dVar;
            } else {
                r15 = 1;
                obj = objU;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_clear_filled_24dp), "Close", in.swiggy.android.network.interceptors.v.v(nVar, (Function0) obj), null, false, i0Var2, 48, 24);
            i0Var2.s(r15);
            String str2 = (String) CollectionsKt.W(0, list);
            f(null, null, 1, str2 == null ? "" : str2, i0Var2, 384, 3);
            q qVarM2 = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, r15, nVar);
            String str3 = (String) CollectionsKt.W(r15, list);
            f(qVarM2, null, 2, str3 == null ? "" : str3, i0Var2, 390, 2);
            int i5 = 2;
            String str4 = (String) CollectionsKt.W(2, list);
            f(null, null, 3, str4 == null ? "" : str4, i0Var2, 384, 3);
            boolean z2 = r15;
            q qVarO2 = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
            i2 i2VarA2 = g2.a(new androidx.compose.foundation.layout.h(12.0f, z2, new c0(false)), androidx.compose.ui.b.f6888k, i0Var2, 54);
            int iHashCode3 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
            q qVarD3 = j.d(i0Var2, qVarO2);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA2, function3);
            androidx.compose.runtime.j.r(i0Var2, kVarM3, function4);
            androidx.activity.a.u(iHashCode3, i0Var2, function5, i0Var2, function6);
            androidx.compose.runtime.j.r(i0Var2, qVarD3, function7);
            q qVarA = j2.a(nVar, 1.0f);
            in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            in.swiggy.android.dls.compose.superbutton.h hVar = in.swiggy.android.dls.compose.superbutton.h.f44504c;
            boolean z3 = i4 == 256 ? z2 ? 1 : 0 : false;
            Object objU2 = i0Var2.U();
            Object obj3 = objU2;
            if (z3 || objU2 == w0Var) {
                d dVar2 = new d(i5, function1);
                i0Var2.t0(dVar2);
                obj3 = dVar2;
            }
            in.swiggy.android.dls.compose.superbutton.l lVar = in.swiggy.android.dls.compose.superbutton.l.b;
            in.swiggy.android.dls.compose.superbutton.b bVar = in.swiggy.android.dls.compose.superbutton.b.f44479c;
            in.swiggy.android.dls.compose.superbutton.e eVar = in.swiggy.android.dls.compose.superbutton.e.f44492a;
            w wVar2 = w.f44519a;
            in.swiggy.android.dls.compose.superbutton.r rVar = in.swiggy.android.dls.compose.superbutton.r.b;
            boolean z4 = false;
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar, lVar, bVar, eVar, wVar2, rVar, buttonElevationConfig, "Cancel", (String) null, hVar, (Function0) obj3, 1024), qVarA, null, null, null, null, i0Var2, 0, 60);
            q qVarA2 = j2.a(nVar, 1.0f);
            in.swiggy.android.dls.compose.superbutton.o oVar2 = new in.swiggy.android.dls.compose.superbutton.o(null);
            boolean z5 = (i3 & 7168) == 2048;
            if (i4 == 256) {
                z4 = true;
            }
            boolean z6 = z5 | z4;
            Object objU3 = i0Var2.U();
            if (z6 || objU3 == w0Var) {
                in.swiggy.address.formV2.ui.buildingPhoto.o oVar3 = new in.swiggy.address.formV2.ui.buildingPhoto.o(function0, function1, 2);
                i0Var2.t0(oVar3);
                obj2 = oVar3;
            } else {
                obj2 = objU3;
            }
            in.swiggy.android.instamart_widgets.di.b.i(new y(oVar2, in.swiggy.android.dls.compose.superbutton.k.b, bVar, eVar, wVar2, rVar, buttonElevationConfig, "Settings", (String) null, hVar, (Function0) obj2, 1024), qVarA2, null, null, null, null, i0Var2, 0, 60);
            i0 i0Var3 = i0Var2;
            i0Var3.s(true);
            i0Var3.s(true);
            i0Var = i0Var3;
        } else {
            i0Var2.c0();
            i0Var = i0Var2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(str, list, function1, function0, i2);
        }
    }

    public static final void f(q qVar, androidx.compose.ui.f fVar, int i2, String str, m mVar, int i3, int i4) {
        q qVar2;
        int i5;
        androidx.compose.ui.f fVar2;
        q qVar3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(443759792);
        int i6 = i4 & 1;
        if (i6 != 0) {
            i5 = i3 | 6;
            qVar2 = qVar;
        } else if ((i3 & 6) == 0) {
            qVar2 = qVar;
            i5 = i3 | (i0Var.g(qVar2) ? 4 : 2);
        } else {
            qVar2 = qVar;
            i5 = i3;
        }
        int i7 = i5 | 48 | (i0Var.g(str) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i7 & 1, (i7 & 1171) != 1170)) {
            n nVar = n.b;
            q qVar4 = i6 != 0 ? nVar : qVar2;
            androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6888k;
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(false)), fVar3, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVar4);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            q qVarO = n2.o(nVar, 31.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            q qVarD2 = p.d(qVarO, wVar.r0(), androidx.compose.foundation.shape.g.f4514a);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            q qVar5 = qVar4;
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD3 = j.d(i0Var, qVarD2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            q qVarA = androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6882e);
            String strValueOf = String.valueOf(i2);
            TextStyleV2 textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            x.g(strValueOf, textStyleV2, textColor, qVarA, 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var.s(true);
            x.g(str, TextStyleV2.BODY1_NEUTRAL_REGULAR, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var, ((i7 >> 9) & 14) | 432, 0, 8184);
            i0Var.s(true);
            qVar3 = qVar5;
            fVar2 = fVar3;
        } else {
            i0Var.c0();
            fVar2 = fVar;
            qVar3 = qVar2;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g(qVar3, fVar2, i2, str, i3, i4, 0);
        }
    }
}
