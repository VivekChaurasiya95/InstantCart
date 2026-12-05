package in.swiggy.android.foodcartcommons.services;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.databinding.ObservableBoolean;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.appevents.j;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.customisationsheets.sheets.ui.IndividualItemsBottomSheet;
import in.swiggy.android.customisationsheets.sheets.viewmodels.i;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.dish.customisation.fragments.SingleStepCustomizationFragment;
import in.swiggy.android.dish.customisation.fragments.V2CustomizationHalfFragment;
import in.swiggy.android.dish.customisation.fragments.V2ProgressiveCustomizationFragment;
import in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CustomisationCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishCustomisation;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.commonsFeature.interfaces.a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f51323m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f51324a;
    public final ICartService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.cart.interfaces.b f51325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f51326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThemeType f51327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f51328f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public IFeatureFlags f51329g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f51330h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public j9 f51331i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f51332j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final WeakReference f51333k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f51334l;

    static {
        String name;
        if (c.class.isAnonymousClass()) {
            name = c.class.getName();
            if (name.length() > 23) {
                name = name.substring(name.length() - 23, name.length());
            }
        } else {
            name = c.class.getSimpleName();
            if (name.length() > 23) {
                name = name.substring(0, 23);
            }
        }
        f51323m = name.concat(".CustomizationFrag");
    }

    public d(FragmentActivity fragmentActivity, m mVar, ICartService iCartService, in.swiggy.android.repositories.cart.interfaces.b bVar, Function0 function0, ThemeType themeType) {
        iCartService.getClass();
        bVar.getClass();
        function0.getClass();
        themeType.getClass();
        this.f51324a = mVar;
        this.b = iCartService;
        this.f51325c = bVar;
        this.f51326d = function0;
        this.f51327e = themeType;
        this.f51332j = new ObservableBoolean(false);
        this.f51333k = new WeakReference(fragmentActivity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void G(DlsBottomHalfCard dlsBottomHalfCard, FragmentManager fragmentManager, String str) {
        ((in.swiggy.android.mvvm.injection.a) dlsBottomHalfCard).f1(((in.swiggy.android.mvvm.injection.a) dlsBottomHalfCard).getN());
        in.swiggy.android.dodineoutwidgets.di.a.M(dlsBottomHalfCard, fragmentManager, str, false);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void A(MenuItem menuItem, Restaurant restaurant, String str, e0 e0Var) {
        MenuItem menuItem2;
        String str2;
        MenuItem menuItem3;
        d dVar = this;
        menuItem.getClass();
        restaurant.getClass();
        str.getClass();
        if (!menuItem.y()) {
            dVar.f51325c.incrementQuantityForMenuItem(menuItem);
            return;
        }
        if (dVar.f51334l) {
            return;
        }
        dVar.I();
        dVar.s();
        String strE = dVar.E();
        boolean zX = menuItem.x();
        ICartService iCartService = dVar.b;
        String str3 = f51323m;
        if (zX) {
            if (C(menuItem) && !iCartService.getCart().J(menuItem)) {
                dVar.K(menuItem, restaurant, true);
                return;
            }
            if (L(menuItem)) {
                dVar.K(menuItem, restaurant, false);
                return;
            }
            if (dVar.f51332j.b) {
                String str4 = SingleStepCustomizationFragment.i2;
                SingleStepCustomizationFragment singleStepCustomizationFragmentF = in.swiggy.android.commonapp.navigator.e.f(null, menuItem, restaurant, false, false, false, dVar.b, dVar, false, false, null, strE, (59392 & 8192) != 0 ? null : null, (59392 & 16384) != 0 ? MenuItem.NON_VEG : null, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : dVar.f51327e);
                singleStepCustomizationFragmentF.y1 = dVar.f51331i;
                singleStepCustomizationFragmentF.d2 = e0Var;
                G(singleStepCustomizationFragmentF, dVar.D(), str3);
                menuItem3 = menuItem;
            } else {
                String str5 = V2ProgressiveCustomizationFragment.g2;
                menuItem3 = menuItem;
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragmentQ = in.swiggy.android.commonapp.navigator.d.q(null, menuItem3, restaurant, false, false, false, dVar.b, dVar, false, false, null, strE, (26624 & 8192) != 0 ? null : null, (26624 & 16384) != 0 ? MenuItem.NON_VEG : null);
                v2ProgressiveCustomizationFragmentQ.d2 = e0Var;
                G(v2ProgressiveCustomizationFragmentQ, dVar.D(), str3);
            }
            MenuItem menuItem4 = menuItem3;
            str2 = "impression-progressive-customization";
            menuItem2 = menuItem4;
        } else {
            if (C(menuItem) && !iCartService.getCart().J(menuItem)) {
                dVar.K(menuItem, restaurant, true);
                return;
            }
            if (L(menuItem)) {
                dVar.K(menuItem, restaurant, false);
                return;
            }
            String str6 = V2CustomizationHalfFragment.i2;
            menuItem2 = menuItem;
            V2CustomizationHalfFragment v2CustomizationHalfFragmentH = in.swiggy.android.commonapp.navigator.a.h(menuItem2, null, restaurant, false, dVar.b, this, false, false, null, strE, (59392 & 8192) != 0 ? null : null, (59392 & 16384) != 0 ? MenuItem.NON_VEG : null, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : dVar.f51327e);
            dVar = this;
            strE = strE;
            v2CustomizationHalfFragmentH.y1 = dVar.f51331i;
            v2CustomizationHalfFragmentH.d2 = e0Var;
            G(v2CustomizationHalfFragmentH, dVar.D(), str3);
            str2 = "impression-normal-customization";
        }
        dVar.H(menuItem2, str2, strE);
    }

    public final boolean C(MenuItem menuItem) {
        menuItem.getClass();
        List<CustomisationCategory> list = menuItem.customisationCategory;
        list.getClass();
        boolean z = false;
        if (!list.isEmpty()) {
            List<CustomisationCategory> list2 = menuItem.customisationCategory;
            list2.getClass();
            Iterator it = ((CustomisationCategory) CollectionsKt.U(list2)).getData().iterator();
            while (it.hasNext()) {
                if (((DishCustomisation) it.next()).getIsAvailable()) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final FragmentManager D() {
        FragmentManager supportFragmentManager;
        m mVar = this.f51324a;
        if (mVar != null && (supportFragmentManager = mVar.getSupportFragmentManager()) != null) {
            return supportFragmentManager;
        }
        FragmentActivity fragmentActivity = (FragmentActivity) this.f51333k.get();
        if (fragmentActivity != null) {
            return fragmentActivity.getSupportFragmentManager();
        }
        return null;
    }

    public final String E() {
        String str = this.f51330h;
        if (str != null) {
            return str == null ? "-" : str;
        }
        String str2 = (String) this.f51326d.invoke();
        return str2 == null ? "-" : str2;
    }

    public final void F() {
        FragmentActivity fragmentActivity = (FragmentActivity) this.f51333k.get();
        Context applicationContext = fragmentActivity != null ? fragmentActivity.getApplicationContext() : null;
        SwiggyApplication swiggyApplication = applicationContext instanceof SwiggyApplication ? (SwiggyApplication) applicationContext : null;
        if (swiggyApplication != null) {
            dagger.a aVar = swiggyApplication.C0;
            if (aVar == null) {
                Intrinsics.l("injectService");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            w1 w1Var = (w1) ((in.swiggy.android.mvvm.e) obj).f57536a;
            this.f51328f = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
            this.f51329g = (IFeatureFlags) w1Var.f40463h.get();
        }
        IFeatureFlags iFeatureFlags = this.f51329g;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        ObservableBoolean observableBoolean = this.f51332j;
        observableBoolean.getClass();
        String value = iFeatureFlags.getValue("single_step_item_customization_v2");
        if (value == null) {
            value = "true";
        }
        if (!j.O(value, false)) {
            observableBoolean.f(false);
            return;
        }
        String value2 = iFeatureFlags.getValue("item_customization_preselect_socialmarker");
        if (value2 == null) {
            value2 = "test";
        }
        observableBoolean.f(!value2.equals("control"));
    }

    public final void H(MenuItem menuItem, String str, String str2) {
        menuItem.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = this.f51328f;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarT = aVar.t(str2, str, menuItem.mId, 9999);
        cVarT.getClass();
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f51328f;
        if (aVar2 != null) {
            aVar2.a(cVarT);
        } else {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
    }

    public final void I() {
        LifecycleCoroutineScope lifecycleScope;
        this.f51334l = true;
        FragmentActivity fragmentActivity = (FragmentActivity) this.f51333k.get();
        if (fragmentActivity == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(fragmentActivity)) == null) {
            return;
        }
        n.w(lifecycleScope, null, null, new LocalCartCommunicationService$setIsDialogShowing$1(this, null), 3);
    }

    public final void J(j9 j9Var) {
        this.f51331i = j9Var;
    }

    public final void K(MenuItem menuItem, Restaurant restaurant, boolean z) {
        FragmentManager supportFragmentManager;
        menuItem.getClass();
        restaurant.getClass();
        IndividualItemsBottomSheet individualItemsBottomSheetZ = in.swiggy.android.commonapp.navigator.e.z(IndividualItemsBottomSheet.f2, restaurant, menuItem, E(), z, null, this.f51327e, 112);
        in.swiggy.android.customisationsheets.cart.b bVar = new in.swiggy.android.customisationsheets.cart.b();
        d dVar = new d((FragmentActivity) this.f51333k.get(), this.f51324a, bVar, bVar, this.f51326d, this.f51327e);
        dVar.f51331i = this.f51331i;
        dVar.F();
        individualItemsBottomSheetZ.F1(this, dVar);
        m mVar = this.f51324a;
        if (mVar == null || (supportFragmentManager = mVar.getSupportFragmentManager()) == null) {
            return;
        }
        G(individualItemsBottomSheetZ, supportFragmentManager, "IndividualItemsBottomSheet");
    }

    public final boolean L(MenuItem menuItem) {
        FragmentManager supportFragmentManager;
        if (this.b.getCart().p0(menuItem) <= 0) {
            return false;
        }
        m mVar = this.f51324a;
        return !(((mVar == null || (supportFragmentManager = mVar.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentByTag("IndividualItemsBottomSheet")) instanceof IndividualItemsBottomSheet);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void e(MenuItem menuItem, Restaurant restaurant, String str) {
        menuItem.getClass();
        restaurant.getClass();
        str.getClass();
        String strE = E();
        if (!menuItem.y()) {
            this.f51325c.decrementQuantityForMenuItem(menuItem);
            return;
        }
        ICartService iCartService = this.b;
        if (iCartService.getCart().p0(menuItem) <= 1) {
            iCartService.getCart().decrementQuantityForMenuItemFromCart(iCartService.getCart().O(menuItem));
            return;
        }
        IndividualItemsBottomSheet individualItemsBottomSheetZ = in.swiggy.android.commonapp.navigator.e.z(IndividualItemsBottomSheet.f2, restaurant, menuItem, strE, false, null, this.f51327e, 120);
        in.swiggy.android.customisationsheets.cart.b bVar = new in.swiggy.android.customisationsheets.cart.b();
        d dVar = new d((FragmentActivity) this.f51333k.get(), this.f51324a, bVar, bVar, this.f51326d, this.f51327e);
        dVar.f51331i = this.f51331i;
        dVar.F();
        individualItemsBottomSheetZ.F1(this, dVar);
        G(individualItemsBottomSheetZ, D(), "IndividualItemsBottomSheet");
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void j(MenuItem menuItem, Restaurant restaurant, String str) {
        menuItem.getClass();
        restaurant.getClass();
        str.getClass();
        A(menuItem, restaurant, str, new i(1));
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final List k(MenuComboItem menuComboItem) {
        menuComboItem.getClass();
        List comboItemsInCartForComboItem = this.f51325c.getComboItemsInCartForComboItem(menuComboItem);
        comboItemsInCartForComboItem.getClass();
        return comboItemsInCartForComboItem;
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void l(MenuItem menuItem, int i2, HashMap map, Map map2, String str, Restaurant restaurant, double d2) {
        menuItem.getClass();
        this.f51325c.updateCompoundMenuItem(menuItem, i2, map, map2, str, d2);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void o(MenuItemInCart menuItemInCart, String str, e0 e0Var, String str2, Restaurant restaurant) {
        String str3;
        d dVar = this;
        menuItemInCart.getClass();
        str2.getClass();
        restaurant.getClass();
        String strE = dVar.E();
        if (menuItemInCart.m() != null) {
            if (menuItemInCart.m().x()) {
                if (dVar.f51332j.b) {
                    String str4 = SingleStepCustomizationFragment.i2;
                    SingleStepCustomizationFragment singleStepCustomizationFragmentF = in.swiggy.android.commonapp.navigator.e.f(menuItemInCart, null, restaurant, true, false, true, dVar.b, dVar, false, false, null, strE, (59392 & 8192) != 0 ? null : str, (59392 & 16384) != 0 ? MenuItem.NON_VEG : str2, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : dVar.f51327e);
                    singleStepCustomizationFragmentF.y1 = dVar.f51331i;
                    singleStepCustomizationFragmentF.d2 = e0Var;
                    FragmentManager fragmentManagerD = dVar.D();
                    if ((fragmentManagerD != null ? fragmentManagerD.findFragmentByTag("SingleStepCustomizationFragment") : null) == null) {
                        G(singleStepCustomizationFragmentF, dVar.D(), "SingleStepCustomizationFragment");
                    }
                } else {
                    String str5 = V2ProgressiveCustomizationFragment.g2;
                    V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragmentQ = in.swiggy.android.commonapp.navigator.d.q(menuItemInCart, null, restaurant, true, false, true, dVar.b, dVar, false, false, null, strE, (26624 & 8192) != 0 ? null : str, (26624 & 16384) != 0 ? MenuItem.NON_VEG : str2);
                    v2ProgressiveCustomizationFragmentQ.d2 = e0Var;
                    FragmentManager fragmentManagerD2 = dVar.D();
                    if ((fragmentManagerD2 != null ? fragmentManagerD2.findFragmentByTag("V2ProgressiveCustomizationFragment") : null) == null) {
                        G(v2ProgressiveCustomizationFragmentQ, dVar.D(), "V2ProgressiveCustomizationFragment");
                    }
                }
                str3 = "impression-progressive-customization";
            } else {
                String str6 = V2CustomizationHalfFragment.i2;
                V2CustomizationHalfFragment v2CustomizationHalfFragmentH = in.swiggy.android.commonapp.navigator.a.h(null, menuItemInCart, restaurant, true, dVar.b, this, false, false, null, strE, (59392 & 8192) != 0 ? null : str, (59392 & 16384) != 0 ? MenuItem.NON_VEG : str2, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : dVar.f51327e);
                dVar = this;
                strE = strE;
                v2CustomizationHalfFragmentH.y1 = dVar.f51331i;
                v2CustomizationHalfFragmentH.d2 = e0Var;
                FragmentManager fragmentManagerD3 = dVar.D();
                if ((fragmentManagerD3 != null ? fragmentManagerD3.findFragmentByTag("V2CustomizationHalfFragment") : null) == null) {
                    G(v2CustomizationHalfFragmentH, dVar.D(), "V2CustomizationHalfFragment");
                }
                str3 = "impression-normal-customization";
            }
            MenuItem menuItemM = menuItemInCart.m();
            menuItemM.getClass();
            dVar.H(menuItemM, str3, strE);
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void q(MenuItem menuItem, Restaurant restaurant, e0 e0Var, boolean z, String str) {
        String str2;
        d dVar = this;
        menuItem.getClass();
        restaurant.getClass();
        str.getClass();
        if (dVar.f51334l) {
            return;
        }
        dVar.I();
        dVar.s();
        String strE = dVar.E();
        boolean zX = menuItem.x();
        String str3 = f51323m;
        if (zX) {
            if (dVar.f51332j.b) {
                String str4 = SingleStepCustomizationFragment.i2;
                SingleStepCustomizationFragment singleStepCustomizationFragmentF = in.swiggy.android.commonapp.navigator.e.f(null, menuItem, restaurant, false, false, true, dVar.b, dVar, z, false, null, strE, (59392 & 8192) != 0 ? null : null, (59392 & 16384) != 0 ? MenuItem.NON_VEG : str, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : dVar.f51327e);
                singleStepCustomizationFragmentF.y1 = dVar.f51331i;
                singleStepCustomizationFragmentF.d2 = e0Var;
                G(singleStepCustomizationFragmentF, dVar.D(), str3);
            } else {
                String str5 = V2ProgressiveCustomizationFragment.g2;
                V2ProgressiveCustomizationFragment v2ProgressiveCustomizationFragmentQ = in.swiggy.android.commonapp.navigator.d.q(null, menuItem, restaurant, false, false, true, dVar.b, dVar, z, false, null, strE, (26624 & 8192) != 0 ? null : null, (26624 & 16384) != 0 ? MenuItem.NON_VEG : str);
                v2ProgressiveCustomizationFragmentQ.d2 = e0Var;
                G(v2ProgressiveCustomizationFragmentQ, dVar.D(), str3);
            }
            str2 = "impression-progressive-customization";
        } else {
            String str6 = V2CustomizationHalfFragment.i2;
            V2CustomizationHalfFragment v2CustomizationHalfFragmentH = in.swiggy.android.commonapp.navigator.a.h(menuItem, null, restaurant, false, dVar.b, dVar, z, false, null, strE, (59392 & 8192) != 0 ? null : null, (59392 & 16384) != 0 ? MenuItem.NON_VEG : str, (32768 & 59392) == 0, (59392 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ThemeType.LIGHT : dVar.f51327e);
            dVar = dVar;
            strE = strE;
            v2CustomizationHalfFragmentH.y1 = dVar.f51331i;
            v2CustomizationHalfFragmentH.d2 = e0Var;
            G(v2CustomizationHalfFragmentH, dVar.D(), str3);
            str2 = "impression-normal-customization";
        }
        dVar.H(menuItem, str2, strE);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final ICartService r() {
        return this.b;
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void s() {
        FragmentManager fragmentManagerD = D();
        Fragment fragmentFindFragmentByTag = fragmentManagerD != null ? fragmentManagerD.findFragmentByTag(f51323m) : null;
        AppCompatDialogFragment appCompatDialogFragment = fragmentFindFragmentByTag instanceof AppCompatDialogFragment ? (AppCompatDialogFragment) fragmentFindFragmentByTag : null;
        if (appCompatDialogFragment != null) {
            appCompatDialogFragment.dismiss();
        }
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void t(ComboItemInCart comboItemInCart, int i2) {
        this.f51325c.updateComboItemInCart(comboItemInCart, i2);
    }

    @Override // in.swiggy.android.commonsFeature.interfaces.a
    public final void updateCartWithMenuComboItem(ComboItemInCart comboItemInCart, MenuComboItem menuComboItem, int i2) {
        menuComboItem.getClass();
        this.f51325c.updateCartWithMenuComboItem(comboItemInCart, menuComboItem, i2);
    }

    public /* synthetic */ d(AppCompatActivity appCompatActivity, m mVar, ICartService iCartService, in.swiggy.android.repositories.cart.interfaces.b bVar, Function0 function0) {
        this(appCompatActivity, mVar, iCartService, bVar, function0, ThemeType.LIGHT);
    }
}
