package in.swiggy.android.menucommons.viewmodel;

import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableField;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.i;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.repositories.cart.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsData f56169a;
    public k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f56170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IMroCartService f56171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ICartService f56172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f56173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h1 f56174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f56175h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.freebieItem.model.a f56176i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MenuItem f56177j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f56178k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f56179l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f56180m;
    public final String n;
    public final boolean o;
    public final double p;
    public boolean q;
    public final ObservableField r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final HashMap v;
    public final Lazy w;
    public final Lazy x;

    public d(in.swiggy.android.tejas.feature.menu.freebieItem.model.b bVar, AnalyticsData analyticsData) {
        in.swiggy.android.tejas.generic.datamodel.a minCartAmount;
        String str;
        String str2;
        ListingMenuItem data;
        bVar.getClass();
        this.f56169a = analyticsData;
        final int i2 = 1;
        this.f56175h = true;
        in.swiggy.android.tejas.feature.menu.freebieItem.model.a aVarA = bVar.a();
        this.f56176i = aVarA;
        MenuItemV2Entity item = aVarA.getItem();
        MenuItem menuItem = (item == null || (data = item.getData()) == null) ? null : data.getMenuItem();
        this.f56177j = menuItem;
        this.f56178k = 1;
        this.f56179l = 1;
        this.f56180m = (menuItem == null || (str2 = menuItem.mName) == null) ? "" : str2;
        this.n = menuItem != null ? menuItem.h() : "";
        final int i3 = 0;
        this.o = (menuItem == null || (str = menuItem.mImagePath) == null || str.length() <= 0) ? false : true;
        in.swiggy.android.tejas.feature.menu.freebieItem.model.c freebieOffer = aVarA.getFreebieOffer();
        this.p = (freebieOffer == null || (minCartAmount = freebieOffer.getMinCartAmount()) == null) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : minCartAmount.a() / 100.0d;
        this.q = true;
        this.r = new ObservableField();
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menucommons.viewmodel.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        MenuItem menuItem2 = dVar.f56177j;
                        String strR = menuItem2 != null ? menuItem2.r() : null;
                        if (strR != null) {
                            String string = strR.equals(MenuItem.VEG) ? dVar.b().getString(in.swiggy.android.menucommons.e.item_is_veg) : dVar.b().getString(in.swiggy.android.menucommons.e.item_is_not_veg);
                            if (string != null) {
                                return string;
                            }
                        }
                        return "";
                    case 1:
                        MenuItem menuItem3 = dVar.f56177j;
                        String strR2 = menuItem3 != null ? menuItem3.r() : null;
                        if (strR2 != null) {
                            Drawable drawableF = strR2.equals(MenuItem.VEG) ? dVar.b().f(i.dls_ic_veg_12dp) : dVar.b().f(i.dls_ic_non_veg_12dp);
                            if (drawableF != null) {
                                return drawableF;
                            }
                        }
                        return dVar.b().f(i.dls_ic_veg_12dp);
                    case 2:
                        return Integer.valueOf(dVar.b().n(in.swiggy.android.menucommons.b.freebie_image_size));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar = dVar.f56170c;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.b(dVar.b().n(in.swiggy.android.menucommons.b.freebie_locked_heading_lottie_height), dVar.b().n(in.swiggy.android.menucommons.b.freebie_locked_heading_lottie_width), 224, cVar, null, dVar.f56176i.getLockedLottie(), false, true);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    default:
                        Lazy lazy = dVar.u;
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.f56170c;
                        if (cVar2 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iIntValue = ((Number) lazy.getF87262a()).intValue();
                        int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
                        MenuItem menuItem4 = dVar.f56177j;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).z(iIntValue, iIntValue2, menuItem4 != null ? menuItem4.mImagePath : null, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar2).r() : null, dVar.v, false, false);
                }
            }
        });
        this.t = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menucommons.viewmodel.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        MenuItem menuItem2 = dVar.f56177j;
                        String strR = menuItem2 != null ? menuItem2.r() : null;
                        if (strR != null) {
                            String string = strR.equals(MenuItem.VEG) ? dVar.b().getString(in.swiggy.android.menucommons.e.item_is_veg) : dVar.b().getString(in.swiggy.android.menucommons.e.item_is_not_veg);
                            if (string != null) {
                                return string;
                            }
                        }
                        return "";
                    case 1:
                        MenuItem menuItem3 = dVar.f56177j;
                        String strR2 = menuItem3 != null ? menuItem3.r() : null;
                        if (strR2 != null) {
                            Drawable drawableF = strR2.equals(MenuItem.VEG) ? dVar.b().f(i.dls_ic_veg_12dp) : dVar.b().f(i.dls_ic_non_veg_12dp);
                            if (drawableF != null) {
                                return drawableF;
                            }
                        }
                        return dVar.b().f(i.dls_ic_veg_12dp);
                    case 2:
                        return Integer.valueOf(dVar.b().n(in.swiggy.android.menucommons.b.freebie_image_size));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar = dVar.f56170c;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.b(dVar.b().n(in.swiggy.android.menucommons.b.freebie_locked_heading_lottie_height), dVar.b().n(in.swiggy.android.menucommons.b.freebie_locked_heading_lottie_width), 224, cVar, null, dVar.f56176i.getLockedLottie(), false, true);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    default:
                        Lazy lazy = dVar.u;
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.f56170c;
                        if (cVar2 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iIntValue = ((Number) lazy.getF87262a()).intValue();
                        int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
                        MenuItem menuItem4 = dVar.f56177j;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).z(iIntValue, iIntValue2, menuItem4 != null ? menuItem4.mImagePath : null, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar2).r() : null, dVar.v, false, false);
                }
            }
        });
        final int i4 = 2;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menucommons.viewmodel.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                d dVar = this.b;
                switch (i5) {
                    case 0:
                        MenuItem menuItem2 = dVar.f56177j;
                        String strR = menuItem2 != null ? menuItem2.r() : null;
                        if (strR != null) {
                            String string = strR.equals(MenuItem.VEG) ? dVar.b().getString(in.swiggy.android.menucommons.e.item_is_veg) : dVar.b().getString(in.swiggy.android.menucommons.e.item_is_not_veg);
                            if (string != null) {
                                return string;
                            }
                        }
                        return "";
                    case 1:
                        MenuItem menuItem3 = dVar.f56177j;
                        String strR2 = menuItem3 != null ? menuItem3.r() : null;
                        if (strR2 != null) {
                            Drawable drawableF = strR2.equals(MenuItem.VEG) ? dVar.b().f(i.dls_ic_veg_12dp) : dVar.b().f(i.dls_ic_non_veg_12dp);
                            if (drawableF != null) {
                                return drawableF;
                            }
                        }
                        return dVar.b().f(i.dls_ic_veg_12dp);
                    case 2:
                        return Integer.valueOf(dVar.b().n(in.swiggy.android.menucommons.b.freebie_image_size));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar = dVar.f56170c;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.b(dVar.b().n(in.swiggy.android.menucommons.b.freebie_locked_heading_lottie_height), dVar.b().n(in.swiggy.android.menucommons.b.freebie_locked_heading_lottie_width), 224, cVar, null, dVar.f56176i.getLockedLottie(), false, true);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    default:
                        Lazy lazy = dVar.u;
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.f56170c;
                        if (cVar2 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iIntValue = ((Number) lazy.getF87262a()).intValue();
                        int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
                        MenuItem menuItem4 = dVar.f56177j;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).z(iIntValue, iIntValue2, menuItem4 != null ? menuItem4.mImagePath : null, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar2).r() : null, dVar.v, false, false);
                }
            }
        });
        MenuItemV2Entity item2 = aVarA.getItem();
        this.v = p0.e(new Pair("widgetId", item2 != null ? item2.getWidgetId() : null), new Pair("id", menuItem != null ? menuItem.mId : null), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, menuItem != null ? menuItem.mRestaurantId : null));
        final int i5 = 3;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menucommons.viewmodel.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                d dVar = this.b;
                switch (i6) {
                    case 0:
                        MenuItem menuItem2 = dVar.f56177j;
                        String strR = menuItem2 != null ? menuItem2.r() : null;
                        if (strR != null) {
                            String string = strR.equals(MenuItem.VEG) ? dVar.b().getString(in.swiggy.android.menucommons.e.item_is_veg) : dVar.b().getString(in.swiggy.android.menucommons.e.item_is_not_veg);
                            if (string != null) {
                                return string;
                            }
                        }
                        return "";
                    case 1:
                        MenuItem menuItem3 = dVar.f56177j;
                        String strR2 = menuItem3 != null ? menuItem3.r() : null;
                        if (strR2 != null) {
                            Drawable drawableF = strR2.equals(MenuItem.VEG) ? dVar.b().f(i.dls_ic_veg_12dp) : dVar.b().f(i.dls_ic_non_veg_12dp);
                            if (drawableF != null) {
                                return drawableF;
                            }
                        }
                        return dVar.b().f(i.dls_ic_veg_12dp);
                    case 2:
                        return Integer.valueOf(dVar.b().n(in.swiggy.android.menucommons.b.freebie_image_size));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar = dVar.f56170c;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.b(dVar.b().n(in.swiggy.android.menucommons.b.freebie_locked_heading_lottie_height), dVar.b().n(in.swiggy.android.menucommons.b.freebie_locked_heading_lottie_width), 224, cVar, null, dVar.f56176i.getLockedLottie(), false, true);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    default:
                        Lazy lazy = dVar.u;
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.f56170c;
                        if (cVar2 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iIntValue = ((Number) lazy.getF87262a()).intValue();
                        int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
                        MenuItem menuItem4 = dVar.f56177j;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).z(iIntValue, iIntValue2, menuItem4 != null ? menuItem4.mImagePath : null, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar2).r() : null, dVar.v, false, false);
                }
            }
        });
        final int i6 = 4;
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.menucommons.viewmodel.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                d dVar = this.b;
                switch (i7) {
                    case 0:
                        MenuItem menuItem2 = dVar.f56177j;
                        String strR = menuItem2 != null ? menuItem2.r() : null;
                        if (strR != null) {
                            String string = strR.equals(MenuItem.VEG) ? dVar.b().getString(in.swiggy.android.menucommons.e.item_is_veg) : dVar.b().getString(in.swiggy.android.menucommons.e.item_is_not_veg);
                            if (string != null) {
                                return string;
                            }
                        }
                        return "";
                    case 1:
                        MenuItem menuItem3 = dVar.f56177j;
                        String strR2 = menuItem3 != null ? menuItem3.r() : null;
                        if (strR2 != null) {
                            Drawable drawableF = strR2.equals(MenuItem.VEG) ? dVar.b().f(i.dls_ic_veg_12dp) : dVar.b().f(i.dls_ic_non_veg_12dp);
                            if (drawableF != null) {
                                return drawableF;
                            }
                        }
                        return dVar.b().f(i.dls_ic_veg_12dp);
                    case 2:
                        return Integer.valueOf(dVar.b().n(in.swiggy.android.menucommons.b.freebie_image_size));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar = dVar.f56170c;
                        if (cVar != null) {
                            return in.swiggy.android.commons.utils.contextservice.c.b(dVar.b().n(in.swiggy.android.menucommons.b.freebie_locked_heading_lottie_height), dVar.b().n(in.swiggy.android.menucommons.b.freebie_locked_heading_lottie_width), 224, cVar, null, dVar.f56176i.getLockedLottie(), false, true);
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    default:
                        Lazy lazy = dVar.u;
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = dVar.f56170c;
                        if (cVar2 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        int iIntValue = ((Number) lazy.getF87262a()).intValue();
                        int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
                        MenuItem menuItem4 = dVar.f56177j;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar2).z(iIntValue, iIntValue2, menuItem4 != null ? menuItem4.mImagePath : null, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar2).r() : null, dVar.v, false, false);
                }
            }
        });
    }

    public final ICartService a() {
        String str;
        ICartService iCartService = this.f56172e;
        if (iCartService != null) {
            return iCartService;
        }
        IMroCartService iMroCartService = this.f56171d;
        if (iMroCartService == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        h1 h1Var = this.f56174g;
        if (h1Var == null) {
            Intrinsics.l("menuItemRestaurant");
            throw null;
        }
        Restaurant restaurantA = h1Var.a();
        String string = (restaurantA == null || (str = restaurantA.mId) == null) ? null : StringsKt.u0(str).toString();
        if (string == null) {
            string = "";
        }
        return CartServiceProviderExtensionsKt.getCartService(iMroCartService, new CartServiceProviderContext(string, null, 2, null));
    }

    public final k b() {
        k kVar = this.b;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final void c() {
        String strG0 = a().getCart().g0();
        h1 h1Var = this.f56174g;
        if (h1Var == null) {
            Intrinsics.l("menuItemRestaurant");
            throw null;
        }
        Restaurant restaurantA = h1Var.a();
        boolean zE = Intrinsics.e(strG0, restaurantA != null ? restaurantA.mId : null);
        ObservableField observableField = this.r;
        double d2 = this.p;
        if (!zE) {
            if (this.q) {
                return;
            }
            this.q = true;
            observableField.f(b().d(in.swiggy.android.menucommons.e.freebie_locked_state_text, s.q(d2)));
            return;
        }
        if ((a().getCart().l() >= d2 || this.q) && (a().getCart().l() < d2 || !this.q)) {
            return;
        }
        boolean z = this.q;
        this.q = !z;
        observableField.f(!z ? b().d(in.swiggy.android.menucommons.e.freebie_locked_state_text, s.q(d2)) : b().getString(in.swiggy.android.menucommons.e.freebie_unlocked_state_text));
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        a().setOnCartChangedListener(this);
        this.r.f(this.q ? b().d(in.swiggy.android.menucommons.e.freebie_locked_state_text, s.q(this.p)) : b().getString(in.swiggy.android.menucommons.e.freebie_unlocked_state_text));
        c();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f56173f;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f56169a;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (this.f56175h) {
            super.n();
            this.f56175h = false;
        }
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.a
    public final void onCartChanged() {
        c();
    }
}
