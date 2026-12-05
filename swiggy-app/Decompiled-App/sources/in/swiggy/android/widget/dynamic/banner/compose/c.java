package in.swiggy.android.widget.dynamic.banner.compose;

import android.content.Context;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.w;
import androidx.compose.foundation.layout.y;
import androidx.compose.material.b2;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.c0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.p;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import coil.request.i;
import coil.request.k;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.widget.grid.dish.first.compose.d0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.j0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.z;
import in.swiggy.android.widget.grid.dish.first.compose.l0;
import in.swiggy.android.widget.grid.dish.first.compose.s0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71064a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f71065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f71066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f71067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f71068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f71069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f71070h;

    public /* synthetic */ c(String str, Context context, androidx.compose.ui.graphics.painter.c cVar, Function0 function0, Function0 function1, p pVar, in.swiggy.android.dls.imageloading.e eVar) {
        this.f71064a = 0;
        this.f71066d = str;
        this.f71067e = context;
        this.f71068f = cVar;
        this.b = function0;
        this.f71065c = function1;
        this.f71069g = pVar;
        this.f71070h = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v50 */
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        k0 k0Var;
        int i2;
        n nVar;
        boolean z;
        ?? r15;
        k0 k0Var2;
        int i3;
        n nVar2;
        boolean z2;
        int i4 = this.f71064a;
        Function0 function0 = this.b;
        w wVar = w.f3660a;
        u0 u0Var = i0.b;
        androidx.compose.ui.n nVar3 = androidx.compose.ui.n.b;
        Object obj4 = this.f71070h;
        Object obj5 = l.f6605a;
        Object obj6 = this.f71069g;
        Object obj7 = this.f71068f;
        Object obj8 = this.f71067e;
        Object obj9 = this.f71066d;
        switch (i4) {
            case 0:
                String str = (String) obj9;
                Context context = (Context) obj8;
                androidx.compose.ui.graphics.painter.c cVar = (androidx.compose.ui.graphics.painter.c) obj7;
                p pVar = (p) obj6;
                in.swiggy.android.dls.imageloading.e eVar = (in.swiggy.android.dls.imageloading.e) obj4;
                y yVar = (y) obj;
                m mVar = (m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                yVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.i0) mVar).g(yVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    long j2 = yVar.b;
                    boolean zE = i0Var.e(androidx.compose.ui.unit.b.i(j2)) | i0Var.g(str) | i0Var.e(androidx.compose.ui.unit.b.h(j2));
                    Object objU = i0Var.U();
                    if (zE || objU == obj5) {
                        objU = eVar.b.b(androidx.compose.ui.unit.b.h(j2), androidx.compose.ui.unit.b.i(j2), str);
                        i0Var.t0(objU);
                    }
                    i iVar = new i(context);
                    iVar.f13340c = (String) objU;
                    iVar.d(true);
                    k kVarB = iVar.b();
                    k0 k0Var3 = n2.f3607c;
                    boolean zG = i0Var.g(function0);
                    Object objU2 = i0Var.U();
                    if (zG || objU2 == obj5) {
                        objU2 = new b2(21, function0);
                        i0Var.t0(objU2);
                    }
                    Function1 function1 = (Function1) objU2;
                    Function0 function2 = this.f71065c;
                    boolean zG2 = i0Var.g(function2);
                    Object objU3 = i0Var.U();
                    if (zG2 || objU3 == obj5) {
                        objU3 = new b2(22, function2);
                        i0Var.t0(objU3);
                    }
                    coil.compose.l.b(kVarB, null, k0Var3, cVar, cVar, null, function1, (Function1) objU3, null, pVar, null, i0Var, 37296, 0, 14944);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                j0 j0Var = (j0) obj9;
                androidx.compose.foundation.shape.f fVar = (androidx.compose.foundation.shape.f) obj8;
                Function0 function3 = (Function0) obj7;
                Function0 function4 = (Function0) obj6;
                y yVar2 = (y) obj;
                m mVar2 = (m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                yVar2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((androidx.compose.runtime.i0) mVar2).g(yVar2) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    String str2 = j0Var.p;
                    if (StringsKt.T(str2)) {
                        str2 = j0Var.f72188a;
                    }
                    String str3 = j0Var.b;
                    if (StringsKt.T(str3)) {
                        str3 = null;
                    }
                    ArrayList arrayListS = CollectionsKt.S(a0.j(str2, str3));
                    ArrayList arrayList = new ArrayList();
                    for (Object obj10 : arrayListS) {
                        if (!StringsKt.T((String) obj10)) {
                            arrayList.add(obj10);
                        }
                    }
                    String strB0 = CollectionsKt.b0(arrayList, ", ", null, null, null, 62);
                    k0 k0Var4 = n2.f3607c;
                    q qVarA = androidx.compose.ui.draw.n.a(in.swiggy.android.widget.compose.kit.e.j(k0Var4, "food_image"), fVar);
                    boolean zG3 = i0Var2.g(strB0);
                    Object objU4 = i0Var2.U();
                    if (zG3 || objU4 == obj5) {
                        objU4 = new in.swiggy.android.header_widget.c(strB0, 16);
                        i0Var2.t0(objU4);
                    }
                    d0.f(j0Var, in.swiggy.android.widget.compose.kit.e.e(qVarA.then(r.b(nVar3, true, (Function1) objU4)), new androidx.compose.ui.semantics.k(0), function0), i0Var2, 0);
                    i0Var2.j0(-487657099);
                    i0Var2.s(false);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(k0Var4, fVar), com.moengage.pushbase.a.W(a0.j(new androidx.compose.ui.graphics.a0(com.google.android.gms.dynamite.f.b0(i0Var2).L0()), new androidx.compose.ui.graphics.a0(com.google.android.gms.dynamite.f.b0(i0Var2).L0()), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.1f, com.google.android.gms.dynamite.f.b0(i0Var2).x(), 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.6f, com.google.android.gms.dynamite.f.b0(i0Var2).x(), 14)), new androidx.compose.ui.graphics.a0(com.google.android.gms.dynamite.f.b0(i0Var2).K0()), new androidx.compose.ui.graphics.a0(com.google.android.gms.dynamite.f.b0(i0Var2).x())), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var2, 0);
                    i0Var2.j0(-486768577);
                    i0Var2.s(false);
                    d0.e(j0Var, this.f71065c, function3, function4, k0Var4, i0Var2, 24576);
                    i0Var2.j0(-486426585);
                    i0Var2.s(false);
                } else {
                    i0Var2.c0();
                }
                break;
            case 2:
                z zVar = (z) obj9;
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) obj8;
                Function0 function5 = (Function0) obj7;
                Function0 function6 = (Function0) obj6;
                in.swiggy.android.dls.imageloading.a aVar = (in.swiggy.android.dls.imageloading.a) obj4;
                y yVar3 = (y) obj;
                m mVar3 = (m) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                yVar3.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((androidx.compose.runtime.i0) mVar3).g(yVar3) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var3.k(i1.f8066h);
                    float fD = yVar3.d();
                    boolean zD = i0Var3.d(yVar3.d()) | i0Var3.g(dVar);
                    Object objU5 = i0Var3.U();
                    if (zD || objU5 == obj5) {
                        int iS = dVar.S(yVar3.d());
                        if (iS < 1) {
                            iS = 1;
                        }
                        objU5 = Integer.valueOf(iS);
                        i0Var3.t0(objU5);
                    }
                    int iIntValue4 = ((Number) objU5).intValue();
                    boolean zD2 = i0Var3.d(yVar3.c()) | i0Var3.g(dVar);
                    Object objU6 = i0Var3.U();
                    if (zD2 || objU6 == obj5) {
                        int iS2 = dVar.S(yVar3.c());
                        if (iS2 < 1) {
                            iS2 = 1;
                        }
                        objU6 = Integer.valueOf(iS2);
                        i0Var3.t0(objU6);
                    }
                    int iIntValue5 = ((Number) objU6).intValue();
                    androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder, i0Var3, 0);
                    boolean z3 = zVar.f72289k;
                    String str4 = zVar.f72282d;
                    boolean zH = i0Var3.h(z3);
                    Object objU7 = i0Var3.U();
                    if (zH || objU7 == obj5) {
                        if (zVar.f72289k) {
                            float[] fArrG = in.swiggy.android.accounts.utils.b.g();
                            in.swiggy.android.accounts.utils.b.C(fArrG);
                            objU7 = new c0(fArrG);
                        } else {
                            objU7 = null;
                        }
                        i0Var3.t0(objU7);
                    }
                    b0 b0Var = (b0) objU7;
                    k0 k0Var5 = n2.f3607c;
                    q qVarA2 = androidx.compose.ui.draw.n.a(k0Var5, androidx.compose.foundation.shape.g.b(16.0f));
                    i0Var3.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var3.s(false);
                    q qVarI = androidx.compose.foundation.p.i(androidx.compose.foundation.p.d(qVarA2, wVar2.l1(), u0Var), lVar, null, false, null, null, this.b, 28);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var3.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                    q qVarD = j.d(i0Var3, qVarI);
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
                    if (str4 == null || StringsKt.T(str4) || aVar == null) {
                        n nVar4 = o.f7679a;
                        if (str4 == null || StringsKt.T(str4)) {
                            k0Var = k0Var5;
                            i2 = 0;
                            i0Var3.j0(-1214929961);
                            androidx.compose.foundation.p.a(cVarA0, null, k0Var, null, nVar4, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b0Var, i0Var3, 25016, 40);
                            i0Var3.s(false);
                        } else {
                            i0Var3.j0(-1215372703);
                            coil.compose.l.b(in.swiggy.android.widget.compose.kit.r.a(iIntValue4, iIntValue5, 248, null, str4, false, false, false, false), null, k0Var5, cVarA0, cVarA0, null, null, null, null, nVar4, b0Var, i0Var3, 37296, 6, 11232);
                            k0Var = k0Var5;
                            i2 = 0;
                            i0Var3.s(false);
                        }
                    } else {
                        i0Var3.j0(-1215864270);
                        k0Var = k0Var5;
                        in.swiggy.android.dls.compose.imagecard.g.b(str4, aVar, k0Var, cVarA0, null, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, zVar.f72289k, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 1798528, 16128);
                        i2 = 0;
                        i0Var3.s(false);
                    }
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_dish_first_revamped_shadow_toing, i0Var3, i2), null, k0Var, null, o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var3, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    String str5 = zVar.f72283e;
                    String str6 = (str5 == null || StringsKt.T(str5)) ? null : str5;
                    n nVar5 = o.b;
                    if (str6 == null) {
                        i0Var3.j0(-1214275583);
                        z = false;
                        i0Var3.s(false);
                        nVar = nVar5;
                    } else {
                        i0Var3.j0(-1214275582);
                        nVar = nVar5;
                        coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(0, dVar.S(22.0f), 232, null, str6, true, false, false, false), null, n2.g(androidx.compose.foundation.layout.k.o(n2.e(nVar3, 1.0f), 6.0f, 6.0f, 25.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 22.0f), null, null, nVar, null, i0Var3, 1573296, 952);
                        z = false;
                        i0Var3.s(false);
                    }
                    in.swiggy.android.widget.grid.dish.first.compose.kit.p pVar2 = zVar.f72284f;
                    if (pVar2 == null) {
                        i0Var3.j0(-1213407800);
                        r15 = z;
                    } else {
                        float f2 = pVar2.f72250c;
                        i0Var3.j0(-1213407799);
                        float f3 = fD * pVar2.b;
                        float f4 = f2 * f3;
                        coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(dVar.S(f3), dVar.S(f4), 248, null, pVar2.f72249a, false, false, false, false), null, n2.g(n2.s(androidx.compose.foundation.layout.k.o(wVar.a(nVar3, androidx.compose.ui.b.f6880c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, pVar2.f72251d, pVar2.f72252e, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), f3), f4), null, null, nVar, null, i0Var3, 1572912, 952);
                        r15 = 0;
                    }
                    i0Var3.s(r15);
                    i0Var3.s(true);
                    in.swiggy.android.widget.grid.dish.first.compose.kit.y yVar4 = zVar.f72287i;
                    if (yVar4 == null) {
                        i0Var3.j0(-1525317445);
                    } else {
                        i0Var3.j0(-1525317444);
                        l0.g(yVar4, wVar.a(nVar3, androidx.compose.ui.b.f6884g), i0Var3, r15);
                    }
                    i0Var3.s(r15);
                    l0.b(zVar, this.f71065c, function5, function6, wVar.a(nVar3, androidx.compose.ui.b.f6886i), i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                break;
            default:
                in.swiggy.android.widget.grid.dish.first.compose.kit.c0 c0Var = (in.swiggy.android.widget.grid.dish.first.compose.kit.c0) obj9;
                androidx.compose.foundation.interaction.l lVar2 = (androidx.compose.foundation.interaction.l) obj8;
                Function0 function8 = (Function0) obj7;
                Function0 function9 = (Function0) obj6;
                in.swiggy.android.dls.imageloading.a aVar2 = (in.swiggy.android.dls.imageloading.a) obj4;
                y yVar5 = (y) obj;
                m mVar4 = (m) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                yVar5.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((androidx.compose.runtime.i0) mVar4).g(yVar5) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var4.Z(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    androidx.compose.ui.unit.d dVar2 = (androidx.compose.ui.unit.d) i0Var4.k(i1.f8066h);
                    float fD2 = yVar5.d();
                    boolean zD3 = i0Var4.d(yVar5.d()) | i0Var4.g(dVar2);
                    Object objU8 = i0Var4.U();
                    if (zD3 || objU8 == obj5) {
                        int iS3 = dVar2.S(yVar5.d());
                        if (iS3 < 1) {
                            iS3 = 1;
                        }
                        objU8 = Integer.valueOf(iS3);
                        i0Var4.t0(objU8);
                    }
                    int iIntValue7 = ((Number) objU8).intValue();
                    boolean zD4 = i0Var4.d(yVar5.c()) | i0Var4.g(dVar2);
                    Object objU9 = i0Var4.U();
                    if (zD4 || objU9 == obj5) {
                        int iS4 = dVar2.S(yVar5.c());
                        if (iS4 < 1) {
                            iS4 = 1;
                        }
                        objU9 = Integer.valueOf(iS4);
                        i0Var4.t0(objU9);
                    }
                    int iIntValue8 = ((Number) objU9).intValue();
                    androidx.compose.ui.graphics.painter.c cVarA1 = com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder, i0Var4, 0);
                    boolean zH2 = i0Var4.h(c0Var.s);
                    Object objU10 = i0Var4.U();
                    if (zH2 || objU10 == obj5) {
                        if (c0Var.s) {
                            float[] fArrG2 = in.swiggy.android.accounts.utils.b.g();
                            in.swiggy.android.accounts.utils.b.C(fArrG2);
                            objU10 = new c0(fArrG2);
                        } else {
                            objU10 = null;
                        }
                        i0Var4.t0(objU10);
                    }
                    b0 b0Var2 = (b0) objU10;
                    k0 k0Var6 = n2.f3607c;
                    q qVarA3 = androidx.compose.ui.draw.n.a(k0Var6, androidx.compose.foundation.shape.g.b(16.0f));
                    i0Var4.j0(468356887);
                    in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var4.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var4.s(false);
                    q qVarI2 = androidx.compose.foundation.p.i(androidx.compose.foundation.p.d(qVarA3, wVar3.l1(), u0Var), lVar2, null, false, null, null, this.b, 28);
                    z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode2 = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                    q qVarD2 = j.d(i0Var4, qVarI2);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function10 = androidx.compose.ui.node.f.b;
                    i0Var4.n0();
                    if (i0Var4.S) {
                        i0Var4.l(function10);
                    } else {
                        i0Var4.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var4, z0VarD2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var4, kVarM2, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var4, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var4, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var4, qVarD2, androidx.compose.ui.node.f.f7794d);
                    String str7 = c0Var.f72136c;
                    if (str7 == null) {
                        str7 = "";
                    }
                    String str8 = str7;
                    if (StringsKt.T(str8) || aVar2 == null) {
                        boolean zT = StringsKt.T(str8);
                        n nVar6 = o.f7679a;
                        if (zT) {
                            k0Var2 = k0Var6;
                            i3 = 0;
                            i0Var4.j0(987439540);
                            androidx.compose.foundation.p.a(cVarA1, null, k0Var2, null, nVar6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, b0Var2, i0Var4, 25016, 40);
                            i0Var4.s(false);
                        } else {
                            i0Var4.j0(987011213);
                            k0Var2 = k0Var6;
                            coil.compose.l.b(in.swiggy.android.widget.compose.kit.r.a(iIntValue7, iIntValue8, 248, null, str8, false, false, false, false), null, k0Var2, cVarA1, cVarA1, null, null, null, null, nVar6, b0Var2, i0Var4, 37296, 6, 11232);
                            i3 = 0;
                            i0Var4.s(false);
                        }
                    } else {
                        i0Var4.j0(986554180);
                        k0Var2 = k0Var6;
                        in.swiggy.android.dls.compose.imagecard.g.b(str8, aVar2, k0Var2, cVarA1, null, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, c0Var.s, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 1798528, 16128);
                        i3 = 0;
                        i0Var4.s(false);
                    }
                    androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_dish_first_revamped_shadow_toing, i0Var4, i3), null, k0Var2, null, o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var4, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    String str9 = c0Var.f72137d;
                    String str10 = (str9 == null || StringsKt.T(str9)) ? null : str9;
                    n nVar7 = o.b;
                    if (str10 == null) {
                        i0Var4.j0(988090477);
                        z2 = false;
                        i0Var4.s(false);
                        nVar2 = nVar7;
                    } else {
                        i0Var4.j0(988090478);
                        nVar2 = nVar7;
                        coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(0, dVar2.S(22.0f), 232, null, str10, true, false, false, false), null, n2.g(androidx.compose.foundation.layout.k.o(n2.e(nVar3, 1.0f), 6.0f, 6.0f, 25.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 22.0f), null, null, nVar2, null, i0Var4, 1573296, 952);
                        z2 = false;
                        i0Var4.s(false);
                    }
                    in.swiggy.android.widget.grid.dish.first.compose.kit.p pVar3 = c0Var.f72138e;
                    if (pVar3 == null) {
                        i0Var4.j0(988851589);
                    } else {
                        float f5 = pVar3.f72250c;
                        i0Var4.j0(988851590);
                        float f6 = pVar3.b * fD2;
                        float f7 = f5 * f6;
                        coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(dVar2.S(f6), dVar2.S(f7), 248, null, pVar3.f72249a, false, false, false, false), null, n2.g(n2.s(androidx.compose.foundation.layout.k.o(wVar.a(nVar3, androidx.compose.ui.b.f6880c), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, pVar3.f72251d, pVar3.f72252e, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 9), f6), f7), null, null, nVar2, null, i0Var4, 1572912, 952);
                        z2 = false;
                    }
                    i0Var4.s(z2);
                    i0Var4.s(true);
                    s0.b(c0Var, this.f71065c, function8, function9, wVar.a(nVar3, androidx.compose.ui.b.f6886i), i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(Object obj, Object obj2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Object obj3, int i2) {
        this.f71064a = i2;
        this.f71066d = obj;
        this.f71067e = obj2;
        this.b = function0;
        this.f71065c = function1;
        this.f71068f = function2;
        this.f71069g = function3;
        this.f71070h = obj3;
    }
}
