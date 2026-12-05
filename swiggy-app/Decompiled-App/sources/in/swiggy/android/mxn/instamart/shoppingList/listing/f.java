package in.swiggy.android.mxn.instamart.shoppingList.listing;

import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.imCart.listeners.n;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.mxn.instamart.shoppingList.a implements n {
    public final Lazy A;
    public u1 B;
    public final in.swiggy.android.composer.feature.voiceSearch.ui.f n;
    public dagger.a o;
    public dagger.a p;
    public String q;
    public dagger.a r;
    public dagger.a s;
    public final boolean t;
    public Variation u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final ObservableField y;
    public final Lazy z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i2, final IMProductWithAnalytics iMProductWithAnalytics, h hVar, in.swiggy.android.dls.imageloading.g gVar, in.swiggy.android.composer.feature.voiceSearch.ui.f fVar) {
        super(i2, iMProductWithAnalytics, hVar, gVar);
        iMProductWithAnalytics.getClass();
        hVar.getClass();
        gVar.getClass();
        this.n = fVar;
        final int i3 = 1;
        this.t = true;
        this.v = LazyKt.lazy(new in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e(20, this, iMProductWithAnalytics));
        final int i4 = 0;
        this.w = LazyKt.lazy(new a(this, i4));
        Lazy lazy = LazyKt.lazy(new a(this, i3));
        this.x = lazy;
        this.y = new ObservableField((in.swiggy.dls.im.componentkit.items.shoppingList.f) lazy.getF87262a());
        this.z = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.mxn.instamart.shoppingList.listing.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                IMProductWithAnalytics iMProductWithAnalytics2 = iMProductWithAnalytics;
                switch (i5) {
                    case 0:
                        return Boolean.valueOf(iMProductWithAnalytics2.isAvailableAtStore());
                    default:
                        return Boolean.valueOf(iMProductWithAnalytics2.isAvailableAtStore() && iMProductWithAnalytics2.getItem().isAvailable() && iMProductWithAnalytics2.getItem().getInStock());
                }
            }
        });
        this.A = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.mxn.instamart.shoppingList.listing.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i3;
                IMProductWithAnalytics iMProductWithAnalytics2 = iMProductWithAnalytics;
                switch (i5) {
                    case 0:
                        return Boolean.valueOf(iMProductWithAnalytics2.isAvailableAtStore());
                    default:
                        return Boolean.valueOf(iMProductWithAnalytics2.isAvailableAtStore() && iMProductWithAnalytics2.getItem().isAvailable() && iMProductWithAnalytics2.getItem().getInStock());
                }
            }
        });
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.a
    public final ObservableField F0() {
        return this.y;
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.a
    public final boolean K0() {
        return this.t;
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.a
    public final boolean M0() {
        return ((Boolean) this.z.getF87262a()).booleanValue();
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.a
    public final boolean P0() {
        return ((Boolean) this.A.getF87262a()).booleanValue();
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.a
    public final int R0() {
        Variation variationF1;
        in.swiggy.android.mxn.instamart.shoppingList.state.a aVar = (in.swiggy.android.mxn.instamart.shoppingList.state.a) h1().get();
        String productId = this.b.getItem().getProductId();
        aVar.getClass();
        productId.getClass();
        in.swiggy.android.mxn.instamart.model.b bVar = (in.swiggy.android.mxn.instamart.model.b) aVar.f59992a.get(productId);
        if (bVar == null || (variationF1 = f1()) == null) {
            return 1;
        }
        Integer num = (Integer) bVar.b.get(variationF1.getSpinId());
        return Math.max(num != null ? num.intValue() : 0, 1);
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.a
    public final void V0(Variation variation) {
        super.V0(variation);
        i1(EventType.CLICK);
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.a
    public final void X0(Variation variation) {
        IMProductWithAnalytics iMProductWithAnalytics = this.b;
        boolean zIsAvailableAtStore = iMProductWithAnalytics.isAvailableAtStore();
        boolean z = false;
        boolean z2 = iMProductWithAnalytics.getItem().getInStock() && iMProductWithAnalytics.getItem().isAvailable();
        in.swiggy.android.mxn.instamart.shoppingList.state.a aVar = (in.swiggy.android.mxn.instamart.shoppingList.state.a) h1().get();
        String productId = iMProductWithAnalytics.getItem().getProductId();
        aVar.getClass();
        productId.getClass();
        in.swiggy.android.mxn.instamart.model.b bVar = (in.swiggy.android.mxn.instamart.model.b) aVar.f59992a.get(productId);
        Integer num = bVar != null ? (Integer) bVar.b.get(variation.getSpinId()) : null;
        if (num != null && num.intValue() > 0) {
            z = true;
        }
        ObservableField observableField = this.f59945h;
        if (zIsAvailableAtStore && z2) {
            int iR0 = R0();
            observableField.f(new in.swiggy.dls.im.componentkit.items.shoppingList.b(iR0, z, in.swiggy.android.dls.addbutton.g.a((in.swiggy.android.dls.addbutton.g) this.w.getF87262a(), null, iR0, null, 262111)));
            return;
        }
        dagger.a aVar2 = this.p;
        if (zIsAvailableAtStore) {
            if (aVar2 != null) {
                observableField.f(new in.swiggy.dls.im.componentkit.items.shoppingList.d(((k) aVar2.get()).getString(in.swiggy.android.mxn.n.shopping_list_item_sold_out_btn)));
                return;
            } else {
                Intrinsics.l("resourceService");
                throw null;
            }
        }
        if (aVar2 != null) {
            observableField.f(new in.swiggy.dls.im.componentkit.items.shoppingList.d(((k) aVar2.get()).getString(in.swiggy.android.mxn.n.shopping_list_item_unavailable_btn)));
        } else {
            Intrinsics.l("resourceService");
            throw null;
        }
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.a
    public final void Y0(Variation variation) {
        List listB = ((in.swiggy.android.mxn.instamart.shoppingList.state.a) h1().get()).b();
        ArrayList arrayList = new ArrayList();
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            f0.u(((in.swiggy.android.mxn.instamart.model.b) it.next()).b.keySet(), arrayList);
        }
        boolean zContains = arrayList.contains(variation.getSpinId());
        in.swiggy.dls.im.componentkit.items.shoppingList.f fVar = (in.swiggy.dls.im.componentkit.items.shoppingList.f) this.x.getF87262a();
        this.y.f(new in.swiggy.dls.im.componentkit.items.shoppingList.f(fVar.f84018c, fVar.f84017a, zContains));
    }

    public final dagger.a d1() {
        dagger.a aVar = this.r;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.imCart.listeners.n
    public final void f(boolean z) {
        Variation variationF1 = f1();
        if (variationF1 != null) {
            a1(variationF1, z);
        }
    }

    public final Variation f1() {
        Variation variation = this.u;
        if (variation == null) {
            InstamartProduct item = this.b.getItem();
            if (n0.A(item)) {
                variation = null;
            } else {
                for (Variation variation2 : item.getVariations()) {
                    if (variation2.isListingVariant()) {
                        variation = variation2;
                    }
                }
                variation = item.getVariations().get(0);
            }
            this.u = variation;
        }
        return variation;
    }

    public final dagger.a h1() {
        dagger.a aVar = this.o;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("selectionState");
        throw null;
    }

    public final void i1(EventType eventType) {
        String objName;
        String itemId;
        String strC = "";
        int i2 = c.f59964a[eventType.ordinal()];
        if (i2 != 1) {
            objName = i2 != 2 ? eventType.getObjName() : eventType.getObjName();
        } else {
            objName = "click-item";
        }
        String str = objName;
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
        linkedHashMapT.put("vposw", String.valueOf(this.f59939a));
        IMProductWithAnalytics iMProductWithAnalytics = this.b;
        boolean z = iMProductWithAnalytics.isAvailableAtStore() && iMProductWithAnalytics.getItem().isAvailable() && iMProductWithAnalytics.getItem().getInStock();
        HashMap map = new HashMap();
        in.swiggy.android.composer.feature.voiceSearch.ui.f fVar = this.n;
        if (fVar != null) {
            Iterator it = ((ArrayList) fVar.invoke()).iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                HashMap map2 = (HashMap) next;
                String str2 = (String) map2.get("listId");
                if (str2 != null) {
                    map.put("listId", str2);
                }
                String str3 = (String) map2.get("listName");
                if (str3 != null) {
                    map.put("listName", str3);
                }
            }
        } else {
            map = new HashMap();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(fVar != null ? (ArrayList) fVar.invoke() : new ArrayList());
        Iterator it2 = arrayList.iterator();
        it2.getClass();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            next2.getClass();
            HashMap map3 = (HashMap) next2;
            map3.remove("itemId");
            map3.remove("listId");
            map3.remove("listName");
        }
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        String strN = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList);
        if (StringsKt.T(strN)) {
            strN = null;
        }
        if (strN != null) {
            linkedHashMapT.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, strN);
        }
        linkedHashMapT.put("oos_flag", String.valueOf(!z));
        String str4 = (String) map.get("listId");
        if (str4 == null) {
            str4 = "-";
        }
        linkedHashMapT.put("listId", str4);
        try {
            Variation variationF1 = f1();
            if (variationF1 == null || (itemId = variationF1.getItemId()) == null) {
                itemId = "";
            }
            Pair pair = new Pair("itemId", itemId);
            String str5 = (String) map.get("listName");
            if (str5 == null) {
                str5 = "";
            }
            strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.i(pair, new Pair("listName", str5)));
        } catch (Exception e2) {
            w.g(e2.getMessage());
        }
        String str6 = strC;
        in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) d1().get();
        String str7 = this.q;
        if (str7 == null) {
            Intrinsics.l("screenName");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(str7, str, "-", this.f59939a, str6, linkedHashMapT);
        if (eventType == EventType.IMPRESSION) {
            ((in.swiggy.android.analytics.interfaces.a) d1().get()).a(cVarS);
        } else {
            ((in.swiggy.android.analytics.interfaces.a) d1().get()).d(cVarS);
        }
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        super.init();
        i1(EventType.IMPRESSION);
        Variation variationF1 = f1();
        if (variationF1 != null) {
            U0(variationF1);
        }
        u1 u1Var = this.B;
        if (u1Var != null) {
            p.c(u1Var);
        }
        WeakReference<LifecycleOwner> lifecycleOwner2 = getLifecycleOwner();
        u1 u1VarW = null;
        if (lifecycleOwner2 != null && (lifecycleOwner = lifecycleOwner2.get()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
            u1VarW = kotlinx.coroutines.n.w(lifecycleScope, null, null, new ShoppingListItemViewModel$collectUpdateTrigger$1(this, null), 3);
        }
        this.B = u1VarW;
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        u1 u1Var = this.B;
        if (u1Var != null) {
            p.c(u1Var);
        }
        this.B = null;
    }
}
