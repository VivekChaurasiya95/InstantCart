package in.swiggy.android.foodcart.plugins;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.appevents.j;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.compose.search.result.filters.v;
import in.swiggy.android.deeplinks.processor.SuperV2LinkProcessor;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.moviebeam.context.MovieBeamLoginContextManager$State;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderModelsKt;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.repositories.cart.services.MroParentCartMetadata;
import in.swiggy.android.swiggylynx.plugin.cart.Outcome;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressResponsePayload;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightPayload;
import in.swiggy.android.swiggylynx.plugin.cart.exitflow.ExitFlowPayload;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.request.GetLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.request.TenantParams;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.CartAddon;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.CartItem;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.GroupVariation2;
import in.swiggy.android.swiggylynx.plugin.cart.k;
import in.swiggy.android.swiggylynx.plugin.cart.manageSwipeGesture.ManageSwipeGestureRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.superV2.OpenSuperV2RequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.superV2.OpenSuperV2ResponsePayload;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartCustomizeParams;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartUpdateCouponRequestParams;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CartUpdateParams;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CustomizeCartResponsePayload;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.CustomizeLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.RestaurantDetailsParams;
import in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.request.UpdateLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.webviewloaded.WebViewLoadedPayload;
import in.swiggy.android.swiggylynx.plugin.gifting.GetGiftingLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.gifting.UpdateGiftingCartItem;
import in.swiggy.android.swiggylynx.plugin.gifting.UpdateGiftingCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayeligibility.CredEligibilityCache;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variants;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantsV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.address.model.AddressSortingWeight;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.oldapi.models.cart.a1;
import in.swiggy.android.tejas.oldapi.models.cart.d1;
import in.swiggy.android.tejas.oldapi.models.cart.i;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.android.tejas.oldapi.models.cart.v0;
import in.swiggy.android.tejas.oldapi.models.cart.x0;
import in.swiggy.android.widget.rxcards.viewmodels.rig.h;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.android.swiggylynx.plugin.cart.g {
    public final IFoodCartMetadataService A;
    public final ICartServiceProvider B;
    public final String C;
    public final String D;
    public final Function1 E;
    public final Function1 F;
    public final IFeatureFlags G;
    public final r H;
    public SwiggyLynxWebView I;
    public SwiggyLynxWebView J;
    public String K;
    public final LinkedHashMap L;
    public String M;
    public in.swiggy.android.repositories.cart.impl.a N;
    public final AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.base.services.uicomponent.a f51232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f51233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ICartOperationsService f51234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f51235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f51236g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.apputils.e f51237h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SharedPreferences f51238i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f51239j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f51240k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f51241l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f51242m;
    public final com.moengage.core.internal.repository.e n;
    public final in.swiggy.android.dependencyconfig.g o;
    public final in.swiggy.android.tejas.feature.irctc.a p;
    public final Function1 q;
    public final Function1 r;
    public final kotlin.jvm.functions.c s;
    public final dagger.a t;
    public final dagger.a u;
    public final dagger.a v;
    public final dagger.a w;
    public final FlowContext x;
    public final in.swiggy.android.repositories.cart.interfaces.c y;
    public final in.swiggy.android.repositories.cart.interfaces.f z;

    public f(AppCompatActivity appCompatActivity, in.swiggy.android.base.services.uicomponent.a aVar, in.swiggy.android.cartkit.interfaces.a aVar2, ICartOperationsService iCartOperationsService, in.swiggy.android.repositories.interfaces.a aVar3, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.apputils.e eVar, SharedPreferences sharedPreferences, Function0 function0, in.swiggy.android.analytics.newrelic.b bVar2, in.swiggy.android.analytics.interfaces.a aVar4, in.swiggy.android.repositories.interfaces.b bVar3, String str, String str2, com.moengage.core.internal.repository.e eVar2, in.swiggy.android.dependencyconfig.g gVar, in.swiggy.android.tejas.feature.irctc.a aVar5, Function1 function1, Function1 function2, in.swiggy.android.dogallery.ui.gallery.tab.a aVar6, dagger.a aVar7, dagger.a aVar8, dagger.a aVar9, dagger.a aVar10, FlowContext flowContext, in.swiggy.android.repositories.cart.interfaces.c cVar, in.swiggy.android.repositories.cart.interfaces.f fVar, IFoodCartMetadataService iFoodCartMetadataService, ICartServiceProvider iCartServiceProvider, String str3, String str4, in.swiggy.android.foodcart.fragments.b bVar4, in.swiggy.android.foodcart.fragments.b bVar5, IFeatureFlags iFeatureFlags) {
        aVar2.getClass();
        this.b = appCompatActivity;
        this.f51232c = aVar;
        this.f51233d = aVar2;
        this.f51234e = iCartOperationsService;
        this.f51235f = aVar3;
        this.f51236g = bVar;
        this.f51237h = eVar;
        this.f51238i = sharedPreferences;
        this.f51239j = function0;
        this.f51240k = bVar2;
        this.f51241l = aVar4;
        this.f51242m = str;
        this.n = eVar2;
        this.o = gVar;
        this.p = aVar5;
        this.q = function1;
        this.r = function2;
        this.s = aVar6;
        this.t = aVar7;
        this.u = aVar8;
        this.v = aVar9;
        this.w = aVar10;
        this.x = flowContext;
        this.y = cVar;
        this.z = fVar;
        this.A = iFoodCartMetadataService;
        this.B = iCartServiceProvider;
        this.C = str3;
        this.D = str4;
        this.E = bVar4;
        this.F = bVar5;
        this.G = iFeatureFlags;
        this.H = s.a(new in.swiggy.android.feature.menuv2.viewmodel.c(29));
        this.L = new LinkedHashMap();
        this.M = "";
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void C(CustomizeLocalCartRequestPayload customizeLocalCartRequestPayload, final String str, final SwiggyLynxWebView swiggyLynxWebView) {
        LinkedHashMap<String, LinkedHashMap<String, MenuItemInCart>> linkedHashMap;
        customizeLocalCartRequestPayload.getClass();
        str.getClass();
        CartCustomizeParams cartCustomizeParams = customizeLocalCartRequestPayload.b;
        l lVar = cartCustomizeParams.f65098a;
        if (lVar != null) {
            String strValueOf = String.valueOf(lVar);
            GsonBuilder gsonBuilder = new GsonBuilder();
            in.swiggy.android.commons.shared.a aVar = new in.swiggy.android.commons.shared.a();
            Class cls = Boolean.TYPE;
            gsonBuilder.registerTypeAdapter(cls, aVar);
            gsonBuilder.registerTypeAdapter(cls, aVar);
            gsonBuilder.serializeNulls().setLenient();
            Gson gsonCreate = gsonBuilder.create();
            in.swiggy.android.tejas.commons.oldapi.models.cart.b bVar = (in.swiggy.android.tejas.commons.oldapi.models.cart.b) (gsonCreate == null ? gsonCreate.fromJson(strValueOf, in.swiggy.android.tejas.commons.oldapi.models.cart.b.class) : GsonInstrumentation.fromJson(gsonCreate, strValueOf, in.swiggy.android.tejas.commons.oldapi.models.cart.b.class));
            bVar.getClass();
            MenuItemInCart menuItemInCart = new MenuItemInCart();
            MenuItem menuItem = new MenuItem();
            menuItem.mId = bVar.mMenuItemId;
            menuItemInCart.v(menuItem);
            menuItemInCart.b(bVar);
            this.J = swiggyLynxWebView;
            String str2 = menuItemInCart.m().mId;
            str2.getClass();
            this.M = str2;
            Restaurant restaurant = new Restaurant();
            RestaurantDetailsParams restaurantDetailsParams = cartCustomizeParams.b;
            restaurant.mName = restaurantDetailsParams.b;
            restaurant.mId = restaurantDetailsParams.f65121a;
            restaurant.dishStyle = restaurantDetailsParams.a();
            String strA = in.swiggy.android.swiggylynx.utils.d.a(customizeLocalCartRequestPayload.f65120a.f65044d);
            if (strA == null) {
                strA = this.D;
            }
            in.swiggy.android.repositories.cart.impl.a aVarE = E(restaurant.mId, strA);
            this.N = aVarE;
            if (aVarE == null) {
                K(swiggyLynxWebView, str);
                return;
            }
            in.swiggy.android.repositories.cart.data.a aVar2 = aVarE.f62754a;
            LinkedHashMap<String, MenuItemInCart> linkedHashMap2 = (aVar2 == null || (linkedHashMap = aVar2.f62738a) == null) ? null : linkedHashMap.get(menuItemInCart.m().mId);
            LinkedHashMap linkedHashMap3 = this.L;
            linkedHashMap3.clear();
            if (linkedHashMap2 != null) {
                for (Map.Entry<String, MenuItemInCart> entry : linkedHashMap2.entrySet()) {
                    linkedHashMap3.put(entry.getKey(), Integer.valueOf(entry.getValue().p()));
                }
            }
            boolean z = cartCustomizeParams.f65099c;
            in.swiggy.android.cartkit.interfaces.a aVar3 = this.f51233d;
            if (z) {
                aVar3.z(menuItemInCart, restaurant, new e0() { // from class: in.swiggy.android.foodcart.plugins.d
                    @Override // in.swiggy.android.commons.utils.e0
                    public final void run() {
                        f fVar = this.f51229a;
                        n.w(LifecycleOwnerKt.getLifecycleScope(fVar.b), null, null, new CartPlugin$bottomsheetDismissed$1$1(fVar, swiggyLynxWebView, str, null), 3);
                    }
                });
            } else if (aVarE.d0(menuItemInCart)) {
                aVar3.n(menuItemInCart, new e0() { // from class: in.swiggy.android.foodcart.plugins.d
                    @Override // in.swiggy.android.commons.utils.e0
                    public final void run() {
                        f fVar = this.f51229a;
                        n.w(LifecycleOwnerKt.getLifecycleScope(fVar.b), null, null, new CartPlugin$bottomsheetDismissed$1$1(fVar, swiggyLynxWebView, str, null), 3);
                    }
                }, restaurant.mId, restaurant);
            }
        }
    }

    public final void D(SwiggyLynxWebView swiggyLynxWebView, String str, MenuItemInCart menuItemInCart) {
        str.getClass();
        menuItemInCart.getClass();
        CustomizeCartResponsePayload customizeCartResponsePayload = new CustomizeCartResponsePayload();
        HashMap<String, List<Addon>> map = menuItemInCart.mAddons;
        Map<String, Variation> map2 = menuItemInCart.mVariants;
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, List<Addon>> entry : map.entrySet()) {
                entry.getClass();
                Map.Entry<String, List<Addon>> entry2 = entry;
                String key = entry2.getKey();
                for (Addon addon : entry2.getValue()) {
                    key.getClass();
                    arrayList.add(new CartAddon(key, addon.mId, addon.mPrice, addon.mName));
                }
            }
        }
        customizeCartResponsePayload.b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (map2 != null && !map2.isEmpty()) {
            for (Map.Entry<String, Variation> entry3 : map2.entrySet()) {
                String key2 = entry3.getKey();
                Variation value = entry3.getValue();
                GroupVariation2 groupVariation2 = new GroupVariation2(0);
                key2.getClass();
                groupVariation2.c(Long.valueOf(Long.parseLong(key2)));
                String str2 = value.mId;
                groupVariation2.d(str2 != null ? Long.valueOf(Long.parseLong(str2)) : null);
                groupVariation2.f(Double.valueOf(value.mPrice));
                groupVariation2.e(value.mName);
                arrayList2.add(groupVariation2);
            }
        }
        customizeCartResponsePayload.f65119a = arrayList2;
        swiggyLynxWebView.b(str, 0, null, customizeCartResponsePayload, CustomizeCartResponsePayload.INSTANCE.serializer());
        this.J = null;
        this.N = null;
    }

    public final in.swiggy.android.repositories.cart.impl.a E(String str, String str2) {
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (!StringsKt.T(string)) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.B.getCartService(new CartServiceProviderContext(string, str2)).getCart();
            if (cart instanceof in.swiggy.android.repositories.cart.impl.a) {
                return (in.swiggy.android.repositories.cart.impl.a) cart;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    public final ICartService F(UpdateLocalCartRequestPayload updateLocalCartRequestPayload) {
        String str;
        String string;
        String string2;
        String str2 = updateLocalCartRequestPayload.b.f65106a;
        String str3 = null;
        if (str2 == null || (string = StringsKt.u0(str2).toString()) == null) {
            str = this.C;
            if (str != null && (string2 = StringsKt.u0(str).toString()) != null && !StringsKt.T(string2)) {
                str3 = string2;
            }
            if (str3 == null) {
                string = "";
            } else {
                string = str3;
            }
        } else {
            if (StringsKt.T(string)) {
                string = null;
            }
            if (string == null) {
                str = this.C;
                if (str != null) {
                    str3 = string2;
                }
                if (str3 == null) {
                    string = "";
                } else {
                    string = str3;
                }
            }
        }
        String strA = in.swiggy.android.swiggylynx.utils.d.a(updateLocalCartRequestPayload.f65124a.f65044d);
        if (strA == null) {
            strA = this.D;
        }
        return this.B.getCartService(new CartServiceProviderContext(string, strA));
    }

    public final Address G(UpdateLocalCartRequestPayload updateLocalCartRequestPayload) {
        Address addressN;
        CartUpdateParams cartUpdateParams = updateLocalCartRequestPayload.b;
        l lVar = cartUpdateParams.w;
        if (lVar == null) {
            String str = cartUpdateParams.f65108d;
            if (str == null || (addressN = ((in.swiggy.android.repositories.saveablecontexts.f) this.f51235f).n(str)) == null) {
                return null;
            }
            return addressN.v1();
        }
        String strValueOf = String.valueOf(lVar);
        GsonBuilder gsonBuilder = new GsonBuilder();
        in.swiggy.android.commons.shared.a aVar = new in.swiggy.android.commons.shared.a();
        Class cls = Boolean.TYPE;
        gsonBuilder.registerTypeAdapter(cls, aVar);
        gsonBuilder.registerTypeAdapter(cls, aVar);
        gsonBuilder.serializeNulls().setLenient();
        Gson gsonCreate = gsonBuilder.create();
        return (Address) (gsonCreate == null ? gsonCreate.fromJson(strValueOf, Address.class) : GsonInstrumentation.fromJson(gsonCreate, strValueOf, Address.class));
    }

    public final void H(String str, String str2) {
        this.f51240k.a("payment_web_native_bridge_response", p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str), new Pair("status_code", 0), new Pair("status_message", str2)));
    }

    public final void I(String str, String str2, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        H(str2, str + ComposeSessionReplayConstants.Formats.COLON_SPACE + CollectionsKt.b0(arrayList, null, null, null, null, 63));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    /* JADX WARN: Code duplicated, block: B:13:0x001d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:31:0x004f  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    public final void J(String str, UpdateLocalCartRequestPayload updateLocalCartRequestPayload) {
        Address addressG;
        String str2;
        String strValueOf;
        String strValueOf2;
        ArrayList arrayList;
        in.swiggy.android.tejas.oldapi.models.cart.detip.a aVar;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar;
        CartUpdateParams cartUpdateParams = updateLocalCartRequestPayload.b;
        String id = cartUpdateParams.f65108d;
        if (id == null) {
            addressG = G(updateLocalCartRequestPayload);
            if (addressG != null) {
                id = addressG.getId();
                str2 = id;
            } else {
                str2 = null;
            }
        } else {
            if (StringsKt.T(id)) {
                id = null;
            }
            if (id == null) {
                addressG = G(updateLocalCartRequestPayload);
                if (addressG != null) {
                    id = addressG.getId();
                    str2 = id;
                } else {
                    str2 = null;
                }
            } else {
                str2 = id;
            }
        }
        Long lD = cartUpdateParams.d();
        if (lD == null) {
            strValueOf = null;
        } else {
            if (lD.longValue() == 0) {
                lD = null;
            }
            if (lD != null) {
                strValueOf = String.valueOf(lD.longValue());
            } else {
                strValueOf = null;
            }
        }
        String str3 = cartUpdateParams.u;
        if (str3 == null) {
            str3 = "REGULAR";
        } else {
            if (StringsKt.T(str3)) {
                str3 = null;
            }
            if (str3 == null) {
                str3 = "REGULAR";
            }
        }
        Long originalCartId = cartUpdateParams.getOriginalCartId();
        if (originalCartId == null) {
            strValueOf2 = null;
        } else {
            if (originalCartId.longValue() == 0) {
                originalCartId = null;
            }
            if (originalCartId != null) {
                strValueOf2 = String.valueOf(originalCartId.longValue());
            } else {
                strValueOf2 = null;
            }
        }
        List list = cartUpdateParams.f65113i;
        String str4 = cartUpdateParams.q;
        List list2 = cartUpdateParams.r;
        if (list2 != null) {
            List<CartUpdateCouponRequestParams> list3 = list2;
            ArrayList arrayList2 = new ArrayList(b0.q(list3, 10));
            for (CartUpdateCouponRequestParams cartUpdateCouponRequestParams : list3) {
                arrayList2.add(new i(cartUpdateCouponRequestParams.f65105a, cartUpdateCouponRequestParams.b));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        Map map = o.F(this.G) ? cartUpdateParams.J : null;
        Boolean bool = cartUpdateParams.F;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        l lVar = cartUpdateParams.p;
        if (lVar != null) {
            try {
                GsonBuilder gsonBuilder = new GsonBuilder();
                in.swiggy.android.commons.shared.a aVar2 = new in.swiggy.android.commons.shared.a();
                Class cls = Boolean.TYPE;
                gsonBuilder.registerTypeAdapter(cls, aVar2);
                gsonBuilder.registerTypeAdapter(cls, aVar2);
                gsonBuilder.serializeNulls().setLenient();
                Gson gsonCreate = gsonBuilder.create();
                String string = lVar.toString();
                aVar = (in.swiggy.android.tejas.oldapi.models.cart.detip.a) (gsonCreate == null ? gsonCreate.fromJson(string, in.swiggy.android.tejas.oldapi.models.cart.detip.a.class) : GsonInstrumentation.fromJson(gsonCreate, string, in.swiggy.android.tejas.oldapi.models.cart.detip.a.class));
            } catch (Exception unused) {
                aVar = null;
            }
            in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar2 = new in.swiggy.android.tejas.oldapi.models.cart.detip.b();
            bVar2.c(aVar != null ? aVar.getAmount() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            bVar2.d(aVar != null ? aVar.getOptIn() : false);
            bVar = bVar2;
        } else {
            bVar = null;
        }
        List list4 = cartUpdateParams.z;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar = cartUpdateParams.E;
        Integer numValueOf = Integer.valueOf(cartUpdateParams.f65109e);
        String str5 = cartUpdateParams.x;
        String str6 = cartUpdateParams.I;
        String str7 = strValueOf;
        Boolean bool2 = cartUpdateParams.t;
        this.A.retainParentCartMetadata(str, new MroParentCartMetadata(str2, str7, str3, strValueOf2, list, str4, arrayList, map, zBooleanValue, bVar, list4, cVar, numValueOf, str5, str6, bool2 != null ? bool2.booleanValue() : false, in.swiggy.android.menu.header.s.M(cartUpdateParams.L)));
    }

    public final void K(SwiggyLynxWebView swiggyLynxWebView, String str) {
        com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, null, j.x(com.swiggy.lynx.model.response.a.INSTANCE.serializer()), 6);
        this.J = null;
        this.N = null;
        this.L.clear();
    }

    /* JADX WARN: Code duplicated, block: B:235:0x0598  */
    /* JADX WARN: Code duplicated, block: B:238:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:246:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:248:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:249:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:266:0x05bd A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void L(UpdateLocalCartRequestPayload updateLocalCartRequestPayload, String str, ICartService iCartService) {
        int i2;
        AddressSortingWeight addressSortingWeight;
        ArrayList arrayList;
        List<MroCartEntry> activeCartEntriesForScope;
        Iterator<T> it;
        Object next;
        MroCartEntry mroCartEntry;
        MroCartEntry mroCartEntry2;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        String string;
        CharSequence charSequence;
        v0 v0Var;
        MenuItem menuItem;
        LinkedHashMap linkedHashMap;
        m0 m0Var;
        m0 m0Var2;
        updateLocalCartRequestPayload.getClass();
        ICartService iCartServiceF = iCartService == null ? F(updateLocalCartRequestPayload) : iCartService;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = iCartServiceF.getCart();
        cart2.getClass();
        in.swiggy.android.repositories.cart.impl.a aVar = (in.swiggy.android.repositories.cart.impl.a) cart2;
        in.swiggy.android.repositories.cart.data.a aVar2 = aVar.f62754a;
        boolean z = true;
        boolean z2 = (aVar2 == null || (m0Var2 = aVar2.p) == null || !m0Var2.isPocketHeroRestaurant) ? false : true;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap<String, LinkedHashMap<String, MenuItemInCart>> linkedHashMap3 = aVar.f62754a.f62738a;
        linkedHashMap3.getClass();
        Iterator<Map.Entry<String, LinkedHashMap<String, MenuItemInCart>>> it2 = linkedHashMap3.entrySet().iterator();
        while (it2.hasNext()) {
            LinkedHashMap<String, MenuItemInCart> value = it2.next().getValue();
            value.getClass();
            for (Map.Entry<String, MenuItemInCart> entry : value.entrySet()) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        in.swiggy.android.repositories.cart.data.a aVar3 = aVar.f62754a;
        long j2 = (aVar3 == null || (m0Var = aVar3.p) == null) ? 0L : m0Var.occasionDate;
        iCartServiceF.wipe();
        in.swiggy.android.repositories.cart.data.a aVar4 = aVar.f62754a;
        CartUpdateParams cartUpdateParams = updateLocalCartRequestPayload.b;
        Long l2 = cartUpdateParams.f65115k;
        aVar4.U = l2 != null ? l2.longValue() : System.currentTimeMillis();
        Address addressG = G(updateLocalCartRequestPayload);
        in.swiggy.android.repositories.cart.data.a aVar5 = aVar.f62754a;
        aVar5.o = addressG;
        int i3 = cartUpdateParams.f65109e;
        String str2 = cartUpdateParams.x;
        String str3 = cartUpdateParams.q;
        Map<String, String> map = cartUpdateParams.J;
        in.swiggy.android.tejas.feature.irctc.b bVar = cartUpdateParams.D;
        aVar5.f62749m = i3 == 1;
        aVar.f62755c = cartUpdateParams.n;
        aVar.f62756d = cartUpdateParams.o;
        aVar5.v = cartUpdateParams.getBatchOptIn();
        l lVar = cartUpdateParams.p;
        Class cls = Boolean.TYPE;
        if (lVar != null) {
            String strValueOf = String.valueOf(lVar);
            GsonBuilder gsonBuilder = new GsonBuilder();
            in.swiggy.android.commons.shared.a aVar6 = new in.swiggy.android.commons.shared.a();
            gsonBuilder.registerTypeAdapter(cls, aVar6);
            gsonBuilder.registerTypeAdapter(cls, aVar6);
            gsonBuilder.serializeNulls().setLenient();
            Gson gsonCreate = gsonBuilder.create();
            in.swiggy.android.tejas.oldapi.models.cart.detip.a aVar7 = (in.swiggy.android.tejas.oldapi.models.cart.detip.a) (gsonCreate == null ? gsonCreate.fromJson(strValueOf, in.swiggy.android.tejas.oldapi.models.cart.detip.a.class) : GsonInstrumentation.fromJson(gsonCreate, strValueOf, in.swiggy.android.tejas.oldapi.models.cart.detip.a.class));
            in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar2 = new in.swiggy.android.tejas.oldapi.models.cart.detip.b();
            i2 = 0;
            bVar2.c(aVar7 != null ? aVar7.getAmount() : 0.0d);
            bVar2.d(aVar7 != null ? aVar7.getOptIn() : false);
            aVar.f62754a.x = bVar2;
        } else {
            z = true;
            i2 = 0;
        }
        List<CartItem> list = cartUpdateParams.f65116l;
        if (list != null) {
            for (CartItem cartItem : list) {
                MenuItemInCart menuItemInCart = new MenuItemInCart();
                MenuItem menuItem2 = new MenuItem();
                iCartServiceF = iCartServiceF;
                String str4 = cartItem.q;
                in.swiggy.android.repositories.cart.impl.a aVar8 = aVar;
                Long l3 = cartItem.b;
                menuItem2.mName = str4;
                String str5 = str3;
                String strA = in.swiggy.android.tejas.commons.oldapi.utils.b.a(cartItem.a(menuItem2.mAddonGroups), String.valueOf(l3), cartItem.e(null, null));
                if (linkedHashMap2.containsKey(strA)) {
                    MenuItemInCart menuItemInCart2 = (MenuItemInCart) linkedHashMap2.get(strA);
                    if (menuItemInCart2 == null || (menuItem = menuItemInCart2.m()) == null) {
                        menuItem = new MenuItem();
                    }
                } else {
                    menuItem = menuItem2;
                }
                List list2 = cartItem.f65059l;
                if (list2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = list2.iterator();
                    while (it3.hasNext()) {
                        l lVar2 = (l) it3.next();
                        GsonBuilder gsonBuilder2 = new GsonBuilder();
                        LinkedHashMap linkedHashMap4 = linkedHashMap2;
                        in.swiggy.android.commons.shared.a aVar9 = new in.swiggy.android.commons.shared.a();
                        gsonBuilder2.registerTypeAdapter(cls, aVar9);
                        gsonBuilder2.registerTypeAdapter(cls, aVar9);
                        gsonBuilder2.serializeNulls().setLenient();
                        Gson gsonCreate2 = gsonBuilder2.create();
                        String string2 = lVar2.toString();
                        Iterator it4 = it3;
                        arrayList2.add((AddonGroup) (gsonCreate2 == null ? gsonCreate2.fromJson(string2, AddonGroup.class) : GsonInstrumentation.fromJson(gsonCreate2, string2, AddonGroup.class)));
                        it3 = it4;
                        linkedHashMap2 = linkedHashMap4;
                    }
                    linkedHashMap = linkedHashMap2;
                    menuItem.mAddonGroups = arrayList2;
                } else {
                    linkedHashMap = linkedHashMap2;
                }
                l lVar3 = cartItem.f65060m;
                if (lVar3 != null) {
                    String strValueOf2 = String.valueOf(lVar3);
                    if (j.C(Boolean.valueOf(strValueOf2.length() == 0 ? z : i2))) {
                        GsonBuilder gsonBuilder3 = new GsonBuilder();
                        in.swiggy.android.commons.shared.a aVar10 = new in.swiggy.android.commons.shared.a();
                        gsonBuilder3.registerTypeAdapter(cls, aVar10);
                        gsonBuilder3.registerTypeAdapter(cls, aVar10);
                        gsonBuilder3.serializeNulls().setLenient();
                        Gson gsonCreate3 = gsonBuilder3.create();
                        menuItem.mVariants = (Variants) (gsonCreate3 == null ? gsonCreate3.fromJson(strValueOf2, Variants.class) : GsonInstrumentation.fromJson(gsonCreate3, strValueOf2, Variants.class));
                    }
                }
                l lVar4 = cartItem.n;
                if (lVar4 != null) {
                    String strValueOf3 = String.valueOf(lVar4);
                    if (j.C(Boolean.valueOf(strValueOf3.length() == 0 ? z : i2))) {
                        GsonBuilder gsonBuilder4 = new GsonBuilder();
                        in.swiggy.android.commons.shared.a aVar11 = new in.swiggy.android.commons.shared.a();
                        gsonBuilder4.registerTypeAdapter(cls, aVar11);
                        gsonBuilder4.registerTypeAdapter(cls, aVar11);
                        gsonBuilder4.serializeNulls().setLenient();
                        Gson gsonCreate4 = gsonBuilder4.create();
                        menuItem.mVariantsV2 = (VariantsV2) (gsonCreate4 == null ? gsonCreate4.fromJson(strValueOf3, VariantsV2.class) : GsonInstrumentation.fromJson(gsonCreate4, strValueOf3, VariantsV2.class));
                    }
                }
                String str6 = cartItem.r;
                if (str6 == null) {
                    str6 = "";
                }
                menuItem.cartContext = str6;
                menuItem.mId = String.valueOf(l3);
                menuItem.mRewardType = cartItem.f65052e;
                menuItem.mFreebieType = cartItem.f65053f;
                menuItem.isStrikeThrough = Boolean.valueOf(cartItem.o);
                menuItem.mImagePath = cartItem.u;
                menuItem.itemCartCategoryType = cartItem.getCartCategoryType();
                menuItem.nudgeType = cartItem.getItemNudgeType();
                menuItem.mMaxFreeAddons = cartItem.getMMaxFreeAddons();
                menuItem.defaultVariantCombinationFinalPrice = Double.valueOf(cartItem.p);
                menuItem.itemOfferCartMeta = cartItem.t;
                menuItemInCart.A(cartItem.f65057j);
                menuItemInCart.B(cartItem.f65058k);
                menuItem.offerIds = cartItem.s;
                double d2 = cartItem.f65055h;
                if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    menuItem.D(d2);
                }
                menuItemInCart.v(menuItem);
                menuItemInCart.u(cartItem.f65056i);
                Integer num = cartItem.f65049a;
                if (num != null) {
                    aVar = aVar8;
                    aVar.updateCompoundMenuItem(menuItemInCart.m(), num.intValue(), cartItem.a(menuItem.mAddonGroups), cartItem.e(menuItem.mVariants, menuItem.mVariantsV2), "", menuItemInCart.k());
                    map = map;
                    str3 = str5;
                    cls = cls;
                    list = list;
                    bVar = bVar;
                } else {
                    aVar = aVar8;
                    str3 = str5;
                }
                linkedHashMap2 = linkedHashMap;
            }
        }
        ICartService iCartService2 = iCartServiceF;
        String str7 = str3;
        Map<String, String> map2 = map;
        in.swiggy.android.tejas.feature.irctc.b bVar3 = bVar;
        List list3 = list;
        Class cls2 = cls;
        O(updateLocalCartRequestPayload, (list3 == null || (list3.isEmpty() ^ true) != z) ? i2 : 1);
        in.swiggy.android.repositories.cart.data.a aVar12 = aVar.f62754a;
        String str8 = cartUpdateParams.f65106a;
        String str9 = cartUpdateParams.b;
        String str10 = cartUpdateParams.f65107c;
        Integer num2 = cartUpdateParams.v;
        aVar12.p = m0.e(str8, str9, "", str10, false, (num2 != null && num2.intValue() == 1) ? 1 : i2, j2, z2, cartUpdateParams.M);
        in.swiggy.android.repositories.cart.data.a aVar13 = aVar.f62754a;
        aVar13.L = cartUpdateParams.F;
        aVar13.M = cartUpdateParams.G;
        aVar13.W = in.swiggy.android.menu.header.s.M(cartUpdateParams.L);
        if (map2 != null && !map2.isEmpty()) {
            aVar.f62754a.N = map2;
        }
        Restaurant restaurant = new Restaurant();
        restaurant.mName = cartUpdateParams.b;
        restaurant.mId = cartUpdateParams.f65106a;
        restaurant.mImagePath = cartUpdateParams.f65107c;
        if (cartUpdateParams.getAddressSortingWeight() != null) {
            String strValueOf4 = String.valueOf(cartUpdateParams.getAddressSortingWeight());
            GsonBuilder gsonBuilder5 = new GsonBuilder();
            in.swiggy.android.commons.shared.a aVar14 = new in.swiggy.android.commons.shared.a();
            gsonBuilder5.registerTypeAdapter(cls2, aVar14);
            gsonBuilder5.registerTypeAdapter(cls2, aVar14);
            gsonBuilder5.serializeNulls().setLenient();
            Gson gsonCreate5 = gsonBuilder5.create();
            addressSortingWeight = (AddressSortingWeight) (gsonCreate5 == null ? gsonCreate5.fromJson(strValueOf4, AddressSortingWeight.class) : GsonInstrumentation.fromJson(gsonCreate5, strValueOf4, AddressSortingWeight.class));
        } else {
            addressSortingWeight = null;
        }
        in.swiggy.android.tejas.oldapi.network.responses.e0 e0Var = aVar.f62754a.s;
        if (e0Var == null || (v0Var = e0Var.mReviewedCart) == null) {
            in.swiggy.android.tejas.oldapi.network.responses.e0 e0Var2 = new in.swiggy.android.tejas.oldapi.network.responses.e0(Integer.valueOf(i2), "");
            v0 v0Var2 = new v0();
            Long lD = cartUpdateParams.d();
            String strValueOf5 = lD != null ? String.valueOf(lD.longValue()) : null;
            v0Var2.cartId = strValueOf5 != null ? strValueOf5 : "";
            v0Var2.mCouponCode = str7;
            v0Var2.mRestaurant = restaurant;
            v0Var2.discountMessage = str2;
            v0Var2.addressSortingWeight = addressSortingWeight;
            v0Var2.originalCartId = String.valueOf(cartUpdateParams.getOriginalCartId());
            e0Var2.mReviewedCart = v0Var2;
            aVar.f62754a.s = e0Var2;
        } else {
            Long lD2 = cartUpdateParams.d();
            String strValueOf6 = lD2 != null ? String.valueOf(lD2.longValue()) : null;
            v0Var.cartId = strValueOf6 != null ? strValueOf6 : "";
            v0 v0Var3 = aVar.f62754a.s.mReviewedCart;
            v0Var3.mCouponCode = str7;
            v0Var3.mRestaurant = restaurant;
            v0Var3.discountMessage = str2;
            v0Var3.addressSortingWeight = addressSortingWeight;
            v0Var3.originalCartId = String.valueOf(cartUpdateParams.getOriginalCartId());
        }
        in.swiggy.android.repositories.cart.data.a aVar15 = aVar.f62754a;
        List list4 = cartUpdateParams.r;
        if (list4 != null) {
            List<CartUpdateCouponRequestParams> list5 = list4;
            arrayList = new ArrayList(b0.q(list5, 10));
            for (CartUpdateCouponRequestParams cartUpdateCouponRequestParams : list5) {
                arrayList.add(new i(cartUpdateCouponRequestParams.f65105a, cartUpdateCouponRequestParams.b));
            }
        } else {
            arrayList = null;
        }
        aVar15.O = arrayList;
        in.swiggy.android.repositories.cart.data.a aVar16 = aVar.f62754a;
        aVar16.V = cartUpdateParams.K;
        aVar16.w = cartUpdateParams.t;
        aVar16.B = cartUpdateParams.z;
        in.swiggy.android.tejas.feature.irctc.a.i(this.p, bVar3 != null ? bVar3.getEncodedIrctcData() : null, bVar3 != null ? bVar3.getPhoneNo() : null, bVar3 != null ? bVar3.getPlatformNo() : null, bVar3 != null ? bVar3.getBerth() : null, bVar3 != null ? bVar3.getCoach() : null, bVar3 != null ? bVar3.getStationName() : null, 960);
        aVar.f62754a.K = new in.swiggy.android.tejas.oldapi.models.cart.c(i2);
        in.swiggy.android.tejas.oldapi.models.cart.c cVar = aVar.f62754a.K;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar2 = cartUpdateParams.E;
        cVar.h(cVar2 != null ? cVar2.getCartInitializationSource() : null);
        in.swiggy.android.tejas.oldapi.models.cart.c cVar3 = aVar.f62754a.K;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar4 = cartUpdateParams.E;
        cVar3.g(cVar4 != null ? cVar4.getCartCategoryType() : null);
        in.swiggy.android.tejas.oldapi.models.cart.c cVar5 = aVar.f62754a.K;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar6 = cartUpdateParams.E;
        cVar5.i(cVar6 != null ? cVar6.getRequestContexts() : null);
        in.swiggy.android.tejas.oldapi.models.cart.c cVar7 = aVar.f62754a.K;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar8 = cartUpdateParams.E;
        cVar7.f(cVar8 != null ? cVar8.getAdditionalContext() : null);
        in.swiggy.android.tejas.oldapi.models.cart.c cVar9 = cartUpdateParams.E;
        Map additionalContext = cVar9 != null ? cVar9.getAdditionalContext() : null;
        in.swiggy.android.cartkit.interfaces.a aVar17 = this.f51233d;
        aVar17.c(additionalContext);
        if ((additionalContext == null || (charSequence = (CharSequence) additionalContext.get("moviebeam")) == null || charSequence.length() == 0) && in.swiggy.android.moviebeam.context.b.c() && in.swiggy.android.moviebeam.context.b.c()) {
            in.swiggy.android.moviebeam.context.b.l(MovieBeamLoginContextManager$State.IDLE);
        }
        aVar17.h(additionalContext);
        in.swiggy.android.repositories.cart.data.a aVar18 = aVar.f62754a;
        aVar18.F = cartUpdateParams.C;
        aVar18.D = cartUpdateParams.A;
        aVar18.E = cartUpdateParams.B;
        iCartService2.save();
        String str11 = this.f51242m;
        if (str11 != null && str11.equals("cart")) {
            HashMap mapF = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, str, null, 2);
            String str12 = this.D;
            String str13 = this.C;
            if (str13 == null || (string = StringsKt.u0(str13).toString()) == null) {
                activeCartEntriesForScope = this.B.getActiveCartEntriesForScope(str12);
                it = activeCartEntriesForScope.iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((MroCartEntry) next).getCart().j0() == null);
                mroCartEntry = (MroCartEntry) next;
                if (mroCartEntry != null || (cart = mroCartEntry.getCart()) == null) {
                    mroCartEntry2 = (MroCartEntry) CollectionsKt.firstOrNull(activeCartEntriesForScope);
                    if (mroCartEntry2 != null) {
                        cart = mroCartEntry2.getCart();
                    } else {
                        cart = null;
                    }
                }
            } else {
                if (StringsKt.T(string)) {
                    string = null;
                }
                if (string == null || (cart = E(string, str12)) == null) {
                    activeCartEntriesForScope = this.B.getActiveCartEntriesForScope(str12);
                    it = activeCartEntriesForScope.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((MroCartEntry) next).getCart().j0() == null);
                    mroCartEntry = (MroCartEntry) next;
                    if (mroCartEntry != null) {
                        mroCartEntry2 = (MroCartEntry) CollectionsKt.firstOrNull(activeCartEntriesForScope);
                        if (mroCartEntry2 != null) {
                            cart = mroCartEntry2.getCart();
                        } else {
                            cart = null;
                        }
                    } else {
                        mroCartEntry2 = (MroCartEntry) CollectionsKt.firstOrNull(activeCartEntriesForScope);
                        if (mroCartEntry2 != null) {
                            cart = mroCartEntry2.getCart();
                        } else {
                            cart = null;
                        }
                    }
                }
            }
            if (cart != null) {
                in.swiggy.android.analytics.interfaces.a aVar19 = this.f51241l;
                in.swiggy.android.dish.dishviewmodels.s.Y(cart, aVar19, mapF);
                if (cart.j0() != null) {
                    aVar19.j(cart.j0().cartId, new ArrayList());
                }
            }
        }
        aVar.f62754a.T = cartUpdateParams.N;
    }

    public final boolean M(UpdateLocalCartRequestPayload updateLocalCartRequestPayload, String str, boolean z, k kVar) {
        ICartServiceProvider iCartServiceProvider = this.B;
        if (!z) {
            String str2 = this.D;
            if (iCartServiceProvider.isMultiCartEnabledForScope(str2)) {
                J(str2, updateLocalCartRequestPayload);
            }
            L(updateLocalCartRequestPayload, str, null);
            return true;
        }
        String strA = in.swiggy.android.swiggylynx.utils.d.a(updateLocalCartRequestPayload.f65124a.f65044d);
        int i2 = 0;
        if (strA != null) {
            Iterable iterable = updateLocalCartRequestPayload.b.f65114j;
            if (iterable == null) {
                iterable = EmptyList.f87280a;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : iterable) {
                String str3 = ((CartUpdateParams) obj).f65106a;
                if (str3 != null && !StringsKt.T(str3)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "subscriptionUpdateDurationMs", new c(this, updateLocalCartRequestPayload));
                in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "removedCartCleanupDurationMs", new b(this, iCartServiceProvider, strA, arrayList));
                in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "parentMetadataDurationMs", new b(3, this, strA, updateLocalCartRequestPayload));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                boolean z2 = true;
                int i3 = 0;
                for (Object obj2 : arrayList) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        a0.p();
                        throw null;
                    }
                    CartUpdateParams cartUpdateParams = (CartUpdateParams) obj2;
                    String str4 = cartUpdateParams.f65106a;
                    if (str4 == null) {
                        str4 = "";
                    }
                    ICartService iCartService = (ICartService) in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, androidx.camera.camera2.internal.l.i(i3, "cartServiceLookupDurationMs_"), new b(i2, iCartServiceProvider, str4, strA));
                    boolean zBooleanValue = ((Boolean) in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, androidx.camera.camera2.internal.l.i(i3, "cartUpdateDurationMs_"), new v(this, updateLocalCartRequestPayload, cartUpdateParams, str, iCartService, 9))).booleanValue();
                    linkedHashSet.add(iCartService);
                    z2 = z2 && zBooleanValue;
                    i3 = i4;
                    i2 = 0;
                }
                in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "addressSyncDurationMs", new b(1, this, G(updateLocalCartRequestPayload), linkedHashSet));
                in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "irctcUpdateDurationMs", new c(updateLocalCartRequestPayload, this));
                return z2;
            }
        }
        return false;
    }

    public final void N(int i2, String str, boolean z) {
        if (this.B.isMultiCartEnabledForScope(str)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f51238i.edit();
        editorEdit.putBoolean("isPlanAdded", z);
        editorEdit.putInt("planID", i2);
        editorEdit.apply();
    }

    public final void O(UpdateLocalCartRequestPayload updateLocalCartRequestPayload, boolean z) {
        List list = updateLocalCartRequestPayload.b.s;
        if (list == null) {
            return;
        }
        String strA = in.swiggy.android.swiggylynx.utils.d.a(updateLocalCartRequestPayload.f65124a.f65044d);
        if (strA == null) {
            strA = this.D;
        }
        boolean zIsEmpty = list.isEmpty();
        ICartServiceProvider iCartServiceProvider = this.B;
        if (zIsEmpty) {
            if (z) {
                iCartServiceProvider.retainSubscriptionPlanId(strA, 0);
                N(0, strA, false);
                return;
            }
            return;
        }
        GsonBuilder gsonBuilder = new GsonBuilder();
        in.swiggy.android.commons.shared.a aVar = new in.swiggy.android.commons.shared.a();
        Class cls = Boolean.TYPE;
        gsonBuilder.registerTypeAdapter(cls, aVar);
        gsonBuilder.registerTypeAdapter(cls, aVar);
        gsonBuilder.serializeNulls().setLenient();
        Gson gsonCreate = gsonBuilder.create();
        String string = ((l) list.get(0)).toString();
        Long planId = ((x0) (gsonCreate == null ? gsonCreate.fromJson(string, x0.class) : GsonInstrumentation.fromJson(gsonCreate, string, x0.class))).getPlanId();
        int iLongValue = planId != null ? (int) planId.longValue() : 0;
        iCartServiceProvider.retainSubscriptionPlanId(strA, iLongValue);
        N(iLongValue, strA, iLongValue > 0);
    }

    @Override // com.swiggy.lynx.plugin.a
    public final /* bridge */ /* synthetic */ List e() {
        return e();
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void f(GetLocalCartRequestPayload getLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        List listC;
        getLocalCartRequestPayload.getClass();
        str.getClass();
        String strA = in.swiggy.android.swiggylynx.utils.d.a(getLocalCartRequestPayload.a());
        String str2 = this.D;
        if (strA == null) {
            strA = !StringsKt.T(str2) ? str2 : null;
            if (strA == null) {
                strA = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
            }
        }
        ICartServiceProvider iCartServiceProvider = this.B;
        boolean zIsMultiCartEnabledForScope = iCartServiceProvider.isMultiCartEnabledForScope(strA);
        int subscriptionPlanId = iCartServiceProvider.getSubscriptionPlanId(strA);
        if (zIsMultiCartEnabledForScope) {
            List<MroCartEntry> activeCartEntriesForScope = iCartServiceProvider.getActiveCartEntriesForScope(strA);
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = activeCartEntriesForScope.iterator();
            while (it.hasNext()) {
                String restaurantId = ((MroCartEntry) it.next()).getContext().getRestaurantId();
                if (StringsKt.T(restaurantId)) {
                    restaurantId = null;
                }
                if (restaurantId != null) {
                    arrayList.add(restaurantId);
                }
            }
            listC = CollectionsKt.E0(CollectionsKt.H0(arrayList));
        } else {
            String str3 = this.C;
            if (str3 == null) {
                str3 = "";
            }
            listC = z.c(str3);
        }
        if (zIsMultiCartEnabledForScope && listC.isEmpty()) {
            iCartServiceProvider.retainSubscriptionPlanId(strA, subscriptionPlanId);
        } else {
            Iterator it2 = listC.iterator();
            while (it2.hasNext()) {
                iCartServiceProvider.clearFoodCart(new CartServiceProviderContext((String) it2.next(), strA));
            }
            iCartServiceProvider.retainSubscriptionPlanId(strA, subscriptionPlanId);
        }
        String strA2 = in.swiggy.android.swiggylynx.utils.d.a(getLocalCartRequestPayload.a());
        if (strA2 != null) {
            str2 = strA2;
        }
        in.swiggy.android.menupage.utils.cart.k kVar = (in.swiggy.android.menupage.utils.cart.k) this.z;
        if (kVar.a(str2)) {
            kVar.h(str2);
            kVar.k(str2);
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void j(OpenSuperV2RequestPayload openSuperV2RequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        openSuperV2RequestPayload.getClass();
        str.getClass();
        this.I = swiggyLynxWebView;
        this.K = str;
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f51236g).f85010f.getValue()).f84864a;
        String strValueOf = String.valueOf(eVar.f85061a);
        String strValueOf2 = String.valueOf(eVar.b);
        this.f51237h.a(this.b, openSuperV2RequestPayload.f65096a + SuperV2LinkProcessor.LAT + strValueOf + SuperV2LinkProcessor.LNG + strValueOf2 + "&internal=true");
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void k(ManageSwipeGestureRequestPayload manageSwipeGestureRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        manageSwipeGestureRequestPayload.getClass();
        str.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, "Functionality not available on devices lower than Android 10", aVar, aVar.serializer());
        } else {
            this.r.invoke(manageSwipeGestureRequestPayload);
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar2, aVar2.serializer());
        }
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void l(OpenSuperV2RequestPayload openSuperV2RequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        openSuperV2RequestPayload.getClass();
        str.getClass();
        this.I = swiggyLynxWebView;
        this.K = str;
        this.f51237h.a(this.b, androidx.camera.camera2.internal.l.o(openSuperV2RequestPayload.f65096a, "&fromCart=true"));
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void m(UpdateGiftingCartRequestPayload updateGiftingCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        updateGiftingCartRequestPayload.getClass();
        str.getClass();
        try {
            UpdateGiftingCartItem updateGiftingCartItem = updateGiftingCartRequestPayload.b;
            if (updateGiftingCartItem != null) {
                Object obj = this.t.get();
                obj.getClass();
                ICartService iCartService = (ICartService) obj;
                Object obj2 = this.u.get();
                obj2.getClass();
                y yVar = (y) obj2;
                SharedPreferences sharedPreferences = this.f51238i;
                Object obj3 = this.v.get();
                obj3.getClass();
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.b);
                in.swiggy.koordinates.compass.core.b bVar = this.f51236g;
                Object obj4 = this.w.get();
                obj4.getClass();
                in.swiggy.android.foodcart_kit.utils.a.a(iCartService, yVar, updateGiftingCartItem, sharedPreferences, (in.swiggy.android.imCart.data.persistance.b) obj3, lifecycleScope, bVar, (in.swiggy.android.giftingCart.e) obj4);
            }
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
        } catch (Exception e2) {
            w.l("CartPlugin", e2);
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, "Bad data received for GIFTING_UPDATE_LOCAL_CART request", aVar2, aVar2.serializer());
        }
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void n(GetGiftingLocalCartRequestPayload getGiftingLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        getGiftingLocalCartRequestPayload.getClass();
        str.getClass();
        dagger.a aVar = this.t;
        boolean z = true;
        boolean z2 = ((ICartService) aVar.get()).getCart() == null || ((ICartService) aVar.get()).getCart().isEmpty();
        dagger.a aVar2 = this.u;
        in.swiggy.android.imCart.e0 cart = ((y) aVar2.get()).getCart();
        c0 c0Var = cart instanceof c0 ? (c0) cart : null;
        List list = c0Var != null ? c0Var.f52017a.b : null;
        if (list != null && !list.isEmpty()) {
            z = false;
        }
        boolean z3 = ((y) aVar2.get()).getCart() instanceof c0;
        if (z2 && (!z3 || z)) {
            com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar3, aVar3.serializer());
            return;
        }
        Object obj = aVar.get();
        obj.getClass();
        Object obj2 = aVar2.get();
        obj2.getClass();
        Object obj3 = this.w.get();
        obj3.getClass();
        swiggyLynxWebView.b(str, 0, null, this.o.c((ICartService) obj, (y) obj2, (in.swiggy.android.giftingCart.e) obj3), in.swiggy.android.swiggylynx.plugin.gifting.b.f65364a);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void o(ExitFlowPayload exitFlowPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        exitFlowPayload.getClass();
        str.getClass();
        Function1 function1 = this.F;
        if (function1 != null) {
            function1.invoke(exitFlowPayload.f65028a);
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void onActivityResult(int i2, int i3, Intent intent) {
        SwiggyLynxWebView swiggyLynxWebView;
        SwiggyLynxWebView swiggyLynxWebView2;
        SwiggyLynxWebView swiggyLynxWebView3;
        if (i3 == -1 && i2 == 297 && intent != null) {
            String stringExtra = intent.getStringExtra("superV2SelectedPlanId");
            if (stringExtra != null && StringsKt.u0(stringExtra).toString().length() > 0) {
                OpenSuperV2ResponsePayload openSuperV2ResponsePayload = new OpenSuperV2ResponsePayload(stringExtra);
                int i4 = Integer.parseInt(stringExtra);
                ICartServiceProvider iCartServiceProvider = this.B;
                String str = this.D;
                iCartServiceProvider.retainSubscriptionPlanId(str, i4);
                N(i4, str, true);
                String str2 = this.K;
                if (str2 != null && (swiggyLynxWebView3 = this.I) != null) {
                    swiggyLynxWebView3.b(str2, 0, null, openSuperV2ResponsePayload, OpenSuperV2ResponsePayload.INSTANCE.serializer());
                }
            }
        } else if (i3 == -1 && i2 == 146 && intent != null) {
            in.swiggy.android.commons.utils.gson.c cVarT = m.t();
            Bundle extras = intent.getExtras();
            Address address = (Address) cVarT.a(extras != null ? extras.getString("addressJson") : null, Address.class);
            String id = address != null ? address.getId() : null;
            if (id == null) {
                id = "";
            }
            AddNewAddressResponsePayload addNewAddressResponsePayload = new AddNewAddressResponsePayload(id, null);
            String str3 = this.K;
            if (str3 != null && (swiggyLynxWebView2 = this.I) != null) {
                swiggyLynxWebView2.b(str3, 0, null, addNewAddressResponsePayload, AddNewAddressResponsePayload.INSTANCE.serializer());
            }
        } else if (i2 == 341) {
            this.q.invoke(a0.e("retainedCartOrderId"));
            this.f51239j.invoke();
        } else {
            String str4 = this.K;
            if (str4 != null && (swiggyLynxWebView = this.I) != null) {
                swiggyLynxWebView.b(str4, 0, null, null, j.x(com.swiggy.lynx.model.response.a.INSTANCE.serializer()));
            }
        }
        this.K = null;
        this.I = null;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void p(GetGiftingLocalCartRequestPayload getGiftingLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        dagger.a aVar = this.t;
        getGiftingLocalCartRequestPayload.getClass();
        str.getClass();
        try {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((ICartService) aVar.get()).getCart();
            cart.getClass();
            int i2 = ((in.swiggy.android.repositories.cart.impl.c) cart).f62754a.t;
            ((ICartService) aVar.get()).wipe();
            ((ICartService) aVar.get()).getCart().q(i2);
            n.w(LifecycleOwnerKt.getLifecycleScope(this.b), null, null, new CartPlugin$clearLocalGiftingCart$1(this, swiggyLynxWebView, str, null), 3);
        } catch (Exception e2) {
            w.l("CartPlugin", e2);
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, "Failed to clear gifting local cart", aVar2, aVar2.serializer());
        }
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void r(ChangeWebViewHeightPayload changeWebViewHeightPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        changeWebViewHeightPayload.getClass();
        str.getClass();
        kotlin.jvm.functions.c cVar = this.s;
        if (cVar != null) {
            cVar.invoke(Integer.valueOf(changeWebViewHeightPayload.f65016a), changeWebViewHeightPayload.b, new a(0, swiggyLynxWebView, str));
        } else {
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void s(UpdateLocalCartRequestPayload updateLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) throws Throwable {
        in.swiggy.android.repositories.cart.interfaces.c cVar;
        Outcome outcome;
        int i2;
        in.swiggy.android.analytics.newrelic.b bVar = this.f51240k;
        AppCompatActivity appCompatActivity = this.b;
        in.swiggy.android.repositories.cart.interfaces.c cVar2 = this.y;
        in.swiggy.android.repositories.cart.interfaces.f fVar = this.z;
        updateLocalCartRequestPayload.getClass();
        str.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        TenantParams tenantParams = updateLocalCartRequestPayload.f65124a;
        CartUpdateParams cartUpdateParams = updateLocalCartRequestPayload.b;
        String strA = in.swiggy.android.swiggylynx.utils.d.a(tenantParams.f65044d);
        if (strA == null) {
            strA = this.D;
        }
        String strA2 = in.swiggy.android.swiggylynx.utils.d.a(tenantParams.f65044d);
        boolean zIsMultiCartEnabledForScope = strA2 == null ? false : this.B.isMultiCartEnabledForScope(strA2);
        k.Companion.getClass();
        k kVar = zIsMultiCartEnabledForScope ? new k(jElapsedRealtime) : null;
        if (kVar != null) {
            Iterable iterable = cartUpdateParams.f65114j;
            if (iterable == null) {
                iterable = EmptyList.f87280a;
            }
            Iterable iterable2 = iterable;
            if ((iterable2 instanceof Collection) && ((Collection) iterable2).isEmpty()) {
                i2 = 0;
            } else {
                Iterator it = iterable2.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    String str2 = ((CartUpdateParams) it.next()).f65106a;
                    if (str2 != null && !StringsKt.T(str2) && (i2 = i2 + 1) < 0) {
                        a0.o();
                        throw null;
                    }
                }
            }
            cVar = null;
            kVar.f65085d = i2;
        } else {
            cVar = null;
        }
        Outcome outcome2 = Outcome.EXCEPTION;
        try {
            try {
                I("update_local_cart_expected_fields_missing", str, in.swiggy.android.widget.instamart.grid.di.a.t(updateLocalCartRequestPayload, zIsMultiCartEnabledForScope));
                for (in.swiggy.android.swiggylynx.plugin.cart.a aVar : in.swiggy.android.widget.instamart.grid.di.a.h(cartUpdateParams)) {
                    H(str, "update_local_cart_item_base_price_zero: ".concat(in.swiggy.android.instamart_widgets.di.b.P(aVar.f64998a, aVar.b, aVar.f64999c, aVar.f65000d)));
                }
                if (((in.swiggy.android.menupage.utils.cart.k) fVar).a(strA)) {
                    cVar2 = fVar;
                } else if (!cVar2.a(strA)) {
                    cVar2 = cVar;
                }
                in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "prefetchSnapshotDurationMs", new v(cVar2, updateLocalCartRequestPayload, this, str, strA, 10));
                in.swiggy.android.swiggylynx.plugin.cart.l lVar = (in.swiggy.android.swiggylynx.plugin.cart.l) in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "portalCountSnapshotDurationMs", new e(updateLocalCartRequestPayload, 0));
                boolean z = zIsMultiCartEnabledForScope;
                k kVar2 = kVar;
                try {
                    if (((Boolean) in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "mroApplyDurationMs", new in.swiggy.android.compose.search.screen.o(this, updateLocalCartRequestPayload, str, z, kVar2, 1))).booleanValue()) {
                        String strA3 = in.swiggy.android.swiggylynx.utils.d.a(tenantParams.f65044d);
                        in.swiggy.android.swiggylynx.plugin.cart.l lVar2 = (in.swiggy.android.swiggylynx.plugin.cart.l) in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "nativeCountSnapshotDurationMs", new in.swiggy.android.compose.search.screen.o(this, strA3 == null ? strA : strA3, z, updateLocalCartRequestPayload, lVar, 2));
                        outcome = Outcome.SUCCESS;
                        String str3 = (lVar2.f65086a == lVar2.f65087c && lVar2.b == lVar2.f65088d) ? false : true ? "update_local_cart_count_mismatch" + ComposeSessionReplayConstants.Formats.COLON_SPACE + ("Count mismatch cartId=" + in.swiggy.android.instamart_widgets.di.a.z(updateLocalCartRequestPayload) + " rxIds=" + in.swiggy.android.instamart_widgets.di.a.C(updateLocalCartRequestPayload)) : cVar;
                        com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.b(str, 0, str3, aVar2, aVar2.serializer());
                    } else {
                        outcome = Outcome.FAILURE;
                        String str4 = "update_local_cart_failure" + ComposeSessionReplayConstants.Formats.COLON_SPACE + ("Bad data. cartId=" + in.swiggy.android.instamart_widgets.di.a.z(updateLocalCartRequestPayload) + " rxIds=" + in.swiggy.android.instamart_widgets.di.a.C(updateLocalCartRequestPayload));
                        com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.a(str, 1, str4, aVar3, aVar3.serializer());
                    }
                    try {
                        kotlin.k kVar3 = Result.b;
                        if (kVar != null) {
                            Context applicationContext = appCompatActivity.getApplicationContext();
                            applicationContext.getClass();
                            kVar.a(applicationContext, bVar, outcome.getValue());
                        }
                    } catch (Throwable th) {
                        kotlin.k kVar4 = Result.b;
                        new Result.Failure(th);
                    }
                } catch (Exception e2) {
                    e = e2;
                    Outcome outcome3 = Outcome.EXCEPTION;
                    w.l("CartPlugin", e);
                    throw e;
                } catch (Throwable th2) {
                    th = th2;
                    kVar = kVar2;
                    Throwable th3 = th;
                    try {
                        kotlin.k kVar5 = Result.b;
                        if (kVar == null) {
                            throw th3;
                        }
                        Context applicationContext2 = appCompatActivity.getApplicationContext();
                        applicationContext2.getClass();
                        kVar.a(applicationContext2, bVar, outcome2.getValue());
                        throw th3;
                    } catch (Throwable th4) {
                        kotlin.k kVar6 = Result.b;
                        new Result.Failure(th4);
                        throw th3;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void u(WebViewLoadedPayload webViewLoadedPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        webViewLoadedPayload.getClass();
        str.getClass();
        Function1 function1 = this.E;
        if (function1 != null) {
            function1.invoke(webViewLoadedPayload.f65129a);
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void x(AddNewAddressRequestPayload addNewAddressRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        addNewAddressRequestPayload.getClass();
        str.getClass();
        this.I = swiggyLynxWebView;
        this.K = str;
        com.moengage.core.internal.repository.e.g(this.n, this.f51232c);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void z(GetLocalCartRequestPayload getLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        List<d1> list;
        getLocalCartRequestPayload.getClass();
        str.getClass();
        String strA = getLocalCartRequestPayload.a();
        String strA2 = in.swiggy.android.swiggylynx.utils.d.a(strA);
        String str2 = this.D;
        if (strA2 == null) {
            strA2 = str2;
        }
        in.swiggy.android.dependencyconfig.g gVar = this.o;
        boolean zM = gVar.m(strA);
        I("get_local_cart_expected_fields_missing", str, in.swiggy.android.widget.instamart.grid.di.a.s(getLocalCartRequestPayload, zM));
        this.f51233d.a();
        r rVar = this.H;
        in.swiggy.android.repositories.cart.interfaces.f fVar = this.z;
        in.swiggy.android.repositories.cart.interfaces.c cVar = this.y;
        SharedPreferences sharedPreferences = this.f51238i;
        AppCompatActivity appCompatActivity = this.b;
        IFeatureFlags iFeatureFlags = this.G;
        if (zM) {
            in.swiggy.android.tejas.oldapi.models.cart.b0 b0VarH = gVar.h(strA);
            if (b0VarH != null) {
                List childCarts = b0VarH.getChildCarts();
                if (childCarts == null) {
                    childCarts = EmptyList.f87280a;
                }
                if (!childCarts.isEmpty()) {
                    String json = GsonInstrumentation.toJson(new Gson(), in.swiggy.android.tejas.oldapi.models.cart.b0.a(b0VarH, o.F(iFeatureFlags) ? new a1(h.o(appCompatActivity.getPackageManager()), CredEligibilityCache.INSTANCE.isEligible(sharedPreferences)) : null));
                    r rVar2 = in.swiggy.android.swiggylynx.utils.b.f66056a;
                    json.getClass();
                    try {
                        swiggyLynxWebView.b(str, 0, null, kotlinx.serialization.json.m.j(rVar.e(in.swiggy.android.swiggylynx.utils.b.a(json, cVar, fVar, strA2))), kotlinx.serialization.json.z.Companion.serializer());
                        return;
                    } catch (Exception e2) {
                        w.l("CartPlugin", e2);
                        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.b(str, 0, "get_local_cart_parse_failure: Parse failure", aVar, aVar.serializer());
                        return;
                    }
                }
            }
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, "get_local_cart_failure: Empty response", aVar2, aVar2.serializer());
            return;
        }
        String str3 = this.C;
        in.swiggy.android.tejas.oldapi.models.cart.d dVarG = gVar.g(strA, str3, str2);
        List<in.swiggy.android.tejas.commons.oldapi.models.cart.a> list2 = dVarG.mCartItems;
        if ((list2 == null || !(!list2.isEmpty())) && ((list = dVarG.subscriptionCartItems) == null || !(!list.isEmpty()))) {
            com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, "get_local_cart_failure: Empty response", aVar3, aVar3.serializer());
            return;
        }
        gVar.l(dVarG, strA, str3, str2);
        dVarG.flowContext = this.x;
        dVarG.savedPaymentInstruments = o.F(iFeatureFlags) ? new a1(h.o(appCompatActivity.getPackageManager()), CredEligibilityCache.INSTANCE.isEligible(sharedPreferences)) : null;
        kotlinx.serialization.json.a aVar4 = kotlinx.serialization.json.b.f88604d;
        KSerializer kSerializer = in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.serializers.a.f65126a;
        String strD = aVar4.d(kSerializer, dVarG);
        String strA3 = in.swiggy.android.swiggylynx.utils.b.a(strD, cVar, fVar, strA2);
        if (strA3.equals(strD)) {
            swiggyLynxWebView.b(str, 0, null, dVarG, kSerializer);
            return;
        }
        try {
            swiggyLynxWebView.b(str, 0, null, kotlinx.serialization.json.m.j(rVar.e(strA3)), kotlinx.serialization.json.z.Companion.serializer());
        } catch (Exception e3) {
            w.l("CartPlugin", e3);
            swiggyLynxWebView.b(str, 0, "get_local_cart_parse_failure: Parse failure", dVarG, in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.serializers.a.f65126a);
        }
    }
}
