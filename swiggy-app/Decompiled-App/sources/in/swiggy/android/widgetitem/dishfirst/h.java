package in.swiggy.android.widgetitem.dishfirst;

import android.text.Spanned;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.android.gms.common.api.internal.e0;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.presentation.food.v2.AddButtonIcon;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dishkit.d0;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.menucommons.utils.AppTypeRatingConfig;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.menuitem.RatingInfoSize;
import in.swiggy.dls.componentkit.srp.RatingLayout;
import in.swiggy.dls.componentkit.srp.RatingPosition;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okio.b0;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends in.swiggy.android.widget.commons.d implements in.swiggy.android.menucommons.helpers.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.widgetitem.dishfirst.kit.a, in.swiggy.swiggy.mxn_kit.interfaces.b {
    public in.swiggy.android.analytics.interfaces.a A;
    public final Lazy B;
    public in.swiggy.android.listingkit.handlers.c C;
    public boolean D;
    public final Lazy E;
    public final ObservableInt F;
    public final String G;
    public final boolean H;
    public LambdaSubscriber I;
    public LambdaSubscriber J;
    public final ObservableField K;
    public final Lazy L;
    public MenuItemV2Entity M;
    public in.swiggy.android.repositories.cart.interfaces.cart.a N;
    public final Lazy O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ListingMenuItem f79450a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f79451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f79452d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f79453e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.listingkit.handlers.a f79454f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dishkit.interfaces.a f79455g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f79456h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f79457i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AppType f79458j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f79459k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f79460l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final androidx.camera.view.c f79461m;
    public final String n;
    public final IFeatureFlags o;
    public final CTA p;
    public final boolean q;
    public final Map r;
    public final Integer s;
    public in.swiggy.android.commonsui.utils.dls.j t;
    public in.swiggy.android.differentialapps.b u;
    public in.swiggy.android.commonsui.utils.dls.i v;
    public ICartServiceProvider w;
    public ICartService x;
    public in.swiggy.android.commons.utils.contextservice.c y;
    public in.swiggy.android.mvvm.services.k z;

    public h(ListingMenuItem listingMenuItem, Restaurant restaurant, AnalyticsData analyticsData, io.reactivex.internal.disposables.a aVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.listingkit.handlers.a aVar3, in.swiggy.android.dishkit.interfaces.a aVar4, in.swiggy.android.listingkit.interfaces.k kVar, String str, AppType appType, boolean z, boolean z2, androidx.camera.view.c cVar, String str2, IFeatureFlags iFeatureFlags, CTA cta, boolean z3, Map map, Integer num, int i2) {
        CTA cta2 = (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : cta;
        int i3 = 0;
        boolean z4 = (i2 & 131072) != 0 ? false : z3;
        Map mapC = (i2 & 262144) != 0 ? p0.c() : map;
        Integer num2 = (i2 & 524288) != 0 ? null : num;
        listingMenuItem.getClass();
        restaurant.getClass();
        analyticsData.getClass();
        aVar.getClass();
        str.getClass();
        appType.getClass();
        str2.getClass();
        iFeatureFlags.getClass();
        mapC.getClass();
        this.f79450a = listingMenuItem;
        this.b = restaurant;
        this.f79451c = analyticsData;
        this.f79452d = aVar;
        this.f79453e = aVar2;
        this.f79454f = aVar3;
        this.f79455g = aVar4;
        this.f79456h = kVar;
        this.f79457i = str;
        this.f79458j = appType;
        this.f79459k = z;
        this.f79460l = z2;
        this.f79461m = cVar;
        this.n = str2;
        this.o = iFeatureFlags;
        this.p = cta2;
        this.q = z4;
        this.r = mapC;
        this.s = num2;
        this.B = LazyKt.lazy(new e(this, 4));
        this.E = LazyKt.lazy(new e(this, 5));
        this.F = new ObservableInt(0);
        boolean zQ = restaurant.q();
        String strM = listingMenuItem.getMenuItem().mIsInStock ? null : listingMenuItem.getMenuItem().m();
        this.G = strM;
        int i4 = 1;
        this.H = zQ && (strM == null || strM.length() == 0);
        if (listingMenuItem.getMenuItem().y()) {
            String strM2 = listingMenuItem.getMenuItem().m();
            strM2.getClass();
            StringsKt.T(strM2);
        }
        this.K = new ObservableField();
        this.L = LazyKt.lazy(new e(this, 6));
        this.O = LazyKt.lazy(new e(this, 7));
        this.P = LazyKt.lazy(new e(this, i3));
        this.Q = LazyKt.lazy(new in.swiggy.android.widget.stackedDiscovery.utils.b(6));
        this.R = LazyKt.lazy(new e(this, i4));
    }

    public final in.swiggy.android.repositories.cart.interfaces.cart.a F0() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.N;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("cart");
        throw null;
    }

    public final ICartService I0() {
        ICartService iCartService = this.x;
        if (iCartService != null) {
            return iCartService;
        }
        Intrinsics.l("cartService");
        throw null;
    }

    public final String K0(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Restaurant restaurant = this.b;
        linkedHashMap.put("rest_id", restaurant.mId);
        ListingMenuItem listingMenuItem = this.f79450a;
        linkedHashMap.put("item_id", listingMenuItem.getMenuItem().mId);
        String str3 = restaurant.adTrackingID;
        if (str3 == null) {
            str3 = "";
        }
        linkedHashMap.put("adTrackingId", str3);
        linkedHashMap.put("verticalTiles", str);
        linkedHashMap.put("horizontalTiles", str);
        if (str2 == null) {
            str2 = "-";
        }
        linkedHashMap.put("horizontalPosition", str2);
        linkedHashMap.put("actual_price", String.valueOf(listingMenuItem.getMenuItem().n()));
        linkedHashMap.put("shown_price", String.valueOf(listingMenuItem.getMenuItem().e()));
        linkedHashMap.put("journey_type", "DISH_FIRST");
        linkedHashMap.putAll(this.r);
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        e0 e0Var = rVar.b;
        kotlin.reflect.m mVar = KTypeProjection.f87500c;
        kotlin.jvm.internal.a0 a0VarC = kotlin.jvm.internal.q.c(String.class);
        mVar.getClass();
        return rVar.d(b0.f(e0Var, kotlin.jvm.internal.q.b(kotlin.jvm.internal.q.e(Map.class, kotlin.reflect.m.a(a0VarC), kotlin.reflect.m.a(kotlin.jvm.internal.q.c(String.class))))), linkedHashMap);
    }

    public final in.swiggy.android.commons.utils.contextservice.c M0() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.y;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x017e  */
    public final in.swiggy.dls.componentkit.srp.b P0() {
        in.swiggy.dls.componentkit.menuitem.z zVar;
        in.swiggy.android.widget.rxcards.viewmodels.rig.h bVar;
        AddItemButtonV2Variant addItemButtonV2Variant;
        Pair pairT0 = T0();
        Spanned spanned = (Spanned) pairT0.f87263a;
        String str = (String) pairT0.b;
        HashMap map = new HashMap();
        String str2 = this.f79450a.getMenuItem().mName;
        str2.getClass();
        int i2 = this.f79450a.getMenuItem().mIsVeg ? in.swiggy.android.dls.i.dls_ic_veg_12dp : in.swiggy.android.dls.i.dls_ic_non_veg_12dp;
        String str3 = this.f79450a.getMenuItem().mImagePath;
        str3.getClass();
        in.swiggy.android.commonsui.utils.dls.j jVar = this.t;
        Integer numValueOf = null;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, null, null, false, false, 511);
        in.swiggy.android.commonsui.utils.dls.i iVar = this.v;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(str3, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.android.commons.liteListing.g.f31891a.b ? -1 : in.swiggy.dls.componentkit.d.dls_ck_rx_card_placeholder_bg_color, false, null, true, 14));
        if (com.google.android.play.core.appupdate.b.v0(this.f79450a.getMenuItem().rating)) {
            boolean zV0 = com.google.android.play.core.appupdate.b.v0(this.f79450a.getMenuItem().ratingCountV2);
            ListingMenuItem listingMenuItem = this.f79450a;
            float fR = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (zV0) {
                String str4 = listingMenuItem.getMenuItem().rating;
                if (str4 != null) {
                    fR = com.facebook.appevents.j.R(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str4);
                }
                zVar = new in.swiggy.dls.componentkit.menuitem.z(fR, U0().d(y.string_with_peranthisis, this.f79450a.getMenuItem().ratingCountV2), true, false, null, RatingInfoSize.Small, 0, null, null, null, 0, 4048);
            } else {
                String str5 = listingMenuItem.getMenuItem().rating;
                if (str5 != null) {
                    fR = com.facebook.appevents.j.R(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, str5);
                }
                zVar = new in.swiggy.dls.componentkit.menuitem.z(fR, null, true, false, null, RatingInfoSize.Small, 0, null, null, null, 0, 4048);
            }
        } else {
            zVar = null;
        }
        MenuItem menuItem = this.f79450a.getMenuItem();
        in.swiggy.android.mvvm.services.k kVarU0 = U0();
        int i3 = d0.string_with_peranthisis;
        in.swiggy.android.menucommons.utils.a aVar = AppTypeRatingConfig.Companion;
        AppType appType = this.f79458j;
        aVar.getClass();
        in.swiggy.dls.componentkit.menuitem.rating.e eVarA = in.swiggy.android.menucommons.utils.b.a(menuItem, kVarU0, i3, in.swiggy.android.menucommons.utils.a.a(appType));
        if (this.H) {
            e eVar2 = new e(this, 2);
            e eVar3 = new e(this, 3);
            DishFirstCompactItemViewModel$getDataModelOfCompact$1 dishFirstCompactItemViewModel$getDataModelOfCompact$1 = new DishFirstCompactItemViewModel$getDataModelOfCompact$1(0, this, h.class, "launchCart", "launchCart()V", 0);
            ThemeType themeTypeU = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(this.f79458j);
            AddButtonConfiguration addButtonConfiguration = this.f79450a.getAddButtonConfiguration();
            Integer icon = addButtonConfiguration != null ? addButtonConfiguration.getIcon() : null;
            AddButtonIcon.ADD_BUTTON_ICON_QUICK_CHECKOUT add_button_icon_quick_checkout = AddButtonIcon.ADD_BUTTON_ICON_QUICK_CHECKOUT.INSTANCE;
            int i4 = add_button_icon_quick_checkout.f27073a;
            if (icon != null && icon.intValue() == i4) {
                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.dls_direct_cart);
            }
            Integer num = numValueOf;
            AddButtonConfiguration addButtonConfiguration2 = this.f79450a.getAddButtonConfiguration();
            if (addButtonConfiguration2 != null) {
                Integer icon2 = addButtonConfiguration2.getIcon();
                int i5 = add_button_icon_quick_checkout.f27073a;
                if (icon2 != null && icon2.intValue() == i5) {
                    addItemButtonV2Variant = AddItemButtonV2Variant.PRIMARY_STROKE_GRADIENT;
                } else {
                    addItemButtonV2Variant = AddItemButtonV2Variant.DEFAULT;
                }
            } else {
                addItemButtonV2Variant = AddItemButtonV2Variant.DEFAULT;
            }
            bVar = new in.swiggy.dls.componentkit.menuitem.a(eVar2, eVar3, dishFirstCompactItemViewModel$getDataModelOfCompact$1, "", themeTypeU, num, addItemButtonV2Variant);
        } else {
            String str6 = this.G;
            if (this.u == null) {
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            }
            bVar = new in.swiggy.dls.componentkit.menuitem.b(str6, ItemButtonSize.SMALL);
        }
        int i6 = this.F.b;
        in.swiggy.android.widget.menu.filter.badge.compose.b bVar2 = new in.swiggy.android.widget.menu.filter.badge.compose.b(23, this, map);
        boolean z = !this.H;
        String str7 = this.b.mId;
        str7.getClass();
        String str8 = this.f79450a.getMenuItem().imageOverlayText;
        str8.getClass();
        String str9 = this.f79460l ? this.f79450a.getRestaurant().mName : "";
        str9.getClass();
        AppType appType2 = this.f79458j;
        int[] iArr = f.f79446a;
        return new in.swiggy.dls.componentkit.srp.b(str2, i2, spanned, str, eVar, zVar, eVarA, bVar, Integer.valueOf(i6), bVar2, Boolean.valueOf(z), str8, str7, false, str9, iArr[appType2.ordinal()] == 1 ? RatingLayout.GRADIENT_HORIZONTAL_RATING : RatingLayout.NORMAL_HORIZONTAL_RATING, iArr[this.f79458j.ordinal()] == 1 ? RatingPosition.RATING_BELOW_PRICE : RatingPosition.RATING_BELOW_PRICE, in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(this.f79458j), this.q, new in.swiggy.dls.componentkit.srp.e(in.swiggy.android.accounts.utils.b.F(this.f79450a.getMenuItem().offerCategory), this.f79450a.getMenuItem().offerHeader, this.f79450a.getMenuItem().offerSubHeader), this.s, 6325248);
    }

    public final void Q0() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarF0 = F0();
        ListingMenuItem listingMenuItem = this.f79450a;
        int iC0 = aVarF0.c0(listingMenuItem.getMenuItem());
        ObservableInt observableInt = this.F;
        int i2 = observableInt.b;
        if (i2 < iC0) {
            if (iC0 == 1) {
                ((in.swiggy.android.commons.utils.contextservice.b) M0()).M(h.class, U0().getString(y.cart_item_added_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) M0()).M(h.class, U0().d(y.cart_item_added_content_description, listingMenuItem.getMenuItem().mName, Integer.valueOf(iC0)));
            }
        } else if (i2 > iC0) {
            if (iC0 == 0) {
                ((in.swiggy.android.commons.utils.contextservice.b) M0()).M(h.class, U0().getString(y.cart_item_removed_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) M0()).M(h.class, U0().d(y.cart_item_removed_content_description, listingMenuItem.getMenuItem().mName, Integer.valueOf(iC0)));
            }
        }
        observableInt.f(F0().c0(listingMenuItem.getMenuItem()));
    }

    public final MenuItemV2Entity R0() {
        MenuItemV2Entity menuItemV2Entity = this.M;
        if (menuItemV2Entity != null) {
            return menuItemV2Entity;
        }
        Intrinsics.l("menuItemV2Entity");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public final Pair T0() {
        boolean z;
        Spanned spannedQ;
        String strH;
        if (((Boolean) this.L.getF87262a()).booleanValue()) {
            if (h0.u(this.b, I0(), this.o)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        ListingMenuItem listingMenuItem = this.f79450a;
        String strJ = listingMenuItem.getMenuItem().j();
        boolean zU = listingMenuItem.getMenuItem().u();
        Lazy lazy = this.B;
        if (zU) {
            if (z) {
                spannedQ = kotlin.jvm.internal.m.Q(strJ);
            } else {
                spannedQ = ((Boolean) lazy.getF87262a()).booleanValue() ? kotlin.jvm.internal.m.Q(listingMenuItem.getMenuItem().g()) : kotlin.jvm.internal.m.Q(listingMenuItem.getMenuItem().f());
            }
            strH = listingMenuItem.getMenuItem().h();
        } else if (z) {
            spannedQ = kotlin.jvm.internal.m.Q(strJ);
            strH = listingMenuItem.getMenuItem().h();
        } else {
            spannedQ = ((Boolean) lazy.getF87262a()).booleanValue() ? kotlin.jvm.internal.m.Q(listingMenuItem.getMenuItem().i()) : kotlin.jvm.internal.m.Q(listingMenuItem.getMenuItem().h());
            strH = "";
        }
        return new Pair(spannedQ, strH);
    }

    public final in.swiggy.android.mvvm.services.k U0() {
        in.swiggy.android.mvvm.services.k kVar = this.z;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    public final void V0(String str, String str2, String str3) {
        String strT;
        String strSubstring;
        String value;
        Map<String, String> extraData;
        Integer intOrNull;
        List<String> listPathSegments;
        str2.getClass();
        String strValueOf = String.valueOf(R0().getDeeplink());
        int iIntValue = 0;
        if (kotlin.text.x.x(strValueOf, "swiggy://", false)) {
            strT = kotlin.text.x.t(strValueOf, "swiggy://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(strValueOf, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = kotlin.text.x.t(strValueOf, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (kotlin.text.x.x(strValueOf, "toing://", false)) {
            strT = kotlin.text.x.t(strValueOf, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = kotlin.text.x.x(strValueOf, "instamart://", false) ? kotlin.text.x.t(strValueOf, "instamart://", "https://www.swiggy.com/", false) : strValueOf;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (kotlin.text.x.x(strValueOf, "swiggy://", false) || kotlin.text.x.x(strValueOf, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(strValueOf, "instamart://", false) || kotlin.text.x.x(strValueOf, "swiggydiners://", false) || kotlin.text.x.x(strValueOf, "toing://", false)) {
            try {
                int length = strValueOf.length();
                int iQ = StringsKt.Q(strValueOf, ':', 0, 6);
                int i2 = iQ + 2;
                if (length > i2 && strValueOf.charAt(iQ + 1) == '/' && strValueOf.charAt(i2) == '/') {
                    int i3 = iQ + 3;
                    int i4 = i3;
                    while (i4 < length) {
                        char cCharAt = strValueOf.charAt(i4);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    strSubstring = strValueOf.substring(i3, i4);
                } else {
                    strSubstring = "";
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV == null || (strSubstring = httpUrlV.getHost()) == null) {
            strSubstring = "";
        }
        if (httpUrlV != null) {
            httpUrlV.query();
        }
        if (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) {
            kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
        } else {
            new ArrayList(listPathSegments);
        }
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ListingMenuItem listingMenuItem = this.f79450a;
        linkedHashMap.putAll(h0.C(this.b, linkedHashMap, listingMenuItem.getMenuItem(), I0(), this.o));
        in.swiggy.android.analytics.interfaces.a aVarK = k();
        AnalyticsData analyticsData = this.f79451c;
        LinkedHashMap linkedHashMap2 = null;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "";
        }
        if (str3 != null && (intOrNull = StringsKt.toIntOrNull(str3)) != null) {
            iIntValue = intOrNull.intValue() + 1;
        }
        int i5 = iIntValue;
        String strK0 = K0(this.n, this.f79457i);
        if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
            linkedHashMap2 = new LinkedHashMap(extraData);
            linkedHashMap2.put("soft_cart_items", androidx.camera.core.impl.utils.executor.i.A(F0()));
            linkedHashMap2.put("Badges", CollectionsKt.b0(androidx.camera.core.impl.utils.executor.i.t(listingMenuItem.getMenuItem()), null, null, null, null, 63));
            linkedHashMap2.put("redirect", strSubstring);
            linkedHashMap2.putAll(linkedHashMap);
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVarK.s(screenName, str, value, i5, strK0, linkedHashMap2);
        cVarS.getClass();
        k().d(cVarS);
    }

    @Override // in.swiggy.android.menucommons.helpers.a
    public final ListingMenuItem b3() {
        return this.f79450a;
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        int i2 = 2;
        if (this.x == null) {
            ICartServiceProvider iCartServiceProvider = this.w;
            if (iCartServiceProvider == null) {
                Intrinsics.l("cartServiceProvider");
                throw null;
            }
            String str = this.b.mId;
            str.getClass();
            ICartService cartService = iCartServiceProvider.getCartService(new CartServiceProviderContext(str, null, 2, null));
            cartService.getClass();
            this.x = cartService;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = I0().getCart();
        cart.getClass();
        this.N = cart;
        MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(this.f79450a, null, true, null, null, null, null, 96, null);
        ListingMenuItem listingMenuItem = this.f79450a;
        String str2 = listingMenuItem.getMenuItem().mId;
        str2.getClass();
        menuItemV2Entity.setDeeplink(in.swiggy.android.menucommons.util.a.a(str2, listingMenuItem.getMenuItem().menuScrollConfig, this.p, (in.swiggy.android.menucommons.generator.b) this.Q.getF87262a(), (RestaurantEntity) this.P.getF87262a(), new LinkedHashMap()));
        this.M = menuItemV2Entity;
        Q0();
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.I);
        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) I0().subscribeMenuItemChanged(listingMenuItem.getMenuItem().mId).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new d(this, 0), 4), new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(16), 5));
        this.I = lambdaSubscriber;
        io.reactivex.internal.disposables.a aVar = this.f79452d;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, aVar);
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.J);
        io.reactivex.disposables.b bVarL = I0().subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new d(this, 1), i2), new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new in.swiggy.android.widget.searchsuggestion.nudge.compose.e(this, 15), 3));
        this.J = (LambdaSubscriber) bVarL;
        aVar.b(bVarL);
    }

    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.A;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final void m0() {
        LinkedHashMap linkedHashMap;
        AnalyticsData analyticsData = this.f79451c;
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, String> entry : extraData.entrySet()) {
                if (Intrinsics.e(entry.getKey(), "filter_state") || Intrinsics.e(entry.getKey(), "filter_applied") || Intrinsics.e(entry.getKey(), "veg_mode_state")) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            linkedHashMap = new LinkedHashMap(linkedHashMap2);
            linkedHashMap.put("journey_type", "DISH_FIRST");
            String str = this.f79450a.getMenuItem().mId;
            str.getClass();
            linkedHashMap.put("item_id", str);
        } else {
            linkedHashMap = null;
        }
        in.swiggy.android.listingkit.interfaces.c.O0((c) this.R.getF87262a(), null, this.b.a(), analyticsData.getExtraData(), linkedHashMap, 5);
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        String value;
        Integer position;
        in.swiggy.android.analytics.interfaces.a aVarK = k();
        AnalyticsData analyticsData = this.f79451c;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "-";
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVarK.s(screenName, impressionObjectName, value, (analyticsData == null || (position = analyticsData.getPosition()) == null) ? 9999 : position.intValue() + 1, analyticsData != null ? analyticsData.getContext() : null, analyticsData != null ? analyticsData.getExtraData() : null);
        cVarS.getClass();
        k().a(cVarS);
    }

    @Override // in.swiggy.swiggy.mxn_kit.interfaces.b
    public final void onDestroy() {
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.I);
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.J);
        setOrchestratorProvider(null);
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.I);
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.J);
        setOrchestratorProvider(null);
        super.onRelease();
    }

    @Override // in.swiggy.android.menucommons.helpers.a
    public final ObservableInt w0() {
        return this.F;
    }
}
