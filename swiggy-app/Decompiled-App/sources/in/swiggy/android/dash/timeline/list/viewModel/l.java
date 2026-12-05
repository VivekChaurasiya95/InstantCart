package in.swiggy.android.dash.timeline.list.viewModel;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends in.swiggy.android.commonsui.bindingadapters.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41154a;
    public final /* synthetic */ in.swiggy.android.mvvm.base.a b;

    public /* synthetic */ l(in.swiggy.android.mvvm.base.a aVar, int i2) {
        this.f41154a = i2;
        this.b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.commonsui.bindingadapters.h
    public final void b(int i2) {
        Map<String, String> mapA;
        Map<String, String> mapA2;
        Integer position;
        String value;
        int i3 = this.f41154a;
        int iIntValue = 0;
        observableArrayList = null;
        ObservableArrayList observableArrayList = null;
        arrayList = null;
        ArrayList arrayList = null;
        in.swiggy.android.mvvm.base.a aVar = this.b;
        switch (i3) {
            case 0:
                ObservableArrayList observableArrayList2 = ((m) aVar).P;
                int size = observableArrayList2.size();
                if (i2 >= 0 && i2 < size) {
                    in.swiggy.android.dash.c cVar = (in.swiggy.android.dash.c) observableArrayList2.get(i2);
                    if (cVar instanceof z) {
                        ((z) cVar).b();
                    }
                    break;
                }
                break;
            case 1:
                in.swiggy.android.dish.crosssell.d dVar = (in.swiggy.android.dish.crosssell.d) aVar;
                Object objW = CollectionsKt.W(i2, dVar.Y);
                in.swiggy.android.listingkit.interfaces.s sVar = objW instanceof in.swiggy.android.listingkit.interfaces.s ? (in.swiggy.android.listingkit.interfaces.s) objW : null;
                if (sVar != null && dVar.c0.add(sVar)) {
                    sVar.n();
                }
                break;
            case 2:
                Object objW2 = CollectionsKt.W(i2, ((in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.c) aVar).f50815l);
                in.swiggy.android.listingkit.interfaces.s sVar2 = objW2 instanceof in.swiggy.android.listingkit.interfaces.s ? (in.swiggy.android.listingkit.interfaces.s) objW2 : null;
                if (sVar2 != null) {
                    sVar2.n();
                }
                break;
            case 3:
                ObservableArrayList observableArrayList3 = ((in.swiggy.android.instamart_widgets.crossitems.b) aVar).D;
                if (((i2 < 0 || i2 >= observableArrayList3.size()) ? null : observableArrayList3) != null) {
                    T t = observableArrayList3.get(i2);
                    in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar2 = t instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a ? (in.swiggy.android.widget.instamart.item.kit.interfaces.a) t : null;
                    if (aVar2 != null) {
                        aVar2.q();
                    }
                }
                break;
            case 4:
                in.swiggy.android.irctc.header.b bVar = (in.swiggy.android.irctc.header.b) aVar;
                in.swiggy.android.tejas.feature.irctc.model.h hVar = (in.swiggy.android.tejas.feature.irctc.model.h) CollectionsKt.W(i2, bVar.N);
                if (hVar != null) {
                    bVar.b().a(bVar.b().f(i2 + 1, bVar.c(), "station-toggle-item", "-", in.swiggy.android.irctc.header.b.d(hVar)));
                }
                break;
            case 5:
                in.swiggy.android.mxn.feature.stackedwidget.g.R3((in.swiggy.android.mxn.feature.stackedwidget.g) aVar, i2);
                break;
            case 6:
                in.swiggy.android.mxn.grid.nativemxn.o oVar = (in.swiggy.android.mxn.grid.nativemxn.o) aVar;
                Lazy lazy = oVar.q3;
                ArrayList arrayList2 = oVar.I;
                if (i2 >= 0 && i2 < arrayList2.size()) {
                    arrayList = arrayList2;
                }
                if (arrayList != null) {
                    Object obj = arrayList.get(i2);
                    obj.getClass();
                    in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) obj;
                    if ((aVar3 instanceof in.swiggy.android.mxn.grid.viewmodels.k) || (aVar3 instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) || (aVar3 instanceof in.swiggy.android.mxn.feature.home.timebound.d) || (aVar3 instanceof in.swiggy.android.mxn.feature.home.timebound.a) || (aVar3 instanceof in.swiggy.android.mxn.feature.home.offer.d)) {
                        ((in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b) aVar3).I0((Map) lazy.getF87262a());
                    } else if (aVar3 instanceof in.swiggy.android.widget.rxcards.viewmodels.item.k) {
                        ((in.swiggy.android.widget.rxcards.viewmodels.item.k) aVar3).I0((Map) lazy.getF87262a());
                    } else if (aVar3 instanceof in.swiggy.android.mxn.feature.home.fliptext.c) {
                        ((in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b) aVar3).I0((Map) lazy.getF87262a());
                    }
                }
                break;
            case 7:
                ObservableArrayList observableArrayList4 = ((in.swiggy.android.mxn.menu.c) aVar).s;
                if (i2 >= 0 && i2 < observableArrayList4.size()) {
                    observableArrayList = observableArrayList4;
                }
                if (observableArrayList != null) {
                    T t2 = observableArrayList4.get(i2);
                    t2.getClass();
                    ((in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b) t2).I0(new LinkedHashMap());
                }
                break;
            case 8:
                in.swiggy.android.widget.multisizemxn.d dVar2 = (in.swiggy.android.widget.multisizemxn.d) aVar;
                int size2 = dVar2.F0().f76002a.size();
                if (i2 >= 0 && i2 < size2) {
                    in.swiggy.android.widget.multisizemxn.view.b bVar2 = (in.swiggy.android.widget.multisizemxn.view.b) dVar2.F0().f76002a.get(i2);
                    if (bVar2 instanceof in.swiggy.android.listingkit.interfaces.s) {
                        ((in.swiggy.android.listingkit.interfaces.s) bVar2).n();
                    }
                    break;
                }
                break;
            case 9:
                in.swiggy.android.widget.rxcards.viewmodels.rdg.l lVar = (in.swiggy.android.widget.rxcards.viewmodels.rdg.l) aVar;
                ArrayList arrayList3 = lVar.C;
                if (i2 >= 0 && i2 < arrayList3.size()) {
                    Object obj2 = arrayList3.get(i2);
                    in.swiggy.android.widget.rxcards.viewmodels.rdg.i iVar = obj2 instanceof in.swiggy.android.widget.rxcards.viewmodels.rdg.i ? (in.swiggy.android.widget.rxcards.viewmodels.rdg.i) obj2 : null;
                    if (iVar != null) {
                        String strF = iVar.f(lVar.O, String.valueOf(i2), String.valueOf(arrayList3.size()));
                        in.swiggy.android.analytics.interfaces.a aVar4 = lVar.f78040k;
                        String strD = lVar.d();
                        String str = (String) lVar.W.getF87262a();
                        String strM = defpackage.w.m(lVar.s().mId, "~", iVar.f78019a.getMenuItem().mId);
                        int i4 = i2 + 1;
                        AnalyticsData analyticsData = iVar.f78020c;
                        if (analyticsData == null || (mapA = analyticsData.getExtraData()) == null) {
                            mapA = lVar.a();
                        }
                        in.swiggy.android.analytics.gtm.c cVarS = aVar4.s(strD, str, strM, i4, strF, mapA);
                        cVarS.getClass();
                        lVar.f78040k.a(cVarS);
                        break;
                    }
                }
                break;
            case 10:
                in.swiggy.android.widget.rxcards.viewmodels.rdg.n nVar = (in.swiggy.android.widget.rxcards.viewmodels.rdg.n) aVar;
                ArrayList arrayList4 = nVar.C;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    Object obj3 = arrayList4.get(i2);
                    in.swiggy.android.widget.rxcards.viewmodels.rdg.i iVar2 = obj3 instanceof in.swiggy.android.widget.rxcards.viewmodels.rdg.i ? (in.swiggy.android.widget.rxcards.viewmodels.rdg.i) obj3 : null;
                    if (iVar2 != null) {
                        String strF2 = iVar2.f(nVar.O, String.valueOf(i2), String.valueOf(arrayList4.size()));
                        in.swiggy.android.analytics.interfaces.a aVar5 = nVar.f78040k;
                        String strD2 = nVar.d();
                        String str2 = (String) nVar.X.getF87262a();
                        String strM2 = defpackage.w.m(nVar.s().mId, "~", iVar2.f78019a.getMenuItem().mId);
                        int i5 = i2 + 1;
                        AnalyticsData analyticsData2 = iVar2.f78020c;
                        if (analyticsData2 == null || (mapA2 = analyticsData2.getExtraData()) == null) {
                            mapA2 = nVar.a();
                        }
                        in.swiggy.android.analytics.gtm.c cVarS2 = aVar5.s(strD2, str2, strM2, i5, strF2, mapA2);
                        cVarS2.getClass();
                        nVar.f78040k.a(cVarS2);
                        break;
                    }
                }
                break;
            case 11:
                Object objW3 = CollectionsKt.W(i2, ((in.swiggy.android.widget.rxcards.viewmodels.rig.t) aVar).E);
                in.swiggy.android.widget.rxcards.viewmodels.rig.m mVar = objW3 instanceof in.swiggy.android.widget.rxcards.viewmodels.rig.m ? (in.swiggy.android.widget.rxcards.viewmodels.rig.m) objW3 : null;
                if (mVar != null) {
                    in.swiggy.android.analytics.interfaces.a aVar6 = mVar.s;
                    AnalyticsData analyticsData3 = mVar.f78075c;
                    String screenName = analyticsData3.getScreenName();
                    String str3 = (String) mVar.p.getF87262a();
                    String value2 = analyticsData3.getValue();
                    String str4 = value2 == null ? "" : value2;
                    Integer position2 = analyticsData3.getPosition();
                    in.swiggy.android.analytics.gtm.c cVarS3 = aVar6.s(screenName, str3, str4, position2 != null ? position2.intValue() : 0, mVar.d("direct"), analyticsData3.getExtraData());
                    cVarS3.getClass();
                    mVar.s.a(cVarS3);
                }
                break;
            default:
                Object objW4 = CollectionsKt.W(i2, ((in.swiggy.android.widget.rxcards.viewmodels.rig.u) aVar).E);
                in.swiggy.android.widget.rxcards.viewmodels.rig.p pVar = objW4 instanceof in.swiggy.android.widget.rxcards.viewmodels.rig.p ? (in.swiggy.android.widget.rxcards.viewmodels.rig.p) objW4 : null;
                if (pVar != null) {
                    in.swiggy.android.analytics.interfaces.a aVar7 = pVar.t;
                    AnalyticsData analyticsData4 = pVar.f78089c;
                    String screenName2 = analyticsData4 != null ? analyticsData4.getScreenName() : null;
                    String str5 = (String) pVar.q.getF87262a();
                    String str6 = (analyticsData4 == null || (value = analyticsData4.getValue()) == null) ? "" : value;
                    if (analyticsData4 != null && (position = analyticsData4.getPosition()) != null) {
                        iIntValue = position.intValue();
                    }
                    in.swiggy.android.analytics.gtm.c cVarS4 = aVar7.s(screenName2, str5, str6, iIntValue, pVar.d("direct"), analyticsData4 != null ? analyticsData4.getExtraData() : null);
                    cVarS4.getClass();
                    pVar.t.a(cVarS4);
                }
                break;
        }
    }
}
