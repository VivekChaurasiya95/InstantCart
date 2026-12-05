package in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory;

import androidx.camera.camera2.internal.l;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.gms.measurement.internal.v;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.listingkit.interfaces.r;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.enums.HeaderTypeV2;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBundle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.widget.compose.kit.ComposeItemTheme;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.w1;
import in.swiggy.android.widget.restaurant.commons.services.i;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends o implements r, in.swiggy.android.listingkit.interfaces.c {
    public final Map A;
    public final String B;
    public final Restaurant C;
    public final String D;
    public final v E;
    public final q0 F;
    public boolean G;
    public boolean H;
    public final String I;
    public String J;
    public final String K;
    public final String L;
    public String M;
    public final String N;
    public final String O;
    public String P;
    public final String Q;
    public final String R;
    public final Integer S;
    public final String T;
    public final Lazy U;
    public final Lazy V;
    public final Lazy W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantEntity f68691a;
    public final in.swiggy.android.widget.griddishfirst.view.di.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f68692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WidgetType f68693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f68694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f68695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f68696g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f68697h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final WidgetTheme f68698i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s f68699j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f68700k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.apputils.configurablerating.b f68701l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final k f68702m;
    public final in.swiggy.android.commons.utils.a n;
    public final in.swiggy.android.repositories.interfaces.a o;
    public final io.reactivex.internal.disposables.a p;
    public final in.swiggy.android.analytics.interfaces.a q;
    public final i r;
    public final b2 s;
    public final in.swiggy.android.commonsui.utils.dls.i t;
    public final j u;
    public final in.swiggy.android.widget.commons.relevance.b v;
    public final boolean w;
    public final String x;
    public final boolean y;
    public final w1 z;

    /* JADX WARN: Code duplicated, block: B:16:0x00cf  */
    public c(RestaurantEntity restaurantEntity, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, String str, WidgetType widgetType, String str2, String str3, Map map, boolean z, WidgetTheme widgetTheme, s sVar, int i2, in.swiggy.android.apputils.configurablerating.b bVar, k kVar, in.swiggy.android.commons.utils.a aVar3, in.swiggy.android.repositories.interfaces.a aVar4, io.reactivex.internal.disposables.a aVar5, in.swiggy.android.analytics.interfaces.a aVar6, i iVar, b2 b2Var, in.swiggy.android.commonsui.utils.dls.i iVar2, j jVar, in.swiggy.android.widget.commons.relevance.b bVar2, boolean z2, String str4, boolean z3, w1 w1Var, Map map2, String str5) {
        String screenName;
        String clickObjectName;
        String impressionObjectName;
        str.getClass();
        kVar.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        aVar6.getClass();
        iVar.getClass();
        b2Var.getClass();
        iVar2.getClass();
        jVar.getClass();
        this.f68691a = restaurantEntity;
        this.b = aVar;
        this.f68692c = aVar2;
        this.f68693d = widgetType;
        this.f68694e = str2;
        this.f68695f = str3;
        this.f68696g = map;
        this.f68697h = z;
        this.f68698i = widgetTheme;
        this.f68699j = sVar;
        this.f68700k = i2;
        this.f68701l = bVar;
        this.f68702m = kVar;
        this.n = aVar3;
        this.o = aVar4;
        this.p = aVar5;
        this.q = aVar6;
        this.r = iVar;
        this.s = b2Var;
        this.t = iVar2;
        this.u = jVar;
        this.v = bVar2;
        this.w = z2;
        this.x = str4;
        this.y = z3;
        this.z = w1Var;
        this.A = map2;
        this.B = str5;
        Restaurant data = restaurantEntity.getData();
        this.C = data;
        String str6 = "";
        String str7 = restaurantEntity.getAnalyticsData() != null ? "" : data.adTrackingID;
        this.D = str7;
        this.E = new v(28);
        this.F = kotlinx.coroutines.flow.i.a(Boolean.valueOf(data.isFavourite));
        AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
        if (analyticsData != null && (screenName = analyticsData.getScreenName()) != null) {
            screenName = StringsKt.T(screenName) ? null : screenName;
            screenName = screenName == null ? str : screenName;
        }
        this.I = screenName;
        this.J = g(data.isFavourite);
        str7.getClass();
        AnalyticsData analyticsData2 = restaurantEntity.getAnalyticsData();
        final int i3 = 2;
        final int i4 = 1;
        if (analyticsData2 == null || (clickObjectName = analyticsData2.getClickObjectName()) == null) {
            int i5 = widgetType == null ? -1 : f.f68711a[widgetType.ordinal()];
            if (i5 == 1) {
                clickObjectName = "click-similar-restaurant-item";
            } else if (i5 == 2) {
                clickObjectName = "click-brand-carousel-item";
            } else if (i5 != 3) {
                clickObjectName = "click-favorite-restaurant-item";
            } else {
                clickObjectName = str.equals("collection") ? "click-restaurant" : "click-delivering-now";
            }
        }
        this.K = in.swiggy.android.feature.fingerprint.e.y(str7, clickObjectName);
        this.L = data.mId;
        this.M = this.J;
        AnalyticsData analyticsData3 = restaurantEntity.getAnalyticsData();
        if (analyticsData3 == null || (impressionObjectName = analyticsData3.getImpressionObjectName()) == null) {
            String str8 = data.adTrackingID;
            str8.getClass();
            int i6 = widgetType != null ? f.f68711a[widgetType.ordinal()] : -1;
            if (i6 == 1) {
                str6 = "impression-similar-restaurant-item";
            } else if (i6 == 2) {
                str6 = "impression-brand-carousel-item";
            } else if (i6 != 3) {
                str6 = "impression-favorite-restaurant-item";
            } else if (!str.equals("collection")) {
                str6 = "impression-delivering-now";
            } else if (!StringsKt.T(str8)) {
                str6 = "impression-restaurant";
            }
            impressionObjectName = str6;
        }
        this.N = in.swiggy.android.feature.fingerprint.e.y(str7, impressionObjectName);
        String str9 = data.mId;
        this.O = str9;
        this.P = this.J;
        this.Q = "stacked_widgets";
        this.R = str9;
        this.S = Integer.valueOf(i2);
        this.T = "restaurant";
        final int i7 = 0;
        this.U = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:121:0x0203  */
            /* JADX WARN: Code duplicated, block: B:16:0x0044  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Pair pair;
                HeaderTypeV2 headerType;
                String str10;
                String subHeader;
                String header;
                Integer numValueOf;
                Integer num;
                Integer numValueOf2;
                ThemeInfo defaultMode;
                ThemeInfo defaultMode2;
                int i8 = i7;
                in.swiggy.dls.componentkit.overlay.d dVar = null;
                c cVar = this.b;
                switch (i8) {
                    case 0:
                        Map map3 = cVar.f68696g;
                        RestaurantEntity restaurantEntity2 = cVar.f68691a;
                        if (map3 != null && !map3.isEmpty()) {
                            return map3;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = restaurantEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = restaurantEntity2.getWidgetId();
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 1:
                        k kVar2 = cVar.f68702m;
                        in.swiggy.android.apputils.configurablerating.b bVar3 = cVar.f68701l;
                        Restaurant restaurant = cVar.C;
                        WidgetTheme widgetTheme2 = cVar.f68698i;
                        restaurant.getClass();
                        if (restaurant.t()) {
                            if (((widgetTheme2 == null || (defaultMode2 = widgetTheme2.getDefaultMode()) == null) ? null : defaultMode2.getThemeType()) != ThemeType.THEME_TYPE_DARK) {
                                pair = new Pair(TextColor.COLOR_SECONDARY_ONE_BLCK, IconColor.COLOR_SECONDARY_ONE_BLCK);
                            } else {
                                pair = new Pair(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                            }
                        } else {
                            pair = new Pair(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                        }
                        TextColor textColor = (TextColor) pair.f87263a;
                        IconColor iconColor = (IconColor) pair.b;
                        RestaurantSla restaurantSla = restaurant.sla;
                        boolean z4 = (restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS;
                        textColor.getClass();
                        iconColor.getClass();
                        String str11 = restaurant.mId;
                        RequestContextMetadata contextMetadata2 = cVar.f68691a.getContextMetadata();
                        String requestId2 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        if (requestId2 == null) {
                            requestId2 = "";
                        }
                        String strO = l.o(str11, requestId2);
                        in.swiggy.android.widget.griddishfirst.view.di.a aVar8 = cVar.b;
                        in.swiggy.android.widget.griddishfirst.view.di.a aVar9 = cVar.f68692c;
                        String str12 = restaurant.mName;
                        str12.getClass();
                        String strL = restaurant.l();
                        if (strL == null) {
                            strL = "--";
                        }
                        String str13 = strL;
                        RatingAssetBracket ratingAssetBracketA = bVar3.a(restaurant.l());
                        String strO2 = restaurant.o();
                        String str14 = strO2 == null ? "" : strO2;
                        String strD = restaurant.d(1);
                        strD.getClass();
                        if (strD.length() <= 0) {
                            strD = null;
                        }
                        String strI = strD != null ? in.swiggy.android.dodineoutwidgets.di.a.i(strD) : null;
                        String str15 = restaurant.mImagePath;
                        str15.getClass();
                        in.swiggy.android.dls.imageloading.a aVar10 = new in.swiggy.android.dls.imageloading.a(j.b(cVar.u, false, Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_92dp)), Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_112dp)), false, false, 505), in.swiggy.android.commonsui.utils.dls.i.b(cVar.t, BucketKey$BucketKeyValue.MODERATE_HIGH, null, 2));
                        if (restaurant.q()) {
                            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(restaurant);
                            String strK = (aggregatedDiscountInfoV3X == null || (header = aggregatedDiscountInfoV3X.getHeader()) == null) ? null : x0.k(header);
                            if (strK == null) {
                                strK = "";
                            }
                            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X2 = h0.x(restaurant);
                            String strK2 = (aggregatedDiscountInfoV3X2 == null || (subHeader = aggregatedDiscountInfoV3X2.getSubHeader()) == null) ? null : x0.k(subHeader);
                            OfferType offerTypeM = h0.M(restaurant, false, false);
                            boolean z5 = offerTypeM == OfferType.NEXT_ORDER_BENEFIT;
                            if (strK.length() != 0 || z5) {
                                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X3 = h0.x(restaurant);
                                if (aggregatedDiscountInfoV3X3 == null || (headerType = aggregatedDiscountInfoV3X3.getHeaderType()) == null) {
                                    headerType = HeaderTypeV2.HEADER_TYPE_V2_INVALID;
                                }
                                HeaderTypeV2 headerTypeV2 = HeaderTypeV2.HEADER_TYPE_V2_FINAL_PRICE;
                                String str16 = strK;
                                if (headerType != headerTypeV2) {
                                    strK = null;
                                }
                                if (headerType == headerTypeV2) {
                                    str10 = strK2 == null ? "" : strK2;
                                } else {
                                    str10 = str16;
                                }
                                String str17 = headerType == headerTypeV2 ? null : strK2;
                                in.swiggy.dls.componentkit.overlay.h hVar = new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(restaurant.isPromoted), strK, true);
                                String strL2 = h0.L(restaurant, false, false, false);
                                OfferType offerType = OfferType.CRAZY_DEAL;
                                dVar = new in.swiggy.dls.componentkit.overlay.d(new in.swiggy.dls.componentkit.overlay.o(hVar, str10, str17, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(strL2, offerTypeM == offerType ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.CAPTION_NEUTRAL_BLACK, offerTypeM, offerTypeM == offerType ? in.swiggy.android.commonsui.ui.g.dimen_30dp : in.swiggy.android.commonsui.ui.g.dimen_24dp), null, 48));
                            }
                        }
                        in.swiggy.dls.componentkit.overlay.d dVar2 = dVar;
                        boolean z6 = restaurant.isPromoted;
                        boolean zI = cVar.i();
                        if (cVar.i()) {
                            SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
                            Integer badgeType = swiggyOneInfo != null ? swiggyOneInfo.getBadgeType() : null;
                            int badgeType2 = SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType();
                            if (badgeType != null && badgeType.intValue() == badgeType2) {
                                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.one_lite_horizontal_logo);
                            } else {
                                numValueOf = (badgeType != null && badgeType.intValue() == SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType()) ? Integer.valueOf(in.swiggy.android.dls.i.swiggy_black_logo) : Integer.valueOf(in.swiggy.android.dls.i.one_banner_component_logo);
                            }
                            num = numValueOf;
                        } else {
                            num = null;
                        }
                        if (cVar.i()) {
                            SwiggyOneInfo swiggyOneInfo2 = restaurant.swiggyOneInfo;
                            if (swiggyOneInfo2 != null) {
                                Integer badgeType3 = swiggyOneInfo2.getBadgeType();
                                int badgeType4 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType3 != null && badgeType3.intValue() == badgeType4) {
                                    numValueOf2 = null;
                                }
                            }
                            numValueOf2 = Integer.valueOf(in.swiggy.android.dls.i.rounded_one_banner_20dp);
                        } else {
                            numValueOf2 = null;
                        }
                        return kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.c(strO, aVar8, aVar9, str12, str13, ratingAssetBracketA, str14, strI, str15, aVar10, dVar2, z6, zI, num, numValueOf2, !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) cVar.n).a()), kotlinx.coroutines.flow.i.d(cVar.F), ((widgetTheme2 == null || (defaultMode = widgetTheme2.getDefaultMode()) == null) ? null : defaultMode.getThemeType()) == ThemeType.THEME_TYPE_DARK ? ComposeItemTheme.Dark : ComposeItemTheme.Light, textColor, z4, iconColor));
                    default:
                        return kotlinx.coroutines.flow.i.d((c0) cVar.V.getF87262a());
                }
            }
        });
        this.V = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:121:0x0203  */
            /* JADX WARN: Code duplicated, block: B:16:0x0044  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Pair pair;
                HeaderTypeV2 headerType;
                String str10;
                String subHeader;
                String header;
                Integer numValueOf;
                Integer num;
                Integer numValueOf2;
                ThemeInfo defaultMode;
                ThemeInfo defaultMode2;
                int i8 = i4;
                in.swiggy.dls.componentkit.overlay.d dVar = null;
                c cVar = this.b;
                switch (i8) {
                    case 0:
                        Map map3 = cVar.f68696g;
                        RestaurantEntity restaurantEntity2 = cVar.f68691a;
                        if (map3 != null && !map3.isEmpty()) {
                            return map3;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = restaurantEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = restaurantEntity2.getWidgetId();
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 1:
                        k kVar2 = cVar.f68702m;
                        in.swiggy.android.apputils.configurablerating.b bVar3 = cVar.f68701l;
                        Restaurant restaurant = cVar.C;
                        WidgetTheme widgetTheme2 = cVar.f68698i;
                        restaurant.getClass();
                        if (restaurant.t()) {
                            if (((widgetTheme2 == null || (defaultMode2 = widgetTheme2.getDefaultMode()) == null) ? null : defaultMode2.getThemeType()) != ThemeType.THEME_TYPE_DARK) {
                                pair = new Pair(TextColor.COLOR_SECONDARY_ONE_BLCK, IconColor.COLOR_SECONDARY_ONE_BLCK);
                            } else {
                                pair = new Pair(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                            }
                        } else {
                            pair = new Pair(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                        }
                        TextColor textColor = (TextColor) pair.f87263a;
                        IconColor iconColor = (IconColor) pair.b;
                        RestaurantSla restaurantSla = restaurant.sla;
                        boolean z4 = (restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS;
                        textColor.getClass();
                        iconColor.getClass();
                        String str11 = restaurant.mId;
                        RequestContextMetadata contextMetadata2 = cVar.f68691a.getContextMetadata();
                        String requestId2 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        if (requestId2 == null) {
                            requestId2 = "";
                        }
                        String strO = l.o(str11, requestId2);
                        in.swiggy.android.widget.griddishfirst.view.di.a aVar8 = cVar.b;
                        in.swiggy.android.widget.griddishfirst.view.di.a aVar9 = cVar.f68692c;
                        String str12 = restaurant.mName;
                        str12.getClass();
                        String strL = restaurant.l();
                        if (strL == null) {
                            strL = "--";
                        }
                        String str13 = strL;
                        RatingAssetBracket ratingAssetBracketA = bVar3.a(restaurant.l());
                        String strO2 = restaurant.o();
                        String str14 = strO2 == null ? "" : strO2;
                        String strD = restaurant.d(1);
                        strD.getClass();
                        if (strD.length() <= 0) {
                            strD = null;
                        }
                        String strI = strD != null ? in.swiggy.android.dodineoutwidgets.di.a.i(strD) : null;
                        String str15 = restaurant.mImagePath;
                        str15.getClass();
                        in.swiggy.android.dls.imageloading.a aVar10 = new in.swiggy.android.dls.imageloading.a(j.b(cVar.u, false, Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_92dp)), Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_112dp)), false, false, 505), in.swiggy.android.commonsui.utils.dls.i.b(cVar.t, BucketKey$BucketKeyValue.MODERATE_HIGH, null, 2));
                        if (restaurant.q()) {
                            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(restaurant);
                            String strK = (aggregatedDiscountInfoV3X == null || (header = aggregatedDiscountInfoV3X.getHeader()) == null) ? null : x0.k(header);
                            if (strK == null) {
                                strK = "";
                            }
                            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X2 = h0.x(restaurant);
                            String strK2 = (aggregatedDiscountInfoV3X2 == null || (subHeader = aggregatedDiscountInfoV3X2.getSubHeader()) == null) ? null : x0.k(subHeader);
                            OfferType offerTypeM = h0.M(restaurant, false, false);
                            boolean z5 = offerTypeM == OfferType.NEXT_ORDER_BENEFIT;
                            if (strK.length() != 0 || z5) {
                                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X3 = h0.x(restaurant);
                                if (aggregatedDiscountInfoV3X3 == null || (headerType = aggregatedDiscountInfoV3X3.getHeaderType()) == null) {
                                    headerType = HeaderTypeV2.HEADER_TYPE_V2_INVALID;
                                }
                                HeaderTypeV2 headerTypeV2 = HeaderTypeV2.HEADER_TYPE_V2_FINAL_PRICE;
                                String str16 = strK;
                                if (headerType != headerTypeV2) {
                                    strK = null;
                                }
                                if (headerType == headerTypeV2) {
                                    str10 = strK2 == null ? "" : strK2;
                                } else {
                                    str10 = str16;
                                }
                                String str17 = headerType == headerTypeV2 ? null : strK2;
                                in.swiggy.dls.componentkit.overlay.h hVar = new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(restaurant.isPromoted), strK, true);
                                String strL2 = h0.L(restaurant, false, false, false);
                                OfferType offerType = OfferType.CRAZY_DEAL;
                                dVar = new in.swiggy.dls.componentkit.overlay.d(new in.swiggy.dls.componentkit.overlay.o(hVar, str10, str17, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(strL2, offerTypeM == offerType ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.CAPTION_NEUTRAL_BLACK, offerTypeM, offerTypeM == offerType ? in.swiggy.android.commonsui.ui.g.dimen_30dp : in.swiggy.android.commonsui.ui.g.dimen_24dp), null, 48));
                            }
                        }
                        in.swiggy.dls.componentkit.overlay.d dVar2 = dVar;
                        boolean z6 = restaurant.isPromoted;
                        boolean zI = cVar.i();
                        if (cVar.i()) {
                            SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
                            Integer badgeType = swiggyOneInfo != null ? swiggyOneInfo.getBadgeType() : null;
                            int badgeType2 = SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType();
                            if (badgeType != null && badgeType.intValue() == badgeType2) {
                                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.one_lite_horizontal_logo);
                            } else {
                                numValueOf = (badgeType != null && badgeType.intValue() == SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType()) ? Integer.valueOf(in.swiggy.android.dls.i.swiggy_black_logo) : Integer.valueOf(in.swiggy.android.dls.i.one_banner_component_logo);
                            }
                            num = numValueOf;
                        } else {
                            num = null;
                        }
                        if (cVar.i()) {
                            SwiggyOneInfo swiggyOneInfo2 = restaurant.swiggyOneInfo;
                            if (swiggyOneInfo2 != null) {
                                Integer badgeType3 = swiggyOneInfo2.getBadgeType();
                                int badgeType4 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType3 != null && badgeType3.intValue() == badgeType4) {
                                    numValueOf2 = null;
                                }
                            }
                            numValueOf2 = Integer.valueOf(in.swiggy.android.dls.i.rounded_one_banner_20dp);
                        } else {
                            numValueOf2 = null;
                        }
                        return kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.c(strO, aVar8, aVar9, str12, str13, ratingAssetBracketA, str14, strI, str15, aVar10, dVar2, z6, zI, num, numValueOf2, !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) cVar.n).a()), kotlinx.coroutines.flow.i.d(cVar.F), ((widgetTheme2 == null || (defaultMode = widgetTheme2.getDefaultMode()) == null) ? null : defaultMode.getThemeType()) == ThemeType.THEME_TYPE_DARK ? ComposeItemTheme.Dark : ComposeItemTheme.Light, textColor, z4, iconColor));
                    default:
                        return kotlinx.coroutines.flow.i.d((c0) cVar.V.getF87262a());
                }
            }
        });
        this.W = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.factory.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:121:0x0203  */
            /* JADX WARN: Code duplicated, block: B:16:0x0044  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Pair pair;
                HeaderTypeV2 headerType;
                String str10;
                String subHeader;
                String header;
                Integer numValueOf;
                Integer num;
                Integer numValueOf2;
                ThemeInfo defaultMode;
                ThemeInfo defaultMode2;
                int i8 = i3;
                in.swiggy.dls.componentkit.overlay.d dVar = null;
                c cVar = this.b;
                switch (i8) {
                    case 0:
                        Map map3 = cVar.f68696g;
                        RestaurantEntity restaurantEntity2 = cVar.f68691a;
                        if (map3 != null && !map3.isEmpty()) {
                            return map3;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = restaurantEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = restaurantEntity2.getWidgetId();
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                    case 1:
                        k kVar2 = cVar.f68702m;
                        in.swiggy.android.apputils.configurablerating.b bVar3 = cVar.f68701l;
                        Restaurant restaurant = cVar.C;
                        WidgetTheme widgetTheme2 = cVar.f68698i;
                        restaurant.getClass();
                        if (restaurant.t()) {
                            if (((widgetTheme2 == null || (defaultMode2 = widgetTheme2.getDefaultMode()) == null) ? null : defaultMode2.getThemeType()) != ThemeType.THEME_TYPE_DARK) {
                                pair = new Pair(TextColor.COLOR_SECONDARY_ONE_BLCK, IconColor.COLOR_SECONDARY_ONE_BLCK);
                            } else {
                                pair = new Pair(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                            }
                        } else {
                            pair = new Pair(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS);
                        }
                        TextColor textColor = (TextColor) pair.f87263a;
                        IconColor iconColor = (IconColor) pair.b;
                        RestaurantSla restaurantSla = restaurant.sla;
                        boolean z4 = (restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS;
                        textColor.getClass();
                        iconColor.getClass();
                        String str11 = restaurant.mId;
                        RequestContextMetadata contextMetadata2 = cVar.f68691a.getContextMetadata();
                        String requestId2 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
                        if (requestId2 == null) {
                            requestId2 = "";
                        }
                        String strO = l.o(str11, requestId2);
                        in.swiggy.android.widget.griddishfirst.view.di.a aVar8 = cVar.b;
                        in.swiggy.android.widget.griddishfirst.view.di.a aVar9 = cVar.f68692c;
                        String str12 = restaurant.mName;
                        str12.getClass();
                        String strL = restaurant.l();
                        if (strL == null) {
                            strL = "--";
                        }
                        String str13 = strL;
                        RatingAssetBracket ratingAssetBracketA = bVar3.a(restaurant.l());
                        String strO2 = restaurant.o();
                        String str14 = strO2 == null ? "" : strO2;
                        String strD = restaurant.d(1);
                        strD.getClass();
                        if (strD.length() <= 0) {
                            strD = null;
                        }
                        String strI = strD != null ? in.swiggy.android.dodineoutwidgets.di.a.i(strD) : null;
                        String str15 = restaurant.mImagePath;
                        str15.getClass();
                        in.swiggy.android.dls.imageloading.a aVar10 = new in.swiggy.android.dls.imageloading.a(j.b(cVar.u, false, Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_92dp)), Integer.valueOf(kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_112dp)), false, false, 505), in.swiggy.android.commonsui.utils.dls.i.b(cVar.t, BucketKey$BucketKeyValue.MODERATE_HIGH, null, 2));
                        if (restaurant.q()) {
                            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(restaurant);
                            String strK = (aggregatedDiscountInfoV3X == null || (header = aggregatedDiscountInfoV3X.getHeader()) == null) ? null : x0.k(header);
                            if (strK == null) {
                                strK = "";
                            }
                            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X2 = h0.x(restaurant);
                            String strK2 = (aggregatedDiscountInfoV3X2 == null || (subHeader = aggregatedDiscountInfoV3X2.getSubHeader()) == null) ? null : x0.k(subHeader);
                            OfferType offerTypeM = h0.M(restaurant, false, false);
                            boolean z5 = offerTypeM == OfferType.NEXT_ORDER_BENEFIT;
                            if (strK.length() != 0 || z5) {
                                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X3 = h0.x(restaurant);
                                if (aggregatedDiscountInfoV3X3 == null || (headerType = aggregatedDiscountInfoV3X3.getHeaderType()) == null) {
                                    headerType = HeaderTypeV2.HEADER_TYPE_V2_INVALID;
                                }
                                HeaderTypeV2 headerTypeV2 = HeaderTypeV2.HEADER_TYPE_V2_FINAL_PRICE;
                                String str16 = strK;
                                if (headerType != headerTypeV2) {
                                    strK = null;
                                }
                                if (headerType == headerTypeV2) {
                                    str10 = strK2 == null ? "" : strK2;
                                } else {
                                    str10 = str16;
                                }
                                String str17 = headerType == headerTypeV2 ? null : strK2;
                                in.swiggy.dls.componentkit.overlay.h hVar = new in.swiggy.dls.componentkit.overlay.h(Boolean.valueOf(restaurant.isPromoted), strK, true);
                                String strL2 = h0.L(restaurant, false, false, false);
                                OfferType offerType = OfferType.CRAZY_DEAL;
                                dVar = new in.swiggy.dls.componentkit.overlay.d(new in.swiggy.dls.componentkit.overlay.o(hVar, str10, str17, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(strL2, offerTypeM == offerType ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.CAPTION_NEUTRAL_BLACK, offerTypeM, offerTypeM == offerType ? in.swiggy.android.commonsui.ui.g.dimen_30dp : in.swiggy.android.commonsui.ui.g.dimen_24dp), null, 48));
                            }
                        }
                        in.swiggy.dls.componentkit.overlay.d dVar2 = dVar;
                        boolean z6 = restaurant.isPromoted;
                        boolean zI = cVar.i();
                        if (cVar.i()) {
                            SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
                            Integer badgeType = swiggyOneInfo != null ? swiggyOneInfo.getBadgeType() : null;
                            int badgeType2 = SwiggyOneBadgeType.ONE_LITE_BADGE.getBadgeType();
                            if (badgeType != null && badgeType.intValue() == badgeType2) {
                                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.one_lite_horizontal_logo);
                            } else {
                                numValueOf = (badgeType != null && badgeType.intValue() == SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType()) ? Integer.valueOf(in.swiggy.android.dls.i.swiggy_black_logo) : Integer.valueOf(in.swiggy.android.dls.i.one_banner_component_logo);
                            }
                            num = numValueOf;
                        } else {
                            num = null;
                        }
                        if (cVar.i()) {
                            SwiggyOneInfo swiggyOneInfo2 = restaurant.swiggyOneInfo;
                            if (swiggyOneInfo2 != null) {
                                Integer badgeType3 = swiggyOneInfo2.getBadgeType();
                                int badgeType4 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
                                if (badgeType3 != null && badgeType3.intValue() == badgeType4) {
                                    numValueOf2 = null;
                                }
                            }
                            numValueOf2 = Integer.valueOf(in.swiggy.android.dls.i.rounded_one_banner_20dp);
                        } else {
                            numValueOf2 = null;
                        }
                        return kotlinx.coroutines.flow.i.a(new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.c(strO, aVar8, aVar9, str12, str13, ratingAssetBracketA, str14, strI, str15, aVar10, dVar2, z6, zI, num, numValueOf2, !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) cVar.n).a()), kotlinx.coroutines.flow.i.d(cVar.F), ((widgetTheme2 == null || (defaultMode = widgetTheme2.getDefaultMode()) == null) ? null : defaultMode.getThemeType()) == ThemeType.THEME_TYPE_DARK ? ComposeItemTheme.Dark : ComposeItemTheme.Light, textColor, z4, iconColor));
                    default:
                        return kotlinx.coroutines.flow.i.d((c0) cVar.V.getF87262a());
                }
            }
        });
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.P;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean C0() {
        return ((Boolean) this.f68699j.invoke()).booleanValue();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.Q;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.K;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.L;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return false;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.O;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final void M2(in.swiggy.android.analytics.gtm.c cVar) {
        RequestContextMetadata contextMetadata = this.f68691a.getContextMetadata();
        HighPriorityMetaData highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null;
        this.E.getClass();
        this.q.b(v.n(cVar, highPriorityMetaData, this.C));
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.N;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.T;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.S;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return (p0) this.W.getF87262a();
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        in.swiggy.android.widget.commons.relevance.b bVar2;
        String scrollIdentifier;
        bVar.getClass();
        if (!bVar.equals(in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.a.f68736a)) {
            if (bVar.equals(in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.b.f68737a)) {
                h();
                return;
            }
            return;
        }
        Restaurant restaurant = this.C;
        String strA = restaurant.a();
        Lazy lazy = this.U;
        in.swiggy.android.listingkit.interfaces.c.d0(this, this.B, strA, (Map) lazy.getF87262a(), 4);
        Z0((Map) lazy.getF87262a());
        HashMap map = new HashMap();
        MenuScrollConfig menuScrollConfig = restaurant.menuScrollConfigItem;
        if (menuScrollConfig != null && !menuScrollConfig.getDisableScroll() && (scrollIdentifier = menuScrollConfig.getScrollIdentifier()) != null && scrollIdentifier.length() != 0) {
            String scrollIdentifier2 = menuScrollConfig.getScrollIdentifier();
            if (scrollIdentifier2 == null) {
                scrollIdentifier2 = "";
            }
            map.put("menu_scroll_identifier_id", scrollIdentifier2);
        }
        map.put(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, Boolean.valueOf(restaurant.isPromoted));
        RestaurantBundle.INSTANCE.getClass();
        map.put("restaurant_meta_data", RestaurantBundle.Companion.a(restaurant));
        Collection collection = restaurant.requestContexts;
        if (collection == null) {
            collection = EmptyList.f87280a;
        }
        map.put("restaurant_request_context", collection);
        boolean z = this.w;
        if (z) {
            String str = this.x;
            if (str == null) {
                str = "";
            }
            map.put("source-widget-id", str);
            map.put("sourceWidgetCached", Boolean.valueOf(this.y));
        }
        CTA cta = this.f68691a.getCta();
        b2 b2Var = this.s;
        if (cta == null || StringsKt.T(cta.getType())) {
            b2Var.f69854a.a(new h1("menu", restaurant.mId, map, null, null, this.z, null, null, 216));
        } else {
            String type = cta.getType();
            String link = cta.getLink();
            b2Var.f69854a.a(new h1(type, link != null ? link : "", map, null, null, this.z, null, null, 216));
        }
        if (!z || (bVar2 = this.v) == null) {
            return;
        }
        bVar2.a();
    }

    public final String g(boolean z) {
        RestaurantEntity restaurantEntity = this.f68691a;
        AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
        String context = analyticsData != null ? analyticsData.getContext() : null;
        String str = this.D;
        str.getClass();
        return in.swiggy.android.widget.grid.meals.view.di.a.M(restaurantEntity, context, str, z, this.f68693d, this.f68694e, new Pair(this.f68695f, this.I));
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.f68700k);
    }

    public final void h() {
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) this.o).T();
        i iVar = this.r;
        Restaurant restaurant = this.C;
        if (!zT) {
            String str = restaurant.mId;
            str.getClass();
            iVar.getClass();
            iVar.f77252l = str;
            this.s.f69854a.a(new h1("login", null, null, null, null, null, null, null, 254));
            return;
        }
        q0 q0Var = this.F;
        boolean z = !((Boolean) q0Var.getValue()).booleanValue();
        o(z);
        CollectionMetadata collectionMetadata = this.f68691a.getCollectionMetadata();
        String theme = collectionMetadata != null ? collectionMetadata.getTheme() : null;
        String strD = (theme == null || StringsKt.T(theme)) ? "" : w.D("t=", theme, "~");
        String str2 = this.f68694e;
        if (!StringsKt.T(str2)) {
            strD = w.m(strD, "collid=", str2);
        }
        LinkedHashMap linkedHashMapS = kotlin.collections.p0.s((Map) this.U.getF87262a());
        linkedHashMapS.put("Favorite", String.valueOf(((Boolean) q0Var.getValue()).booleanValue()));
        linkedHashMapS.put("collid", str2);
        this.q.d(this.q.s(this.I, "click-favorite-button-item", restaurant.mId, this.f68700k + 1, strD + "~Favorite=" + q0Var.getValue(), linkedHashMapS));
        in.swiggy.android.tejas.oldapi.network.requests.o oVar = new in.swiggy.android.tejas.oldapi.network.requests.o(z, restaurant.mId);
        iVar.getClass();
        iVar.f77248h.invoke(oVar);
    }

    public final boolean i() {
        SwiggyOneLogo logoCtx;
        SwiggyOneInfo swiggyOneInfo = this.C.swiggyOneInfo;
        String logo = (swiggyOneInfo == null || (logoCtx = swiggyOneInfo.getLogoCtx()) == null) ? null : logoCtx.getLogo();
        if (logo == null) {
            logo = "";
        }
        return logo.length() > 0 && this.f68697h;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        if (this.G) {
            return;
        }
        this.G = true;
        i iVar = this.r;
        io.reactivex.disposables.b bVarSubscribe = iVar.f77250j.subscribe(new in.swiggy.android.tejas.payment.manager.b(new b(this, 0), 7), new in.swiggy.android.perfkit.perfprofiling.network.a(28, new in.swiggy.android.viewmodels.g(2)));
        io.reactivex.internal.disposables.a aVar = this.p;
        aVar.b(bVarSubscribe);
        aVar.b(iVar.f77246f.subscribe(new in.swiggy.android.tejas.payment.manager.b(new b(this, 1), 8), new in.swiggy.android.perfkit.perfprofiling.network.a(27, new in.swiggy.android.viewmodels.g(3))));
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.I;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final boolean j1() {
        return ((Boolean) this.f68699j.invoke()).booleanValue();
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.q;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        String str = this.N;
        if (str != null) {
            if (StringsKt.T(str)) {
                str = null;
            }
            String str2 = str;
            if (str2 == null) {
                return;
            }
            String str3 = this.O;
            String str4 = str3 == null ? "-" : str3;
            boolean z = true;
            int i2 = this.f68700k + 1;
            String str5 = this.P;
            String str6 = str5 == null ? "-" : str5;
            Map map = this.A;
            if (map == null) {
                map = (Map) this.U.getF87262a();
            }
            LinkedHashMap linkedHashMapS = kotlin.collections.p0.s(map);
            Restaurant restaurant = this.C;
            coil3.svg.internal.a.g(restaurant, linkedHashMapS);
            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
            if (!h0.T(restaurant) && restaurant.pocketHeroMenuPopup == null) {
                z = false;
            }
            String strC = dVarA.c(o0.b(new Pair("PH", String.valueOf(z))));
            strC.getClass();
            linkedHashMapS.put("category", strC);
            in.swiggy.android.analytics.gtm.c cVarS = this.q.s(this.I, str2, str4, i2, str6, linkedHashMapS);
            this.q.a(cVarS);
            if (C0()) {
                cVarS.getClass();
                u(cVarS);
            }
        }
    }

    public final void o(boolean z) {
        q0 q0Var = this.F;
        if (((Boolean) q0Var.getValue()).booleanValue() == z) {
            return;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        q0Var.getClass();
        q0Var.l(null, boolValueOf);
        String strG = g(z);
        this.J = strG;
        this.M = strG;
        this.P = strG;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.M;
    }

    public final void p(in.swiggy.android.apputils.models.d dVar) {
        if (Intrinsics.e(dVar.f30364a, this.C.mId)) {
            boolean z = dVar.b;
            q0 q0Var = this.F;
            if (z != ((Boolean) q0Var.getValue()).booleanValue()) {
                o(!((Boolean) q0Var.getValue()).booleanValue());
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.R;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void u(in.swiggy.android.analytics.gtm.c cVar) {
        RequestContextMetadata contextMetadata = this.f68691a.getContextMetadata();
        HighPriorityMetaData highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null;
        this.E.getClass();
        in.swiggy.android.analytics.gtm.c cVarN = v.n(cVar, highPriorityMetaData, this.C);
        if (!this.H) {
            this.q.r(cVarN);
        }
        this.H = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
    }
}
