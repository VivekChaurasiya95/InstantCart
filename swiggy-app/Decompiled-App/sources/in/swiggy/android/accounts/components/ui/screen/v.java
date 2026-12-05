package in.swiggy.android.accounts.components.ui.screen;

import androidx.appcompat.widget.a1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.b1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.material.v1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import com.facebook.internal.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.compose.theme.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f29574a = new androidx.compose.runtime.internal.f(new in.swiggy.android.accounts.components.ui.header.f(6), false, -617226311);

    public static final void a(final int i2, final int i3, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final Function0 function4, final boolean z, final Function0 function5, final Function0 function6, final Function0 function7, final String str, final boolean z2, final y yVar, final Function0 function8, final IconColor iconColor, final boolean z3, androidx.compose.runtime.m mVar, final int i4) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        function6.getClass();
        function7.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1198261363);
        int i5 = i4 | (i0Var.e(i2) ? 4 : 2) | (i0Var.e(i3) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.h(true) ? 131072 : 65536) | (i0Var.i(function3) ? 1048576 : 524288) | (i0Var.i(function4) ? 8388608 : 4194304) | (i0Var.h(z) ? 67108864 : 33554432) | (i0Var.i(function5) ? 536870912 : 268435456);
        if (i0Var.Z(i5 & 1, ((i5 & 306783379) == 306783378 && (((((((((0 | (i0Var.i(function6) ? (char) 4 : (char) 2)) | (i0Var.i(function7) ? 32 : 16)) | (i0Var.g(str) ? 256 : 128)) | (i0Var.h(z2) ? Barcode.FORMAT_PDF417 : 1024)) | (i0Var.g(yVar) ? (char) 16384 : (char) 8192)) | (i0Var.i(function8) ? (char) 0 : (char) 0)) | (i0Var.e(iconColor == null ? -1 : iconColor.ordinal()) ? (char) 0 : (char) 0)) | (i0Var.h(z3) ? (char) 0 : (char) 0)) & 38347923) == 38347922) ? false : true)) {
            final float fN0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).n0(i3);
            final j0 j0Var = (j0) i0Var.k(k0.f44780a);
            androidx.compose.foundation.layout.k0 k0Var = n2.f3607c;
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, k0Var);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function9 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function9);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            z2.a(k0Var, null, false, androidx.compose.runtime.internal.g.d(-914459799, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.accounts.components.ui.screen.f
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    float f2;
                    androidx.compose.foundation.layout.y yVar2 = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar2.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((i0) mVar2).g(yVar2) ? 4 : 2;
                    }
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        boolean z4 = z;
                        boolean z5 = z2;
                        boolean z6 = z3;
                        if (!z4 && z5) {
                            f2 = z6 ? 0.619f : 0.5996f;
                        } else if (z4 || z5) {
                            f2 = z5 ? 0.5268f : 0.6103f;
                        } else {
                            f2 = z6 ? 0.7024f : 0.684f;
                        }
                        float f3 = ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(yVar2.c() - fN0))).f8729a * f2;
                        androidx.compose.foundation.layout.k0 k0Var2 = n2.f3607c;
                        androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                        z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode2 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, k0Var2);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function10 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function10);
                        } else {
                            i0Var2.w0();
                        }
                        Function2 function11 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var2, z0VarD2, function11);
                        Function2 function12 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var2, kVarM2, function12);
                        Integer numValueOf = Integer.valueOf(iHashCode2);
                        Function2 function13 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var2, numValueOf, function13);
                        Function1 function14 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var2, function14);
                        Function2 function15 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var2, qVarD2, function15);
                        v.e(f3, i2, 0, i0Var2);
                        androidx.compose.ui.q qVarG = f2.g(k0Var2, f2.f(i0Var2), true);
                        androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                        androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                        a0 a0VarA = z.a(dVar, eVar, i0Var2, 0);
                        int iHashCode3 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarG);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function10);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, a0VarA, function11);
                        androidx.compose.runtime.j.r(i0Var2, kVarM3, function12);
                        androidx.activity.a.u(iHashCode3, i0Var2, function13, i0Var2, function14);
                        androidx.compose.runtime.j.r(i0Var2, qVarD3, function15);
                        int i6 = j0Var.f44775e;
                        androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(kotlin.jvm.internal.m.j(i0Var2, i6), kotlin.jvm.internal.m.j(i0Var2, i6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(k0Var2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(f3 - kotlin.jvm.internal.m.j(i0Var2, i6)))).f8729a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                        z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar, false);
                        int iHashCode4 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                        androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarO);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function10);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD3, function11);
                        androidx.compose.runtime.j.r(i0Var2, kVarM4, function12);
                        androidx.activity.a.u(iHashCode4, i0Var2, function13, i0Var2, function14);
                        androidx.compose.runtime.j.r(i0Var2, qVarD4, function15);
                        androidx.compose.ui.q qVarD5 = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(k0Var2, fVarD), androidx.compose.ui.graphics.a0.f7009e, androidx.compose.ui.graphics.i0.b);
                        i0Var2.j0(1043118094);
                        d0 d0Var = (d0) i0Var2.k(e0.f44707a);
                        i0Var2.s(false);
                        d0Var.getClass();
                        androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(qVarD5, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                        a0 a0VarA2 = z.a(dVar, eVar, i0Var2, 0);
                        int iHashCode5 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
                        androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarO2);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function10);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, a0VarA2, function11);
                        androidx.compose.runtime.j.r(i0Var2, kVarM5, function12);
                        androidx.activity.a.u(iHashCode5, i0Var2, function13, i0Var2, function14);
                        androidx.compose.runtime.j.r(i0Var2, qVarD6, function15);
                        v.c(function1, function2, function3, function4, z5, yVar, function8, i0Var2, 0);
                        v.h(z4, function5, function6, str, function7, null, i0Var2, 0);
                        a1.x(i0Var2, true, true, true);
                        v.d(function0, iconColor, i0Var2, 6);
                        i0Var2.s(true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 3078, 6);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(i2, i3, function0, function1, function2, function3, function4, z, function5, function6, function7, str, z2, yVar, function8, iconColor, z3, i4) { // from class: in.swiggy.android.accounts.components.ui.screen.g

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f29519a;
                public final /* synthetic */ int b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f29520c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ Function0 f29521d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ Function0 f29522e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ Function0 f29523f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function0 f29524g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ boolean f29525h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function0 f29526i;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ Function0 f29527j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                public final /* synthetic */ Function0 f29528k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                public final /* synthetic */ String f29529l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final /* synthetic */ boolean f29530m;
                public final /* synthetic */ y n;
                public final /* synthetic */ Function0 o;
                public final /* synthetic */ IconColor p;
                public final /* synthetic */ boolean q;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    v.a(this.f29519a, this.b, this.f29520c, this.f29521d, this.f29522e, this.f29523f, this.f29524g, this.f29525h, this.f29526i, this.f29527j, this.f29528k, this.f29529l, this.f29530m, this.n, this.o, this.p, this.q, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void b(Function0 function0, Function0 function1, Function0 function2, androidx.compose.runtime.m mVar, int i2) {
        Function0 function3;
        i0 i0Var;
        boolean z;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1416769138);
        int i3 = i2 | (i0Var2.i(function0) ? 4 : 2) | (i0Var2.i(function1) ? 32 : 16) | (i0Var2.i(function2) ? 256 : 128);
        if (i0Var2.Z(i3 & 1, (i3 & 147) != 146)) {
            String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.swiggy_privacy_policy);
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
            TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
            boolean z2 = (i3 & 112) == 32;
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var) {
                objU = new v1(28, function1);
                i0Var2.t0(objU);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarF = in.swiggy.android.widgetlist.menufooter.di.a.F(nVar, (Function0) objU);
            i0Var2.j0(468356887);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            w wVar = (w) i0Var2.k(z2Var);
            i0Var2.s(false);
            x.g(strA, textStyleV2, textColor, in.swiggy.android.composer.utils.a.d(in.swiggy.android.widgetlist.menufooter.di.a.U(wVar.j(), qVarF), "account_logged_out_privacy_policy"), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
            TextStyleV2 textStyleV3 = TextStyleV2.BODY2_NEUTRAL_REGULAR;
            TextColor textColor2 = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            x.g(", ", textStyleV3, textColor2, in.swiggy.android.composer.utils.a.d(nVar, "account_logged_out_footer_text_separator"), 0, null, 0, false, null, false, null, null, null, i0Var2, 438, 0, 8176);
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.swiggy_terms_of_service);
            boolean z3 = (i3 & 14) == 4;
            Object objU2 = i0Var2.U();
            if (z3 || objU2 == w0Var) {
                objU2 = new v1(29, function0);
                i0Var2.t0(objU2);
            }
            androidx.compose.ui.q qVarF2 = in.swiggy.android.widgetlist.menufooter.di.a.F(nVar, (Function0) objU2);
            i0Var2.j0(468356887);
            w wVar2 = (w) i0Var2.k(z2Var);
            i0Var2.s(false);
            x.g(strA2, textStyleV2, textColor, in.swiggy.android.composer.utils.a.d(in.swiggy.android.widgetlist.menufooter.di.a.U(wVar2.j(), qVarF2), "account_logged_out_swiggy_tnc"), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
            x.g(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.and_with_spaces), textStyleV3, textColor2, in.swiggy.android.composer.utils.a.d(nVar, "account_logged_out_footer_text_separator"), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
            String strA3 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.instamart_terms_of_service);
            boolean z4 = (i3 & 896) == 256;
            Object objU3 = i0Var2.U();
            if (z4 || objU3 == w0Var) {
                function3 = function2;
                z = false;
                objU3 = new d(0, function3);
                i0Var2.t0(objU3);
            } else {
                function3 = function2;
                z = false;
            }
            androidx.compose.ui.q qVarF3 = in.swiggy.android.widgetlist.menufooter.di.a.F(nVar, (Function0) objU3);
            i0Var2.j0(468356887);
            w wVar3 = (w) i0Var2.k(z2Var);
            i0Var2.s(z);
            i0Var = i0Var2;
            x.g(strA3, textStyleV2, textColor, in.swiggy.android.composer.utils.a.d(in.swiggy.android.widgetlist.menufooter.di.a.U(wVar3.j(), qVarF3), "account_logged_out_im_tnc"), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
        } else {
            function3 = function2;
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.i(function0, function1, function3, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [int] */
    /* JADX WARN: Type inference failed for: r13v7 */
    public static final void c(Function0 function0, Function0 function1, Function0 function2, Function0 function3, boolean z, y yVar, Function0 function4, androidx.compose.runtime.m mVar, int i2) {
        Function0 function5;
        i0 i0Var;
        ?? r13;
        float f2;
        androidx.compose.foundation.layout.e eVar;
        androidx.compose.ui.n nVar;
        i0 i0Var2;
        boolean z2;
        Function0 function6 = function2;
        Function0 function7 = function3;
        i0 i0Var3 = (i0) mVar;
        i0Var3.l0(-1925255642);
        int i3 = i2 | (i0Var3.i(function0) ? 4 : 2) | (i0Var3.i(function1) ? 32 : 16) | (i0Var3.h(true) ? 256 : 128) | (i0Var3.i(function6) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var3.i(function7) ? 16384 : 8192) | (i0Var3.h(z) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var3.g(yVar) ? 1048576 : 524288) | (i0Var3.i(function4) ? 8388608 : 4194304) | (i0Var3.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? 67108864 : 33554432);
        if (i0Var3.Z(i3 & 1, (i3 & 38347923) != 38347922)) {
            j0 j0Var = (j0) i0Var3.k(k0.f44780a);
            androidx.compose.foundation.shape.f fVarD = androidx.compose.foundation.shape.g.d(kotlin.jvm.internal.m.j(i0Var3, j0Var.f44775e), kotlin.jvm.internal.m.j(i0Var3, j0Var.f44775e), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarJ = com.swiggy.gandalf.widgets.v2.h.j(i0Var3, androidx.compose.ui.draw.n.a(n2.e(nVar2, 1.0f), fVarD), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2);
            a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var3, 0);
            int iHashCode = Long.hashCode(i0Var3.T);
            androidx.compose.runtime.internal.k kVarM = i0Var3.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var3, qVarJ);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function8 = androidx.compose.ui.node.f.b;
            i0Var3.n0();
            if (i0Var3.S) {
                i0Var3.l(function8);
            } else {
                i0Var3.w0();
            }
            Function2 function9 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var3, a0VarA, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var3, kVarM, function10);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function11 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var3, numValueOf, function11);
            Function1 function12 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var3, function12);
            Function2 function13 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var3, qVarD, function13);
            androidx.compose.foundation.layout.e eVar2 = androidx.compose.foundation.layout.k.f3589e;
            if (!z || yVar == null) {
                r13 = 0;
                i0Var3.j0(2098677901);
                f2 = 1.0f;
                eVar = eVar2;
                y yVar2 = new y(new in.swiggy.android.dls.compose.superbutton.o(null), in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, in.swiggy.android.composer.d.login), (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function0, 1792);
                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                nVar = nVar2;
                in.swiggy.android.instamart_widgets.di.b.i(yVar2, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 5), null, null, null, null, i0Var3, 0, 60);
                i0 i0Var4 = i0Var3;
                i0Var4.s(false);
                i0Var2 = i0Var4;
            } else {
                i0Var3.j0(2097441342);
                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                in.swiggy.android.instamart_widgets.di.b.i(yVar, androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 5), null, null, null, null, i0Var3, (i3 >> 18) & 14, 60);
                androidx.compose.ui.q qVarE = n2.e(nVar2, 1.0f);
                i2 i2VarA = g2.a(eVar2, androidx.compose.ui.b.f6887j, i0Var3, 6);
                int iHashCode2 = Long.hashCode(i0Var3.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var3.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var3, qVarE);
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function8);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(i0Var3, i2VarA, function9);
                androidx.compose.runtime.j.r(i0Var3, kVarM2, function10);
                androidx.activity.a.u(iHashCode2, i0Var3, function11, i0Var3, function12);
                androidx.compose.runtime.j.r(i0Var3, qVarD2, function13);
                Object objU = i0Var3.U();
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (objU == w0Var) {
                    objU = new in.swiggy.android.accounts.components.ui.header.e(7);
                    i0Var3.t0(objU);
                }
                Function1 function14 = (Function1) objU;
                boolean z3 = ((i3 & 14) == 4) | ((i3 & 29360128) == 8388608);
                Object objU2 = i0Var3.U();
                if (z3 || objU2 == w0Var) {
                    z2 = false;
                    objU2 = new h(function4, function0, 0);
                    i0Var3.t0(objU2);
                } else {
                    z2 = false;
                }
                androidx.compose.ui.viewinterop.g.a(function14, null, (Function1) objU2, i0Var3, 6, 2);
                i0Var3.s(true);
                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                com.google.android.gms.dynamite.f.p0(i0Var3).getClass();
                androidx.camera.core.impl.utils.p.d(androidx.compose.foundation.layout.k.o(nVar2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 5), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var3, 0);
                i0Var3.s(z2);
                eVar = eVar2;
                f2 = 1.0f;
                i0Var2 = i0Var3;
                nVar = nVar2;
                r13 = z2;
            }
            androidx.compose.ui.q qVarE2 = n2.e(nVar, f2);
            function5 = function1;
            function6 = function2;
            function7 = function3;
            z2.c(qVarE2, eVar, null, null, 0, 0, androidx.compose.runtime.internal.g.d(-1046785727, new i(r13, function5, function7, function6), i0Var2), i0Var2, 1572918, 60);
            i0Var2.s(true);
            i0Var = i0Var2;
        } else {
            function5 = function1;
            i0Var3.c0();
            i0Var = i0Var3;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.v(function0, function5, function6, function7, z, yVar, function4, i2);
        }
    }

    public static final void d(Function0 function0, IconColor iconColor, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-503427216);
        int i3 = (i0Var.i(function0) ? 32 : 16) | i2 | (i0Var.e(iconColor.ordinal()) ? 256 : 128);
        int i4 = 3;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48650d;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_24dp);
                in.swiggy.android.feature.egregiouscart.d.f48650d = bVar;
            }
            androidx.compose.ui.q qVarM = z2.m(androidx.compose.foundation.layout.w.f3660a.a(androidx.compose.ui.n.b, androidx.compose.ui.b.f6879a));
            i0Var.j0(1043118094);
            androidx.compose.runtime.z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (d0) i0Var.k(z2Var), 1043118094, z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarD = in.swiggy.android.composer.utils.a.d(androidx.compose.foundation.layout.k.o(qVarM, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), "account_logged_out_back_button");
            Object objU = i0Var.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = new in.swiggy.android.accounts.components.ui.header.e(6);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarD, false, (Function1) objU);
            boolean z = (i3 & 112) == 32;
            Object objU2 = i0Var.U();
            if (z || objU2 == w0Var) {
                objU2 = new d(2, function0);
                i0Var.t0(objU2);
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, in.swiggy.android.widgetlist.menufooter.di.a.F(qVarB, (Function0) objU2), iconColor, false, i0Var, 48 | ((i3 << 3) & 7168), 16);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.s(function0, iconColor, i2, i4);
        }
    }

    public static final void e(float f2, int i2, int i3, androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1990315551);
        int i4 = (i0Var.e(i2) ? 4 : 2) | i3 | (i0Var.d(f2) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.q qVarG = n2.g(n2.e(androidx.compose.ui.n.b, 1.0f), f2);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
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
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i2, i0Var, i4 & 14), null, n2.f3607c, null, androidx.compose.ui.layout.o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new b(i2, f2, i3);
        }
    }

    public static final void f(androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1621440114);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            androidx.compose.ui.q qVarE = n2.e(androidx.compose.ui.n.b, 1.0f);
            i0Var.j0(1043118094);
            d0 d0Var = (d0) i0Var.k(e0.f44707a);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, qVarE);
            i0Var.j0(468356887);
            w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.foundation.layout.r.a(n2.g(androidx.compose.foundation.p.d(qVarM, wVar.m1(), androidx.compose.ui.graphics.i0.b), 1.0f), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.header.f(i2, 5);
        }
    }

    public static final void g(int i2, int i3, androidx.compose.runtime.m mVar, String str, Function0 function0) {
        int i4;
        i0 i0Var = (i0) mVar;
        i0Var.l0(1189543226);
        if ((i3 & 6) == 0) {
            i4 = (i0Var.e(i2) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= i0Var.i(function0) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            boolean z = (i4 & 896) == 256;
            Object objU = i0Var.U();
            if (z || objU == androidx.compose.runtime.l.f6605a) {
                objU = new d(1, function0);
                i0Var.t0(objU);
            }
            androidx.compose.ui.q qVarF = in.swiggy.android.widgetlist.menufooter.di.a.F(qVarE, (Function0) objU);
            i0Var.j0(1043118094);
            androidx.compose.runtime.z2 z2Var = e0.f44707a;
            d0 d0Var = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var.getClass();
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(qVarF, 16.0f);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3591g, fVar, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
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
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            int i5 = i4;
            i2 i2VarA2 = g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i2, i0Var, i5 & 14), null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 124);
            TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
            TextColor textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
            i0Var.j0(1043118094);
            d0 d0Var2 = (d0) i0Var.k(z2Var);
            i0Var.s(false);
            d0Var2.getClass();
            x.g(str, textStyleV2, textColor, androidx.compose.foundation.layout.k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 0, null, 0, false, null, false, null, null, null, i0Var, ((i5 >> 3) & 14) | 432, 0, 8176);
            i0Var.s(true);
            in.swiggy.android.dls.icon.compose.b bVar = androidx.transition.h.f12101d;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_right_12dp);
                androidx.transition.h.f12101d = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, null, null, IconColor.TEXT_COLOR_LOW_EMPHASIS, false, i0Var, 3120, 20);
            i0Var = i0Var;
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e(i2, str, function0, i3, 0);
        }
    }

    public static final void h(boolean z, Function0 function0, Function0 function1, String str, Function0 function2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        androidx.compose.ui.q qVar2;
        boolean z2;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1277896324);
        int i3 = i2 | (i0Var2.h(z) ? 4 : 2) | (i0Var2.i(function0) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128) | (i0Var2.g(str) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(function2) ? 16384 : 8192) | 196608;
        if (i0Var2.Z(i3 & 1, (74899 & i3) != 74898)) {
            androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarK = z2.k(androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.j(i0Var2, n2.e(nVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 48.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            a0 a0VarA = z.a(dVar, eVar, i0Var2, 48);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function3 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function8);
            com.google.android.gms.dynamite.f.c0(i0Var2).getClass();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
            androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.f(androidx.compose.foundation.p.d(androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.j(i0Var2, n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 1), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 7), com.google.android.gms.dynamite.f.b0(i0Var2).l1(), fVarB), 1.0f, com.google.android.gms.dynamite.f.b0(i0Var2).l1(), fVarB), fVarB);
            a0 a0VarA2 = z.a(dVar, androidx.compose.ui.b.f6890m, i0Var2, 0);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarA);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function3);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, function4);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var2, function6, i0Var2, function7);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function8);
            if (z) {
                i0Var2.j0(287512191);
                g(in.swiggy.android.composer.c.ic_offers, (i3 << 3) & 896, i0Var2, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.offers_label), function0);
                z2 = false;
                f(i0Var2, 0);
            } else {
                z2 = false;
                i0Var2.j0(269703218);
            }
            i0Var2.s(z2);
            g(in.swiggy.android.composer.c.ic_feedback, i3 & 896, i0Var2, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.feedback_label), function1);
            i0Var2.s(true);
            TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_REGULAR;
            boolean z3 = z2;
            TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            androidx.compose.ui.q qVarThen = androidx.compose.foundation.layout.k.o(n2.i(1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 7).then(new b1(eVar));
            boolean z4 = (57344 & i3) == 16384 ? true : z3;
            Object objU = i0Var2.U();
            if (z4 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new v1(27, function2);
                i0Var2.t0(objU);
            }
            x.g(str, textStyleV2, textColor, in.swiggy.android.widgetlist.menufooter.di.a.F(qVarThen, (Function0) objU), 0, new androidx.compose.ui.text.style.j(3), 3, false, null, false, null, null, null, i0Var2, ((i3 >> 9) & 14) | 1573296, 0, 8080);
            i0Var = i0Var2;
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new a(z, function0, function1, str, function2, qVar2, i2);
        }
    }
}
