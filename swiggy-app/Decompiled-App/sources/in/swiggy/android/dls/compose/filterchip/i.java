package in.swiggy.android.dls.compose.filterchip;

import android.view.View;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.z2;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import com.facebook.internal.x;
import defpackage.w;
import in.swiggy.android.compose.screen.host.qa;
import in.swiggy.android.compose.search.result.l0;
import in.swiggy.android.composer.feature.referral.ui.t;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.p;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44261a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f44262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f44263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f44264e;

    public /* synthetic */ i(boolean z, Object obj, Object obj2, Object obj3, int i2) {
        this.f44261a = i2;
        this.b = z;
        this.f44262c = obj;
        this.f44263d = obj2;
        this.f44264e = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0030  */
    /* JADX WARN: Code duplicated, block: B:12:0x0049  */
    /* JADX WARN: Code duplicated, block: B:13:0x004b  */
    /* JADX WARN: Code duplicated, block: B:16:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:17:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:25:0x00df  */
    /* JADX WARN: Code duplicated, block: B:27:0x0146  */
    /* JADX WARN: Code duplicated, block: B:30:0x0195  */
    /* JADX WARN: Code duplicated, block: B:31:0x019b  */
    /* JADX WARN: Code duplicated, block: B:36:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:42:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:45:0x0233  */
    /* JADX WARN: Code duplicated, block: B:46:0x0237  */
    /* JADX WARN: Code duplicated, block: B:51:0x0252  */
    /* JADX WARN: Code duplicated, block: B:53:0x028f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0299  */
    /* JADX WARN: Code duplicated, block: B:57:0x02a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:69:0x030b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0315  */
    /* JADX WARN: Code duplicated, block: B:73:0x032b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0371  */
    /* JADX WARN: Code duplicated, block: B:83:0x03af  */
    /* JADX WARN: Code duplicated, block: B:86:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:87:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:92:0x0418  */
    /* JADX WARN: Code duplicated, block: B:95:0x042c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v24 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String strA;
        boolean z;
        String strA2;
        i0 i0Var;
        boolean zG;
        Object objU;
        in.swiggy.android.dls.compose.filterchip.model.d dVar;
        boolean z2;
        boolean zG2;
        Object objU2;
        int iHashCode;
        Function0 function0;
        Function2 function2;
        n nVar;
        i0 i0Var2;
        boolean z3;
        float f2;
        in.swiggy.android.dls.compose.filterchip.dropdown.h hVar;
        in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar;
        Function0 function1;
        int iHashCode2;
        Function0 function3;
        Function2 function4;
        Function2 function5;
        Function2 function6;
        Function2 function7;
        in.swiggy.android.widget.instamart.item.kit.marker.c cVar;
        boolean z4;
        ?? r13;
        float f3;
        Object objU3;
        int iHashCode3;
        Function0 function8;
        Function2 function9;
        boolean zI;
        Object objU4;
        int iHashCode4;
        int i2 = this.f44261a;
        Object obj3 = l.f6605a;
        Object obj4 = this.f44264e;
        Object obj5 = this.f44263d;
        Object obj6 = this.f44262c;
        switch (i2) {
            case 0:
                Haptic haptic = (Haptic) obj4;
                View view = (View) obj5;
                m mVar = (m) obj;
                in.swiggy.android.dls.compose.filterchip.model.d dVar2 = (in.swiggy.android.dls.compose.filterchip.model.d) obj6;
                if ((3 & ((Number) obj2).intValue()) == 2) {
                    i0 i0Var3 = (i0) mVar;
                    if (i0Var3.I()) {
                        i0Var3.c0();
                    } else {
                        strA = in.swiggy.android.widget.instamart.grid.di.a.A(mVar, p.inline_chip_accessibility_class_name);
                        z = this.b;
                        if (z) {
                            i0 i0Var4 = (i0) mVar;
                            i0Var4.j0(1754341881);
                            strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var4, p.inline_chip_accessibility_cta_clear_filter);
                            i0Var4.s(false);
                        } else {
                            i0 i0Var5 = (i0) mVar;
                            i0Var5.j0(1754345465);
                            strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var5, p.inline_chip_accessibility_cta_apply_filter);
                            i0Var5.s(false);
                        }
                        String str = strA2;
                        i0Var = (i0) mVar;
                        i0Var.j0(-1224400529);
                        zG = i0Var.g(dVar2) | i0Var.h(z) | i0Var.g(null) | i0Var.i(view) | i0Var.e(haptic.ordinal()) | i0Var.g(null);
                        objU = i0Var.U();
                        if (!zG || objU == obj3) {
                            dVar = dVar2;
                            z2 = z;
                            qa qaVar = new qa(dVar, z2, view, haptic, 2);
                            i0Var.t0(qaVar);
                            objU = qaVar;
                        } else {
                            dVar = dVar2;
                            z2 = z;
                        }
                        i0Var.s(false);
                        q qVarK = androidx.compose.foundation.p.k(n.b, false, str, null, null, (Function0) objU, 13);
                        i0Var.j0(-1633490746);
                        zG2 = i0Var.g(dVar) | i0Var.g(strA);
                        objU2 = i0Var.U();
                        if (zG2 || objU2 == obj3) {
                            objU2 = new l0(28, dVar, strA);
                            i0Var.t0(objU2);
                        }
                        i0Var.s(false);
                        q qVarB = n2.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.filter_chip_height), 1, r.a(qVarK, (Function1) objU2));
                        i2 i2VarA = g2.a(k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
                        iHashCode = Long.hashCode(i0Var.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var.m();
                        q qVarD = j.d(i0Var, qVarB);
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                        function2 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                            w.A(iHashCode, i0Var, iHashCode, function2);
                        }
                        androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                        in.swiggy.android.widget.griddishfirst.view.di.a.f(dVar, z2, i0Var, 6);
                        i0Var.j0(-331842727);
                        if (z2) {
                            in.swiggy.android.widget.griddishfirst.view.di.a.g(i0Var, 6);
                        }
                        i0Var.s(false);
                        i0Var.s(true);
                    }
                } else {
                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(mVar, p.inline_chip_accessibility_class_name);
                    z = this.b;
                    if (z) {
                        i0 i0Var6 = (i0) mVar;
                        i0Var6.j0(1754341881);
                        strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var6, p.inline_chip_accessibility_cta_clear_filter);
                        i0Var6.s(false);
                    } else {
                        i0 i0Var7 = (i0) mVar;
                        i0Var7.j0(1754345465);
                        strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var7, p.inline_chip_accessibility_cta_apply_filter);
                        i0Var7.s(false);
                    }
                    String str2 = strA2;
                    i0Var = (i0) mVar;
                    i0Var.j0(-1224400529);
                    zG = i0Var.g(dVar2) | i0Var.h(z) | i0Var.g(null) | i0Var.i(view) | i0Var.e(haptic.ordinal()) | i0Var.g(null);
                    objU = i0Var.U();
                    if (zG) {
                        dVar = dVar2;
                        z2 = z;
                        qa qaVar2 = new qa(dVar, z2, view, haptic, 2);
                        i0Var.t0(qaVar2);
                        objU = qaVar2;
                    } else {
                        dVar = dVar2;
                        z2 = z;
                        qa qaVar3 = new qa(dVar, z2, view, haptic, 2);
                        i0Var.t0(qaVar3);
                        objU = qaVar3;
                    }
                    i0Var.s(false);
                    q qVarK2 = androidx.compose.foundation.p.k(n.b, false, str2, null, null, (Function0) objU, 13);
                    i0Var.j0(-1633490746);
                    zG2 = i0Var.g(dVar) | i0Var.g(strA);
                    objU2 = i0Var.U();
                    if (zG2) {
                        objU2 = new l0(28, dVar, strA);
                        i0Var.t0(objU2);
                    } else {
                        objU2 = new l0(28, dVar, strA);
                        i0Var.t0(objU2);
                    }
                    i0Var.s(false);
                    q qVarB2 = n2.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, kotlin.jvm.internal.m.j(i0Var, in.swiggy.android.dls.h.filter_chip_height), 1, r.a(qVarK2, (Function1) objU2));
                    i2 i2VarA2 = g2.a(k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
                    iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    q qVarD2 = j.d(i0Var, qVarB2);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, i2VarA2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                    function2 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        w.A(iHashCode, i0Var, iHashCode, function2);
                    } else {
                        w.A(iHashCode, i0Var, iHashCode, function2);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                    in.swiggy.android.widget.griddishfirst.view.di.a.f(dVar, z2, i0Var, 6);
                    i0Var.j0(-331842727);
                    if (z2) {
                        in.swiggy.android.widget.griddishfirst.view.di.a.g(i0Var, 6);
                    }
                    i0Var.s(false);
                    i0Var.s(true);
                }
                break;
            default:
                m mVar2 = (m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var8 = (i0) mVar2;
                    if (i0Var8.I()) {
                        i0Var8.c0();
                    } else {
                        androidx.compose.ui.e eVar = androidx.compose.ui.b.n;
                        IntrinsicSize intrinsicSize = IntrinsicSize.Max;
                        nVar = n.b;
                        q qVarI = n1.i(nVar, intrinsicSize);
                        i0Var2 = (i0) mVar2;
                        i0Var2.j0(-176396664);
                        z3 = this.b;
                        if (z3) {
                            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            i0Var2.j0(1043118094);
                            d0 d0Var = (d0) i0Var2.k(e0.f44707a);
                            i0Var2.s(false);
                            d0Var.getClass();
                            f2 = 8.0f;
                        }
                        i0Var2.s(false);
                        q qVarN = androidx.compose.foundation.p.n(k.o(qVarI, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, 3);
                        hVar = (in.swiggy.android.dls.compose.filterchip.dropdown.h) obj6;
                        aVar = (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) obj5;
                        function1 = (Function0) obj4;
                        a0 a0VarA = z.a(k.f3587c, eVar, i0Var2, 48);
                        iHashCode2 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                        q qVarD3 = j.d(i0Var2, qVarN);
                        androidx.compose.ui.node.g.N0.getClass();
                        function3 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function3);
                        } else {
                            i0Var2.w0();
                        }
                        function4 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var2, a0VarA, function4);
                        function5 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var2, kVarM3, function5);
                        function6 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iHashCode2))) {
                            w.A(iHashCode2, i0Var2, iHashCode2, function6);
                        }
                        function7 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var2, qVarD3, function7);
                        com.payu.otpparser.d.r(hVar, aVar, function1, i0Var2, 0);
                        com.payu.otpparser.d.f(hVar, aVar, i0Var2, 0);
                        cVar = hVar.f44228a;
                        z4 = cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.d;
                        i0Var2.j0(-109383837);
                        if (z4) {
                            i0Var2.j0(1043118094);
                            z2 z2Var = e0.f44707a;
                            d0 d0Var2 = (d0) i0Var2.k(z2Var);
                            i0Var2.s(false);
                            d0Var2.getClass();
                            q qVarE = n2.e(n2.g(k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 1.0f);
                            i0Var2.j0(468356887);
                            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var2.s(false);
                            androidx.compose.foundation.layout.r.a(in.swiggy.android.feature.logout.a.d(androidx.compose.foundation.p.d(qVarE, wVar.w1(), androidx.compose.ui.graphics.i0.b), "dropdown_popup_action_button_divider"), i0Var2, 0);
                            i0Var2.j0(1849434622);
                            objU3 = i0Var2.U();
                            if (objU3 == obj3) {
                                objU3 = androidx.camera.camera2.internal.l.e(i0Var2);
                            }
                            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU3;
                            i0Var2.s(false);
                            q qVarE2 = n2.e(nVar, 1.0f);
                            i0Var2.j0(1043118094);
                            d0 d0Var3 = (d0) i0Var2.k(z2Var);
                            i0Var2.s(false);
                            d0Var3.getClass();
                            q qVarM = k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 1, qVarE2);
                            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6879a;
                            z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
                            iHashCode3 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                            q qVarD4 = j.d(i0Var2, qVarM);
                            i0Var2.n0();
                            if (i0Var2.S) {
                                function8 = function3;
                                i0Var2.l(function8);
                            } else {
                                function8 = function3;
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD, function4);
                            androidx.compose.runtime.j.r(i0Var2, kVarM4, function5);
                            if (i0Var2.S && Intrinsics.e(i0Var2.U(), Integer.valueOf(iHashCode3))) {
                                function9 = function6;
                            } else {
                                function9 = function6;
                                w.A(iHashCode3, i0Var2, iHashCode3, function9);
                            }
                            androidx.compose.runtime.j.r(i0Var2, qVarD4, function7);
                            q qVarG = n2.g(n2.e(nVar, 1.0f), 33.5f);
                            androidx.compose.ui.semantics.k kVar = new androidx.compose.ui.semantics.k(0);
                            i0Var2.j0(-1746271574);
                            zI = i0Var2.i(aVar) | i0Var2.i(hVar) | i0Var2.g(function1);
                            objU4 = i0Var2.U();
                            if (zI || objU4 == obj3) {
                                objU4 = new t(aVar, hVar, function1);
                                i0Var2.t0(objU4);
                            }
                            i0Var2.s(false);
                            q qVarD5 = in.swiggy.android.feature.logout.a.d(androidx.compose.foundation.p.i(qVarG, lVar, null, false, null, kVar, (Function0) objU4, 12), "dropdown_popup_action_button");
                            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(gVar, false);
                            iHashCode4 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
                            q qVarD6 = j.d(i0Var2, qVarD5);
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function8);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD2, function4);
                            androidx.compose.runtime.j.r(i0Var2, kVarM5, function5);
                            if (i0Var2.S || !Intrinsics.e(i0Var2.U(), Integer.valueOf(iHashCode4))) {
                                w.A(iHashCode4, i0Var2, iHashCode4, function9);
                            }
                            androidx.compose.runtime.j.r(i0Var2, qVarD6, function7);
                            x.g(((in.swiggy.android.dls.compose.filterchip.dropdown.d) cVar).f44225d, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6882e), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
                            i0Var2.s(true);
                            i0Var2.s(true);
                            r13 = 0;
                        } else {
                            r13 = 0;
                        }
                        i0Var2.s(r13);
                        if (z4) {
                            i0Var2.j0(-109341151);
                            i0Var2.s(r13);
                            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else if (z3) {
                            i0Var2.j0(-109339611);
                            i0Var2.j0(1043118094);
                            com.swiggy.gandalf.widgets.v2.h.u(i0Var2, r13, (d0) i0Var2.k(e0.f44707a), r13);
                            f3 = 16.0f;
                        } else {
                            i0Var2.j0(-109338108);
                            i0Var2.j0(1043118094);
                            com.swiggy.gandalf.widgets.v2.h.u(i0Var2, r13, (d0) i0Var2.k(e0.f44707a), r13);
                            f3 = 24.0f;
                        }
                        androidx.compose.foundation.layout.r.a(n2.g(nVar, f3), i0Var2, r13);
                        i0Var2.s(true);
                    }
                } else {
                    androidx.compose.ui.e eVar2 = androidx.compose.ui.b.n;
                    IntrinsicSize intrinsicSize2 = IntrinsicSize.Max;
                    nVar = n.b;
                    q qVarI2 = n1.i(nVar, intrinsicSize2);
                    i0Var2 = (i0) mVar2;
                    i0Var2.j0(-176396664);
                    z3 = this.b;
                    if (z3) {
                        f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else {
                        i0Var2.j0(1043118094);
                        d0 d0Var4 = (d0) i0Var2.k(e0.f44707a);
                        i0Var2.s(false);
                        d0Var4.getClass();
                        f2 = 8.0f;
                    }
                    i0Var2.s(false);
                    q qVarN2 = androidx.compose.foundation.p.n(k.o(qVarI2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), false, 3);
                    hVar = (in.swiggy.android.dls.compose.filterchip.dropdown.h) obj6;
                    aVar = (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) obj5;
                    function1 = (Function0) obj4;
                    a0 a0VarA2 = z.a(k.f3587c, eVar2, i0Var2, 48);
                    iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM6 = i0Var2.m();
                    q qVarD7 = j.d(i0Var2, qVarN2);
                    androidx.compose.ui.node.g.N0.getClass();
                    function3 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function3);
                    } else {
                        i0Var2.w0();
                    }
                    function4 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, a0VarA2, function4);
                    function5 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM6, function5);
                    function6 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var2.S) {
                        w.A(iHashCode2, i0Var2, iHashCode2, function6);
                    } else {
                        w.A(iHashCode2, i0Var2, iHashCode2, function6);
                    }
                    function7 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD7, function7);
                    com.payu.otpparser.d.r(hVar, aVar, function1, i0Var2, 0);
                    com.payu.otpparser.d.f(hVar, aVar, i0Var2, 0);
                    cVar = hVar.f44228a;
                    z4 = cVar instanceof in.swiggy.android.dls.compose.filterchip.dropdown.d;
                    i0Var2.j0(-109383837);
                    if (z4) {
                        i0Var2.j0(1043118094);
                        z2 z2Var2 = e0.f44707a;
                        d0 d0Var5 = (d0) i0Var2.k(z2Var2);
                        i0Var2.s(false);
                        d0Var5.getClass();
                        q qVarE3 = n2.e(n2.g(k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), 1.0f);
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                        i0Var2.s(false);
                        androidx.compose.foundation.layout.r.a(in.swiggy.android.feature.logout.a.d(androidx.compose.foundation.p.d(qVarE3, wVar2.w1(), androidx.compose.ui.graphics.i0.b), "dropdown_popup_action_button_divider"), i0Var2, 0);
                        i0Var2.j0(1849434622);
                        objU3 = i0Var2.U();
                        if (objU3 == obj3) {
                            objU3 = androidx.camera.camera2.internal.l.e(i0Var2);
                        }
                        androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) objU3;
                        i0Var2.s(false);
                        q qVarE4 = n2.e(nVar, 1.0f);
                        i0Var2.j0(1043118094);
                        d0 d0Var6 = (d0) i0Var2.k(z2Var2);
                        i0Var2.s(false);
                        d0Var6.getClass();
                        q qVarM2 = k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 1, qVarE4);
                        androidx.compose.ui.g gVar2 = androidx.compose.ui.b.f6879a;
                        z0 z0VarD3 = androidx.compose.foundation.layout.r.d(gVar2, false);
                        iHashCode3 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM7 = i0Var2.m();
                        q qVarD8 = j.d(i0Var2, qVarM2);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            function8 = function3;
                            i0Var2.l(function8);
                        } else {
                            function8 = function3;
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD3, function4);
                        androidx.compose.runtime.j.r(i0Var2, kVarM7, function5);
                        if (i0Var2.S) {
                            function9 = function6;
                            w.A(iHashCode3, i0Var2, iHashCode3, function9);
                        } else {
                            function9 = function6;
                            w.A(iHashCode3, i0Var2, iHashCode3, function9);
                        }
                        androidx.compose.runtime.j.r(i0Var2, qVarD8, function7);
                        q qVarG2 = n2.g(n2.e(nVar, 1.0f), 33.5f);
                        androidx.compose.ui.semantics.k kVar2 = new androidx.compose.ui.semantics.k(0);
                        i0Var2.j0(-1746271574);
                        zI = i0Var2.i(aVar) | i0Var2.i(hVar) | i0Var2.g(function1);
                        objU4 = i0Var2.U();
                        if (zI) {
                            objU4 = new t(aVar, hVar, function1);
                            i0Var2.t0(objU4);
                        } else {
                            objU4 = new t(aVar, hVar, function1);
                            i0Var2.t0(objU4);
                        }
                        i0Var2.s(false);
                        q qVarD9 = in.swiggy.android.feature.logout.a.d(androidx.compose.foundation.p.i(qVarG2, lVar2, null, false, null, kVar2, (Function0) objU4, 12), "dropdown_popup_action_button");
                        z0 z0VarD4 = androidx.compose.foundation.layout.r.d(gVar2, false);
                        iHashCode4 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM8 = i0Var2.m();
                        q qVarD10 = j.d(i0Var2, qVarD9);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function8);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD4, function4);
                        androidx.compose.runtime.j.r(i0Var2, kVarM8, function5);
                        if (i0Var2.S) {
                            w.A(iHashCode4, i0Var2, iHashCode4, function9);
                        } else {
                            w.A(iHashCode4, i0Var2, iHashCode4, function9);
                        }
                        androidx.compose.runtime.j.r(i0Var2, qVarD10, function7);
                        x.g(((in.swiggy.android.dls.compose.filterchip.dropdown.d) cVar).f44225d, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.COLOR_PRIMARY, androidx.compose.foundation.layout.w.f3660a.a(nVar, androidx.compose.ui.b.f6882e), 0, null, 0, false, null, false, null, null, null, i0Var2, 432, 0, 8176);
                        i0Var2.s(true);
                        i0Var2.s(true);
                        r13 = 0;
                    } else {
                        r13 = 0;
                    }
                    i0Var2.s(r13);
                    if (z4) {
                        i0Var2.j0(-109341151);
                        i0Var2.s(r13);
                        f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    } else if (z3) {
                        i0Var2.j0(-109339611);
                        i0Var2.j0(1043118094);
                        com.swiggy.gandalf.widgets.v2.h.u(i0Var2, r13, (d0) i0Var2.k(e0.f44707a), r13);
                        f3 = 16.0f;
                    } else {
                        i0Var2.j0(-109338108);
                        i0Var2.j0(1043118094);
                        com.swiggy.gandalf.widgets.v2.h.u(i0Var2, r13, (d0) i0Var2.k(e0.f44707a), r13);
                        f3 = 24.0f;
                    }
                    androidx.compose.foundation.layout.r.a(n2.g(nVar, f3), i0Var2, r13);
                    i0Var2.s(true);
                }
                break;
        }
        return Unit.f87273a;
    }
}
