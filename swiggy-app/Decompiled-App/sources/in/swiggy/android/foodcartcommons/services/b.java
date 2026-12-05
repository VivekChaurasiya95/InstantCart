package in.swiggy.android.foodcartcommons.services;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.camera.camera2.internal.l;
import androidx.camera.core.imagecapture.k;
import androidx.databinding.ObservableBoolean;
import com.facebook.appevents.j;
import com.google.android.gms.ads.internal.client.r;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.apputils.f;
import in.swiggy.android.commonapp.navigator.n;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.repositories.cart.services.CartService;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CustomisationCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishCustomisation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.grouporder.m;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements in.swiggy.android.cartkit.interfaces.a {
    public static final String s = l.o(b.class.getSimpleName(), ".CustomizationFrag");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f51310a;
    public in.swiggy.android.analytics.impl.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SharedPreferences f51311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f51312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f51313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IFeatureFlags f51314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.repositories.cart.interfaces.c f51315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ICartServiceProvider f51316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f51317i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.feature.featureFlags.v2.validation.c f51318j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f51319k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.m f51320l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f51321m;
    public final String n;
    public final CartRoutingMode o;
    public final b p;
    public d q;
    public String r;

    public b(in.swiggy.android.base.services.uicomponent.a aVar, in.swiggy.android.customisationsheets.cart.b bVar, String str, ICartServiceProvider iCartServiceProvider) {
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.f51319k = observableBoolean;
        this.o = CartRoutingMode.MRO_BY_RESTAURANT;
        this.r = MenuItem.NON_VEG;
        this.f51320l = aVar;
        if (aVar.getActivity() != null) {
            dagger.a aVar2 = ((SwiggyApplication) aVar.getActivity().getApplicationContext()).C0;
            if (aVar2 == null) {
                Intrinsics.l("injectService");
                throw null;
            }
            Object obj = aVar2.get();
            obj.getClass();
            w1 w1Var = (w1) ((in.swiggy.android.mvvm.e) obj).f57536a;
            this.f51310a = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
            this.b = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
            this.f51311c = (SharedPreferences) w1Var.f40459d.get();
            this.f51312d = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
            this.f51313e = (f) w1Var.H5.get();
            this.f51314f = (IFeatureFlags) w1Var.f40463h.get();
            Optional.of(new n());
            this.f51315g = (in.swiggy.android.repositories.cart.interfaces.c) w1Var.W1.get();
            this.f51317i = (m) w1Var.w3.get();
            this.f51318j = w1Var.k0();
        }
        IFeatureFlags iFeatureFlags = this.f51314f;
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("single_step_item_customization_v2");
        if (j.O(value == null ? "true" : value, false)) {
            String value2 = iFeatureFlags.getValue("item_customization_preselect_socialmarker");
            observableBoolean.f(!(value2 == null ? "test" : value2).equals("control"));
        } else {
            observableBoolean.f(false);
        }
        this.p = this;
        if (aVar.a0() != null && bVar != null) {
            d dVar = new d(aVar.a0(), aVar, bVar, bVar, new in.swiggy.android.feature.landing.service.a(this, 23));
            dVar.F();
            this.q = dVar;
        }
        this.n = str;
        d dVar2 = this.q;
        if (dVar2 != null) {
            str.getClass();
            dVar2.f51330h = str;
        }
        this.p = this;
        this.f51316h = iCartServiceProvider;
    }

    public static void C(b bVar, MenuItem menuItem, Restaurant restaurant, CartService cartService) {
        String str;
        bVar.b.t(menuItem, (restaurant == null || (str = restaurant.mId) == null || str.isEmpty()) ? "" : restaurant.mId, cartService.getCart() != null ? cartService.getCart().K().getCartSourceFlowType() : null);
    }

    public static CartService D(ICartService iCartService) {
        if (iCartService != null && (iCartService instanceof CartService)) {
            return (CartService) iCartService;
        }
        return null;
    }

    public static Restaurant L(MenuComboItem menuComboItem, Restaurant restaurant) {
        if (menuComboItem == null || menuComboItem.getItems() == null || menuComboItem.getItems().isEmpty()) {
            return null;
        }
        Restaurant restaurantM = M(menuComboItem);
        if (restaurantM != null) {
            return restaurantM;
        }
        if (O(restaurant)) {
            return restaurant;
        }
        return null;
    }

    public static Restaurant M(MenuComboItem menuComboItem) {
        if (menuComboItem == null || menuComboItem.getItems() == null || menuComboItem.getItems().isEmpty()) {
            return null;
        }
        for (ListingMenuItem listingMenuItem : menuComboItem.getItems()) {
            if (listingMenuItem != null && O(listingMenuItem.getRestaurant())) {
                return listingMenuItem.getRestaurant();
            }
        }
        return null;
    }

    public static boolean O(Restaurant restaurant) {
        String str;
        return (restaurant == null || (str = restaurant.mId) == null || str.trim().isEmpty()) ? false : true;
    }

    public static CartServiceProviderContext Q(CartService cartService) {
        return new CartServiceProviderContext((cartService == null || cartService.getCart() == null || cartService.getCart().g0() == null) ? "" : cartService.getCart().g0().trim(), "");
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void A(MenuItem menuItem, Restaurant restaurant, String str, e0 e0Var) {
        b bVar;
        MenuItem menuItem2;
        CartService cartService;
        CartService cartService2;
        in.swiggy.android.mvvm.services.m mVar;
        CharSequence charSequence;
        String str2;
        String str3;
        b bVar2;
        if (menuItem == null) {
            return;
        }
        G(restaurant);
        String str4 = restaurant != null ? restaurant.mId : null;
        ICartServiceProvider iCartServiceProvider = this.f51316h;
        List listE = in.swiggy.android.instamart_widgets.di.b.E(iCartServiceProvider, str4);
        if (!listE.isEmpty()) {
            if (restaurant != null) {
                W(menuItem, restaurant, null, str, e0Var, listE);
                return;
            }
            return;
        }
        MroCartEntry mroCartEntryG = in.swiggy.android.instamart_widgets.di.b.G(iCartServiceProvider, restaurant != null ? restaurant.mId : null);
        if (mroCartEntryG != null) {
            V(menuItem, restaurant, null, str, mroCartEntryG);
            return;
        }
        MroCartEntry mroCartEntryI = I(restaurant);
        if (mroCartEntryI != null) {
            V(menuItem, restaurant, null, str, mroCartEntryI);
            return;
        }
        CartService cartServiceB = B(restaurant);
        String str5 = MenuItem.NON_VEG;
        if (restaurant != null && cartServiceB.getCart().u() != com.facebook.appevents.f.b) {
            N(menuItem, restaurant, null, MenuItem.NON_VEG);
            return;
        }
        if (restaurant != null && cartServiceB.getCart().U(restaurant.mId)) {
            U(menuItem, restaurant, null, str);
            return;
        }
        boolean zJ = true;
        if (restaurant != null) {
            boolean z = false;
            for (MenuItemInCart menuItemInCart : cartServiceB.getCart().B()) {
                if (menuItemInCart != null && menuItemInCart.m() != null && menuItemInCart.m().B()) {
                    z = true;
                }
            }
            if (z && !menuItem.B()) {
                if (this.f51321m || this.f51320l.getActivity() == null) {
                    return;
                }
                CartService cartServiceB2 = B(restaurant);
                T();
                CustomDialogV4 customDialogV4L = in.swiggy.android.commonsui.ui.fragment.e.L(this.f51320l.getF30397e().getString(in.swiggy.android.foodcartcommons.f.another_restaurant_has_cart_title), this.f51320l.getActivity().getString(in.swiggy.android.foodcartcommons.f.restaurant_has_value_cart_description, cartServiceB2.getCart().o().f()), "Yes", "No", false, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(((in.swiggy.android.dependencyconfig.d) this.f51312d).a()), false, null);
                try {
                    in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4L, this.f51320l.getSupportFragmentManager(), "dialog", false);
                    customDialogV4L.Q = new org.jose4j.jwa.e(this, menuItem, restaurant, 25);
                    return;
                } catch (Exception e2) {
                    w.l("b", e2);
                    return;
                }
            }
        }
        if (restaurant != null && iCartServiceProvider != null && iCartServiceProvider.isMultiCartEnabledForScope("") && P()) {
            X(menuItem, null, restaurant);
            return;
        }
        this.r = str;
        boolean zY = menuItem.y();
        String str6 = this.n;
        if (zY) {
            if (this.f51321m || (mVar = this.f51320l) == null || mVar.getActivity() == null) {
                bVar = this;
                menuItem2 = menuItem;
                cartService2 = cartServiceB;
                str5 = MenuItem.NON_VEG;
            } else {
                CartService cartServiceB3 = B(restaurant);
                T();
                s();
                boolean zX = menuItem.x();
                String str7 = this.r;
                String str8 = s;
                if (zX) {
                    if (!H(menuItem) || cartServiceB3.getCart().J(menuItem)) {
                        if (Z(menuItem, cartServiceB3) && this.q != null) {
                            bVar2 = this;
                            bVar2.Y(menuItem, restaurant, Boolean.FALSE, str7, cartServiceB3);
                            menuItem2 = menuItem;
                        } else if (this.f51319k.b) {
                            String str9 = SingleStepCustomizationFragment.i2;
                            cartService2 = cartServiceB;
                            str2 = str6;
                            charSequence = null;
                            SingleStepCustomizationFragment singleStepCustomizationFragmentF = in.swiggy.android.commonapp.navigator.e.f(null, menuItem, restaurant, false, true, true, cartServiceB3, this, false, false, this.q, this.n, null, str7, false, ThemeType.LIGHT);
                            if (e0Var != null) {
                                singleStepCustomizationFragmentF.d2 = e0Var;
                            }
                            singleStepCustomizationFragmentF.f2 = new a(this, menuItem, restaurant, cartServiceB3, 0);
                            in.swiggy.android.dodineoutwidgets.di.a.M(singleStepCustomizationFragmentF, this.f51320l.getSupportFragmentManager(), str8, false);
                            bVar2 = this;
                            menuItem2 = menuItem;
                        } else {
                            charSequence = null;
                            str2 = str6;
                            String str10 = V2ProgressiveCustomizationFragment.g2;
                            cartService2 = cartServiceB;
                            V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragmentQ = in.swiggy.android.commonapp.navigator.d.q(null, menuItem, restaurant, false, true, true, cartServiceB3, this, false, false, this.q, this.n, null, str7);
                            if (e0Var != null) {
                                v2ProgressiveCustomizationFragmentQ.d2 = e0Var;
                            }
                            bVar2 = this;
                            menuItem2 = menuItem;
                            v2ProgressiveCustomizationFragmentQ.e2 = new a(this, menuItem, restaurant, cartServiceB3, 1);
                            in.swiggy.android.dodineoutwidgets.di.a.M(v2ProgressiveCustomizationFragmentQ, bVar2.f51320l.getSupportFragmentManager(), str8, false);
                        }
                        str3 = "impression-progressive-customization";
                        bVar = bVar2;
                    } else {
                        bVar2 = this;
                        menuItem2 = menuItem;
                        bVar2.Y(menuItem2, restaurant, Boolean.TRUE, str7, cartServiceB3);
                    }
                    charSequence = null;
                    cartService2 = cartServiceB;
                    str2 = str6;
                    str3 = "impression-progressive-customization";
                    bVar = bVar2;
                } else {
                    menuItem2 = menuItem;
                    charSequence = null;
                    cartService2 = cartServiceB;
                    str5 = MenuItem.NON_VEG;
                    str2 = str6;
                    if (!this.f51313e.b.b) {
                        zJ = cartServiceB3.getCart().J(menuItem2);
                    } else if (cartServiceB3.getDineoutCart() == null || ((in.swiggy.android.docart.cart.a) cartServiceB3.getDineoutCart()).e(menuItem2) <= 0) {
                        zJ = false;
                    }
                    if (H(menuItem) && zJ) {
                        Y(menuItem2, restaurant, Boolean.TRUE, str7, cartServiceB3);
                    } else {
                        if (Z(menuItem2, cartServiceB3)) {
                            Y(menuItem2, restaurant, Boolean.FALSE, str7, cartServiceB3);
                            menuItem2 = menuItem;
                        } else {
                            String str11 = V2CustomizationHalfFragment.i2;
                            V2CustomizationHalfFragment v2CustomizationHalfFragmentH = in.swiggy.android.commonapp.navigator.a.h(menuItem, null, restaurant, false, cartServiceB3, this, false, false, this.q, this.n, null, str7, false, ThemeType.LIGHT);
                            if (e0Var != null) {
                                v2CustomizationHalfFragmentH.d2 = e0Var;
                            }
                            bVar = this;
                            menuItem2 = menuItem;
                            v2CustomizationHalfFragmentH.g2 = new a(this, menuItem, restaurant, cartServiceB3, 2);
                            in.swiggy.android.dodineoutwidgets.di.a.M(v2CustomizationHalfFragmentH, bVar.f51320l.getSupportFragmentManager(), str8, false);
                        }
                        str3 = "impression-normal-customization";
                    }
                    bVar = this;
                    str3 = "impression-normal-customization";
                }
                String str12 = str3;
                boolean zE0 = com.bumptech.glide.d.e0(charSequence);
                in.swiggy.android.analytics.interfaces.a aVar = bVar.f51310a;
                if (zE0) {
                    bVar.f51310a.a(aVar.f(9999, str2 != null ? str2 : "menu", str12, menuItem2.mId, null));
                } else {
                    bVar.f51310a.a(aVar.t(str2 != null ? str2 : "menu", str12, menuItem2.mId, 9999));
                }
            }
            cartService = cartService2;
        } else {
            bVar = this;
            menuItem2 = menuItem;
            str5 = MenuItem.NON_VEG;
            if (restaurant.enableBulkEditQuantity) {
                MenuItemInCart menuItemInCart2 = new MenuItemInCart();
                menuItemInCart2.v(menuItem2);
                String str13 = str6 != null ? str6 : "-";
                ThemeType themeType = ThemeType.LIGHT;
                IndividualItemsBottomSheet.f2.getClass();
                IndividualItemsBottomSheet individualItemsBottomSheetY = in.swiggy.android.commonapp.navigator.e.y(restaurant, menuItem2, str13, false, menuItemInCart2, false, MenuItem.NON_VEG, themeType);
                cartService = cartServiceB;
                individualItemsBottomSheetY.F1(new e(bVar.p, cartService), bVar.q);
                in.swiggy.android.dodineoutwidgets.di.a.M(individualItemsBottomSheetY, bVar.f51320l.getSupportFragmentManager(), "IndividualItemsBottomSheet", false);
            } else {
                cartService = cartServiceB;
                if (cartService.getCart().a() <= 0) {
                    cartService.getCart().h(m0.d(restaurant));
                }
                bVar.S(cartService);
                cartService.incrementQuantityForMenuItem(menuItem2);
                cartService.getCart().x(cartService.getCart().K());
                String str14 = restaurant.mId;
                cartService.saveDefaultCart();
                if (e0Var != null) {
                    e0Var.run();
                }
                bVar.b.t(menuItem2, str14, cartService.getCart() != null ? cartService.getCart().K().getCartSourceFlowType() : null);
            }
        }
        bVar.r = str5;
        bVar.b.s(menuItem2, cartService.getCart());
    }

    public final void E(CartService cartService) {
        ICartServiceProvider iCartServiceProvider = this.f51316h;
        if (iCartServiceProvider != null) {
            iCartServiceProvider.removeAdditionalContextKeys(Q(cartService), Collections.singleton("on_premise_fulfilment_order"));
            if (cartService.getCart() != null) {
                com.bumptech.glide.f.k(cartService.getCart().g0());
                return;
            }
            return;
        }
        if (cartService.getCart() instanceof in.swiggy.android.repositories.cart.impl.a) {
            in.swiggy.android.repositories.cart.impl.a aVar = (in.swiggy.android.repositories.cart.impl.a) cartService.getCart();
            in.swiggy.android.tejas.oldapi.models.cart.c cVar = aVar.f62754a.K;
            if (cVar == null || cVar.getAdditionalContext() == null) {
                return;
            }
            Map additionalContext = aVar.f62754a.K.getAdditionalContext();
            if (additionalContext.containsKey("on_premise_fulfilment_order")) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(additionalContext);
                linkedHashMap.remove("on_premise_fulfilment_order");
                in.swiggy.android.tejas.oldapi.models.cart.c cVar2 = aVar.f62754a.K;
                if (linkedHashMap.isEmpty()) {
                    linkedHashMap = null;
                }
                cVar2.f(linkedHashMap);
                cartService.saveDefaultCart();
                com.bumptech.glide.f.k(cartService.getCart().g0());
            }
        }
    }

    public final void F(CartService cartService) {
        ICartServiceProvider iCartServiceProvider = this.f51316h;
        if (iCartServiceProvider != null) {
            iCartServiceProvider.removeAdditionalContextKeys(Q(cartService), Collections.singleton("moviebeam"));
            return;
        }
        if (cartService.getCart() instanceof in.swiggy.android.repositories.cart.impl.a) {
            in.swiggy.android.repositories.cart.impl.a aVar = (in.swiggy.android.repositories.cart.impl.a) cartService.getCart();
            in.swiggy.android.tejas.oldapi.models.cart.c cVar = aVar.f62754a.K;
            if (cVar == null || cVar.getAdditionalContext() == null) {
                return;
            }
            Map additionalContext = aVar.f62754a.K.getAdditionalContext();
            if (additionalContext.containsKey("moviebeam")) {
                HashMap map = new HashMap(additionalContext);
                map.remove("moviebeam");
                in.swiggy.android.tejas.oldapi.models.cart.c cVar2 = aVar.f62754a.K;
                if (map.isEmpty()) {
                    map = null;
                }
                cVar2.f(map);
                cartService.saveDefaultCart();
            }
        }
    }

    public final void G(Restaurant restaurant) {
        String str;
        ICartServiceProvider iCartServiceProvider;
        if (this.o == CartRoutingMode.PROVIDED_CART_ONLY) {
            return;
        }
        f fVar = this.f51313e;
        if ((fVar != null && fVar.b.b) || restaurant == null || (str = restaurant.mId) == null || str.trim().isEmpty() || (iCartServiceProvider = this.f51316h) == null) {
            return;
        }
        iCartServiceProvider.clearSiblingRestaurantCartsForMro(new CartServiceProviderContext(restaurant.mId.trim(), ""), restaurant.parentId);
    }

    public final boolean H(MenuItem menuItem) {
        boolean z = false;
        if (!menuItem.customisationCategory.isEmpty()) {
            CustomisationCategory customisationCategory = menuItem.customisationCategory.get(0);
            if (customisationCategory.getData() != null) {
                Iterator it = customisationCategory.getData().iterator();
                while (it.hasNext()) {
                    if (((DishCustomisation) it.next()).getIsAvailable()) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public final MroCartEntry I(Restaurant restaurant) {
        String str;
        ICartServiceProvider iCartServiceProvider;
        if (this.o == CartRoutingMode.PROVIDED_CART_ONLY) {
            return null;
        }
        f fVar = this.f51313e;
        if ((fVar != null && fVar.b.b) || restaurant == null || (str = restaurant.mId) == null || str.trim().isEmpty() || (iCartServiceProvider = this.f51316h) == null) {
            return null;
        }
        return iCartServiceProvider.getCartLimitReplacementEntry(new CartServiceProviderContext(restaurant.mId.trim(), ""));
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final CartService B(Restaurant restaurant) {
        String str;
        ICartServiceProvider iCartServiceProvider;
        if (this.o == CartRoutingMode.PROVIDED_CART_ONLY) {
            return K();
        }
        f fVar = this.f51313e;
        if (fVar != null && fVar.b.b) {
            return K();
        }
        if (restaurant == null || (str = restaurant.mId) == null || str.trim().isEmpty() || (iCartServiceProvider = this.f51316h) == null) {
            return K();
        }
        CartService cartServiceD = D(iCartServiceProvider.getCartService(new CartServiceProviderContext(restaurant.mId.trim(), "")));
        return cartServiceD != null ? cartServiceD : K();
    }

    public final CartService K() {
        CartService cartServiceD;
        f fVar = this.f51313e;
        if (fVar != null && (this.o == CartRoutingMode.PROVIDED_CART_ONLY || fVar.b.b)) {
            ICartService iCartService = fVar.f30324a;
            if (iCartService == null) {
                iCartService = null;
            }
            CartService cartServiceD2 = D(iCartService);
            if (cartServiceD2 != null) {
                return cartServiceD2;
            }
        }
        ICartServiceProvider iCartServiceProvider = this.f51316h;
        if (iCartServiceProvider != null && (cartServiceD = D(iCartServiceProvider.getCartService(new CartServiceProviderContext("", "")))) != null) {
            return cartServiceD;
        }
        defpackage.e.f("CartCommunicationService requires CartService fallback");
        return null;
    }

    public final void N(MenuItem menuItem, Restaurant restaurant, MenuComboItem menuComboItem, String str) {
        CartService cartServiceB = B(restaurant);
        this.f51321m = false;
        in.swiggy.android.constants.f.f39056d.clear();
        cartServiceB.wipe();
        this.f51315g.b();
        cartServiceB.subscribeToFlushCart().onNext(Boolean.TRUE);
        cartServiceB.switchCart(CartType.REGULAR);
        if (menuItem != null) {
            A(menuItem, restaurant, str, null);
        } else {
            d(menuComboItem, restaurant, str);
        }
    }

    public final boolean P() {
        String string = this.f51311c.getString("active_group_cart_id", "");
        String string2 = this.f51311c.getString("active_group_cart_restaurant_id", "");
        if (string == null || string.isEmpty() || string2 == null || string2.isEmpty()) {
            return false;
        }
        m mVar = this.f51317i;
        return (mVar.f84534j.b || mVar.f84531g.b.b) ? false : true;
    }

    public final void R(String str, String str2, boolean z) {
        in.swiggy.android.analytics.interfaces.a aVar = this.f51310a;
        String str3 = this.n;
        if (str3 == null || str3.trim().isEmpty()) {
            str3 = "menu";
        }
        in.swiggy.android.analytics.gtm.c cVarT = aVar.t(str3, str, str2, 9999);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f51310a;
        if (z) {
            aVar2.a(cVarT);
        } else {
            aVar2.d(cVarT);
        }
    }

    public final void S(CartService cartService) {
        String strF = com.bumptech.glide.f.F((cartService.getCart() == null || cartService.getCart().g0() == null) ? "" : cartService.getCart().g0().trim());
        if (strF == null || strF.isEmpty()) {
            E(cartService);
            return;
        }
        ICartServiceProvider iCartServiceProvider = this.f51316h;
        if (iCartServiceProvider != null) {
            iCartServiceProvider.mergeAdditionalContext(Q(cartService), com.airbnb.lottie.compose.a.t("on_premise_fulfilment_order", strF));
            return;
        }
        if (cartService.getCart() instanceof in.swiggy.android.repositories.cart.impl.a) {
            in.swiggy.android.repositories.cart.impl.a aVar = (in.swiggy.android.repositories.cart.impl.a) cartService.getCart();
            in.swiggy.android.repositories.cart.data.a aVar2 = aVar.f62754a;
            if (aVar2.K == null) {
                aVar2.K = new in.swiggy.android.tejas.oldapi.models.cart.c();
            }
            Map additionalContext = aVar.f62754a.K.getAdditionalContext();
            LinkedHashMap linkedHashMap = additionalContext == null ? new LinkedHashMap() : new LinkedHashMap(additionalContext);
            linkedHashMap.put("on_premise_fulfilment_order", strF);
            aVar.f62754a.K.f(linkedHashMap);
        }
    }

    public final void T() {
        this.f51321m = true;
        in.swiggy.android.mvvm.services.m mVar = this.f51320l;
        if (mVar == null || mVar.i0() == null) {
            this.f51321m = false;
        } else {
            this.f51320l.i0().postDelayed(new in.swiggy.android.commonsui.swipeslider.e(this, 26), 700L);
        }
    }

    public final void U(MenuItem menuItem, Restaurant restaurant, MenuComboItem menuComboItem, String str) {
        in.swiggy.android.mvvm.services.m mVar;
        if (this.f51321m || (mVar = this.f51320l) == null || mVar.getActivity() == null) {
            return;
        }
        CartService cartServiceB = B(restaurant);
        T();
        CustomDialogV4 customDialogV4L = in.swiggy.android.commonsui.ui.fragment.e.L(this.f51320l.getF30397e().getString(in.swiggy.android.foodcartcommons.f.another_restaurant_has_cart_title), this.f51320l.getActivity().getString(in.swiggy.android.foodcartcommons.f.another_restaurant_has_cart_description, cartServiceB.getCart().o().f(), restaurant.mName), "Replace", "No", false, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(((in.swiggy.android.dependencyconfig.d) this.f51312d).a()), false, null);
        try {
            in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4L, this.f51320l.getSupportFragmentManager(), "dialog", false);
            customDialogV4L.Q = new k(this, menuItem, restaurant, menuComboItem, str);
        } catch (Exception e2) {
            w.l("b", e2);
        }
    }

    public final void V(MenuItem menuItem, Restaurant restaurant, MenuComboItem menuComboItem, String str, MroCartEntry mroCartEntry) {
        in.swiggy.android.mvvm.services.m mVar;
        if (this.f51321m || (mVar = this.f51320l) == null || mVar.getActivity() == null || restaurant == null) {
            return;
        }
        T();
        ThemeType themeTypeU = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(((in.swiggy.android.dependencyconfig.d) this.f51312d).a());
        String strF0 = mroCartEntry.getCart().f0();
        int maxActiveCarts = this.f51316h.getScopeConfig(mroCartEntry.getContext().getScope()).getMaxActiveCarts();
        String string = this.f51320l.getF30397e().getString(in.swiggy.android.mrocrouton.f.mro_dialog_yes);
        String string2 = this.f51320l.getF30397e().getString(in.swiggy.android.mrocrouton.f.mro_dialog_no);
        Context context = this.f51320l.getF30397e();
        int i2 = in.swiggy.android.mrocrouton.f.mro_max_cart_title;
        String str2 = restaurant.mName;
        if (strF0 == null) {
            strF0 = "";
        }
        CustomDialogV4 customDialogV4L = in.swiggy.android.commonsui.ui.fragment.e.L(context.getString(i2, str2, strF0), null, string, string2, false, themeTypeU, false, null);
        customDialogV4L.y1(TextUtils.expandTemplate(this.f51320l.getActivity().getText(in.swiggy.android.mrocrouton.f.mro_max_cart_message), String.valueOf(maxActiveCarts)));
        try {
            customDialogV4L.show(this.f51320l.getSupportFragmentManager(), "dialog");
            R("impression-max-cart-reached", "-", true);
            customDialogV4L.Q = new androidx.constraintlayout.core.motion.utils.f(this, string, menuItem, restaurant, menuComboItem, str, mroCartEntry, string2);
        } catch (Exception e2) {
            w.l("b", e2);
        }
    }

    public final void W(MenuItem menuItem, Restaurant restaurant, MenuComboItem menuComboItem, String str, e0 e0Var, List list) {
        in.swiggy.android.mvvm.services.m mVar;
        if (this.f51321m || (mVar = this.f51320l) == null || mVar.getActivity() == null || restaurant == null) {
            return;
        }
        T();
        CustomDialogV4 customDialogV4L = in.swiggy.android.commonsui.ui.fragment.e.L(this.f51320l.getF30397e().getString(in.swiggy.android.foodcartcommons.f.cinepolis_clear_previous_carts_title), this.f51320l.getActivity().getString(in.swiggy.android.foodcartcommons.f.cinepolis_clear_previous_carts_description, restaurant.mName), this.f51320l.getF30397e().getString(in.swiggy.android.foodcartcommons.f.yes_capitalize), this.f51320l.getF30397e().getString(in.swiggy.android.foodcartcommons.f.no_capitalize), false, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(((in.swiggy.android.dependencyconfig.d) this.f51312d).a()), false, null);
        try {
            customDialogV4L.show(this.f51320l.getSupportFragmentManager(), "dialog");
            customDialogV4L.Q = new r(this, menuItem, restaurant, menuComboItem, str, e0Var, list);
        } catch (Exception e2) {
            w.l("b", e2);
        }
    }

    public final void X(MenuItem menuItem, MenuComboItem menuComboItem, Restaurant restaurant) {
        if (this.f51321m) {
            return;
        }
        String string = this.f51311c.getString("active_group_cart_restaurant_name", "");
        if (string == null || string.trim().isEmpty()) {
            string = this.f51320l.getF30397e().getString(in.swiggy.android.foodcartcommons.f.group_order_restaurant_fallback);
        }
        T();
        CustomDialogV4 customDialogV4L = in.swiggy.android.commonsui.ui.fragment.e.L(this.f51320l.getF30397e().getString(in.swiggy.android.foodcartcommons.f.group_order_replace_cart_title), this.f51320l.getActivity().getString(in.swiggy.android.foodcartcommons.f.group_order_replace_cart_body, string, restaurant.mName), this.f51320l.getF30397e().getString(in.swiggy.android.foodcartcommons.f.yes_capitalize), this.f51320l.getF30397e().getString(in.swiggy.android.foodcartcommons.f.no_capitalize), false, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(((in.swiggy.android.dependencyconfig.d) this.f51312d).a()), false, null);
        try {
            customDialogV4L.show(this.f51320l.getSupportFragmentManager(), "group_order_replace_dialog");
            in.swiggy.android.feature.featureFlags.v2.validation.c cVar = this.f51318j;
            if (cVar != null) {
                String str = restaurant.mId;
                cVar.c(str != null ? str.trim() : "", this.f51311c.getString("active_group_cart_id", ""), this.f51311c.getString("active_group_cart_restaurant_id", ""), string);
            }
            customDialogV4L.Q = new in.swiggy.android.accounts.fragmentservices.impl.e(this, menuItem, restaurant, menuComboItem);
        } catch (Exception e2) {
            w.l("b", e2);
        }
    }

    public final void Y(MenuItem menuItem, Restaurant restaurant, Boolean bool, String str, CartService cartService) {
        String str2 = this.n;
        if (str2 == null) {
            str2 = "-";
        }
        String str3 = str2;
        boolean zBooleanValue = bool.booleanValue();
        ThemeType themeType = ThemeType.LIGHT;
        IndividualItemsBottomSheet.f2.getClass();
        IndividualItemsBottomSheet individualItemsBottomSheetY = in.swiggy.android.commonapp.navigator.e.y(restaurant, menuItem, str3, zBooleanValue, null, false, str, themeType);
        individualItemsBottomSheetY.d2 = new a(this, menuItem, restaurant, cartService, 3);
        individualItemsBottomSheetY.F1(new e(this.p, cartService), this.q);
        in.swiggy.android.dodineoutwidgets.di.a.M(individualItemsBottomSheetY, this.f51320l.getSupportFragmentManager(), "IndividualItemsBottomSheet", false);
    }

    public final boolean Z(MenuItem menuItem, CartService cartService) {
        if (this.f51313e.b.b) {
            if (cartService.getDineoutCart() == null || ((in.swiggy.android.docart.cart.a) cartService.getDineoutCart()).e(menuItem) <= 0) {
                return false;
            }
        } else if (cartService.getCart().p0(menuItem) <= 0) {
            return false;
        }
        return !(this.f51320l.getSupportFragmentManager().findFragmentByTag("IndividualItemsBottomSheet") instanceof IndividualItemsBottomSheet);
    }

    @Override // in.swiggy.android.cartkit.interfaces.a
    public final void a() {
        Map<String, String> mapA;
        Map<String, String> mapA2;
        if (in.swiggy.android.moviebeam.context.b.d() && (mapA = in.swiggy.android.moviebeam.context.b.a()) != null) {
            ICartServiceProvider iCartServiceProvider = this.f51316h;
            if (iCartServiceProvider != null) {
                List<MroCartEntry> activeCartEntries = iCartServiceProvider.getActiveCartEntries();
                if (!activeCartEntries.isEmpty()) {
                    for (MroCartEntry mroCartEntry : activeCartEntries) {
                        if (mroCartEntry.getCart() != null && !mroCartEntry.getCart().isEmpty()) {
                            iCartServiceProvider.mergeAdditionalContext(new CartServiceProviderContext(mroCartEntry.getContext().getRestaurantId(), mroCartEntry.getContext().getScope()), mapA);
                            return;
                        }
                    }
                }
            }
            CartService cartServiceK = K();
            if (in.swiggy.android.moviebeam.context.b.d() && (mapA2 = in.swiggy.android.moviebeam.context.b.a()) != null) {
                if (iCartServiceProvider != null) {
                    iCartServiceProvider.mergeAdditionalContext(Q(cartServiceK), mapA2);
                    return;
                }
                if (cartServiceK.getCart() instanceof in.swiggy.android.repositories.cart.impl.a) {
                    in.swiggy.android.repositories.cart.impl.a aVar = (in.swiggy.android.repositories.cart.impl.a) cartServiceK.getCart();
                    in.swiggy.android.repositories.cart.data.a aVar2 = aVar.f62754a;
                    if (aVar2.K == null) {
                        aVar2.K = new in.swiggy.android.tejas.oldapi.models.cart.c();
                    }
                    aVar.f62754a.K.f(mapA2);
                }
            }
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void b(List list) {
        CartService cartServiceK = K();
        if (cartServiceK.getCart() != null) {
            cartServiceK.getCart().b(list);
            cartServiceK.saveDefaultCart();
        }
    }

    @Override // in.swiggy.android.cartkit.interfaces.a
    public final void c(Map map) {
        ICartServiceProvider iCartServiceProvider = this.f51316h;
        if (iCartServiceProvider != null) {
            String strY = com.bumptech.glide.f.y();
            iCartServiceProvider.setAdditionalContext(strY != null ? new CartServiceProviderContext(strY, "") : Q(K()), map);
            return;
        }
        CartService cartServiceK = K();
        if (cartServiceK.getCart() instanceof in.swiggy.android.repositories.cart.impl.a) {
            in.swiggy.android.repositories.cart.impl.a aVar = (in.swiggy.android.repositories.cart.impl.a) cartServiceK.getCart();
            in.swiggy.android.repositories.cart.data.a aVar2 = aVar.f62754a;
            in.swiggy.android.tejas.oldapi.models.cart.c cVar = aVar2.K;
            if (cVar == null && map == null) {
                return;
            }
            if (cVar == null) {
                aVar2.K = new in.swiggy.android.tejas.oldapi.models.cart.c();
            }
            aVar.f62754a.K.f(map);
            cartServiceK.saveDefaultCart();
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void d(MenuComboItem menuComboItem, Restaurant restaurant, String str) {
        Restaurant restaurantL = L(menuComboItem, restaurant);
        if (restaurantL == null) {
            return;
        }
        G(restaurantL);
        String str2 = restaurantL.mId;
        ICartServiceProvider iCartServiceProvider = this.f51316h;
        List listE = in.swiggy.android.instamart_widgets.di.b.E(iCartServiceProvider, str2);
        if (!listE.isEmpty()) {
            W(null, restaurantL, menuComboItem, str, null, listE);
            return;
        }
        MroCartEntry mroCartEntryG = in.swiggy.android.instamart_widgets.di.b.G(iCartServiceProvider, restaurantL.mId);
        if (mroCartEntryG != null) {
            V(null, restaurantL, menuComboItem, str, mroCartEntryG);
            return;
        }
        MroCartEntry mroCartEntryI = I(restaurantL);
        if (mroCartEntryI != null) {
            V(null, restaurantL, menuComboItem, str, mroCartEntryI);
            return;
        }
        CartService cartServiceB = B(restaurantL);
        if (cartServiceB.getCart().u() != com.facebook.appevents.f.b) {
            N(null, restaurantL, menuComboItem, MenuItem.NON_VEG);
            return;
        }
        if (cartServiceB.getCart().U(restaurantL.mId)) {
            U(null, restaurantL, menuComboItem, MenuItem.NON_VEG);
            return;
        }
        if (iCartServiceProvider != null && iCartServiceProvider.isMultiCartEnabledForScope("") && P()) {
            X(null, menuComboItem, restaurantL);
            return;
        }
        if (!menuComboItem.isCustomisable()) {
            if (cartServiceB.getCart().a() <= 0) {
                cartServiceB.getCart().h(m0.d(restaurantL));
            }
            cartServiceB.increaseQuantityForComboItem(menuComboItem);
            S(cartServiceB);
            cartServiceB.getCart().x(cartServiceB.getCart().K());
        } else if (this.f51320l.getSupportFragmentManager().findFragmentByTag("ComboCustomisationBottomSheet") == null) {
            in.swiggy.android.commonapp.navigator.d dVar = ComboCustomisationBottomSheet.d2;
            e eVar = new e(this, cartServiceB);
            d dVar2 = this.q;
            dVar.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.d.p(menuComboItem, restaurantL, eVar, dVar2, true), this.f51320l.getSupportFragmentManager(), "ComboCustomisationBottomSheet", false);
        }
        Iterator<ListingMenuItem> it = menuComboItem.getItems().iterator();
        while (it.hasNext()) {
            this.b.s(it.next().getMenuItem(), cartServiceB.getCart());
        }
        cartServiceB.getCart().l0(Boolean.valueOf(com.facebook.appevents.f.b));
        cartServiceB.saveDefaultCart();
        Iterator<ListingMenuItem> it2 = menuComboItem.getItems().iterator();
        while (it2.hasNext()) {
            this.b.t(it2.next().getMenuItem(), restaurantL.mId, cartServiceB.getCart() != null ? cartServiceB.getCart().K().getCartSourceFlowType() : null);
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void e(MenuItem menuItem, Restaurant restaurant, String str) {
        CartService cartServiceB = B(restaurant);
        if (menuItem.y()) {
            if (cartServiceB.getCart().p0(menuItem) > 1) {
                if (this.q != null) {
                    Y(menuItem, restaurant, Boolean.FALSE, str, B(restaurant));
                }
            } else if (restaurant.enableBulkEditQuantity) {
                Y(menuItem, restaurant, Boolean.FALSE, str, B(restaurant));
            } else {
                cartServiceB.decrementQuantityForMenuItemFromCart(cartServiceB.getCart().O(menuItem));
            }
        } else if (restaurant.enableBulkEditQuantity) {
            Y(menuItem, restaurant, Boolean.FALSE, str, B(restaurant));
        } else {
            cartServiceB.decrementQuantityForMenuItem(menuItem);
        }
        cartServiceB.saveDefaultCart();
        if (cartServiceB.getCart() == null || !cartServiceB.getCart().isEmpty()) {
            return;
        }
        if (in.swiggy.android.moviebeam.context.b.d()) {
            F(cartServiceB);
        }
        E(cartServiceB);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void g(MenuComboItem menuComboItem, Restaurant restaurant, String str) {
        Restaurant restaurantL = L(menuComboItem, restaurant);
        if (restaurantL == null) {
            return;
        }
        CartService cartServiceB = B(restaurantL);
        if (!menuComboItem.isCustomisable() || cartServiceB.getCart().A(menuComboItem) <= 1) {
            cartServiceB.decreaseQuantityForComboItem(menuComboItem);
        } else if (this.f51320l.getSupportFragmentManager().findFragmentByTag("ComboCustomisationBottomSheet") == null) {
            in.swiggy.android.commonapp.navigator.d dVar = ComboCustomisationBottomSheet.d2;
            e eVar = new e(this, cartServiceB);
            d dVar2 = this.q;
            dVar.getClass();
            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.commonapp.navigator.d.p(menuComboItem, restaurantL, eVar, dVar2, false), this.f51320l.getSupportFragmentManager(), "ComboCustomisationBottomSheet", false);
        }
        cartServiceB.saveDefaultCart();
    }

    @Override // in.swiggy.android.cartkit.interfaces.a
    public final void h(Map map) {
        String strY = com.bumptech.glide.f.y();
        if (strY == null) {
            return;
        }
        String str = map == null ? null : (String) map.get("on_premise_fulfilment_order");
        if (str == null || str.isEmpty()) {
            ICartServiceProvider iCartServiceProvider = this.f51316h;
            if (iCartServiceProvider != null) {
                iCartServiceProvider.removeAdditionalContextKeys(new CartServiceProviderContext(strY, ""), Collections.singleton("on_premise_fulfilment_order"));
            }
            com.bumptech.glide.f.f15026i = null;
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void j(MenuItem menuItem, Restaurant restaurant, String str) {
        A(menuItem, restaurant, str, null);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final List k(MenuComboItem menuComboItem) {
        Restaurant restaurantM = M(menuComboItem);
        return restaurantM == null ? Collections.EMPTY_LIST : B(restaurantM).getComboItemsInCartForComboItem(menuComboItem);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void l(MenuItem menuItem, int i2, HashMap map, Map map2, String str, Restaurant restaurant, double d2) {
        CartService cartServiceB = B(restaurant);
        if (cartServiceB.getCart().a() <= 0 && restaurant != null) {
            cartServiceB.getCart().h(m0.d(restaurant));
        }
        S(cartServiceB);
        cartServiceB.updateCompoundMenuItem(menuItem, i2, map, map2, str, d2);
        s();
        cartServiceB.getCart().x(cartServiceB.getCart().K());
        cartServiceB.saveDefaultCart();
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void m(String str) {
        CartService cartServiceK = K();
        if (cartServiceK.getCart() != null) {
            cartServiceK.getCart().z(str);
            cartServiceK.saveDefaultCart();
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void n(MenuItemInCart menuItemInCart, e0 e0Var, String str, Restaurant restaurant) {
        String str2;
        b bVar = this;
        if (menuItemInCart.m() != null) {
            CartService cartServiceB = bVar.B(restaurant);
            boolean zX = menuItemInCart.m().x();
            String str3 = s;
            if (zX) {
                int i2 = 3;
                if (bVar.f51319k.b) {
                    String str4 = SingleStepCustomizationFragment.i2;
                    SingleStepCustomizationFragment singleStepCustomizationFragmentF = in.swiggy.android.commonapp.navigator.e.f(menuItemInCart, null, restaurant, true, true, true, cartServiceB, bVar, false, true, bVar.q, bVar.n, str, MenuItem.NON_VEG, false, ThemeType.LIGHT);
                    bVar = bVar;
                    singleStepCustomizationFragmentF.d2 = new in.swiggy.android.customisationsheets.sheets.ui.f(e0Var, 3);
                    in.swiggy.android.dodineoutwidgets.di.a.M(singleStepCustomizationFragmentF, bVar.f51320l.getSupportFragmentManager(), str3, false);
                } else {
                    String str5 = V2ProgressiveCustomizationFragment.g2;
                    V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragmentQ = in.swiggy.android.commonapp.navigator.d.q(menuItemInCart, null, restaurant, true, true, true, cartServiceB, bVar, false, true, bVar.q, bVar.n, null, MenuItem.NON_VEG);
                    bVar = bVar;
                    v2ProgressiveCustomizationFragmentQ.d2 = new in.swiggy.android.customisationsheets.sheets.ui.f(e0Var, i2);
                    in.swiggy.android.dodineoutwidgets.di.a.M(v2ProgressiveCustomizationFragmentQ, bVar.f51320l.getSupportFragmentManager(), str3, false);
                }
                str2 = "impression-progressive-customization";
            } else {
                String str6 = V2CustomizationHalfFragment.i2;
                V2CustomizationHalfFragment v2CustomizationHalfFragmentH = in.swiggy.android.commonapp.navigator.a.h(null, menuItemInCart, restaurant, true, cartServiceB, bVar, false, true, bVar.q, bVar.n, str, MenuItem.NON_VEG, false, ThemeType.LIGHT);
                v2CustomizationHalfFragmentH.d2 = e0Var;
                in.swiggy.android.dodineoutwidgets.di.a.M(v2CustomizationHalfFragmentH, bVar.f51320l.getSupportFragmentManager(), str3, false);
                str2 = "impression-normal-customization";
            }
            bVar.f51310a.a(bVar.f51310a.t("checkout", str2, menuItemInCart.m().mId, 9999));
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void o(MenuItemInCart menuItemInCart, String str, e0 e0Var, String str2, Restaurant restaurant) {
        String str3;
        b bVar = this;
        if (menuItemInCart == null || menuItemInCart.m() == null) {
            return;
        }
        CartService cartServiceB = bVar.B(restaurant);
        boolean zX = menuItemInCart.m().x();
        String str4 = s;
        if (zX) {
            if (bVar.f51319k.b) {
                String str5 = SingleStepCustomizationFragment.i2;
                SingleStepCustomizationFragment singleStepCustomizationFragmentF = in.swiggy.android.commonapp.navigator.e.f(menuItemInCart, null, restaurant, true, true, true, cartServiceB, bVar, false, false, bVar.q, bVar.n, str, str2, false, ThemeType.LIGHT);
                bVar = bVar;
                singleStepCustomizationFragmentF.d2 = e0Var;
                in.swiggy.android.dodineoutwidgets.di.a.M(singleStepCustomizationFragmentF, bVar.f51320l.getSupportFragmentManager(), str4, false);
            } else {
                String str6 = V2ProgressiveCustomizationFragment.g2;
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragmentQ = in.swiggy.android.commonapp.navigator.d.q(menuItemInCart, null, restaurant, true, true, true, cartServiceB, this, false, false, bVar.q, bVar.n, str, str2);
                bVar = this;
                v2ProgressiveCustomizationFragmentQ.d2 = e0Var;
                in.swiggy.android.dodineoutwidgets.di.a.M(v2ProgressiveCustomizationFragmentQ, bVar.f51320l.getSupportFragmentManager(), str4, false);
            }
            str3 = "impression-progressive-customization";
        } else {
            String str7 = V2CustomizationHalfFragment.i2;
            V2CustomizationHalfFragment v2CustomizationHalfFragmentH = in.swiggy.android.commonapp.navigator.a.h(null, menuItemInCart, restaurant, true, cartServiceB, bVar, false, false, bVar.q, bVar.n, str, str2, false, ThemeType.LIGHT);
            v2CustomizationHalfFragmentH.d2 = new in.swiggy.android.customisationsheets.sheets.ui.f(e0Var, 3);
            in.swiggy.android.dodineoutwidgets.di.a.M(v2CustomizationHalfFragmentH, bVar.f51320l.getSupportFragmentManager(), str4, false);
            str3 = "impression-normal-customization";
        }
        bVar.f51310a.a(bVar.f51310a.t("checkout", str3, menuItemInCart.m().mId, 9999));
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void p(String str) {
        CartService cartServiceK = K();
        if (cartServiceK.getCart() != null) {
            cartServiceK.getCart().g(str);
            cartServiceK.saveDefaultCart();
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void q(MenuItem menuItem, Restaurant restaurant, e0 e0Var, boolean z, String str) {
        MenuItem menuItem2;
        String str2;
        b bVar = this;
        if (menuItem == null || bVar.f51321m) {
            return;
        }
        CartService cartServiceB = bVar.B(restaurant);
        bVar.T();
        bVar.s();
        boolean zX = menuItem.x();
        String str3 = s;
        if (zX) {
            int i2 = 3;
            if (bVar.f51319k.b) {
                String str4 = SingleStepCustomizationFragment.i2;
                SingleStepCustomizationFragment singleStepCustomizationFragmentF = in.swiggy.android.commonapp.navigator.e.f(null, menuItem, restaurant, false, true, true, cartServiceB, bVar, z, false, bVar.q, bVar.n, null, str, false, ThemeType.LIGHT);
                bVar = bVar;
                singleStepCustomizationFragmentF.d2 = new in.swiggy.android.customisationsheets.sheets.ui.f(e0Var, 3);
                in.swiggy.android.dodineoutwidgets.di.a.M(singleStepCustomizationFragmentF, bVar.f51320l.getSupportFragmentManager(), str3, false);
            } else {
                String str5 = V2ProgressiveCustomizationFragment.g2;
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragmentQ = in.swiggy.android.commonapp.navigator.d.q(null, menuItem, restaurant, false, true, true, cartServiceB, this, z, false, bVar.q, bVar.n, null, str);
                bVar = this;
                v2ProgressiveCustomizationFragmentQ.d2 = new in.swiggy.android.customisationsheets.sheets.ui.f(e0Var, i2);
                in.swiggy.android.dodineoutwidgets.di.a.M(v2ProgressiveCustomizationFragmentQ, bVar.f51320l.getSupportFragmentManager(), str3, false);
            }
            str2 = "impression-progressive-customization";
            menuItem2 = menuItem;
        } else {
            String str6 = V2CustomizationHalfFragment.i2;
            menuItem2 = menuItem;
            V2CustomizationHalfFragment v2CustomizationHalfFragmentH = in.swiggy.android.commonapp.navigator.a.h(menuItem2, null, restaurant, false, cartServiceB, bVar, true, false, bVar.q, bVar.n, null, str, false, ThemeType.LIGHT);
            v2CustomizationHalfFragmentH.d2 = e0Var;
            in.swiggy.android.dodineoutwidgets.di.a.M(v2CustomizationHalfFragmentH, bVar.f51320l.getSupportFragmentManager(), str3, false);
            str2 = "impression-normal-customization";
        }
        boolean zE0 = com.bumptech.glide.d.e0(null);
        in.swiggy.android.analytics.interfaces.a aVar = bVar.f51310a;
        String str7 = bVar.n;
        if (zE0) {
            bVar.f51310a.a(aVar.f(9999, str7 != null ? str7 : "menu", str2, menuItem2.mId, null));
        } else {
            bVar.f51310a.a(aVar.t(str7 != null ? str7 : "menu", str2, menuItem2.mId, 9999));
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final ICartService r() {
        return K();
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void s() {
        AppCompatDialogFragment appCompatDialogFragment;
        in.swiggy.android.mvvm.services.m mVar = this.f51320l;
        if (mVar == null || mVar.getActivity() == null || this.f51320l.getSupportFragmentManager() == null || (appCompatDialogFragment = (AppCompatDialogFragment) this.f51320l.getSupportFragmentManager().findFragmentByTag(s)) == null) {
            return;
        }
        appCompatDialogFragment.dismiss();
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void t(ComboItemInCart comboItemInCart, int i2) {
        Restaurant restaurantM = comboItemInCart != null ? M(comboItemInCart.getItem()) : null;
        if (restaurantM == null) {
            return;
        }
        B(restaurantM).updateComboItemInCart(comboItemInCart, i2);
    }

    @Override // in.swiggy.android.cartkit.interfaces.a
    public final void u() {
        this.f51320l.L0();
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void updateCartWithMenuComboItem(ComboItemInCart comboItemInCart, MenuComboItem menuComboItem, int i2) {
        Restaurant restaurantM = M(menuComboItem);
        if (restaurantM == null) {
            return;
        }
        CartService cartServiceB = B(restaurantM);
        if (i2 > 0 && cartServiceB.getCart().a() <= 0) {
            cartServiceB.getCart().h(m0.d(restaurantM));
        }
        cartServiceB.updateCartWithMenuComboItem(comboItemInCart, menuComboItem, i2);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void v(Boolean bool, MenuItem menuItem, Restaurant restaurant) {
    }

    @Override // in.swiggy.android.cartkit.interfaces.a
    public final void w() {
        F(K());
    }

    @Override // in.swiggy.android.cartkit.interfaces.a
    public final void y() {
        this.f51320l = null;
        this.q = null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0094  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:45:0x0139  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void z(MenuItemInCart menuItemInCart, Restaurant restaurant, e0 e0Var) {
        CartService cartServiceD;
        MenuItem menuItemM;
        MenuItemInCart menuItemInCart2;
        CartService cartServiceD2;
        CartService cartService;
        boolean z;
        String str;
        MenuItem menuItem;
        b bVar = this;
        if (menuItemInCart.m() == null || bVar.f51321m) {
            return;
        }
        bVar.s();
        MenuItem menuItemM2 = menuItemInCart.m();
        if (!O(restaurant)) {
            cartServiceD = null;
            ICartServiceProvider iCartServiceProvider = bVar.f51316h;
            if (iCartServiceProvider != null && (menuItemM = menuItemInCart.m()) != null) {
                String str2 = menuItemM.mRestaurantId;
                if (str2 == null || str2.trim().isEmpty()) {
                    Iterator<MroCartEntry> it = iCartServiceProvider.getActiveCartEntries().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            MroCartEntry next = it.next();
                            if (next.getCart() != null) {
                                menuItemInCart2 = menuItemInCart;
                                if (next.getCart().d0(menuItemInCart2) && (cartServiceD2 = D(next.getCartService())) != null) {
                                    cartServiceD = cartServiceD2;
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    cartServiceD = D(iCartServiceProvider.getCartService(new CartServiceProviderContext(menuItemM.mRestaurantId.trim(), "")));
                }
            }
            cartService = cartServiceD;
            if (cartService == null) {
                return;
            }
            z = bVar.f51319k.b;
            str = s;
            if (z || !menuItemM2.x()) {
                menuItem = menuItemM2;
                if (menuItem.x()) {
                    String str3 = V2ProgressiveCustomizationFragment.g2;
                    d dVar = bVar.q;
                    V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment = new V2ProgressiveCustomizationFragment();
                    v2ProgressiveCustomizationFragment.H1(true, false, true, true);
                    Bundle bundle = new Bundle();
                    bundle.putString(V2ProgressiveCustomizationFragment.j2, s.x(restaurant).toString());
                    bundle.putBoolean(V2ProgressiveCustomizationFragment.k2, true);
                    bundle.putBoolean("shouldNotRepeatViewForWebCart", true);
                    bundle.putBoolean(V2ProgressiveCustomizationFragment.i2, false);
                    bundle.putString(V2ProgressiveCustomizationFragment.n2, MenuItem.NON_VEG);
                    bundle.putString(V2ProgressiveCustomizationFragment.h2, menuItemInCart.toString());
                    v2ProgressiveCustomizationFragment.Z1 = bundle;
                    v2ProgressiveCustomizationFragment.a2 = cartService;
                    v2ProgressiveCustomizationFragment.b2 = bVar;
                    v2ProgressiveCustomizationFragment.c2 = dVar;
                    v2ProgressiveCustomizationFragment.d2 = e0Var;
                    in.swiggy.android.dodineoutwidgets.di.a.M(v2ProgressiveCustomizationFragment, bVar.f51320l.getSupportFragmentManager(), str, false);
                } else {
                    String str4 = V2CustomizationHalfFragment.i2;
                    V2CustomizationHalfFragment v2CustomizationHalfFragmentH = in.swiggy.android.commonapp.navigator.a.h(null, menuItemInCart, restaurant, false, cartService, bVar, true, true, bVar.q, bVar.n, null, MenuItem.NON_VEG, true, ThemeType.LIGHT);
                    v2CustomizationHalfFragmentH.d2 = e0Var;
                    in.swiggy.android.dodineoutwidgets.di.a.M(v2CustomizationHalfFragmentH, bVar.f51320l.getSupportFragmentManager(), str, false);
                }
            } else {
                String str5 = SingleStepCustomizationFragment.i2;
                menuItem = menuItemM2;
                SingleStepCustomizationFragment singleStepCustomizationFragmentF = in.swiggy.android.commonapp.navigator.e.f(menuItemInCart2, null, restaurant, false, true, true, cartService, this, true, true, bVar.q, bVar.n, null, MenuItem.NON_VEG, true, ThemeType.LIGHT);
                bVar = this;
                singleStepCustomizationFragmentF.d2 = e0Var;
                in.swiggy.android.dodineoutwidgets.di.a.M(singleStepCustomizationFragmentF, bVar.f51320l.getSupportFragmentManager(), str, false);
            }
            bVar.f51310a.a(bVar.f51310a.t("checkout", "impression-progressive-customization", menuItem.mId, 9999));
        }
        cartServiceD = bVar.B(restaurant);
        menuItemInCart2 = menuItemInCart;
        cartService = cartServiceD;
        if (cartService == null) {
            return;
        }
        z = bVar.f51319k.b;
        str = s;
        if (z) {
            menuItem = menuItemM2;
            if (menuItem.x()) {
                String str6 = V2ProgressiveCustomizationFragment.g2;
                d dVar2 = bVar.q;
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment2 = new V2ProgressiveCustomizationFragment();
                v2ProgressiveCustomizationFragment2.H1(true, false, true, true);
                Bundle bundle2 = new Bundle();
                bundle2.putString(V2ProgressiveCustomizationFragment.j2, s.x(restaurant).toString());
                bundle2.putBoolean(V2ProgressiveCustomizationFragment.k2, true);
                bundle2.putBoolean("shouldNotRepeatViewForWebCart", true);
                bundle2.putBoolean(V2ProgressiveCustomizationFragment.i2, false);
                bundle2.putString(V2ProgressiveCustomizationFragment.n2, MenuItem.NON_VEG);
                bundle2.putString(V2ProgressiveCustomizationFragment.h2, menuItemInCart.toString());
                v2ProgressiveCustomizationFragment2.Z1 = bundle2;
                v2ProgressiveCustomizationFragment2.a2 = cartService;
                v2ProgressiveCustomizationFragment2.b2 = bVar;
                v2ProgressiveCustomizationFragment2.c2 = dVar2;
                v2ProgressiveCustomizationFragment2.d2 = e0Var;
                in.swiggy.android.dodineoutwidgets.di.a.M(v2ProgressiveCustomizationFragment2, bVar.f51320l.getSupportFragmentManager(), str, false);
            } else {
                String str7 = V2CustomizationHalfFragment.i2;
                V2CustomizationHalfFragment v2CustomizationHalfFragmentH2 = in.swiggy.android.commonapp.navigator.a.h(null, menuItemInCart, restaurant, false, cartService, bVar, true, true, bVar.q, bVar.n, null, MenuItem.NON_VEG, true, ThemeType.LIGHT);
                v2CustomizationHalfFragmentH2.d2 = e0Var;
                in.swiggy.android.dodineoutwidgets.di.a.M(v2CustomizationHalfFragmentH2, bVar.f51320l.getSupportFragmentManager(), str, false);
            }
        } else {
            menuItem = menuItemM2;
            if (menuItem.x()) {
                String str8 = V2ProgressiveCustomizationFragment.g2;
                d dVar3 = bVar.q;
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragment3 = new V2ProgressiveCustomizationFragment();
                v2ProgressiveCustomizationFragment3.H1(true, false, true, true);
                Bundle bundle3 = new Bundle();
                bundle3.putString(V2ProgressiveCustomizationFragment.j2, s.x(restaurant).toString());
                bundle3.putBoolean(V2ProgressiveCustomizationFragment.k2, true);
                bundle3.putBoolean("shouldNotRepeatViewForWebCart", true);
                bundle3.putBoolean(V2ProgressiveCustomizationFragment.i2, false);
                bundle3.putString(V2ProgressiveCustomizationFragment.n2, MenuItem.NON_VEG);
                bundle3.putString(V2ProgressiveCustomizationFragment.h2, menuItemInCart.toString());
                v2ProgressiveCustomizationFragment3.Z1 = bundle3;
                v2ProgressiveCustomizationFragment3.a2 = cartService;
                v2ProgressiveCustomizationFragment3.b2 = bVar;
                v2ProgressiveCustomizationFragment3.c2 = dVar3;
                v2ProgressiveCustomizationFragment3.d2 = e0Var;
                in.swiggy.android.dodineoutwidgets.di.a.M(v2ProgressiveCustomizationFragment3, bVar.f51320l.getSupportFragmentManager(), str, false);
            } else {
                String str9 = V2CustomizationHalfFragment.i2;
                V2CustomizationHalfFragment v2CustomizationHalfFragmentH3 = in.swiggy.android.commonapp.navigator.a.h(null, menuItemInCart, restaurant, false, cartService, bVar, true, true, bVar.q, bVar.n, null, MenuItem.NON_VEG, true, ThemeType.LIGHT);
                v2CustomizationHalfFragmentH3.d2 = e0Var;
                in.swiggy.android.dodineoutwidgets.di.a.M(v2CustomizationHalfFragmentH3, bVar.f51320l.getSupportFragmentManager(), str, false);
            }
        }
        bVar.f51310a.a(bVar.f51310a.t("checkout", "impression-progressive-customization", menuItem.mId, 9999));
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void x(MenuItem menuItem, Restaurant restaurant, String str, String str2, in.swiggy.android.customisationsheets.sheets.ui.f fVar) {
    }
}
