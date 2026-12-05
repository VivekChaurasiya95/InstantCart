package in.swiggy.android.imshoppinglist.viewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mxn.grid.nativemxn.j;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.instamart.item.grid.viewModel.f0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.instamart_widgets_kit.pdp.a {
    public final ArrayList A;
    public final ObservableArrayList B;
    public final q0 C;
    public final q0 D;
    public final q0 E;
    public final q0 F;
    public int G;
    public boolean H;
    public ItemWidgetType I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;
    public final ObservableBoolean O;
    public final in.swiggy.android.listingkit.c P;
    public final Lazy Q;
    public final in.swiggy.android.mxn.grid.helpers.f R;
    public final h S;
    public final Lazy T;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f53388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f53389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y f53390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f53391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f53392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonsui.lifecycle.a f53393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f53394j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.b f53395k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f53396l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public j f53397m;
    public in.swiggy.android.instamart.repository.k n;
    public dagger.a o;
    public in.swiggy.koordinates.compass.core.b p;
    public in.swiggy.android.mvvm.services.k q;
    public dagger.a r;
    public in.swiggy.android.commons.utils.contextservice.c s;
    public IFeatureFlags t;
    public in.swiggy.android.widget.instamart.item.kit.dependencies.a u;
    public dagger.a v;
    public in.swiggy.android.mxn.instamart.pdp.a w;
    public final MutableLiveData x;
    public ArrayList y;
    public final HashMap z;

    public i(dagger.a aVar, dagger.a aVar2, y yVar, k kVar, SharedPreferences sharedPreferences, in.swiggy.android.commonsui.lifecycle.a aVar3) {
        aVar.getClass();
        aVar2.getClass();
        yVar.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        this.f53388d = aVar;
        this.f53389e = aVar2;
        this.f53390f = yVar;
        this.f53391g = kVar;
        this.f53392h = sharedPreferences;
        this.f53393i = aVar3;
        this.x = new MutableLiveData();
        this.y = new ArrayList();
        this.z = p0.e(new Pair("bl", "IM"));
        this.A = new ArrayList();
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.B = observableArrayList;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(null);
        this.C = q0VarA;
        this.D = q0VarA;
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(Boolean.TRUE);
        this.E = q0VarA2;
        this.F = q0VarA2;
        this.G = 5;
        this.I = ItemWidgetType.VIEW_TYPE_OIC_V4_PRICE_FIRST;
        this.J = LazyKt.lazy(new in.swiggy.android.imOverlay.multivariant.viewmodel.j(28));
        this.K = LazyKt.lazy(new g(this, 0));
        this.L = LazyKt.lazy(new g(this, 1));
        this.M = LazyKt.lazy(new g(this, 2));
        this.N = LazyKt.lazy(new g(this, 3));
        this.O = new ObservableBoolean(false);
        this.P = new in.swiggy.android.listingkit.c();
        this.Q = LazyKt.lazy(new g(this, 4));
        this.R = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, null, null, null, 30);
        this.S = new h(this);
        this.T = LazyKt.lazy(new g(this, 5));
    }

    public static final Object R3(i iVar, String str, SuspendLambda suspendLambda) {
        dagger.a aVar = iVar.o;
        Integer num = null;
        if (aVar == null) {
            Intrinsics.l("instamartSearchRepository");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.instamart.repository.h hVar = (in.swiggy.android.instamart.repository.h) obj;
        in.swiggy.koordinates.compass.core.b bVar = iVar.p;
        if (bVar == null) {
            Intrinsics.l("locationContext");
            throw null;
        }
        double d2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a.f85061a;
        in.swiggy.koordinates.compass.core.b bVar2 = iVar.p;
        if (bVar2 == null) {
            Intrinsics.l("locationContext");
            throw null;
        }
        double d3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar2).f85010f.getValue()).f84864a.b;
        dagger.a aVar2 = iVar.r;
        if (aVar2 == null) {
            Intrinsics.l("instamartStoreIdRepository");
            throw null;
        }
        Object obj2 = aVar2.get();
        obj2.getClass();
        StoreType storeType = StoreType.PRIMARY;
        String strF = ((in.swiggy.android.instamart.repository.k) obj2).f(storeType);
        if (strF == null) {
            e0 cart = iVar.f53390f.getCart();
            strF = cart instanceof c0 ? l.L(((c0) cart).f52017a.f52260a).c(storeType) : null;
        }
        String str2 = strF;
        dagger.a aVar3 = iVar.r;
        if (aVar3 == null) {
            Intrinsics.l("instamartStoreIdRepository");
            throw null;
        }
        String strF2 = ((in.swiggy.android.instamart.repository.k) aVar3.get()).f(StoreType.SECONDARY);
        dagger.a aVar4 = iVar.r;
        if (aVar4 == null) {
            Intrinsics.l("instamartStoreIdRepository");
            throw null;
        }
        String strC = ((in.swiggy.android.instamart.repository.k) aVar4.get()).c();
        String str3 = "";
        return kotlinx.coroutines.flow.i.k(hVar.c(d2, d3, null, str2, strF2, strC, "search", new in.swiggy.android.tejas.feature.search.request.srp.e(str, str3, str3, num)), suspendLambda);
    }

    public static final f S3(i iVar, int i2, ArrayList arrayList, String str) {
        int size = iVar.B.size() + i2;
        HashMap map = new HashMap();
        in.swiggy.android.instamart.repository.k kVar = iVar.n;
        if (kVar == null) {
            Intrinsics.l("storeIdRepository");
            throw null;
        }
        String strF = kVar.f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "";
        }
        map.put("storeId", strF);
        map.put("bl", "IM");
        map.put("listText", str);
        map.put("vposW", String.valueOf(size));
        AnalyticsData analyticsData = new AnalyticsData("easy-cart-halfcard", "", null, "impression-menu-widget", "click-cta", Integer.valueOf(size), null, map, 64, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = iVar.y;
        if (arrayList3 != null) {
            arrayList2.addAll(arrayList3);
        }
        Map<String, String> extraData = analyticsData.getExtraData();
        HashMap map2 = extraData instanceof HashMap ? (HashMap) extraData : null;
        if (map2 != null) {
            arrayList2.add(map2);
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        int size2 = arrayList.size();
        ItemWidgetType itemWidgetType = iVar.I;
        in.swiggy.android.composer.feature.bundlevalueoffercomms.ui.a aVar = new in.swiggy.android.composer.feature.bundlevalueoffercomms.ui.a(1, iVar, ref$ObjectRef);
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar2 = iVar.u;
        if (aVar2 == null) {
            Intrinsics.l("instamartDependenciesProvider");
            throw null;
        }
        in.swiggy.android.mxn.feature.floatingwidget.view.a aVar3 = aVar2.f74370a;
        if (aVar2 == null) {
            Intrinsics.l("instamartDependenciesProvider");
            throw null;
        }
        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = aVar2.b;
        GridLayout gridLayout = new GridLayout(1, size2, true, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, new ContainerStyle(new Padding(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, null, null, null, null, null, null, null, 510, null), null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16775808, null);
        DimensionType dimensionType = DimensionType.TYPE_RELATIVE;
        Dimension dimension = new Dimension(dimensionType, 0.1f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH);
        DimensionReference dimensionReference = DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH;
        in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, new Dimension(dimensionType, 0.33f, dimensionReference), dimension, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        dagger.b bVar = iVar.f53395k;
        if (bVar == null) {
            Intrinsics.l("injectService");
            throw null;
        }
        bVar.injectMembers(dVar);
        int iD = dVar.d();
        int iE = dVar.e();
        HashMap map3 = iVar.z;
        in.swiggy.android.imCart.listeners.k kVar2 = (in.swiggy.android.imCart.listeners.k) iVar.T.getF87262a();
        GridItemOrdering gridItemOrdering = GridItemOrdering.ROW_WISE;
        g gVar = new g(iVar, 6);
        if (iVar.u == null) {
            Intrinsics.l("instamartDependenciesProvider");
            throw null;
        }
        HashMap map4 = new HashMap();
        kotlin.jvm.internal.f fVarA = q.a(u.class);
        WidgetVariant widgetVariant = WidgetVariant.VARIANT_INSTAMART_SEARCH;
        map4.put(fVarA, widgetVariant);
        map4.put(q.a(in.swiggy.android.widget.instamart.item.kit.marker.b.class), widgetVariant);
        f0 f0VarB = in.swiggy.android.mxn.feature.floatingwidget.view.a.b(aVar3, map3, itemWidgetType, iE, iD, i2, "imShoppingList", "-", aVar, null, kVar2, 2, size2, gridItemOrdering, gVar, map4, aVar4, in.swiggy.android.instamart.utils.b.b(new Dimension(dimensionType, 0.33f, dimensionReference), size2));
        ItemWidgetType itemWidgetType2 = iVar.I;
        in.swiggy.android.analytics.interfaces.a aVar5 = iVar.f53396l;
        if (aVar5 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.mvvm.services.k kVar3 = iVar.q;
        if (kVar3 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        in.swiggy.android.commonsui.lifecycle.a aVar6 = iVar.f53393i;
        boolean zBooleanValue = ((Boolean) iVar.N.getF87262a()).booleanValue();
        j jVar = iVar.f53397m;
        if (jVar == null) {
            Intrinsics.l("gridWidgetViewProviderV2");
            throw null;
        }
        f fVar = new f(str, arrayList, itemWidgetType2, f0VarB, analyticsData, aVar5, new in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.c(arrayList2, 13), kVar3, aVar6, zBooleanValue, jVar, new in.swiggy.android.dls.span.d(20, iVar, arrayList2));
        ref$ObjectRef.f87429a = fVar;
        return fVar;
    }

    public static final ArrayList T3(i iVar, in.swiggy.android.tejas.feature.listing.l lVar) {
        List items;
        ItemWidgetType itemWidgetTypeK;
        iVar.getClass();
        List listI = lVar.i();
        ArrayList<IMProductWithAnalytics> arrayList = new ArrayList();
        Iterator it = listI.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            if ((listingCardEntity instanceof GridEntity ? (GridEntity) listingCardEntity : null) != null) {
                GridWidgetItem widgetItem = ((GridEntity) listingCardEntity).getData().getWidgetItem();
                in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
                if (aVar == null || (itemWidgetTypeK = aVar.k()) == null) {
                    itemWidgetTypeK = ItemWidgetType.VIEW_TYPE_OIC_V4_PRICE_FIRST;
                }
                iVar.I = itemWidgetTypeK;
                if (aVar == null || (items = aVar.getItems()) == null) {
                    items = EmptyList.f87280a;
                }
                if (items == null) {
                }
                kotlin.collections.f0.u(items, arrayList);
            }
            items = EmptyList.f87280a;
            kotlin.collections.f0.u(items, arrayList);
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (IMProductWithAnalytics iMProductWithAnalytics : arrayList) {
            AnalyticsData analyticsData = iMProductWithAnalytics.getAnalyticsData();
            arrayList2.add(IMProductWithAnalytics.copy$default(iMProductWithAnalytics, null, analyticsData != null ? AnalyticsData.copy$default(analyticsData, "easy-cart-halfcard", null, null, null, null, null, null, null, 254, null) : null, null, null, null, false, 61, null));
        }
        return arrayList2;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        ((h1) this.f53388d.get()).h();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        ((h1) this.f53388d.get()).i(ViewModelKt.getViewModelScope(this));
    }

    public final void U3(ObservableArrayList observableArrayList, int i2, ObservableInt observableInt, int[] iArr) {
        if (i2 >= observableArrayList.size() || i2 < 0) {
            return;
        }
        in.swiggy.android.mxn.instamart.pdp.a aVar = this.w;
        if (aVar != null) {
            aVar.j();
        }
        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) observableArrayList.get(i2);
        in.swiggy.android.mxn.instamart.pdp.a aVar3 = new in.swiggy.android.mxn.instamart.pdp.a(observableArrayList);
        dagger.a aVar4 = this.v;
        if (aVar4 == null) {
            Intrinsics.l("imPdpRendererMembersInjector");
            throw null;
        }
        ((dagger.b) aVar4.get()).injectMembers(aVar3);
        in.swiggy.android.mxn.instamart.pdp.a.i(aVar3, observableInt, new ObservableInt(), iArr, i2, aVar2, null, 192);
        this.w = aVar3;
    }

    public final void V3() {
        W3(0);
        n.w(ViewModelKt.getViewModelScope(this), null, null, new ShoppingListResultsFragmentViewModel$loadSearchResults$1(this, null), 3);
    }

    public final void W3(int i2) {
        in.swiggy.android.mvvm.services.k kVar = this.q;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        n.w(ViewModelKt.getViewModelScope(this), null, null, new ShoppingListResultsFragmentViewModel$updateHeaderText$1(this, kVar.d(in.swiggy.android.imshoppinglist.f.shopping_list_result_header, Integer.valueOf(i2), Integer.valueOf(this.A.size())), null), 3);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        ((h1) this.f53388d.get()).f(ViewModelKt.getViewModelScope(this));
        n.w(ViewModelKt.getViewModelScope(this), null, null, new ShoppingListResultsFragmentViewModel$listenForNativeImCartChanges$1(this, null), 3);
        n.w(ViewModelKt.getViewModelScope(this), null, null, new ShoppingListResultsFragmentViewModel$listenForNativeImCartChanges$2(this, null), 3);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        dagger.a aVar = this.f53394j;
        if (aVar == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        Object obj = aVar.get();
        io.reactivex.disposables.a aVar2 = obj instanceof io.reactivex.disposables.a ? (io.reactivex.disposables.a) obj : null;
        if (aVar2 != null) {
            aVar2.dispose();
        }
    }
}
