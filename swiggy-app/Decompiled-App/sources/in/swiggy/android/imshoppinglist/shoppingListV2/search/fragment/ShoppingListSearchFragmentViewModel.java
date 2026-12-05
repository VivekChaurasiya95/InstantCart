package in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment;

import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import com.facebook.appevents.iap.t;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.feature.home.bookinghud.f;
import in.swiggy.android.feature.search.j0;
import in.swiggy.android.mxn.grid.nativemxn.j;
import in.swiggy.android.pagination.viewmodels.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class ShoppingListSearchFragmentViewModel extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f53253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j0 f53254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f53255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.b f53256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f53257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f53258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commonsui.lifecycle.a f53259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f53260k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f53261l;
    public final Lazy o;
    public u1 p;
    public final Lazy q;
    public String t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableArrayList f53262m = new ObservableArrayList();
    public final ObservableBoolean n = new ObservableBoolean(false);
    public final Lazy r = LazyKt.lazy(new in.swiggy.android.imOverlay.multivariant.viewmodel.j(26));
    public ShoppingListSearchFragmentName s = ShoppingListSearchFragmentName.NONE;

    public ShoppingListSearchFragmentViewModel() {
        final int i2 = 1;
        this.f53261l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.b
            public final /* synthetic */ ShoppingListSearchFragmentViewModel b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i3 = i2;
                ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel = this.b;
                switch (i3) {
                    case 0:
                        ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel2 = this.b;
                        in.swiggy.android.pagination.d dVar = new in.swiggy.android.pagination.d(shoppingListSearchFragmentViewModel2.f53262m, BusinessLine.Instamart, new ShoppingListSearchFragmentViewModel$paginationDelegate$2$1(0, shoppingListSearchFragmentViewModel2, ShoppingListSearchFragmentViewModel.class, "loadMoreResults", "loadMoreResults()V", 0), new ShoppingListSearchFragmentViewModel$paginationDelegate$2$2(0, shoppingListSearchFragmentViewModel2, ShoppingListSearchFragmentViewModel.class, "retryPagination", "retryPagination()V", 0), null);
                        dagger.b bVar = shoppingListSearchFragmentViewModel2.f53256g;
                        if (bVar != null) {
                            bVar.injectMembers(dVar);
                            return dVar;
                        }
                        Intrinsics.l("paginationDelegateMembersInjector");
                        throw null;
                    case 1:
                        dagger.a aVar = shoppingListSearchFragmentViewModel.f53260k;
                        if (aVar != null) {
                            return Boolean.valueOf(!f.q((IFeatureFlags) aVar.get()).f69592a);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 2:
                        HashMap map = new HashMap();
                        j jVar = shoppingListSearchFragmentViewModel.f53253d;
                        if (jVar == null) {
                            Intrinsics.l("gridWidgetViewProviderV2");
                            throw null;
                        }
                        map.putAll(jVar.a());
                        j0 j0Var = shoppingListSearchFragmentViewModel.f53254e;
                        if (j0Var == null) {
                            Intrinsics.l("searchViewProvider");
                            throw null;
                        }
                        map.putAll((HashMap) j0Var.f50436e.getF87262a());
                        map.putAll(t.E());
                        return map;
                    case 3:
                        Bundle bundle = shoppingListSearchFragmentViewModel.f57508a;
                        Object obj = bundle != null ? bundle.get("parentData") : null;
                        if (obj instanceof ArrayList) {
                            return (ArrayList) obj;
                        }
                        return null;
                    case 4:
                        Bundle bundle2 = shoppingListSearchFragmentViewModel.f57508a;
                        return (bundle2 == null || (string = bundle2.getString("metadata")) == null) ? "" : string;
                    default:
                        ObservableArrayList observableArrayList = shoppingListSearchFragmentViewModel.f53262m;
                        in.swiggy.android.commonsui.lifecycle.a aVar2 = shoppingListSearchFragmentViewModel.f53259j;
                        if (aVar2 != null) {
                            return new in.swiggy.android.listingkit.f((List) observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, aVar2, true, 62);
                        }
                        Intrinsics.l("lifeCycleHandler");
                        throw null;
                }
            }
        });
        final int i3 = 2;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.b
            public final /* synthetic */ ShoppingListSearchFragmentViewModel b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i4 = i3;
                ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel = this.b;
                switch (i4) {
                    case 0:
                        ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel2 = this.b;
                        in.swiggy.android.pagination.d dVar = new in.swiggy.android.pagination.d(shoppingListSearchFragmentViewModel2.f53262m, BusinessLine.Instamart, new ShoppingListSearchFragmentViewModel$paginationDelegate$2$1(0, shoppingListSearchFragmentViewModel2, ShoppingListSearchFragmentViewModel.class, "loadMoreResults", "loadMoreResults()V", 0), new ShoppingListSearchFragmentViewModel$paginationDelegate$2$2(0, shoppingListSearchFragmentViewModel2, ShoppingListSearchFragmentViewModel.class, "retryPagination", "retryPagination()V", 0), null);
                        dagger.b bVar = shoppingListSearchFragmentViewModel2.f53256g;
                        if (bVar != null) {
                            bVar.injectMembers(dVar);
                            return dVar;
                        }
                        Intrinsics.l("paginationDelegateMembersInjector");
                        throw null;
                    case 1:
                        dagger.a aVar = shoppingListSearchFragmentViewModel.f53260k;
                        if (aVar != null) {
                            return Boolean.valueOf(!f.q((IFeatureFlags) aVar.get()).f69592a);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 2:
                        HashMap map = new HashMap();
                        j jVar = shoppingListSearchFragmentViewModel.f53253d;
                        if (jVar == null) {
                            Intrinsics.l("gridWidgetViewProviderV2");
                            throw null;
                        }
                        map.putAll(jVar.a());
                        j0 j0Var = shoppingListSearchFragmentViewModel.f53254e;
                        if (j0Var == null) {
                            Intrinsics.l("searchViewProvider");
                            throw null;
                        }
                        map.putAll((HashMap) j0Var.f50436e.getF87262a());
                        map.putAll(t.E());
                        return map;
                    case 3:
                        Bundle bundle = shoppingListSearchFragmentViewModel.f57508a;
                        Object obj = bundle != null ? bundle.get("parentData") : null;
                        if (obj instanceof ArrayList) {
                            return (ArrayList) obj;
                        }
                        return null;
                    case 4:
                        Bundle bundle2 = shoppingListSearchFragmentViewModel.f57508a;
                        return (bundle2 == null || (string = bundle2.getString("metadata")) == null) ? "" : string;
                    default:
                        ObservableArrayList observableArrayList = shoppingListSearchFragmentViewModel.f53262m;
                        in.swiggy.android.commonsui.lifecycle.a aVar2 = shoppingListSearchFragmentViewModel.f53259j;
                        if (aVar2 != null) {
                            return new in.swiggy.android.listingkit.f((List) observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, aVar2, true, 62);
                        }
                        Intrinsics.l("lifeCycleHandler");
                        throw null;
                }
            }
        });
        final int i4 = 0;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.b
            public final /* synthetic */ ShoppingListSearchFragmentViewModel b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i5 = i4;
                ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel = this.b;
                switch (i5) {
                    case 0:
                        ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel2 = this.b;
                        in.swiggy.android.pagination.d dVar = new in.swiggy.android.pagination.d(shoppingListSearchFragmentViewModel2.f53262m, BusinessLine.Instamart, new ShoppingListSearchFragmentViewModel$paginationDelegate$2$1(0, shoppingListSearchFragmentViewModel2, ShoppingListSearchFragmentViewModel.class, "loadMoreResults", "loadMoreResults()V", 0), new ShoppingListSearchFragmentViewModel$paginationDelegate$2$2(0, shoppingListSearchFragmentViewModel2, ShoppingListSearchFragmentViewModel.class, "retryPagination", "retryPagination()V", 0), null);
                        dagger.b bVar = shoppingListSearchFragmentViewModel2.f53256g;
                        if (bVar != null) {
                            bVar.injectMembers(dVar);
                            return dVar;
                        }
                        Intrinsics.l("paginationDelegateMembersInjector");
                        throw null;
                    case 1:
                        dagger.a aVar = shoppingListSearchFragmentViewModel.f53260k;
                        if (aVar != null) {
                            return Boolean.valueOf(!f.q((IFeatureFlags) aVar.get()).f69592a);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 2:
                        HashMap map = new HashMap();
                        j jVar = shoppingListSearchFragmentViewModel.f53253d;
                        if (jVar == null) {
                            Intrinsics.l("gridWidgetViewProviderV2");
                            throw null;
                        }
                        map.putAll(jVar.a());
                        j0 j0Var = shoppingListSearchFragmentViewModel.f53254e;
                        if (j0Var == null) {
                            Intrinsics.l("searchViewProvider");
                            throw null;
                        }
                        map.putAll((HashMap) j0Var.f50436e.getF87262a());
                        map.putAll(t.E());
                        return map;
                    case 3:
                        Bundle bundle = shoppingListSearchFragmentViewModel.f57508a;
                        Object obj = bundle != null ? bundle.get("parentData") : null;
                        if (obj instanceof ArrayList) {
                            return (ArrayList) obj;
                        }
                        return null;
                    case 4:
                        Bundle bundle2 = shoppingListSearchFragmentViewModel.f57508a;
                        return (bundle2 == null || (string = bundle2.getString("metadata")) == null) ? "" : string;
                    default:
                        ObservableArrayList observableArrayList = shoppingListSearchFragmentViewModel.f53262m;
                        in.swiggy.android.commonsui.lifecycle.a aVar2 = shoppingListSearchFragmentViewModel.f53259j;
                        if (aVar2 != null) {
                            return new in.swiggy.android.listingkit.f((List) observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, aVar2, true, 62);
                        }
                        Intrinsics.l("lifeCycleHandler");
                        throw null;
                }
            }
        });
        final int i5 = 3;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.b
            public final /* synthetic */ ShoppingListSearchFragmentViewModel b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i6 = i5;
                ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel = this.b;
                switch (i6) {
                    case 0:
                        ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel2 = this.b;
                        in.swiggy.android.pagination.d dVar = new in.swiggy.android.pagination.d(shoppingListSearchFragmentViewModel2.f53262m, BusinessLine.Instamart, new ShoppingListSearchFragmentViewModel$paginationDelegate$2$1(0, shoppingListSearchFragmentViewModel2, ShoppingListSearchFragmentViewModel.class, "loadMoreResults", "loadMoreResults()V", 0), new ShoppingListSearchFragmentViewModel$paginationDelegate$2$2(0, shoppingListSearchFragmentViewModel2, ShoppingListSearchFragmentViewModel.class, "retryPagination", "retryPagination()V", 0), null);
                        dagger.b bVar = shoppingListSearchFragmentViewModel2.f53256g;
                        if (bVar != null) {
                            bVar.injectMembers(dVar);
                            return dVar;
                        }
                        Intrinsics.l("paginationDelegateMembersInjector");
                        throw null;
                    case 1:
                        dagger.a aVar = shoppingListSearchFragmentViewModel.f53260k;
                        if (aVar != null) {
                            return Boolean.valueOf(!f.q((IFeatureFlags) aVar.get()).f69592a);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 2:
                        HashMap map = new HashMap();
                        j jVar = shoppingListSearchFragmentViewModel.f53253d;
                        if (jVar == null) {
                            Intrinsics.l("gridWidgetViewProviderV2");
                            throw null;
                        }
                        map.putAll(jVar.a());
                        j0 j0Var = shoppingListSearchFragmentViewModel.f53254e;
                        if (j0Var == null) {
                            Intrinsics.l("searchViewProvider");
                            throw null;
                        }
                        map.putAll((HashMap) j0Var.f50436e.getF87262a());
                        map.putAll(t.E());
                        return map;
                    case 3:
                        Bundle bundle = shoppingListSearchFragmentViewModel.f57508a;
                        Object obj = bundle != null ? bundle.get("parentData") : null;
                        if (obj instanceof ArrayList) {
                            return (ArrayList) obj;
                        }
                        return null;
                    case 4:
                        Bundle bundle2 = shoppingListSearchFragmentViewModel.f57508a;
                        return (bundle2 == null || (string = bundle2.getString("metadata")) == null) ? "" : string;
                    default:
                        ObservableArrayList observableArrayList = shoppingListSearchFragmentViewModel.f53262m;
                        in.swiggy.android.commonsui.lifecycle.a aVar2 = shoppingListSearchFragmentViewModel.f53259j;
                        if (aVar2 != null) {
                            return new in.swiggy.android.listingkit.f((List) observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, aVar2, true, 62);
                        }
                        Intrinsics.l("lifeCycleHandler");
                        throw null;
                }
            }
        });
        final int i6 = 4;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.b
            public final /* synthetic */ ShoppingListSearchFragmentViewModel b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i7 = i6;
                ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel = this.b;
                switch (i7) {
                    case 0:
                        ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel2 = this.b;
                        in.swiggy.android.pagination.d dVar = new in.swiggy.android.pagination.d(shoppingListSearchFragmentViewModel2.f53262m, BusinessLine.Instamart, new ShoppingListSearchFragmentViewModel$paginationDelegate$2$1(0, shoppingListSearchFragmentViewModel2, ShoppingListSearchFragmentViewModel.class, "loadMoreResults", "loadMoreResults()V", 0), new ShoppingListSearchFragmentViewModel$paginationDelegate$2$2(0, shoppingListSearchFragmentViewModel2, ShoppingListSearchFragmentViewModel.class, "retryPagination", "retryPagination()V", 0), null);
                        dagger.b bVar = shoppingListSearchFragmentViewModel2.f53256g;
                        if (bVar != null) {
                            bVar.injectMembers(dVar);
                            return dVar;
                        }
                        Intrinsics.l("paginationDelegateMembersInjector");
                        throw null;
                    case 1:
                        dagger.a aVar = shoppingListSearchFragmentViewModel.f53260k;
                        if (aVar != null) {
                            return Boolean.valueOf(!f.q((IFeatureFlags) aVar.get()).f69592a);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 2:
                        HashMap map = new HashMap();
                        j jVar = shoppingListSearchFragmentViewModel.f53253d;
                        if (jVar == null) {
                            Intrinsics.l("gridWidgetViewProviderV2");
                            throw null;
                        }
                        map.putAll(jVar.a());
                        j0 j0Var = shoppingListSearchFragmentViewModel.f53254e;
                        if (j0Var == null) {
                            Intrinsics.l("searchViewProvider");
                            throw null;
                        }
                        map.putAll((HashMap) j0Var.f50436e.getF87262a());
                        map.putAll(t.E());
                        return map;
                    case 3:
                        Bundle bundle = shoppingListSearchFragmentViewModel.f57508a;
                        Object obj = bundle != null ? bundle.get("parentData") : null;
                        if (obj instanceof ArrayList) {
                            return (ArrayList) obj;
                        }
                        return null;
                    case 4:
                        Bundle bundle2 = shoppingListSearchFragmentViewModel.f57508a;
                        return (bundle2 == null || (string = bundle2.getString("metadata")) == null) ? "" : string;
                    default:
                        ObservableArrayList observableArrayList = shoppingListSearchFragmentViewModel.f53262m;
                        in.swiggy.android.commonsui.lifecycle.a aVar2 = shoppingListSearchFragmentViewModel.f53259j;
                        if (aVar2 != null) {
                            return new in.swiggy.android.listingkit.f((List) observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, aVar2, true, 62);
                        }
                        Intrinsics.l("lifeCycleHandler");
                        throw null;
                }
            }
        });
        final int i7 = 5;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.b
            public final /* synthetic */ ShoppingListSearchFragmentViewModel b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String string;
                int i8 = i7;
                ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel = this.b;
                switch (i8) {
                    case 0:
                        ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel2 = this.b;
                        in.swiggy.android.pagination.d dVar = new in.swiggy.android.pagination.d(shoppingListSearchFragmentViewModel2.f53262m, BusinessLine.Instamart, new ShoppingListSearchFragmentViewModel$paginationDelegate$2$1(0, shoppingListSearchFragmentViewModel2, ShoppingListSearchFragmentViewModel.class, "loadMoreResults", "loadMoreResults()V", 0), new ShoppingListSearchFragmentViewModel$paginationDelegate$2$2(0, shoppingListSearchFragmentViewModel2, ShoppingListSearchFragmentViewModel.class, "retryPagination", "retryPagination()V", 0), null);
                        dagger.b bVar = shoppingListSearchFragmentViewModel2.f53256g;
                        if (bVar != null) {
                            bVar.injectMembers(dVar);
                            return dVar;
                        }
                        Intrinsics.l("paginationDelegateMembersInjector");
                        throw null;
                    case 1:
                        dagger.a aVar = shoppingListSearchFragmentViewModel.f53260k;
                        if (aVar != null) {
                            return Boolean.valueOf(!f.q((IFeatureFlags) aVar.get()).f69592a);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 2:
                        HashMap map = new HashMap();
                        j jVar = shoppingListSearchFragmentViewModel.f53253d;
                        if (jVar == null) {
                            Intrinsics.l("gridWidgetViewProviderV2");
                            throw null;
                        }
                        map.putAll(jVar.a());
                        j0 j0Var = shoppingListSearchFragmentViewModel.f53254e;
                        if (j0Var == null) {
                            Intrinsics.l("searchViewProvider");
                            throw null;
                        }
                        map.putAll((HashMap) j0Var.f50436e.getF87262a());
                        map.putAll(t.E());
                        return map;
                    case 3:
                        Bundle bundle = shoppingListSearchFragmentViewModel.f57508a;
                        Object obj = bundle != null ? bundle.get("parentData") : null;
                        if (obj instanceof ArrayList) {
                            return (ArrayList) obj;
                        }
                        return null;
                    case 4:
                        Bundle bundle2 = shoppingListSearchFragmentViewModel.f57508a;
                        return (bundle2 == null || (string = bundle2.getString("metadata")) == null) ? "" : string;
                    default:
                        ObservableArrayList observableArrayList = shoppingListSearchFragmentViewModel.f53262m;
                        in.swiggy.android.commonsui.lifecycle.a aVar2 = shoppingListSearchFragmentViewModel.f53259j;
                        if (aVar2 != null) {
                            return new in.swiggy.android.listingkit.f((List) observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, aVar2, true, 62);
                        }
                        Intrinsics.l("lifeCycleHandler");
                        throw null;
                }
            }
        });
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void L3() {
        HashMap mapE = p0.e(new Pair("bl", "IM"));
        BusinessLine businessLine = BusinessLine.Instamart;
        ArrayList arrayList = (ArrayList) this.u.getF87262a();
        String str = this.f53258i;
        if (str == null) {
            Intrinsics.l("screenName");
            throw null;
        }
        businessLine.getClass();
        HashMap map = new HashMap();
        map.putAll(mapE);
        map.put("screenName", str);
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
        map.remove("storeId");
        arrayList2.add(map);
        try {
            String strC = in.swiggy.android.tejas.commons.utils.a.a().c(arrayList2);
            if (strC == null) {
                strC = "-";
            }
            mapE.put("parentData", strC);
        } catch (Exception unused) {
        }
        dagger.a aVar = this.f53257h;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) aVar.get();
        dagger.a aVar3 = this.f53257h;
        if (aVar3 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) aVar3.get();
        String str2 = this.f53258i;
        if (str2 != null) {
            aVar2.p(aVar4.v(9999, str2, "-", "-", mapE));
        } else {
            Intrinsics.l("screenName");
            throw null;
        }
    }

    public final in.swiggy.android.pagination.d R3() {
        return (in.swiggy.android.pagination.d) this.q.getF87262a();
    }

    public final dagger.a S3() {
        dagger.a aVar = this.f53255f;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("stateManager");
        throw null;
    }

    public final void T3() {
        if (this.s == ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_SEARCH_RESULT) {
            ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.f53262m;
            if (observableArrayList.isEmpty()) {
                return;
            }
            u1 u1Var = this.p;
            if (u1Var == null || !u1Var.a()) {
                if (!observableArrayList.isEmpty()) {
                    for (in.swiggy.android.mvvm.base.a aVar : observableArrayList) {
                        if ((aVar instanceof in.swiggy.android.pagination.viewmodels.f) | (aVar instanceof in.swiggy.android.mxn.instamart.shoppingList.shimmer.a) | (aVar instanceof in.swiggy.android.viewmodelfactoryutils.d) | (aVar instanceof g)) {
                            return;
                        }
                    }
                }
                this.p = n.w(ViewModelKt.getViewModelScope(this), null, null, new ShoppingListSearchFragmentViewModel$loadMoreResults$1(this, null), 3);
            }
        }
    }
}
