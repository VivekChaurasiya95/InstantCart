package in.swiggy.android.mvvm.services;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.core.view.k2;
import androidx.core.view.p0;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dish.customisation.fragments.ComboCustomisationBottomSheet;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.foodcartcommons.services.CartRoutingMode;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.repositories.cart.services.MroCartScopeConfig;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CustomisationCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishCustomisation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import in.swiggy.android.tejas.oldapi.models.cart.b0;
import in.swiggy.android.tejas.oldapi.models.cart.f1;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class g implements in.swiggy.android.cartkit.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f57926a;
    public final in.swiggy.android.analytics.impl.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f57927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.customisationsheets.cart.b f57928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f57929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.f f57930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f57931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.repositories.cart.interfaces.c f57932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ICartServiceProvider f57933i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public j9 f57934j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final WeakReference f57935k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ICartService f57936l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Function1 f57937m;
    public Function1 n;
    public final LinkedHashMap o;
    public in.swiggy.android.repositories.cart.interfaces.f p;
    public in.swiggy.android.feature.featureFlags.v2.validation.c q;
    public boolean r;
    public CartRoutingMode s;
    public String t;
    public in.swiggy.android.apputils.f u;
    public in.swiggy.grouporder.m v;
    public final ObservableBoolean w;
    public final Lazy x;

    public g(AppCompatActivity appCompatActivity, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.analytics.impl.a aVar2, SharedPreferences sharedPreferences, in.swiggy.android.customisationsheets.cart.b bVar, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.commoninterfaces.f fVar, in.swiggy.android.differentialapps.b bVar3, in.swiggy.android.repositories.cart.interfaces.c cVar, ICartServiceProvider iCartServiceProvider) {
        aVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        bVar2.getClass();
        fVar.getClass();
        bVar3.getClass();
        cVar.getClass();
        iCartServiceProvider.getClass();
        this.f57926a = aVar;
        this.b = aVar2;
        this.f57927c = sharedPreferences;
        this.f57928d = bVar;
        this.f57929e = iFeatureFlags;
        this.f57930f = fVar;
        this.f57931g = bVar3;
        this.f57932h = cVar;
        this.f57933i = iCartServiceProvider;
        this.f57935k = new WeakReference(appCompatActivity);
        this.o = new LinkedHashMap();
        this.s = CartRoutingMode.MRO_BY_RESTAURANT;
        ObservableBoolean observableBoolean = new ObservableBoolean(true);
        this.w = observableBoolean;
        this.x = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 12));
        String value = iFeatureFlags.getValue("single_step_item_customization_v2");
        if (!com.facebook.appevents.j.O(value == null ? "true" : value, false)) {
            observableBoolean.f(false);
        } else {
            String value2 = iFeatureFlags.getValue("item_customization_preselect_socialmarker");
            observableBoolean.f(!(value2 == null ? "test" : value2).equals("control"));
        }
    }

    public static final void C(g gVar, MenuItem menuItem, String str, ICartService iCartService) {
        f1 f1VarK;
        in.swiggy.android.analytics.impl.a aVar = gVar.b;
        if (str == null) {
            str = "";
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        aVar.t(menuItem, str, (cart == null || (f1VarK = cart.K()) == null) ? null : f1VarK.getCartSourceFlowType());
    }

    public static in.swiggy.android.repositories.cart.interfaces.b E(ICartService iCartService) {
        in.swiggy.android.repositories.cart.interfaces.b bVar = iCartService instanceof in.swiggy.android.repositories.cart.interfaces.b ? (in.swiggy.android.repositories.cart.interfaces.b) iCartService : null;
        if (bVar != null) {
            return bVar;
        }
        defpackage.e.f("Cart service must implement ICartModifier");
        return null;
    }

    public static Restaurant N(MenuComboItem menuComboItem, Restaurant restaurant) {
        Object next;
        Restaurant restaurant2;
        if (!menuComboItem.getItems().isEmpty()) {
            Iterator<T> it = menuComboItem.getItems().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Q(((ListingMenuItem) next).getRestaurant()));
            ListingMenuItem listingMenuItem = (ListingMenuItem) next;
            if (listingMenuItem != null && (restaurant2 = listingMenuItem.getRestaurant()) != null) {
                return restaurant2;
            }
            if (restaurant != null && Q(restaurant)) {
                return restaurant;
            }
        }
        return null;
    }

    public static boolean Q(Restaurant restaurant) {
        String str = restaurant.mId;
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        return string.length() > 0;
    }

    public static CartServiceProviderContext W(ICartService iCartService) {
        String strG0;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        String string = (cart == null || (strG0 = cart.g0()) == null) ? null : StringsKt.u0(strG0).toString();
        if (string == null) {
            string = "";
        }
        return new CartServiceProviderContext(string, null, 2, null);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void A(MenuItem menuItem, Restaurant restaurant, String str, e0 e0Var) {
        menuItem.getClass();
        str.getClass();
        S(menuItem, restaurant, str, ThemeType.LIGHT, e0Var);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final ICartService B(Restaurant restaurant) {
        return O(restaurant);
    }

    public final synchronized void D(b0 b0Var) {
        Function1 function1;
        b0Var.getClass();
        if (ICartServiceProvider.getScopeConfig$default(this.f57933i, null, 1, null).getScope() == MroCartScope.AIP) {
            in.swiggy.android.repositories.cart.interfaces.f fVar = this.p;
            if (fVar == null) {
                return;
            }
            in.swiggy.android.partialcart.b bVarC = in.swiggy.android.partialcart.f.c(b0Var, this.f57933i, fVar);
            this.o.clear();
            this.o.putAll(bVarC.a());
            String strB = bVarC.b();
            if (strB != null && !StringsKt.T(strB) && (function1 = this.n) != null) {
                function1.invoke(strB);
            }
        }
    }

    public final void F(Restaurant restaurant) {
        String str;
        if (this.f57936l != null || this.s == CartRoutingMode.PROVIDED_CART_ONLY) {
            return;
        }
        if (this.u == null || !M().b.b) {
            String string = (restaurant == null || (str = restaurant.mId) == null) ? null : StringsKt.u0(str).toString();
            if (string == null) {
                string = "";
            }
            if (string.length() == 0) {
                return;
            }
            this.f57933i.clearSiblingRestaurantCartsForMro(new CartServiceProviderContext(string, null, 2, null), restaurant != null ? restaurant.parentId : null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    public final void G(MenuItem menuItem, Restaurant restaurant, ThemeType themeType) {
        ICartService iCartService;
        MenuItemInCart menuItemInCart;
        ICartService iCartServiceO = O(restaurant);
        if (!menuItem.y()) {
            iCartService = iCartServiceO;
            E(iCartService).decrementQuantityForMenuItem(menuItem);
        } else if (iCartServiceO.getCart().p0(menuItem) > 1) {
            in.swiggy.android.commonsFeature.interfaces.a aVarX = X(themeType);
            in.swiggy.android.commonapp.navigator.e eVar = IndividualItemsBottomSheet.f2;
            String strR = this.f57930f.R();
            if (strR == null) {
                strR = "-";
            }
            IndividualItemsBottomSheet individualItemsBottomSheetZ = in.swiggy.android.commonapp.navigator.e.z(eVar, restaurant, menuItem, strR, false, null, themeType, 120);
            individualItemsBottomSheetZ.F1(new in.swiggy.android.foodcartcommons.services.e(this, iCartServiceO), aVarX);
            iCartService = iCartServiceO;
            individualItemsBottomSheetZ.d2 = new c(this, menuItem, restaurant, iCartServiceO, 0);
            AppCompatActivity appCompatActivityJ = J();
            Y(individualItemsBottomSheetZ, appCompatActivityJ != null ? appCompatActivityJ.getSupportFragmentManager() : null, "IndividualItemsBottomSheet");
        } else {
            iCartService = iCartServiceO;
            if (M().b.b) {
                in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart = iCartService.getDineoutCart();
                List listD = dineoutCart != null ? ((in.swiggy.android.docart.cart.a) dineoutCart).d(menuItem) : null;
                if (listD == null) {
                    menuItemInCart = null;
                } else {
                    if (listD.size() != 1) {
                        listD = null;
                    }
                    if (listD != null) {
                        menuItemInCart = (MenuItemInCart) listD.get(0);
                    } else {
                        menuItemInCart = null;
                    }
                }
                if (menuItemInCart != null) {
                    E(iCartService).decrementQuantityForMenuItemFromCart(menuItemInCart);
                } else {
                    g0(menuItem, restaurant, null, ThemeType.LIGHT, O(restaurant));
                }
            } else {
                MenuItemInCart menuItemInCartO = iCartService.getCart().O(menuItem);
                if (menuItemInCartO != null) {
                    E(iCartService).decrementQuantityForMenuItemFromCart(menuItemInCartO);
                }
            }
        }
        iCartService.save();
        if (iCartService.getCart().isEmpty()) {
            boolean zD = in.swiggy.android.moviebeam.context.b.d();
            ICartServiceProvider iCartServiceProvider = this.f57933i;
            if (zD) {
                iCartServiceProvider.removeAdditionalContextKeys(W(iCartService), x0.b("moviebeam"));
            }
            iCartServiceProvider.removeAdditionalContextKeys(W(iCartService), x0.b("on_premise_fulfilment_order"));
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
            com.bumptech.glide.f.k(cart != null ? cart.g0() : null);
        }
    }

    public final boolean H(MenuItem menuItem) {
        in.swiggy.android.partialcart.a aVarF;
        String str;
        ICartServiceProvider iCartServiceProvider = this.f57933i;
        MroCartScope scope = ICartServiceProvider.getScopeConfig$default(iCartServiceProvider, null, 1, null).getScope();
        MroCartScope mroCartScope = MroCartScope.AIP;
        if (scope == mroCartScope && (aVarF = in.swiggy.android.partialcart.f.f(menuItem.mId, EmptyList.f87280a)) != null) {
            String strA = aVarF.a();
            String str2 = (String) this.o.get(aVarF);
            if (str2 != null) {
                if (StringsKt.T(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    List<MroCartEntry> activeCartEntriesForScope = iCartServiceProvider.getActiveCartEntriesForScope(mroCartScope.getScopeValue());
                    if (!(activeCartEntriesForScope instanceof Collection) || !activeCartEntriesForScope.isEmpty()) {
                        Iterator<T> it = activeCartEntriesForScope.iterator();
                        while (it.hasNext()) {
                            in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((MroCartEntry) it.next()).getCart();
                            if (cart != null) {
                                if (cart.c0(menuItem) <= 0) {
                                    ArrayList arrayListI = cart.I();
                                    if (!(arrayListI instanceof Collection) || !arrayListI.isEmpty()) {
                                        Iterator it2 = arrayListI.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                ComboItemInCart comboItemInCart = (ComboItemInCart) it2.next();
                                                if (comboItemInCart.getQuantity() > 0) {
                                                    Iterable comboItems = comboItemInCart.getComboItems();
                                                    if (comboItems == null) {
                                                        comboItems = EmptyList.f87280a;
                                                    }
                                                    Iterable iterable = comboItems;
                                                    if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                                                        Iterator it3 = iterable.iterator();
                                                        while (true) {
                                                            if (it3.hasNext()) {
                                                                MenuItem menuItemM = ((MenuItemInCart) it3.next()).m();
                                                                if (Intrinsics.e((menuItemM == null || (str = menuItemM.mId) == null) ? null : StringsKt.u0(str).toString(), strA)) {
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                }
                                Function1 function1 = this.n;
                                if (function1 != null) {
                                    function1.invoke(str2);
                                }
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final boolean I(MenuItem menuItem) {
        List data;
        menuItem.getClass();
        List<CustomisationCategory> list = menuItem.customisationCategory;
        list.getClass();
        CustomisationCategory customisationCategory = (CustomisationCategory) CollectionsKt.firstOrNull(list);
        boolean z = false;
        if (customisationCategory != null && (data = customisationCategory.getData()) != null) {
            Iterator it = data.iterator();
            while (it.hasNext()) {
                if (((DishCustomisation) it.next()).getIsAvailable()) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final AppCompatActivity J() {
        return (AppCompatActivity) this.f57935k.get();
    }

    public final MroCartEntry K(Restaurant restaurant) {
        String str;
        if (this.f57936l == null && this.s != CartRoutingMode.PROVIDED_CART_ONLY && (this.u == null || !M().b.b)) {
            String string = (restaurant == null || (str = restaurant.mId) == null) ? null : StringsKt.u0(str).toString();
            if (string == null) {
                string = "";
            }
            if (string.length() != 0) {
                return this.f57933i.getCartLimitReplacementEntry(new CartServiceProviderContext(string, null, 2, null));
            }
        }
        return null;
    }

    public final ICartService L() {
        ICartService iCartService = this.f57936l;
        if (iCartService != null) {
            return iCartService;
        }
        in.swiggy.android.apputils.f fVar = this.u;
        ICartServiceProvider iCartServiceProvider = this.f57933i;
        if (fVar == null || !(this.s == CartRoutingMode.PROVIDED_CART_ONLY || M().b.b)) {
            return CartServiceProviderExtensionsKt.getDefaultCartService(iCartServiceProvider);
        }
        ICartService iCartService2 = M().f30324a;
        if (iCartService2 == null) {
            iCartService2 = null;
        }
        return iCartService2 == null ? CartServiceProviderExtensionsKt.getDefaultCartService(iCartServiceProvider) : iCartService2;
    }

    public final in.swiggy.android.apputils.f M() {
        in.swiggy.android.apputils.f fVar = this.u;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("flowUtil");
        throw null;
    }

    public final ICartService O(Restaurant restaurant) {
        String str;
        ICartService iCartService = this.f57936l;
        if (iCartService != null) {
            return iCartService;
        }
        if (this.s == CartRoutingMode.PROVIDED_CART_ONLY) {
            return L();
        }
        if (this.u != null && M().b.b) {
            return L();
        }
        String string = (restaurant == null || (str = restaurant.mId) == null) ? null : StringsKt.u0(str).toString();
        if (string == null) {
            string = "";
        }
        return string.length() == 0 ? L() : this.f57933i.getCartService(new CartServiceProviderContext(string, null, 2, null));
    }

    public final void P(e0 e0Var, ThemeType themeType, MenuComboItem menuComboItem, MenuItem menuItem, Restaurant restaurant) {
        ICartService iCartServiceO = O(restaurant);
        this.r = false;
        in.swiggy.android.constants.f.f39056d.clear();
        iCartServiceO.wipe();
        this.f57932h.b();
        iCartServiceO.subscribeToFlushCart().onNext(Boolean.TRUE);
        iCartServiceO.switchCart(CartType.REGULAR);
        if (menuItem != null) {
            S(menuItem, restaurant, MenuItem.NON_VEG, themeType, e0Var);
        } else if (menuComboItem != null) {
            d(menuComboItem, restaurant, MenuItem.NON_VEG);
        }
    }

    public final void R() {
        AppCompatActivity appCompatActivityJ = J();
        Boolean boolValueOf = null;
        View currentFocus = appCompatActivityJ != null ? appCompatActivityJ.getCurrentFocus() : null;
        if (currentFocus == null) {
            boolValueOf = Boolean.FALSE;
        } else {
            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
            k2 k2VarA = p0.a(currentFocus);
            if (k2VarA != null) {
                boolValueOf = Boolean.valueOf(k2VarA.f9964a.q(8));
            }
        }
        if (currentFocus == null || !Intrinsics.e(boolValueOf, Boolean.TRUE)) {
            return;
        }
        com.facebook.appevents.internal.e.E(J(), currentFocus);
    }

    public final void S(MenuItem menuItem, Restaurant restaurant, String str, ThemeType themeType, e0 e0Var) {
        F(restaurant);
        String str2 = restaurant != null ? restaurant.mId : null;
        ICartServiceProvider iCartServiceProvider = this.f57933i;
        List listE = in.swiggy.android.instamart_widgets.di.b.E(iCartServiceProvider, str2);
        if (!listE.isEmpty()) {
            if (restaurant != null) {
                f0(menuItem, null, restaurant, str, e0Var, themeType, listE);
                return;
            }
            return;
        }
        MroCartEntry mroCartEntryG = in.swiggy.android.instamart_widgets.di.b.G(iCartServiceProvider, restaurant != null ? restaurant.mId : null);
        if (mroCartEntryG != null) {
            if (restaurant != null) {
                e0(menuItem, null, restaurant, e0Var, themeType, mroCartEntryG);
                return;
            }
            return;
        }
        MroCartEntry mroCartEntryK = K(restaurant);
        if (mroCartEntryK != null) {
            MroCartScopeConfig scopeConfig$default = ICartServiceProvider.getScopeConfig$default(iCartServiceProvider, null, 1, null);
            if (scopeConfig$default.getScope() != MroCartScope.AIP) {
                if (restaurant != null) {
                    e0(menuItem, null, restaurant, e0Var, themeType, mroCartEntryK);
                    return;
                }
                return;
            } else {
                Function1 function1 = this.f57937m;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(scopeConfig$default.getMaxActiveCarts()));
                    return;
                }
                return;
            }
        }
        ICartService iCartServiceO = O(restaurant);
        if (restaurant != null && iCartServiceO.getCart().u() != com.facebook.appevents.f.b) {
            P(e0Var, themeType, null, menuItem, restaurant);
            return;
        }
        if (restaurant != null && !M().b.b && iCartServiceO.getCart().U(restaurant.mId)) {
            if (ICartServiceProvider.getScopeConfig$default(iCartServiceProvider, null, 1, null).getScope() != MroCartScope.AIP) {
                c0(e0Var, themeType, null, menuItem, restaurant);
                return;
            }
            Function1 function2 = this.f57937m;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(ICartServiceProvider.getScopeConfig$default(iCartServiceProvider, null, 1, null).getMaxActiveCarts()));
                return;
            }
            return;
        }
        if (restaurant != null && ICartServiceProvider.isMultiCartEnabledForScope$default(iCartServiceProvider, null, 1, null) && T()) {
            h0(e0Var, themeType, null, menuItem, restaurant);
            return;
        }
        if (restaurant != null) {
            boolean z = false;
            for (MenuItemInCart menuItemInCart : iCartServiceO.getCart().B()) {
                if (menuItemInCart != null && menuItemInCart.m() != null && menuItemInCart.m().B()) {
                    z = true;
                }
            }
            if (z && !menuItem.B()) {
                d0(menuItem, restaurant);
                return;
            }
        }
        if (H(menuItem)) {
            return;
        }
        String str3 = restaurant != null ? restaurant.mId : "";
        boolean zY = menuItem.y();
        in.swiggy.android.analytics.impl.a aVar = this.b;
        if (zY) {
            g0(menuItem, restaurant, e0Var, themeType, iCartServiceO);
        } else {
            if (iCartServiceO.getCart().a() <= 0) {
                iCartServiceO.getCart().h(m0.d(restaurant));
            }
            a0(iCartServiceO);
            E(iCartServiceO).incrementQuantityForMenuItem(menuItem);
            f1 f1VarK = iCartServiceO.getCart().K();
            if (f1VarK != null) {
                String str4 = this.t;
                if (str4 != null) {
                    f1VarK.b(str4);
                }
                iCartServiceO.getCart().x(f1VarK);
            }
            iCartServiceO.save();
            if (e0Var != null) {
                e0Var.run();
            }
            aVar.t(menuItem, str3, iCartServiceO.getCart() != null ? iCartServiceO.getCart().K().getCartSourceFlowType() : null);
        }
        aVar.s(menuItem, iCartServiceO.getCart());
        iCartServiceO.getCart().l0(Boolean.valueOf(com.facebook.appevents.f.b));
        iCartServiceO.save();
    }

    public final boolean T() {
        if (this.v != null) {
            String string = this.f57927c.getString("active_group_cart_id", "");
            if (string == null) {
                string = "";
            }
            in.swiggy.grouporder.m mVar = this.v;
            if (mVar == null) {
                Intrinsics.l("groupOrderingSessionHandler");
                throw null;
            }
            String strF = mVar.f();
            String str = strF != null ? strF : "";
            if (string.length() > 0 && str.length() > 0) {
                in.swiggy.grouporder.m mVar2 = this.v;
                if (mVar2 != null) {
                    return (mVar2.f84534j.b || mVar2.f84531g.b.b) ? false : true;
                }
                Intrinsics.l("groupOrderingSessionHandler");
                throw null;
            }
        }
        return false;
    }

    public final void U(String str, Restaurant restaurant, String str2) {
        String str3 = restaurant != null ? restaurant.mName : null;
        if (str3 == null) {
            str3 = "";
        }
        String strD = kotlinx.serialization.json.b.f88604d.d(in.swiggy.android.giftingCartKit.models.j.Companion.serializer(), new in.swiggy.android.giftingCartKit.models.j(str, str3));
        in.swiggy.android.analytics.interfaces.a aVar = this.f57926a;
        aVar.d(aVar.q("gifting-replace-pop-up", str2, "", "9999", strD));
    }

    public final void V(AppCompatActivity appCompatActivity, String str, Restaurant restaurant) {
        String string = appCompatActivity.getString(in.swiggy.android.commonapp.m.gifting_replace_cart_title, str);
        string.getClass();
        String string2 = appCompatActivity.getString(in.swiggy.android.commonapp.m.gifting_replace_cart_body, str);
        string2.getClass();
        String str2 = restaurant != null ? restaurant.mName : null;
        if (str2 == null) {
            str2 = "";
        }
        String strD = kotlinx.serialization.json.b.f88604d.d(in.swiggy.android.giftingCartKit.models.g.Companion.serializer(), new in.swiggy.android.giftingCartKit.models.g(string, string2, str, str2));
        in.swiggy.android.analytics.interfaces.a aVar = this.f57926a;
        aVar.a(aVar.q("gifting-replace-pop-up", "impression-replace-item-popup", "", "9999", strD));
    }

    public final in.swiggy.android.commonsFeature.interfaces.a X(ThemeType themeType) {
        if (themeType != ThemeType.GOURMET_DARK) {
            return (in.swiggy.android.commonsFeature.interfaces.a) this.x.getF87262a();
        }
        AppCompatActivity appCompatActivityJ = J();
        b bVar = new b(this, 0);
        in.swiggy.android.customisationsheets.cart.b bVar2 = this.f57928d;
        in.swiggy.android.foodcartcommons.services.d dVar = new in.swiggy.android.foodcartcommons.services.d(appCompatActivityJ, null, bVar2, bVar2, bVar, themeType);
        dVar.J(this.f57934j);
        dVar.F();
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y(AppCompatDialogFragment appCompatDialogFragment, FragmentManager fragmentManager, String str) {
        in.swiggy.android.mvvm.injection.a aVar = appCompatDialogFragment instanceof in.swiggy.android.mvvm.injection.a ? (in.swiggy.android.mvvm.injection.a) appCompatDialogFragment : null;
        if (aVar != null) {
            aVar.f1(this.f57934j);
        }
        in.swiggy.android.dodineoutwidgets.di.a.M(appCompatDialogFragment, fragmentManager, str, false);
    }

    public final void Z(String str, String str2, boolean z) {
        String strR = this.f57930f.R();
        if (StringsKt.T(strR)) {
            strR = null;
        }
        if (strR == null) {
            strR = "menu";
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f57926a;
        in.swiggy.android.analytics.gtm.c cVarT = aVar.t(strR, str, str2, 9999);
        if (z) {
            aVar.a(cVarT);
        } else {
            aVar.d(cVarT);
        }
    }

    @Override // in.swiggy.android.cartkit.interfaces.a
    public final void a() {
        Map<String, String> mapA;
        Map<String, String> mapA2;
        if (in.swiggy.android.moviebeam.context.b.d() && (mapA = in.swiggy.android.moviebeam.context.b.a()) != null) {
            ICartServiceProvider iCartServiceProvider = this.f57933i;
            List<MroCartEntry> activeCartEntries = iCartServiceProvider.getActiveCartEntries();
            ArrayList arrayList = new ArrayList();
            for (Object obj : activeCartEntries) {
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((MroCartEntry) obj).getCart();
                if (cart != null && !cart.isEmpty()) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                MroCartEntry mroCartEntry = (MroCartEntry) CollectionsKt.U(arrayList);
                iCartServiceProvider.mergeAdditionalContext(new CartServiceProviderContext(mroCartEntry.getContext().getRestaurantId(), mroCartEntry.getContext().getScope()), mapA);
                return;
            }
            ICartService iCartServiceL = L();
            if (in.swiggy.android.moviebeam.context.b.d() && (mapA2 = in.swiggy.android.moviebeam.context.b.a()) != null) {
                iCartServiceProvider.mergeAdditionalContext(W(iCartServiceL), mapA2);
            }
        }
    }

    public final void a0(ICartService iCartService) {
        String strG0;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        String string = (cart == null || (strG0 = cart.g0()) == null) ? null : StringsKt.u0(strG0).toString();
        if (string == null) {
            string = "";
        }
        String strF = com.bumptech.glide.f.F(string);
        ICartServiceProvider iCartServiceProvider = this.f57933i;
        if (strF == null || StringsKt.T(strF)) {
            iCartServiceProvider.removeAdditionalContextKeys(W(iCartService), x0.b("on_premise_fulfilment_order"));
        } else {
            iCartServiceProvider.mergeAdditionalContext(W(iCartService), o0.b(new Pair("on_premise_fulfilment_order", strF)));
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void b(List list) {
        ICartService iCartServiceL = L();
        if (iCartServiceL.getCart() != null) {
            iCartServiceL.getCart().b(list);
            iCartServiceL.save();
        }
    }

    public final void b0() {
        this.r = true;
        new Handler(Looper.getMainLooper()).postDelayed(new in.swiggy.android.imOverlay.ui.b(this, 7), 700L);
    }

    @Override // in.swiggy.android.cartkit.interfaces.a
    public final void c(Map map) {
        ICartService iCartServiceL;
        String strY = com.bumptech.glide.f.y();
        ICartServiceProvider iCartServiceProvider = this.f57933i;
        if (strY == null || (iCartServiceL = iCartServiceProvider.getCartService(new CartServiceProviderContext(strY, null, 2, null))) == null) {
            iCartServiceL = L();
        }
        iCartServiceProvider.setAdditionalContext(W(iCartServiceL), map);
    }

    public final void c0(e0 e0Var, ThemeType themeType, MenuComboItem menuComboItem, MenuItem menuItem, Restaurant restaurant) {
        Object failure;
        restaurant.getClass();
        themeType.getClass();
        if (this.r || J() == null) {
            return;
        }
        ICartService iCartServiceO = O(restaurant);
        b0();
        R();
        try {
            kotlin.k kVar = Result.b;
            AppCompatActivity appCompatActivityJ = J();
            if (appCompatActivityJ != null) {
                String string = appCompatActivityJ.getString(in.swiggy.android.accounts.h.another_restaurant_has_cart_title);
                String string2 = appCompatActivityJ.getString(in.swiggy.android.accounts.h.another_restaurant_has_cart_description, iCartServiceO.getCart().o().f(), restaurant.mName);
                this.f57931g.getClass();
                CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(string, string2, "Yes", "No", ThemeType.DEFAULT, 768);
                Y(customDialogV4N, appCompatActivityJ.getSupportFragmentManager(), "dialog");
                customDialogV4N.A1(new d(this, menuItem, restaurant, menuComboItem, e0Var, themeType, 0));
                failure = Unit.f87273a;
            } else {
                failure = null;
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA == null) {
            return;
        }
        w.l("CartCommunicationServiceV2", thA);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void d(MenuComboItem menuComboItem, Restaurant restaurant, String str) {
        in.swiggy.android.analytics.impl.a aVar;
        FragmentManager supportFragmentManager;
        menuComboItem.getClass();
        restaurant.getClass();
        str.getClass();
        Restaurant restaurantN = N(menuComboItem, restaurant);
        if (restaurantN == null) {
            return;
        }
        F(restaurantN);
        String str2 = restaurantN.mId;
        ICartServiceProvider iCartServiceProvider = this.f57933i;
        List listE = in.swiggy.android.instamart_widgets.di.b.E(iCartServiceProvider, str2);
        if (!listE.isEmpty()) {
            f0(null, menuComboItem, restaurantN, str, null, ThemeType.LIGHT, listE);
            return;
        }
        MroCartEntry mroCartEntryG = in.swiggy.android.instamart_widgets.di.b.G(iCartServiceProvider, restaurantN.mId);
        if (mroCartEntryG != null) {
            e0(null, menuComboItem, restaurantN, null, ThemeType.LIGHT, mroCartEntryG);
            return;
        }
        MroCartEntry mroCartEntryK = K(restaurantN);
        if (mroCartEntryK != null) {
            MroCartScopeConfig scopeConfig$default = ICartServiceProvider.getScopeConfig$default(iCartServiceProvider, null, 1, null);
            if (scopeConfig$default.getScope() != MroCartScope.AIP) {
                e0(null, menuComboItem, restaurantN, null, ThemeType.LIGHT, mroCartEntryK);
                return;
            }
            Function1 function1 = this.f57937m;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(scopeConfig$default.getMaxActiveCarts()));
                return;
            }
            return;
        }
        ICartService iCartServiceO = O(restaurantN);
        if (iCartServiceO.getCart().u() != com.facebook.appevents.f.b) {
            P(null, ThemeType.LIGHT, menuComboItem, null, restaurantN);
            return;
        }
        if (ICartServiceProvider.isMultiCartEnabledForScope$default(iCartServiceProvider, null, 1, null) && T()) {
            h0(null, ThemeType.LIGHT, menuComboItem, null, restaurantN);
            return;
        }
        if (iCartServiceO.getCart().U(restaurantN.mId)) {
            if (ICartServiceProvider.getScopeConfig$default(iCartServiceProvider, null, 1, null).getScope() != MroCartScope.AIP) {
                c0(null, ThemeType.LIGHT, menuComboItem, null, restaurantN);
                return;
            }
            Function1 function2 = this.f57937m;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(ICartServiceProvider.getScopeConfig$default(iCartServiceProvider, null, 1, null).getMaxActiveCarts()));
                return;
            }
            return;
        }
        List<ListingMenuItem> items = menuComboItem.getItems();
        if (!(items instanceof Collection) || !items.isEmpty()) {
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                if (H(((ListingMenuItem) it.next()).getMenuItem())) {
                    return;
                }
            }
        }
        if (menuComboItem.isCustomisable()) {
            AppCompatActivity appCompatActivityJ = J();
            if (((appCompatActivityJ == null || (supportFragmentManager = appCompatActivityJ.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentByTag("ComboCustomisationBottomSheet")) == null) {
                in.swiggy.android.commonapp.navigator.d dVar = ComboCustomisationBottomSheet.d2;
                in.swiggy.android.foodcartcommons.services.e eVar = new in.swiggy.android.foodcartcommons.services.e(this, iCartServiceO);
                in.swiggy.android.commonsFeature.interfaces.a aVar2 = (in.swiggy.android.commonsFeature.interfaces.a) this.x.getF87262a();
                dVar.getClass();
                ComboCustomisationBottomSheet comboCustomisationBottomSheetP = in.swiggy.android.commonapp.navigator.d.p(menuComboItem, restaurantN, eVar, aVar2, true);
                AppCompatActivity appCompatActivityJ2 = J();
                Y(comboCustomisationBottomSheetP, appCompatActivityJ2 != null ? appCompatActivityJ2.getSupportFragmentManager() : null, "ComboCustomisationBottomSheet");
            }
        } else {
            if (iCartServiceO.getCart().a() <= 0) {
                iCartServiceO.getCart().h(m0.d(restaurantN));
            }
            a0(iCartServiceO);
            E(iCartServiceO).increaseQuantityForComboItem(menuComboItem);
            f1 f1VarK = iCartServiceO.getCart().K();
            if (f1VarK != null) {
                String str3 = this.t;
                if (str3 != null) {
                    f1VarK.b(str3);
                }
                iCartServiceO.getCart().x(f1VarK);
            }
        }
        Iterator<ListingMenuItem> it2 = menuComboItem.getItems().iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            aVar = this.b;
            if (!zHasNext) {
                break;
            } else {
                aVar.s(it2.next().getMenuItem(), iCartServiceO.getCart());
            }
        }
        iCartServiceO.save();
        Iterator<ListingMenuItem> it3 = menuComboItem.getItems().iterator();
        while (it3.hasNext()) {
            aVar.t(it3.next().getMenuItem(), restaurantN.mId, iCartServiceO.getCart() != null ? iCartServiceO.getCart().K().getCartSourceFlowType() : null);
        }
    }

    public final void d0(MenuItem menuItem, Restaurant restaurant) {
        Object failure;
        menuItem.getClass();
        restaurant.getClass();
        if (this.r || J() == null) {
            return;
        }
        ICartService iCartServiceO = O(restaurant);
        b0();
        R();
        try {
            kotlin.k kVar = Result.b;
            AppCompatActivity appCompatActivityJ = J();
            if (appCompatActivityJ != null) {
                String string = appCompatActivityJ.getString(in.swiggy.android.accounts.h.another_restaurant_has_cart_title);
                String string2 = appCompatActivityJ.getString(in.swiggy.android.foodcartcommons.f.restaurant_has_value_cart_description, iCartServiceO.getCart().o().f());
                this.f57931g.getClass();
                CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(string, string2, "Yes", "No", ThemeType.DEFAULT, 768);
                Y(customDialogV4N, appCompatActivityJ.getSupportFragmentManager(), "dialog");
                customDialogV4N.A1(new c(this, iCartServiceO, menuItem, restaurant));
                failure = Unit.f87273a;
            } else {
                failure = null;
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA == null) {
            return;
        }
        w.l("CartCommunicationServiceV2", thA);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void e(MenuItem menuItem, Restaurant restaurant, String str) {
        menuItem.getClass();
        restaurant.getClass();
        str.getClass();
        G(menuItem, restaurant, ThemeType.LIGHT);
    }

    public final void e0(MenuItem menuItem, MenuComboItem menuComboItem, Restaurant restaurant, e0 e0Var, ThemeType themeType, MroCartEntry mroCartEntry) {
        Object failure;
        if (this.r || J() == null) {
            return;
        }
        b0();
        R();
        try {
            kotlin.k kVar = Result.b;
            AppCompatActivity appCompatActivityJ = J();
            failure = null;
            if (appCompatActivityJ != null) {
                int maxActiveCarts = ICartServiceProvider.getScopeConfig$default(this.f57933i, null, 1, null).getMaxActiveCarts();
                String string = appCompatActivityJ.getString(in.swiggy.android.mrocrouton.f.mro_dialog_yes);
                string.getClass();
                String string2 = appCompatActivityJ.getString(in.swiggy.android.mrocrouton.f.mro_dialog_no);
                string2.getClass();
                int i2 = in.swiggy.android.mrocrouton.f.mro_max_cart_title;
                String str = restaurant.mName;
                String strF0 = mroCartEntry.getCart().f0();
                if (strF0 == null) {
                    strF0 = "";
                }
                String string3 = appCompatActivityJ.getString(i2, str, strF0);
                this.f57931g.getClass();
                CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(string3, null, string, string2, ThemeType.DEFAULT, 768);
                customDialogV4N.y1(TextUtils.expandTemplate(appCompatActivityJ.getText(in.swiggy.android.mrocrouton.f.mro_max_cart_message), String.valueOf(maxActiveCarts)));
                customDialogV4N.show(appCompatActivityJ.getSupportFragmentManager(), "dialog");
                Z("impression-max-cart-reached", "-", true);
                customDialogV4N.A1(new com.google.android.gms.maps.l(this, string, menuItem, restaurant, menuComboItem, e0Var, themeType, mroCartEntry, string2));
                failure = Unit.f87273a;
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA == null) {
            return;
        }
        w.l("CartCommunicationServiceV2", thA);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void f(MenuItem menuItem, Restaurant restaurant, ThemeType themeType) {
        menuItem.getClass();
        restaurant.getClass();
        themeType.getClass();
        S(menuItem, restaurant, MenuItem.NON_VEG, themeType, null);
    }

    public final void f0(MenuItem menuItem, MenuComboItem menuComboItem, Restaurant restaurant, String str, e0 e0Var, ThemeType themeType, List list) {
        Object failure;
        if (this.r || J() == null) {
            return;
        }
        b0();
        R();
        try {
            kotlin.k kVar = Result.b;
            AppCompatActivity appCompatActivityJ = J();
            if (appCompatActivityJ != null) {
                String string = appCompatActivityJ.getString(in.swiggy.android.foodcartcommons.f.cinepolis_clear_previous_carts_title);
                String string2 = appCompatActivityJ.getString(in.swiggy.android.foodcartcommons.f.cinepolis_clear_previous_carts_description, restaurant.mName);
                String string3 = appCompatActivityJ.getString(in.swiggy.android.foodcartcommons.f.yes_capitalize);
                String string4 = appCompatActivityJ.getString(in.swiggy.android.foodcartcommons.f.no_capitalize);
                this.f57931g.getClass();
                CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(string, string2, string3, string4, ThemeType.DEFAULT, 768);
                customDialogV4N.show(appCompatActivityJ.getSupportFragmentManager(), "dialog");
                customDialogV4N.A1(new androidx.constraintlayout.core.motion.utils.f(this, menuItem, restaurant, menuComboItem, str, e0Var, themeType, list));
                failure = Unit.f87273a;
            } else {
                failure = null;
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA == null) {
            return;
        }
        w.l("CartCommunicationServiceV2", thA);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void g(MenuComboItem menuComboItem, Restaurant restaurant, String str) {
        FragmentManager supportFragmentManager;
        menuComboItem.getClass();
        restaurant.getClass();
        str.getClass();
        Restaurant restaurantN = N(menuComboItem, restaurant);
        if (restaurantN == null) {
            return;
        }
        ICartService iCartServiceO = O(restaurantN);
        if (!menuComboItem.isCustomisable() || iCartServiceO.getCart().A(menuComboItem) <= 1) {
            E(iCartServiceO).decreaseQuantityForComboItem(menuComboItem);
        } else {
            AppCompatActivity appCompatActivityJ = J();
            if (((appCompatActivityJ == null || (supportFragmentManager = appCompatActivityJ.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentByTag("ComboCustomisationBottomSheet")) == null) {
                in.swiggy.android.commonapp.navigator.d dVar = ComboCustomisationBottomSheet.d2;
                in.swiggy.android.foodcartcommons.services.e eVar = new in.swiggy.android.foodcartcommons.services.e(this, iCartServiceO);
                in.swiggy.android.commonsFeature.interfaces.a aVar = (in.swiggy.android.commonsFeature.interfaces.a) this.x.getF87262a();
                dVar.getClass();
                ComboCustomisationBottomSheet comboCustomisationBottomSheetP = in.swiggy.android.commonapp.navigator.d.p(menuComboItem, restaurantN, eVar, aVar, false);
                AppCompatActivity appCompatActivityJ2 = J();
                Y(comboCustomisationBottomSheetP, appCompatActivityJ2 != null ? appCompatActivityJ2.getSupportFragmentManager() : null, "ComboCustomisationBottomSheet");
            }
        }
        iCartServiceO.save();
    }

    public final void g0(MenuItem menuItem, Restaurant restaurant, e0 e0Var, ThemeType themeType, ICartService iCartService) {
        in.swiggy.android.commoninterfaces.f fVar;
        String str;
        boolean zJ;
        g gVar = this;
        MenuItem menuItem2 = menuItem;
        if (menuItem2 == null || gVar.r) {
            return;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = "";
        if (restaurant != null) {
            ref$ObjectRef.f87429a = restaurant.mId;
        }
        gVar.b0();
        gVar.R();
        gVar.s();
        boolean zX = menuItem2.x();
        in.swiggy.android.commoninterfaces.f fVar2 = gVar.f57930f;
        if (zX) {
            if (gVar.M().b.b) {
                in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart = iCartService.getDineoutCart();
                zJ = false;
                if ((dineoutCart != null ? ((in.swiggy.android.docart.cart.a) dineoutCart).e(menuItem2) : 0) > 0) {
                    zJ = true;
                }
            } else {
                zJ = iCartService.getCart().J(menuItem2);
            }
            if (!I(menuItem) || zJ) {
                if (gVar.j0(menuItem2, iCartService)) {
                    if (restaurant != null) {
                        gVar.i0(menuItem2, restaurant, false, e0Var, themeType, iCartService);
                    }
                    menuItem2 = menuItem;
                } else if (gVar.w.b) {
                    String str2 = SingleStepCustomizationFragment.i2;
                    fVar = fVar2;
                    SingleStepCustomizationFragment singleStepCustomizationFragmentF = in.swiggy.android.commonapp.navigator.e.f(null, menuItem, restaurant, false, false, true, iCartService, this, false, false, null, fVar2.R(), (59392 & 8192) != 0 ? null : null, (59392 & 16384) != 0 ? MenuItem.NON_VEG : null, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : themeType);
                    singleStepCustomizationFragmentF.y1 = this.f57934j;
                    if (e0Var != null) {
                        singleStepCustomizationFragmentF.d2 = e0Var;
                    }
                    gVar = this;
                    singleStepCustomizationFragmentF.f2 = new e(this, menuItem, ref$ObjectRef, iCartService, 0);
                    AppCompatActivity appCompatActivityJ = gVar.J();
                    gVar.Y(singleStepCustomizationFragmentF, appCompatActivityJ != null ? appCompatActivityJ.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
                    menuItem2 = menuItem;
                } else {
                    fVar = fVar2;
                    String str3 = V2ProgressiveCustomizationFragment.g2;
                    V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragmentQ = in.swiggy.android.commonapp.navigator.d.q(null, menuItem, restaurant, false, false, true, iCartService, this, false, false, null, fVar.R(), (26624 & 8192) != 0 ? null : null, (26624 & 16384) != 0 ? MenuItem.NON_VEG : null);
                    if (e0Var != null) {
                        v2ProgressiveCustomizationFragmentQ.d2 = e0Var;
                    }
                    gVar = this;
                    menuItem2 = menuItem;
                    v2ProgressiveCustomizationFragmentQ.e2 = new e(this, menuItem, ref$ObjectRef, iCartService, 1);
                    AppCompatActivity appCompatActivityJ2 = gVar.J();
                    gVar.Y(v2ProgressiveCustomizationFragmentQ, appCompatActivityJ2 != null ? appCompatActivityJ2.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
                }
                str = "impression-progressive-customization";
            } else if (restaurant != null) {
                gVar.i0(menuItem2, restaurant, true, e0Var, themeType, iCartService);
            }
            fVar = fVar2;
            str = "impression-progressive-customization";
        } else {
            fVar = fVar2;
            if (!I(menuItem) || iCartService.getCart().J(menuItem2)) {
                if (gVar.j0(menuItem2, iCartService)) {
                    if (restaurant != null) {
                        gVar.i0(menuItem2, restaurant, false, e0Var, themeType, iCartService);
                    }
                    gVar = this;
                    menuItem2 = menuItem;
                } else {
                    String str4 = V2CustomizationHalfFragment.i2;
                    V2CustomizationHalfFragment v2CustomizationHalfFragmentH = in.swiggy.android.commonapp.navigator.a.h(menuItem, null, restaurant, false, iCartService, this, false, false, null, fVar.R(), (59392 & 8192) != 0 ? null : null, (59392 & 16384) != 0 ? MenuItem.NON_VEG : null, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : themeType);
                    v2CustomizationHalfFragmentH.y1 = this.f57934j;
                    if (e0Var != null) {
                        v2CustomizationHalfFragmentH.d2 = e0Var;
                    }
                    gVar = this;
                    menuItem2 = menuItem;
                    v2CustomizationHalfFragmentH.g2 = new e(this, menuItem, ref$ObjectRef, iCartService, 2);
                    AppCompatActivity appCompatActivityJ3 = gVar.J();
                    gVar.Y(v2CustomizationHalfFragmentH, appCompatActivityJ3 != null ? appCompatActivityJ3.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
                }
            } else if (restaurant != null) {
                gVar.i0(menuItem2, restaurant, true, e0Var, themeType, iCartService);
            }
            str = "impression-normal-customization";
        }
        String strR = fVar.R();
        boolean zE0 = com.bumptech.glide.d.e0(null);
        in.swiggy.android.analytics.interfaces.a aVar = gVar.f57926a;
        if (zE0) {
            if (strR == null) {
                strR = "menu";
            }
            in.swiggy.android.analytics.gtm.c cVarF = gVar.f57926a.f(9999, strR, str, menuItem2.mId, null);
            cVarF.getClass();
            aVar.a(cVarF);
            return;
        }
        boolean z = gVar.M().b.b;
        in.swiggy.android.analytics.interfaces.a aVar2 = gVar.f57926a;
        if (z) {
            in.swiggy.android.analytics.gtm.c cVarF2 = aVar2.f(9999, "DO-QR-Menu-Page", "add-item", "add-cutomizations", "");
            cVarF2.getClass();
            aVar.d(cVarF2);
        } else {
            if (strR == null) {
                strR = "menu";
            }
            in.swiggy.android.analytics.gtm.c cVarT = aVar2.t(strR, str, menuItem2.mId, 9999);
            cVarT.getClass();
            aVar.a(cVarT);
        }
    }

    @Override // in.swiggy.android.cartkit.interfaces.a
    public final void h(Map map) {
        String strY = com.bumptech.glide.f.y();
        if (strY == null) {
            return;
        }
        String str = map != null ? (String) map.get("on_premise_fulfilment_order") : null;
        if (str == null || str.length() == 0) {
            CartServiceProviderContext cartServiceProviderContext = new CartServiceProviderContext(strY, null, 2, null);
            ICartServiceProvider iCartServiceProvider = this.f57933i;
            ICartService cartService = iCartServiceProvider.getCartService(cartServiceProviderContext);
            iCartServiceProvider.removeAdditionalContextKeys(W(cartService), x0.b("on_premise_fulfilment_order"));
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = cartService.getCart();
            com.bumptech.glide.f.k(cart != null ? cart.g0() : null);
            com.bumptech.glide.f.j();
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0032 A[Catch: all -> 0x00b4, TryCatch #0 {all -> 0x00b4, blocks: (B:8:0x0014, B:10:0x001d, B:12:0x0021, B:14:0x0027, B:21:0x003b, B:37:0x009d, B:24:0x0078, B:26:0x007c, B:29:0x0087, B:32:0x0090, B:36:0x009a, B:20:0x0032, B:38:0x00ae, B:39:0x00b3), top: B:47:0x0014 }] */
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
    public final void h0(e0 e0Var, ThemeType themeType, MenuComboItem menuComboItem, MenuItem menuItem, Restaurant restaurant) {
        Object failure;
        if (this.r || J() == null) {
            return;
        }
        b0();
        R();
        try {
            kotlin.k kVar = Result.b;
            AppCompatActivity appCompatActivityJ = J();
            failure = null;
            if (appCompatActivityJ != null) {
                in.swiggy.grouporder.m mVar = this.v;
                if (mVar == null) {
                    Intrinsics.l("groupOrderingSessionHandler");
                    throw null;
                }
                String strG = mVar.g();
                if (strG == null) {
                    strG = appCompatActivityJ.getString(in.swiggy.android.commonapp.m.group_order_restaurant_fallback);
                    strG.getClass();
                } else {
                    if (StringsKt.T(strG)) {
                        strG = null;
                    }
                    if (strG == null) {
                        strG = appCompatActivityJ.getString(in.swiggy.android.commonapp.m.group_order_restaurant_fallback);
                        strG.getClass();
                    }
                }
                String string = appCompatActivityJ.getString(in.swiggy.android.commonapp.m.group_order_replace_cart_title);
                String string2 = appCompatActivityJ.getString(in.swiggy.android.commonapp.m.group_order_replace_cart_body, strG, restaurant.mName);
                String string3 = appCompatActivityJ.getString(in.swiggy.android.commonapp.m.group_order_replace_cart_positive);
                String string4 = appCompatActivityJ.getString(in.swiggy.android.commonapp.m.group_order_replace_cart_negative);
                this.f57931g.getClass();
                CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(string, string2, string3, string4, ThemeType.DEFAULT, 768);
                customDialogV4N.show(appCompatActivityJ.getSupportFragmentManager(), "group_order_replace_dialog");
                SharedPreferences sharedPreferences = this.f57927c;
                String str = "";
                in.swiggy.android.feature.featureFlags.v2.validation.c cVar = this.q;
                if (cVar != null) {
                    String str2 = restaurant.mId;
                    String string5 = str2 != null ? StringsKt.u0(str2).toString() : null;
                    if (string5 == null) {
                        string5 = "";
                    }
                    String string6 = sharedPreferences.getString("active_group_cart_id", "");
                    if (string6 == null) {
                        string6 = "";
                    }
                    String string7 = sharedPreferences.getString("active_group_cart_restaurant_id", "");
                    if (string7 != null) {
                        str = string7;
                    }
                    cVar.c(string5, string6, str, strG);
                }
                customDialogV4N.A1(new d(this, menuItem, restaurant, menuComboItem, e0Var, themeType, 1));
                failure = Unit.f87273a;
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA == null) {
            return;
        }
        w.l("CartCommunicationServiceV2", thA);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void i(MenuItem menuItem, Restaurant restaurant, ThemeType themeType) {
        menuItem.getClass();
        restaurant.getClass();
        themeType.getClass();
        G(menuItem, restaurant, themeType);
    }

    public final void i0(MenuItem menuItem, Restaurant restaurant, boolean z, e0 e0Var, ThemeType themeType, ICartService iCartService) {
        String strR = this.f57930f.R();
        in.swiggy.android.commonapp.navigator.e eVar = IndividualItemsBottomSheet.f2;
        strR.getClass();
        IndividualItemsBottomSheet individualItemsBottomSheetZ = in.swiggy.android.commonapp.navigator.e.z(eVar, restaurant, menuItem, strR, z, null, themeType, 112);
        individualItemsBottomSheetZ.F1(new in.swiggy.android.foodcartcommons.services.e(this, iCartService), X(themeType));
        individualItemsBottomSheetZ.c2 = new in.swiggy.android.dochatbot.databinding.b(e0Var, 9);
        individualItemsBottomSheetZ.d2 = new c(this, menuItem, restaurant, iCartService, 2);
        AppCompatActivity appCompatActivityJ = J();
        Y(individualItemsBottomSheetZ, appCompatActivityJ != null ? appCompatActivityJ.getSupportFragmentManager() : null, "IndividualItemsBottomSheet");
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void j(MenuItem menuItem, Restaurant restaurant, String str) {
        menuItem.getClass();
        str.getClass();
        A(menuItem, restaurant, str, null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    public final boolean j0(MenuItem menuItem, ICartService iCartService) {
        boolean z;
        FragmentManager supportFragmentManager;
        int iIntValue;
        iCartService.getClass();
        Fragment fragmentFindFragmentByTag = null;
        if (M().b.b) {
            if (menuItem == null) {
                iIntValue = 0;
            } else {
                in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart = iCartService.getDineoutCart();
                Integer numValueOf = dineoutCart != null ? Integer.valueOf(((in.swiggy.android.docart.cart.a) dineoutCart).e(menuItem)) : null;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            if (iIntValue > 0) {
                z = true;
            } else {
                z = false;
            }
        } else if (iCartService.getCart().p0(menuItem) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            AppCompatActivity appCompatActivityJ = J();
            if (appCompatActivityJ != null && (supportFragmentManager = appCompatActivityJ.getSupportFragmentManager()) != null) {
                fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("IndividualItemsBottomSheet");
            }
            if (!(fragmentFindFragmentByTag instanceof IndividualItemsBottomSheet)) {
                return true;
            }
        }
        return false;
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final List k(MenuComboItem menuComboItem) {
        Restaurant restaurantN;
        if (menuComboItem == null || (restaurantN = N(menuComboItem, null)) == null) {
            return EmptyList.f87280a;
        }
        List comboItemsInCartForComboItem = E(O(restaurantN)).getComboItemsInCartForComboItem(menuComboItem);
        comboItemsInCartForComboItem.getClass();
        return comboItemsInCartForComboItem;
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void l(MenuItem menuItem, int i2, HashMap map, Map map2, String str, Restaurant restaurant, double d2) {
        ICartService iCartServiceO = O(restaurant);
        if (menuItem == null || !H(menuItem)) {
            if (iCartServiceO.getCart().a() <= 0 && restaurant != null) {
                iCartServiceO.getCart().h(m0.d(restaurant));
            }
            a0(iCartServiceO);
            E(iCartServiceO).updateCompoundMenuItem(menuItem, i2, map, map2, str, d2);
            s();
            iCartServiceO.save();
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void m(String str) {
        ICartService iCartServiceL = L();
        if (iCartServiceL.getCart() != null) {
            iCartServiceL.getCart().z(str);
            iCartServiceL.save();
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void n(MenuItemInCart menuItemInCart, e0 e0Var, String str, Restaurant restaurant) {
        String str2;
        g gVar = this;
        if (menuItemInCart.m() != null) {
            ICartService iCartServiceO = gVar.O(restaurant);
            String strR = gVar.f57930f.R();
            if (menuItemInCart.m().x()) {
                if (gVar.w.b) {
                    String str3 = SingleStepCustomizationFragment.i2;
                    SingleStepCustomizationFragment singleStepCustomizationFragmentF = in.swiggy.android.commonapp.navigator.e.f(menuItemInCart, null, restaurant, true, false, true, iCartServiceO, gVar, false, true, null, strR, (59392 & 8192) != 0 ? null : str, (59392 & 16384) != 0 ? MenuItem.NON_VEG : null, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : null);
                    singleStepCustomizationFragmentF.y1 = gVar.f57934j;
                    singleStepCustomizationFragmentF.d2 = e0Var;
                    AppCompatActivity appCompatActivityJ = gVar.J();
                    gVar.Y(singleStepCustomizationFragmentF, appCompatActivityJ != null ? appCompatActivityJ.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
                } else {
                    String str4 = V2ProgressiveCustomizationFragment.g2;
                    V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragmentQ = in.swiggy.android.commonapp.navigator.d.q(menuItemInCart, null, restaurant, true, false, true, iCartServiceO, gVar, false, true, null, strR, (26624 & 8192) != 0 ? null : null, (26624 & 16384) != 0 ? MenuItem.NON_VEG : null);
                    v2ProgressiveCustomizationFragmentQ.d2 = e0Var;
                    AppCompatActivity appCompatActivityJ2 = gVar.J();
                    gVar.Y(v2ProgressiveCustomizationFragmentQ, appCompatActivityJ2 != null ? appCompatActivityJ2.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
                }
                str2 = "impression-progressive-customization";
            } else {
                String str5 = V2CustomizationHalfFragment.i2;
                V2CustomizationHalfFragment v2CustomizationHalfFragmentH = in.swiggy.android.commonapp.navigator.a.h(null, menuItemInCart, restaurant, true, iCartServiceO, this, false, true, null, strR, (59392 & 8192) != 0 ? null : str, (59392 & 16384) != 0 ? MenuItem.NON_VEG : null, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : null);
                gVar = this;
                v2CustomizationHalfFragmentH.y1 = gVar.f57934j;
                v2CustomizationHalfFragmentH.d2 = e0Var;
                AppCompatActivity appCompatActivityJ3 = gVar.J();
                gVar.Y(v2CustomizationHalfFragmentH, appCompatActivityJ3 != null ? appCompatActivityJ3.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
                str2 = "impression-normal-customization";
            }
            String str6 = menuItemInCart.m().mId;
            in.swiggy.android.analytics.interfaces.a aVar = gVar.f57926a;
            in.swiggy.android.analytics.gtm.c cVarT = aVar.t("checkout", str2, str6, 9999);
            cVarT.getClass();
            aVar.a(cVarT);
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void o(MenuItemInCart menuItemInCart, String str, e0 e0Var, String str2, Restaurant restaurant) {
        String str3;
        g gVar = this;
        if ((menuItemInCart != null ? menuItemInCart.m() : null) != null) {
            ICartService iCartServiceO = gVar.O(restaurant);
            String strR = gVar.f57930f.R();
            if (menuItemInCart.m().x()) {
                if (gVar.w.b) {
                    String str4 = SingleStepCustomizationFragment.i2;
                    SingleStepCustomizationFragment singleStepCustomizationFragmentF = in.swiggy.android.commonapp.navigator.e.f(menuItemInCart, null, restaurant, true, false, true, iCartServiceO, gVar, false, false, null, strR, (59392 & 8192) != 0 ? null : null, (59392 & 16384) != 0 ? MenuItem.NON_VEG : null, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : null);
                    singleStepCustomizationFragmentF.y1 = gVar.f57934j;
                    singleStepCustomizationFragmentF.d2 = e0Var;
                    AppCompatActivity appCompatActivityJ = gVar.J();
                    gVar.Y(singleStepCustomizationFragmentF, appCompatActivityJ != null ? appCompatActivityJ.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
                } else {
                    String str5 = V2ProgressiveCustomizationFragment.g2;
                    V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragmentQ = in.swiggy.android.commonapp.navigator.d.q(menuItemInCart, null, restaurant, true, false, true, iCartServiceO, gVar, false, false, null, strR, (26624 & 8192) != 0 ? null : null, (26624 & 16384) != 0 ? MenuItem.NON_VEG : null);
                    v2ProgressiveCustomizationFragmentQ.d2 = e0Var;
                    AppCompatActivity appCompatActivityJ2 = gVar.J();
                    gVar.Y(v2ProgressiveCustomizationFragmentQ, appCompatActivityJ2 != null ? appCompatActivityJ2.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
                }
                str3 = "impression-progressive-customization";
            } else {
                String str6 = V2CustomizationHalfFragment.i2;
                V2CustomizationHalfFragment v2CustomizationHalfFragmentH = in.swiggy.android.commonapp.navigator.a.h(null, menuItemInCart, restaurant, true, iCartServiceO, this, false, false, null, strR, (59392 & 8192) != 0 ? null : null, (59392 & 16384) != 0 ? MenuItem.NON_VEG : null, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : null);
                gVar = this;
                v2CustomizationHalfFragmentH.y1 = gVar.f57934j;
                v2CustomizationHalfFragmentH.d2 = e0Var;
                AppCompatActivity appCompatActivityJ3 = gVar.J();
                gVar.Y(v2CustomizationHalfFragmentH, appCompatActivityJ3 != null ? appCompatActivityJ3.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
                str3 = "impression-normal-customization";
            }
            String str7 = menuItemInCart.m().mId;
            in.swiggy.android.analytics.interfaces.a aVar = gVar.f57926a;
            in.swiggy.android.analytics.gtm.c cVarT = aVar.t("checkout", str3, str7, 9999);
            cVarT.getClass();
            aVar.a(cVarT);
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void p(String str) {
        ICartService iCartServiceL = L();
        if (iCartServiceL.getCart() != null) {
            iCartServiceL.getCart().g(str);
            iCartServiceL.save();
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void q(MenuItem menuItem, Restaurant restaurant, e0 e0Var, boolean z, String str) {
        MenuItem menuItem2;
        String str2;
        g gVar = this;
        str.getClass();
        if (menuItem == null || gVar.r) {
            return;
        }
        ICartService iCartServiceO = gVar.O(restaurant);
        gVar.b0();
        gVar.R();
        gVar.s();
        String strR = gVar.f57930f.R();
        if (menuItem.x()) {
            if (gVar.w.b) {
                String str3 = SingleStepCustomizationFragment.i2;
                SingleStepCustomizationFragment singleStepCustomizationFragmentF = in.swiggy.android.commonapp.navigator.e.f(null, menuItem, restaurant, false, false, true, iCartServiceO, gVar, z, false, null, strR, (59392 & 8192) != 0 ? null : null, (59392 & 16384) != 0 ? MenuItem.NON_VEG : null, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : null);
                singleStepCustomizationFragmentF.y1 = gVar.f57934j;
                singleStepCustomizationFragmentF.d2 = e0Var;
                AppCompatActivity appCompatActivityJ = gVar.J();
                gVar.Y(singleStepCustomizationFragmentF, appCompatActivityJ != null ? appCompatActivityJ.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
            } else {
                String str4 = V2ProgressiveCustomizationFragment.g2;
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragmentQ = in.swiggy.android.commonapp.navigator.d.q(null, menuItem, restaurant, false, false, true, iCartServiceO, gVar, z, false, null, strR, (26624 & 8192) != 0 ? null : null, (26624 & 16384) != 0 ? MenuItem.NON_VEG : null);
                v2ProgressiveCustomizationFragmentQ.d2 = e0Var;
                AppCompatActivity appCompatActivityJ2 = gVar.J();
                gVar.Y(v2ProgressiveCustomizationFragmentQ, appCompatActivityJ2 != null ? appCompatActivityJ2.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
            }
            str2 = "impression-progressive-customization";
            menuItem2 = menuItem;
        } else {
            String str5 = V2CustomizationHalfFragment.i2;
            menuItem2 = menuItem;
            V2CustomizationHalfFragment v2CustomizationHalfFragmentH = in.swiggy.android.commonapp.navigator.a.h(menuItem2, null, restaurant, false, iCartServiceO, gVar, z, false, null, strR, (59392 & 8192) != 0 ? null : null, (59392 & 16384) != 0 ? MenuItem.NON_VEG : null, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : null);
            gVar = gVar;
            strR = strR;
            v2CustomizationHalfFragmentH.y1 = gVar.f57934j;
            v2CustomizationHalfFragmentH.d2 = e0Var;
            AppCompatActivity appCompatActivityJ3 = gVar.J();
            gVar.Y(v2CustomizationHalfFragmentH, appCompatActivityJ3 != null ? appCompatActivityJ3.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
            str2 = "impression-normal-customization";
        }
        boolean zE0 = com.bumptech.glide.d.e0(null);
        in.swiggy.android.analytics.interfaces.a aVar = gVar.f57926a;
        in.swiggy.android.analytics.interfaces.a aVar2 = gVar.f57926a;
        if (!zE0) {
            if (strR == null) {
                strR = "menu";
            }
            in.swiggy.android.analytics.gtm.c cVarT = aVar2.t(strR, str2, menuItem2.mId, 9999);
            cVarT.getClass();
            aVar.a(cVarT);
            return;
        }
        if (strR == null) {
            strR = "menu";
        }
        in.swiggy.android.analytics.gtm.c cVarF = aVar2.f(9999, strR, str2, menuItem2.mId, null);
        cVarF.getClass();
        aVar.a(cVarF);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final ICartService r() {
        return L();
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void s() {
        FragmentManager supportFragmentManager;
        AppCompatActivity appCompatActivityJ = J();
        Fragment fragmentFindFragmentByTag = (appCompatActivityJ == null || (supportFragmentManager = appCompatActivityJ.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentByTag("CartCommunicationServiceV2.CustomizationFrag");
        AppCompatDialogFragment appCompatDialogFragment = fragmentFindFragmentByTag instanceof AppCompatDialogFragment ? (AppCompatDialogFragment) fragmentFindFragmentByTag : null;
        if (appCompatDialogFragment != null) {
            appCompatDialogFragment.dismiss();
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void t(ComboItemInCart comboItemInCart, int i2) {
        MenuComboItem item;
        Restaurant restaurantN;
        if (comboItemInCart == null || (item = comboItemInCart.getItem()) == null || (restaurantN = N(item, null)) == null) {
            return;
        }
        E(O(restaurantN)).updateComboItemInCart(comboItemInCart, i2);
    }

    @Override // in.swiggy.android.cartkit.interfaces.a
    public final void u() {
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void updateCartWithMenuComboItem(ComboItemInCart comboItemInCart, MenuComboItem menuComboItem, int i2) {
        menuComboItem.getClass();
        Restaurant restaurantN = N(menuComboItem, null);
        if (restaurantN == null) {
            return;
        }
        ICartService iCartServiceO = O(restaurantN);
        if (i2 > 0 && iCartServiceO.getCart().a() <= 0) {
            iCartServiceO.getCart().h(m0.d(restaurantN));
        }
        E(iCartServiceO).updateCartWithMenuComboItem(comboItemInCart, menuComboItem, i2);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void v(Boolean bool, MenuItem menuItem, Restaurant restaurant) {
        boolean zBooleanValue = bool.booleanValue();
        menuItem.getClass();
        restaurant.getClass();
        if (zBooleanValue) {
            c0(null, ThemeType.LIGHT, null, menuItem, restaurant);
        } else {
            d0(menuItem, restaurant);
        }
    }

    @Override // in.swiggy.android.cartkit.interfaces.a
    public final void w() {
        this.f57933i.removeAdditionalContextKeys(W(L()), x0.b("moviebeam"));
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void x(MenuItem menuItem, Restaurant restaurant, String str, String str2, in.swiggy.android.customisationsheets.sheets.ui.f fVar) {
        menuItem.getClass();
        str.getClass();
        str2.getClass();
        if (this.r || J() == null) {
            return;
        }
        Object failure = null;
        if (Intrinsics.e(restaurant != null ? restaurant.mId : null, str)) {
            return;
        }
        b0();
        R();
        try {
            kotlin.k kVar = Result.b;
            AppCompatActivity appCompatActivityJ = J();
            if (appCompatActivityJ != null) {
                String string = appCompatActivityJ.getString(in.swiggy.android.commonapp.m.gifting_replace_cart_title, str2);
                String string2 = appCompatActivityJ.getString(in.swiggy.android.commonapp.m.gifting_replace_cart_body, str2);
                String string3 = appCompatActivityJ.getString(in.swiggy.android.commonapp.m.gifting_replace_cart_positive_cta);
                String string4 = appCompatActivityJ.getString(in.swiggy.android.commonapp.m.gifting_replace_cart_negative_cta, str2);
                this.f57931g.getClass();
                CustomDialogV4 customDialogV4L = in.swiggy.android.commonsui.ui.fragment.e.L(string, string2, string3, string4, false, ThemeType.DEFAULT, true, new in.swiggy.android.feature.collection.compose.b(22, this, str2, restaurant));
                Y(customDialogV4L, appCompatActivityJ.getSupportFragmentManager(), "dialog");
                V(appCompatActivityJ, str2, restaurant);
                customDialogV4L.A1(new f(this, menuItem, restaurant, str2, fVar));
                failure = Unit.f87273a;
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA == null) {
            return;
        }
        w.l("CartCommunicationServiceV2", thA);
    }

    @Override // in.swiggy.android.cartkit.interfaces.a
    public final void y() {
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void z(MenuItemInCart menuItemInCart, Restaurant restaurant, e0 e0Var) {
        ICartService cartService;
        Object next;
        String str;
        g gVar = this;
        if (menuItemInCart.m() == null || gVar.r) {
            return;
        }
        gVar.s();
        MenuItem menuItemM = menuItemInCart.m();
        Restaurant restaurant2 = Q(restaurant) ? restaurant : null;
        if (restaurant2 == null || (cartService = gVar.O(restaurant2)) == null) {
            cartService = gVar.f57936l;
            if (cartService == null) {
                MenuItem menuItemM2 = menuItemInCart.m();
                if (menuItemM2 != null) {
                    String str2 = menuItemM2.mRestaurantId;
                    String string = str2 != null ? StringsKt.u0(str2).toString() : null;
                    if (string == null) {
                        string = "";
                    }
                    int length = string.length();
                    ICartServiceProvider iCartServiceProvider = gVar.f57933i;
                    if (length > 0) {
                        cartService = iCartServiceProvider.getCartService(new CartServiceProviderContext(string, null, 2, null));
                    } else {
                        Iterator<T> it = iCartServiceProvider.getActiveCartEntries().iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!((MroCartEntry) next).getCart().d0(menuItemInCart));
                        MroCartEntry mroCartEntry = (MroCartEntry) next;
                        if (mroCartEntry != null) {
                            cartService = mroCartEntry.getCartService();
                        }
                    }
                }
                cartService = null;
            }
            if (cartService == null) {
                return;
            }
        }
        ICartService iCartService = cartService;
        String strR = gVar.f57930f.R();
        if (menuItemM.x()) {
            if (gVar.w.b) {
                String str3 = SingleStepCustomizationFragment.i2;
                SingleStepCustomizationFragment singleStepCustomizationFragmentF = in.swiggy.android.commonapp.navigator.e.f(menuItemInCart, null, restaurant, false, false, true, iCartService, gVar, true, true, null, strR, (59392 & 8192) != 0 ? null : null, (59392 & 16384) != 0 ? MenuItem.NON_VEG : null, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : null);
                singleStepCustomizationFragmentF.y1 = gVar.f57934j;
                singleStepCustomizationFragmentF.d2 = e0Var;
                AppCompatActivity appCompatActivityJ = gVar.J();
                gVar.Y(singleStepCustomizationFragmentF, appCompatActivityJ != null ? appCompatActivityJ.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
            } else {
                String str4 = V2ProgressiveCustomizationFragment.g2;
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragmentQ = in.swiggy.android.commonapp.navigator.d.q(menuItemInCart, null, restaurant, false, false, true, iCartService, gVar, true, true, null, strR, (26624 & 8192) != 0 ? null : null, (26624 & 16384) != 0 ? MenuItem.NON_VEG : null);
                v2ProgressiveCustomizationFragmentQ.d2 = e0Var;
                AppCompatActivity appCompatActivityJ2 = gVar.J();
                gVar.Y(v2ProgressiveCustomizationFragmentQ, appCompatActivityJ2 != null ? appCompatActivityJ2.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
            }
            str = "impression-progressive-customization";
        } else {
            menuItemM = menuItemM;
            String str5 = V2CustomizationHalfFragment.i2;
            V2CustomizationHalfFragment v2CustomizationHalfFragmentH = in.swiggy.android.commonapp.navigator.a.h(null, menuItemInCart, restaurant, false, iCartService, this, true, true, null, strR, (59392 & 8192) != 0 ? null : null, (59392 & 16384) != 0 ? MenuItem.NON_VEG : null, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : null);
            gVar = this;
            v2CustomizationHalfFragmentH.y1 = gVar.f57934j;
            v2CustomizationHalfFragmentH.d2 = e0Var;
            AppCompatActivity appCompatActivityJ3 = gVar.J();
            gVar.Y(v2CustomizationHalfFragmentH, appCompatActivityJ3 != null ? appCompatActivityJ3.getSupportFragmentManager() : null, "CartCommunicationServiceV2.CustomizationFrag");
            str = "impression-normal-customization";
        }
        String str6 = menuItemM.mId;
        in.swiggy.android.analytics.interfaces.a aVar = gVar.f57926a;
        in.swiggy.android.analytics.gtm.c cVarT = aVar.t("checkout", str, str6, 9999);
        cVarT.getClass();
        aVar.a(cVarT);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(AppCompatActivity appCompatActivity, ICartService iCartService, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.analytics.impl.a aVar2, SharedPreferences sharedPreferences, in.swiggy.android.customisationsheets.cart.b bVar, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.commoninterfaces.f fVar, in.swiggy.android.differentialapps.b bVar3, in.swiggy.android.repositories.cart.interfaces.c cVar, ICartServiceProvider iCartServiceProvider) {
        this(appCompatActivity, aVar, aVar2, sharedPreferences, bVar, iFeatureFlags, bVar2, fVar, bVar3, cVar, iCartServiceProvider);
        aVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        bVar2.getClass();
        bVar3.getClass();
        cVar.getClass();
        this.f57936l = iCartService;
    }
}
