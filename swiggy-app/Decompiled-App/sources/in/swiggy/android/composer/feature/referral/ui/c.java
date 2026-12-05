package in.swiggy.android.composer.feature.referral.ui;

import android.content.Context;
import androidx.compose.animation.core.e1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.material.k1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.g8;
import in.swiggy.android.composer.feature.referral.data.ReferralState;
import in.swiggy.android.composer.feature.referral.data.a1;
import in.swiggy.android.composer.feature.referral.data.d1;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.feature.referral.model.MastheadContactSynWidget;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f38385a = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(24), false, -318006517);

    public static final void a(float f2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-935330321);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.d(f2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(16.0f) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
            }
            in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "referral_masthead_back_arrow"), androidx.compose.ui.graphics.a0.f7014j, androidx.compose.ui.graphics.i0.b), 16.0f, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            boolean z = (i4 & 896) == 256;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new in.swiggy.android.composer.feature.landing.floatingbottom.d(8, function0);
                i0Var.t0(objU2);
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, "", androidx.compose.foundation.p.i(qVarO, lVar, null, false, null, null, (Function0) objU2, 28), IconColor.COLOR_BACKGROUND_PRIMARY, false, i0Var, 3120, 16);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d0(f2, i2, function0);
        }
    }

    public static final void b(d1 d1Var, float f2, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-645748130);
        int i3 = (i0Var.i(d1Var) ? 4 : 2) | i2 | (i0Var.d(16.0f) ? 32 : 16) | (i0Var.d(f2) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(2049669779, new g(d1Var, f2, (androidx.compose.foundation.interaction.l) objU, function0), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.requestAddress.ui.common.a((Object) d1Var, f2, function0, i2, 4);
        }
    }

    public static final void c(ArrayList arrayList, String str, a1 a1Var, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1587619655);
        int i3 = i2 | (i0Var.i(arrayList) ? 4 : 2) | (i0Var.g(str) ? 32 : 16) | (i0Var.i(a1Var) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(nVar, "get_reward_section_widget");
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(qVarD, 16.0f, 24.0f, 16.0f, 24.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarN);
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
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD2, function6, 1.0f, true);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, r1VarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            f(arrayList, androidx.compose.foundation.layout.k.o(in.swiggy.android.composer.utils.a.d(nVar, "multi_color_referral_textview"), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7), com.google.android.gms.dynamite.f.q0(i0Var).f44743l, com.google.android.gms.dynamite.f.b0(i0Var).j(), androidx.compose.ui.text.font.t.f8453g, com.google.android.gms.dynamite.f.b0(i0Var).j(), com.google.android.gms.dynamite.f.q0(i0Var).f44735d.b.f8385c, androidx.compose.ui.text.font.t.f8458l, i0Var, (i3 & 14) | 12607488);
            i0Var = i0Var;
            s(function1, a1Var, i0Var, ((i3 >> 9) & 14) | ((i3 >> 3) & 112));
            i0Var.s(true);
            coil.request.i iVar = new coil.request.i((Context) i0Var.k(AndroidCompositionLocals_androidKt.b));
            iVar.f13340c = str;
            iVar.c(0);
            int iIntValue = in.swiggy.android.commonsui.ui.h.green_placeholder;
            Integer num = com.bumptech.glide.d.f14991h;
            if (num != null) {
                iIntValue = num.intValue();
            }
            iVar.g(iIntValue);
            coil.compose.l.a(iVar.b(), null, n2.p(androidx.compose.foundation.layout.k.o(in.swiggy.android.composer.utils.a.d(nVar, "get_reward_section_widget_image"), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 72.0f, 62.0f), null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 1572912, 952);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new k(arrayList, str, a1Var, function1, i2);
        }
    }

    public static final void d(in.swiggy.android.composer.feature.referral.data.c0 c0Var, Function1 function1, Function2 function2, Function0 function0, Function0 function3, androidx.compose.runtime.m mVar, int i2) {
        function1.getClass();
        function2.getClass();
        function0.getClass();
        function3.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1923610009);
        int i3 = i2 | (i0Var.i(c0Var) ? 4 : 2) | (i0Var.i(function1) ? 32 : 16) | (i0Var.i(function2) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function3) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            in.swiggy.android.dls.cardcontainer.a aVar = (in.swiggy.android.dls.cardcontainer.a) c0Var.f38167h.getF87262a();
            androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.ui.n.b, "invite_type_2_card_view");
            i0Var.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            com.facebook.appevents.c.a(aVar, n2.e(androidx.compose.foundation.layout.k.o(qVarD, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f, 2), 1.0f), androidx.compose.runtime.internal.g.d(-1887659979, new o(c0Var, function1, function3, function0, function2), i0Var), i0Var, 384);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new o(c0Var, function1, function2, function0, function3, i2);
        }
    }

    public static final void e(androidx.compose.ui.graphics.m0 m0Var, androidx.compose.foundation.shape.f fVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-456694972);
        int i3 = i2 | (i0Var.g(m0Var) ? 4 : 2) | (i0Var.g(fVar) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jQ1 = wVar.Q1();
            androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(nVar, jQ1, u0Var), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f, 2);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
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
            r1 r1VarH = com.swiggy.gandalf.widgets.v2.h.h(i0Var, qVarD, function5, 1.0f, true);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, r1VarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            androidx.compose.ui.q qVarC = androidx.compose.foundation.p.c(n2.g(n2.e(nVar, 0.7f), 12.0f), m0Var, fVar, 4);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarC);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            i0Var.s(true);
            androidx.compose.ui.q qVarC2 = androidx.compose.foundation.p.c(n2.g(n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 7.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0.3f), 10.0f), m0Var, fVar, 4);
            androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarC2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA3, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            i0Var.s(true);
            i0Var.s(true);
            androidx.compose.ui.q qVarC3 = androidx.compose.foundation.p.c(n2.g(n2.s(nVar, 38.0f), 12.0f), m0Var, fVar, 4);
            androidx.compose.foundation.layout.a0 a0VarA4 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarC3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA4, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function3);
            androidx.activity.a.u(iHashCode5, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD5, function5);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.n(m0Var, fVar, i2);
        }
    }

    public static final void f(ArrayList arrayList, final androidx.compose.ui.q qVar, final b1 b1Var, final long j2, final androidx.compose.ui.text.font.t tVar, final long j3, final long j4, final androidx.compose.ui.text.font.t tVar2, androidx.compose.runtime.m mVar, final int i2) {
        final ArrayList<in.swiggy.android.composer.feature.referral.data.n> arrayList2;
        int i3;
        b1 b1Var2;
        long j5;
        androidx.compose.ui.text.font.t tVar3;
        long j6;
        long j7;
        androidx.compose.ui.text.font.t tVar4;
        androidx.compose.runtime.i0 i0Var;
        qVar.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(883926845);
        if ((i2 & 6) == 0) {
            arrayList2 = arrayList;
            i3 = (i0Var2.i(arrayList2) ? 4 : 2) | i2;
        } else {
            arrayList2 = arrayList;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.g(qVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            b1Var2 = b1Var;
            i3 |= i0Var2.g(b1Var2) ? 256 : 128;
        } else {
            b1Var2 = b1Var;
        }
        if ((i2 & 3072) == 0) {
            j5 = j2;
            i3 |= i0Var2.f(j5) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            j5 = j2;
        }
        if ((i2 & 24576) == 0) {
            tVar3 = tVar;
            i3 |= i0Var2.g(tVar3) ? 16384 : 8192;
        } else {
            tVar3 = tVar;
        }
        if ((196608 & i2) == 0) {
            j6 = j3;
            i3 |= i0Var2.f(j6) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            j6 = j3;
        }
        if ((1572864 & i2) == 0) {
            j7 = j4;
            i3 |= i0Var2.f(j7) ? 1048576 : 524288;
        } else {
            j7 = j4;
        }
        if ((12582912 & i2) == 0) {
            tVar4 = tVar2;
            i3 |= i0Var2.g(tVar4) ? 8388608 : 4194304;
        } else {
            tVar4 = tVar2;
        }
        if (i0Var2.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            androidx.compose.ui.text.d dVar = new androidx.compose.ui.text.d();
            int iH = dVar.h(new androidx.compose.ui.text.c0(0, j7, null, 507));
            try {
                for (in.swiggy.android.composer.feature.referral.data.n nVar : arrayList2) {
                    androidx.compose.runtime.i0 i0Var3 = i0Var2;
                    boolean z = nVar.b;
                    String str = nVar.f38253a;
                    if (z) {
                        int i4 = dVar.i(new androidx.compose.ui.text.s0(j6, 0L, tVar4, null, null, null, null, 0L, null, null, null, 0L, null, null, 65530));
                        try {
                            dVar.c(str);
                            dVar.f(i4);
                        } catch (Throwable th) {
                            dVar.f(i4);
                            throw th;
                        }
                    } else {
                        dVar.c(str);
                    }
                    j6 = j3;
                    tVar4 = tVar2;
                    i0Var2 = i0Var3;
                }
                dVar.f(iH);
                i0Var = i0Var2;
                in.swiggy.android.commons.utils.c.q(dVar.j(), qVar, j5, 0L, tVar3, 0L, null, 0L, 0, false, 0, 0, null, null, b1Var2, false, i0Var, (i3 & 112) | ((i3 >> 3) & 896) | (458752 & (i3 << 3)), (i3 << 15) & 29360128, 393176);
            } catch (Throwable th2) {
                dVar.f(iH);
                throw th2;
            }
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    c.f(arrayList2, qVar, b1Var, j2, tVar, j3, j4, tVar2, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void g(in.swiggy.android.composer.feature.referral.data.l lVar, androidx.compose.runtime.m mVar, int i2) {
        in.swiggy.android.composer.feature.referral.data.l lVar2 = lVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(933575342);
        int i3 = i2 | (i0Var.g(lVar2) ? 4 : 2);
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarThen = androidx.compose.foundation.layout.k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10).then(n2.f3607c);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.no_contacts_error_img, i0Var, 0), null, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 72.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 5), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            i0Var = i0Var;
            com.facebook.internal.x.f(lVar2.f38246a, TextStyle.HEADER5, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 432, 976);
            androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var3 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var3.getClass();
            lVar2 = lVar;
            com.facebook.internal.x.f(lVar2.b, TextStyle.BODY2_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(qVarE2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 432, 976);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.commonsui.ui.view.quickfilter.d(lVar2, i2, 22);
        }
    }

    public static final void h(in.swiggy.android.composer.feature.referral.data.g0 g0Var, Context context, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-460437870);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(g0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(context) ? 32 : 16;
        }
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            String strA = g0Var.a(context, MastheadContactSynWidget.EXPANDED, true);
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(context) | i0Var.g(strA);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new ReferralMastheadViewKt$PreCacheExpandedMastHeadImage$1$1(context, strA, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(g0Var, context, i2, i4);
        }
    }

    public static final void i(final String str, final TextColor textColor, final TextStyle textStyle, final String str2, final Function1 function1, final Function0 function0, final androidx.compose.foundation.shape.f fVar, final long j2, final androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        int i3;
        str.getClass();
        textColor.getClass();
        textStyle.getClass();
        function1.getClass();
        qVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-839476334);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(textColor.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.e(textStyle.ordinal()) ? 256 : 128;
        }
        int i4 = i3 | 224256;
        if ((1572864 & i2) == 0) {
            i4 |= i0Var.g(str2) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= i0Var.i(function1) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= i0Var.i(function0) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= i0Var.g(fVar) ? 536870912 : 268435456;
        }
        if (i0Var.Z(i4 & 1, ((306783379 & i4) == 306783378 && (((i0Var.f(j2) ? (char) 4 : (char) 2) | (i0Var.g(qVar) ? ' ' : (char) 16)) & 19) == 18) ? false : true)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-406438201, new r(0, j2, fVar, qVar, textColor, textStyle, str2, str, function0, function1), i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    c.i(str, textColor, textStyle, str2, function1, function0, fVar, j2, qVar, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1));
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void j(in.swiggy.android.composer.feature.referral.data.v vVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.n nVar;
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1764295052);
        int i3 = (i0Var.i(vVar) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            Lazy lazy = vVar.f38290g;
            in.swiggy.android.composer.feature.referral.data.k kVar = vVar.f38287d;
            in.swiggy.android.dls.cardcontainer.a aVar = (in.swiggy.android.dls.cardcontainer.a) lazy.getF87262a();
            androidx.compose.ui.q qVarD2 = in.swiggy.android.composer.utils.a.d(nVar2, "error_card_view");
            com.swiggy.gandalf.widgets.v2.h.t(i0Var, i0Var, i0Var);
            com.facebook.appevents.c.a(aVar, in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.layout.k.o(qVarD2, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 24.0f, 2), "error_card_card_container"), androidx.compose.runtime.internal.g.d(571598810, new in.swiggy.android.commonsui.ui.view.quickfilter.d(vVar, 23), i0Var), i0Var, 384);
            String str = kVar.b;
            if (str == null) {
                i0Var.j0(1190068930);
                i0Var.s(false);
                nVar = nVar2;
            } else {
                i0Var.j0(1190068931);
                String str2 = kVar.f38241a;
                if (str2 == null) {
                    i0Var.j0(1988417149);
                    i0Var.s(false);
                    nVar = nVar2;
                } else {
                    i0Var.j0(1988417150);
                    TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
                    TextStyle textStyle = TextStyle.BUTTON2;
                    Function0 function2 = kVar.f38243d;
                    com.google.android.gms.dynamite.f.p0(i0Var).getClass();
                    androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(12.0f);
                    long jI = com.google.android.gms.dynamite.f.b0(i0Var).I();
                    com.google.android.gms.internal.mlkit_genai_prompt.a.m(i0Var, i0Var);
                    nVar = nVar2;
                    i(str2, textColor, textStyle, str, function1, function2, fVarB, jI, in.swiggy.android.composer.utils.a.d(n2.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1, n2.e(androidx.compose.foundation.layout.k.o(nVar2, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 1.0f)), "error_card_cta"), i0Var, ((i3 << 18) & 29360128) | 432);
                    i0Var.s(false);
                }
                i0Var.s(false);
            }
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            n1.a(i0Var, n2.g(nVar, 24.0f));
            i0Var.s(true);
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(vVar);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new ReferralErrorCardViewKt$ReferralErrorCardView$2$1(vVar, null);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.result.filters.j0(vVar, function1, i2, 15);
        }
    }

    public static final void k(final y2 y2Var, final int i2, Function1 function1, Function1 function2, Function0 function0, Function0 function3, final Function2 function4, final Function2 function5, final Function2 function6, final Function0 function7, final Function0 function8, final h1 h1Var, final Function1 function9, androidx.compose.runtime.m mVar, int i3, int i4) {
        Function1 function10;
        Function1 function11;
        Function0 function12;
        Function0 function13;
        int i5;
        y2Var.getClass();
        function1.getClass();
        function2.getClass();
        function0.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        function8.getClass();
        h1Var.getClass();
        function9.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1972716761);
        int i6 = (i0Var.g(y2Var) ? 4 : 2) | i3 | (i0Var.e(i2) ? 32 : 16);
        if ((i3 & 384) == 0) {
            function10 = function1;
            i6 |= i0Var.i(function10) ? 256 : 128;
        } else {
            function10 = function1;
        }
        if ((i3 & 3072) == 0) {
            function11 = function2;
            i6 |= i0Var.i(function11) ? Barcode.FORMAT_PDF417 : 1024;
        } else {
            function11 = function2;
        }
        if ((i3 & 24576) == 0) {
            function12 = function0;
            i6 |= i0Var.i(function12) ? 16384 : 8192;
        } else {
            function12 = function0;
        }
        if ((196608 & i3) == 0) {
            function13 = function3;
            i6 |= i0Var.i(function13) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        } else {
            function13 = function3;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= i0Var.i(function4) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i6 |= i0Var.i(function5) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= i0Var.i(function6) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i6 |= i0Var.i(function7) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i5 = i4 | (i0Var.i(function8) ? 4 : 2);
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= i0Var.g(h1Var) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= i0Var.i(function9) ? 256 : 128;
        }
        int i7 = i6;
        if (i0Var.Z(i7 & 1, ((i7 & 306783379) == 306783378 && (i5 & 147) == 146) ? false : true)) {
            final Function1 function14 = function10;
            final Function1 function15 = function11;
            final Function0 function16 = function12;
            final Function0 function17 = function13;
            com.facebook.appevents.internal.e.e(ThemeColorMode.Light, androidx.compose.runtime.internal.g.d(-414906158, new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var2.k(i1.f8066h);
                        int i8 = i2;
                        float fN0 = dVar.n0(i8);
                        i0Var2.j0(1043118094);
                        in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                        i0Var2.s(false);
                        d0Var.getClass();
                        float f2 = fN0 + 20.0f;
                        y2 y2Var2 = y2Var;
                        Object value = y2Var2.getValue();
                        boolean z = value instanceof in.swiggy.android.composer.feature.referral.data.r;
                        Function0 function18 = function17;
                        if (z) {
                            i0Var2.j0(446833703);
                            e.q(i8, function18, f2, i0Var2, 0);
                            i0Var2.s(false);
                        } else if (value instanceof in.swiggy.android.composer.feature.referral.data.s) {
                            i0Var2.j0(447209795);
                            List list = ((in.swiggy.android.composer.feature.referral.data.s) value).f38280a;
                            Function2 function19 = function5;
                            boolean zG = i0Var2.g(function19);
                            Object objU = i0Var2.U();
                            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                                objU = new e1(3, function19);
                                i0Var2.t0(objU);
                            }
                            e.p(list, h1Var, function14, function9, function15, function7, function6, function16, function18, function8, f2, fN0, function4, (Function1) objU, i0Var2, 0);
                            i0Var2.s(false);
                        } else if (value instanceof in.swiggy.android.composer.feature.referral.data.q) {
                            i0Var2.j0(448178111);
                            c.b(((in.swiggy.android.composer.feature.referral.data.q) value).f38276a, f2, function18, i0Var2, 0);
                            i0Var2.s(false);
                        } else {
                            i0Var2.j0(448466628);
                            i0Var2.s(false);
                            in.swiggy.android.commons.utils.w.l("", new Throwable(defpackage.w.j(y2Var2.getValue(), "ReferralApiState not handled: ")));
                        }
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 54);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g8(y2Var, i2, function1, function2, function0, function3, function4, function5, function6, function7, function8, h1Var, function9, i3, i4);
        }
    }

    public static final void l(h1 h1Var, h1 h1Var2, h1 h1Var3, int i2, String str, Function0 function0, androidx.compose.runtime.m mVar, int i3) {
        h1Var.getClass();
        h1Var3.getClass();
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-632025431);
        int i4 = i3 | (i0Var.e(i2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(str) ? 16384 : 8192) | (i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i4 & 1, (74899 & i4) != 74898)) {
            float fN0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).n0(i2);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            kotlin.jvm.internal.u.b(null, null, 0L, 0L, null, 16.0f, androidx.compose.runtime.internal.g.d(832964837, new in.swiggy.android.compose.search.result.filters.w(fN0, h1Var, h1Var2, h1Var3, str, function0), i0Var), i0Var, 1572864, 31);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.r1(h1Var, h1Var2, h1Var3, i2, str, function0, i3);
        }
    }

    public static final void m(in.swiggy.android.composer.feature.referral.data.g0 g0Var, float f2, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        float f3;
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-848539311);
        int i3 = i2 | (i0Var.i(g0Var) ? 4 : 2) | (i0Var.d(16.0f) ? 32 : 16) | (i0Var.d(f2) ? 256 : 128) | (i0Var.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.g(qVar) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = com.airbnb.lottie.compose.a.c(!g0Var.f38217d, i0Var);
            }
            h1 h1Var = (h1) objU;
            int i4 = i3 & 14;
            h(g0Var, (Context) i0Var.k(AndroidCompositionLocals_androidKt.b), i0Var, i4);
            androidx.compose.ui.q qVarJ = androidx.compose.animation.o.j(in.swiggy.android.composer.utils.a.d(qVar, "referral_masthead_view"), null, 3);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarJ);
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
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            q(g0Var, h1Var, i0Var, i4 | 48);
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function6);
            f3 = f2;
            a(f3, function0, i0Var, ((i3 >> 6) & 14) | (i3 & 112) | ((i3 >> 3) & 896));
            androidx.appcompat.widget.a1.x(i0Var, true, true, true);
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(g0Var);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new ReferralMastheadViewKt$ReferralMastheadView$2$1(g0Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU2);
        } else {
            f3 = f2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g(g0Var, f3, function0, qVar, i2);
        }
    }

    public static final void n(float f2, float f3, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1326609189);
        int i3 = (i0Var.d(f2) ? 4 : 2) | i2 | (i0Var.d(f3) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.compose.search.result.overlays.x(26);
                i0Var.t0(objU);
            }
            kotlin.jvm.internal.u.b(androidx.compose.ui.semantics.r.a(androidx.compose.ui.n.b, (Function1) objU), null, 0L, 0L, null, 16.0f, androidx.compose.runtime.internal.g.d(-1037973481, new m0(f2, context, f3), i0Var), i0Var, 1572864, 30);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.print.composable.g(i2, f2, f3, 2);
        }
    }

    public static final void o(androidx.compose.ui.q qVar, String str, Function0 function0, Function0 function1, Function0 function2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1968551395);
        int i3 = i2 | 6 | (i0Var.g(str) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192);
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var, n2.e(in.swiggy.android.composer.utils.a.d(nVar, "search_bar_place_holder"), 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            com.google.android.gms.dynamite.f.p0(i0Var).getClass();
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.k.o(qVarJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 7), androidx.compose.foundation.shape.g.b(12.0f)), in.swiggy.android.dls.compose.theme.a.r0, androidx.compose.ui.graphics.i0.b);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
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
            androidx.compose.runtime.j.r(i0Var, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            boolean z = ((i3 & 896) == 256) | ((57344 & i3) == 16384);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new in.swiggy.address.v5.ui.permissionCard.c(function0, function2, 1);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarJ2 = com.swiggy.gandalf.widgets.v2.h.j(i0Var, n2.e(n2.g(androidx.compose.foundation.p.k(nVar, false, null, null, null, (Function0) objU, 15), 50.0f), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 1);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarJ2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function3);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
            in.swiggy.android.commons.utils.c.p(str == null ? "" : str, com.swiggy.gandalf.widgets.v2.h.j(i0Var, androidx.appcompat.widget.a1.h(1.0f, in.swiggy.android.composer.utils.a.d(nVar, "search_bar_text"), true), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2), 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, b1.b(com.google.android.gms.dynamite.f.q0(i0Var).f44743l, com.google.android.gms.dynamite.f.b0(i0Var).f(), 0L, null, null, 0L, 0, 0L, null, null, 16777214), false, i0Var, 0, 3120, 186364);
            i0Var = i0Var;
            k1.b(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.dls.i.dls_ic_search_20dp, i0Var, 0), null, com.swiggy.gandalf.widgets.v2.h.j(i0Var, in.swiggy.android.composer.utils.a.d(nVar, "search_bar_icon"), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2), com.google.android.gms.dynamite.f.b0(i0Var).M1(), i0Var, 56, 0);
            i0Var.s(true);
            i0Var.s(true);
            Unit unit = Unit.f87273a;
            boolean z2 = (i3 & 7168) == 2048;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new SearchBarPlaceHolderKt$SearchBarPlaceHolder$2$1(function1, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU2);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.k(qVar2, (Object) str, (Object) function0, (Object) function1, (Object) function2, i2, 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fd A[LOOP:0: B:54:0x00fb->B:55:0x00fd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x010d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0119  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    public static final void p(androidx.compose.ui.q qVar, int i2, long j2, androidx.compose.runtime.m mVar, final int i3, final int i4) {
        androidx.compose.ui.q qVar2;
        int i5;
        int i6;
        long jR0;
        int i7;
        boolean z;
        final androidx.compose.ui.q qVar3;
        final int i8;
        final long j3;
        y1 y1VarW;
        androidx.compose.ui.q qVar4;
        int i9;
        androidx.compose.ui.graphics.m0 m0VarF;
        androidx.compose.foundation.shape.f fVarB;
        Function0 function0;
        int i10;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1561660043);
        int i11 = i4 & 1;
        if (i11 != 0) {
            i5 = i3 | 6;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i5 = i3 | (i0Var.g(qVar2) ? 4 : 2);
        }
        int i12 = i4 & 2;
        if (i12 == 0) {
            if ((i3 & 48) == 0) {
                i6 = i2;
                i5 |= i0Var.e(i6) ? 32 : 16;
            }
            if ((i4 & 4) == 0) {
                jR0 = j2;
                int i13 = i0Var.f(jR0) ? 256 : 128;
                i7 = i5 | i13;
                if ((i7 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (i0Var.Z(i7 & 1, z)) {
                    i0Var.e0();
                    if ((i3 & 1) != 0 || i0Var.F()) {
                        if (i11 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i12 != 0) {
                            i9 = 7;
                        } else {
                            i9 = i6;
                        }
                        if ((i4 & 4) != 0) {
                            i0Var.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var.s(false);
                            jR0 = wVar.r0();
                        }
                    } else {
                        i0Var.c0();
                        qVar4 = qVar2;
                        i9 = i6;
                    }
                    i0Var.t();
                    m0VarF = in.swiggy.android.widget.grid.meals.view.di.a.f(0.5f, 1200, jR0, i0Var);
                    fVarB = androidx.compose.foundation.shape.g.b(5.0f);
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar4);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    i0Var.j0(521909761);
                    for (i10 = 0; i10 < i9; i10++) {
                        e(m0VarF, fVarB, i0Var, 0);
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                    qVar3 = qVar4;
                    i8 = i9;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    i8 = i6;
                }
                j3 = jR0;
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            c.p(qVar3, i8, j3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            jR0 = j2;
            i7 = i5 | i13;
            if ((i7 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i7 & 1, z)) {
                i0Var.e0();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i12 != 0) {
                        i9 = 7;
                    } else {
                        i9 = i6;
                    }
                    if ((i4 & 4) != 0) {
                        i0Var.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var.s(false);
                        jR0 = wVar2.r0();
                    }
                } else {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i12 != 0) {
                        i9 = 7;
                    } else {
                        i9 = i6;
                    }
                    if ((i4 & 4) != 0) {
                        i0Var.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var.s(false);
                        jR0 = wVar3.r0();
                    }
                }
                i0Var.t();
                m0VarF = in.swiggy.android.widget.grid.meals.view.di.a.f(0.5f, 1200, jR0, i0Var);
                fVarB = androidx.compose.foundation.shape.g.b(5.0f);
                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVar4);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(521909761);
                while (i10 < i9) {
                    e(m0VarF, fVarB, i0Var, 0);
                }
                i0Var.s(false);
                i0Var.s(true);
                qVar3 = qVar4;
                i8 = i9;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                i8 = i6;
            }
            j3 = jR0;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        c.p(qVar3, i8, j3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i5 |= 48;
        i6 = i2;
        if ((i4 & 4) == 0) {
            jR0 = j2;
            if (i0Var.f(jR0)) {
            }
            i7 = i5 | i13;
            if ((i7 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i7 & 1, z)) {
                i0Var.e0();
                if ((i3 & 1) != 0) {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i12 != 0) {
                        i9 = 7;
                    } else {
                        i9 = i6;
                    }
                    if ((i4 & 4) != 0) {
                        i0Var.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var.s(false);
                        jR0 = wVar4.r0();
                    }
                } else {
                    if (i11 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i12 != 0) {
                        i9 = 7;
                    } else {
                        i9 = i6;
                    }
                    if ((i4 & 4) != 0) {
                        i0Var.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var.s(false);
                        jR0 = wVar5.r0();
                    }
                }
                i0Var.t();
                m0VarF = in.swiggy.android.widget.grid.meals.view.di.a.f(0.5f, 1200, jR0, i0Var);
                fVarB = androidx.compose.foundation.shape.g.b(5.0f);
                androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode3 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
                androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVar4);
                androidx.compose.ui.node.g.N0.getClass();
                function0 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA3, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM3, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD3, androidx.compose.ui.node.f.f7794d);
                i0Var.j0(521909761);
                while (i10 < i9) {
                    e(m0VarF, fVarB, i0Var, 0);
                }
                i0Var.s(false);
                i0Var.s(true);
                qVar3 = qVar4;
                i8 = i9;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                i8 = i6;
            }
            j3 = jR0;
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        c.p(qVar3, i8, j3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        jR0 = j2;
        i7 = i5 | i13;
        if ((i7 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i7 & 1, z)) {
            i0Var.e0();
            if ((i3 & 1) != 0) {
                if (i11 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i12 != 0) {
                    i9 = 7;
                } else {
                    i9 = i6;
                }
                if ((i4 & 4) != 0) {
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jR0 = wVar6.r0();
                }
            } else {
                if (i11 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i12 != 0) {
                    i9 = 7;
                } else {
                    i9 = i6;
                }
                if ((i4 & 4) != 0) {
                    i0Var.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    jR0 = wVar7.r0();
                }
            }
            i0Var.t();
            m0VarF = in.swiggy.android.widget.grid.meals.view.di.a.f(0.5f, 1200, jR0, i0Var);
            fVarB = androidx.compose.foundation.shape.g.b(5.0f);
            androidx.compose.foundation.layout.a0 a0VarA4 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVar4);
            androidx.compose.ui.node.g.N0.getClass();
            function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA4, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM4, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode4), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD4, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(521909761);
            while (i10 < i9) {
                e(m0VarF, fVarB, i0Var, 0);
            }
            i0Var.s(false);
            i0Var.s(true);
            qVar3 = qVar4;
            i8 = i9;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
            i8 = i6;
        }
        j3 = jR0;
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.composer.feature.referral.ui.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    c.p(qVar3, i8, j3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void q(in.swiggy.android.composer.feature.referral.data.g0 g0Var, h1 h1Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        float f2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-475781172);
        int i4 = 2;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(g0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(h1Var) ? 32 : 16;
        }
        int i5 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
            String strA = g0Var.a(context, g0Var.f38218e, false);
            float fN0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).n0(g0Var.f38223j);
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
            boolean zI = i0Var.i(g0Var) | ((i3 & 112) == 32);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new n(i4, g0Var, h1Var);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.p.k(qVarD, z, null, null, null, (Function0) objU, 14), 1.0f);
            if (g0Var.f38215a == ReferralState.DISABLED) {
                i0Var.j0(1359868943);
                i0Var.j0(1043118094);
                com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
                f2 = 24.0f;
            } else {
                i0Var.j0(1359914916);
                i0Var.s(false);
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            coil.compose.l.a(kVarB, "", in.swiggy.android.composer.utils.a.d(n2.g(androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 7), fN0), "referral_masthead_image"), null, null, androidx.compose.ui.layout.o.f7684g, null, i0Var, 1572912, 952);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e0(g0Var, h1Var, i2, i5);
        }
    }

    public static final void r(in.swiggy.android.composer.feature.referral.data.l lVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        Function0 function1;
        in.swiggy.android.composer.feature.referral.data.l lVar2;
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(195546189);
        int i3 = i2 | (i0Var.g(lVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarG = h2.g(androidx.compose.foundation.layout.k.o(nVar, 16.0f, 64.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8).then(n2.f3607c), "something_went_wrong_widget");
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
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
            i0Var.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.search_somenthing_went_wrong_icon, i0Var, 0), null, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            i0Var = i0Var;
            com.facebook.internal.x.f(lVar.f38246a, TextStyle.SUBHEADER1_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 432, 976);
            androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
            i0Var.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var3 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var3.getClass();
            lVar2 = lVar;
            com.facebook.internal.x.f(lVar2.b, TextStyle.BODY2_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(qVarE2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var, 432, 976);
            in.swiggy.android.dls.compose.superbutton.m mVar2 = new in.swiggy.android.dls.compose.superbutton.m(in.swiggy.android.dls.compose.superbutton.h0.f44508c);
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            String str = lVar2.f38247c;
            boolean z = (i3 & 112) == 32;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                function1 = function0;
                objU = new in.swiggy.android.composer.feature.landing.floatingbottom.d(10, function1);
                i0Var.t0(objU);
            } else {
                function1 = function0;
            }
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(in.swiggy.android.dls.compose.superbutton.n.f44511e, mVar2, in.swiggy.android.dls.compose.superbutton.c.f44481c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU, 1792), nVar, null, null, null, null, i0Var, 48, 60);
            i0Var.s(true);
        } else {
            function1 = function0;
            lVar2 = lVar;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.search.result.filters.j0(lVar2, function1, i2, 16);
        }
    }

    public static final void s(Function1 function1, a1 a1Var, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-404433676);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.i(function1) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(a1Var) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(nVar, "share_link_widget");
            boolean zI = i0Var.i(a1Var) | ((i3 & 14) == 4);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zI || objU == w0Var) {
                objU = new l(function1, a1Var);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarD, false, null, null, null, (Function0) objU, 15);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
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
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            f(a1Var.b, in.swiggy.android.composer.utils.a.d(nVar, "multi_color_referral_textview"), com.google.android.gms.dynamite.f.q0(i0Var).q, com.google.android.gms.dynamite.f.b0(i0Var).j(), androidx.compose.ui.text.font.t.f8453g, com.google.android.gms.dynamite.f.b0(i0Var).I(), com.google.android.gms.dynamite.f.q0(i0Var).q.b.f8385c, androidx.compose.ui.text.font.t.f8456j, i0Var, 12607488);
            androidx.compose.ui.q qVarO = n2.o(androidx.compose.foundation.layout.k.o(in.swiggy.android.composer.utils.a.d(nVar, "share_link_widget_icon"), 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 14.0f);
            in.swiggy.android.dls.icon.compose.b bVar = com.google.android.play.core.splitinstall.o.f22830d;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_share_16dp);
                com.google.android.play.core.splitinstall.o.f22830d = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, qVarO, IconColor.COLOR_PRIMARY, false, i0Var, 3120, 16);
            i0Var.s(true);
            Unit unit = Unit.f87273a;
            boolean zI2 = i0Var.i(a1Var);
            Object objU2 = i0Var.U();
            if (zI2 || objU2 == w0Var) {
                objU2 = new GetRewardsSectionWidgetKt$ShowShareLinkWidget$3$1(a1Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(function1, a1Var, i2, 29);
        }
    }

    public static final void t(in.swiggy.android.composer.feature.referral.data.l lVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        int i4;
        androidx.compose.runtime.i0 i0Var;
        Function0 function1;
        function0.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(528085044);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var2.g(lVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function0) ? 32 : 16;
        }
        int i5 = i3;
        if (i0Var2.Z(i5 & 1, (i5 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(in.swiggy.android.composer.utils.a.d(nVar, "something_went_wrong_error_view"), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function2 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function2);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.ui.q qVarD2 = in.swiggy.android.composer.utils.a.d(nVar, "something_went_wrong_error_emoji");
            i0Var2.j0(1043118094);
            z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
            in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(z2Var);
            i0Var2.s(false);
            d0Var.getClass();
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.something_went_wrong, i0Var2, 0), null, n2.o(androidx.compose.foundation.layout.k.o(qVarD2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 56.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 56, 120);
            androidx.compose.ui.q qVarE = n2.e(in.swiggy.android.composer.utils.a.d(nVar, "something_went_wrong_error_title"), 1.0f);
            i0Var2.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(z2Var);
            i0Var2.s(false);
            d0Var2.getClass();
            com.facebook.internal.x.f(lVar.f38246a, TextStyle.SUBHEADER1_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(qVarE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var2, 432, 976);
            androidx.compose.ui.q qVarE2 = n2.e(in.swiggy.android.composer.utils.a.d(nVar, "something_went_wrong_error_description"), 1.0f);
            i0Var2.j0(1043118094);
            in.swiggy.android.dls.compose.theme.d0 d0Var3 = (in.swiggy.android.dls.compose.theme.d0) i0Var2.k(z2Var);
            i0Var2.s(false);
            d0Var3.getClass();
            i4 = 0;
            com.facebook.internal.x.f(lVar.b, TextStyle.BODY2_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(qVarE2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 7), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, i0Var2, 432, 976);
            androidx.compose.ui.q qVarD3 = in.swiggy.android.composer.utils.a.d(nVar, "something_went_wrong_error_cta_button");
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            String str = lVar.f38247c;
            int i6 = i5 & 14;
            boolean z = ((i5 & 112) == 32) | (i6 == 4);
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new n(5, (Object) lVar, function0);
                i0Var2.t0(objU);
            }
            i0Var = i0Var2;
            function1 = function0;
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(in.swiggy.android.dls.compose.superbutton.n.f44511e, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.c.f44481c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU, 1792), qVarD3, null, null, null, null, i0Var, 0, 60);
            com.swiggy.gandalf.widgets.v2.h.D(nVar, 112.0f, i0Var, true);
            Unit unit = Unit.f87273a;
            boolean z2 = i6 == 4;
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                objU2 = new SomethingWentWrongViewKt$ShowSomethingWentWrong$2$1(lVar, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.g(i0Var, unit, (Function2) objU2);
        } else {
            i4 = 0;
            i0Var = i0Var2;
            function1 = function0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p0(lVar, function1, i2, i4);
        }
    }
}
