package in.swiggy.android.dish.pdp.viewmodels;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ k[] B;
    public final ObservableField A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f43738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f43739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SharedPreferences f43740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ICartServiceProvider f43741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.b f43742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f43743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i f43744j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f43745k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f43746l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public IFeatureFlags f43747m;
    public dagger.b n;
    public in.swiggy.android.analytics.interfaces.a o;
    public MenuComboItem q;
    public Restaurant r;
    public AnalyticsData s;
    public final in.swiggy.android.dish.impl.a z;
    public final in.swiggy.android.commonapp.navigator.e p = new in.swiggy.android.commonapp.navigator.e(28);
    public final ObservableArrayList t = new ObservableArrayList();
    public final ObservableInt u = new ObservableInt();
    public final ObservableInt v = new ObservableInt();
    public final ObservableField w = new ObservableField();
    public final ObservableField x = new ObservableField();
    public final ObservableBoolean y = new ObservableBoolean(false);

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(a.class, "bundle", "getBundle()Landroid/os/Bundle;", 0);
        q.f87457a.getClass();
        B = new k[]{mutablePropertyReference1Impl};
    }

    public a() {
        new MutableLiveData();
        this.z = new in.swiggy.android.dish.impl.a();
        this.A = new ObservableField();
    }

    public final ICartService R3() {
        ICartServiceProvider iCartServiceProvider = this.f43741g;
        if (iCartServiceProvider == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        Restaurant restaurant = this.r;
        String str = restaurant != null ? restaurant.mId : null;
        if (str == null) {
            str = "";
        }
        return iCartServiceProvider.getCartService(new CartServiceProviderContext(str, null, 2, null));
    }

    public final in.swiggy.android.dish.impl.a S3() {
        return this.z;
    }

    public final boolean T3() {
        List<ListingMenuItem> items;
        ListingMenuItem listingMenuItem;
        MenuItem menuItem;
        MenuComboItem menuComboItem = this.q;
        return (menuComboItem == null || (items = menuComboItem.getItems()) == null || (listingMenuItem = (ListingMenuItem) CollectionsKt.firstOrNull(items)) == null || (menuItem = listingMenuItem.getMenuItem()) == null || !menuItem.mIsMealItem) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() throws Throwable {
        MenuComboItem menuComboItem;
        List<ListingMenuItem> items;
        List<ListingMenuItem> items2;
        String savingText;
        List<ListingMenuItem> items3;
        Bundle bundle = (Bundle) this.p.getValue(this, B[0]);
        Throwable th = null;
        if (bundle != null) {
            Serializable serializable = bundle.getSerializable("combo_item_data");
            this.q = (serializable == null || !(serializable instanceof MenuComboItem)) ? null : (MenuComboItem) serializable;
            Serializable serializable2 = bundle.getSerializable("item_analytics_data");
            this.s = (serializable2 == null || !(serializable2 instanceof AnalyticsData)) ? null : (AnalyticsData) serializable2;
        }
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f43739e;
        String str = "contextService";
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        this.u.f((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.c()) * 0.8d));
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f43739e;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        this.v.f((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) cVar2).b.c()) * 0.2d));
        in.swiggy.android.mvvm.services.k kVar = this.f43738d;
        String str2 = "resourcesService";
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        int i2 = in.swiggy.android.dish.j.combos_pdp_title;
        MenuComboItem menuComboItem2 = this.q;
        Integer numValueOf = Integer.valueOf((menuComboItem2 == null || (items3 = menuComboItem2.getItems()) == null) ? 0 : items3.size());
        MenuComboItem menuComboItem3 = this.q;
        String strD = kVar.d(i2, numValueOf, menuComboItem3 != null ? menuComboItem3.getComboPrice() : null);
        ObservableField observableField = this.w;
        observableField.f(strD);
        MenuComboItem menuComboItem4 = this.q;
        if (menuComboItem4 != null) {
            if (menuComboItem4.getSavingText().length() == 0) {
                in.swiggy.android.mvvm.services.k kVar2 = this.f43738d;
                if (kVar2 == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                savingText = kVar2.getString(in.swiggy.android.dish.j.combo_pdp_subtitle);
            } else {
                savingText = menuComboItem4.getSavingText();
            }
            this.x.f(savingText);
        }
        ObservableArrayList observableArrayList = this.t;
        observableArrayList.clear();
        MenuComboItem menuComboItem5 = this.q;
        if (menuComboItem5 != null && (items = menuComboItem5.getItems()) != null) {
            for (Iterator it = items.iterator(); it.hasNext(); it = it) {
                ListingMenuItem listingMenuItem = (ListingMenuItem) it.next();
                in.swiggy.android.commons.utils.contextservice.c cVar3 = this.f43739e;
                if (cVar3 == null) {
                    Throwable th2 = th;
                    Intrinsics.l(str);
                    throw th2;
                }
                in.swiggy.android.mvvm.services.k kVar3 = this.f43738d;
                if (kVar3 == null) {
                    Throwable th3 = th;
                    Intrinsics.l(str2);
                    throw th3;
                }
                SharedPreferences sharedPreferences = this.f43740f;
                if (sharedPreferences == null) {
                    Throwable th4 = th;
                    Intrinsics.l("sharedPreferences");
                    throw th4;
                }
                in.swiggy.android.repositories.interfaces.b bVar = this.f43742h;
                if (bVar == null) {
                    Throwable th5 = th;
                    Intrinsics.l("xpExperimentContext");
                    throw th5;
                }
                IFeatureFlags iFeatureFlags = this.f43747m;
                if (iFeatureFlags == null) {
                    Throwable th6 = th;
                    Intrinsics.l("featureFlags");
                    throw th6;
                }
                i iVar = this.f43744j;
                Throwable th7 = th;
                if (iVar == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw th7;
                }
                j jVar = this.f43745k;
                if (jVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw th7;
                }
                Restaurant restaurant = listingMenuItem.getRestaurant();
                String str3 = str;
                ICartService iCartServiceR3 = R3();
                String str4 = str2;
                IFeatureFlags iFeatureFlags2 = this.f43747m;
                if (iFeatureFlags2 == null) {
                    Intrinsics.l("featureFlags");
                    throw th7;
                }
                boolean zU = h0.u(restaurant, iCartServiceR3, iFeatureFlags2);
                MenuItem menuItem = listingMenuItem.getMenuItem();
                ICartService iCartServiceR4 = R3();
                in.swiggy.android.repositories.interfaces.a aVar = this.f43746l;
                if (aVar == null) {
                    Intrinsics.l("mUser");
                    throw th7;
                }
                IFeatureFlags iFeatureFlags3 = this.f43747m;
                if (iFeatureFlags3 == null) {
                    Intrinsics.l("featureFlags");
                    throw th7;
                }
                in.swiggy.dls.componentkit.srp.d dVarY = h0.y(restaurant, menuItem, iCartServiceR4, iFeatureFlags3, aVar, false);
                if (dVarY != null && zU) {
                    in.swiggy.android.mvvm.services.k kVar4 = this.f43738d;
                    if (kVar4 == null) {
                        Intrinsics.l(str4);
                        throw th7;
                    }
                    int i3 = in.swiggy.android.dish.j.combos_pdp_title;
                    MenuComboItem menuComboItem6 = this.q;
                    Integer numValueOf2 = Integer.valueOf((menuComboItem6 == null || (items2 = menuComboItem6.getItems()) == null) ? 0 : items2.size());
                    MenuComboItem menuComboItem7 = this.q;
                    observableField.f(kVar4.d(i3, numValueOf2, menuComboItem7 != null ? menuComboItem7.getFormattedComboPotentialDiscountPrice() : th7));
                }
                in.swiggy.android.commons.utils.a aVar2 = this.f43743i;
                if (aVar2 == null) {
                    Intrinsics.l("appBuildDetails");
                    throw th7;
                }
                observableArrayList.add(new c(listingMenuItem, cVar3, kVar3, sharedPreferences, bVar, iFeatureFlags, iVar, jVar, dVarY, ((in.swiggy.android.dependencyconfig.d) aVar2).a(), listingMenuItem.getMenuItem().mIsMealItem));
                th = th7;
                str = str3;
                str2 = str4;
            }
        }
        Throwable th8 = th;
        if (T3() && (menuComboItem = this.q) != null) {
            ListingMenuItem listingMenuItem2 = (ListingMenuItem) CollectionsKt.firstOrNull(menuComboItem.getItems());
            Restaurant restaurant2 = listingMenuItem2 != null ? listingMenuItem2.getRestaurant() : th8;
            this.r = restaurant2;
            in.swiggy.android.tejas.feature.meal.a aVar3 = in.swiggy.android.tejas.feature.meal.a.INSTANCE;
            IFeatureFlags iFeatureFlags4 = this.f43747m;
            if (iFeatureFlags4 == null) {
                Intrinsics.l("featureFlags");
                throw th8;
            }
            aVar3.getClass();
            String strA = in.swiggy.android.tejas.feature.meal.a.a(iFeatureFlags4);
            d0 viewModelScope = ViewModelKt.getViewModelScope(this);
            MenuComboPdpFragmentViewModel$initAipRxRowAndFooter$viewModel$1 menuComboPdpFragmentViewModel$initAipRxRowAndFooter$viewModel$1 = new MenuComboPdpFragmentViewModel$initAipRxRowAndFooter$viewModel$1(0, this, a.class, "dismiss", "dismiss()V", 0);
            MenuComboPdpFragmentViewModel$initAipRxRowAndFooter$viewModel$2 menuComboPdpFragmentViewModel$initAipRxRowAndFooter$viewModel$2 = new MenuComboPdpFragmentViewModel$initAipRxRowAndFooter$viewModel$2(1, this, a.class, "trackMealClick", "trackMealClick(Ljava/lang/String;)V", 0);
            viewModelScope.getClass();
            String comboPrice = menuComboItem.getComboPrice();
            String strikePrice = menuComboItem.getStrikePrice();
            String str5 = (StringsKt.T(strikePrice) || strikePrice.equals(comboPrice)) ? th8 : strikePrice;
            String outOfStockMessage = menuComboItem.getOutOfStockMessage();
            in.swiggy.android.dish.pdp.views.b bVar2 = new in.swiggy.android.dish.pdp.views.b(comboPrice, strA, str5, new ObservableInt(), null, menuComboItem, restaurant2, !menuComboItem.isInStock(), outOfStockMessage.length() > 0 ? outOfStockMessage : th8, viewModelScope, menuComboPdpFragmentViewModel$initAipRxRowAndFooter$viewModel$1, menuComboPdpFragmentViewModel$initAipRxRowAndFooter$viewModel$2);
            dagger.b bVar3 = this.n;
            if (bVar3 == null) {
                Intrinsics.l("footerViewModelInjector");
                throw th8;
            }
            bVar3.injectMembers(bVar2);
            bVar2.init();
            this.A.f(bVar2);
        }
    }
}
