package in.swiggy.android.widgetitem.dishfirst;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.Spanned;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.swiggy.presentation.food.v2.AddButtonIcon;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dishkit.d0;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.instamart_tooltip_kit.l1;
import in.swiggy.android.menucommons.utils.AppTypeRatingConfig;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.dls.componentkit.menuitem.DietaryClassification;
import in.swiggy.dls.componentkit.menuitem.e0;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import okio.b0;

/* JADX INFO: loaded from: classes8.dex */
public class o extends in.swiggy.android.widget.commons.d implements in.swiggy.android.widgetitem.dishfirst.kit.b, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.listingkit.interfaces.d, in.swiggy.android.listingkit.interfaces.o, in.swiggy.android.menucommons.helpers.a, in.swiggy.android.commonsui.analytics.a, in.swiggy.android.widgetitem.dishfirst.kit.interfaces.a, in.swiggy.swiggy.mxn_kit.interfaces.b {
    public final ThemeInfo A;
    public final l1 A0;
    public final Lazy A1;
    public final in.swiggy.android.dish.impl.a B;
    public final c0 C;
    public final Lazy C0;
    public final Lazy C1;
    public final Function0 D;
    public final Function1 E;
    public final in.swiggy.dls.componentkit.menuitem.usecase.b F;
    public final in.swiggy.android.apputils.usecase.d G;
    public final in.swiggy.android.commons.utils.a H;
    public final in.swiggy.android.apputils.f I;
    public final in.swiggy.android.mxn.feature.dynamicwidget.g J;
    public String K;
    public in.swiggy.dls.componentkit.menuitem.c0 L;
    public final Handler M;
    public in.swiggy.android.widget.multisizemxn.item.e N;
    public boolean O;
    public boolean P;
    public final ObservableInt Q;
    public LambdaSubscriber R;
    public LambdaSubscriber S;
    public final MenuItem T;
    public final in.swiggy.android.mvvm.viewmodels.j T1;
    public final Restaurant U;
    public final Lazy U1;
    public final Lazy V;
    public final Lazy V1;
    public final Lazy W;
    public final ObservableInt W1;
    public final boolean X;
    public final Lazy X1;
    public final String Y;
    public final Lazy Y1;
    public final boolean Z;
    public final Lazy Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.dishfirst.a f79494a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f79495c;
    public final boolean c0;
    public final Lazy c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f79496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f79497e;
    public final Lazy e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f79498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dishkit.interfaces.a f79499g;
    public final Lazy g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f79500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ICartServiceProvider f79501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SharedPreferences f79502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f79503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f79504l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f79505m;
    public final in.swiggy.android.listingkit.handlers.c n;
    public final in.swiggy.android.analytics.interfaces.a o;
    public final String p;
    public final ObservableField p0;
    public final Lazy p1;
    public final String q;
    public final String r;
    public final AnalyticsData s;
    public final RequestContextMetadata t;
    public final in.swiggy.android.widgetitem.dishfirst.analytics.a u;
    public final Integer v;
    public final Integer w;
    public final in.swiggy.android.differentialapps.b x;
    public final boolean x1;
    public final androidx.camera.view.c y;
    public final Lazy y1;
    public final WidgetType z;

    public o(in.swiggy.android.tejas.commons.feature.dishfirst.a aVar, in.swiggy.android.mvvm.services.k kVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.dishkit.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar2, ICartServiceProvider iCartServiceProvider, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, boolean z, io.reactivex.internal.disposables.a aVar4, in.swiggy.android.listingkit.handlers.c cVar2, in.swiggy.android.analytics.interfaces.a aVar5, String str, String str2, String str3, AnalyticsData analyticsData, RequestContextMetadata requestContextMetadata, in.swiggy.android.widgetitem.dishfirst.analytics.a aVar6, Integer num, Integer num2, in.swiggy.android.differentialapps.b bVar2, androidx.camera.view.c cVar3, AppType appType, WidgetType widgetType, ThemeInfo themeInfo, c0 c0Var, Function0 function0, Function1 function1, in.swiggy.dls.componentkit.menuitem.usecase.b bVar3, in.swiggy.android.apputils.usecase.d dVar, in.swiggy.android.commons.utils.a aVar7, boolean z2, in.swiggy.android.apputils.f fVar, in.swiggy.android.mxn.feature.dynamicwidget.g gVar, int i2, int i3) {
        SwiggyOneLogo logoCtx;
        String logo;
        RequestContextMetadata requestContextMetadata2 = (i2 & 1048576) != 0 ? null : requestContextMetadata;
        Integer num3 = (i2 & 4194304) != 0 ? null : num;
        Integer num4 = (i2 & 8388608) != 0 ? null : num2;
        androidx.camera.view.c cVar4 = (i2 & 33554432) != 0 ? null : cVar3;
        WidgetType widgetType2 = (i2 & 134217728) != 0 ? null : widgetType;
        ThemeInfo themeInfo2 = (i2 & 268435456) != 0 ? null : themeInfo;
        Function0 function2 = (i2 & Integer.MIN_VALUE) != 0 ? null : function0;
        Function1 function3 = (i3 & 1) != 0 ? null : function1;
        in.swiggy.android.apputils.f fVar2 = (i3 & 128) != 0 ? null : fVar;
        in.swiggy.android.mxn.feature.dynamicwidget.g gVar2 = (i3 & 256) != 0 ? null : gVar;
        aVar.getClass();
        kVar.getClass();
        iFeatureFlags.getClass();
        iVar.getClass();
        jVar.getClass();
        kVar2.getClass();
        iCartServiceProvider.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        cVar.getClass();
        aVar4.getClass();
        aVar5.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        analyticsData.getClass();
        aVar6.getClass();
        bVar2.getClass();
        appType.getClass();
        c0Var.getClass();
        bVar3.getClass();
        dVar.getClass();
        aVar7.getClass();
        this.f79494a = aVar;
        this.b = kVar;
        this.f79495c = iFeatureFlags;
        this.f79496d = iVar;
        this.f79497e = jVar;
        this.f79498f = aVar2;
        this.f79499g = aVar3;
        this.f79500h = kVar2;
        this.f79501i = iCartServiceProvider;
        this.f79502j = sharedPreferences;
        this.f79503k = cVar;
        this.f79504l = z;
        this.f79505m = aVar4;
        this.n = cVar2;
        this.o = aVar5;
        this.p = str;
        this.q = str2;
        this.r = str3;
        this.s = analyticsData;
        this.t = requestContextMetadata2;
        this.u = aVar6;
        this.v = num3;
        this.w = num4;
        this.x = bVar2;
        this.y = cVar4;
        this.z = widgetType2;
        this.A = themeInfo2;
        this.B = null;
        this.C = c0Var;
        this.D = function2;
        this.E = function3;
        this.F = bVar3;
        this.G = dVar;
        this.H = aVar7;
        this.I = fVar2;
        this.J = gVar2;
        this.K = "";
        this.M = new Handler(Looper.getMainLooper());
        this.Q = new ObservableInt();
        MenuItem menuItem = aVar.getMenuItem().getMenuItem();
        this.T = menuItem;
        Restaurant restaurant = aVar.getMenuItem().getRestaurant();
        this.U = restaurant;
        this.V = LazyKt.lazy(new n(this, 0));
        this.W = LazyKt.lazy(new n(this, 5));
        boolean zQ = restaurant.q();
        this.X = zQ;
        String strM = menuItem.mIsInStock ? null : menuItem.m();
        this.Y = strM;
        int i4 = 1;
        this.Z = zQ && (strM == null || strM.length() == 0);
        SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
        this.c0 = ((swiggyOneInfo == null || (logoCtx = swiggyOneInfo.getLogoCtx()) == null || (logo = logoCtx.getLogo()) == null) ? "" : logo).length() > 0;
        restaurant.f();
        this.p0 = new ObservableField("");
        MenuItem menuItem2 = aVar.getMenuItem().getMenuItem();
        Double dF = aVar.getMenuItem().getRestaurant().f();
        dF.getClass();
        this.A0 = new l1(menuItem2, str, kVar, z2, iFeatureFlags, dF.doubleValue(), sharedPreferences, in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, null, null, false, false, 511), analyticsData, new DishFirstItemViewModel$tooltipDelegateViewModel$1(1, this, o.class, "onTooltipDelegateEvent", "onTooltipDelegateEvent(Lin/swiggy/android/instamart_tooltip_kit/TooltipDelegateViewModel$Companion$TooltipSupportedWidgetEvent;)V", 0), c0Var.g());
        this.C0 = LazyKt.lazy(new n(this, 6));
        this.c1 = LazyKt.lazy(new n(this, 7));
        this.e1 = LazyKt.lazy(new n(this, 8));
        this.g1 = LazyKt.lazy(new n(this, 9));
        this.p1 = LazyKt.lazy(new n(this, 10));
        this.x1 = getClass() == o.class;
        this.y1 = LazyKt.lazy(new n(this, 11));
        this.A1 = LazyKt.lazy(new n(this, 12));
        this.C1 = LazyKt.lazy(new n(this, 13));
        this.T1 = new in.swiggy.android.mvvm.viewmodels.j(this, 17);
        this.U1 = LazyKt.lazy(new in.swiggy.android.widget.stackedDiscovery.utils.b(7));
        this.V1 = LazyKt.lazy(new n(this, i4));
        this.W1 = new ObservableInt(0);
        this.X1 = LazyKt.lazy(new n(this, 2));
        this.Y1 = LazyKt.lazy(new n(this, 3));
        this.Z1 = LazyKt.lazy(new n(this, 4));
    }

    public static final void F0(o oVar) {
        Restaurant restaurant = oVar.U;
        in.swiggy.android.cartkit.interfaces.a aVar = oVar.f79498f;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar2 = oVar.f79494a;
        List comboItems = aVar2.getComboItems();
        if (comboItems != null && !comboItems.isEmpty()) {
            if (aVar != null) {
                MenuComboEntity menuComboEntity = aVar2.getMenuComboEntity();
                aVar.d(menuComboEntity != null ? menuComboEntity.getData() : null, restaurant, oVar.Q0());
                return;
            }
            return;
        }
        int iL1 = oVar.l1();
        int iS = oVar.T0().S();
        if (aVar != null) {
            aVar.A(oVar.T, restaurant, oVar.Q0(), new g(oVar, iL1, iS, 2));
        }
    }

    public static final void I0(o oVar, String str, String str2, String str3) {
        String strT;
        LinkedHashMap linkedHashMap;
        AnalyticsData restaurantAnalyticsData;
        List<String> listPathSegments;
        String host;
        MenuItem menuItem = oVar.T;
        String strF1 = oVar.f1();
        String strValueOf = String.valueOf(((MenuItemV2Entity) oVar.Y1.getF87262a()).getDeeplink());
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
        String strSubstring = "";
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
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV != null && (host = httpUrlV.getHost()) != null) {
            strSubstring = host;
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
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(h0.C(oVar.U, linkedHashMap2, menuItem, oVar.U0(), oVar.f79495c));
        in.swiggy.android.analytics.interfaces.a aVar = oVar.o;
        String str4 = oVar.p;
        Integer intOrNull = StringsKt.toIntOrNull(str3);
        int iIntValue = (intOrNull != null ? intOrNull.intValue() : 0) + 1;
        String strX0 = oVar.X0(str2, str3);
        Map<String, String> extraData = oVar.s.getExtraData();
        if (extraData != null) {
            linkedHashMap = new LinkedHashMap(extraData);
            linkedHashMap.put("soft_cart_items", androidx.camera.core.impl.utils.executor.i.A(oVar.T0()));
            linkedHashMap.put("Badges", CollectionsKt.b0(androidx.camera.core.impl.utils.executor.i.t(menuItem), null, null, null, null, 63));
            linkedHashMap.put("redirect", strSubstring);
            linkedHashMap.putAll(linkedHashMap2);
        } else {
            linkedHashMap = null;
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(str4, str, strF1, iIntValue, strX0, linkedHashMap);
        cVarS.getClass();
        if (Intrinsics.e(oVar.p, "DO-QR-Menu-Page") && (restaurantAnalyticsData = oVar.f79494a.getRestaurantAnalyticsData()) != null) {
            in.swiggy.android.analytics.interfaces.a aVar2 = oVar.o;
            String screenName = restaurantAnalyticsData.getScreenName();
            String clickObjectName = restaurantAnalyticsData.getClickObjectName();
            String value = restaurantAnalyticsData.getValue();
            Integer intOrNull2 = StringsKt.toIntOrNull(str3);
            cVarS = aVar2.f((intOrNull2 != null ? intOrNull2.intValue() : 0) + 1, screenName, clickObjectName, value, restaurantAnalyticsData.getContext());
            cVarS.getClass();
        }
        oVar.o.d(cVarS);
    }

    public static Spanned i1(o oVar) {
        MenuItem menuItem = oVar.T;
        if (menuItem.u()) {
            return oVar.u1() ? kotlin.jvm.internal.m.Q(menuItem.g()) : kotlin.jvm.internal.m.Q(menuItem.f());
        }
        return oVar.u1() ? kotlin.jvm.internal.m.Q(menuItem.i()) : kotlin.jvm.internal.m.Q(menuItem.h());
    }

    public static String y1(o oVar) {
        if (oVar.T.u()) {
            return oVar.T.h();
        }
        oVar.getClass();
        return "";
    }

    public boolean A1() {
        return this.x1;
    }

    public void B1() {
    }

    public final void D1(boolean z) {
        MenuItem menuItem = this.T;
        Double d2 = menuItem.potentialDiscountedPrice;
        Double dValueOf = (d2 == null || d2.doubleValue() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : Double.valueOf(menuItem.potentialDiscountedPrice.doubleValue() / 100.0d);
        this.p0.f((!z || dValueOf.doubleValue() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? "" : in.swiggy.android.dish.dishviewmodels.s.q(dValueOf.doubleValue()));
    }

    public final void K0() {
        int iL1;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f79494a;
        List comboItems = aVar.getComboItems();
        if (comboItems == null || comboItems.isEmpty()) {
            iL1 = l1();
        } else {
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarT0 = T0();
            MenuComboEntity menuComboEntity = aVar.getMenuComboEntity();
            iL1 = aVarT0.k(menuComboEntity != null ? menuComboEntity.getData() : null);
        }
        int i2 = this.W1.b;
        MenuItem menuItem = this.T;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f79503k;
        in.swiggy.android.mvvm.services.k kVar = this.b;
        if (i2 < iL1) {
            if (iL1 == 1) {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(o.class, kVar.getString(d0.cart_item_added_short));
                return;
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(o.class, kVar.d(d0.cart_item_added_content_description, menuItem.mName, Integer.valueOf(iL1)));
                return;
            }
        }
        if (i2 > iL1) {
            if (iL1 == 0) {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(o.class, kVar.getString(d0.cart_item_removed_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(o.class, kVar.d(d0.cart_item_removed_content_description, menuItem.mName, Integer.valueOf(iL1)));
            }
        }
    }

    public final void M0() {
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.R);
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.S);
        setOrchestratorProvider(null);
        in.swiggy.android.widget.multisizemxn.item.e eVar = this.N;
        if (eVar != null) {
            this.M.removeCallbacks(eVar);
            this.N = null;
        }
        ObservableBoolean customizationSheetDismissCallback = U0().getCustomizationSheetDismissCallback();
        if (customizationSheetDismissCallback != null) {
            customizationSheetDismissCallback.y3(this.T1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00d1  */
    public in.swiggy.dls.componentkit.menuitem.c0 P0() {
        in.swiggy.dls.componentkit.menuitem.s sVar;
        e0 e0Var;
        in.swiggy.dls.componentkit.menuitem.n nVarV;
        Float fG;
        in.swiggy.android.mvvm.services.k kVar = this.b;
        Integer num = this.v;
        int iIntValue = num != null ? num.intValue() : kVar.n(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_small_image_card_width);
        Integer num2 = this.w;
        int iIntValue2 = num2 != null ? num2.intValue() : kVar.n(in.swiggy.dls.componentkit.e.dls_ck_recommended_menu_item_small_image_card_height);
        MenuItem menuItem = this.T;
        String str = menuItem.mImagePath;
        if (str != null) {
            str.length();
        }
        Restaurant restaurant = this.U;
        k1(menuItem, restaurant);
        String str2 = menuItem.contentDescription;
        String strO = (str2 == null || str2.length() == 0) ? androidx.camera.camera2.internal.l.o(menuItem.mName, " Dish") : menuItem.contentDescription;
        String str3 = menuItem.mName;
        str3.getClass();
        Spanned spannedI1 = i1(this);
        DietaryClassification dietaryClassificationA1 = a1();
        String str4 = menuItem.rating;
        in.swiggy.dls.componentkit.menuitem.q qVar = new in.swiggy.dls.componentkit.menuitem.q(str3, spannedI1, dietaryClassificationA1, null, null, Float.valueOf((str4 == null || (fG = kotlin.text.w.g(str4)) == null) ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : fG.floatValue()), null, null, in.swiggy.android.menucommons.utils.b.a(menuItem, kVar, d0.string_with_peranthisis, AppTypeRatingConfig.Swiggy), null, in.swiggy.android.accounts.utils.b.F(menuItem.offerCategory), menuItem.offerHeader, menuItem.offerSubHeader, null, 0, 101784);
        String strH1 = h1();
        if (strH1 == null) {
            strH1 = "";
        }
        in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(this.f79497e, false, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), true, false, 496);
        int i2 = in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder;
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
        in.swiggy.android.dls.imageloading.d dVar = new in.swiggy.android.dls.imageloading.d(aVarB, in.swiggy.android.commonsui.utils.dls.i.c(this.f79496d, i2, false, bucketKey$BucketKeyValue, false, 26));
        in.swiggy.dls.componentkit.menuitem.t tVarK1 = k1(menuItem, restaurant);
        if (z1()) {
            sVar = null;
        } else {
            List<DishImageBadge> list = menuItem.itemOverlayTags;
            list.getClass();
            DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list);
            if (dishImageBadge != null) {
                sVar = new in.swiggy.dls.componentkit.menuitem.s(new in.swiggy.android.dls.imageloading.e(dishImageBadge.getImageId(), in.swiggy.android.commonsui.utils.dls.j.b(this.f79497e, false, 0, 0, true, false, 496), in.swiggy.android.commonsui.utils.dls.i.c(this.f79496d, 0, false, bucketKey$BucketKeyValue, false, 25)));
            } else {
                sVar = null;
            }
        }
        int i3 = this.W1.b;
        in.swiggy.android.widget.rxcards.viewmodels.rig.h hVarR0 = R0();
        strO.getClass();
        in.swiggy.android.dls.a aVar = new in.swiggy.android.dls.a(strO, "");
        n nVar = new n(this, 17);
        String strY1 = y1(this);
        this.x.getClass();
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.c cVarP1 = p1();
        boolean z = restaurant.isPromoted;
        in.swiggy.dls.componentkit.menuitem.dishtagitem.d dVarM1 = m1();
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar2 = this.f79494a;
        if (aVar2.getHideRestaurantDetails()) {
            e0Var = null;
        } else {
            String str5 = restaurant.mName;
            str5.getClass();
            String strO2 = restaurant.o();
            String str6 = strO2 == null ? "" : strO2;
            String strL = restaurant.l();
            e0Var = new e0(str5, str6, strL == null ? "" : strL, new n(this, 15), x1());
        }
        if (z1()) {
            nVarV = null;
        } else {
            List<DishImageBadge> list2 = menuItem.imageBadges;
            list2.getClass();
            nVarV = androidx.camera.core.impl.utils.executor.i.v(list2);
        }
        in.swiggy.dls.componentkit.nuggets.imagechicletcard.a aVar3 = new in.swiggy.dls.componentkit.nuggets.imagechicletcard.a(false);
        in.swiggy.android.dls.onelabel.e eVarS1 = !aVar2.getShowOneBanner() ? null : s1();
        boolean z2 = !this.Z;
        int i4 = in.swiggy.android.dls.h.dimen_0dp;
        String str7 = menuItem.outOfStockImageId;
        HashMap mapE = p0.e(new Pair(XPKeys.USE_OVERLAY2, String.valueOf(this.C.b())));
        AddButtonConfiguration addButtonConfiguration = aVar2.getMenuItem().getAddButtonConfiguration();
        String text = addButtonConfiguration != null ? addButtonConfiguration.getText() : null;
        AddButtonConfiguration addButtonConfiguration2 = aVar2.getMenuItem().getAddButtonConfiguration();
        Integer icon = addButtonConfiguration2 != null ? addButtonConfiguration2.getIcon() : null;
        AddButtonIcon.ADD_BUTTON_ICON_QUICK_CHECKOUT add_button_icon_quick_checkout = AddButtonIcon.ADD_BUTTON_ICON_QUICK_CHECKOUT.INSTANCE;
        Integer numValueOf = (icon != null && icon.intValue() == add_button_icon_quick_checkout.f27073a) ? Integer.valueOf(in.swiggy.android.dls.i.ic_chevron_right_14x12) : null;
        AddButtonConfiguration addButtonConfiguration3 = aVar2.getMenuItem().getAddButtonConfiguration();
        Integer icon2 = addButtonConfiguration3 != null ? addButtonConfiguration3.getIcon() : null;
        in.swiggy.dls.componentkit.menuitem.c0 c0Var = new in.swiggy.dls.componentkit.menuitem.c0(qVar, strH1, dVar, tVarK1, sVar, Integer.valueOf(i3), hVarR0, aVar, nVar, strY1, cVarP1, z, aVar3, dVarM1, e0Var, nVarV, (in.swiggy.android.dls.onelabel.c) eVarS1, mapE, this.v, this.w, Boolean.valueOf(z2), str7, null, i4, text, numValueOf, (icon2 != null && icon2.intValue() == add_button_icon_quick_checkout.f27073a) ? Integer.valueOf(kVar.n(in.swiggy.android.dls.h.spacing_xx_small)) : null, new m(this, 2), null, null, 0, d1(), new DishFirstItemViewModel$createDataModel$1(1, this.A0, l1.class, "onToolTipTargetsLocked", "onToolTipTargetsLocked(Ljava/util/List;)V", 0), (a0) this.C1.getF87262a(), null, null, null, null, null, 0, 243270144, 16231);
        this.L = c0Var;
        return c0Var;
    }

    public final String Q0() {
        return (com.facebook.appevents.j.O(this.f79495c.getValue("menu_customization_veg_filter"), false) && in.swiggy.android.dish.dishviewmodels.s.b) ? MenuItem.VEG : MenuItem.NON_VEG;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final in.swiggy.android.widget.rxcards.viewmodels.rig.h R0() {
        boolean z = this.Z;
        in.swiggy.android.differentialapps.b bVar = this.x;
        if (!z) {
            bVar.getClass();
            return new in.swiggy.dls.componentkit.menuitem.b(this.Y, ItemButtonSize.SMALL);
        }
        String str = this.K;
        bVar.getClass();
        ThemeType themeType = ThemeType.DEFAULT;
        themeType.getClass();
        if (str != null && str.length() != 0) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            switch (upperCase.hashCode()) {
                case -1646729372:
                    if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_BLACK")) {
                        themeType = ThemeType.DO_DIGITAL_MENU_BRAND_BLACK;
                    }
                    break;
                case -1641929112:
                    if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_GREEN")) {
                        themeType = ThemeType.DO_DIGITAL_MENU_BRAND_GREEN;
                    }
                    break;
                case -330214347:
                    if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_BLUE")) {
                        themeType = ThemeType.DO_DIGITAL_MENU_BRAND_BLUE;
                    }
                    break;
                case 868727625:
                    if (upperCase.equals("THEME_DIGITAL_MENU_BRAND_ORANGE")) {
                        themeType = ThemeType.DO_DIGITAL_MENU_BRAND_ORANGE;
                    }
                    break;
            }
        }
        return new in.swiggy.dls.componentkit.menuitem.a(new n(this, 14), new n(this, 16), new DishFirstItemViewModel$getActionBtn$actionButton$1(0, this, o.class, "launchCart", "launchCart()V", 0), "", themeType, (AddItemButtonV2Variant) null, 96);
    }

    public final in.swiggy.android.repositories.cart.interfaces.cart.a T0() {
        Object f87262a = this.W.getF87262a();
        f87262a.getClass();
        return (in.swiggy.android.repositories.cart.interfaces.cart.a) f87262a;
    }

    public final ICartService U0() {
        return (ICartService) this.V.getF87262a();
    }

    public final c V0() {
        return (c) this.c1.getF87262a();
    }

    public final String X0(String str, String str2) {
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Restaurant restaurant = this.U;
        linkedHashMap.put("rest_id", restaurant.mId);
        MenuItem menuItem = this.T;
        linkedHashMap.put("item_id", menuItem.mId);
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
        linkedHashMap.put("actual_price", String.valueOf(menuItem.n()));
        linkedHashMap.put("shown_price", String.valueOf(menuItem.e()));
        linkedHashMap.put("journey_type", "DISH_FIRST");
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        com.google.android.gms.common.api.internal.e0 e0Var = rVar.b;
        kotlin.reflect.m mVar = KTypeProjection.f87500c;
        kotlin.jvm.internal.a0 a0VarC = kotlin.jvm.internal.q.c(String.class);
        mVar.getClass();
        return rVar.d(b0.f(e0Var, kotlin.jvm.internal.q.b(kotlin.jvm.internal.q.e(Map.class, kotlin.reflect.m.a(a0VarC), kotlin.reflect.m.a(kotlin.jvm.internal.q.c(String.class))))), linkedHashMap);
    }

    public final ObservableField Y0() {
        return (ObservableField) this.X1.getF87262a();
    }

    public final DietaryClassification a1() {
        String strR = this.T.r();
        boolean zE = Intrinsics.e(strR, MenuItem.VEG);
        in.swiggy.android.commons.utils.a aVar = this.H;
        if (zE) {
            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a();
            appTypeA.getClass();
            return in.swiggy.android.apputils.b.f30287a[appTypeA.ordinal()] == 2 ? DietaryClassification.VEG_WHITE_BG : DietaryClassification.VEG;
        }
        if (Intrinsics.e(strR, MenuItem.NOT_APPLICABLE)) {
            return DietaryClassification.NONE;
        }
        AppType appTypeA2 = ((in.swiggy.android.dependencyconfig.d) aVar).a();
        appTypeA2.getClass();
        return in.swiggy.android.apputils.b.f30287a[appTypeA2.ordinal()] == 2 ? DietaryClassification.NON_VEG_WHITE_BG : DietaryClassification.NON_VEG;
    }

    public int b() {
        return ((Number) this.Z1.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.menucommons.helpers.a
    public final ListingMenuItem b3() {
        return this.f79494a.getMenuItem();
    }

    public in.swiggy.dls.componentkit.srp.d d1() {
        return null;
    }

    public final String f1() {
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f79494a;
        List comboItems = aVar.getComboItems();
        Restaurant restaurant = this.U;
        if (comboItems == null || comboItems.isEmpty()) {
            return defpackage.w.m(restaurant.mId, "~", this.T.mId);
        }
        String str = restaurant.mId;
        List comboItems2 = aVar.getComboItems();
        if (comboItems2 != null) {
            Iterator it = comboItems2.iterator();
            while (it.hasNext()) {
                str = ((Object) str) + "~" + ((ListingMenuItem) it.next()).getMenuItem().mId;
            }
        }
        str.getClass();
        return str;
    }

    public final String h1() {
        MenuItem menuItem = this.T;
        String str = menuItem.mImagePath;
        if (str == null || str.length() == 0) {
            return null;
        }
        return menuItem.mImagePath;
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public void init() {
        MenuComboItem data;
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar = this.f79494a;
        List comboItems = aVar.getComboItems();
        int i2 = 1;
        ObservableInt observableInt = this.W1;
        io.reactivex.internal.disposables.a aVar2 = this.f79505m;
        if (comboItems == null || comboItems.isEmpty()) {
            int iL1 = l1();
            K0();
            observableInt.f(iL1);
            in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.R);
            MenuItem menuItem = this.T;
            in.swiggy.android.apputils.f fVar = this.I;
            io.reactivex.disposables.b bVarL = ((fVar == null || !fVar.b.b) ? U0().subscribeMenuItemChanged(menuItem.mId) : U0().subscribeDineoutItemChanged(menuItem.mId)).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new m(this, 0), 10), new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new m(this, 3), 11));
            this.R = (LambdaSubscriber) bVarL;
            aVar2.b(bVarL);
        } else {
            K0();
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarT0 = T0();
            MenuComboEntity menuComboEntity = aVar.getMenuComboEntity();
            String id = null;
            observableInt.f(aVarT0.k(menuComboEntity != null ? menuComboEntity.getData() : null));
            in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.R);
            ICartService iCartServiceU0 = U0();
            MenuComboEntity menuComboEntity2 = aVar.getMenuComboEntity();
            if (menuComboEntity2 != null && (data = menuComboEntity2.getData()) != null) {
                id = data.getId();
            }
            io.reactivex.disposables.b bVarL2 = iCartServiceU0.subscribeComboItemChanged(id).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new m(this, 6), 8), new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new m(this, i2), 9));
            this.R = (LambdaSubscriber) bVarL2;
            aVar2.b(bVarL2);
        }
        D1(h0.u(this.U, U0(), this.f79495c));
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.S);
        io.reactivex.disposables.b bVarL3 = U0().subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new m(this, 4), 12), new in.swiggy.android.widget_item_dinersone_restaurant_kit.c(new m(this, 5), 13));
        this.S = (LambdaSubscriber) bVarL3;
        aVar2.b(bVarL3);
    }

    public in.swiggy.dls.componentkit.menuitem.t k1(MenuItem menuItem, Restaurant restaurant) {
        String str;
        Drawable drawableF;
        boolean z = false;
        menuItem.getClass();
        restaurant.getClass();
        in.swiggy.dls.componentkit.menuitem.t rVar = null;
        if (z1()) {
            return null;
        }
        RibbonData ribbonData = menuItem.ribbonData;
        if (ribbonData == null || (str = ribbonData.mText) == null) {
            str = "";
        }
        if (menuItem.isBestSeller.booleanValue() || (str.length() > 0 && "Bestseller".equalsIgnoreCase(str))) {
            z = true;
        }
        List<DishImageBadge> list = menuItem.itemOverlayTags;
        list.getClass();
        DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list);
        in.swiggy.android.mvvm.services.k kVar = this.b;
        if (dishImageBadge != null) {
            rVar = new in.swiggy.dls.componentkit.menuitem.s(new in.swiggy.android.dls.imageloading.e(dishImageBadge.getImageId(), in.swiggy.android.commonsui.utils.dls.j.b(this.f79497e, false, 0, 0, true, false, 496), in.swiggy.android.commonsui.utils.dls.i.c(this.f79496d, 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 25)));
        } else if (z) {
            rVar = new in.swiggy.dls.componentkit.menuitem.r(kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_bestseller));
        }
        int i2 = menuItem.itemLevelDiscount;
        if (i2 == 1 || i2 == 3) {
            if (i2 != 1) {
                drawableF = i2 != 3 ? kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1) : kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_b2g1);
            } else {
                drawableF = kVar.f(in.swiggy.dls.componentkit.f.dls_ck_ic_b1g1);
            }
            rVar = new in.swiggy.dls.componentkit.menuitem.r(drawableF);
        }
        if (rVar == null) {
            MenuItem menuItem2 = this.T;
            if (menuItem2.isBolt.booleanValue()) {
                String str2 = menuItem2.boltImageId;
                return new in.swiggy.dls.componentkit.menuitem.s(new in.swiggy.android.dls.imageloading.e(str2 != null ? str2 : "", in.swiggy.android.commonsui.utils.dls.j.b(this.f79497e, false, 0, 0, true, false, 496), in.swiggy.android.commonsui.utils.dls.i.c(this.f79496d, 0, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 25)));
            }
        }
        return rVar;
    }

    public final int l1() {
        MenuItem menuItem = this.T;
        in.swiggy.android.apputils.f fVar = this.I;
        return (fVar == null || !fVar.b.b) ? T0().c0(menuItem) : ((in.swiggy.android.docart.cart.a) U0().getDineoutCart()).e(menuItem);
    }

    @Override // in.swiggy.android.widgetitem.dishfirst.kit.b
    public void m0() {
        LinkedHashMap linkedHashMap;
        AnalyticsData analyticsData = this.s;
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
            String str = this.T.mId;
            str.getClass();
            linkedHashMap.put("item_id", str);
        } else {
            linkedHashMap = null;
        }
        in.swiggy.android.listingkit.interfaces.c.O0(V0(), null, this.U.a(), analyticsData.getExtraData(), linkedHashMap, 5);
    }

    public final in.swiggy.dls.componentkit.menuitem.dishtagitem.d m1() {
        TextStyleV2 textStyleV2L0;
        DlsFontV2 dlsFontV2B0;
        if (!this.f79504l) {
            return null;
        }
        List<MenuSpecialItemCategoryTags> list = this.T.newSpecialCategoryTags;
        list.getClass();
        List<MenuSpecialItemCategoryTags> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        for (MenuSpecialItemCategoryTags menuSpecialItemCategoryTags : list2) {
            String text = menuSpecialItemCategoryTags.getText();
            TextColor textColorC = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags.getTextColor(), "color_highlight");
            LabelFont font = menuSpecialItemCategoryTags.getFont();
            if (font == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            }
            arrayList.add(new in.swiggy.dls.componentkit.menuitem.dishtagitem.e(textColorC, textStyleV2L0, text));
        }
        return new in.swiggy.dls.componentkit.menuitem.dishtagitem.d(arrayList);
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map mapC = h0.C(this.U, this.s.getExtraData(), this.T, U0(), this.f79495c);
        linkedHashMap.putAll(mapC);
        ((i) this.C0.getF87262a()).m(mapC);
    }

    @Override // in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        in.swiggy.android.dish.impl.a aVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AnalyticsData analyticsData = this.s;
        Map mapC = h0.C(this.U, analyticsData.getExtraData(), this.T, U0(), this.f79495c);
        linkedHashMap.putAll(mapC);
        in.swiggy.android.tejas.commons.feature.dishfirst.a aVar2 = this.f79494a;
        List comboItems = aVar2.getComboItems();
        if (comboItems != null && !comboItems.isEmpty()) {
            V0().Z0(mapC);
            MenuComboEntity menuComboEntity = aVar2.getMenuComboEntity();
            if (menuComboEntity == null || (aVar = this.B) == null) {
                return;
            }
            aVar.d(menuComboEntity);
            return;
        }
        V0().Z0(mapC);
        int iL1 = l1();
        int iS = T0().S();
        in.swiggy.android.dishkit.interfaces.a aVar3 = this.f79499g;
        if (aVar3 != null) {
            aVar3.F(new ListingMenuItem(this.T, this.U, null, null, aVar2.getMenuItem().getAddButtonConfiguration(), 4, null), null, this.u.i(X0(this.r, this.q), analyticsData), (224 & 64) != 0 ? null : null, this.U, null, (224 & 32) != 0 ? new in.swiggy.android.discovery.utils.cache.c(19) : new com.moengage.core.internal.storage.database.b(this, iL1, iS, 5), (224 & 128) != 0 ? false : false);
        }
        Function1 function1 = this.E;
        if (function1 != null) {
            function1.invoke(this);
        }
        Function0 function0 = this.D;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // in.swiggy.swiggy.mxn_kit.interfaces.b
    public final void onDestroy() {
        M0();
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        M0();
    }

    public final in.swiggy.dls.componentkit.nuggets.imagechicletcard.c p1() {
        int length = q1().f69611h.length();
        IFeatureFlags iFeatureFlags = this.f79495c;
        Restaurant restaurant = this.U;
        if (length <= 0 || !restaurant.q() || q1().n != HeaderTypeV2.HEADER_TYPE_V2_FINAL_PRICE) {
            if (q1().f69611h.length() <= 0 || !restaurant.q()) {
                return null;
            }
            return new in.swiggy.dls.componentkit.nuggets.imagechicletcard.c(q1().f69611h, q1().f69612i, null, null, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(null, (g0.f(iFeatureFlags) && h0.T(restaurant)) ? OfferType.POCKET_HERO : OfferType.INVALID, 11), 12);
        }
        String str = q1().f69611h;
        String str2 = q1().f69612i;
        if (str2 == null) {
            str2 = "";
        }
        return new in.swiggy.dls.componentkit.nuggets.imagechicletcard.c(str2, null, str, null, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(null, (g0.f(iFeatureFlags) && h0.T(restaurant)) ? OfferType.POCKET_HERO : OfferType.INVALID, 11), 8);
    }

    public final in.swiggy.android.widget.commons.offers.b q1() {
        return (in.swiggy.android.widget.commons.offers.b) this.p1.getF87262a();
    }

    public final in.swiggy.android.dls.onelabel.e s1() {
        String str;
        if (!this.c0) {
            return null;
        }
        SwiggyOneInfo swiggyOneInfo = this.U.swiggyOneInfo;
        Integer badgeType = swiggyOneInfo != null ? swiggyOneInfo.getBadgeType() : null;
        int badgeType2 = SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType();
        if (badgeType != null && badgeType.intValue() == badgeType2) {
            str = "LITE";
        } else {
            str = (badgeType != null && badgeType.intValue() == SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType()) ? "BLACK" : "ONE";
        }
        return new in.swiggy.android.dls.onelabel.c(str);
    }

    public boolean u1() {
        return ((Boolean) this.e1.getF87262a()).booleanValue();
    }

    @Override // in.swiggy.android.menucommons.helpers.a
    public final ObservableInt w0() {
        return this.W1;
    }

    public in.swiggy.dls.componentkit.restaurantlist.datamodels.d0 x1() {
        Restaurant restaurant = this.U;
        if (restaurant.q()) {
            RestaurantSla restaurantSla = restaurant.sla;
            if ((restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS) {
                return new in.swiggy.dls.componentkit.restaurantlist.datamodels.d0(Icon.ONE_BLCK_EXPRESS_12_DP, restaurant.t() ? IconColor.COLOR_SECONDARY_ONE_BLCK : IconColor.TEXT_COLOR_MED_EMPHASIS, restaurant.t() ? TextColor.COLOR_SECONDARY_ONE_BLCK : TextColor.TEXT_COLOR_MED_EMPHASIS);
            }
        }
        return new in.swiggy.dls.componentkit.restaurantlist.datamodels.d0(null, null, TextColor.TEXT_COLOR_MED_EMPHASIS);
    }

    public final boolean z1() {
        return ((Boolean) this.y1.getF87262a()).booleanValue();
    }
}
