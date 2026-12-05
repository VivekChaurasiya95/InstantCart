package in.swiggy.android.composer.feature.deliveryInstructions.ui;

import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.i1;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.layout.z2;
import androidx.compose.foundation.lazy.s;
import androidx.compose.foundation.p;
import androidx.compose.material.c0;
import androidx.compose.material.d0;
import androidx.compose.material.l0;
import androidx.compose.material.r5;
import androidx.compose.material.s5;
import androidx.compose.material.t;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import com.google.android.gms.ads.y;
import com.google.android.play.core.splitinstall.o;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.dls.compose.theme.k0;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f37871a = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(22), false, 493997804);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [int] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v40 */
    public static final void a(y2 y2Var, final y2 y2Var2, final y2 y2Var3, y2 y2Var4, y2 y2Var5, y2 y2Var6, final in.swiggy.android.composer.feature.deliveryInstructions.data.f fVar, Function0 function0, final Function1 function1, final Function2 function2, final Function0 function3, final ThemeType themeType, m mVar, int i2) {
        ThemeType themeType2;
        y2 y2Var7;
        boolean z;
        String str;
        ?? r11;
        ?? r3;
        ThemeColorMode themeColorMode;
        y2Var2.getClass();
        y2Var3.getClass();
        fVar.getClass();
        function1.getClass();
        function2.getClass();
        themeType.getClass();
        ?? r0 = (i0) mVar;
        r0.l0(-2095767202);
        int i3 = i2 | (r0.g(y2Var) ? 4 : 2) | (r0.g(y2Var2) ? 32 : 16) | (r0.g(y2Var3) ? 256 : 128) | (r0.g(y2Var4) ? Barcode.FORMAT_PDF417 : 1024) | (r0.g(y2Var5) ? 16384 : 8192) | (r0.g(y2Var6) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (r0.g(fVar) ? 1048576 : 524288) | (r0.i(function0) ? 8388608 : 4194304) | (r0.i(function1) ? 67108864 : 33554432) | (r0.i(function2) ? 536870912 : 268435456);
        int i4 = (r0.i(function3) ? (char) 4 : (char) 2) | (r0.e(themeType.ordinal()) ? SafeJsonPrimitive.NULL_CHAR : (char) 16);
        if (r0.Z(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 19) == 18) ? false : true)) {
            WeakHashMap weakHashMap = androidx.compose.foundation.layout.y2.v;
            q qVarK = z2.k(k.o(n2.f3607c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z2.h(com.moengage.core.internal.utils.a.q(r0).f3698g, r0).d(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13));
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(r0.T);
            androidx.compose.runtime.internal.k kVarM = r0.m();
            q qVarD = j.d(r0, qVarK);
            g.N0.getClass();
            Function0 function4 = androidx.compose.ui.node.f.b;
            r0.n0();
            if (r0.S) {
                r0.l(function4);
            } else {
                r0.w0();
            }
            Function2 function5 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(r0, z0VarD, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(r0, kVarM, function6);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function7 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(r0, numValueOf, function7);
            Function1 function8 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(r0, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(r0, qVarD, function9);
            if (y2Var5 == null) {
                r0.j0(-10948791);
                r0.s(false);
                z = false;
            } else {
                r0.j0(-10948790);
                in.swiggy.android.composer.feature.deliveryInstructions.data.b bVar = (in.swiggy.android.composer.feature.deliveryInstructions.data.b) y2Var5.getValue();
                if (bVar == null || !bVar.f37859a) {
                    z = false;
                    r0.j0(67015094);
                } else {
                    r0.j0(70196531);
                    in.swiggy.android.composer.feature.deliveryInstructions.data.b bVar2 = (in.swiggy.android.composer.feature.deliveryInstructions.data.b) y2Var5.getValue();
                    if (bVar2 == null || (str = bVar2.b) == null) {
                        str = "";
                    }
                    z = false;
                    o.g(str, r0, 0);
                }
                r0.s(z);
                r0.s(z);
            }
            in.swiggy.android.composer.feature.deliveryInstructions.data.c cVar = y2Var6 != null ? (in.swiggy.android.composer.feature.deliveryInstructions.data.c) y2Var6.getValue() : null;
            if (cVar == null) {
                r0.j0(-10764434);
                r0.s(z);
                r11 = z;
            } else {
                r0.j0(-10764433);
                r11 = 0;
                com.google.common.util.concurrent.c.b(cVar.f37860a, cVar.b, r0, 0);
                r0.s(false);
            }
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, r0, r11);
            int iHashCode2 = Long.hashCode(r0.T);
            androidx.compose.runtime.internal.k kVarM2 = r0.m();
            n nVar = n.b;
            q qVarD2 = j.d(r0, nVar);
            r0.n0();
            if (r0.S) {
                r0.l(function4);
            } else {
                r0.w0();
            }
            androidx.compose.runtime.j.r(r0, a0VarA, function5);
            androidx.compose.runtime.j.r(r0, kVarM2, function6);
            androidx.activity.a.u(iHashCode2, r0, function7, r0, function8);
            r1 r1VarH = h.h(r0, qVarD2, function9, 1.0f, true);
            boolean z2 = ((i3 & 1879048192) == 536870912) | ((i4 & 14) == 4) | ((i3 & 896) == 256) | ((i4 & 112) == 32) | ((234881024 & i3) == 67108864) | ((3670016 & i3) == 1048576) | ((i3 & 112) == 32);
            Object objU = r0.U();
            if (z2 || objU == l.f6605a) {
                Function1 function10 = new Function1() { // from class: in.swiggy.android.composer.feature.deliveryInstructions.ui.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                        lVar.getClass();
                        Function0 function11 = function3;
                        y2 y2Var8 = y2Var3;
                        ThemeType themeType3 = themeType;
                        androidx.compose.foundation.lazy.l.m(lVar, null, new androidx.compose.runtime.internal.f(new in.swiggy.address.formV2.ui.c(function11, y2Var8, themeType3, function1, fVar), true, -537674515), 3);
                        List list = (List) y2Var2.getValue();
                        if (list == null) {
                            list = EmptyList.f87280a;
                        }
                        lVar.n(list.size(), null, new in.swiggy.address.ui.editaddressV2.j(list, 4), new androidx.compose.runtime.internal.f(new in.swiggy.address.ui.editaddressV2.k(list, themeType3, function2, 3), true, 2039820996));
                        return Unit.f87273a;
                    }
                };
                themeType2 = themeType;
                r0.t0(function10);
                objU = function10;
            } else {
                themeType2 = themeType;
            }
            s.a(r1VarH, null, null, null, null, null, false, null, (Function1) objU, r0, 0, 510);
            if ((y2Var4 != null ? (in.swiggy.android.composer.feature.deliveryInstructions.data.a) y2Var4.getValue() : null) == null) {
                r0.j0(267856177);
                if (themeType2 == ThemeType.INSTAMART_LIGHT) {
                    themeColorMode = ThemeColorMode.InstamartLight;
                } else {
                    themeColorMode = themeType2 == ThemeType.TOING ? ThemeColorMode.TOING : ThemeColorMode.Light;
                }
                y2Var7 = y2Var;
                com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(2028408914, new in.swiggy.android.compose.instamart.giftcard.customization.ui.g(y2Var7, function0), r0), r0, 48);
                r3 = 0;
            } else {
                r3 = 0;
                y2Var7 = y2Var;
                r0.j0(261716224);
            }
            r0.s(r3);
            r0.s(true);
            in.swiggy.android.composer.feature.deliveryInstructions.data.a aVar = y2Var4 != null ? (in.swiggy.android.composer.feature.deliveryInstructions.data.a) y2Var4.getValue() : null;
            if (aVar == null) {
                r0.j0(-7426323);
            } else {
                r0.j0(-7426322);
                com.payu.otpparser.d.u(aVar, w.f3660a.a(nVar, androidx.compose.ui.b.f6885h), r0, r3);
            }
            r0.s(r3);
            r0.s(true);
        } else {
            themeType2 = themeType;
            y2Var7 = y2Var;
            r0.c0();
        }
        y1 y1VarW = r0.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.rating.compose.screen.h(y2Var7, y2Var2, y2Var3, y2Var4, y2Var5, y2Var6, fVar, function0, function1, function2, function3, themeType2, i2);
        }
    }

    public static final void b(in.swiggy.android.composer.feature.deliveryInstructions.data.d dVar, ThemeType themeType, Function1 function1, m mVar, int i2) {
        Function1 function2;
        ThemeType themeType2;
        String strA;
        int i3;
        ThemeColorMode themeColorMode;
        themeType.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-520674118);
        int i4 = i2 | (i0Var.g(dVar) ? 4 : 2) | (i0Var.e(themeType.ordinal()) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            boolean zT = StringsKt.T(dVar.f37862c);
            boolean z = dVar.f37863d;
            String str = (!zT || z) ? dVar.b : dVar.f37861a;
            String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.delivery_instruction_d2r);
            boolean z2 = (i4 & 896) == 256;
            Object objU = i0Var.U();
            if (z2 || objU == l.f6605a) {
                objU = new in.swiggy.address.formV2.ui.common.d(19, function1);
                i0Var.t0(objU);
            }
            n nVar = n.b;
            q qVarK = k.k(p.k(nVar, false, strA2, null, null, (Function0) objU, 13), 16.0f);
            i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarK);
            g.N0.getClass();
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
            p.a(coil.compose.b.h(str, i0Var, 0), "", n2.s(n2.g(nVar, 28.0f), 28.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 432, 120);
            q qVarH = a1.h(1.0f, k.o(nVar, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), true);
            a0 a0VarA = z.a(k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarH);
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
            if (zT) {
                i0Var.j0(-978030155);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.delivery_instruction_add_d2r);
                i0Var.s(false);
            } else {
                i0Var.j0(-978032431);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.composer.d.delivery_instruction_d2r);
                i0Var.s(false);
            }
            androidx.compose.runtime.z2 z2Var = d0.f5512a;
            long jD = ((c0) i0Var.k(z2Var)).d();
            androidx.compose.runtime.z2 z2Var2 = s5.b;
            in.swiggy.android.commons.utils.c.p(strA, null, jD, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, ((r5) i0Var.k(z2Var2)).f5932i, false, i0Var, 0, 0, 196602);
            i0Var = i0Var;
            if (zT) {
                i3 = -256923134;
                i0Var.j0(-256923134);
            } else {
                i0Var.j0(-253923946);
                i3 = -256923134;
                in.swiggy.android.commons.utils.c.p(dVar.f37862c, y.j(k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 2.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), 0.7f), ((c0) i0Var.k(z2Var)).d(), 0L, null, 0L, null, 0L, 0, false, 0, 0, null, ((r5) i0Var.k(z2Var2)).f5933j, false, i0Var, 48, 0, 196600);
                i0Var = i0Var;
            }
            i0Var.s(false);
            if (z) {
                i0Var.j0(-253498347);
                themeType2 = themeType;
                if (themeType2 == ThemeType.INSTAMART_LIGHT) {
                    themeColorMode = ThemeColorMode.InstamartLight;
                } else {
                    themeColorMode = themeType2 == ThemeType.TOING ? ThemeColorMode.TOING : ThemeColorMode.Light;
                }
                function2 = function1;
                com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(115023545, new j0(8, function2, themeType2), i0Var), i0Var, 48);
            } else {
                themeType2 = themeType;
                function2 = function1;
                i0Var.j0(i3);
            }
            i0Var.s(false);
            i0Var.s(true);
            p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.ic_right_mark, i0Var, 0), "", k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            i0Var.s(true);
        } else {
            function2 = function1;
            themeType2 = themeType;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.e(dVar, themeType2, function2, i2, 1);
        }
    }

    public static final void c(m mVar, int i2) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(-914117356);
        if (i0Var.Z(i2 & 1, i2 != 0)) {
            androidx.compose.material.l.d(k.n(n.b, 16.0f, 7.0f, 16.0f, 7.0f), in.swiggy.android.composer.feature.deliveryInstructions.a.f37856a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 48, 12);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new yf(i2, 11);
        }
    }

    public static final void d(y2 y2Var, Function0 function0, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(282947324);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(y2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function0) ? 32 : 16;
        }
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            in.swiggy.android.dls.compose.theme.j0 j0Var = (in.swiggy.android.dls.compose.theme.j0) i0Var.k(k0.f44780a);
            q qVarO = k.o(n2.e(n.b, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 32.0f, 2);
            boolean zE = y2Var != null ? Intrinsics.e(y2Var.getValue(), Boolean.TRUE) : false;
            l0 l0VarB = t.b(438, i0Var, 24);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.material.l.a(function0, qVarO, zE, l0VarB, androidx.compose.foundation.shape.g.b(kotlin.jvm.internal.m.j(i0Var, j0Var.f44774d)), t.a(wVar.I(), androidx.compose.ui.graphics.i0.c(3959422975L), androidx.compose.ui.graphics.i0.c(4293059303L), androidx.compose.ui.graphics.i0.b(1929512460), i0Var, 3504, 0), k.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 5), f37871a, i0Var, 905969664 | ((i3 >> 3) & 14), 72);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new i1(y2Var, function0, i2, 27);
        }
    }

    public static final void e(String str, ThemeType themeType, m mVar, int i2) {
        themeType.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-101368899);
        int i3 = (i0Var.g(str) ? 4 : 2) | i2 | (i0Var.e(themeType.ordinal()) ? 32 : 16);
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            Object objU = i0Var.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = androidx.compose.runtime.t.p(Boolean.FALSE);
                i0Var.t0(objU);
            }
            h1 h1Var = (h1) objU;
            if (((Boolean) h1Var.getValue()).booleanValue()) {
                i0Var.j0(-520068283);
            } else {
                i0Var.j0(-518614104);
                long jV0 = ((long) ((int) ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).v0(120.0f))) & 4294967295L;
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new androidx.compose.foundation.lazy.o(22, h1Var);
                    i0Var.t0(objU2);
                }
                in.swiggy.android.composer.common.w.a(null, jV0, (Function0) objU2, null, androidx.compose.runtime.internal.g.d(1789559890, new f(themeType, str, i4), i0Var), i0Var, 24960, 9);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new f(str, themeType, i2);
        }
    }
}
