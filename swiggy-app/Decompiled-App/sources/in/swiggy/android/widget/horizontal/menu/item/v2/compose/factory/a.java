package in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.d0;
import androidx.camera.camera2.internal.r;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.grid.p;
import androidx.compose.foundation.lazy.grid.q;
import androidx.compose.runtime.h1;
import coil.memory.MemoryCache$Key;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.source.d1;
import com.google.android.gms.measurement.internal.w;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.internal.n;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.b3;
import com.swiggy.android.dw.schema.properties.c3;
import com.swiggy.android.dw.schema.properties.m2;
import com.swiggy.android.dw.schema.properties.p4;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.x2;
import com.wibmo.threeds2.sdk.pojo.CReq;
import com.wibmo.threeds2.sdk.ui.ChallengeNativeActivity;
import in.swiggy.android.feature.collection.CollectionFragment;
import in.swiggy.android.feature.collection.c0;
import in.swiggy.android.feature.collection.k0;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.GroupOrderCartItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.restaurant.commons.RestaurantDetailsDataModel$BadgesPosition;
import in.swiggy.android.widget.rxcards.viewmodels.rig.y;
import in.swiggy.dls.componentkit.slot.BadgeSlotView;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.u;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.m;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.v1;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements androidx.compose.foundation.lazy.layout.g, coil.memory.g, com.swiggy.android.dw.schema.mutator.a, rx.b, u, in.swiggy.android.commonsui.swipeslider.a, in.swiggy.android.dls.filterchip.dropdown.l, in.swiggy.dls.componentkit.slot.b, in.swiggy.android.dls.imageloading.f, v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f73254a;
    public Object b;

    public a(int i2) {
        switch (i2) {
            case 6:
                this.f73254a = new AtomicBoolean(false);
                break;
            default:
                this.f73254a = new Object();
                this.b = new LinkedHashMap();
                new HashSet();
                break;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public Object A(int i2) {
        int iH = h() + i2;
        List list = F().f3849m;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            q qVar = (q) obj;
            if ((F().q == Orientation.Vertical ? qVar.u : qVar.v) == iH) {
                arrayList.add(obj);
            }
        }
        q qVar2 = (q) CollectionsKt.firstOrNull(arrayList);
        return qVar2 != null ? qVar2.b : androidx.compose.foundation.lazy.layout.i.f3998c;
    }

    public String B(in.swiggy.android.widget.horizontal.menu.item.compose.factory.j jVar, String str) {
        String context;
        String str2;
        AnalyticsData analyticsData = jVar.f73162d;
        Restaurant restaurant = jVar.b;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        String strB = in.swiggy.android.searchutils.c.b(context, "adFlag", String.valueOf(restaurant.isPromoted));
        String str3 = jVar.f73160a.getMenuItem().mImagePath;
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.e(in.swiggy.android.searchutils.c.f(in.swiggy.android.searchutils.c.a(strB, !(str3 == null || str3.length() == 0)), str), String.valueOf(jVar.f73165g)), "source_item_id", jVar.f73169k), "source_item_section", jVar.f73168j), "section", "cross sell");
        ArrayList arrayListB = ((in.swiggy.android.widget.horizontal.menu.item.compose.factory.a) this.f73254a).d(restaurant).getCart().B();
        ArrayList arrayList = new ArrayList(b0.q(arrayListB, 10));
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemInCart) it.next()).m().mId);
        }
        String strD2 = in.swiggy.android.searchutils.c.d(strD, "soft_cart_items", arrayList.toString());
        String str4 = restaurant.mId;
        str4.getClass();
        String strD3 = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(strD2, "restaurantid", str4), "rig_title", ""), "smart_facet_enabled", String.valueOf(((in.swiggy.android.smart_filters.f) this.b).f64443d));
        Map map = jVar.f73166h;
        if (map != null && (str2 = (String) map.get("tab_name")) != null) {
            strD3 = in.swiggy.android.searchutils.c.d(strD3, "tab_name", str2);
        }
        String str5 = jVar.f73170l;
        if (str5 != null) {
            strD3 = in.swiggy.android.searchutils.c.d(strD3, "widget_name", str5);
        }
        if (!jVar.o) {
            return strD3;
        }
        String str6 = restaurant.adTrackingID;
        str6.getClass();
        return in.swiggy.android.searchutils.c.d(strD3, "adTrackingId", str6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void C() {
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) this.f73254a;
        Restaurant restaurant = (Restaurant) this.b;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        String str = restaurant != null ? restaurant.mId : null;
        if (str == null) {
            str = "";
        }
        ICartService cartService = iCartServiceProvider.getCartService(new CartServiceProviderContext(str, objArr2 == true ? 1 : 0, 2, objArr == true ? 1 : 0));
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = cartService.getCart();
        in.swiggy.android.repositories.cart.impl.a aVar = cart instanceof in.swiggy.android.repositories.cart.impl.a ? (in.swiggy.android.repositories.cart.impl.a) cart : null;
        if (aVar == null) {
            return;
        }
        in.swiggy.android.repositories.cart.data.a aVar2 = aVar.f62754a;
        String str2 = aVar2.H;
        String str3 = aVar2.J;
        cartService.wipe();
        in.swiggy.android.repositories.cart.data.a aVar3 = aVar.f62754a;
        aVar3.H = str2;
        aVar3.J = str3;
        cartService.save();
    }

    public boolean D() {
        String str;
        String str2 = (String) this.f73254a;
        return (str2 == null || StringsKt.T(str2) || (str = (String) this.b) == null || StringsKt.T(str) || Intrinsics.e((String) this.f73254a, (String) this.b)) ? false : true;
    }

    public LinkedHashSet E() {
        LinkedHashSet linkedHashSet;
        synchronized (this.f73254a) {
            linkedHashSet = new LinkedHashSet(((LinkedHashMap) this.b).values());
        }
        return linkedHashSet;
    }

    public p F() {
        p pVar = (p) this.f73254a;
        if (pVar != null) {
            return pVar;
        }
        Intrinsics.l("layoutInfo");
        throw null;
    }

    public com.moengage.core.internal.model.analytics.c G() {
        String string;
        Bundle bundle = (Bundle) this.f73254a;
        t tVar = (t) this.b;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new n(this, 12), 7);
            if (bundle.containsKey("moe_action")) {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new n(this, 13), 7);
                return H();
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new n(this, 14), 7);
            com.moengage.core.internal.b bVar = new com.moengage.core.internal.b(tVar, 1);
            if (bundle.containsKey("moe_webUrl")) {
                string = bundle.getString("moe_webUrl");
            } else {
                string = bundle.containsKey("gcm_webUrl") ? bundle.getString("gcm_webUrl") : null;
            }
            if (string != null && !StringsKt.T(string)) {
                Uri uri = Uri.parse(string);
                uri.getClass();
                return bVar.b(uri);
            }
            return bVar.a(bundle);
        } catch (Exception e2) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, e2, null, new n(this, 12), 4);
            return null;
        }
    }

    public com.moengage.core.internal.model.analytics.c H() {
        try {
            JSONArray jSONArrayO = d0.o((Bundle) this.f73254a);
            if (jSONArrayO.length() != 0) {
                w wVar = new w(22);
                int length = jSONArrayO.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject = jSONArrayO.getJSONObject(i2);
                    jSONObject.getClass();
                    com.moengage.pushbase.model.action.a aVarG = wVar.g(jSONObject);
                    if (aVarG instanceof com.moengage.pushbase.model.action.g) {
                        return I((com.moengage.pushbase.model.action.g) aVarG);
                    }
                }
            }
            return null;
        } catch (Exception e2) {
            com.moengage.core.internal.logger.g.a(((t) this.b).a(), 1, e2, null, new n(this, 15), 4);
            return null;
        }
    }

    public com.moengage.core.internal.model.analytics.c I(com.moengage.pushbase.model.action.g gVar) {
        com.moengage.core.internal.b bVar = new com.moengage.core.internal.b((t) this.b, 1);
        String str = gVar.f24743c;
        Bundle bundle = gVar.f24745e;
        int iHashCode = str.hashCode();
        if (iHashCode == -417556201) {
            if (str.equals("screenName") && bundle != null) {
                return bVar.a(bundle);
            }
            return null;
        }
        if (iHashCode != 628280070) {
            if (iHashCode != 1778710939 || !str.equals("richLanding")) {
                return null;
            }
        } else if (!str.equals("deepLink")) {
            return null;
        }
        Uri uriBuild = Uri.parse(gVar.f24744d);
        if (bundle == null || bundle.isEmpty()) {
            uriBuild.getClass();
        } else {
            Uri.Builder builderBuildUpon = uriBuild.buildUpon();
            for (String str2 : bundle.keySet()) {
                builderBuildUpon.appendQueryParameter(str2, bundle.getString(str2));
            }
            uriBuild = builderBuildUpon.build();
            uriBuild.getClass();
        }
        return bVar.b(uriBuild);
    }

    public void J(r rVar) {
        synchronized (this.f73254a) {
            try {
                rVar.getClass();
                for (String str : new LinkedHashSet(rVar.f1187f)) {
                    in.swiggy.android.instamart_widgets.di.b.s("CameraRepository", "Added camera: " + str);
                    ((LinkedHashMap) this.b).put(str, rVar.a(str));
                }
            } catch (CameraUnavailableException e2) {
                throw new InitializationException(e2);
            }
        }
    }

    public void K(in.swiggy.android.widget.instamart.item.kit.marker.c cVar) {
        in.swiggy.android.dls.compose.filterchip.dropdown.h hVar = (in.swiggy.android.dls.compose.filterchip.dropdown.h) this.f73254a;
        hVar.f44229c.d(cVar);
        ((h1) this.b).setValue(in.swiggy.android.dls.compose.filterchip.dropdown.h.a(hVar, null, hVar.f44229c.g(cVar), 5));
    }

    public void L(androidx.core.provider.f fVar) {
        androidx.core.os.g gVar = (androidx.core.os.g) this.b;
        i.c cVar = (i.c) this.f73254a;
        int i2 = fVar.b;
        if (i2 != 0) {
            gVar.execute(new androidx.core.provider.a(cVar, i2, 0));
        } else {
            gVar.execute(new androidx.camera.core.impl.utils.futures.j(3, cVar, fVar.f9824a));
        }
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        ImageView imageView = (ImageView) this.f73254a;
        if (Intrinsics.e(imageView.getTag(imageView.getId()), (String) this.b)) {
            imageView.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void N(in.swiggy.grouporder.data.models.b bVar, String str) {
        bVar.getClass();
        str.getClass();
        in.swiggy.grouporder.data.models.g gVar = (in.swiggy.grouporder.data.models.g) bVar.getUserCartMap().get(str);
        String str2 = null;
        Object[] objArr = 0;
        List<GroupOrderCartItem> listA = gVar != null ? gVar.getUserCart() : null;
        ICartServiceProvider iCartServiceProvider = (ICartServiceProvider) this.f73254a;
        Restaurant restaurant = (Restaurant) this.b;
        String str3 = restaurant != null ? restaurant.mId : null;
        if (str3 == null) {
            str3 = "";
        }
        ICartService cartService = iCartServiceProvider.getCartService(new CartServiceProviderContext(str3, str2, 2, objArr == true ? 1 : 0));
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = cartService.getCart();
        in.swiggy.android.repositories.cart.impl.a aVar = cart instanceof in.swiggy.android.repositories.cart.impl.a ? (in.swiggy.android.repositories.cart.impl.a) cart : null;
        if (aVar == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        in.swiggy.android.repositories.cart.data.a aVar2 = aVar.f62754a;
        String str4 = aVar2.H;
        String str5 = aVar2.J;
        Collection<LinkedHashMap<String, MenuItemInCart>> collectionValues = aVar2.f62738a.values();
        collectionValues.getClass();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            LinkedHashMap linkedHashMap3 = (LinkedHashMap) it.next();
            linkedHashMap3.getClass();
            for (Map.Entry entry : linkedHashMap3.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (MenuItemInCart) entry.getValue());
            }
        }
        in.swiggy.android.widget.griddishfirst.view.di.a.Q(linkedHashMap2, linkedHashMap, aVar);
        cartService.wipe();
        in.swiggy.android.repositories.cart.data.a aVar3 = aVar.f62754a;
        aVar3.H = str4;
        aVar3.J = str5;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        if (listA == null) {
            listA = EmptyList.f87280a;
        }
        for (GroupOrderCartItem groupOrderCartItem : listA) {
            if (!Intrinsics.e(groupOrderCartItem.getRewardType(), in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TAG)) {
                MenuItemInCart menuItemInCart = new MenuItemInCart();
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                MenuItem menuItem = new MenuItem();
                menuItem.mName = groupOrderCartItem.getName();
                ref$ObjectRef.f87429a = menuItem;
                String strA = in.swiggy.android.tejas.commons.oldapi.utils.b.a(groupOrderCartItem.a(((MenuItem) ref$ObjectRef.f87429a).mAddonGroups), String.valueOf(groupOrderCartItem.getMenuItemId()), groupOrderCartItem.o(null, null));
                ArrayList arrayList = new ArrayList();
                MenuItemInCart menuItemInCart2 = (MenuItemInCart) linkedHashMap.get(strA);
                if (menuItemInCart2 != null) {
                    MenuItem menuItemM = menuItemInCart2.m();
                    if (menuItemM == null) {
                        menuItemM = new MenuItem();
                    }
                    ref$ObjectRef.f87429a = menuItemM;
                    List<in.swiggy.android.tejas.commons.oldapi.models.menu.b> list = menuItemInCart2.comboInfoContainer;
                    if (list != null) {
                        arrayList.addAll(list);
                    }
                }
                ((MenuItem) ref$ObjectRef.f87429a).mAddonGroups = groupOrderCartItem.getMValidAddons();
                ((MenuItem) ref$ObjectRef.f87429a).mVariants = groupOrderCartItem.getMValidVariants();
                ((MenuItem) ref$ObjectRef.f87429a).mVariantsV2 = groupOrderCartItem.getMValidVariantsV2();
                ((MenuItem) ref$ObjectRef.f87429a).mId = String.valueOf(groupOrderCartItem.getMenuItemId());
                ((MenuItem) ref$ObjectRef.f87429a).mRewardType = groupOrderCartItem.getRewardType();
                ((MenuItem) ref$ObjectRef.f87429a).isStrikeThrough = Boolean.valueOf(groupOrderCartItem.getMIsStrikeThrough());
                ((MenuItem) ref$ObjectRef.f87429a).defaultVariantCombinationFinalPrice = Double.valueOf(groupOrderCartItem.getAddonsPrice() + groupOrderCartItem.getVariantsPrice());
                if (groupOrderCartItem.getMBasePrice() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    ((MenuItem) ref$ObjectRef.f87429a).D(groupOrderCartItem.getMBasePrice());
                }
                if (groupOrderCartItem.getMFinalPrice() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    ((MenuItem) ref$ObjectRef.f87429a).mFinalPrice = Double.valueOf(groupOrderCartItem.getMFinalPrice());
                }
                menuItemInCart.v((MenuItem) ref$ObjectRef.f87429a);
                menuItemInCart.A(groupOrderCartItem.getMSubtotal());
                menuItemInCart.B(groupOrderCartItem.getMSubtotalDiscount());
                menuItemInCart.u(groupOrderCartItem.getMFinalPrice());
                if (!arrayList.isEmpty()) {
                    Integer numM = groupOrderCartItem.getQuantity();
                    if ((numM != null ? numM.intValue() : 0) > 0) {
                        in.swiggy.android.widget.griddishfirst.view.di.a.m(linkedHashMap2, linkedHashMap4, groupOrderCartItem, arrayList, (MenuItem) ref$ObjectRef.f87429a);
                    }
                }
                Integer numM2 = groupOrderCartItem.getQuantity();
                if (numM2 != null) {
                    int iIntValue = numM2.intValue();
                    MenuItem menuItemM2 = menuItemInCart.m();
                    HashMap mapA = groupOrderCartItem.a(((MenuItem) ref$ObjectRef.f87429a).mAddonGroups);
                    MenuItem menuItem2 = (MenuItem) ref$ObjectRef.f87429a;
                    aVar.updateCompoundMenuItem(menuItemM2, iIntValue, mapA, groupOrderCartItem.o(menuItem2.mVariants, menuItem2.mVariantsV2), "", menuItemInCart.k());
                }
            }
        }
        in.swiggy.android.widget.griddishfirst.view.di.a.T(linkedHashMap4, linkedHashMap2, aVar);
        cartService.save();
    }

    public v O(int i2) {
        int i3 = 0;
        while (true) {
            int[] iArr = (int[]) this.f73254a;
            if (i3 >= iArr.length) {
                StringBuilder sb = new StringBuilder(36);
                sb.append("Unmatched track of type: ");
                sb.append(i2);
                LogInstrumentation.e("BaseMediaChunkOutput", sb.toString());
                return new com.google.android.exoplayer2.extractor.i();
            }
            if (i2 == iArr[i3]) {
                return ((d1[]) this.b)[i3];
            }
            i3++;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public boolean a() {
        return !F().f3849m.isEmpty();
    }

    @Override // in.swiggy.android.dls.filterchip.dropdown.l
    public void b() {
        ((in.swiggy.android.feature.search.facets.k) this.f73254a).b();
    }

    @Override // coil.memory.g
    public void c(int i2) {
        coil.memory.d dVar = (coil.memory.d) this.b;
        if (i2 >= 40) {
            dVar.evictAll();
        } else {
            if (10 > i2 || i2 >= 20) {
                return;
            }
            dVar.trimToSize(dVar.size() / 2);
        }
    }

    @Override // coil.memory.g
    public void d(MemoryCache$Key memoryCache$Key, Bitmap bitmap, Map map) {
        int iP = d0.p(bitmap);
        coil.memory.d dVar = (coil.memory.d) this.b;
        if (iP <= dVar.maxSize()) {
            dVar.put(memoryCache$Key, new coil.memory.c(bitmap, map, iP));
        } else {
            dVar.remove(memoryCache$Key);
            ((coil.memory.f) this.f73254a).d(memoryCache$Key, bitmap, map, iP);
        }
    }

    @Override // kotlinx.serialization.internal.v1
    public KSerializer e(kotlin.reflect.c cVar) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.b;
        Class clsU = com.facebook.appevents.internal.e.u(cVar);
        Object lVar = concurrentHashMap.get(clsU);
        if (lVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(clsU, (lVar = new kotlinx.serialization.internal.l((KSerializer) ((Function1) this.f73254a).invoke(cVar))))) != null) {
            lVar = objPutIfAbsent;
        }
        return ((kotlinx.serialization.internal.l) lVar).f88541a;
    }

    @Override // rx.b
    public void f(rx.j jVar) {
        try {
            if (!((ChallengeNativeActivity) this.b).A1.a()) {
                jVar.d();
                return;
            }
            com.wibmo.threeds2.sdk.ui.a.w.b((CReq) this.f73254a, com.wibmo.threeds2.sdk.ui.a.x);
            if (com.wibmo.threeds2.sdk.util.b.f27282h > 10000) {
                jVar.onError(new Exception("Timeout"));
            } else {
                jVar.onNext(new Boolean(true));
            }
            jVar.d();
        } catch (Throwable th) {
            try {
                LogInstrumentation.e("wibmo.3dssdk.CllNative", "Error: " + th, th);
                jVar.onError(th);
            } finally {
                jVar.d();
            }
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public List g(int i2, Function2 function2) {
        com.google.android.gms.auth.api.signin.internal.h hVar = (com.google.android.gms.auth.api.signin.internal.h) this.b;
        if (hVar != null) {
            return hVar.b0(i2, new androidx.compose.foundation.lazy.grid.e(i2, 0, function2));
        }
        Intrinsics.l("prefetchScope");
        throw null;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public androidx.compose.ui.unit.d getDensity() {
        return F().f3845i;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int h() {
        q qVar = (q) CollectionsKt.U(F().f3849m);
        return F().q == Orientation.Vertical ? qVar.u : qVar.v;
    }

    @Override // in.swiggy.android.dls.filterchip.dropdown.l
    public void i(com.facebook.appevents.codeless.i iVar) {
        Integer num;
        int iIntValue;
        iVar.getClass();
        in.swiggy.android.feature.search.facets.k kVar = (in.swiggy.android.feature.search.facets.k) this.f73254a;
        kotlin.jvm.functions.c cVar = kVar.f50308d;
        if (iVar instanceof in.swiggy.android.dls.filterchip.dropdown.g) {
            cVar.invoke(null, null, Boolean.FALSE);
            return;
        }
        if (!(iVar instanceof in.swiggy.android.dls.filterchip.dropdown.h) || (num = ((in.swiggy.android.dls.filterchip.dropdown.h) iVar).b.b) == null || (iIntValue = num.intValue()) < 0) {
            return;
        }
        in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) kVar.f50306a.e().get(iIntValue);
        kVar.f(dVar, iIntValue + 1);
        cVar.invoke(dVar, null, Boolean.FALSE);
    }

    @Override // in.swiggy.android.commonsui.swipeslider.a
    public void k() {
        c0 c0Var = ((k0) ((CollectionFragment) this.f73254a).u1()).i5().f85133d;
        if (c0Var != null) {
            c0Var.invoke((in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b) this.b);
        }
    }

    @Override // in.swiggy.dls.componentkit.slot.b
    public void l(BadgeSlotView badgeSlotView, Enum r6) {
        BadgePosition badgePosition;
        ArrayList arrayList;
        RestaurantDetailsDataModel$BadgesPosition restaurantDetailsDataModel$BadgesPosition = (RestaurantDetailsDataModel$BadgesPosition) r6;
        badgeSlotView.getClass();
        restaurantDetailsDataModel$BadgesPosition.getClass();
        badgeSlotView.removeAllViews();
        int i2 = y.f78114a[restaurantDetailsDataModel$BadgesPosition.ordinal()];
        if (i2 == 1) {
            badgePosition = BadgePosition.BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING;
        } else {
            if (i2 != 2) {
                androidx.work.impl.model.p.j();
                return;
            }
            badgePosition = BadgePosition.BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING;
        }
        if (badgePosition == null) {
            return;
        }
        List list = (List) this.f73254a;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (((in.swiggy.android.tejas.commons.oldapi.models.menu.d) obj).b() == badgePosition) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((in.swiggy.android.tejas.commons.oldapi.models.menu.d) it.next()).a());
        }
        List list2 = (List) CollectionsKt.firstOrNull(arrayList3);
        if (list2 != null) {
            List<in.swiggy.android.tejas.commons.oldapi.models.menu.e> list3 = list2;
            arrayList = new ArrayList(b0.q(list3, 10));
            for (in.swiggy.android.tejas.commons.oldapi.models.menu.e eVar : list3) {
                in.swiggy.android.mxn.feature.dynamicwidget.g gVar = (in.swiggy.android.mxn.feature.dynamicwidget.g) this.b;
                Context context = badgeSlotView.getContext();
                context.getClass();
                in.swiggy.android.mxn.feature.dynamicwidget.f fVarA = gVar.a(context, eVar.b());
                fVarA.a();
                arrayList.add(fVarA);
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            badgeSlotView.setVisibility(8);
            return;
        }
        badgeSlotView.setVisibility(0);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            badgeSlotView.addView(((in.swiggy.android.mxn.feature.dynamicwidget.f) it2.next()).b);
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int m(int i2) {
        return h() + i2;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int n() {
        return (p() - h()) + 1;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int o(int i2) {
        List list = (List) F().f3847k.invoke(Integer.valueOf(i2));
        if (list.isEmpty()) {
            return -1;
        }
        return (list.size() + ((Number) ((Pair) CollectionsKt.U(list)).f87263a).intValue()) - 1;
    }

    @Override // io.reactivex.u
    public void onError(Throwable th) {
        th.getClass();
        m mVar = (m) this.b;
        if (mVar.x()) {
            kotlin.k kVar = Result.b;
            mVar.resumeWith(new Result.Failure(th));
        }
    }

    @Override // io.reactivex.u
    public void onSubscribe(io.reactivex.disposables.b bVar) {
        bVar.getClass();
        DisposableHelper.set(((io.reactivex.disposables.d) this.f73254a).f86433a, bVar);
    }

    @Override // io.reactivex.u
    public void onSuccess(Object obj) {
        obj.getClass();
        m mVar = (m) this.b;
        if (mVar.x()) {
            kotlin.k kVar = Result.b;
            mVar.resumeWith(obj);
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int p() {
        q qVar = (q) CollectionsKt.c0(F().f3849m);
        return F().q == Orientation.Vertical ? qVar.u : qVar.v;
    }

    @Override // in.swiggy.android.dls.filterchip.dropdown.l
    public com.facebook.appevents.codeless.i q(com.facebook.appevents.codeless.i iVar) {
        int iIntValue;
        iVar.getClass();
        in.swiggy.android.feature.search.facets.k kVar = (in.swiggy.android.feature.search.facets.k) this.f73254a;
        kVar.getClass();
        Integer num = ((in.swiggy.android.dls.filterchip.dropdown.g) iVar).b.b;
        if (num != null && (iIntValue = num.intValue()) >= 0) {
            in.swiggy.android.tejas.feature.listing.facets.model.d dVar = (in.swiggy.android.tejas.feature.listing.facets.model.d) kVar.f50306a.e().get(iIntValue);
            kVar.f(dVar, iIntValue + 1);
            kVar.f50308d.invoke(dVar, null, Boolean.FALSE);
        }
        return null;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int r() {
        int iK = in.swiggy.android.feature.home.bookinghud.f.K((q) CollectionsKt.U(F().f3849m), F().q) + (-F().n);
        if (iK > 0) {
            iK = 0;
        }
        return Math.abs(iK);
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int s(int i2) {
        int iH = h() + i2;
        List list = F().f3849m;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            q qVar = (q) obj;
            if ((F().q == Orientation.Vertical ? qVar.u : qVar.v) == iH) {
                arrayList.add(obj);
            }
        }
        int size2 = arrayList.size();
        int iMax = 0;
        for (int i4 = 0; i4 < size2; i4++) {
            iMax = Math.max(in.swiggy.android.feature.home.bookinghud.f.c0((q) arrayList.get(i4), F().q), iMax);
        }
        return iMax;
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int t() {
        p pVarF = F();
        return (int) (pVarF.q == Orientation.Vertical ? pVarF.e() & 4294967295L : pVarF.e() >> 32);
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int u() {
        q qVar = (q) CollectionsKt.c0(F().f3849m);
        return Math.abs(((in.swiggy.android.feature.home.bookinghud.f.c0(qVar, F().q) + in.swiggy.android.feature.home.bookinghud.f.K(qVar, F().q)) + F().s) - F().o);
    }

    @Override // com.swiggy.android.dw.schema.mutator.a
    public m1 v() {
        com.swiggy.android.dw.schema.model.v2.r rVar = (com.swiggy.android.dw.schema.model.v2.r) this.f73254a;
        com.swiggy.android.dw.schema.model.v2.r rVar2 = (com.swiggy.android.dw.schema.model.v2.r) this.b;
        if (rVar2 == null) {
            return rVar;
        }
        com.swiggy.android.dw.schema.model.v2.r rVar3 = new com.swiggy.android.dw.schema.model.v2.r(rVar2.b, (k1) null, (x2) null, 0, (b3) null, 62);
        k1 k1VarU = in.swiggy.android.widget.multisizemxn.item.n.u(rVar.f26093c, rVar2.f26093c, rVar3.f26093c);
        x2 x2VarA = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.A(rVar.f26094d, rVar2.f26094d, rVar3.f26094d);
        int i2 = ((m2) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(new m2(rVar.f26095e), new m2(rVar2.f26095e), new m2(rVar3.f26095e))).f26221a;
        s4 s4Var = rVar.f26096f;
        s4 s4Var2 = rVar2.f26096f;
        s4 p4Var = null;
        if ((s4Var instanceof p4) && (s4Var2 instanceof p4)) {
            x2 x2VarA2 = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.A(((p4) s4Var).b, ((p4) s4Var2).b, null);
            if (x2VarA2 != null) {
                p4Var = new p4(x2VarA2);
            }
        } else {
            p4Var = (s4) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(s4Var, s4Var2, null);
        }
        return com.swiggy.android.dw.schema.model.v2.r.c(rVar, null, k1VarU, x2VarA, i2, p4Var, (c3) in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.B(rVar.f26097g, rVar2.f26097g, rVar3.f26097g), 1);
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int w() {
        return F().p;
    }

    @Override // in.swiggy.android.dls.filterchip.dropdown.l
    public in.swiggy.android.dls.filterchip.dropdown.f x(com.facebook.appevents.codeless.i iVar) {
        iVar.getClass();
        in.swiggy.android.feature.search.facets.k kVar = (in.swiggy.android.feature.search.facets.k) this.f73254a;
        Context context = (Context) this.b;
        kVar.getClass();
        context.getClass();
        return kVar.c(context);
    }

    @Override // coil.memory.g
    public coil.memory.a y(MemoryCache$Key memoryCache$Key) {
        coil.memory.c cVar = (coil.memory.c) ((coil.memory.d) this.b).get(memoryCache$Key);
        if (cVar == null) {
            return null;
        }
        return new coil.memory.a(cVar.f13294a, cVar.b);
    }

    @Override // androidx.compose.foundation.lazy.layout.g
    public int z() {
        p pVarF = F();
        if (F().p == 0) {
            return -1;
        }
        return ((Number) pVarF.f3848l.invoke(Integer.valueOf(F().p - 1))).intValue();
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
    }

    public a(in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar, in.swiggy.android.smart_filters.f fVar) {
        fVar.getClass();
        this.f73254a = aVar;
        this.b = fVar;
    }

    public a(List list, in.swiggy.android.mxn.feature.dynamicwidget.g gVar) {
        list.getClass();
        gVar.getClass();
        this.f73254a = list;
        this.b = gVar;
    }

    public a(byte[] bArr, byte[] bArr2) {
        this.f73254a = bArr;
        this.b = bArr2 == null ? org.jose4j.lang.a.f90260a : bArr2;
    }

    public /* synthetic */ a(Object obj, Object obj2) {
        this.f73254a = obj;
        this.b = obj2;
    }

    public a(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar) {
        cVar.getClass();
        kVar.getClass();
        this.f73254a = cVar;
        this.b = kVar;
    }

    public a(Function1 function1) {
        this.f73254a = function1;
        this.b = new ConcurrentHashMap();
    }
}
