package in.swiggy.android.composer.feature.bundlevalueoffercomms.ui;

import android.view.View;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.k;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.b;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.compose.ui.text.b1;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import in.swiggy.android.commons.utils.c;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.compose.search.result.overlays.x;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imshoppinglist.viewmodels.i;
import in.swiggy.android.mndutils.model.j;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.dish.compose.t;
import in.swiggy.grouporder.states.s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37820a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37821c;

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f37820a = i2;
        this.b = obj;
        this.f37821c = obj2;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        in.swiggy.android.composer.feature.bundlevalueoffercomms.data.a aVar;
        Object obj5;
        j jVar;
        View view;
        j jVar2;
        View view2;
        j jVar3;
        View view3;
        HashMap map;
        ArrayList arrayList;
        int i2;
        int i3 = this.f37820a;
        f fVar = k.f3586a;
        int height = 0;
        height = 0;
        height = 0;
        Object obj6 = this.f37821c;
        Object obj7 = this.b;
        switch (i3) {
            case 0:
                in.swiggy.android.composer.feature.bundlevalueoffercomms.data.a aVar2 = (in.swiggy.android.composer.feature.bundlevalueoffercomms.data.a) obj7;
                String str = aVar2.b;
                Function0 function0 = (Function0) obj6;
                ((Boolean) obj2).getClass();
                m mVar = (m) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                g gVar = b.f6882e;
                ((v) obj).getClass();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 129) != 128)) {
                    n nVar = n.b;
                    q qVarO = k.o(nVar, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 28.0f, 2);
                    Object objU = i0Var.U();
                    w0 w0Var = l.f6605a;
                    if (objU == w0Var) {
                        objU = new x(14);
                        i0Var.t0(objU);
                    }
                    q qVarB = r.b(qVarO, false, (Function1) objU);
                    a0 a0VarA = z.a(k.f3587c, b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var, qVarB);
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
                    q qVarW = n2.w(n2.z(nVar, null, 3), null, 3);
                    i2 i2VarA = g2.a(fVar, b.f6887j, i0Var, 0);
                    int iHashCode2 = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                    q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarW);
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
                    if (StringsKt.T(str)) {
                        i0Var.j0(-151842481);
                        aVar = aVar2;
                        p.a(com.google.android.play.core.appupdate.b.A0(aVar.f37817a, i0Var, 0), null, null, gVar, o.f7682e, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 27704, 100);
                        i0Var.s(false);
                    } else {
                        i0Var.j0(-152446237);
                        p.a(coil.compose.b.i(str, com.google.android.play.core.appupdate.b.A0(h.red_placeholder, i0Var, 0), i0Var), null, n2.g(n2.s(nVar, 32.0f), 32.0f), gVar, o.f7679a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 28080, 96);
                        i0Var.s(false);
                        aVar = aVar2;
                    }
                    String str2 = aVar.f37818c;
                    q qVarO2 = k.o(new v2(b.f6888k), 8.0f, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
                    i0Var.j0(1076531830);
                    g0 g0Var = (g0) i0Var.k(l0.f44793a);
                    i0Var.s(false);
                    b1 b1VarK = in.swiggy.android.composer.common.g.k(g0Var.f44735d, i0Var);
                    i0Var.j0(468356887);
                    w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    c.p(str2, qVarO2, wVar.B(), 0L, null, 0L, new androidx.compose.ui.text.style.j(3), 0L, 0, false, 0, 0, null, b1VarK, false, i0Var, 0, 0, 196088);
                    i0Var.s(true);
                    String str3 = aVar.f37819d;
                    q qVarO3 = k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    boolean zG = i0Var.g(function0);
                    Object objU2 = i0Var.U();
                    if (zG || objU2 == w0Var) {
                        objU2 = new in.swiggy.android.accounts.components.ui.screen.d(24, function0);
                        i0Var.t0(objU2);
                    }
                    in.swiggy.android.instamart_widgets.di.a.b(0, i0Var, p.k(qVarO3, false, null, null, null, (Function0) objU2, 15), str3);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                i iVar = (i) obj7;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj6;
                String str4 = (String) obj;
                String str5 = (String) obj2;
                HashMap map2 = (HashMap) obj3;
                ArrayList arrayList2 = (ArrayList) obj4;
                str4.getClass();
                ArrayList arrayList3 = iVar.y;
                if (arrayList2 != null) {
                    arrayList3.addAll(arrayList2);
                }
                in.swiggy.android.mvvm.services.k kVar = iVar.q;
                if (kVar == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                kVar.n(in.swiggy.android.mvvm.i.dimen_16dp);
                in.swiggy.android.imshoppinglist.viewmodels.f fVar2 = (in.swiggy.android.imshoppinglist.viewmodels.f) ref$ObjectRef.f87429a;
                if (fVar2 != null) {
                    ObservableArrayList observableArrayList = fVar2.f53384l;
                    ObservableInt observableInt = fVar2.f53385m;
                    if (str4.equals("IM_PDP_V2")) {
                        if (map2 != null) {
                            try {
                                obj5 = map2.get("QUICK_OVERLAY_SHARED_VIEWS");
                            } catch (Exception unused) {
                            }
                        } else {
                            obj5 = null;
                        }
                        List list = obj5 instanceof List ? (List) obj5 : null;
                        Object obj8 = map2 != null ? map2.get("INSTAMART_PRODUCT_POSITION") : null;
                        Integer num = obj8 instanceof Integer ? (Integer) obj8 : null;
                        int iIntValue2 = num != null ? num.intValue() : 0;
                        int[] iArr = new int[2];
                        if (list != null && (jVar3 = (j) CollectionsKt.firstOrNull(list)) != null && (view3 = jVar3.b) != null) {
                            view3.getLocationInWindow(iArr);
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar = iVar.s;
                        if (cVar == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z();
                        int i4 = iArr[0];
                        int i5 = iArr[1];
                        numZ.getClass();
                        int iIntValue3 = i5 + numZ.intValue();
                        int width = (list == null || (jVar2 = (j) CollectionsKt.firstOrNull(list)) == null || (view2 = jVar2.b) == null) ? 0 : view2.getWidth();
                        if (list != null && (jVar = (j) CollectionsKt.firstOrNull(list)) != null && (view = jVar.b) != null) {
                            height = view.getHeight();
                        }
                        iVar.U3(observableArrayList, iIntValue2, observableInt, new int[]{i4, iIntValue3, width, height});
                    }
                    iVar.f53391g.h(str4, str5, arrayList3, map2);
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.instamart_widgets.crossitems.b bVar = (in.swiggy.android.instamart_widgets.crossitems.b) obj7;
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj6;
                String str6 = (String) obj;
                String str7 = (String) obj2;
                HashMap map3 = (HashMap) obj3;
                ArrayList arrayList4 = (ArrayList) obj4;
                str6.getClass();
                ArrayList arrayList5 = new ArrayList();
                Function0 function7 = bVar.f54513h;
                if (function7 != null && (arrayList = (ArrayList) function7.invoke()) != null) {
                    arrayList5.addAll(arrayList);
                }
                if (arrayList4 != null) {
                    arrayList5.addAll(arrayList4);
                }
                HashMap map4 = bVar.f54514i;
                if (map4 != null && (map = (HashMap) CollectionsKt.d0(arrayList5)) != null) {
                    map.putAll(map4);
                }
                in.swiggy.android.instamart_widgets_kit.pdp.a.G3(bVar, bVar.D, str6, map3, true, 0, bVar.w, bVar.v, bVar.S, false, 256);
                in.swiggy.android.listingkit.interfaces.k kVar2 = bVar.o;
                if (kVar2 != null) {
                    kVar2.r(str6, str7, map3, arrayList5, linkedHashMap);
                    return Unit.f87273a;
                }
                Intrinsics.l("clickActionDelegate");
                throw null;
            case 3:
                in.swiggy.android.widget.dish.compose.kit.a0 a0Var = (in.swiggy.android.widget.dish.compose.kit.a0) obj6;
                int iIntValue4 = ((Integer) obj2).intValue();
                m mVar2 = (m) obj3;
                ((Integer) obj4).getClass();
                ((androidx.compose.animation.h) obj).getClass();
                in.swiggy.android.widget.dish.compose.kit.v vVar = (in.swiggy.android.widget.dish.compose.kit.v) ((List) obj7).get(iIntValue4);
                n nVar2 = n.b;
                q qVarL = k.l(nVar2, 8.0f, 4.0f);
                i2 i2VarA2 = g2.a(fVar, b.f6888k, mVar2, 48);
                i0 i0Var2 = (i0) mVar2;
                int iHashCode3 = Long.hashCode(i0Var2.T);
                androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                q qVarD3 = androidx.compose.ui.j.d(mVar2, qVarL);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function8 = androidx.compose.ui.node.f.b;
                i0 i0Var3 = (i0) mVar2;
                i0Var3.n0();
                if (i0Var3.S) {
                    i0Var3.l(function8);
                } else {
                    i0Var3.w0();
                }
                androidx.compose.runtime.j.r(mVar2, i2VarA2, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(mVar2, kVarM3, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(mVar2, Integer.valueOf(iHashCode3), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(mVar2, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(mVar2, qVarD3, androidx.compose.ui.node.f.f7794d);
                String str8 = vVar.f70967a;
                String str9 = StringsKt.T(str8) ? null : str8;
                if (str9 == null) {
                    i0Var3.j0(-229782609);
                } else {
                    i0Var3.j0(-229782608);
                    t.E(vVar, str9, a0Var.d0, mVar2, 0);
                    n1.a(mVar2, n2.s(nVar2, 4.0f));
                }
                i0Var3.s(false);
                String str10 = vVar.f70968c;
                TextStyleV2 textStyleV2 = vVar.f70970e;
                TextColor textColor = vVar.f70969d;
                int i6 = vVar.f70972g;
                com.facebook.internal.x.g(str10, textStyleV2, textColor, null, i6 < 1 ? 1 : i6, null, 2, false, null, false, null, null, null, mVar2, 1572864, 0, 8104);
                i0Var3.s(true);
                return Unit.f87273a;
            case 4:
                in.swiggy.android.widget.im.cross.sell.compose.g gVar2 = (in.swiggy.android.widget.im.cross.sell.compose.g) obj7;
                k0 k0Var = (k0) obj6;
                in.swiggy.android.widget.im.cross.sell.compose.kit.d dVar = (in.swiggy.android.widget.im.cross.sell.compose.kit.d) obj;
                y yVar = (y) obj2;
                m mVar3 = (m) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                dVar.getClass();
                yVar.getClass();
                if ((iIntValue5 & 6) == 0) {
                    i2 = (((i0) mVar3).g(dVar) ? 4 : 2) | iIntValue5;
                } else {
                    i2 = iIntValue5;
                }
                if ((48 & iIntValue5) == 0) {
                    i2 |= ((i0) mVar3).g(yVar) ? 32 : 16;
                }
                i0 i0Var4 = (i0) mVar3;
                if (i0Var4.Z(i2 & 1, (i2 & 147) != 146)) {
                    y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(dVar.f73526e.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var4, 0, 7);
                    ((in.swiggy.android.widget.compose.factory.a) gVar2.f73508a.invoke()).b((c2) y2VarCollectAsStateWithLifecycle.getValue()).a((c2) y2VarCollectAsStateWithLifecycle.getValue(), k0Var, yVar, i0Var4, (i2 << 3) & 896);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            default:
                in.swiggy.grouporder.states.m mVar4 = (in.swiggy.grouporder.states.m) obj7;
                Function0 function9 = (Function0) obj6;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                m mVar5 = (m) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((v) obj).getClass();
                if ((iIntValue6 & 48) == 0) {
                    iIntValue6 |= ((i0) mVar5).h(zBooleanValue) ? 32 : 16;
                }
                i0 i0Var5 = (i0) mVar5;
                if (!i0Var5.Z(iIntValue6 & 1, (iIntValue6 & 145) != 144)) {
                    i0Var5.c0();
                } else if (mVar4 instanceof in.swiggy.grouporder.states.b) {
                    i0Var5.j0(-181416000);
                    coil3.network.g.d((in.swiggy.grouporder.states.b) mVar4, zBooleanValue, i0Var5, iIntValue6 & 112);
                    i0Var5.s(false);
                } else if (mVar4 instanceof in.swiggy.grouporder.states.d) {
                    i0Var5.j0(-181103644);
                    coil3.svg.internal.a.b((in.swiggy.grouporder.states.d) mVar4, zBooleanValue, i0Var5, iIntValue6 & 112);
                    i0Var5.s(false);
                } else if (mVar4 instanceof in.swiggy.grouporder.states.n) {
                    i0Var5.j0(-180797767);
                    com.facebook.appevents.ml.g.e((in.swiggy.grouporder.states.n) mVar4, zBooleanValue, function9, i0Var5, iIntValue6 & 112);
                    i0Var5.s(false);
                } else if (mVar4 instanceof in.swiggy.grouporder.states.g) {
                    i0Var5.j0(-180447188);
                    in.swiggy.android.widgetlist.menufooter.di.a.c((in.swiggy.grouporder.states.g) mVar4, zBooleanValue, i0Var5, iIntValue6 & 112);
                    i0Var5.s(false);
                } else if (mVar4 instanceof in.swiggy.grouporder.states.o) {
                    i0Var5.j0(-180152068);
                    com.facebook.appevents.codeless.i.c((in.swiggy.grouporder.states.o) mVar4, zBooleanValue, i0Var5, iIntValue6 & 112);
                    i0Var5.s(false);
                } else if (mVar4 instanceof in.swiggy.grouporder.states.f) {
                    i0Var5.j0(-179843990);
                    org.slf4j.helpers.g.e((in.swiggy.grouporder.states.f) mVar4, zBooleanValue, i0Var5, iIntValue6 & 112);
                    i0Var5.s(false);
                } else if (mVar4 instanceof s) {
                    i0Var5.j0(-179545677);
                    androidx.camera.core.impl.utils.p.e((s) mVar4, zBooleanValue, function9, i0Var5, iIntValue6 & 112);
                    i0Var5.s(false);
                } else {
                    i0Var5.j0(-179214938);
                    i0Var5.s(false);
                }
                return Unit.f87273a;
        }
    }
}
