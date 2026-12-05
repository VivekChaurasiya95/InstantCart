package in.swiggy.android.mxn.instamart.shoppingList.search;

import androidx.camera.camera2.internal.l;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.composer.feature.voiceSearch.ui.f;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamartcommons.fragments.splitPageOverlay.e;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.f0;
import kotlin.collections.o0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mxn.instamart.shoppingList.a {
    public final f n;
    public String o;
    public dagger.a p;
    public dagger.a q;
    public String r;
    public dagger.a s;
    public Variation t;
    public final Lazy u;
    public final Lazy v;
    public u1 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i2, IMProductWithAnalytics iMProductWithAnalytics, h hVar, g gVar, f fVar) {
        super(i2, iMProductWithAnalytics, hVar, gVar);
        iMProductWithAnalytics.getClass();
        hVar.getClass();
        gVar.getClass();
        this.n = fVar;
        this.o = null;
        this.u = LazyKt.lazy(new x(this, 22));
        this.v = LazyKt.lazy(new e(21, this, iMProductWithAnalytics));
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.a
    public final boolean K0() {
        return false;
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.a
    public final int Q0() {
        return ((Number) this.u.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.a
    public final void V0(Variation variation) {
        super.V0(variation);
        h1(EventType.CLICK);
    }

    @Override // in.swiggy.android.mxn.instamart.shoppingList.a
    public final void X0(Variation variation) {
        boolean z;
        dagger.a aVar = this.q;
        if (aVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        String string = ((k) aVar.get()).getString(in.swiggy.dls.im.componentkit.g.im_ck_shopping_list_select_button_text);
        dagger.a aVar2 = this.q;
        if (aVar2 == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        String string2 = ((k) aVar2.get()).getString(in.swiggy.dls.im.componentkit.g.im_ck_shopping_list_selected_button_text);
        ArrayList arrayListF1 = f1();
        boolean zIsEmpty = arrayListF1.isEmpty();
        IMProductWithAnalytics iMProductWithAnalytics = this.b;
        if (!zIsEmpty) {
            Iterator it = arrayListF1.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                String str = (String) it.next();
                List<Variation> variations = iMProductWithAnalytics.getItem().getVariations();
                if (!(variations instanceof Collection) || !variations.isEmpty()) {
                    Iterator<T> it2 = variations.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.e(((Variation) it2.next()).getSpinId(), str)) {
                            z = true;
                            break loop0;
                        }
                    }
                }
            }
        } else {
            z = false;
            break;
        }
        this.f59945h.f(new in.swiggy.dls.im.componentkit.items.shoppingList.c(string, string2, z, new ShoppingListSearchItemViewModel$setButtonDataModel$2(0, this, a.class, "onSelectClick", "onSelectClick()V", 0), iMProductWithAnalytics.getItem().getVariations().size() > 1));
    }

    public final Variation d1() {
        Variation variation = this.t;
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
            this.t = variation;
        }
        return variation;
    }

    public final ArrayList f1() {
        dagger.a aVar = this.p;
        if (aVar == null) {
            Intrinsics.l("searchState");
            throw null;
        }
        List listB = ((in.swiggy.android.mxn.instamart.shoppingList.state.a) aVar.get()).b();
        ArrayList arrayList = new ArrayList();
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            f0.u(((in.swiggy.android.mxn.instamart.model.b) it.next()).b.keySet(), arrayList);
        }
        return arrayList;
    }

    public final void h1(EventType eventType) {
        String itemId;
        String strO = eventType == EventType.CLICK ? "click-item-list" : l.o(eventType.getObjName(), "-list");
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
        linkedHashMapT.put("vposw", String.valueOf(this.f59939a));
        String str = this.o;
        String strC = "";
        if (str != null && !StringsKt.T(str)) {
            String str2 = this.o;
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMapT.put("searchString", str2);
        }
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        f fVar = this.n;
        ArrayList arrayList = fVar != null ? (ArrayList) fVar.invoke() : null;
        aVar.getClass();
        String strN = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList);
        if (StringsKt.T(strN)) {
            strN = null;
        }
        if (strN != null) {
            linkedHashMapT.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, strN);
        }
        try {
            Variation variationD1 = d1();
            if (variationD1 == null || (itemId = variationD1.getItemId()) == null) {
                itemId = "";
            }
            strC = in.swiggy.android.tejas.commons.utils.a.a().c(o0.b(new Pair("itemId", itemId)));
        } catch (Exception e2) {
            w.g(e2.getMessage());
        }
        String str3 = strC;
        dagger.a aVar2 = this.s;
        if (aVar2 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) aVar2.get();
        String str4 = this.r;
        if (str4 == null) {
            Intrinsics.l("screenName");
            throw null;
        }
        String str5 = this.o;
        if (str5 == null) {
            str5 = "-";
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVar3.s(str4, strO, str5, this.f59939a, str3, linkedHashMapT);
        EventType eventType2 = EventType.IMPRESSION;
        dagger.a aVar4 = this.s;
        if (eventType == eventType2) {
            if (aVar4 != null) {
                ((in.swiggy.android.analytics.interfaces.a) aVar4.get()).a(cVarS);
                return;
            } else {
                Intrinsics.l("eventHandler");
                throw null;
            }
        }
        if (aVar4 != null) {
            ((in.swiggy.android.analytics.interfaces.a) aVar4.get()).d(cVarS);
        } else {
            Intrinsics.l("eventHandler");
            throw null;
        }
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        super.init();
        h1(EventType.IMPRESSION);
        Variation variationD1 = d1();
        if (variationD1 != null) {
            U0(variationD1);
        }
        u1 u1Var = this.w;
        if (u1Var != null) {
            p.c(u1Var);
        }
        WeakReference<LifecycleOwner> lifecycleOwner2 = getLifecycleOwner();
        u1 u1VarW = null;
        if (lifecycleOwner2 != null && (lifecycleOwner = lifecycleOwner2.get()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
            u1VarW = n.w(lifecycleScope, null, null, new ShoppingListSearchItemViewModel$collectUpdateTrigger$1(this, null), 3);
        }
        this.w = u1VarW;
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        u1 u1Var = this.w;
        if (u1Var != null) {
            p.c(u1Var);
        }
        this.w = null;
    }
}
