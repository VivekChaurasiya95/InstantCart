package in.swiggy.android.widget.restaurant.card.compose;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.q2;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.dls.componentkit.overlay.OverlayGradient;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class y0 {
    public static final void a(m mVar, in.swiggy.android.widget.compose.kit.y yVar, String str, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar2, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
        i0Var.l0(1450647673);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(mVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(qVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(s.restaurant_hide_close, i0Var, 0);
            String str2 = mVar.f77008k;
            androidx.compose.ui.q qVarO = n2.o(qVar, 28.0f);
            boolean z = ((i3 & 112) == 32) | ((i3 & 14) == 4);
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new k(yVar, mVar, 2);
                i0Var.t0(objU);
            }
            Function0 function0 = (Function0) objU;
            qVarO.getClass();
            function0.getClass();
            androidx.compose.foundation.p.a(cVarA0, str2, in.swiggy.android.widget.compose.kit.e.d(in.swiggy.android.widget.compose.kit.e.j(qVarO, str), function0, true), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 8, 120);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.pagination.compose.a(mVar, yVar, str, qVar, i2);
        }
    }

    public static final void b(m mVar, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar2, int i2) {
        int i3;
        int i4;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
        i0Var.l0(1743125622);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(mVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "cl_feedback_received_layout"), 1.0f);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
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
            androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE2);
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
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, 16.0f));
            i4 = 1;
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(s.restaurant_feedback_received, i0Var, 0), null, n2.o(in.swiggy.android.widget.compose.kit.e.j(nVar, "ic_close_feedback_icon"), 40.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, 8.0f));
            com.facebook.internal.x.g(mVar.f77002e, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "close_feedback_title"), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 28.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, 4.0f));
            com.facebook.internal.x.g(mVar.f77003f, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.e(nVar, 1.0f), 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
            i0Var = i0Var;
            com.swiggy.gandalf.widgets.v2.h.D(nVar, 16.0f, i0Var, true);
            a(mVar, yVar, "ic_close_feedback_card", androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6880c), i0Var, (i3 & 14) | 384 | (i3 & 112));
            i0Var.s(true);
        } else {
            i4 = 1;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new l(mVar, yVar, i2, i4);
        }
    }

    public static final void c(m mVar, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar2, int i2) {
        int i3;
        int i4;
        in.swiggy.android.widget.compose.kit.y yVar2;
        m mVar3 = mVar;
        in.swiggy.android.widget.compose.kit.y yVar3 = yVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
        i0Var.l0(1896630007);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(mVar3) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(yVar3) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "cl_hidden_resto_layout"), 1.0f);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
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
            androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
            int i5 = i3;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE2);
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
            com.facebook.internal.x.g(mVar3.f77002e, TextStyleV2.BODY1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "hidden_card_title"), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 2, null, 0, false, null, false, null, null, null, i0Var, 25008, 0, 8160);
            androidx.compose.foundation.layout.n1.a(i0Var, n2.g(nVar, 4.0f));
            com.facebook.internal.x.g(mVar3.f77003f, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(n2.e(in.swiggy.android.widget.compose.kit.e.j(nVar, "hidden_card_subtitle"), 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
            i0Var = i0Var;
            androidx.compose.ui.q qVarL = com.swiggy.gandalf.widgets.v2.h.l(nVar, 31.0f, i0Var, nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.b, androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarL);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function5);
            androidx.compose.ui.q qVarJ = in.swiggy.android.widget.compose.kit.e.j(nVar, "btn_undo");
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarJ);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function5);
            in.swiggy.android.dls.compose.superbutton.q qVar = new in.swiggy.android.dls.compose.superbutton.q(new in.swiggy.android.dls.compose.superbutton.t(new in.swiggy.android.dls.icon.compose.b(s.restaurant_hide_undo), IconColor.COLOR_PRIMARY, null));
            ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
            String str = mVar3.f77005h;
            String str2 = mVar3.f77009l;
            int i6 = i5 & 112;
            int i7 = i5 & 14;
            boolean z = (i7 == 4) | (i6 == 32);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z || objU == w0Var) {
                objU = new k(yVar, mVar3, 0);
                i0Var.t0(objU);
            }
            in.swiggy.android.dls.compose.superbutton.n nVar2 = in.swiggy.android.dls.compose.superbutton.n.f44511e;
            in.swiggy.android.dls.compose.superbutton.l lVar = in.swiggy.android.dls.compose.superbutton.l.b;
            in.swiggy.android.dls.compose.superbutton.b bVar = in.swiggy.android.dls.compose.superbutton.b.f44479c;
            in.swiggy.android.dls.compose.superbutton.e eVar = in.swiggy.android.dls.compose.superbutton.e.f44492a;
            in.swiggy.android.dls.compose.superbutton.w wVar = in.swiggy.android.dls.compose.superbutton.w.f44519a;
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(nVar2, lVar, bVar, eVar, wVar, qVar, buttonElevationConfig, str, str2, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU, 1536), null, null, null, null, null, i0Var, 0, 62);
            i0Var.s(true);
            androidx.compose.foundation.layout.n1.a(i0Var, n2.s(nVar, 12.0f));
            androidx.compose.ui.q qVarJ2 = in.swiggy.android.widget.compose.kit.e.j(nVar, "btn_share_feedback");
            androidx.compose.ui.layout.z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarJ2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD3, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function3);
            androidx.activity.a.u(iHashCode5, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD5, function5);
            ButtonElevationConfig buttonElevationConfig2 = ButtonElevationConfig.ON;
            mVar3 = mVar;
            String str3 = mVar3.f77006i;
            String str4 = mVar3.f77010m;
            boolean z2 = (i7 == 4) | (i6 == 32);
            Object objU2 = i0Var.U();
            if (z2 || objU2 == w0Var) {
                yVar2 = yVar;
                objU2 = new k(yVar2, mVar3, 1);
                i0Var.t0(objU2);
            } else {
                yVar2 = yVar;
            }
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(nVar2, in.swiggy.android.dls.compose.superbutton.k.b, bVar, eVar, wVar, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig2, str3, str4, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) objU2, 1536), null, null, null, null, null, i0Var, 0, 62);
            androidx.appcompat.widget.a1.x(i0Var, true, true, true);
            yVar3 = yVar2;
            i4 = 0;
            a(mVar3, yVar3, "ic_close_hide_card", androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6880c), i0Var, i7 | 384 | i6);
            i0Var.s(true);
        } else {
            i4 = 0;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new l(mVar3, yVar3, i2, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x078d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r11v3, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v18, types: [androidx.compose.foundation.layout.w] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [androidx.compose.ui.n, androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r21v5, types: [androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r23v5, types: [androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r3v103 */
    /* JADX WARN: Type inference failed for: r3v104, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v112 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v43, types: [androidx.compose.ui.n, androidx.compose.ui.q] */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [int] */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void d(in.swiggy.dls.componentkit.overlay.v2.d dVar, in.swiggy.dls.componentkit.overlay.v2.e eVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        in.swiggy.dls.componentkit.overlay.v2.d dVar2;
        ?? r11;
        androidx.compose.ui.graphics.w wVarW;
        androidx.compose.ui.graphics.t0 t0Var;
        androidx.compose.ui.graphics.painter.c cVar;
        androidx.compose.ui.q qVarG;
        ?? r15;
        boolean z;
        float f2;
        androidx.compose.foundation.layout.d dVar3;
        float f3;
        Function2 function2;
        float f4;
        boolean z2;
        Function2 function3;
        Function2 function4;
        boolean z3;
        in.swiggy.dls.componentkit.overlay.v2.a aVar;
        ?? r8;
        androidx.compose.ui.e eVar2;
        androidx.compose.foundation.layout.d dVar4;
        Function0 function0;
        ?? r4;
        boolean z4;
        ?? r3;
        ?? r12;
        float f5;
        Object obj;
        List list;
        in.swiggy.dls.componentkit.overlay.j jVar = dVar.f81500e;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-362431146);
        int i3 = i2 | (i0Var.i(dVar) ? 4 : 2) | (i0Var.g(eVar) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            OverlayGradient overlayGradient = dVar.f81501f;
            switch (overlayGradient == null ? -1 : r.f77080a[overlayGradient.ordinal()]) {
                case 1:
                    i4 = 1;
                    i0Var.j0(753936697);
                    i0Var.j0(468356887);
                    z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                    i0Var.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM = com.swiggy.gandalf.widgets.v2.h.m(wVar.x(), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                    i0Var.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM2 = com.swiggy.gandalf.widgets.v2.h.m(wVar2.K0(), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                    i0Var.s(false);
                    wVarW = com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM, a0VarM2, new androidx.compose.ui.graphics.a0(wVar3.L0())), Float.POSITIVE_INFINITY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                    i0Var.s(false);
                    break;
                case 2:
                    i4 = 1;
                    i0Var.j0(753948556);
                    i0Var.j0(468356887);
                    z2 z2Var2 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar4 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var2);
                    i0Var.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM3 = com.swiggy.gandalf.widgets.v2.h.m(wVar4.W(), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar5 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var2);
                    i0Var.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM4 = com.swiggy.gandalf.widgets.v2.h.m(wVar5.k1(), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar6 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var2);
                    i0Var.s(false);
                    wVarW = com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM3, a0VarM4, new androidx.compose.ui.graphics.a0(wVar6.I1())), Float.POSITIVE_INFINITY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                    i0Var.s(false);
                    break;
                case 3:
                    i4 = 1;
                    i0Var.j0(753960855);
                    i0Var.j0(468356887);
                    z2 z2Var3 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar7 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var3);
                    i0Var.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM5 = com.swiggy.gandalf.widgets.v2.h.m(wVar7.C(), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar8 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var3);
                    i0Var.s(false);
                    wVarW = com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM5, new androidx.compose.ui.graphics.a0(wVar8.L0())), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    i0Var.s(false);
                    break;
                case 4:
                    i0Var.j0(753968475);
                    i0Var.j0(468356887);
                    z2 z2Var4 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar9 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var4);
                    i0Var.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM6 = com.swiggy.gandalf.widgets.v2.h.m(wVar9.W1(), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar10 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var4);
                    i0Var.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM7 = com.swiggy.gandalf.widgets.v2.h.m(wVar10.w(), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar11 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var4);
                    i0Var.s(false);
                    t0Var = new androidx.compose.ui.graphics.t0(kotlin.collections.a0.j(a0VarM6, a0VarM7, new androidx.compose.ui.graphics.a0(wVar11.L0())), null, (((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.75f)) & 4294967295L), Float.POSITIVE_INFINITY, 0);
                    i0Var.s(false);
                    wVarW = t0Var;
                    break;
                case 5:
                    i0Var.j0(753979291);
                    i0Var.j0(468356887);
                    z2 z2Var5 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar12 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var5);
                    i0Var.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM8 = com.swiggy.gandalf.widgets.v2.h.m(wVar12.w(), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar13 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var5);
                    i0Var.s(false);
                    t0Var = new androidx.compose.ui.graphics.t0(kotlin.collections.a0.j(a0VarM8, new androidx.compose.ui.graphics.a0(wVar13.L0())), null, (((long) Float.floatToRawIntBits(0.5f)) << 32) | (((long) Float.floatToRawIntBits(0.75f)) & 4294967295L), Float.POSITIVE_INFINITY, 0);
                    i0Var.s(false);
                    wVarW = t0Var;
                    break;
                case 6:
                    i4 = 1;
                    i0Var.j0(753988091);
                    i0Var.j0(468356887);
                    z2 z2Var6 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar14 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var6);
                    i0Var.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM9 = com.swiggy.gandalf.widgets.v2.h.m(wVar14.C0(), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar15 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var6);
                    i0Var.s(false);
                    androidx.compose.ui.graphics.a0 a0VarM10 = com.swiggy.gandalf.widgets.v2.h.m(wVar15.a(), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar16 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var6);
                    i0Var.s(false);
                    wVarW = com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM9, a0VarM10, new androidx.compose.ui.graphics.a0(wVar16.L0())), Float.POSITIVE_INFINITY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                    i0Var.s(false);
                    break;
                case 7:
                    i0Var.j0(753999974);
                    i0Var.j0(468356887);
                    z2 z2Var7 = in.swiggy.android.dls.compose.theme.i0.b;
                    in.swiggy.android.dls.compose.theme.w wVar17 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var7);
                    i0Var.s(false);
                    i4 = 1;
                    androidx.compose.ui.graphics.a0 a0VarM11 = com.swiggy.gandalf.widgets.v2.h.m(wVar17.a(), i0Var, 468356887);
                    in.swiggy.android.dls.compose.theme.w wVar18 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var7);
                    i0Var.s(false);
                    wVarW = com.moengage.pushbase.a.W(kotlin.collections.a0.j(a0VarM11, new androidx.compose.ui.graphics.a0(wVar18.a())), Float.POSITIVE_INFINITY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                    i0Var.s(false);
                    break;
                default:
                    i0Var.j0(1899441095);
                    i0Var.s(false);
                    i4 = 1;
                    wVarW = null;
                    break;
            }
            in.swiggy.android.dls.textview.q qVar3 = dVar.f81498c;
            boolean z5 = dVar.f81503h;
            in.swiggy.dls.componentkit.overlay.v2.a aVar2 = dVar.f81499d;
            boolean z6 = (qVar3 == null || (list = qVar3.f45221a) == null) ? false : !list.isEmpty();
            int iE = eVar.e();
            Integer numValueOf = Integer.valueOf(iE);
            if (iE == 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                i0Var.j0(361857092);
                i0Var.s(false);
                cVar = null;
            } else {
                i0Var.j0(361857093);
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(numValueOf.intValue(), i0Var, 0);
                i0Var.s(false);
                cVar = cVarA0;
            }
            z2 z2Var8 = AndroidCompositionLocals_androidKt.b;
            Resources resources = ((Context) i0Var.k(z2Var8)).getResources();
            z2 z2Var9 = androidx.compose.ui.platform.i1.f8066h;
            float fL0 = ((androidx.compose.ui.unit.d) i0Var.k(z2Var9)).l0();
            androidx.compose.ui.q qVarC = androidx.compose.ui.n.b;
            if (z5) {
                i0Var.j0(-403957794);
                i0Var.s(false);
                qVarG = qVarC;
            } else {
                i0Var.j0(-403961187);
                qVarG = n2.g(qVarC, kotlin.jvm.internal.m.j(i0Var, eVar.f(dVar)));
                i0Var.s(false);
            }
            androidx.compose.ui.q qVarThen = qVar.then(qVarG);
            if (wVarW != null) {
                r15 = qVarC;
                qVarC = androidx.compose.foundation.p.c(qVarC, wVarW, null, 6);
            } else if (cVar != null) {
                qVarC = androidx.compose.ui.draw.n.c(qVarC, cVar, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 62);
                r15 = qVarC;
            } else {
                r15 = qVarC;
            }
            androidx.compose.ui.q qVarThen2 = qVarThen.then(qVarC);
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen2);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function6);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf2, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function9);
            int iL = eVar.l();
            Integer numValueOf3 = Integer.valueOf(iL);
            if (iL == 0) {
                numValueOf3 = null;
            }
            float fJ = kotlin.jvm.internal.m.j(i0Var, numValueOf3 != null ? numValueOf3.intValue() : in.swiggy.android.dls.h.dimen_0dp);
            int iM = eVar.m();
            Integer numValueOf4 = iM != 0 ? Integer.valueOf(iM) : null;
            float fJ2 = kotlin.jvm.internal.m.j(i0Var, numValueOf4 != null ? numValueOf4.intValue() : in.swiggy.android.dls.h.dimen_0dp);
            androidx.compose.ui.q qVarE = n2.e(r15, 1.0f);
            androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6884g;
            ?? r13 = androidx.compose.foundation.layout.w.f3660a;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(r13.a(qVarE, gVar2), fJ, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.ui.e eVar3 = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar5 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar5, eVar3, i0Var, 0);
            boolean z7 = z6;
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function9);
            in.swiggy.android.dls.textview.q qVar4 = dVar.f81497a;
            if (qVar4 == null) {
                i0Var.j0(-163482389);
                i0Var.s(false);
                dVar3 = dVar5;
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                i0Var.j0(-163482388);
                if (z7 || !z5) {
                    z = false;
                    i0Var.j0(1004689608);
                    i0Var.j0(1043118094);
                    com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
                    f2 = 8.0f;
                } else {
                    i0Var.j0(1004688522);
                    i0Var.j0(1043118094);
                    z = false;
                    com.swiggy.gandalf.widgets.v2.h.u(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a), false);
                    f2 = 2.0f;
                }
                androidx.compose.ui.q qVarE2 = n2.e(r15, 1.0f);
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                i0Var.s(z);
                d0Var.getClass();
                dVar3 = dVar5;
                f3 = 0.0f;
                com.bumptech.glide.f.c(qVar4, androidx.compose.foundation.layout.n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, i4, androidx.compose.foundation.layout.k.o(qVarE2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11)), 1, 2, i0Var, 3464);
                i0Var.s(false);
            }
            Resources resources2 = ((Context) i0Var.k(z2Var8)).getResources();
            resources2.getClass();
            float fJ3 = in.swiggy.dls.componentkit.overlay.v2.e.j(resources2, z7, z5);
            Function2 function10 = function6;
            in.swiggy.dls.common_component_kit.model.l lVarH = eVar.h(resources2, z7, dVar.f81503h, jVar, dVar.f81505j, aVar2 != null);
            in.swiggy.android.dls.textview.q qVar5 = dVar.b;
            if (qVar5 == null) {
                i0Var.j0(-162336319);
                z2 = false;
                i0Var.s(false);
                f4 = 1.0f;
                function2 = function5;
            } else {
                i0Var.j0(-162336318);
                androidx.compose.ui.q qVarH = androidx.compose.foundation.layout.n1.h(f3, fJ3 / fL0, 1, androidx.compose.foundation.layout.k.o(n2.e(r15, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Math.max(f3, lVarH.b / fL0), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Math.max(f3, lVarH.f79673d / fL0), 5));
                function2 = function5;
                f4 = 1.0f;
                com.bumptech.glide.f.c(qVar5, qVarH, 2, 2, i0Var, 3464);
                z2 = false;
                i0Var.s(false);
                function10 = function10;
            }
            Function2 function11 = function2;
            in.swiggy.dls.common_component_kit.model.l lVarG = eVar.g(resources2, z7, dVar.f81503h, jVar, aVar2 != null ? true : z2 ? 1 : 0);
            if (qVar3 == null) {
                i0Var.j0(-161518942);
                i0Var.s(z2);
                function4 = function11;
                function3 = function10;
                z3 = z2;
            } else {
                i0Var.j0(-161518941);
                function3 = function10;
                function4 = function11;
                com.bumptech.glide.f.c(qVar3, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2.0f, 1, n2.e(r15, f4)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, lVarG.b / fL0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, lVarG.f79673d / fL0, 5), eVar.b(), 2, i0Var, 3080);
                z3 = false;
                i0Var.s(false);
            }
            if (aVar2 == null) {
                i0Var.j0(-160918813);
                i0Var.s(z3);
                aVar = aVar2;
                r8 = z3;
            } else {
                i0Var.j0(-160918812);
                aVar = aVar2;
                float dimensionPixelSize = resources2.getDimensionPixelSize(aVar.f81494d) / ((androidx.compose.ui.unit.d) i0Var.k(z2Var9)).l0();
                i0Var.j0(1043118094);
                in.swiggy.android.dls.compose.theme.d0 d0Var2 = (in.swiggy.android.dls.compose.theme.d0) i0Var.k(in.swiggy.android.dls.compose.theme.e0.f44707a);
                r8 = 0;
                i0Var.s(false);
                d0Var2.getClass();
                com.swiggy.gandalf.widgets.v2.h.D(r15, dimensionPixelSize + 2.0f, i0Var, false);
            }
            i0Var.s(true);
            androidx.compose.ui.q qVarA = r13.a(r15, androidx.compose.ui.b.f6886i);
            androidx.compose.foundation.layout.d dVar6 = dVar3;
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar6, eVar3, i0Var, r8);
            ?? r21 = r15;
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarA);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function7, i0Var, function8);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function9);
            if (eVar.k(dVar)) {
                i0Var.j0(1207069958);
                resources.getClass();
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(r21, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fJ2, eVar.a(resources) / fL0, 2);
                androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                int iHashCode4 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
                androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarO2);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD2, function4);
                androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
                androidx.activity.a.u(iHashCode4, i0Var, function7, i0Var, function8);
                androidx.compose.runtime.j.r(i0Var, qVarD4, function9);
                r3 = 0;
                r4 = r21;
                dVar4 = dVar6;
                z4 = true;
                function0 = function1;
                eVar2 = eVar3;
                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(eVar.c(), i0Var, 0), null, r13.a(in.swiggy.android.widget.compose.kit.e.j(r21, "ad_icon"), androidx.compose.ui.b.f6882e), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                androidx.compose.runtime.i0 i0Var2 = i0Var;
                i0Var2.s(true);
                r12 = i0Var2;
            } else {
                eVar2 = eVar3;
                dVar4 = dVar6;
                function0 = function1;
                r4 = r21;
                z4 = true;
                r3 = 0;
                i0Var.j0(1200537049);
                r12 = i0Var;
            }
            r12.s(r3);
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, r4);
            androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar4, eVar2, r12, r3);
            int iHashCode5 = Long.hashCode(r12.T);
            androidx.compose.runtime.internal.k kVarM5 = r12.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(r12, qVarM);
            r12.n0();
            if (r12.S) {
                r12.l(function0);
            } else {
                r12.w0();
            }
            androidx.compose.runtime.j.r(r12, a0VarA3, function4);
            androidx.compose.runtime.j.r(r12, kVarM5, function3);
            androidx.activity.a.u(iHashCode5, r12, function7, r12, function8);
            androidx.compose.runtime.j.r(r12, qVarD5, function9);
            if (aVar == 0) {
                r12.j0(1897522326);
                r12.s(r3);
                dVar2 = dVar;
                qVar2 = qVar;
            } else {
                in.swiggy.dls.componentkit.overlay.v2.a aVar3 = aVar;
                int i5 = aVar3.b;
                com.swiggy.assure.v1.x0.D(r12, 1897522327, r4, 8.0f, r12);
                if (i5 != -1) {
                    r12.j0(-2042136819);
                    long jN = in.swiggy.android.widget.griddishfirst.view.di.a.n(r12, i5);
                    qVar2 = qVar;
                    f5 = 1.0f;
                    dVar2 = dVar;
                    androidx.compose.ui.q qVarG2 = n2.g(androidx.compose.foundation.layout.k.o(n2.e(qVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, dVar2.f81504i ? 3.0f : 5.0f, 7), 1.0f);
                    boolean zF = r12.f(jN);
                    Object objU = r12.U();
                    if (zF) {
                        in.swiggy.android.widget.grid.open.item.v4.compose.o oVar = new in.swiggy.android.widget.grid.open.item.v4.compose.o(jN, 10);
                        r12.t0(oVar);
                        obj = oVar;
                    } else {
                        obj = objU;
                        if (objU == androidx.compose.runtime.l.f6605a) {
                            in.swiggy.android.widget.grid.open.item.v4.compose.o oVar2 = new in.swiggy.android.widget.grid.open.item.v4.compose.o(jN, 10);
                            r12.t0(oVar2);
                            obj = oVar2;
                        }
                    }
                    f2.c(qVarG2, (Function1) obj, r12, r3);
                } else {
                    f5 = 1.0f;
                    dVar2 = dVar;
                    qVar2 = qVar;
                    r12.j0(-2049668021);
                }
                r12.s(r3);
                in.swiggy.android.dls.textview.q qVar6 = aVar3.f81492a;
                r12.j0(-2041256884);
                com.bumptech.glide.f.c(qVar6, n2.e(androidx.compose.foundation.layout.k.o(r4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7), f5), 1, 2, r12, 3512);
                r12.s(r3);
                r12.s(r3);
            }
            androidx.appcompat.widget.a1.x(r12, z4, z4, z4);
            r11 = r12;
        } else {
            qVar2 = qVar;
            dVar2 = dVar;
            i0Var.c0();
            r11 = i0Var;
        }
        y1 y1VarW = r11.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q(dVar2, eVar, qVar2, i2, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:92:0x028c  */
    /* JADX WARN: Code duplicated, block: B:94:0x02d5  */
    public static final void e(List list, kotlinx.coroutines.flow.p0 p0Var, kotlinx.coroutines.flow.p0 p0Var2, RestaurantExtraActionsMenuStyle restaurantExtraActionsMenuStyle, String str, IconColor iconColor, Function0 function0, Function0 function1, Function1 function2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var;
        androidx.compose.ui.unit.d dVar;
        androidx.compose.ui.g gVar;
        boolean z;
        in.swiggy.android.dls.icon.compose.b bVar;
        boolean z2;
        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6880c;
        list.getClass();
        p0Var.getClass();
        p0Var2.getClass();
        restaurantExtraActionsMenuStyle.getClass();
        str.getClass();
        iconColor.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(-226734422);
        int i3 = i2 | (i0Var2.i(list) ? 4 : 2) | (i0Var2.i(p0Var) ? 32 : 16) | (i0Var2.i(p0Var2) ? 256 : 128) | (i0Var2.g(str) ? 16384 : 8192) | (i0Var2.i(function0) ? 1048576 : 524288) | (i0Var2.i(function1) ? 8388608 : 4194304) | (i0Var2.i(function2) ? 67108864 : 33554432) | (i0Var2.g(qVar) ? 536870912 : 268435456);
        if (i0Var2.Z(i3 & 1, (306783379 & i3) != 306783378)) {
            androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h);
            androidx.compose.runtime.h1 h1VarD = androidx.compose.runtime.t.d(p0Var, i0Var2, (i3 >> 3) & 14);
            androidx.compose.runtime.h1 h1VarD2 = androidx.compose.runtime.t.d(p0Var2, i0Var2, (i3 >> 6) & 14);
            boolean z3 = restaurantExtraActionsMenuStyle == RestaurantExtraActionsMenuStyle.ImageCard;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVar);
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
            androidx.compose.runtime.j.r(i0Var2, qVarD, function8);
            float f2 = z3 ? 24.0f : 32.0f;
            androidx.compose.ui.q qVarJ = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarThen = n2.p(qVarJ, f2, 32.0f).then(((Boolean) h1VarD2.getValue()).booleanValue() ? qVarJ : in.swiggy.android.widget.compose.kit.e.d(qVarJ, function0, true));
            androidx.compose.ui.layout.z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarThen);
            i0Var2.n0();
            boolean z4 = z3;
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, z0VarD2, function4);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var2, function6, i0Var2, function7);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function8);
            if (((Boolean) h1VarD2.getValue()).booleanValue()) {
                i0Var2.j0(1644454471);
                f(restaurantExtraActionsMenuStyle, null, i0Var2, 6);
                i0Var2.s(false);
            } else {
                if (z4 && ((Boolean) h1VarD.getValue()).booleanValue()) {
                    i0Var2.j0(1644463330);
                    i0Var2.s(false);
                } else if (z4) {
                    i0Var2.j0(-561197727);
                    in.swiggy.android.dls.icon.compose.b bVar2 = in.swiggy.android.dovoucher.di.a.b;
                    if (bVar2 == null) {
                        bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_kebab_16dp);
                        in.swiggy.android.dovoucher.di.a.b = bVar2;
                    }
                    gVar = gVar2;
                    z = true;
                    dVar = dVar2;
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, str, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.w.f3660a.a(qVarJ, gVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 6.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), iconColor, false, i0Var2, ((i3 >> 9) & 112) | 3072, 16);
                    i0Var = i0Var2;
                    i0Var.s(false);
                } else {
                    i0Var = i0Var2;
                    dVar = dVar2;
                    gVar = gVar2;
                    z = true;
                    i0Var.j0(-560828052);
                    if (((Boolean) h1VarD.getValue()).booleanValue()) {
                        bVar = in.swiggy.android.instamart_widgets.di.b.f54526e;
                        if (bVar == null) {
                            bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.dls.componentkit.f.dls_ck_close_icon_24dp);
                            in.swiggy.android.instamart_widgets.di.b.f54526e = bVar;
                        }
                    } else {
                        bVar = in.swiggy.android.widget.instamart.item.kit.marker.c.f74436a;
                        if (bVar == null) {
                            bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.dls.componentkit.f.dls_ck_dot_hamburger_15dp);
                            in.swiggy.android.widget.instamart.item.kit.marker.c.f74436a = bVar;
                        }
                    }
                    in.swiggy.android.dls.icon.compose.b bVar3 = bVar;
                    androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(qVarJ, 3.0f);
                    if (((Boolean) h1VarD.getValue()).booleanValue()) {
                        qVarJ = com.google.android.gms.ads.y.j(qVarJ, 0.45f);
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar3, str, qVarK.then(qVarJ), iconColor, false, i0Var, ((i3 >> 9) & 112) | 3072, 16);
                    i0Var.s(false);
                }
                i0Var.s(z);
                if (((Boolean) h1VarD.getValue()).booleanValue()) {
                    i0Var.j0(-109808928);
                    androidx.compose.ui.window.f.b(gVar, (((long) dVar.S(-20.0f)) << 32) | (((long) dVar.S(40.0f)) & 4294967295L), function1, new androidx.compose.ui.window.v(30, z, false, false), androidx.compose.runtime.internal.g.d(-182168948, new in.swiggy.android.composer.feature.shoppingList.ui.f(list, function2, 2), i0Var), i0Var, ((i3 >> 15) & 896) | 27654, 0);
                    z2 = false;
                } else {
                    z2 = false;
                    i0Var.j0(-115445410);
                }
                i0Var.s(z2);
                i0Var.s(z);
            }
            i0Var = i0Var2;
            dVar = dVar2;
            gVar = gVar2;
            z = true;
            i0Var.s(z);
            if (((Boolean) h1VarD.getValue()).booleanValue()) {
                i0Var.j0(-109808928);
                androidx.compose.ui.window.f.b(gVar, (((long) dVar.S(-20.0f)) << 32) | (((long) dVar.S(40.0f)) & 4294967295L), function1, new androidx.compose.ui.window.v(30, z, false, false), androidx.compose.runtime.internal.g.d(-182168948, new in.swiggy.android.composer.feature.shoppingList.ui.f(list, function2, 2), i0Var), i0Var, ((i3 >> 15) & 896) | 27654, 0);
                z2 = false;
            } else {
                z2 = false;
                i0Var.j0(-115445410);
            }
            i0Var.s(z2);
            i0Var.s(z);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.u(list, p0Var, p0Var2, restaurantExtraActionsMenuStyle, str, iconColor, function0, function1, function2, qVar, i2, 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(RestaurantExtraActionsMenuStyle restaurantExtraActionsMenuStyle, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.n nVar;
        q2 q2Var;
        float f2;
        q2 q2Var2;
        Object restaurantExtraActionsMenuKt$RestaurantLoadingIndicator$1$1;
        restaurantExtraActionsMenuStyle.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1935262713);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.e(restaurantExtraActionsMenuStyle.ordinal()) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
            boolean z = restaurantExtraActionsMenuStyle == RestaurantExtraActionsMenuStyle.ImageCard;
            final int iS = dVar.S(z ? 12.0f : 28.0f);
            final int iS2 = dVar.S(z ? 1.7f : 4.0f);
            final int iS3 = z ? 0 : dVar.S(3.0f);
            Boolean bool = (Boolean) ((y2) i0Var.k(in.swiggy.android.widget.compose.kit.d0.f69864a)).getValue();
            boolean zBooleanValue = bool.booleanValue();
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            final long jB = wVar.B();
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            final long jR0 = wVar2.r0();
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU);
            }
            q2 q2Var3 = (q2) objU;
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.compose.runtime.j.o(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU2);
            }
            q2 q2Var4 = (q2) objU2;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.runtime.t.p(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
                i0Var.t0(objU3);
            }
            androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) objU3;
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = androidx.compose.runtime.t.p(0L);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.h1 h1Var2 = (androidx.compose.runtime.h1) objU4;
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = androidx.compose.runtime.t.p(Boolean.TRUE);
                i0Var.t0(objU5);
            }
            androidx.compose.runtime.h1 h1Var3 = (androidx.compose.runtime.h1) objU5;
            boolean zH = i0Var.h(zBooleanValue);
            boolean z2 = z;
            Object objU6 = i0Var.U();
            if (zH || objU6 == w0Var) {
                q2Var = q2Var4;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                q2Var2 = q2Var3;
                restaurantExtraActionsMenuKt$RestaurantLoadingIndicator$1$1 = new RestaurantExtraActionsMenuKt$RestaurantLoadingIndicator$1$1(zBooleanValue, h1Var2, h1Var, h1Var3, q2Var2, q2Var, null);
                i0Var.t0(restaurantExtraActionsMenuKt$RestaurantLoadingIndicator$1$1);
            } else {
                restaurantExtraActionsMenuKt$RestaurantLoadingIndicator$1$1 = objU6;
                q2Var = q2Var4;
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                q2Var2 = q2Var3;
            }
            androidx.compose.runtime.j.g(i0Var, bool, (Function2) restaurantExtraActionsMenuKt$RestaurantLoadingIndicator$1$1);
            float f3 = z2 ? 12.0f : 24.0f;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarThen = n2.o(nVar2, f3).then(z2 ? androidx.compose.foundation.layout.n1.h(f2, 2.0f, 1, nVar2) : nVar2);
            boolean zE = i0Var.e(iS3) | i0Var.e(iS) | i0Var.e(iS2) | i0Var.f(jR0) | i0Var.f(jB);
            Object objU7 = i0Var.U();
            if (zE || objU7 == w0Var) {
                final q2 q2Var5 = q2Var2;
                final q2 q2Var6 = q2Var;
                Function1 function1 = new Function1() { // from class: in.swiggy.android.widget.restaurant.card.compose.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                        dVar2.getClass();
                        float fMin = Math.min(Float.intBitsToFloat((int) (dVar2.h() >> 32)), Float.intBitsToFloat((int) (dVar2.h() & 4294967295L))) - (iS3 * 2);
                        int i5 = iS * 2;
                        int i6 = iS2;
                        int i7 = i6 * 2;
                        float fMin2 = Math.min(fMin, i5 - i7);
                        float f4 = i6;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(((Float.intBitsToFloat((int) (dVar2.h() >> 32)) - fMin2) / 2.0f) + f4)) << 32) | (((long) Float.floatToRawIntBits(((Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)) - fMin2) / 2.0f) + f4)) & 4294967295L);
                        float f5 = fMin2 - i7;
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L);
                        androidx.compose.ui.graphics.drawscope.h hVar = new androidx.compose.ui.graphics.drawscope.h(f4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30);
                        androidx.compose.ui.graphics.drawscope.d.q0(dVar2, jR0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f, jFloatToRawIntBits, jFloatToRawIntBits2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, hVar, 832);
                        androidx.compose.ui.graphics.drawscope.d.q0(dVar2, jB, q2Var5.i() - 90.0f, q2Var6.i() + 16.0f, jFloatToRawIntBits, jFloatToRawIntBits2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, hVar, 832);
                        return Unit.f87273a;
                    }
                };
                i0Var.t0(function1);
                objU7 = function1;
            }
            f2.c(qVarThen, (Function1) objU7, i0Var, 0);
            nVar = nVar2;
        } else {
            i0Var.c0();
            nVar = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(restaurantExtraActionsMenuStyle, nVar, i2, 11);
        }
    }

    public static final void g(List list, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1790482526);
        int i3 = (i0Var.i(list) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            com.facebook.appevents.internal.e.e(ThemeColorMode.Dark, androidx.compose.runtime.internal.g.d(-1652871721, new in.swiggy.android.composer.feature.shoppingList.ui.f(list, function1, 3), i0Var), i0Var, 54);
            qVar = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
        }
        androidx.compose.ui.q qVar2 = qVar;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.dosplitbill.presentation.ui.components.d(list, function1, qVar2, i2, 1);
        }
    }
}
