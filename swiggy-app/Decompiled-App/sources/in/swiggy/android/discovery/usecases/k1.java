package in.swiggy.android.discovery.usecases;

import android.view.View;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.mndutils.navigation.e4;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class k1 extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.facets.a {
    public final MutableLiveData A;
    public final MutableLiveData B;
    public final y1 C;
    public HashMap D;
    public Pair E;
    public boolean F;
    public final int G;
    public int H;
    public final HashMap I;
    public final LinkedHashMap J;
    public final LinkedHashMap K;
    public boolean L;
    public boolean M;
    public int N;
    public String O;
    public LambdaSubscriber P;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableArrayList f42864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f42865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f42866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f42867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f42868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function2 f42869i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.pagination.d f42870j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f42871k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f42872l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f42873m;
    public final in.swiggy.android.repositories.listing.d n;
    public final q o;
    public final ObservableBoolean p;
    public final FilterUiType q;
    public final IFeatureFlags r;
    public final ThemeType s;
    public HashMap t;
    public ObservableArrayList u;
    public ObservableInt v;
    public ObservableInt w;
    public ObservableInt x;
    public ObservableBoolean y;
    public boolean z;

    public k1(ObservableArrayList observableArrayList, String str, String str2, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, Function2 function2, in.swiggy.android.pagination.d dVar, Function0 function0, Function1 function1, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.repositories.listing.d dVar2, q qVar, in.swiggy.android.clusterwidget.masthead.i iVar, j0 j0Var, in.swiggy.android.discovery.pageviewmodels.f0 f0Var, ObservableBoolean observableBoolean, FilterUiType filterUiType, IFeatureFlags iFeatureFlags, ThemeType themeType) {
        observableArrayList.getClass();
        str.getClass();
        kVar.getClass();
        cVar.getClass();
        function2.getClass();
        dVar2.getClass();
        qVar.getClass();
        filterUiType.getClass();
        themeType.getClass();
        this.f42864d = observableArrayList;
        this.f42865e = str;
        this.f42866f = str2;
        this.f42867g = kVar;
        this.f42868h = cVar;
        this.f42869i = function2;
        this.f42870j = dVar;
        this.f42871k = function0;
        this.f42872l = function1;
        this.f42873m = aVar;
        this.n = dVar2;
        this.o = qVar;
        this.p = observableBoolean;
        this.q = filterUiType;
        this.r = iFeatureFlags;
        this.s = themeType;
        this.t = new HashMap();
        this.u = new ObservableArrayList();
        this.v = new ObservableInt(-1);
        this.w = new ObservableInt(0);
        this.x = new ObservableInt(0);
        this.y = new ObservableBoolean(false);
        this.z = true;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.A = mutableLiveData;
        this.B = mutableLiveData;
        this.C = new y1(qVar, kVar, cVar, iVar, j0Var, f0Var);
        this.G = -1;
        this.H = -1;
        this.I = new HashMap();
        this.J = new LinkedHashMap();
        this.K = new LinkedHashMap();
    }

    @Override // in.swiggy.android.facets.a
    public final void A(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str) {
        view.getClass();
        map.getClass();
    }

    @Override // in.swiggy.android.facets.a
    public final void B2(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, HashMap map, String str, Map map2) {
        eVar.getClass();
        map.getClass();
        String str2 = this.f42865e;
        str2.getClass();
        AnalyticsData analyticsData = new AnalyticsData(str2, null, defpackage.w.m(this.f42866f, "~", str2), null, null, null, null, map2, ModuleDescriptor.MODULE_VERSION, null);
        q qVar = this.o;
        this.A.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.u0(qVar.c(), qVar.c() == BusinessLine.Dineout ? this.s : ThemeType.DEFAULT, analyticsData, eVar, str, this.f42865e, map, new ListingFacetUseCase$onHalfCardFacetSelected$1(3, this, k1.class, "onHalfCardApplyClicked", "onHalfCardApplyClicked(Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;)V", 0))));
    }

    @Override // in.swiggy.android.facets.a
    public final void Q2(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str, Function1 function1) {
        view.getClass();
        map.getClass();
        function1.getClass();
    }

    public final HashMap R3(HashMap map) {
        map.getClass();
        if (map.isEmpty()) {
            return null;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map2.put((String) entry.getKey(), CollectionsKt.E0((List) entry.getValue()));
        }
        return map2;
    }

    public final ArrayList S3() {
        if (this.D != null || this.E != null) {
            ArrayList arrayList = new ArrayList();
            HashMap map = this.D;
            if (map != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    if (!((Collection) entry.getValue()).isEmpty()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = ((Iterable) entry2.getValue()).iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new in.swiggy.android.tejas.feature.search.request.srp.c(((Facet) it.next()).getValue()));
                    }
                    arrayList.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) entry2.getKey(), arrayList2, null));
                }
            }
            Pair pair = this.E;
            if (pair != null) {
                arrayList.add(new in.swiggy.android.tejas.feature.search.request.srp.b((String) pair.f87263a, null, (in.swiggy.android.tejas.feature.search.request.srp.f) pair.b));
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    public final void T3(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
            ObservableArrayList observableArrayList = this.f42864d;
            Iterator<T> it = observableArrayList.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.discovery.viewmodels.e) {
                    break;
                } else {
                    i2++;
                }
            }
            y1 y1Var = this.C;
            y1Var.f43032l = i2;
            int i3 = y1Var.f43032l;
            if (i3 != -1) {
                ObservableField observableField = y1Var.f43029i;
                Object obj = observableArrayList.get(i3);
                obj.getClass();
                observableField.f((in.swiggy.android.discovery.viewmodels.e) obj);
            }
            this.F = y1Var.f43032l > -1;
        }
    }

    public final void U3(in.swiggy.android.tejas.feature.listing.facets.model.b bVar) {
        String requestId;
        bVar.getClass();
        List listL = bVar.a().l();
        arrow.core.d dVarR = listL != null ? com.payu.otpparser.d.R(listL, new in.swiggy.android.discovery.pageviewmodels.z(10)) : null;
        in.swiggy.android.repositories.listing.d dVar = this.n;
        dVar.e(dVarR);
        arrow.core.d dVarR2 = com.payu.otpparser.d.R(bVar.a().d(), new in.swiggy.android.discovery.pageviewmodels.z(11));
        dVar.d(dVarR2);
        dVar.b(dVarR2);
        q qVar = this.o;
        if (!in.swiggy.android.dish.dishviewmodels.s.P(qVar) && !qVar.C()) {
            dVar.f62808i = 0;
        }
        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
            dVar.c(BusinessLine.Instamart);
        }
        this.P = (LambdaSubscriber) dVar.b.p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new v(7, new p1(2, this, dVarR2)), new com.squareup.wire.a(new in.swiggy.android.discovery.pageviewmodels.z(12), 26));
        this.A.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.t0(qVar.c(), this.f42865e, null)));
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = bVar.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            requestId = "null";
        }
        String widgetId = bVar.getWidgetId();
        aVar.getClass();
        HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f42873m;
        String str = this.f42865e;
        this.f42873m.d(aVar2.v(9999, str, "click-sort-filter", str, mapC));
    }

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
    @Override // in.swiggy.android.facets.a
    public final void V0(HashMap map, String str, Pair pair, boolean z, boolean z2) {
        List list;
        Object uVar;
        Integer num;
        int i2;
        HashMap map2;
        HashMap map3;
        in.swiggy.android.tejas.feature.listing.facets.model.l lVar;
        HashMap map4;
        ObservableBoolean observableBoolean;
        map.getClass();
        this.K.clear();
        boolean z3 = true;
        if (W3() && (observableBoolean = this.p) != null) {
            observableBoolean.f(true);
        }
        this.f42871k.invoke();
        if (str != null && !StringsKt.T(str)) {
            this.O = str;
        }
        HashMap map5 = this.D;
        if (map5 == null || map5.isEmpty()) {
            this.D = R3(map);
        } else {
            HashMap mapR3 = R3(map);
            if (mapR3 != null && (map4 = this.D) != null) {
                map4.putAll(mapR3);
            }
        }
        if (pair != null && (lVar = (in.swiggy.android.tejas.feature.listing.facets.model.l) pair.b) != null) {
            Long selectedMin = lVar.getSelectedMin();
            Long selectedMax = lVar.getSelectedMax();
            if (selectedMin != null && selectedMax != null) {
                this.E = new Pair(pair.f87263a, new in.swiggy.android.tejas.feature.search.request.srp.f(selectedMin.longValue(), selectedMax.longValue()));
            }
        }
        y1 y1Var = this.C;
        ObservableField observableField = y1Var.f43029i;
        ObservableField observableField2 = y1Var.f43029i;
        in.swiggy.android.discovery.viewmodels.e eVar = (in.swiggy.android.discovery.viewmodels.e) observableField.b;
        HashMap map6 = eVar != null ? eVar.Z : null;
        q qVar = this.o;
        boolean zP = in.swiggy.android.dish.dishviewmodels.s.P(qVar);
        LinkedHashMap linkedHashMap = this.J;
        if (zP || qVar.C()) {
            if (map6 != null) {
                for (Map.Entry entry : map6.entrySet()) {
                    ArrayList arrayList = new ArrayList();
                    HashMap map7 = this.D;
                    if (Intrinsics.e(map7 != null ? Boolean.valueOf(map7.containsKey(entry.getKey())) : null, Boolean.TRUE)) {
                        ArrayList arrayList2 = new ArrayList();
                        HashMap map8 = this.D;
                        if (map8 != null && (list = (List) map8.get(entry.getKey())) != null) {
                            arrayList2.addAll(list);
                        }
                        for (Facet facet : (Iterable) entry.getValue()) {
                            if (arrayList2.contains(facet)) {
                                arrayList2.remove(facet);
                                arrayList.add(facet);
                            }
                        }
                        HashMap map9 = this.D;
                        if (map9 != null) {
                        }
                    }
                    if (Intrinsics.e(entry.getKey(), "price")) {
                        this.E = null;
                    }
                    linkedHashMap.put(entry.getKey(), arrayList);
                }
            }
        } else if (map6 != null) {
            for (Map.Entry entry2 : map6.entrySet()) {
                HashMap map10 = this.D;
                if (Intrinsics.e(map10 != null ? Boolean.valueOf(map10.containsKey(entry2.getKey())) : null, Boolean.TRUE) && (map3 = this.D) != null) {
                }
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        in.swiggy.android.discovery.viewmodels.e eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField2.b;
        if (eVar2 != null && (map2 = eVar2.Z) != null) {
            map2.clear();
        }
        boolean zW3 = W3();
        ObservableArrayList observableArrayList = this.f42864d;
        if (zW3 && in.swiggy.android.dish.dishviewmodels.s.T(qVar) && !this.z) {
            ArrayList arrayList3 = (ArrayList) this.t.get(Integer.valueOf(this.x.b));
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
            }
            Iterator it = arrayList3.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i3 = -1;
                    break;
                } else if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.discovery.viewmodels.e) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 != -1) {
                this.H = i3;
                arrayList3.subList(i3 + 1, arrayList3.size()).clear();
            }
        } else if (this.F && y1Var.f43032l < observableArrayList.size()) {
            this.H = y1Var.f43032l;
            boolean zW4 = W3();
            int i4 = y1Var.f43032l;
            if (zW4) {
                i4++;
            }
            j4.r(observableArrayList, i4);
        }
        LayoutType layoutTypeO = qVar.o();
        LayoutType layoutType = LayoutType.DINEOUT;
        in.swiggy.android.mvvm.services.k kVar = this.f42867g;
        if (layoutTypeO == layoutType) {
            String str2 = this.f42865e;
            in.swiggy.android.feature.collection.viewmodel.c cVar = new in.swiggy.android.feature.collection.viewmodel.c(kVar.m(Intrinsics.e(str2, "DO-CollectionDetails") ? in.swiggy.android.commonsui.ui.g.dimen_12dp : in.swiggy.android.commonsui.ui.g.dimen_0dp), !W3());
            if (y1Var.a()) {
                cVar.f48263g = false;
                if (Intrinsics.e(str2, "DO-CollectionDetails")) {
                    cVar.f48264h = kVar.m(in.swiggy.android.commonsui.ui.g.dimen_125dp);
                    uVar = cVar;
                } else {
                    cVar.f48264h = kVar.m(in.swiggy.android.commonsui.ui.g.dimen_50dp);
                    uVar = cVar;
                }
            } else {
                cVar.f48263g = !W3();
                cVar.f48264h = kVar.m(in.swiggy.android.commonsui.ui.g.dimen_0dp);
                uVar = cVar;
            }
        } else if (in.swiggy.android.dish.dishviewmodels.s.T(qVar)) {
            uVar = new in.swiggy.android.feature.collection.viewmodel.d(this.r);
        } else {
            uVar = new in.swiggy.android.feature.search.facets.u(kVar.m(qVar.k() == DiscoveryType.LANDING ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_12dp), !W3(), false, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 60);
        }
        y1Var.f43030j.f(uVar);
        if (in.swiggy.android.dish.dishviewmodels.s.T(qVar) && W3() && !this.z) {
            ArrayList arrayList4 = (ArrayList) this.t.get(Integer.valueOf(this.x.b));
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
            }
            arrayList4.add(uVar);
            arrayList4.add(uVar);
            Iterator<T> it2 = this.u.iterator();
            int i5 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i5 = -1;
                    break;
                } else if (((in.swiggy.android.mvvm.base.a) it2.next()) instanceof in.swiggy.android.discovery.viewmodels.e) {
                    break;
                } else {
                    i5++;
                }
            }
            Iterator it3 = arrayList4.iterator();
            int i6 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    i6 = -1;
                    break;
                } else if (((in.swiggy.android.mvvm.base.a) it3.next()) instanceof in.swiggy.android.discovery.viewmodels.e) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i5 != -1) {
                j4.r(this.u, i5 + 1);
            }
            if (i6 != -1 && (i2 = i6 + 1) < arrayList4.size()) {
                this.u.addAll(arrayList4.subList(i2, arrayList4.size()));
            }
            boolean z4 = this.y.b;
            ObservableInt observableInt = this.v;
            if (z4) {
                observableInt.f(i5 + 1);
                this.w.f(-kVar.n(in.swiggy.android.commonsui.ui.g.dimen_2dp));
                this.v.b();
            } else {
                observableInt.f(-1);
            }
        } else {
            observableArrayList.add(uVar);
        }
        if (!V3()) {
            in.swiggy.android.discovery.viewmodels.e eVar3 = (in.swiggy.android.discovery.viewmodels.e) observableField2.b;
            if ((eVar3 != null ? eVar3.d2(str) : true) && qVar.o() != LayoutType.DINEOUT) {
                z3 = false;
            }
        }
        this.L = z3;
        y1Var.f43031k.f(W3() ? 8 : 0);
        if (this.F && (num = (Integer) y1Var.f43033m.b) != null && num.intValue() == 0) {
            this.f42869i.invoke(Integer.valueOf(observableArrayList.indexOf(uVar)), 0);
        }
        this.f42872l.invoke(ApiSource.Filters);
    }

    public final boolean V3() {
        HashMap map = this.D;
        if (map == null) {
            return false;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (!((Collection) ((Map.Entry) it.next()).getValue()).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public final boolean W3() {
        return this.q == FilterUiType.New;
    }

    @Override // in.swiggy.android.facets.a
    public final void r(List list, View view, HashMap map, boolean z) {
        list.getClass();
        view.getClass();
        map.getClass();
        String str = this.f42865e;
        str.getClass();
        this.A.setValue(new in.swiggy.android.commons.utils.l(new e4(list, view, map, new AnalyticsData(str, null, this.f42866f + "~" + str, "impression-image-card-item", "click-image-card-item", null, null, null, 98, null), new ListingFacetUseCase$onSortFilterClicked$1(2, this, k1.class, "onSortItemClicked", "onSortItemClicked(Lin/swiggy/android/tejas/feature/listing/facets/model/SortItem;Ljava/util/HashMap;)V", 0))));
    }
}
