package in.swiggy.android.swiggylynx.plugin.cart;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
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
import in.swiggy.android.moviebeam.context.MovieBeamLoginContextManager$State;
import in.swiggy.android.referral.y;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderModelsKt;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.repositories.cart.services.MroParentCartMetadata;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.address.add.AddNewAddressResponsePayload;
import in.swiggy.android.swiggylynx.plugin.cart.changeWebViewHeight.ChangeWebViewHeightPayload;
import in.swiggy.android.swiggylynx.plugin.cart.exitflow.ExitFlowPayload;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.request.GetLocalCartRequestPayload;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.request.TenantParams;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.CartAddon;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.CartItem;
import in.swiggy.android.swiggylynx.plugin.cart.getcart.response.GroupVariation2;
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
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Addon;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variants;
import in.swiggy.android.tejas.commons.oldapi.models.menu.VariantsV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variation;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.address.model.AddressSortingWeight;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.oldapi.models.cart.a1;
import in.swiggy.android.tejas.oldapi.models.cart.d1;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.android.tejas.oldapi.models.cart.v0;
import in.swiggy.android.tejas.oldapi.models.cart.x0;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.n;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements g {

    @NotNull
    public static final d Companion = new d();
    public final ICartServiceProvider A;
    public final String B;
    public final String C;
    public final Function1 D;
    public final Function1 E;
    public final r F;
    public SwiggyLynxWebView G;
    public SwiggyLynxWebView H;
    public String I;
    public final LinkedHashMap J;
    public String K;
    public in.swiggy.android.repositories.cart.impl.a L;
    public final AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.base.services.uicomponent.a f65017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ICartOperationsService f65018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f65019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f65020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SharedPreferences f65021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f65022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f65023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f65024j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f65025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.foodcart.plugins.g f65026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.dependencyconfig.g f65027m;
    public final in.swiggy.android.tejas.feature.irctc.a n;
    public final Function1 o;
    public final Function1 p;
    public final kotlin.jvm.functions.c q;
    public final IFeatureFlags r;
    public final dagger.a s;
    public final dagger.a t;
    public final dagger.a u;
    public final dagger.a v;
    public final FlowContext w;
    public final in.swiggy.android.repositories.cart.interfaces.c x;
    public final in.swiggy.android.repositories.cart.interfaces.f y;
    public final IFoodCartMetadataService z;

    public e(AppCompatActivity appCompatActivity, in.swiggy.android.base.services.uicomponent.a aVar, ICartOperationsService iCartOperationsService, in.swiggy.android.repositories.interfaces.a aVar2, in.swiggy.koordinates.compass.core.b bVar, SharedPreferences sharedPreferences, Function0 function0, in.swiggy.android.analytics.newrelic.b bVar2, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.repositories.interfaces.b bVar3, String str, String str2, in.swiggy.android.foodcart.plugins.g gVar, in.swiggy.android.dependencyconfig.g gVar2, in.swiggy.android.tejas.feature.irctc.a aVar4, Function1 function1, Function1 function2, in.swiggy.android.dogallery.ui.gallery.tab.a aVar5, IFeatureFlags iFeatureFlags, dagger.a aVar6, dagger.a aVar7, dagger.a aVar8, dagger.a aVar9, FlowContext flowContext, in.swiggy.android.repositories.cart.interfaces.c cVar, in.swiggy.android.repositories.cart.interfaces.f fVar, IFoodCartMetadataService iFoodCartMetadataService, ICartServiceProvider iCartServiceProvider, String str3, String str4, in.swiggy.android.foodcart.fragments.b bVar4, in.swiggy.android.foodcart.fragments.b bVar5) {
        gVar.getClass();
        this.b = appCompatActivity;
        this.f65017c = aVar;
        this.f65018d = iCartOperationsService;
        this.f65019e = aVar2;
        this.f65020f = bVar;
        this.f65021g = sharedPreferences;
        this.f65022h = function0;
        this.f65023i = bVar2;
        this.f65024j = aVar3;
        this.f65025k = str;
        this.f65026l = gVar;
        this.f65027m = gVar2;
        this.n = aVar4;
        this.o = function1;
        this.p = function2;
        this.q = aVar5;
        this.r = iFeatureFlags;
        this.s = aVar6;
        this.t = aVar7;
        this.u = aVar8;
        this.v = aVar9;
        this.w = flowContext;
        this.x = cVar;
        this.y = fVar;
        this.z = iFoodCartMetadataService;
        this.A = iCartServiceProvider;
        this.B = str3;
        this.C = str4;
        this.D = bVar4;
        this.E = bVar5;
        this.F = s.a(new in.swiggy.android.referral.c(28));
        this.J = new LinkedHashMap();
        this.K = "";
    }

    public static void K(MenuItemInCart menuItemInCart) {
        Map<String, Variation> map = menuItemInCart.mVariants;
        if (map != null) {
            map.clear();
        }
        HashMap<String, List<Addon>> map2 = menuItemInCart.mAddons;
        if (map2 != null) {
            map2.clear();
        }
        if (menuItemInCart.m() != null && menuItemInCart.m().mVariantsV2 != null && menuItemInCart.m().mVariantsV2.mVariantGroups != null) {
            List<VariantGroup> list = menuItemInCart.m().mVariantsV2.mVariantGroups;
            list.getClass();
            for (VariantGroup variantGroup : list) {
                List<Variation> list2 = variantGroup.mVariations;
                if (list2 != null) {
                    for (Variation variation : list2) {
                        if (variation != null && variation.getIsPreSelected()) {
                            menuItemInCart.mVariants.put(variantGroup.mId, variation);
                        }
                    }
                }
            }
        }
        if (menuItemInCart.m() == null || menuItemInCart.m().mAddonGroups == null) {
            return;
        }
        List<AddonGroup> list3 = menuItemInCart.m().mAddonGroups;
        list3.getClass();
        for (AddonGroup addonGroup : list3) {
            List<Addon> list4 = addonGroup.mChoices;
            if (list4 != null) {
                for (Addon addon : list4) {
                    if (addon != null && addon.isPreSelected) {
                        HashMap<String, List<Addon>> map3 = menuItemInCart.mAddons;
                        map3.getClass();
                        if (!map3.containsKey(addonGroup.mId)) {
                            menuItemInCart.mAddons.put(addonGroup.mId, new ArrayList());
                        }
                        List<Addon> list5 = menuItemInCart.mAddons.get(addonGroup.mId);
                        if (list5 != null) {
                            list5.add(addon);
                        }
                    }
                }
            }
        }
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void C(CustomizeLocalCartRequestPayload customizeLocalCartRequestPayload, final String str, final SwiggyLynxWebView swiggyLynxWebView) {
        LinkedHashMap<String, LinkedHashMap<String, MenuItemInCart>> linkedHashMap;
        LinkedHashMap linkedHashMap2 = this.J;
        customizeLocalCartRequestPayload.getClass();
        str.getClass();
        CartCustomizeParams cartCustomizeParams = customizeLocalCartRequestPayload.b;
        kotlinx.serialization.json.l lVar = cartCustomizeParams.f65098a;
        if (lVar != null) {
            try {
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
                final MenuItemInCart menuItemInCart = new MenuItemInCart();
                MenuItem menuItem = new MenuItem();
                menuItem.mId = bVar.mMenuItemId;
                menuItemInCart.v(menuItem);
                menuItemInCart.b(bVar);
                this.H = swiggyLynxWebView;
                String str2 = menuItemInCart.m().mId;
                str2.getClass();
                this.K = str2;
                Restaurant restaurant = new Restaurant();
                RestaurantDetailsParams restaurantDetailsParams = cartCustomizeParams.b;
                restaurant.mName = restaurantDetailsParams.b;
                restaurant.mId = restaurantDetailsParams.f65121a;
                restaurant.dishStyle = restaurantDetailsParams.a();
                String strA = in.swiggy.android.swiggylynx.utils.d.a(customizeLocalCartRequestPayload.f65120a.f65044d);
                if (strA == null) {
                    strA = this.C;
                }
                in.swiggy.android.repositories.cart.impl.a aVarF = F(restaurant.mId, strA);
                this.L = aVarF;
                if (aVarF == null) {
                    M(swiggyLynxWebView, str);
                    return;
                }
                in.swiggy.android.repositories.cart.data.a aVar2 = aVarF.f62754a;
                LinkedHashMap<String, MenuItemInCart> linkedHashMap3 = (aVar2 == null || (linkedHashMap = aVar2.f62738a) == null) ? null : linkedHashMap.get(menuItemInCart.m().mId);
                linkedHashMap2.clear();
                if (linkedHashMap3 != null) {
                    for (Map.Entry<String, MenuItemInCart> entry : linkedHashMap3.entrySet()) {
                        linkedHashMap2.put(entry.getKey(), Integer.valueOf(entry.getValue().p()));
                    }
                }
                boolean z = cartCustomizeParams.f65099c;
                in.swiggy.android.foodcart.plugins.g gVar = this.f65026l;
                if (!z) {
                    if (aVarF.v0(menuItemInCart) || aVarF.d0(menuItemInCart)) {
                        e0 e0Var = new e0() { // from class: in.swiggy.android.swiggylynx.plugin.cart.c
                            @Override // in.swiggy.android.commons.utils.e0
                            public final void run() {
                                e eVar = this.f65012a;
                                n.w(LifecycleOwnerKt.getLifecycleScope(eVar.b), null, null, new CartPluginV2$bottomsheetDismissed$1$1(eVar, swiggyLynxWebView, str, menuItemInCart, null), 3);
                            }
                        };
                        String str3 = restaurant.mId;
                        gVar.getClass();
                        gVar.b.n(menuItemInCart, e0Var, str3, restaurant);
                        return;
                    }
                    return;
                }
                IFeatureFlags iFeatureFlags = this.r;
                boolean z2 = false;
                ObservableBoolean observableBoolean = new ObservableBoolean(false);
                String value = iFeatureFlags.getValue("single_step_item_customization_v2");
                if (value == null) {
                    value = "true";
                }
                if (com.facebook.appevents.j.O(value, false)) {
                    String value2 = iFeatureFlags.getValue("item_customization_preselect_socialmarker");
                    if (value2 == null) {
                        value2 = "test";
                    }
                    observableBoolean.f(!value2.equals("control"));
                    z2 = observableBoolean.b;
                } else {
                    observableBoolean.f(false);
                }
                if (z2) {
                    K(menuItemInCart);
                }
                e0 e0Var2 = new e0() { // from class: in.swiggy.android.swiggylynx.plugin.cart.c
                    @Override // in.swiggy.android.commons.utils.e0
                    public final void run() {
                        e eVar = this.f65012a;
                        n.w(LifecycleOwnerKt.getLifecycleScope(eVar.b), null, null, new CartPluginV2$bottomsheetDismissed$1$1(eVar, swiggyLynxWebView, str, menuItemInCart, null), 3);
                    }
                };
                gVar.getClass();
                gVar.b.z(menuItemInCart, restaurant, e0Var2);
            } catch (Exception e2) {
                w.l("CartPluginV2", e2);
                String message = e2.getMessage();
                com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.a(str, 1, message, aVar3, aVar3.serializer());
            }
        }
    }

    public final void D(String str) {
        List listC;
        ICartServiceProvider iCartServiceProvider = this.A;
        boolean zIsMultiCartEnabledForScope = iCartServiceProvider.isMultiCartEnabledForScope(str);
        int subscriptionPlanId = iCartServiceProvider.getSubscriptionPlanId(str);
        if (zIsMultiCartEnabledForScope) {
            List<MroCartEntry> activeCartEntriesForScope = iCartServiceProvider.getActiveCartEntriesForScope(str);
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
            String str2 = this.B;
            if (str2 == null) {
                str2 = "";
            }
            listC = z.c(str2);
        }
        if (zIsMultiCartEnabledForScope && listC.isEmpty()) {
            iCartServiceProvider.retainSubscriptionPlanId(str, subscriptionPlanId);
            return;
        }
        Iterator it2 = listC.iterator();
        while (it2.hasNext()) {
            iCartServiceProvider.clearFoodCart(new CartServiceProviderContext((String) it2.next(), str));
        }
        iCartServiceProvider.retainSubscriptionPlanId(str, subscriptionPlanId);
    }

    public final void E(SwiggyLynxWebView swiggyLynxWebView, String str, MenuItemInCart menuItemInCart) {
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
        this.H = null;
        this.L = null;
    }

    public final in.swiggy.android.repositories.cart.impl.a F(String str, String str2) {
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (!StringsKt.T(string)) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.A.getCartService(new CartServiceProviderContext(string, str2)).getCart();
            if (cart instanceof in.swiggy.android.repositories.cart.impl.a) {
                return (in.swiggy.android.repositories.cart.impl.a) cart;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    public final ICartService G(UpdateLocalCartRequestPayload updateLocalCartRequestPayload) {
        String str;
        String string;
        String string2;
        String str2 = updateLocalCartRequestPayload.b.f65106a;
        String str3 = null;
        if (str2 == null || (string = StringsKt.u0(str2).toString()) == null) {
            str = this.B;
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
                str = this.B;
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
            strA = this.C;
        }
        return this.A.getCartService(new CartServiceProviderContext(string, strA));
    }

    public final Address H(UpdateLocalCartRequestPayload updateLocalCartRequestPayload) {
        Address addressN;
        CartUpdateParams cartUpdateParams = updateLocalCartRequestPayload.b;
        kotlinx.serialization.json.l lVar = cartUpdateParams.w;
        if (lVar == null) {
            String str = cartUpdateParams.f65108d;
            if (str == null || (addressN = ((in.swiggy.android.repositories.saveablecontexts.f) this.f65019e).n(str)) == null) {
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

    public final void I(String str, String str2) {
        this.f65023i.a("payment_web_native_bridge_response", p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, str), new Pair("status_code", 0), new Pair("status_message", str2)));
    }

    public final void J(String str, String str2, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        I(str2, str + ComposeSessionReplayConstants.Formats.COLON_SPACE + CollectionsKt.b0(arrayList, null, null, null, null, 63));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    /* JADX WARN: Code duplicated, block: B:13:0x001d  */
    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX WARN: Code duplicated, block: B:23:0x0040  */
    /* JADX WARN: Code duplicated, block: B:31:0x004f  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    public final void L(String str, UpdateLocalCartRequestPayload updateLocalCartRequestPayload) {
        Address addressH;
        String str2;
        String strValueOf;
        String strValueOf2;
        ArrayList arrayList;
        in.swiggy.android.tejas.oldapi.models.cart.detip.a aVar;
        in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar;
        CartUpdateParams cartUpdateParams = updateLocalCartRequestPayload.b;
        String id = cartUpdateParams.f65108d;
        if (id == null) {
            addressH = H(updateLocalCartRequestPayload);
            if (addressH != null) {
                id = addressH.getId();
                str2 = id;
            } else {
                str2 = null;
            }
        } else {
            if (StringsKt.T(id)) {
                id = null;
            }
            if (id == null) {
                addressH = H(updateLocalCartRequestPayload);
                if (addressH != null) {
                    id = addressH.getId();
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
                arrayList2.add(new in.swiggy.android.tejas.oldapi.models.cart.i(cartUpdateCouponRequestParams.f65105a, cartUpdateCouponRequestParams.b));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        Map map = o.F(this.r) ? cartUpdateParams.J : null;
        Boolean bool = cartUpdateParams.F;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        kotlinx.serialization.json.l lVar = cartUpdateParams.p;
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
        this.z.retainParentCartMetadata(str, new MroParentCartMetadata(str2, str7, str3, strValueOf2, list, str4, arrayList, map, zBooleanValue, bVar, list4, cVar, numValueOf, str5, str6, bool2 != null ? bool2.booleanValue() : false, in.swiggy.android.menu.header.s.M(cartUpdateParams.L)));
    }

    public final void M(SwiggyLynxWebView swiggyLynxWebView, String str) {
        com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, null, com.facebook.appevents.j.x(com.swiggy.lynx.model.response.a.INSTANCE.serializer()), 6);
        this.H = null;
        this.L = null;
        this.J.clear();
    }

    /* JADX WARN: Code duplicated, block: B:327:0x0850  */
    /* JADX WARN: Code duplicated, block: B:330:0x0863  */
    /* JADX WARN: Code duplicated, block: B:338:0x0880  */
    /* JADX WARN: Code duplicated, block: B:340:0x0888  */
    /* JADX WARN: Code duplicated, block: B:341:0x088d  */
    /* JADX WARN: Code duplicated, block: B:375:0x0875 A[SYNTHETIC] */
    public final void N(UpdateLocalCartRequestPayload updateLocalCartRequestPayload, String str, ICartService iCartService) {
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
        LinkedHashMap linkedHashMap;
        MenuItem menuItem;
        LinkedHashMap linkedHashMap2;
        Class cls;
        LinkedHashMap linkedHashMap3;
        LinkedHashMap linkedHashMap4;
        LinkedHashMap linkedHashMap5;
        ComboItemInCart comboItemInCart;
        LinkedHashMap linkedHashMap6;
        MenuComboItem item;
        ComboItemInCart comboItemInCart2;
        MenuComboItem item2;
        MenuItem menuItem2;
        List<in.swiggy.android.tejas.commons.oldapi.models.menu.b> list;
        updateLocalCartRequestPayload.getClass();
        str.getClass();
        ICartService iCartServiceG = iCartService == null ? G(updateLocalCartRequestPayload) : iCartService;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = iCartServiceG.getCart();
        cart2.getClass();
        in.swiggy.android.repositories.cart.impl.a aVar = (in.swiggy.android.repositories.cart.impl.a) cart2;
        m0 m0Var = aVar.f62754a.p;
        boolean z = m0Var != null && m0Var.isPocketHeroRestaurant;
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        in.swiggy.android.repositories.cart.data.a aVar2 = aVar.f62754a;
        String str2 = aVar2.H;
        String str3 = aVar2.J;
        LinkedHashMap<String, LinkedHashMap<String, MenuItemInCart>> linkedHashMap9 = aVar2.f62738a;
        linkedHashMap9.getClass();
        Iterator<Map.Entry<String, LinkedHashMap<String, MenuItemInCart>>> it2 = linkedHashMap9.entrySet().iterator();
        while (it2.hasNext()) {
            LinkedHashMap<String, MenuItemInCart> value = it2.next().getValue();
            value.getClass();
            for (Map.Entry<String, MenuItemInCart> entry : value.entrySet()) {
                linkedHashMap7.put(entry.getKey(), entry.getValue());
            }
        }
        in.swiggy.android.widget.griddishfirst.view.di.a.Q(linkedHashMap8, linkedHashMap7, aVar);
        m0 m0Var2 = aVar.f62754a.p;
        long j2 = m0Var2 != null ? m0Var2.occasionDate : 0L;
        iCartServiceG.wipe();
        in.swiggy.android.repositories.cart.data.a aVar3 = aVar.f62754a;
        CartUpdateParams cartUpdateParams = updateLocalCartRequestPayload.b;
        Long l2 = cartUpdateParams.f65115k;
        aVar3.U = l2 != null ? l2.longValue() : System.currentTimeMillis();
        in.swiggy.android.repositories.cart.data.a aVar4 = aVar.f62754a;
        aVar4.H = str2;
        aVar4.J = str3;
        Address addressH = H(updateLocalCartRequestPayload);
        in.swiggy.android.repositories.cart.data.a aVar5 = aVar.f62754a;
        aVar5.o = addressH;
        int i2 = cartUpdateParams.f65109e;
        String str4 = cartUpdateParams.x;
        String str5 = cartUpdateParams.q;
        Map<String, String> map = cartUpdateParams.J;
        in.swiggy.android.tejas.feature.irctc.b bVar = cartUpdateParams.D;
        aVar5.f62749m = i2 == 1;
        aVar.f62755c = cartUpdateParams.n;
        aVar.f62756d = cartUpdateParams.o;
        aVar5.v = cartUpdateParams.getBatchOptIn();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        kotlinx.serialization.json.l lVar = cartUpdateParams.p;
        Class cls2 = Boolean.TYPE;
        if (lVar != null) {
            String strValueOf = String.valueOf(lVar);
            GsonBuilder gsonBuilder = new GsonBuilder();
            in.swiggy.android.commons.shared.a aVar6 = new in.swiggy.android.commons.shared.a();
            gsonBuilder.registerTypeAdapter(cls2, aVar6);
            gsonBuilder.registerTypeAdapter(cls2, aVar6);
            gsonBuilder.serializeNulls().setLenient();
            Gson gsonCreate = gsonBuilder.create();
            in.swiggy.android.tejas.oldapi.models.cart.detip.a aVar7 = (in.swiggy.android.tejas.oldapi.models.cart.detip.a) (gsonCreate == null ? gsonCreate.fromJson(strValueOf, in.swiggy.android.tejas.oldapi.models.cart.detip.a.class) : GsonInstrumentation.fromJson(gsonCreate, strValueOf, in.swiggy.android.tejas.oldapi.models.cart.detip.a.class));
            in.swiggy.android.tejas.oldapi.models.cart.detip.b bVar2 = new in.swiggy.android.tejas.oldapi.models.cart.detip.b();
            bVar2.c(aVar7 != null ? aVar7.getAmount() : 0.0d);
            bVar2.d(aVar7 != null ? aVar7.getOptIn() : false);
            aVar.f62754a.x = bVar2;
        } else {
            str4 = str4;
            str5 = str5;
        }
        LinkedHashMap linkedHashMap10 = new LinkedHashMap();
        List<CartItem> list2 = cartUpdateParams.f65116l;
        String str6 = "";
        if (list2 != null) {
            for (CartItem cartItem : list2) {
                cartItem.getClass();
                in.swiggy.android.repositories.cart.impl.a aVar8 = aVar;
                String str7 = cartItem.f65052e;
                list2 = list2;
                str6 = str6;
                double d2 = cartItem.f65056i;
                map = map;
                bVar = bVar;
                double d3 = cartItem.f65055h;
                double d4 = cartItem.f65058k;
                str4 = str4;
                LinkedHashMap linkedHashMap11 = linkedHashMap8;
                double d5 = cartItem.f65057j;
                cartUpdateParams = cartUpdateParams;
                Integer num = cartItem.f65049a;
                Long l3 = cartItem.b;
                if (Intrinsics.e(str7, in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TAG)) {
                    linkedHashMap = linkedHashMap10;
                    if (Intrinsics.e(cartItem.f65053f, in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TYPE_OPTIN)) {
                        arrayList2.add(in.swiggy.android.widget.griddishfirst.view.di.a.o(cartItem, linkedHashMap7, new in.swiggy.android.commons.utils.gson.b(1)));
                    }
                    aVar = aVar8;
                    linkedHashMap8 = linkedHashMap11;
                    str4 = str4;
                    linkedHashMap10 = linkedHashMap;
                } else {
                    linkedHashMap = linkedHashMap10;
                }
                if (!Intrinsics.e(str7, in.swiggy.android.tejas.commons.oldapi.utils.a.FREEBIE_TAG)) {
                    if (x.q(str7, in.swiggy.android.tejas.commons.oldapi.utils.a.MAGIC_ITEMS_TAG, true)) {
                        arrayList3.add(in.swiggy.android.widget.griddishfirst.view.di.a.o(cartItem, linkedHashMap7, new in.swiggy.android.commons.utils.gson.b(1)));
                    } else {
                        MenuItemInCart menuItemInCart = new MenuItemInCart();
                        MenuItem menuItem3 = new MenuItem();
                        ArrayList arrayList4 = new ArrayList();
                        menuItem3.mName = cartItem.q;
                        ArrayList arrayList5 = arrayList2;
                        ArrayList arrayList6 = arrayList3;
                        String strA = in.swiggy.android.tejas.commons.oldapi.utils.b.a(cartItem.a(menuItem3.mAddonGroups), String.valueOf(l3), cartItem.e(null, null));
                        if (linkedHashMap7.containsKey(strA)) {
                            MenuItemInCart menuItemInCart2 = (MenuItemInCart) linkedHashMap7.get(strA);
                            if (menuItemInCart2 == null || (menuItem2 = menuItemInCart2.m()) == null) {
                                menuItem2 = new MenuItem();
                            }
                            menuItem = menuItem2;
                            MenuItemInCart menuItemInCart3 = (MenuItemInCart) linkedHashMap7.get(strA);
                            if (menuItemInCart3 != null && (list = menuItemInCart3.comboInfoContainer) != null) {
                                arrayList4.addAll(list);
                            }
                        } else {
                            menuItem = menuItem3;
                        }
                        List list3 = cartItem.f65059l;
                        if (list3 != null) {
                            ArrayList arrayList7 = new ArrayList();
                            Iterator it3 = list3.iterator();
                            while (it3.hasNext()) {
                                kotlinx.serialization.json.l lVar2 = (kotlinx.serialization.json.l) it3.next();
                                LinkedHashMap linkedHashMap12 = linkedHashMap7;
                                GsonBuilder gsonBuilder2 = new GsonBuilder();
                                Iterator it4 = it3;
                                in.swiggy.android.commons.shared.a aVar9 = new in.swiggy.android.commons.shared.a();
                                gsonBuilder2.registerTypeAdapter(cls2, aVar9);
                                gsonBuilder2.registerTypeAdapter(cls2, aVar9);
                                gsonBuilder2.serializeNulls().setLenient();
                                Gson gsonCreate2 = gsonBuilder2.create();
                                String string2 = lVar2.toString();
                                arrayList7.add((AddonGroup) (gsonCreate2 == null ? gsonCreate2.fromJson(string2, AddonGroup.class) : GsonInstrumentation.fromJson(gsonCreate2, string2, AddonGroup.class)));
                                linkedHashMap7 = linkedHashMap12;
                                it3 = it4;
                            }
                            linkedHashMap2 = linkedHashMap7;
                            menuItem.mAddonGroups = arrayList7;
                        } else {
                            linkedHashMap2 = linkedHashMap7;
                        }
                        kotlinx.serialization.json.l lVar3 = cartItem.f65060m;
                        if (lVar3 != null) {
                            String strValueOf2 = String.valueOf(lVar3);
                            if (com.facebook.appevents.j.C(Boolean.valueOf(strValueOf2.length() == 0))) {
                                GsonBuilder gsonBuilder3 = new GsonBuilder();
                                in.swiggy.android.commons.shared.a aVar10 = new in.swiggy.android.commons.shared.a();
                                gsonBuilder3.registerTypeAdapter(cls2, aVar10);
                                gsonBuilder3.registerTypeAdapter(cls2, aVar10);
                                gsonBuilder3.serializeNulls().setLenient();
                                Gson gsonCreate3 = gsonBuilder3.create();
                                menuItem.mVariants = (Variants) (gsonCreate3 == null ? gsonCreate3.fromJson(strValueOf2, Variants.class) : GsonInstrumentation.fromJson(gsonCreate3, strValueOf2, Variants.class));
                            }
                        }
                        kotlinx.serialization.json.l lVar4 = cartItem.n;
                        if (lVar4 != null) {
                            String strValueOf3 = String.valueOf(lVar4);
                            if (com.facebook.appevents.j.C(Boolean.valueOf(strValueOf3.length() == 0))) {
                                GsonBuilder gsonBuilder4 = new GsonBuilder();
                                in.swiggy.android.commons.shared.a aVar11 = new in.swiggy.android.commons.shared.a();
                                gsonBuilder4.registerTypeAdapter(cls2, aVar11);
                                gsonBuilder4.registerTypeAdapter(cls2, aVar11);
                                gsonBuilder4.serializeNulls().setLenient();
                                Gson gsonCreate4 = gsonBuilder4.create();
                                menuItem.mVariantsV2 = (VariantsV2) (gsonCreate4 == null ? gsonCreate4.fromJson(strValueOf3, VariantsV2.class) : GsonInstrumentation.fromJson(gsonCreate4, strValueOf3, VariantsV2.class));
                            }
                        }
                        menuItem.offerIds = cartItem.s;
                        String str8 = cartItem.r;
                        if (str8 == null) {
                            str8 = str6;
                        }
                        menuItem.cartContext = str8;
                        menuItem.mId = String.valueOf(l3);
                        menuItem.mRewardType = str7;
                        menuItem.isStrikeThrough = Boolean.valueOf(cartItem.o);
                        menuItem.mImagePath = cartItem.u;
                        menuItem.itemCartCategoryType = cartItem.getCartCategoryType();
                        menuItem.nudgeType = cartItem.getItemNudgeType();
                        menuItem.mMaxFreeAddons = cartItem.getMMaxFreeAddons();
                        menuItem.defaultVariantCombinationFinalPrice = Double.valueOf(cartItem.p);
                        menuItem.itemOfferCartMeta = cartItem.t;
                        menuItemInCart.A(d5);
                        menuItemInCart.B(d4);
                        int i3 = (d3 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (d3 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                        if (i3 > 0) {
                            menuItem.D(d3);
                        }
                        menuItemInCart.v(menuItem);
                        menuItemInCart.u(d2);
                        int iIntValue = num != null ? num.intValue() : 0;
                        if (arrayList4.isEmpty() || iIntValue <= 0) {
                            cls = cls2;
                            linkedHashMap3 = linkedHashMap11;
                            linkedHashMap4 = linkedHashMap;
                            if (num != null) {
                                int iIntValue2 = num.intValue();
                                MenuItem menuItemM = menuItemInCart.m();
                                HashMap mapA = cartItem.a(menuItem.mAddonGroups);
                                LinkedHashMap linkedHashMapE = cartItem.e(menuItem.mVariants, menuItem.mVariantsV2);
                                double dK = menuItemInCart.k();
                                aVar = aVar8;
                                linkedHashMap5 = linkedHashMap3;
                                aVar.updateCompoundMenuItem(menuItemM, iIntValue2, mapA, linkedHashMapE, "", dK);
                            }
                            arrayList2 = arrayList5;
                            arrayList3 = arrayList6;
                            linkedHashMap7 = linkedHashMap2;
                            linkedHashMap8 = linkedHashMap5;
                            linkedHashMap10 = linkedHashMap4;
                            cls2 = cls;
                        } else {
                            int iIntValue3 = num != null ? num.intValue() : 0;
                            Iterator it5 = arrayList4.iterator();
                            MenuItemInCart menuItemInCart4 = null;
                            while (it5.hasNext()) {
                                in.swiggy.android.tejas.commons.oldapi.models.menu.b bVar3 = (in.swiggy.android.tejas.commons.oldapi.models.menu.b) it5.next();
                                i3 = i3;
                                MenuItemInCart menuItemInCart5 = new MenuItemInCart();
                                int i4 = iIntValue3;
                                cls2 = cls2;
                                LinkedHashMap linkedHashMap13 = linkedHashMap;
                                ComboItemInCart comboItemInCart3 = (ComboItemInCart) linkedHashMap13.get(bVar3.a());
                                if (comboItemInCart3 == null || (item2 = comboItemInCart3.getItem()) == null) {
                                    comboItemInCart = comboItemInCart3;
                                    it5 = it5;
                                    linkedHashMap6 = linkedHashMap11;
                                    ComboItemInCart comboItemInCart4 = (ComboItemInCart) linkedHashMap6.get(bVar3.a());
                                    item = comboItemInCart4 != null ? comboItemInCart4.getItem() : null;
                                } else {
                                    comboItemInCart = comboItemInCart3;
                                    item = item2;
                                    it5 = it5;
                                    linkedHashMap6 = linkedHashMap11;
                                }
                                if (item != null) {
                                    MenuItem menuItem4 = new MenuItem();
                                    int i5 = 0;
                                    LinkedHashMap linkedHashMap14 = linkedHashMap6;
                                    int i6 = 0;
                                    for (Object obj : item.getItems()) {
                                        int i7 = i5 + 1;
                                        if (i5 < 0) {
                                            a0.p();
                                            throw null;
                                        }
                                        ListingMenuItem listingMenuItem = (ListingMenuItem) obj;
                                        LinkedHashMap linkedHashMap15 = linkedHashMap13;
                                        MenuComboItem menuComboItem = item;
                                        if (Intrinsics.e(listingMenuItem.getMenuItem().mId, String.valueOf(l3))) {
                                            menuItem4 = listingMenuItem.getMenuItem();
                                            i6 = i5;
                                        }
                                        i5 = i7;
                                        linkedHashMap13 = linkedHashMap15;
                                        item = menuComboItem;
                                    }
                                    MenuComboItem menuComboItem2 = item;
                                    LinkedHashMap linkedHashMap16 = linkedHashMap13;
                                    menuItem4.mId = String.valueOf(l3);
                                    menuItem4.mAddonGroups = menuItem.mAddonGroups;
                                    menuItem4.mVariants = menuItem.mVariants;
                                    menuItem4.mVariantsV2 = menuItem.mVariantsV2;
                                    menuItem4.mRewardType = menuItem.mRewardType;
                                    menuItem4.isStrikeThrough = menuItem.isStrikeThrough;
                                    menuItem4.defaultVariantCombinationFinalPrice = menuItem.defaultVariantCombinationFinalPrice;
                                    menuItem4.variantsV2PriceInRupees = menuItem.variantsV2PriceInRupees;
                                    if (i3 > 0) {
                                        menuItem4.D(d3);
                                    }
                                    menuItemInCart5.A(d5);
                                    menuItemInCart5.B(d4);
                                    menuItemInCart5.v(menuItem4);
                                    menuItemInCart5.u(d2);
                                    menuItemInCart5.comboId = bVar3.b();
                                    menuItemInCart5.comboHash = bVar3.a();
                                    menuItemInCart5.x(bVar3.c());
                                    menuItemInCart5.comboInfoContainer.add(bVar3);
                                    menuItemInCart5.D(cartItem.a(menuItem.mAddonGroups));
                                    menuItemInCart5.E(cartItem.e(null, null));
                                    if (comboItemInCart != null) {
                                        if (comboItemInCart.getComboItems().size() > i6) {
                                            comboItemInCart.getComboItems().add(i6, menuItemInCart5);
                                        } else {
                                            comboItemInCart.getComboItems().add(menuItemInCart5);
                                        }
                                        comboItemInCart2 = comboItemInCart;
                                    } else {
                                        ArrayList arrayList8 = new ArrayList();
                                        arrayList8.add(menuItemInCart5);
                                        comboItemInCart2 = new ComboItemInCart(bVar3.b(), Integer.MAX_VALUE, menuComboItem2, arrayList8);
                                    }
                                    int iP = i4 - menuItemInCart5.p();
                                    if (iP < 0) {
                                        menuItemInCart5.x(menuItemInCart5.p() + iP);
                                        iP = 0;
                                    }
                                    if (comboItemInCart2.getQuantity() > menuItemInCart5.p()) {
                                        comboItemInCart2.k(menuItemInCart5.p());
                                    }
                                    linkedHashMap16.put(bVar3.a(), comboItemInCart2);
                                    menuItemInCart4 = menuItemInCart5;
                                    iIntValue3 = iP;
                                    linkedHashMap = linkedHashMap16;
                                    linkedHashMap11 = linkedHashMap14;
                                    d4 = d4;
                                } else {
                                    linkedHashMap11 = linkedHashMap6;
                                    linkedHashMap = linkedHashMap13;
                                    iIntValue3 = i4;
                                }
                            }
                            int i8 = iIntValue3;
                            cls = cls2;
                            linkedHashMap3 = linkedHashMap11;
                            linkedHashMap4 = linkedHashMap;
                            if (i8 > 0 && menuItemInCart4 != null) {
                                menuItemInCart4.x(menuItemInCart4.p() + i8);
                            }
                        }
                        aVar = aVar8;
                        linkedHashMap5 = linkedHashMap3;
                        arrayList2 = arrayList5;
                        arrayList3 = arrayList6;
                        linkedHashMap7 = linkedHashMap2;
                        linkedHashMap8 = linkedHashMap5;
                        linkedHashMap10 = linkedHashMap4;
                        cls2 = cls;
                    }
                }
                aVar = aVar8;
                linkedHashMap8 = linkedHashMap11;
                str4 = str4;
                linkedHashMap10 = linkedHashMap;
            }
        }
        ArrayList arrayList9 = arrayList2;
        List list4 = list2;
        String str9 = str6;
        Map<String, String> map2 = map;
        in.swiggy.android.tejas.feature.irctc.b bVar4 = bVar;
        Class cls3 = cls2;
        CartUpdateParams cartUpdateParams2 = cartUpdateParams;
        LinkedHashMap linkedHashMap17 = linkedHashMap10;
        LinkedHashMap linkedHashMap18 = linkedHashMap8;
        ArrayList arrayList10 = arrayList3;
        try {
            in.swiggy.android.repositories.cart.data.a aVar12 = aVar.f62754a;
            aVar12.P = arrayList9;
            aVar12.Q = arrayList10;
            aVar.F0();
        } catch (Exception e2) {
            w.l("CartPluginV2", e2);
        }
        in.swiggy.android.widget.griddishfirst.view.di.a.T(linkedHashMap17, linkedHashMap18, aVar);
        R(updateLocalCartRequestPayload, list4 != null && (list4.isEmpty() ^ true));
        in.swiggy.android.repositories.cart.data.a aVar13 = aVar.f62754a;
        String str10 = cartUpdateParams2.f65106a;
        String str11 = cartUpdateParams2.b;
        String str12 = cartUpdateParams2.f65107c;
        Integer num2 = cartUpdateParams2.v;
        String str13 = str5;
        aVar13.p = m0.e(str10, str11, "", str12, false, num2 != null && num2.intValue() == 1, j2, z, cartUpdateParams2.M);
        in.swiggy.android.repositories.cart.data.a aVar14 = aVar.f62754a;
        aVar14.L = cartUpdateParams2.F;
        aVar14.M = cartUpdateParams2.G;
        aVar14.W = in.swiggy.android.menu.header.s.M(cartUpdateParams2.L);
        if (map2 != null && !map2.isEmpty()) {
            aVar.f62754a.N = map2;
        }
        Restaurant restaurant = new Restaurant();
        restaurant.mName = cartUpdateParams2.b;
        restaurant.mId = cartUpdateParams2.f65106a;
        restaurant.mImagePath = cartUpdateParams2.f65107c;
        if (cartUpdateParams2.getAddressSortingWeight() != null) {
            String strValueOf4 = String.valueOf(cartUpdateParams2.getAddressSortingWeight());
            GsonBuilder gsonBuilder5 = new GsonBuilder();
            in.swiggy.android.commons.shared.a aVar15 = new in.swiggy.android.commons.shared.a();
            gsonBuilder5.registerTypeAdapter(cls3, aVar15);
            gsonBuilder5.registerTypeAdapter(cls3, aVar15);
            gsonBuilder5.serializeNulls().setLenient();
            Gson gsonCreate5 = gsonBuilder5.create();
            addressSortingWeight = (AddressSortingWeight) (gsonCreate5 == null ? gsonCreate5.fromJson(strValueOf4, AddressSortingWeight.class) : GsonInstrumentation.fromJson(gsonCreate5, strValueOf4, AddressSortingWeight.class));
        } else {
            addressSortingWeight = null;
        }
        in.swiggy.android.tejas.oldapi.network.responses.e0 e0Var = aVar.f62754a.s;
        if (e0Var == null || (v0Var = e0Var.mReviewedCart) == null) {
            in.swiggy.android.tejas.oldapi.network.responses.e0 e0Var2 = new in.swiggy.android.tejas.oldapi.network.responses.e0(0, str9);
            v0 v0Var2 = new v0();
            Long lD = cartUpdateParams2.d();
            String strValueOf5 = lD != null ? String.valueOf(lD.longValue()) : null;
            if (strValueOf5 != null) {
                str9 = strValueOf5;
            }
            v0Var2.cartId = str9;
            v0Var2.mCouponCode = str13;
            v0Var2.mRestaurant = restaurant;
            v0Var2.discountMessage = str4;
            v0Var2.addressSortingWeight = addressSortingWeight;
            v0Var2.originalCartId = String.valueOf(cartUpdateParams2.getOriginalCartId());
            e0Var2.mReviewedCart = v0Var2;
            aVar.f62754a.s = e0Var2;
        } else {
            Long lD2 = cartUpdateParams2.d();
            String strValueOf6 = lD2 != null ? String.valueOf(lD2.longValue()) : null;
            if (strValueOf6 != null) {
                str9 = strValueOf6;
            }
            v0Var.cartId = str9;
            v0 v0Var3 = aVar.f62754a.s.mReviewedCart;
            v0Var3.mCouponCode = str13;
            v0Var3.mRestaurant = restaurant;
            v0Var3.discountMessage = str4;
            v0Var3.addressSortingWeight = addressSortingWeight;
            v0Var3.originalCartId = String.valueOf(cartUpdateParams2.getOriginalCartId());
        }
        in.swiggy.android.repositories.cart.data.a aVar16 = aVar.f62754a;
        List list5 = cartUpdateParams2.r;
        if (list5 != null) {
            List<CartUpdateCouponRequestParams> list6 = list5;
            arrayList = new ArrayList(b0.q(list6, 10));
            for (CartUpdateCouponRequestParams cartUpdateCouponRequestParams : list6) {
                arrayList.add(new in.swiggy.android.tejas.oldapi.models.cart.i(cartUpdateCouponRequestParams.f65105a, cartUpdateCouponRequestParams.b));
            }
        } else {
            arrayList = null;
        }
        aVar16.O = arrayList;
        in.swiggy.android.repositories.cart.data.a aVar17 = aVar.f62754a;
        aVar17.V = cartUpdateParams2.K;
        aVar17.w = cartUpdateParams2.t;
        aVar17.B = cartUpdateParams2.z;
        in.swiggy.android.tejas.feature.irctc.a.i(this.n, bVar4 != null ? bVar4.getEncodedIrctcData() : null, bVar4 != null ? bVar4.getPhoneNo() : null, bVar4 != null ? bVar4.getPlatformNo() : null, bVar4 != null ? bVar4.getBerth() : null, bVar4 != null ? bVar4.getCoach() : null, bVar4 != null ? bVar4.getStationName() : null, 960);
        aVar.f62754a.K = new in.swiggy.android.tejas.oldapi.models.cart.c(0);
        in.swiggy.android.tejas.oldapi.models.cart.c cVar = aVar.f62754a.K;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar2 = cartUpdateParams2.E;
        cVar.h(cVar2 != null ? cVar2.getCartInitializationSource() : null);
        in.swiggy.android.tejas.oldapi.models.cart.c cVar3 = aVar.f62754a.K;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar4 = cartUpdateParams2.E;
        cVar3.g(cVar4 != null ? cVar4.getCartCategoryType() : null);
        in.swiggy.android.tejas.oldapi.models.cart.c cVar5 = aVar.f62754a.K;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar6 = cartUpdateParams2.E;
        cVar5.i(cVar6 != null ? cVar6.getRequestContexts() : null);
        in.swiggy.android.tejas.oldapi.models.cart.c cVar7 = aVar.f62754a.K;
        in.swiggy.android.tejas.oldapi.models.cart.c cVar8 = cartUpdateParams2.E;
        cVar7.f(cVar8 != null ? cVar8.getAdditionalContext() : null);
        in.swiggy.android.tejas.oldapi.models.cart.c cVar9 = cartUpdateParams2.E;
        Map additionalContext = cVar9 != null ? cVar9.getAdditionalContext() : null;
        in.swiggy.android.cartkit.interfaces.a aVar18 = this.f65026l.b;
        aVar18.c(additionalContext);
        if ((additionalContext == null || !additionalContext.containsKey("moviebeam") || (charSequence = (CharSequence) additionalContext.get("moviebeam")) == null || charSequence.length() == 0) && in.swiggy.android.moviebeam.context.b.c()) {
            if (in.swiggy.android.moviebeam.context.b.c()) {
                in.swiggy.android.moviebeam.context.b.l(MovieBeamLoginContextManager$State.IDLE);
            }
            aVar18.w();
        }
        aVar18.h(additionalContext);
        in.swiggy.android.repositories.cart.data.a aVar19 = aVar.f62754a;
        aVar19.F = cartUpdateParams2.C;
        aVar19.D = cartUpdateParams2.A;
        aVar19.E = cartUpdateParams2.B;
        iCartServiceG.save();
        String str14 = this.f65025k;
        if (str14 != null && str14.equals("cart")) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar20 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            String str15 = this.I;
            HashMap mapF = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar20, (str15 == null || str15.length() == 0 || Intrinsics.e(this.I, "null")) ? str : this.I, null, 2);
            String str16 = this.C;
            String str17 = this.B;
            if (str17 == null || (string = StringsKt.u0(str17).toString()) == null) {
                activeCartEntriesForScope = this.A.getActiveCartEntriesForScope(str16);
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
                if (string == null || (cart = F(string, str16)) == null) {
                    activeCartEntriesForScope = this.A.getActiveCartEntriesForScope(str16);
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
                in.swiggy.android.analytics.interfaces.a aVar21 = this.f65024j;
                in.swiggy.android.dish.dishviewmodels.s.Y(cart, aVar21, mapF);
                if (cart.j0() != null) {
                    aVar21.j(cart.j0().cartId, new ArrayList());
                }
            }
        }
        aVar.f62754a.T = cartUpdateParams2.N;
    }

    public final boolean O(UpdateLocalCartRequestPayload updateLocalCartRequestPayload, String str, boolean z, k kVar) {
        UpdateLocalCartRequestPayload updateLocalCartRequestPayload2 = updateLocalCartRequestPayload;
        ICartServiceProvider iCartServiceProvider = this.A;
        if (!z) {
            String str2 = this.C;
            if (iCartServiceProvider.isMultiCartEnabledForScope(str2)) {
                L(str2, updateLocalCartRequestPayload2);
            }
            N(updateLocalCartRequestPayload2, str, null);
            return true;
        }
        String strA = in.swiggy.android.swiggylynx.utils.d.a(updateLocalCartRequestPayload2.f65124a.f65044d);
        if (strA != null) {
            Iterable iterable = updateLocalCartRequestPayload2.b.f65114j;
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
                in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "subscriptionUpdateDurationMs", new b(this, updateLocalCartRequestPayload2));
                in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "removedCartCleanupDurationMs", new y(this, iCartServiceProvider, strA, arrayList, 5));
                in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "parentMetadataDurationMs", new y(6, this, strA, updateLocalCartRequestPayload2));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int i2 = 0;
                boolean z2 = true;
                for (Object obj2 : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    CartUpdateParams cartUpdateParams = (CartUpdateParams) obj2;
                    String str4 = cartUpdateParams.f65106a;
                    if (str4 == null) {
                        str4 = "";
                    }
                    ICartService iCartService = (ICartService) in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, androidx.camera.camera2.internal.l.i(i2, "cartServiceLookupDurationMs_"), new y(3, iCartServiceProvider, str4, strA));
                    boolean zBooleanValue = ((Boolean) in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, androidx.camera.camera2.internal.l.i(i2, "cartUpdateDurationMs_"), new v(this, updateLocalCartRequestPayload, cartUpdateParams, str, iCartService, 14))).booleanValue();
                    linkedHashSet.add(iCartService);
                    z2 = z2 && zBooleanValue;
                    updateLocalCartRequestPayload2 = updateLocalCartRequestPayload;
                    i2 = i3;
                }
                in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "addressSyncDurationMs", new y(4, this, H(updateLocalCartRequestPayload), linkedHashSet));
                in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "irctcUpdateDurationMs", new b(updateLocalCartRequestPayload2, this));
                return z2;
            }
        }
        return false;
    }

    public final void P(MenuItemInCart menuItemInCart, MenuItemInCart menuItemInCart2) {
        in.swiggy.android.tejas.commons.oldapi.models.menu.b bVar;
        LinkedHashMap<String, ComboItemInCart> linkedHashMap;
        in.swiggy.android.repositories.cart.impl.a aVar = this.L;
        if (aVar != null) {
            ComboItemInCart comboItemInCart = (menuItemInCart.comboInfoContainer.isEmpty() || (bVar = menuItemInCart.comboInfoContainer.get(0)) == null || (linkedHashMap = aVar.f62754a.b.get(bVar.b())) == null || !linkedHashMap.containsKey(bVar.a())) ? null : linkedHashMap.get(bVar.a());
            if (comboItemInCart != null) {
                aVar.A0(comboItemInCart);
                for (MenuItemInCart menuItemInCart3 : comboItemInCart.getComboItems()) {
                    if (menuItemInCart3.i().equals(menuItemInCart.i())) {
                        menuItemInCart3.mAddons = menuItemInCart2.mAddons;
                        menuItemInCart3.mVariants = menuItemInCart2.mVariants;
                        menuItemInCart3.x(menuItemInCart2.p());
                        menuItemInCart3.u(menuItemInCart2.k() * 100.0d);
                    }
                }
                aVar.updateComboItemInCart(comboItemInCart, comboItemInCart.getQuantity());
            }
        }
    }

    public final void Q(int i2, String str, boolean z) {
        if (this.A.isMultiCartEnabledForScope(str)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f65021g.edit();
        editorEdit.putBoolean("isPlanAdded", z);
        editorEdit.putInt("planID", i2);
        editorEdit.apply();
    }

    public final void R(UpdateLocalCartRequestPayload updateLocalCartRequestPayload, boolean z) {
        List list = updateLocalCartRequestPayload.b.s;
        if (list == null) {
            return;
        }
        String strA = in.swiggy.android.swiggylynx.utils.d.a(updateLocalCartRequestPayload.f65124a.f65044d);
        if (strA == null) {
            strA = this.C;
        }
        boolean zIsEmpty = list.isEmpty();
        ICartServiceProvider iCartServiceProvider = this.A;
        if (zIsEmpty) {
            if (z) {
                iCartServiceProvider.retainSubscriptionPlanId(strA, 0);
                Q(0, strA, false);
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
        String string = ((kotlinx.serialization.json.l) list.get(0)).toString();
        Long planId = ((x0) (gsonCreate == null ? gsonCreate.fromJson(string, x0.class) : GsonInstrumentation.fromJson(gsonCreate, string, x0.class))).getPlanId();
        int iLongValue = planId != null ? (int) planId.longValue() : 0;
        iCartServiceProvider.retainSubscriptionPlanId(strA, iLongValue);
        Q(iLongValue, strA, iLongValue > 0);
    }

    @Override // com.swiggy.lynx.plugin.a
    public final /* bridge */ /* synthetic */ List e() {
        return e();
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void f(GetLocalCartRequestPayload getLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        in.swiggy.android.repositories.cart.interfaces.f fVar = this.y;
        getLocalCartRequestPayload.getClass();
        str.getClass();
        try {
            String strA = in.swiggy.android.swiggylynx.utils.d.a(getLocalCartRequestPayload.a());
            String str2 = this.C;
            if (strA == null) {
                strA = !StringsKt.T(str2) ? str2 : null;
                if (strA == null) {
                    strA = CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE;
                }
            }
            D(strA);
            in.swiggy.android.foodcart.plugins.g gVar = this.f65026l;
            gVar.getClass();
            if (in.swiggy.android.moviebeam.context.b.d()) {
                gVar.b.w();
            }
            String strA2 = in.swiggy.android.swiggylynx.utils.d.a(getLocalCartRequestPayload.a());
            if (strA2 != null) {
                str2 = strA2;
            }
            if (((in.swiggy.android.menupage.utils.cart.k) fVar).a(str2)) {
                ((in.swiggy.android.menupage.utils.cart.k) fVar).h(str2);
                ((in.swiggy.android.menupage.utils.cart.k) fVar).k(str2);
            }
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
        } catch (Exception e2) {
            w.l("CartPluginV2", e2);
            String message = e2.getMessage();
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, message, aVar2, aVar2.serializer());
        }
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void j(OpenSuperV2RequestPayload openSuperV2RequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        openSuperV2RequestPayload.getClass();
        str.getClass();
        this.G = swiggyLynxWebView;
        this.I = str;
        in.swiggy.koordinates.compass.core.b bVar = this.f65020f;
        String strValueOf = String.valueOf(com.bumptech.glide.e.t(bVar));
        String strValueOf2 = String.valueOf(com.bumptech.glide.e.u(bVar));
        this.f65026l.f51243a.a(this.b, openSuperV2RequestPayload.f65096a + SuperV2LinkProcessor.LAT + strValueOf + SuperV2LinkProcessor.LNG + strValueOf2 + "&internal=true");
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void k(ManageSwipeGestureRequestPayload manageSwipeGestureRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        manageSwipeGestureRequestPayload.getClass();
        str.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, "Functionality not available on devices lower than Android 10", aVar, aVar.serializer());
        } else {
            this.p.invoke(manageSwipeGestureRequestPayload);
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar2, aVar2.serializer());
        }
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void l(OpenSuperV2RequestPayload openSuperV2RequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        openSuperV2RequestPayload.getClass();
        str.getClass();
        this.G = swiggyLynxWebView;
        this.I = str;
        String strO = androidx.camera.camera2.internal.l.o(openSuperV2RequestPayload.f65096a, "&fromCart=true");
        this.f65026l.f51243a.a(this.b, strO);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void m(UpdateGiftingCartRequestPayload updateGiftingCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        updateGiftingCartRequestPayload.getClass();
        str.getClass();
        try {
            UpdateGiftingCartItem updateGiftingCartItem = updateGiftingCartRequestPayload.b;
            if (updateGiftingCartItem != null) {
                Object obj = this.s.get();
                obj.getClass();
                ICartService iCartService = (ICartService) obj;
                Object obj2 = this.t.get();
                obj2.getClass();
                in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) obj2;
                SharedPreferences sharedPreferences = this.f65021g;
                Object obj3 = this.u.get();
                obj3.getClass();
                LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.b);
                in.swiggy.koordinates.compass.core.b bVar = this.f65020f;
                Object obj4 = this.v.get();
                obj4.getClass();
                lifecycleScope.getClass();
                in.swiggy.android.foodcart_kit.utils.a.a(iCartService, yVar, updateGiftingCartItem, sharedPreferences, (in.swiggy.android.imCart.data.persistance.b) obj3, lifecycleScope, bVar, (in.swiggy.android.giftingCart.e) obj4);
            }
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
        } catch (Exception e2) {
            w.l("CartPluginV2", e2);
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, "Bad data received for GIFTING_UPDATE_LOCAL_CART request", aVar2, aVar2.serializer());
        }
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void n(GetGiftingLocalCartRequestPayload getGiftingLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        getGiftingLocalCartRequestPayload.getClass();
        str.getClass();
        dagger.a aVar = this.t;
        boolean z = ((in.swiggy.android.imCart.y) aVar.get()).getCart() instanceof c0;
        dagger.a aVar2 = this.s;
        if ((((ICartService) aVar2.get()).getCart() == null || ((ICartService) aVar2.get()).getCart().isEmpty()) && (!z || (z && ((c0) ((in.swiggy.android.imCart.y) aVar.get()).getCart()).f52017a.b.isEmpty()))) {
            com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar3, aVar3.serializer());
            return;
        }
        try {
            in.swiggy.android.dependencyconfig.g gVar = this.f65027m;
            Object obj = aVar2.get();
            obj.getClass();
            Object obj2 = aVar.get();
            obj2.getClass();
            Object obj3 = this.v.get();
            obj3.getClass();
            swiggyLynxWebView.b(str, 0, null, gVar.c((ICartService) obj, (in.swiggy.android.imCart.y) obj2, (in.swiggy.android.giftingCart.e) obj3), in.swiggy.android.swiggylynx.plugin.gifting.b.f65364a);
        } catch (Exception e2) {
            w.l("CartPluginV2", e2);
            com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, "Failed to build gifting local cart", aVar4, aVar4.serializer());
        }
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void o(ExitFlowPayload exitFlowPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        exitFlowPayload.getClass();
        str.getClass();
        Function1 function1 = this.E;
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
        SwiggyLynxWebView swiggyLynxWebView4;
        if (i3 == -1 && i2 == 297 && intent != null) {
            String stringExtra = intent.getStringExtra("superV2SelectedPlanId");
            if (stringExtra == null || StringsKt.u0(stringExtra).toString().length() <= 0) {
                String str = this.I;
                if (str != null && (swiggyLynxWebView3 = this.G) != null) {
                    com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView3.a(str, 1, "OPEN_SUPER_V2 missing planID in activity result", aVar, aVar.serializer());
                }
            } else {
                OpenSuperV2ResponsePayload openSuperV2ResponsePayload = new OpenSuperV2ResponsePayload(stringExtra);
                int i4 = Integer.parseInt(stringExtra);
                ICartServiceProvider iCartServiceProvider = this.A;
                String str2 = this.C;
                iCartServiceProvider.retainSubscriptionPlanId(str2, i4);
                Q(i4, str2, true);
                String str3 = this.I;
                if (str3 != null && (swiggyLynxWebView4 = this.G) != null) {
                    swiggyLynxWebView4.b(str3, 0, null, openSuperV2ResponsePayload, OpenSuperV2ResponsePayload.INSTANCE.serializer());
                }
            }
        } else if (i3 == -1 && i2 == 146 && intent != null) {
            Bundle extras = intent.getExtras();
            this.f65026l.getClass();
            Address address = (Address) m.t().a(extras != null ? extras.getString("addressJson") : null, Address.class);
            String id = address != null ? address.getId() : null;
            if (id == null) {
                id = "";
            }
            AddNewAddressResponsePayload addNewAddressResponsePayload = new AddNewAddressResponsePayload(id, null);
            String str4 = this.I;
            if (str4 != null && (swiggyLynxWebView2 = this.G) != null) {
                swiggyLynxWebView2.b(str4, 0, null, addNewAddressResponsePayload, AddNewAddressResponsePayload.INSTANCE.serializer());
            }
        } else if (i2 == 341) {
            this.o.invoke(a0.e("retainedCartOrderId"));
            this.f65022h.invoke();
        } else {
            String str5 = this.I;
            if (str5 != null && (swiggyLynxWebView = this.G) != null) {
                swiggyLynxWebView.b(str5, 0, null, null, com.facebook.appevents.j.x(com.swiggy.lynx.model.response.a.INSTANCE.serializer()));
            }
        }
        this.I = null;
        this.G = null;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void p(GetGiftingLocalCartRequestPayload getGiftingLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        dagger.a aVar = this.s;
        getGiftingLocalCartRequestPayload.getClass();
        str.getClass();
        try {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((ICartService) aVar.get()).getCart();
            cart.getClass();
            int i2 = ((in.swiggy.android.repositories.cart.impl.c) cart).f62754a.t;
            ((ICartService) aVar.get()).wipe();
            ((ICartService) aVar.get()).getCart().q(i2);
            ((in.swiggy.android.giftingCart.e) this.v.get()).f();
            n.w(LifecycleOwnerKt.getLifecycleScope(this.b), null, null, new CartPluginV2$clearLocalGiftingCart$1(this, swiggyLynxWebView, str, null), 3);
        } catch (Exception e2) {
            w.l("CartPluginV2", e2);
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, "Failed to clear gifting local cart", aVar2, aVar2.serializer());
        }
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void r(ChangeWebViewHeightPayload changeWebViewHeightPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        changeWebViewHeightPayload.getClass();
        str.getClass();
        kotlin.jvm.functions.c cVar = this.q;
        if (cVar != null) {
            cVar.invoke(Integer.valueOf(changeWebViewHeightPayload.f65016a), changeWebViewHeightPayload.b, new in.swiggy.android.foodcart.plugins.a(1, swiggyLynxWebView, str));
        } else {
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
        }
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void s(UpdateLocalCartRequestPayload updateLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) throws Throwable {
        Outcome outcome;
        int i2;
        in.swiggy.android.analytics.newrelic.b bVar = this.f65023i;
        AppCompatActivity appCompatActivity = this.b;
        in.swiggy.android.repositories.cart.interfaces.c cVar = this.x;
        in.swiggy.android.repositories.cart.interfaces.f fVar = this.y;
        updateLocalCartRequestPayload.getClass();
        str.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        TenantParams tenantParams = updateLocalCartRequestPayload.f65124a;
        CartUpdateParams cartUpdateParams = updateLocalCartRequestPayload.b;
        String strA = in.swiggy.android.swiggylynx.utils.d.a(tenantParams.f65044d);
        if (strA == null) {
            strA = this.C;
        }
        String strA2 = in.swiggy.android.swiggylynx.utils.d.a(tenantParams.f65044d);
        boolean zIsMultiCartEnabledForScope = strA2 == null ? false : this.A.isMultiCartEnabledForScope(strA2);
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
            kVar.f65085d = i2;
        }
        Outcome outcome2 = Outcome.EXCEPTION;
        try {
            try {
                J("update_local_cart_expected_fields_missing", str, in.swiggy.android.widget.instamart.grid.di.a.t(updateLocalCartRequestPayload, zIsMultiCartEnabledForScope));
                for (a aVar : in.swiggy.android.widget.instamart.grid.di.a.h(cartUpdateParams)) {
                    I(str, "update_local_cart_item_base_price_zero: ".concat(in.swiggy.android.instamart_widgets.di.b.P(aVar.f64998a, aVar.b, aVar.f64999c, aVar.f65000d)));
                }
                if (((in.swiggy.android.menupage.utils.cart.k) fVar).a(strA)) {
                    cVar = fVar;
                } else if (!cVar.a(strA)) {
                    cVar = null;
                }
                in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "prefetchSnapshotDurationMs", new v(cVar, updateLocalCartRequestPayload, this, str, strA, 15));
                l lVar = (l) in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "portalCountSnapshotDurationMs", new in.swiggy.android.foodcart.plugins.e(updateLocalCartRequestPayload, 1));
                boolean z = zIsMultiCartEnabledForScope;
                k kVar2 = kVar;
                try {
                    if (((Boolean) in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "mroApplyDurationMs", new in.swiggy.android.compose.search.screen.o(this, updateLocalCartRequestPayload, str, z, kVar2, 3))).booleanValue()) {
                        String strA3 = in.swiggy.android.swiggylynx.utils.d.a(tenantParams.f65044d);
                        l lVar2 = (l) in.swiggy.android.widget.instamart.item.kit.marker.c.x(kVar, "nativeCountSnapshotDurationMs", new in.swiggy.android.compose.search.screen.o(this, strA3 == null ? strA : strA3, z, updateLocalCartRequestPayload, lVar, 4));
                        outcome = Outcome.SUCCESS;
                        String str3 = (lVar2.f65086a == lVar2.f65087c && lVar2.b == lVar2.f65088d) ? false : true ? "update_local_cart_count_mismatch" + ComposeSessionReplayConstants.Formats.COLON_SPACE + ("Count mismatch cartId=" + in.swiggy.android.instamart_widgets.di.a.z(updateLocalCartRequestPayload) + " rxIds=" + in.swiggy.android.instamart_widgets.di.a.C(updateLocalCartRequestPayload)) : null;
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
                    w.l("CartPluginV2", e);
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
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void u(WebViewLoadedPayload webViewLoadedPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        webViewLoadedPayload.getClass();
        str.getClass();
        Function1 function1 = this.D;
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
        this.G = swiggyLynxWebView;
        this.I = str;
        in.swiggy.android.foodcart.plugins.g gVar = this.f65026l;
        gVar.getClass();
        com.moengage.core.internal.repository.e.g(gVar.f51244c, this.f65017c);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.cart.g
    public final void z(GetLocalCartRequestPayload getLocalCartRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        List<d1> list;
        getLocalCartRequestPayload.getClass();
        str.getClass();
        String strA = getLocalCartRequestPayload.a();
        String strA2 = in.swiggy.android.swiggylynx.utils.d.a(strA);
        String str2 = this.C;
        if (strA2 == null) {
            strA2 = str2;
        }
        in.swiggy.android.dependencyconfig.g gVar = this.f65027m;
        boolean zM = gVar.m(strA);
        J("get_local_cart_expected_fields_missing", str, in.swiggy.android.widget.instamart.grid.di.a.s(getLocalCartRequestPayload, zM));
        this.f65026l.b.a();
        r rVar = this.F;
        in.swiggy.android.repositories.cart.interfaces.f fVar = this.y;
        in.swiggy.android.repositories.cart.interfaces.c cVar = this.x;
        SharedPreferences sharedPreferences = this.f65021g;
        AppCompatActivity appCompatActivity = this.b;
        IFeatureFlags iFeatureFlags = this.r;
        if (zM) {
            in.swiggy.android.tejas.oldapi.models.cart.b0 b0VarH = gVar.h(strA);
            if (b0VarH != null) {
                List childCarts = b0VarH.getChildCarts();
                if (childCarts == null) {
                    childCarts = EmptyList.f87280a;
                }
                if (!childCarts.isEmpty()) {
                    String json = GsonInstrumentation.toJson(new Gson(), in.swiggy.android.tejas.oldapi.models.cart.b0.a(b0VarH, o.F(iFeatureFlags) ? new a1(in.swiggy.android.widget.rxcards.viewmodels.rig.h.o(appCompatActivity.getPackageManager()), CredEligibilityCache.INSTANCE.isEligible(sharedPreferences)) : null));
                    r rVar2 = in.swiggy.android.swiggylynx.utils.b.f66056a;
                    json.getClass();
                    try {
                        swiggyLynxWebView.b(str, 0, null, kotlinx.serialization.json.m.j(rVar.e(in.swiggy.android.swiggylynx.utils.b.a(json, cVar, fVar, strA2))), kotlinx.serialization.json.z.Companion.serializer());
                        return;
                    } catch (Exception e2) {
                        w.l("CartPluginV2", e2);
                        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.a(str, 1, "get_local_cart_parse_failure: Parse failure", aVar, aVar.serializer());
                        return;
                    }
                }
            }
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, "get_local_cart_failure: Empty response", aVar2, aVar2.serializer());
            return;
        }
        String str3 = this.B;
        in.swiggy.android.tejas.oldapi.models.cart.d dVarG = gVar.g(strA, str3, str2);
        List<in.swiggy.android.tejas.commons.oldapi.models.cart.a> list2 = dVarG.mCartItems;
        if ((list2 == null || !(!list2.isEmpty())) && ((list = dVarG.subscriptionCartItems) == null || !(!list.isEmpty()))) {
            com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, "get_local_cart_failure: Empty response", aVar3, aVar3.serializer());
            return;
        }
        gVar.l(dVarG, strA, str3, str2);
        dVarG.flowContext = this.w;
        dVarG.savedPaymentInstruments = o.F(iFeatureFlags) ? new a1(in.swiggy.android.widget.rxcards.viewmodels.rig.h.o(appCompatActivity.getPackageManager()), CredEligibilityCache.INSTANCE.isEligible(sharedPreferences)) : null;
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
            w.l("CartPluginV2", e3);
            swiggyLynxWebView.a(str, 1, "get_local_cart_parse_failure: Parse failure", dVarG, in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.serializers.a.f65126a);
        }
    }
}
