package in.swiggy.android.imshoppinglist.shoppingListV2.search;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragmentName;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.handlers.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f53284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f53285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f53286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f53287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f53288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f53289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f53290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f53291k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f53292l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f53293m;
    public final Lazy n;
    public final ObservableBoolean o;
    public final ObservableField p;
    public final ObservableBoolean q;
    public boolean r;
    public final Lazy s;
    public final Lazy t;
    public final j0 u;
    public final d0 v;

    public j(dagger.a aVar) {
        aVar.getClass();
        this.f53284d = aVar;
        this.f53289i = "-";
        this.f53292l = LazyKt.lazy(new g(this, 1));
        this.f53293m = LazyKt.lazy(new g(this, 2));
        this.n = LazyKt.lazy(new g(this, 0));
        this.o = new ObservableBoolean(false);
        this.p = new ObservableField();
        this.q = new ObservableBoolean(false);
        this.s = LazyKt.lazy(new g(this, 3));
        this.t = LazyKt.lazy(new g(this, 4));
        j0 j0VarB = k.b(0, 0, null, 7);
        this.u = j0VarB;
        this.v = kotlinx.coroutines.flow.i.c(j0VarB);
    }

    public final dagger.a R3() {
        dagger.a aVar = this.f53290j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final boolean S3() {
        if (this.r) {
            return true;
        }
        boolean z = ((SharedPreferences) this.f53284d.get()).getBoolean("KEY_INFO_POPUP_SHOWN", false);
        this.r = z;
        return z;
    }

    public final d0 T3() {
        return this.v;
    }

    public final in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g U3() {
        return (in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g) this.n.getF87262a();
    }

    public final void V3(Intent intent) {
        String string;
        intent.getClass();
        this.f57508a = intent.getExtras();
        Bundle extras = intent.getExtras();
        if (extras == null || (string = extras.getString("query")) == null) {
            string = "";
        }
        if (!StringsKt.T(string)) {
            X3(string);
            return;
        }
        this.f53289i = "store-menu-pre-search-list-instamart";
        n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new ShoppingListSearchViewModel$loadLanding$$inlined$ioScope$1(this, null), 2);
        dagger.a aVar = this.f53288h;
        if (aVar == null) {
            Intrinsics.l("topFragmentProvider");
            throw null;
        }
        ShoppingListSearchFragmentName shoppingListSearchFragmentNameL = ((in.swiggy.android.imshoppinglist.shoppingListV2.search.service.e) ((in.swiggy.android.imshoppinglist.shoppingListV2.search.service.a) aVar.get())).l();
        ShoppingListSearchFragmentName shoppingListSearchFragmentName = ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_LANDING;
        if (shoppingListSearchFragmentNameL != shoppingListSearchFragmentName) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("parentData", (ArrayList) this.s.getF87262a());
            b4(new b(shoppingListSearchFragmentName, bundle));
        }
    }

    public final void W3(ShoppingListSearchFragmentName shoppingListSearchFragmentName) {
        shoppingListSearchFragmentName.getClass();
        int i2 = i.f53283a[shoppingListSearchFragmentName.ordinal()];
        dagger.a aVar = this.f53284d;
        ObservableBoolean observableBoolean = this.q;
        if (i2 == 1) {
            this.f53289i = "store-menu-pre-search-list-instamart";
            in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g gVarU3 = U3();
            ObservableField observableField = gVarU3.f53309i;
            String str = (String) observableField.b;
            if (str != null && str.length() != 0) {
                observableField.f("");
            }
            gVarU3.f53303c = "";
            c4();
            observableBoolean.f(!S3());
            Object obj = aVar.get();
            obj.getClass();
            com.facebook.appevents.internal.e.O((SharedPreferences) obj, "KEY_INFO_POPUP_SHOWN", Boolean.TRUE);
            return;
        }
        if (i2 == 2) {
            this.f53289i = "store-menu-search-suggestion-list-instamart";
            this.o.f(false);
            observableBoolean.f(false);
        } else if (i2 != 3) {
            if (i2 == 4) {
                return;
            }
            p.j();
        } else {
            this.f53289i = "store-menu-search-list-instamart";
            c4();
            observableBoolean.f(!S3());
            Object obj2 = aVar.get();
            obj2.getClass();
            com.facebook.appevents.internal.e.O((SharedPreferences) obj2, "KEY_INFO_POPUP_SHOWN", Boolean.TRUE);
        }
    }

    public final void X3(String str) {
        this.f53289i = "store-menu-search-list-instamart";
        n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new ShoppingListSearchViewModel$loadResults$$inlined$ioScope$1(null, this, str), 2);
        U3().f53309i.f(str);
        dagger.a aVar = this.f53288h;
        if (aVar == null) {
            Intrinsics.l("topFragmentProvider");
            throw null;
        }
        ShoppingListSearchFragmentName shoppingListSearchFragmentNameL = ((in.swiggy.android.imshoppinglist.shoppingListV2.search.service.e) ((in.swiggy.android.imshoppinglist.shoppingListV2.search.service.a) aVar.get())).l();
        ShoppingListSearchFragmentName shoppingListSearchFragmentName = ShoppingListSearchFragmentName.SHOPPING_LIST_SEARCH_SEARCH_RESULT;
        if (shoppingListSearchFragmentNameL != shoppingListSearchFragmentName) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("parentData", (ArrayList) this.s.getF87262a());
            bundle.putString("shopping_list_search_query", str);
            bundle.putString("metadata", (String) this.t.getF87262a());
            b4(new b(shoppingListSearchFragmentName, bundle));
        }
        in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g gVarU3 = U3();
        gVarU3.f53311k.f(false);
        gVarU3.f53306f.f(false);
    }

    public final void Y3(String str) {
        str.getClass();
        dagger.a aVar = this.f53291k;
        if (aVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        StringBuilder sbZ = l.z("swiggy://stores/instamart/shopping-list?listId=", str);
        com.facebook.appevents.j.i(sbZ, Boolean.TRUE, "isFullScreen");
        in.swiggy.android.listingkit.interfaces.k.q((in.swiggy.android.listingkit.interfaces.k) obj, "OPEN_SHOPPING_LIST", sbZ.toString(), null, a0.e(p0.e(new Pair("parentData", this.f53289i))), 4);
    }

    public final void Z3() {
        ((in.swiggy.android.analytics.interfaces.a) R3().get()).d(((in.swiggy.android.analytics.interfaces.a) R3().get()).s("store-menu-search-list-instamart", "click-keep-list", "-", 0, "-", p0.c()));
    }

    public final void a4() {
        ((in.swiggy.android.analytics.interfaces.a) R3().get()).d(((in.swiggy.android.analytics.interfaces.a) R3().get()).s("store-menu-search-list-instamart", "click-discard-list", "-", 0, "-", p0.c()));
    }

    public final void b4(f fVar) {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new ShoppingListSearchViewModel$sendEvent$1(this, fVar, null), 3);
    }

    public final void c4() {
        dagger.a aVar = this.f53287g;
        if (aVar == null) {
            Intrinsics.l("searchItemsState");
            throw null;
        }
        Iterator it = ((in.swiggy.android.mxn.instamart.shoppingList.state.a) aVar.get()).b().iterator();
        int iV0 = 0;
        while (it.hasNext()) {
            iV0 += CollectionsKt.v0(((in.swiggy.android.mxn.instamart.model.b) it.next()).b.values());
        }
        ObservableBoolean observableBoolean = this.o;
        if (iV0 == 0) {
            observableBoolean.f(false);
            return;
        }
        dagger.a aVar2 = this.f53285e;
        if (aVar2 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        this.p.f(((in.swiggy.android.mvvm.services.k) aVar2.get()).d(in.swiggy.android.imshoppinglist.f.shopping_list_search_add_button, Integer.valueOf(iV0)));
        observableBoolean.f(true);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new ShoppingListSearchViewModel$collectItemUpdateTrigger$1(this, null), 3);
    }

    public final String j() {
        return this.f53289i;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g gVarU3 = U3();
        n.h((kotlinx.coroutines.d0) gVarU3.n.getF87262a(), null);
        LambdaSubscriber lambdaSubscriber = gVarU3.p;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        gVarU3.f53309i.y3(gVarU3.r);
        gVarU3.f53306f.y3((in.swiggy.android.imshoppinglist.shoppingListV2.search.query.e) gVarU3.o.getF87262a());
    }
}
