package in.swiggy.android.widget.rxcards.viewmodels.rig;

import android.text.Spanned;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.dls.componentkit.menuitem.DietaryClassification;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements in.swiggy.android.mvvm.base.a, in.swiggy.swiggy.mxn_kit.interfaces.a, in.swiggy.swiggy.mxn_kit.interfaces.b {
    public final boolean A;
    public final ObservableField B;
    public final boolean C;
    public final String D;
    public final boolean E;
    public final Lazy F;
    public MenuItemV2Entity G;
    public final Lazy H;
    public final Lazy I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingMenuItem f78074a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f78075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f78076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f78077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dishkit.interfaces.a f78078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f78079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f78080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f78081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f78082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f78083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f78084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RequestContextMetadata f78085m;
    public final String n;
    public final AnalyticsData o;
    public final Lazy p;
    public final c0 q;
    public final IFeatureFlags r;
    public final in.swiggy.android.analytics.interfaces.a s;
    public final in.swiggy.android.mvvm.services.k t;
    public final in.swiggy.android.commons.utils.contextservice.c u;
    public final ICartService v;
    public final in.swiggy.android.commonsui.utils.dls.j w;
    public final in.swiggy.android.commonsui.utils.dls.i x;
    public in.swiggy.android.repositories.cart.interfaces.cart.a y;
    public LambdaSubscriber z;

    /* JADX WARN: Code duplicated, block: B:14:0x00a9  */
    public m(ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, io.reactivex.internal.disposables.a aVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.dishkit.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar, int i2, in.swiggy.android.listingkit.handlers.a aVar4, in.swiggy.android.analytics.attribution.b bVar, HashMap map, String str, RequestContextMetadata requestContextMetadata, String str2, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5, AnalyticsData analyticsData2) {
        boolean z;
        restaurant.getClass();
        aVar.getClass();
        kVar.getClass();
        aVar5.getClass();
        this.f78074a = listingMenuItem;
        this.b = restaurant;
        this.f78075c = analyticsData;
        this.f78076d = aVar;
        this.f78077e = aVar2;
        this.f78078f = aVar3;
        this.f78079g = kVar;
        this.f78080h = i2;
        this.f78081i = aVar4;
        this.f78082j = bVar;
        this.f78083k = map;
        this.f78084l = str;
        this.f78085m = requestContextMetadata;
        this.n = str2;
        this.o = analyticsData2;
        boolean z2 = false;
        z2 = false;
        this.p = LazyKt.lazy(new k(this, false ? 1 : 0));
        this.q = aVar5.r;
        this.r = aVar5.f72938m;
        this.s = aVar5.f72930e;
        this.t = aVar5.f72927a;
        this.u = aVar5.b;
        ICartServiceProvider iCartServiceProvider = aVar5.f72937l;
        String str3 = restaurant.mId;
        str3.getClass();
        this.v = iCartServiceProvider.getCartService(new CartServiceProviderContext(str3, null, 2, null));
        this.w = aVar5.f72928c;
        this.x = aVar5.f72929d;
        String str4 = restaurant.adTrackingID;
        this.A = !(str4 == null || StringsKt.T(str4));
        this.B = new ObservableField(0);
        if (listingMenuItem.getMenuItem().y()) {
            String strM = listingMenuItem.getMenuItem().m();
            strM.getClass();
            if (StringsKt.T(strM)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.C = z;
        boolean zQ = restaurant.q();
        String strM2 = listingMenuItem.getMenuItem().mIsInStock ? null : listingMenuItem.getMenuItem().m();
        this.D = strM2;
        if (zQ && (strM2 == null || strM2.length() == 0)) {
            z2 = true;
        }
        this.E = z2;
        this.F = LazyKt.lazy(new k(this, 4));
        this.H = LazyKt.lazy(new k(this, 5));
        this.I = LazyKt.lazy(new k(this, 6));
        this.J = LazyKt.lazy(new in.swiggy.android.widget.restaurant.commons.i(19));
        this.K = LazyKt.lazy(new k(this, 7));
        this.L = LazyKt.lazy(new k(this, 8));
    }

    public final in.swiggy.android.repositories.cart.interfaces.cart.a a() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.y;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("cart");
        throw null;
    }

    public final in.swiggy.dls.componentkit.menuitem.c0 b() {
        boolean z;
        h bVar;
        Spanned spannedP;
        String strH;
        in.swiggy.dls.componentkit.menuitem.s sVar;
        String string = this.C ? this.t.getString(in.swiggy.android.commonsui.ui.n.customization_available) : "";
        boolean z2 = this.E;
        if (z2) {
            z = z2;
            bVar = new in.swiggy.dls.componentkit.menuitem.a(new k(this, 3), new k(this, 2), new HorizontalRxDishRevampedToingItemViewModel$createDataModel$actionBtn$1(0, this, m.class, "launchCart", "launchCart()V", 0), string, ThemeType.TOING, (AddItemButtonV2Variant) null, 96);
        } else {
            z = z2;
            bVar = new in.swiggy.dls.componentkit.menuitem.b(this.D);
        }
        h hVar = bVar;
        ListingMenuItem listingMenuItem = this.f78074a;
        if (listingMenuItem.getMenuItem().u()) {
            spannedP = listingMenuItem.getMenuItem().o();
            strH = listingMenuItem.getMenuItem().h();
        } else {
            spannedP = listingMenuItem.getMenuItem().p();
            strH = "";
        }
        Spanned spanned = spannedP;
        TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_MEDIUM;
        int i2 = in.swiggy.dls.componentkit.e.dls_ck_dimen_4dp;
        String str = listingMenuItem.getMenuItem().mImagePath;
        String str2 = (str == null || str.length() == 0) ? null : listingMenuItem.getMenuItem().mImagePath;
        List<DishImageBadge> list = listingMenuItem.getMenuItem().itemOverlayTags;
        list.getClass();
        DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list);
        if (dishImageBadge != null) {
            sVar = new in.swiggy.dls.componentkit.menuitem.s(new in.swiggy.android.dls.imageloading.e(dishImageBadge.getImageId(), in.swiggy.android.commonsui.utils.dls.j.b(this.w, false, 0, 0, true, false, 496), in.swiggy.android.commonsui.utils.dls.i.c(this.x, 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 25)));
        } else {
            sVar = null;
        }
        String str3 = listingMenuItem.getMenuItem().mName;
        str3.getClass();
        in.swiggy.dls.componentkit.menuitem.q qVar = new in.swiggy.dls.componentkit.menuitem.q(str3, spanned, Intrinsics.e(listingMenuItem.getMenuItem().r(), MenuItem.VEG) ? DietaryClassification.VEG : DietaryClassification.NON_VEG, null, null, null, null, null, null, null, in.swiggy.android.accounts.utils.b.F(listingMenuItem.getMenuItem().offerCategory), listingMenuItem.getMenuItem().offerHeader, listingMenuItem.getMenuItem().offerSubHeader, null, 0, 102392);
        String str4 = str2 == null ? "" : str2;
        in.swiggy.android.dls.imageloading.d dVar = new in.swiggy.android.dls.imageloading.d(in.swiggy.android.commonsui.utils.dls.j.b(this.w, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.x, 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 27));
        Integer num = (Integer) this.B.b;
        in.swiggy.android.dls.a aVar = new in.swiggy.android.dls.a("", "");
        List<DishImageBadge> list2 = listingMenuItem.getMenuItem().imageBadges;
        list2.getClass();
        return new in.swiggy.dls.componentkit.menuitem.c0(qVar, str4, dVar, sVar, null, num, hVar, aVar, new k(this, 1), strH, null, false, null, null, null, androidx.camera.core.impl.utils.executor.i.v(list2), null, p0.e(new Pair(XPKeys.USE_OVERLAY2, String.valueOf(this.q.b()))), Integer.valueOf(((Number) this.K.getF87262a()).intValue()), Integer.valueOf(((Number) this.L.getF87262a()).intValue()), Boolean.valueOf(!z), null, null, 0, null, null, null, null, textStyleV2, null, i2, null, null, null, null, null, null, null, null, 0, -4015616, 16378);
    }

    public final void c() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarA = a();
        ListingMenuItem listingMenuItem = this.f78074a;
        int iC0 = aVarA.c0(listingMenuItem.getMenuItem());
        ObservableField observableField = this.B;
        Integer num = (Integer) observableField.b;
        int iIntValue = num != null ? num.intValue() : 0;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.u;
        in.swiggy.android.mvvm.services.k kVar = this.t;
        if (iIntValue < iC0) {
            if (iC0 == 1) {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(l.class, kVar.getString(in.swiggy.android.widget.rxcards.g.cart_item_added_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(l.class, kVar.d(in.swiggy.android.widget.rxcards.g.cart_item_added_content_description, listingMenuItem.getMenuItem().mName, Integer.valueOf(iC0)));
            }
        } else if (iIntValue > iC0) {
            if (iC0 == 0) {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(l.class, kVar.getString(in.swiggy.android.widget.rxcards.g.cart_item_removed_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(l.class, kVar.d(in.swiggy.android.widget.rxcards.g.cart_item_removed_content_description, listingMenuItem.getMenuItem().mName, Integer.valueOf(iC0)));
            }
        }
        observableField.f(Integer.valueOf(a().c0(listingMenuItem.getMenuItem())));
    }

    @Override // in.swiggy.swiggy.mxn_kit.interfaces.a
    public final String d(String str) {
        String str2;
        String context = this.f78075c.getContext();
        if (context == null) {
            context = "{}";
        }
        Restaurant restaurant = this.b;
        String strB = in.swiggy.android.searchutils.c.b(context, "adFlag", String.valueOf(restaurant.isPromoted));
        String str3 = this.f78074a.getMenuItem().mImagePath;
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.e(in.swiggy.android.searchutils.c.f(in.swiggy.android.searchutils.c.a(strB, !(str3 == null || str3.length() == 0)), "direct"), String.valueOf(this.f78080h)), "source_item_id", ""), "source_item_section", ""), "section", "cross sell");
        ArrayList arrayList = new ArrayList();
        Iterator it = a().B().iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemInCart) it.next()).m().mId);
        }
        String strD2 = in.swiggy.android.searchutils.c.d(strD, "soft_cart_items", arrayList.toString());
        String str4 = restaurant.mId;
        str4.getClass();
        String strD3 = in.swiggy.android.searchutils.c.d(strD2, "restaurantid", str4);
        HashMap map = this.f78083k;
        if (map != null && (str2 = (String) map.get("tab_name")) != null) {
            strD3 = in.swiggy.android.searchutils.c.d(strD3, "tab_name", str2);
        }
        String str5 = this.n;
        String strD4 = in.swiggy.android.searchutils.c.d(strD3, "rig_title", str5 != null ? str5 : "");
        String str6 = this.f78084l;
        if (str6 != null) {
            strD4 = in.swiggy.android.searchutils.c.d(strD4, "requestId", str6);
        }
        if (!this.A) {
            return strD4;
        }
        String str7 = restaurant.adTrackingID;
        str7.getClass();
        return in.swiggy.android.searchutils.c.d(strD4, "adTrackingId", str7);
    }

    public final void e() {
        Map widgetAttributes;
        in.swiggy.android.analytics.attribution.b bVar = this.f78082j;
        if (bVar != null) {
            in.swiggy.android.analytics.attribution.a additionalEventDetails = bVar.getAdditionalEventDetails();
            LinkedHashMap linkedHashMap = (additionalEventDetails == null || (widgetAttributes = additionalEventDetails.getWidgetAttributes()) == null) ? new LinkedHashMap() : new LinkedHashMap(widgetAttributes);
            linkedHashMap.put("item_id", this.f78074a.getMenuItem().mId);
            in.swiggy.android.analytics.attribution.a additionalEventDetails2 = bVar.getAdditionalEventDetails();
            this.s.k(in.swiggy.android.analytics.attribution.b.a(bVar, additionalEventDetails2 == null ? null : new in.swiggy.android.analytics.attribution.a(additionalEventDetails2.getFilter(), additionalEventDetails2.getSort(), additionalEventDetails2.getVPos(), additionalEventDetails2.getHPos(), additionalEventDetails2.getAdType(), additionalEventDetails2.getExtras(), additionalEventDetails2.getExtraContext(), additionalEventDetails2.getParentSrw(), additionalEventDetails2.getExtras2(), additionalEventDetails2.getWidgetId(), additionalEventDetails2.getRequestId(), additionalEventDetails2.getAdsCid(), additionalEventDetails2.getSubSection(), linkedHashMap), 47));
        }
    }

    public final void f(Integer num, String str) {
        AnalyticsData analyticsData = this.f78075c;
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        if (value == null) {
            value = "";
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.s.s(screenName, str, value, num != null ? num.intValue() : 0, d("direct"), analyticsData.getExtraData());
        cVarS.getClass();
        this.s.d(cVarS);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        ICartService iCartService = this.v;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        cart.getClass();
        this.y = cart;
        ListingMenuItem listingMenuItem = this.f78074a;
        MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(listingMenuItem, null, true, this.f78075c, null, null, null, 96, null);
        String str = listingMenuItem.getMenuItem().mId;
        str.getClass();
        MenuScrollConfig menuScrollConfig = listingMenuItem.getMenuItem().menuScrollConfig;
        Lazy lazy = this.I;
        menuItemV2Entity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str, menuScrollConfig, ((RestaurantEntity) lazy.getF87262a()).getData().redirectionCta, (in.swiggy.android.menucommons.generator.b) this.J.getF87262a(), (RestaurantEntity) lazy.getF87262a(), this.f78083k));
        this.G = menuItemV2Entity;
        c();
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.z);
        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) iCartService.subscribeMenuItemChanged(listingMenuItem.getMenuItem().mId).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget.rdg.compose.factory.b(23, new a0(this, 13)), new in.swiggy.android.widget.rdg.compose.factory.b(22, new in.swiggy.android.widget.rig.compose.p0(20)));
        this.z = lambdaSubscriber;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, this.f78076d);
    }

    @Override // in.swiggy.swiggy.mxn_kit.interfaces.b
    public final void onDestroy() {
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.z);
    }
}
