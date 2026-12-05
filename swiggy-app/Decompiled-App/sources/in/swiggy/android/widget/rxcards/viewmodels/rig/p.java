package in.swiggy.android.widget.rxcards.viewmodels.rig;

import android.text.Spanned;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.f0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.textview.TextColor;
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
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonHeaderStyling;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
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
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements in.swiggy.android.mvvm.base.a, in.swiggy.swiggy.mxn_kit.interfaces.a, in.swiggy.swiggy.mxn_kit.interfaces.b, in.swiggy.android.listingkit.interfaces.n {
    public LambdaSubscriber A;
    public final boolean B;
    public final ObservableField C;
    public final boolean D;
    public final String E;
    public final boolean F;
    public final Lazy G;
    public MenuItemV2Entity H;
    public final Lazy I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingMenuItem f78088a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f78089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f78090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f78091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dishkit.interfaces.a f78092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f78093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f78094h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f78095i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.attribution.b f78096j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f78097k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f78098l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final RequestContextMetadata f78099m;
    public final String n;
    public final AnalyticsData o;
    public final ObservableBoolean p;
    public final Lazy q;
    public final c0 r;
    public final IFeatureFlags s;
    public final in.swiggy.android.analytics.interfaces.a t;
    public final in.swiggy.android.mvvm.services.k u;
    public final in.swiggy.android.commons.utils.contextservice.c v;
    public final ICartService w;
    public final in.swiggy.android.commonsui.utils.dls.j x;
    public final in.swiggy.android.commonsui.utils.dls.i y;
    public in.swiggy.android.repositories.cart.interfaces.cart.a z;

    /* JADX WARN: Code duplicated, block: B:14:0x00b1  */
    public p(ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, io.reactivex.internal.disposables.a aVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.dishkit.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar, int i2, in.swiggy.android.listingkit.handlers.a aVar4, in.swiggy.android.analytics.attribution.b bVar, HashMap map, String str, RequestContextMetadata requestContextMetadata, String str2, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar5, AnalyticsData analyticsData2) {
        boolean z;
        restaurant.getClass();
        aVar.getClass();
        kVar.getClass();
        aVar5.getClass();
        this.f78088a = listingMenuItem;
        this.b = restaurant;
        this.f78089c = analyticsData;
        this.f78090d = aVar;
        this.f78091e = aVar2;
        this.f78092f = aVar3;
        this.f78093g = kVar;
        this.f78094h = i2;
        this.f78095i = aVar4;
        this.f78096j = bVar;
        this.f78097k = map;
        this.f78098l = str;
        this.f78099m = requestContextMetadata;
        this.n = str2;
        this.o = analyticsData2;
        int i3 = 1;
        this.p = new ObservableBoolean(true);
        this.q = LazyKt.lazy(new n(this, 5));
        this.r = aVar5.r;
        this.s = aVar5.f72938m;
        this.t = aVar5.f72930e;
        this.u = aVar5.f72927a;
        this.v = aVar5.b;
        ICartServiceProvider iCartServiceProvider = aVar5.f72937l;
        String str3 = restaurant.mId;
        str3.getClass();
        int i4 = 2;
        this.w = iCartServiceProvider.getCartService(new CartServiceProviderContext(str3, null, 2, null));
        this.x = aVar5.f72928c;
        this.y = aVar5.f72929d;
        String str4 = restaurant.adTrackingID;
        boolean z2 = false;
        this.B = !(str4 == null || StringsKt.T(str4));
        this.C = new ObservableField(0);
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
        this.D = z;
        boolean zQ = restaurant.q();
        String strM2 = listingMenuItem.getMenuItem().mIsInStock ? null : listingMenuItem.getMenuItem().m();
        this.E = strM2;
        if (zQ && (strM2 == null || strM2.length() == 0)) {
            z2 = true;
        }
        this.F = z2;
        this.G = LazyKt.lazy(new n(this, 6));
        this.I = LazyKt.lazy(new n(this, 7));
        this.J = LazyKt.lazy(new n(this, 8));
        this.K = LazyKt.lazy(new in.swiggy.android.widget.restaurant.commons.i(20));
        this.L = LazyKt.lazy(new n(this, i3));
        this.M = LazyKt.lazy(new n(this, i4));
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void D(in.swiggy.android.commonsui.model.e eVar) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    public final in.swiggy.android.repositories.cart.interfaces.cart.a b() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.z;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("cart");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        ArrayList data;
        PriceComparisonComms priceComparisonComms = this.f78088a.getMenuItem().priceComparisonComms;
        if (priceComparisonComms == null || (data = priceComparisonComms.getData()) == null || !(!data.isEmpty())) {
            return;
        }
        this.p.f(false);
        in.swiggy.android.mxn.toing.a.b(this.y.b);
    }

    @Override // in.swiggy.swiggy.mxn_kit.interfaces.a
    public final String d(String str) {
        String context;
        String str2;
        AnalyticsData analyticsData = this.f78089c;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        Restaurant restaurant = this.b;
        String strB = in.swiggy.android.searchutils.c.b(context, "adFlag", String.valueOf(restaurant.isPromoted));
        String str3 = this.f78088a.getMenuItem().mImagePath;
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.e(in.swiggy.android.searchutils.c.f(in.swiggy.android.searchutils.c.a(strB, !(str3 == null || str3.length() == 0)), "direct"), String.valueOf(this.f78094h)), "source_item_id", ""), "source_item_section", ""), "section", "cross sell");
        ArrayList arrayList = new ArrayList();
        Iterator it = b().B().iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemInCart) it.next()).m().mId);
        }
        String strD2 = in.swiggy.android.searchutils.c.d(strD, "soft_cart_items", arrayList.toString());
        String str4 = restaurant.mId;
        str4.getClass();
        String strD3 = in.swiggy.android.searchutils.c.d(strD2, "restaurantid", str4);
        HashMap map = this.f78097k;
        if (map != null && (str2 = (String) map.get("tab_name")) != null) {
            strD3 = in.swiggy.android.searchutils.c.d(strD3, "tab_name", str2);
        }
        String str5 = this.n;
        String strD4 = in.swiggy.android.searchutils.c.d(strD3, "rig_title", str5 != null ? str5 : "");
        String str6 = this.f78098l;
        if (str6 != null) {
            strD4 = in.swiggy.android.searchutils.c.d(strD4, "requestId", str6);
        }
        if (!this.B) {
            return strD4;
        }
        String str7 = restaurant.adTrackingID;
        str7.getClass();
        return in.swiggy.android.searchutils.c.d(strD4, "adTrackingId", str7);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        ArrayList data;
        PriceComparisonComms priceComparisonComms = this.f78088a.getMenuItem().priceComparisonComms;
        if (priceComparisonComms == null || (data = priceComparisonComms.getData()) == null) {
            return;
        }
        if (!data.isEmpty()) {
            this.p.f(i2 > 90);
        }
    }

    public final in.swiggy.dls.componentkit.menuitem.c0 f() {
        boolean z;
        h bVar;
        Spanned spannedP;
        String strH;
        boolean z2;
        in.swiggy.dls.componentkit.menuitem.v vVar;
        String textColor;
        TextStyleV2 textStyleV2L0;
        LabelFont textFontName;
        DlsFontV2 dlsFontV2B0;
        String text;
        String string = this.D ? this.u.getString(in.swiggy.android.commonsui.ui.n.customization_available) : "";
        boolean z3 = this.F;
        if (z3) {
            z = z3;
            bVar = new in.swiggy.dls.componentkit.menuitem.a(new n(this, 4), new n(this, 3), new HorizontalRxDishRevampedToingItemViewModelV2$createDataModel$actionBtn$1(0, this, p.class, "launchCart", "launchCart()V", 0), string, ThemeType.TOING, (AddItemButtonV2Variant) null, 96);
        } else {
            z = z3;
            bVar = new in.swiggy.dls.componentkit.menuitem.b(this.E);
        }
        h hVar = bVar;
        ListingMenuItem listingMenuItem = this.f78088a;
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
        in.swiggy.dls.componentkit.menuitem.s sVar = dishImageBadge != null ? new in.swiggy.dls.componentkit.menuitem.s(new in.swiggy.android.dls.imageloading.e(dishImageBadge.getImageId(), in.swiggy.android.commonsui.utils.dls.j.b(this.x, false, 0, 0, true, false, 496), in.swiggy.android.commonsui.utils.dls.i.c(this.y, 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 25))) : null;
        String str3 = listingMenuItem.getMenuItem().mName;
        str3.getClass();
        in.swiggy.dls.componentkit.menuitem.q qVar = new in.swiggy.dls.componentkit.menuitem.q(str3, spanned, Intrinsics.e(listingMenuItem.getMenuItem().r(), MenuItem.VEG) ? DietaryClassification.VEG : DietaryClassification.NON_VEG, null, null, null, null, null, null, null, in.swiggy.android.accounts.utils.b.F(listingMenuItem.getMenuItem().offerCategory), listingMenuItem.getMenuItem().offerHeader, listingMenuItem.getMenuItem().offerSubHeader, null, 0, 102392);
        String str4 = str2 == null ? "" : str2;
        in.swiggy.android.dls.imageloading.d dVar = new in.swiggy.android.dls.imageloading.d(in.swiggy.android.commonsui.utils.dls.j.b(this.x, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.y, 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 27));
        Integer num = (Integer) this.C.b;
        in.swiggy.android.dls.a aVar = new in.swiggy.android.dls.a("", "");
        List<DishImageBadge> list2 = listingMenuItem.getMenuItem().imageBadges;
        list2.getClass();
        in.swiggy.dls.componentkit.menuitem.n nVarV = androidx.camera.core.impl.utils.executor.i.v(list2);
        boolean z4 = true;
        boolean z5 = !z;
        HashMap mapE = p0.e(new Pair(XPKeys.USE_OVERLAY2, String.valueOf(this.r.b())));
        int iIntValue = ((Number) this.L.getF87262a()).intValue();
        int iIntValue2 = ((Number) this.M.getF87262a()).intValue();
        PriceComparisonComms priceComparisonComms = listingMenuItem.getMenuItem().priceComparisonComms;
        if (priceComparisonComms == null || priceComparisonComms.getData().isEmpty()) {
            z2 = z5;
            vVar = null;
        } else {
            ArrayList<PriceComparisonCommsItem> data = priceComparisonComms.getData();
            ArrayList arrayList = new ArrayList(b0.q(data, 10));
            for (PriceComparisonCommsItem priceComparisonCommsItem : data) {
                String assetType = priceComparisonCommsItem.getAssetType();
                boolean z6 = z5;
                String str5 = assetType == null ? "" : assetType;
                PriceComparisonComms priceComparisonComms2 = priceComparisonComms;
                boolean zK = StringsKt.K(str5, "LOTTIE", z4);
                PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
                PriceComparisonHeaderStyling headerStyling = textbox != null ? textbox.getHeaderStyling() : null;
                String assetId = priceComparisonCommsItem.getAssetId();
                String str6 = assetId == null ? "" : assetId;
                PriceComparisonTextBox textbox2 = priceComparisonCommsItem.getTextbox();
                String str7 = (textbox2 == null || (text = textbox2.getText()) == null) ? "" : text;
                int textSize = headerStyling != null ? headerStyling.getTextSize() : 14;
                if (headerStyling == null || (textColor = headerStyling.getTextColor()) == null) {
                    textColor = "";
                }
                TextColor textColorC = in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis");
                if (headerStyling == null || (textFontName = headerStyling.getTextFontName()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(textFontName, DlsFontV2.V2OverlineNeutralRegular)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                    textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                }
                arrayList.add(new in.swiggy.dls.componentkit.menuitem.u(str6, zK, str7, textSize, textColorC, textStyleV2L0, headerStyling != null ? headerStyling.getMaxLines() : 1, priceComparisonCommsItem.getShowToolTip()));
                priceComparisonComms = priceComparisonComms2;
                z5 = z6;
                z4 = true;
            }
            z2 = z5;
            vVar = new in.swiggy.dls.componentkit.menuitem.v(arrayList, priceComparisonComms.getIsAnimationEnabled() && arrayList.size() >= 2);
        }
        Lazy lazy = f0.f30325a;
        return new in.swiggy.dls.componentkit.menuitem.c0(qVar, str4, dVar, sVar, null, num, hVar, aVar, new n(this, 0), strH, null, false, null, null, null, nVarV, null, mapE, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Boolean.valueOf(z2), null, null, 0, null, null, null, null, textStyleV2, null, i2, null, null, null, null, null, null, null, vVar, f0.a(this.s).f30322a, -4015616, 4090);
    }

    public final void g() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarB = b();
        ListingMenuItem listingMenuItem = this.f78088a;
        int iC0 = aVarB.c0(listingMenuItem.getMenuItem());
        ObservableField observableField = this.C;
        Integer num = (Integer) observableField.b;
        int iIntValue = num != null ? num.intValue() : 0;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.v;
        in.swiggy.android.mvvm.services.k kVar = this.u;
        if (iIntValue < iC0) {
            if (iC0 == 1) {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(o.class, kVar.getString(in.swiggy.android.widget.rxcards.g.cart_item_added_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(o.class, kVar.d(in.swiggy.android.widget.rxcards.g.cart_item_added_content_description, listingMenuItem.getMenuItem().mName, Integer.valueOf(iC0)));
            }
        } else if (iIntValue > iC0) {
            if (iC0 == 0) {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(o.class, kVar.getString(in.swiggy.android.widget.rxcards.g.cart_item_removed_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(o.class, kVar.d(in.swiggy.android.widget.rxcards.g.cart_item_removed_content_description, listingMenuItem.getMenuItem().mName, Integer.valueOf(iC0)));
            }
        }
        observableField.f(Integer.valueOf(b().c0(listingMenuItem.getMenuItem())));
    }

    public final void h() {
        Map widgetAttributes;
        in.swiggy.android.analytics.attribution.b bVar = this.f78096j;
        if (bVar != null) {
            in.swiggy.android.analytics.attribution.a additionalEventDetails = bVar.getAdditionalEventDetails();
            LinkedHashMap linkedHashMap = (additionalEventDetails == null || (widgetAttributes = additionalEventDetails.getWidgetAttributes()) == null) ? new LinkedHashMap() : new LinkedHashMap(widgetAttributes);
            linkedHashMap.put("item_id", this.f78088a.getMenuItem().mId);
            in.swiggy.android.analytics.attribution.a additionalEventDetails2 = bVar.getAdditionalEventDetails();
            this.t.k(in.swiggy.android.analytics.attribution.b.a(bVar, additionalEventDetails2 == null ? null : new in.swiggy.android.analytics.attribution.a(additionalEventDetails2.getFilter(), additionalEventDetails2.getSort(), additionalEventDetails2.getVPos(), additionalEventDetails2.getHPos(), additionalEventDetails2.getAdType(), additionalEventDetails2.getExtras(), additionalEventDetails2.getExtraContext(), additionalEventDetails2.getParentSrw(), additionalEventDetails2.getExtras2(), additionalEventDetails2.getWidgetId(), additionalEventDetails2.getRequestId(), additionalEventDetails2.getAdsCid(), additionalEventDetails2.getSubSection(), linkedHashMap), 47));
        }
    }

    public final void i(Integer num, String str) throws JSONException {
        String value;
        Map<String, String> extraData;
        AnalyticsData analyticsData = this.f78089c;
        LinkedHashMap linkedHashMap = (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) ? new LinkedHashMap() : new LinkedHashMap(extraData);
        in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMap, this.f78088a.getMenuItem().priceComparisonComms);
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "";
        }
        in.swiggy.android.analytics.gtm.c cVarS = this.t.s(screenName, str, value, num != null ? num.intValue() : 0, d("direct"), linkedHashMap);
        cVarS.getClass();
        this.t.d(cVarS);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        ICartService iCartService = this.w;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        cart.getClass();
        this.z = cart;
        ListingMenuItem listingMenuItem = this.f78088a;
        MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(listingMenuItem, null, true, this.f78089c, null, null, null, 96, null);
        String str = listingMenuItem.getMenuItem().mId;
        str.getClass();
        MenuScrollConfig menuScrollConfig = listingMenuItem.getMenuItem().menuScrollConfig;
        Lazy lazy = this.J;
        menuItemV2Entity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str, menuScrollConfig, ((RestaurantEntity) lazy.getF87262a()).getData().redirectionCta, (in.swiggy.android.menucommons.generator.b) this.K.getF87262a(), (RestaurantEntity) lazy.getF87262a(), this.f78097k));
        this.H = menuItemV2Entity;
        g();
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.A);
        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) iCartService.subscribeMenuItemChanged(listingMenuItem.getMenuItem().mId).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget.rdg.compose.factory.b(24, new a0(this, 14)), new in.swiggy.android.widget.rdg.compose.factory.b(25, new in.swiggy.android.widget.rig.compose.p0(21)));
        this.A = lambdaSubscriber;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, this.f78090d);
    }

    @Override // in.swiggy.swiggy.mxn_kit.interfaces.b
    public final void onDestroy() {
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.A);
    }
}
