package in.swiggy.android.widget.rxcards.viewmodels.rig;

import android.text.Spanned;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dishkit.d0;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.menucommons.utils.AppTypeRatingConfig;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.android.widget.rig.compose.p0;
import in.swiggy.dls.componentkit.menuitem.RatingInfoSize;
import in.swiggy.dls.componentkit.menuitem.z;
import in.swiggy.dls.componentkit.srp.RatingLayout;
import in.swiggy.dls.componentkit.srp.RatingPosition;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public class c implements in.swiggy.android.mvvm.base.a, in.swiggy.swiggy.mxn_kit.interfaces.a {
    public final String A;
    public final boolean B;
    public LambdaSubscriber C;
    public MenuItemV2Entity D;
    public in.swiggy.android.repositories.cart.interfaces.cart.a E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;
    public final boolean J;
    public final boolean K;
    public final com.google.android.gms.measurement.internal.v L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingMenuItem f78047a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f78048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f78049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f78050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f78051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f78052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dishkit.interfaces.a f78053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f78054i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f78055j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f78056k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f78057l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RequestContextMetadata f78058m;
    public final String n;
    public final boolean o;
    public final boolean p;
    public final in.swiggy.android.commonsui.utils.dls.j q;
    public final in.swiggy.android.commonsui.utils.dls.i r;
    public final ICartService s;
    public final in.swiggy.android.commons.utils.contextservice.c t;
    public final in.swiggy.android.mvvm.services.k u;
    public final in.swiggy.android.analytics.interfaces.a v;
    public final in.swiggy.android.commons.utils.a w;
    public final IFeatureFlags x;
    public final in.swiggy.android.commonsui.view.fonts.d y;
    public final ObservableField z;

    public c(ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, io.reactivex.internal.disposables.a aVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.listingkit.handlers.a aVar3, in.swiggy.android.dishkit.interfaces.a aVar4, in.swiggy.android.listingkit.interfaces.k kVar, int i2, String str, HashMap map, RequestContextMetadata requestContextMetadata, String str2, boolean z, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5, boolean z2) {
        restaurant.getClass();
        aVar.getClass();
        kVar.getClass();
        aVar5.getClass();
        this.f78047a = listingMenuItem;
        this.b = restaurant;
        this.f78048c = analyticsData;
        this.f78049d = bVar;
        this.f78050e = aVar;
        this.f78051f = aVar2;
        this.f78052g = aVar3;
        this.f78053h = aVar4;
        this.f78054i = kVar;
        this.f78055j = i2;
        this.f78056k = str;
        this.f78057l = map;
        this.f78058m = requestContextMetadata;
        this.n = str2;
        this.o = z;
        this.p = z2;
        this.q = aVar5.f72928c;
        this.r = aVar5.f72929d;
        ICartServiceProvider iCartServiceProvider = aVar5.f72937l;
        String str3 = restaurant.mId;
        str3.getClass();
        int i3 = 2;
        this.s = iCartServiceProvider.getCartService(new CartServiceProviderContext(str3, null, 2, null));
        this.t = aVar5.b;
        this.u = aVar5.f72927a;
        this.v = aVar5.f72930e;
        this.w = aVar5.q;
        this.x = aVar5.f72938m;
        this.y = aVar5.v;
        this.z = new ObservableField(0);
        boolean zQ = restaurant.q();
        String strM = listingMenuItem.getMenuItem().mIsInStock ? null : listingMenuItem.getMenuItem().m();
        this.A = strM;
        int i4 = 1;
        this.B = zQ && (strM == null || strM.length() == 0);
        if (listingMenuItem.getMenuItem().y()) {
            String strM2 = listingMenuItem.getMenuItem().m();
            strM2.getClass();
            StringsKt.T(strM2);
        }
        this.F = LazyKt.lazy(new a(this, i4));
        this.G = LazyKt.lazy(new a(this, i3));
        this.H = LazyKt.lazy(new in.swiggy.android.widget.restaurant.commons.i(17));
        this.I = LazyKt.lazy(new a(this, 3));
        String str4 = listingMenuItem.getMenuItem().mName;
        this.J = !(str4 == null || StringsKt.T(str4));
        String str5 = listingMenuItem.getMenuItem().rating;
        str5.getClass();
        this.K = str5.length() > 0;
        this.L = new com.google.android.gms.measurement.internal.v(28);
    }

    public final in.swiggy.dls.componentkit.srp.b a() {
        Spanned spannedQ;
        String strH;
        z zVar;
        h bVar;
        boolean zU = this.f78047a.getMenuItem().u();
        Lazy lazy = this.I;
        if (zU) {
            boolean zBooleanValue = ((Boolean) lazy.getF87262a()).booleanValue();
            ListingMenuItem listingMenuItem = this.f78047a;
            spannedQ = zBooleanValue ? kotlin.jvm.internal.m.Q(listingMenuItem.getMenuItem().g()) : kotlin.jvm.internal.m.Q(listingMenuItem.getMenuItem().f());
            strH = this.f78047a.getMenuItem().h();
        } else {
            boolean zBooleanValue2 = ((Boolean) lazy.getF87262a()).booleanValue();
            ListingMenuItem listingMenuItem2 = this.f78047a;
            spannedQ = zBooleanValue2 ? kotlin.jvm.internal.m.Q(listingMenuItem2.getMenuItem().i()) : kotlin.jvm.internal.m.Q(listingMenuItem2.getMenuItem().h());
            strH = null;
        }
        Spanned spanned = spannedQ;
        HashMap map = new HashMap();
        HashMap map2 = this.f78057l;
        if (map2 != null) {
            map.putAll(map2);
        }
        RatingsPresentationConfig ratingsPresentationConfig = this.f78047a.getMenuItem().ratingsPresentationConfig;
        if (ratingsPresentationConfig != null) {
            ratingsPresentationConfig.getBgGradient();
        }
        String str = this.f78047a.getMenuItem().mName;
        str.getClass();
        int i2 = this.f78047a.getMenuItem().mIsVeg ? in.swiggy.android.dls.i.dls_ic_veg_12dp : in.swiggy.android.dls.i.dls_ic_non_veg_12dp;
        String str2 = this.f78047a.getMenuItem().mImagePath;
        str2.getClass();
        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(this.q, false, null, null, false, false, 511);
        in.swiggy.android.commonsui.utils.dls.i iVar = this.r;
        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(str2, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.android.commons.liteListing.g.f31891a.b ? -1 : in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color, false, null, true, 14));
        String str3 = this.f78047a.getMenuItem().rating;
        str3.getClass();
        if (str3.length() > 0) {
            String str4 = this.f78047a.getMenuItem().ratingCountV2;
            str4.getClass();
            int length = str4.length();
            ListingMenuItem listingMenuItem3 = this.f78047a;
            float fR = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (length > 0) {
                String str5 = listingMenuItem3.getMenuItem().rating;
                if (str5 != null) {
                    fR = com.facebook.appevents.j.R(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str5);
                }
                zVar = new z(fR, this.u.d(d0.string_with_peranthisis, this.f78047a.getMenuItem().ratingCountV2), true, false, null, RatingInfoSize.Small, 0, null, null, null, 0, 4048);
            } else {
                String str6 = listingMenuItem3.getMenuItem().rating;
                if (str6 != null) {
                    fR = com.facebook.appevents.j.R(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str6);
                }
                zVar = new z(fR, null, true, false, null, RatingInfoSize.Small, 0, null, null, null, 0, 4048);
            }
        } else {
            zVar = null;
        }
        MenuItem menuItem = this.f78047a.getMenuItem();
        in.swiggy.android.mvvm.services.k kVar = this.u;
        int i3 = d0.string_with_peranthisis;
        in.swiggy.android.menucommons.utils.a aVar = AppTypeRatingConfig.Companion;
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) this.w).a();
        aVar.getClass();
        in.swiggy.dls.componentkit.menuitem.rating.e eVarA = in.swiggy.android.menucommons.utils.b.a(menuItem, kVar, i3, in.swiggy.android.menucommons.utils.a.a(appTypeA));
        if (this.B) {
            bVar = new in.swiggy.dls.componentkit.menuitem.a(new a(this, 0), new a(this, 4), new CompactItemViewModel$getDataModelOfCompact$2(0, this, c.class, "launchCart", "launchCart()V", 0), "", (ThemeType) null, this.o ? AddItemButtonV2Variant.DROP_SHADOW : AddItemButtonV2Variant.DEFAULT, 48);
        } else {
            bVar = new in.swiggy.dls.componentkit.menuitem.b(this.A);
        }
        Integer num = (Integer) this.z.b;
        boolean z = !this.B;
        String str7 = this.b.mId;
        str7.getClass();
        String str8 = this.f78047a.getMenuItem().imageOverlayText;
        str8.getClass();
        HashMap map3 = this.f78057l;
        String str9 = map3 != null ? (String) map3.get("tab_name") : null;
        if (str9 == null) {
            str9 = "";
        }
        boolean zEquals = str9.equals("Dishes");
        AppType appTypeA2 = ((in.swiggy.android.dependencyconfig.d) this.w).a();
        int[] iArr = b.f78046a;
        RatingLayout ratingLayout = iArr[appTypeA2.ordinal()] == 1 ? RatingLayout.GRADIENT_HORIZONTAL_RATING : RatingLayout.NORMAL_HORIZONTAL_RATING;
        RatingPosition ratingPosition = iArr[((in.swiggy.android.dependencyconfig.d) this.w).a().ordinal()] == 1 ? RatingPosition.RATING_BELOW_PRICE : RatingPosition.RATING_BELOW_PRICE;
        ThemeType themeTypeU = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(((in.swiggy.android.dependencyconfig.d) this.w).a());
        MenuItemOfferCategory menuItemOfferCategory = this.f78047a.getMenuItem().offerCategory;
        return new in.swiggy.dls.componentkit.srp.b(str, i2, spanned, strH, eVar, zVar, eVarA, bVar, num, new in.swiggy.android.widget.menu.filter.badge.compose.b(15, this, map), Boolean.valueOf(z), str8, str7, zEquals, null, ratingLayout, ratingPosition, themeTypeU, false, new in.swiggy.dls.componentkit.srp.e(menuItemOfferCategory != null ? in.swiggy.android.accounts.utils.b.F(menuItemOfferCategory) : null, this.f78047a.getMenuItem().offerHeader, this.f78047a.getMenuItem().offerSubHeader), null, 24200192);
    }

    public final void c() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.E;
        if (aVar == null) {
            Intrinsics.l("cart");
            throw null;
        }
        ListingMenuItem listingMenuItem = this.f78047a;
        int iC0 = aVar.c0(listingMenuItem.getMenuItem());
        ObservableField observableField = this.z;
        Integer num = (Integer) observableField.b;
        int iIntValue = num != null ? num.intValue() : 0;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.t;
        in.swiggy.android.mvvm.services.k kVar = this.u;
        if (iIntValue < iC0) {
            if (iC0 == 1) {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(c.class, kVar.getString(d0.cart_item_added_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(c.class, kVar.d(d0.cart_item_added_content_description, listingMenuItem.getMenuItem().mName, Integer.valueOf(iC0)));
            }
        } else if (iIntValue > iC0) {
            if (iC0 == 0) {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(c.class, kVar.getString(d0.cart_item_removed_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(c.class, kVar.d(d0.cart_item_removed_content_description, listingMenuItem.getMenuItem().mName, Integer.valueOf(iC0)));
            }
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar2 = this.E;
        if (aVar2 != null) {
            observableField.f(Integer.valueOf(aVar2.c0(listingMenuItem.getMenuItem())));
        } else {
            Intrinsics.l("cart");
            throw null;
        }
    }

    @Override // in.swiggy.swiggy.mxn_kit.interfaces.a
    public final String d(String str) {
        String str2;
        String context = this.f78048c.getContext();
        if (context == null) {
            context = "{}";
        }
        Restaurant restaurant = this.b;
        String strB = in.swiggy.android.searchutils.c.b(context, "adFlag", String.valueOf(restaurant.isPromoted));
        String str3 = this.f78047a.getMenuItem().mImagePath;
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.e(in.swiggy.android.searchutils.c.f(in.swiggy.android.searchutils.c.a(strB, !(str3 == null || str3.length() == 0)), str), String.valueOf(this.f78055j)), "source_item_id", ""), "source_item_section", ""), "section", "cross sell");
        ArrayList arrayList = new ArrayList();
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.E;
        if (aVar == null) {
            Intrinsics.l("cart");
            throw null;
        }
        Iterator it = aVar.B().iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemInCart) it.next()).m().mId);
        }
        String strD2 = in.swiggy.android.searchutils.c.d(strD, "soft_cart_items", arrayList.toString());
        String str4 = restaurant.mId;
        str4.getClass();
        String strD3 = in.swiggy.android.searchutils.c.d(strD2, "restaurantid", str4);
        HashMap map = this.f78057l;
        if (map != null && (str2 = (String) map.get("tab_name")) != null) {
            strD3 = in.swiggy.android.searchutils.c.d(strD3, "tab_name", str2);
        }
        String str5 = this.n;
        String strD4 = in.swiggy.android.searchutils.c.d(strD3, "rig_title", str5 != null ? str5 : "");
        String str6 = this.f78056k;
        return str6 != null ? in.swiggy.android.searchutils.c.d(strD4, "requestId", str6) : strD4;
    }

    public void e(HashMap map) {
        AnalyticsData analyticsData = this.f78048c;
        f(analyticsData.getPosition(), "click-item-image");
        in.swiggy.android.dishkit.interfaces.a aVar = this.f78053h;
        if (aVar != null) {
            AnalyticsData analyticsDataCopyWithModifiedContext = analyticsData.copyWithModifiedContext(d(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE));
            aVar.F(this.f78047a, this.f78058m, analyticsDataCopyWithModifiedContext, (224 & 64) != 0 ? null : null, this.b, map, (224 & 32) != 0 ? new in.swiggy.android.discovery.utils.cache.c(19) : null, (224 & 128) != 0 ? false : false);
        }
    }

    public void f(Integer num, String str) {
        AnalyticsData analyticsData = this.f78048c;
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        if (value == null) {
            value = "";
        }
        String str2 = value;
        int iIntValue = num != null ? num.intValue() : 0;
        String strD = d("direct");
        in.swiggy.android.analytics.interfaces.a aVar = this.v;
        in.swiggy.android.analytics.gtm.c cVarF = aVar.f(iIntValue, screenName, str, str2, strD);
        cVarF.getClass();
        if (this.p && (str.equals("click-item-add") || str.equals("click-item-image"))) {
            RequestContextMetadata contextMetadata = ((RestaurantEntity) this.G.getF87262a()).getContextMetadata();
            HighPriorityMetaData highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null;
            this.L.getClass();
            aVar.b(com.google.android.gms.measurement.internal.v.n(cVarF, highPriorityMetaData, this.b));
        }
        aVar.d(cVarF);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public void init() {
        ICartService iCartService = this.s;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        cart.getClass();
        this.E = cart;
        ListingMenuItem listingMenuItem = this.f78047a;
        MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(listingMenuItem, null, true, null, null, null, null, 96, null);
        String str = listingMenuItem.getMenuItem().mId;
        str.getClass();
        MenuScrollConfig menuScrollConfig = listingMenuItem.getMenuItem().menuScrollConfig;
        Lazy lazy = this.G;
        menuItemV2Entity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str, menuScrollConfig, ((RestaurantEntity) lazy.getF87262a()).getCta(), (in.swiggy.android.menucommons.generator.b) this.H.getF87262a(), (RestaurantEntity) lazy.getF87262a(), this.f78057l));
        this.D = menuItemV2Entity;
        c();
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.C);
        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) iCartService.subscribeMenuItemChanged(listingMenuItem.getMenuItem().mId).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget.rdg.compose.factory.b(14, new a0(this, 10)), new in.swiggy.android.widget.rdg.compose.factory.b(15, new p0(16)));
        this.C = lambdaSubscriber;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, this.f78050e);
    }
}
