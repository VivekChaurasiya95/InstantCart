package in.swiggy.android.widget.grid.restaurant.collection.item.compose;

import android.text.SpannableString;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.gms.measurement.internal.v;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.IconAlignment;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.t;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.u;
import in.swiggy.android.listingkit.interfaces.r;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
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
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.h1;
import in.swiggy.android.widget.compose.kit.l2;
import in.swiggy.android.widget.compose.kit.w1;
import in.swiggy.android.widget.grid.dish.first.compose.b0;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.d0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.e0;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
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
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends in.swiggy.android.widget.compose.kit.o implements r, in.swiggy.android.listingkit.interfaces.c {
    public final in.swiggy.android.analytics.attribution.b A;
    public final Lazy A0;
    public final FavouriteItemStyle B;
    public final in.swiggy.android.commons.utils.contextservice.c C;
    public final boolean D;
    public final Restaurant E;
    public final String F;
    public final v G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final Lazy K;
    public final String L;
    public final String M;
    public final String N;
    public final String O;
    public String P;
    public final String Q;
    public final String R;
    public String S;
    public final String T;
    public final String U;
    public final Integer V;
    public final String W;
    public boolean X;
    public final Lazy Y;
    public final Lazy Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RestaurantEntity f72893a;
    public final in.swiggy.android.widget.griddishfirst.view.di.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f72894c;
    public final Lazy c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WidgetTheme f72895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WidgetType f72896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f72897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f72898g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f72899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s f72900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f72901j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.apputils.configurablerating.b f72902k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f72903l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f72904m;
    public final in.swiggy.android.repositories.interfaces.a n;
    public final io.reactivex.internal.disposables.a o;
    public final in.swiggy.android.analytics.interfaces.a p;
    public final String p0;
    public final in.swiggy.android.widget.restaurant.commons.services.i q;
    public final b2 r;
    public final in.swiggy.android.commonsui.utils.dls.i s;
    public final in.swiggy.android.commonsui.utils.dls.j t;
    public final in.swiggy.android.widget.commons.relevance.b u;
    public final boolean v;
    public final String w;
    public final String x;
    public final boolean y;
    public final w1 z;

    public k(RestaurantEntity restaurantEntity, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, WidgetTheme widgetTheme, String str, WidgetType widgetType, String str2, String str3, Map map, s sVar, int i2, in.swiggy.android.apputils.configurablerating.b bVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.a aVar3, in.swiggy.android.repositories.interfaces.a aVar4, io.reactivex.internal.disposables.a aVar5, in.swiggy.android.analytics.interfaces.a aVar6, in.swiggy.android.widget.restaurant.commons.services.i iVar, b2 b2Var, in.swiggy.android.commonsui.utils.dls.i iVar2, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.widget.commons.relevance.b bVar2, boolean z, String str4, String str5, boolean z2, w1 w1Var, in.swiggy.android.analytics.attribution.b bVar3, FavouriteItemStyle favouriteItemStyle, in.swiggy.android.commons.utils.contextservice.c cVar, boolean z3) {
        String clickObjectName;
        String str6;
        String impressionObjectName;
        String header;
        restaurantEntity.getClass();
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
        this.f72893a = restaurantEntity;
        this.b = aVar;
        this.f72894c = aVar2;
        this.f72895d = widgetTheme;
        this.f72896e = widgetType;
        this.f72897f = str2;
        this.f72898g = str3;
        this.f72899h = map;
        this.f72900i = sVar;
        this.f72901j = i2;
        this.f72902k = bVar;
        this.f72903l = kVar;
        this.f72904m = aVar3;
        this.n = aVar4;
        this.o = aVar5;
        this.p = aVar6;
        this.q = iVar;
        this.r = b2Var;
        this.s = iVar2;
        this.t = jVar;
        this.u = bVar2;
        this.v = z;
        this.w = str4;
        this.x = str5;
        this.y = z2;
        this.z = w1Var;
        this.A = bVar3;
        this.B = favouriteItemStyle;
        this.C = cVar;
        this.D = z3;
        Restaurant data = restaurantEntity.getData();
        this.E = data;
        String str7 = "";
        String str8 = (z3 || restaurantEntity.getAnalyticsData() == null) ? data.adTrackingID : "";
        this.F = str8;
        this.G = new v(28);
        this.H = data.isFavourite;
        final int i3 = 3;
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.grid.restaurant.collection.item.compose.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String discountTag;
                int i4 = i3;
                k kVar2 = this.b;
                switch (i4) {
                    case 0:
                        return kotlinx.coroutines.flow.i.a(kVar2.i());
                    case 1:
                        return kotlinx.coroutines.flow.i.d((c0) kVar2.Z.getF87262a());
                    case 2:
                        Restaurant restaurant = kVar2.E;
                        String strO = kVar2.p0;
                        OfferType offerTypeM = h0.M(restaurant, true, true);
                        boolean z4 = j.f72892d[offerTypeM.ordinal()] == 1;
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(restaurant);
                        String header2 = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getHeader() : null;
                        if ((header2 == null || StringsKt.T(header2)) && !z4) {
                            return null;
                        }
                        Boolean boolValueOf = Boolean.valueOf(restaurant.isPromoted);
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X2 = h0.x(restaurant);
                        HeaderTypeV2 headerType = aggregatedDiscountInfoV3X2 != null ? aggregatedDiscountInfoV3X2.getHeaderType() : null;
                        if ((headerType == null ? -1 : j.f72891c[headerType.ordinal()]) == 1) {
                            discountTag = strO;
                        } else {
                            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X3 = h0.x(restaurant);
                            discountTag = aggregatedDiscountInfoV3X3 != null ? aggregatedDiscountInfoV3X3.getDiscountTag() : null;
                        }
                        in.swiggy.dls.componentkit.overlay.h hVar = new in.swiggy.dls.componentkit.overlay.h(boolValueOf, discountTag, false);
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X4 = h0.x(restaurant);
                        HeaderTypeV2 headerType2 = aggregatedDiscountInfoV3X4 != null ? aggregatedDiscountInfoV3X4.getHeaderType() : null;
                        if ((headerType2 == null ? -1 : j.f72891c[headerType2.ordinal()]) == 1) {
                            strO = kVar2.o();
                        }
                        String str9 = strO;
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X5 = h0.x(restaurant);
                        HeaderTypeV2 headerType3 = aggregatedDiscountInfoV3X5 != null ? aggregatedDiscountInfoV3X5.getHeaderType() : null;
                        String strO2 = (headerType3 != null ? j.f72891c[headerType3.ordinal()] : -1) != 1 ? kVar2.o() : null;
                        String strL = h0.L(restaurant, true, true, true);
                        OfferType offerType = OfferType.CRAZY_DEAL;
                        return new in.swiggy.dls.componentkit.overlay.d(new in.swiggy.dls.componentkit.overlay.o(hVar, str9, strO2, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(strL, offerTypeM == offerType ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.CAPTION_NEUTRAL_BLACK, offerTypeM, offerTypeM == offerType ? in.swiggy.android.commonsui.ui.g.dimen_30dp : in.swiggy.android.commonsui.ui.g.dimen_24dp), null, 48));
                    case 3:
                        Restaurant restaurant2 = kVar2.E;
                        String strC = restaurant2.c();
                        strC.getClass();
                        if (strC.length() > 0) {
                            return new SpannableString(restaurant2.c());
                        }
                        return null;
                    default:
                        Map map2 = kVar2.f72899h;
                        RestaurantEntity restaurantEntity2 = kVar2.f72893a;
                        if (map2 != null && !map2.isEmpty()) {
                            return map2;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = restaurantEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = restaurantEntity2.getWidgetId();
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
        String screenName = (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) ? str : screenName;
        this.L = screenName;
        String strH = h(data.isFavourite);
        this.M = strH;
        str8.getClass();
        AnalyticsData analyticsData2 = restaurantEntity.getAnalyticsData();
        final int i4 = 2;
        final int i5 = 1;
        if (analyticsData2 == null || (clickObjectName = analyticsData2.getClickObjectName()) == null) {
            int i6 = widgetType == null ? -1 : l.f72905a[widgetType.ordinal()];
            clickObjectName = i6 != 1 ? i6 != 2 ? i6 != 3 ? "click-favorite-restaurant-item" : str.equals("collection") ? "click-restaurant" : "click-delivering-now" : "click-brand-carousel-item" : "click-similar-restaurant-item";
        }
        this.N = in.swiggy.android.feature.fingerprint.e.y(str8, clickObjectName);
        this.O = data.mId;
        this.P = strH;
        AnalyticsData analyticsData3 = restaurantEntity.getAnalyticsData();
        if (analyticsData3 == null || (impressionObjectName = analyticsData3.getImpressionObjectName()) == null) {
            String str9 = data.adTrackingID;
            str9.getClass();
            int i7 = widgetType == null ? -1 : l.f72905a[widgetType.ordinal()];
            if (i7 == 1) {
                str6 = "impression-similar-restaurant-item";
            } else if (i7 == 2) {
                str6 = "impression-brand-carousel-item";
            } else if (i7 != 3) {
                str6 = "impression-favorite-restaurant-item";
            } else if (!str.equals("collection")) {
                str6 = "impression-delivering-now";
            } else if (StringsKt.T(str9)) {
                impressionObjectName = "";
            } else {
                str6 = "impression-restaurant";
            }
            impressionObjectName = str6;
        }
        this.Q = in.swiggy.android.feature.fingerprint.e.y(str8, impressionObjectName);
        this.R = data.mId;
        this.S = strH;
        int i8 = widgetType != null ? l.f72905a[widgetType.ordinal()] : -1;
        final int i9 = 0;
        final int i10 = 4;
        this.T = i8 != 1 ? i8 != 3 ? (i8 == 4 || i8 == 5) ? "byo_widget" : "favorites_carousel" : "delivering_now" : (x.x(screenName, "landing-page-", false) || screenName.equals("ux4-home-page") || screenName.equals("new-fusion-landing") || screenName.equals("ux4-home-page") || screenName.equals("food-page")) ? "similar_rest_widget" : str5;
        this.U = data.mId;
        this.V = Integer.valueOf(i2);
        this.W = "restaurant";
        this.Y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.grid.restaurant.collection.item.compose.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String discountTag;
                int i11 = i10;
                k kVar2 = this.b;
                switch (i11) {
                    case 0:
                        return kotlinx.coroutines.flow.i.a(kVar2.i());
                    case 1:
                        return kotlinx.coroutines.flow.i.d((c0) kVar2.Z.getF87262a());
                    case 2:
                        Restaurant restaurant = kVar2.E;
                        String strO = kVar2.p0;
                        OfferType offerTypeM = h0.M(restaurant, true, true);
                        boolean z4 = j.f72892d[offerTypeM.ordinal()] == 1;
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(restaurant);
                        String header2 = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getHeader() : null;
                        if ((header2 == null || StringsKt.T(header2)) && !z4) {
                            return null;
                        }
                        Boolean boolValueOf = Boolean.valueOf(restaurant.isPromoted);
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X2 = h0.x(restaurant);
                        HeaderTypeV2 headerType = aggregatedDiscountInfoV3X2 != null ? aggregatedDiscountInfoV3X2.getHeaderType() : null;
                        if ((headerType == null ? -1 : j.f72891c[headerType.ordinal()]) == 1) {
                            discountTag = strO;
                        } else {
                            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X3 = h0.x(restaurant);
                            discountTag = aggregatedDiscountInfoV3X3 != null ? aggregatedDiscountInfoV3X3.getDiscountTag() : null;
                        }
                        in.swiggy.dls.componentkit.overlay.h hVar = new in.swiggy.dls.componentkit.overlay.h(boolValueOf, discountTag, false);
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X4 = h0.x(restaurant);
                        HeaderTypeV2 headerType2 = aggregatedDiscountInfoV3X4 != null ? aggregatedDiscountInfoV3X4.getHeaderType() : null;
                        if ((headerType2 == null ? -1 : j.f72891c[headerType2.ordinal()]) == 1) {
                            strO = kVar2.o();
                        }
                        String str10 = strO;
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X5 = h0.x(restaurant);
                        HeaderTypeV2 headerType3 = aggregatedDiscountInfoV3X5 != null ? aggregatedDiscountInfoV3X5.getHeaderType() : null;
                        String strO2 = (headerType3 != null ? j.f72891c[headerType3.ordinal()] : -1) != 1 ? kVar2.o() : null;
                        String strL = h0.L(restaurant, true, true, true);
                        OfferType offerType = OfferType.CRAZY_DEAL;
                        return new in.swiggy.dls.componentkit.overlay.d(new in.swiggy.dls.componentkit.overlay.o(hVar, str10, strO2, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(strL, offerTypeM == offerType ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.CAPTION_NEUTRAL_BLACK, offerTypeM, offerTypeM == offerType ? in.swiggy.android.commonsui.ui.g.dimen_30dp : in.swiggy.android.commonsui.ui.g.dimen_24dp), null, 48));
                    case 3:
                        Restaurant restaurant2 = kVar2.E;
                        String strC = restaurant2.c();
                        strC.getClass();
                        if (strC.length() > 0) {
                            return new SpannableString(restaurant2.c());
                        }
                        return null;
                    default:
                        Map map2 = kVar2.f72899h;
                        RestaurantEntity restaurantEntity2 = kVar2.f72893a;
                        if (map2 != null && !map2.isEmpty()) {
                            return map2;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = restaurantEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = restaurantEntity2.getWidgetId();
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        this.Z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.grid.restaurant.collection.item.compose.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String discountTag;
                int i11 = i9;
                k kVar2 = this.b;
                switch (i11) {
                    case 0:
                        return kotlinx.coroutines.flow.i.a(kVar2.i());
                    case 1:
                        return kotlinx.coroutines.flow.i.d((c0) kVar2.Z.getF87262a());
                    case 2:
                        Restaurant restaurant = kVar2.E;
                        String strO = kVar2.p0;
                        OfferType offerTypeM = h0.M(restaurant, true, true);
                        boolean z4 = j.f72892d[offerTypeM.ordinal()] == 1;
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(restaurant);
                        String header2 = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getHeader() : null;
                        if ((header2 == null || StringsKt.T(header2)) && !z4) {
                            return null;
                        }
                        Boolean boolValueOf = Boolean.valueOf(restaurant.isPromoted);
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X2 = h0.x(restaurant);
                        HeaderTypeV2 headerType = aggregatedDiscountInfoV3X2 != null ? aggregatedDiscountInfoV3X2.getHeaderType() : null;
                        if ((headerType == null ? -1 : j.f72891c[headerType.ordinal()]) == 1) {
                            discountTag = strO;
                        } else {
                            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X3 = h0.x(restaurant);
                            discountTag = aggregatedDiscountInfoV3X3 != null ? aggregatedDiscountInfoV3X3.getDiscountTag() : null;
                        }
                        in.swiggy.dls.componentkit.overlay.h hVar = new in.swiggy.dls.componentkit.overlay.h(boolValueOf, discountTag, false);
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X4 = h0.x(restaurant);
                        HeaderTypeV2 headerType2 = aggregatedDiscountInfoV3X4 != null ? aggregatedDiscountInfoV3X4.getHeaderType() : null;
                        if ((headerType2 == null ? -1 : j.f72891c[headerType2.ordinal()]) == 1) {
                            strO = kVar2.o();
                        }
                        String str10 = strO;
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X5 = h0.x(restaurant);
                        HeaderTypeV2 headerType3 = aggregatedDiscountInfoV3X5 != null ? aggregatedDiscountInfoV3X5.getHeaderType() : null;
                        String strO2 = (headerType3 != null ? j.f72891c[headerType3.ordinal()] : -1) != 1 ? kVar2.o() : null;
                        String strL = h0.L(restaurant, true, true, true);
                        OfferType offerType = OfferType.CRAZY_DEAL;
                        return new in.swiggy.dls.componentkit.overlay.d(new in.swiggy.dls.componentkit.overlay.o(hVar, str10, strO2, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(strL, offerTypeM == offerType ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.CAPTION_NEUTRAL_BLACK, offerTypeM, offerTypeM == offerType ? in.swiggy.android.commonsui.ui.g.dimen_30dp : in.swiggy.android.commonsui.ui.g.dimen_24dp), null, 48));
                    case 3:
                        Restaurant restaurant2 = kVar2.E;
                        String strC = restaurant2.c();
                        strC.getClass();
                        if (strC.length() > 0) {
                            return new SpannableString(restaurant2.c());
                        }
                        return null;
                    default:
                        Map map2 = kVar2.f72899h;
                        RestaurantEntity restaurantEntity2 = kVar2.f72893a;
                        if (map2 != null && !map2.isEmpty()) {
                            return map2;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = restaurantEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = restaurantEntity2.getWidgetId();
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        this.c0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.grid.restaurant.collection.item.compose.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String discountTag;
                int i11 = i5;
                k kVar2 = this.b;
                switch (i11) {
                    case 0:
                        return kotlinx.coroutines.flow.i.a(kVar2.i());
                    case 1:
                        return kotlinx.coroutines.flow.i.d((c0) kVar2.Z.getF87262a());
                    case 2:
                        Restaurant restaurant = kVar2.E;
                        String strO = kVar2.p0;
                        OfferType offerTypeM = h0.M(restaurant, true, true);
                        boolean z4 = j.f72892d[offerTypeM.ordinal()] == 1;
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(restaurant);
                        String header2 = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getHeader() : null;
                        if ((header2 == null || StringsKt.T(header2)) && !z4) {
                            return null;
                        }
                        Boolean boolValueOf = Boolean.valueOf(restaurant.isPromoted);
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X2 = h0.x(restaurant);
                        HeaderTypeV2 headerType = aggregatedDiscountInfoV3X2 != null ? aggregatedDiscountInfoV3X2.getHeaderType() : null;
                        if ((headerType == null ? -1 : j.f72891c[headerType.ordinal()]) == 1) {
                            discountTag = strO;
                        } else {
                            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X3 = h0.x(restaurant);
                            discountTag = aggregatedDiscountInfoV3X3 != null ? aggregatedDiscountInfoV3X3.getDiscountTag() : null;
                        }
                        in.swiggy.dls.componentkit.overlay.h hVar = new in.swiggy.dls.componentkit.overlay.h(boolValueOf, discountTag, false);
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X4 = h0.x(restaurant);
                        HeaderTypeV2 headerType2 = aggregatedDiscountInfoV3X4 != null ? aggregatedDiscountInfoV3X4.getHeaderType() : null;
                        if ((headerType2 == null ? -1 : j.f72891c[headerType2.ordinal()]) == 1) {
                            strO = kVar2.o();
                        }
                        String str10 = strO;
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X5 = h0.x(restaurant);
                        HeaderTypeV2 headerType3 = aggregatedDiscountInfoV3X5 != null ? aggregatedDiscountInfoV3X5.getHeaderType() : null;
                        String strO2 = (headerType3 != null ? j.f72891c[headerType3.ordinal()] : -1) != 1 ? kVar2.o() : null;
                        String strL = h0.L(restaurant, true, true, true);
                        OfferType offerType = OfferType.CRAZY_DEAL;
                        return new in.swiggy.dls.componentkit.overlay.d(new in.swiggy.dls.componentkit.overlay.o(hVar, str10, strO2, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(strL, offerTypeM == offerType ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.CAPTION_NEUTRAL_BLACK, offerTypeM, offerTypeM == offerType ? in.swiggy.android.commonsui.ui.g.dimen_30dp : in.swiggy.android.commonsui.ui.g.dimen_24dp), null, 48));
                    case 3:
                        Restaurant restaurant2 = kVar2.E;
                        String strC = restaurant2.c();
                        strC.getClass();
                        if (strC.length() > 0) {
                            return new SpannableString(restaurant2.c());
                        }
                        return null;
                    default:
                        Map map2 = kVar2.f72899h;
                        RestaurantEntity restaurantEntity2 = kVar2.f72893a;
                        if (map2 != null && !map2.isEmpty()) {
                            return map2;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = restaurantEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = restaurantEntity2.getWidgetId();
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(data);
        if (aggregatedDiscountInfoV3X != null && (header = aggregatedDiscountInfoV3X.getHeader()) != null) {
            str7 = header;
        }
        this.p0 = str7;
        this.A0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.grid.restaurant.collection.item.compose.i
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String discountTag;
                int i11 = i4;
                k kVar2 = this.b;
                switch (i11) {
                    case 0:
                        return kotlinx.coroutines.flow.i.a(kVar2.i());
                    case 1:
                        return kotlinx.coroutines.flow.i.d((c0) kVar2.Z.getF87262a());
                    case 2:
                        Restaurant restaurant = kVar2.E;
                        String strO = kVar2.p0;
                        OfferType offerTypeM = h0.M(restaurant, true, true);
                        boolean z4 = j.f72892d[offerTypeM.ordinal()] == 1;
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X2 = h0.x(restaurant);
                        String header2 = aggregatedDiscountInfoV3X2 != null ? aggregatedDiscountInfoV3X2.getHeader() : null;
                        if ((header2 == null || StringsKt.T(header2)) && !z4) {
                            return null;
                        }
                        Boolean boolValueOf = Boolean.valueOf(restaurant.isPromoted);
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X3 = h0.x(restaurant);
                        HeaderTypeV2 headerType = aggregatedDiscountInfoV3X3 != null ? aggregatedDiscountInfoV3X3.getHeaderType() : null;
                        if ((headerType == null ? -1 : j.f72891c[headerType.ordinal()]) == 1) {
                            discountTag = strO;
                        } else {
                            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X4 = h0.x(restaurant);
                            discountTag = aggregatedDiscountInfoV3X4 != null ? aggregatedDiscountInfoV3X4.getDiscountTag() : null;
                        }
                        in.swiggy.dls.componentkit.overlay.h hVar = new in.swiggy.dls.componentkit.overlay.h(boolValueOf, discountTag, false);
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X5 = h0.x(restaurant);
                        HeaderTypeV2 headerType2 = aggregatedDiscountInfoV3X5 != null ? aggregatedDiscountInfoV3X5.getHeaderType() : null;
                        if ((headerType2 == null ? -1 : j.f72891c[headerType2.ordinal()]) == 1) {
                            strO = kVar2.o();
                        }
                        String str10 = strO;
                        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X6 = h0.x(restaurant);
                        HeaderTypeV2 headerType3 = aggregatedDiscountInfoV3X6 != null ? aggregatedDiscountInfoV3X6.getHeaderType() : null;
                        String strO2 = (headerType3 != null ? j.f72891c[headerType3.ordinal()] : -1) != 1 ? kVar2.o() : null;
                        String strL = h0.L(restaurant, true, true, true);
                        OfferType offerType = OfferType.CRAZY_DEAL;
                        return new in.swiggy.dls.componentkit.overlay.d(new in.swiggy.dls.componentkit.overlay.o(hVar, str10, strO2, new in.swiggy.dls.componentkit.nuggets.imagechicletcard.g(strL, offerTypeM == offerType ? TextStyleV2.BODY2_NEUTRAL_BOLD : TextStyleV2.CAPTION_NEUTRAL_BLACK, offerTypeM, offerTypeM == offerType ? in.swiggy.android.commonsui.ui.g.dimen_30dp : in.swiggy.android.commonsui.ui.g.dimen_24dp), null, 48));
                    case 3:
                        Restaurant restaurant2 = kVar2.E;
                        String strC = restaurant2.c();
                        strC.getClass();
                        if (strC.length() > 0) {
                            return new SpannableString(restaurant2.c());
                        }
                        return null;
                    default:
                        Map map2 = kVar2.f72899h;
                        RestaurantEntity restaurantEntity2 = kVar2.f72893a;
                        if (map2 != null && !map2.isEmpty()) {
                            return map2;
                        }
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        RequestContextMetadata contextMetadata = restaurantEntity2.getContextMetadata();
                        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
                        String widgetId = restaurantEntity2.getWidgetId();
                        aVar7.getClass();
                        return in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
                }
            }
        });
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.S;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean C0() {
        return ((Boolean) this.f72900i.invoke()).booleanValue();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.T;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String G0() {
        return this.N;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String H0() {
        return this.O;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean K() {
        return this.v && this.X;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.R;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final void M2(in.swiggy.android.analytics.gtm.c cVar) {
        RequestContextMetadata contextMetadata = this.f72893a.getContextMetadata();
        HighPriorityMetaData highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null;
        this.G.getClass();
        this.p.b(v.n(cVar, highPriorityMetaData, this.E));
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.Q;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.W;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.V;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return (p0) this.c0.getF87262a();
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        in.swiggy.android.widget.commons.relevance.b bVar2;
        String scrollIdentifier;
        bVar.getClass();
        if (!bVar.equals(g.f72887a)) {
            if (bVar.equals(m.f72906a)) {
                p();
                return;
            }
            return;
        }
        Lazy lazy = this.Y;
        Restaurant restaurant = this.E;
        in.swiggy.android.analytics.attribution.b bVar3 = this.A;
        if (bVar3 != null) {
            this.p.k(bVar3);
        } else {
            p3(this.M, restaurant.a(), this.w, (Map) lazy.getF87262a());
        }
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
        String str = this.x;
        String str2 = (str == null || StringsKt.T(str) || str.equals("null")) ? null : str;
        boolean z = this.y;
        if (str2 != null) {
            map.put("source-widget-id", str2);
            map.put("sourceWidgetCached", Boolean.valueOf(z));
        }
        boolean z2 = this.v;
        if (z2) {
            if (str == null) {
                str = "";
            }
            map.put("source-widget-id", str);
            map.put("sourceWidgetCached", Boolean.valueOf(z));
        }
        CTA cta = this.f72893a.getCta();
        b2 b2Var = this.r;
        if (cta == null || StringsKt.T(cta.getType())) {
            b2Var.f69854a.a(new h1("menu", restaurant.mId, map, null, null, this.z, null, null, 216));
        } else {
            String type = cta.getType();
            String link = cta.getLink();
            b2Var.f69854a.a(new h1(type, link == null ? "" : link, map, null, null, this.z, null, null, 216));
        }
        if (!z2 || (bVar2 = this.u) == null) {
            return;
        }
        bVar2.a();
    }

    public final int g(Dimension dimension, Integer num) {
        in.swiggy.android.commons.utils.j jVar;
        in.swiggy.android.commons.utils.j jVar2;
        if (dimension == null) {
            return 512;
        }
        int i2 = j.b[dimension.getType().ordinal()];
        in.swiggy.android.commons.utils.contextservice.c cVar = this.C;
        if (i2 == 1) {
            return cVar != null ? com.google.android.play.core.appupdate.b.Q(dimension.getValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a) : (int) dimension.getValue();
        }
        if (i2 != 2) {
            return 512;
        }
        int i3 = j.f72890a[dimension.getReference().ordinal()];
        int iC = 0;
        if (i3 == 1 || i3 == 2) {
            if (cVar != null && (jVar = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b) != null) {
                iC = jVar.c();
            }
            return (int) (dimension.getValue() * iC);
        }
        if (i3 != 3 && i3 != 4) {
            if (cVar != null && (jVar2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b) != null) {
                iC = jVar2.d();
            }
            return (int) (dimension.getValue() * iC);
        }
        if (num != null) {
            if (num.intValue() <= 0) {
                num = null;
            }
            if (num != null) {
                return (int) (dimension.getValue() * num.intValue());
            }
        }
        return 512;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.f72901j);
    }

    public final String h(boolean z) {
        RestaurantEntity restaurantEntity = this.f72893a;
        AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
        String context = analyticsData != null ? analyticsData.getContext() : null;
        String str = this.F;
        str.getClass();
        String strM = in.swiggy.android.widget.grid.meals.view.di.a.M(restaurantEntity, context, str, z, this.f72896e, this.f72897f, new Pair(this.f72898g, this.L));
        if (this.D) {
            AnalyticsData analyticsData2 = restaurantEntity.getAnalyticsData();
            String context2 = analyticsData2 != null ? analyticsData2.getContext() : null;
            if (context2 != null && !StringsKt.T(context2)) {
                str.getClass();
                return in.swiggy.android.feature.fingerprint.e.z(str, strM);
            }
        }
        return strM;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0082  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d3  */
    public final c2 i() {
        boolean z;
        IconColor iconColor;
        TextColor textColor;
        String string;
        String strA;
        ThemeInfo defaultMode;
        ThemeInfo defaultMode2;
        Dimension height;
        Dimension width;
        RestaurantEntity restaurantEntity = this.f72893a;
        Restaurant data = restaurantEntity.getData();
        String strO = data.o();
        if (strO == null) {
            strO = "";
        }
        boolean z2 = this.f72896e == WidgetType.WIDGET_TYPE_POPULAR_BRAND_BANNER_COLLECTION && !this.v;
        in.swiggy.android.widget.griddishfirst.view.di.a aVarN0 = l2.b;
        FavouriteItemStyle favouriteItemStyle = this.B;
        in.swiggy.android.widget.griddishfirst.view.di.a aVarN1 = (favouriteItemStyle == null || (width = favouriteItemStyle.getWidth()) == null) ? aVarN0 : in.swiggy.android.orderdetails.utils.b.n0(width);
        if (favouriteItemStyle != null && (height = favouriteItemStyle.getHeight()) != null) {
            aVarN0 = in.swiggy.android.orderdetails.utils.b.n0(height);
        }
        in.swiggy.android.widget.griddishfirst.view.di.a aVar = aVarN0;
        boolean zA = data.sla.a();
        in.swiggy.android.mvvm.services.k kVar = this.f72903l;
        u tVar = (!zA || StringsKt.T(strO)) ? new t(strO) : new in.swiggy.android.dls.s(strO, kVar.f(in.swiggy.android.dls.i.dls_ic_bolt_12dp), IconAlignment.End);
        SwiggyOneInfo swiggyOneInfo = data.swiggyOneInfo;
        if (swiggyOneInfo != null) {
            Integer badgeType = swiggyOneInfo.getBadgeType();
            int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
            if (badgeType != null && badgeType.intValue() == badgeType2) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        RestaurantSla restaurantSla = data.sla;
        boolean z3 = (restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS;
        Icon icon = (z3 && data.q()) ? Icon.ONE_BLCK_EXPRESS_14_DP : null;
        WidgetTheme widgetTheme = this.f72895d;
        if (z) {
            if (((widgetTheme == null || (defaultMode2 = widgetTheme.getDefaultMode()) == null) ? null : defaultMode2.getThemeType()) != ThemeType.THEME_TYPE_DARK) {
                iconColor = IconColor.COLOR_SECONDARY_ONE_BLCK;
            } else {
                iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            }
        } else {
            iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        if (z && z3) {
            if (((widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null) ? null : defaultMode.getThemeType()) != ThemeType.THEME_TYPE_DARK) {
                textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
            } else {
                textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            }
        } else {
            textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        d0 d0Var = new d0(icon, iconColor, textColor);
        if (z2) {
            int iG = g(favouriteItemStyle != null ? favouriteItemStyle.getWidth() : null, null);
            int iG2 = g(favouriteItemStyle != null ? favouriteItemStyle.getHeight() : null, Integer.valueOf(iG));
            String str = restaurantEntity.getData().mId;
            RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
            String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
            String strO2 = androidx.camera.camera2.internal.l.o(str, requestId != null ? requestId : "");
            String str2 = data.mName;
            str2.getClass();
            String str3 = data.mImagePath;
            str3.getClass();
            String str4 = data.mImagePath;
            in.swiggy.android.commons.utils.contextservice.c cVar = this.C;
            if (cVar != null) {
                strA = in.swiggy.android.commons.utils.contextservice.c.l(cVar, iG2, iG, str4, null, 56);
                iG2 = iG2;
                iG = iG;
            } else {
                str4.getClass();
                strA = in.swiggy.android.widget.compose.kit.r.a(iG, iG2, 248, null, str4, false, false, false, false);
            }
            return new b(strO2, str2, str3, strA, iG, iG2, aVarN1, aVar);
        }
        String str5 = restaurantEntity.getData().mId;
        RequestContextMetadata contextMetadata2 = restaurantEntity.getContextMetadata();
        String requestId2 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
        String strO3 = androidx.camera.camera2.internal.l.o(str5, requestId2 != null ? requestId2 : "");
        String str6 = data.mName;
        str6.getClass();
        SpannableString spannableString = (SpannableString) this.K.getF87262a();
        String str7 = (spannableString == null || (string = spannableString.toString()) == null) ? null : string;
        Restaurant restaurant = this.E;
        String strL = restaurant.l();
        if (strL == null) {
            strL = "--";
        }
        TextColor textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        RatingAssetBracket ratingAssetBracketA = this.f72902k.a(restaurant.l());
        restaurant.l();
        e0 e0Var = new e0(strL, textColor2, ratingAssetBracketA, RatingAssetBracket.EXPERIMENT_OFF, ConfigurableRatingType.FILLED, "");
        String str8 = data.mImagePath;
        str8.getClass();
        return new d(strO3, new f(str6, str7, e0Var, tVar, d0Var, str8, new e(h0.O(restaurant.swiggyOneInfo, kVar), (in.swiggy.dls.componentkit.overlay.d) this.A0.getF87262a(), Boolean.valueOf(restaurant.isPromoted)), new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.t, false, Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_76dp)), Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_88dp)), false, false, 505), in.swiggy.android.commonsui.utils.dls.i.b(this.s, BucketKey$BucketKeyValue.MODERATE_HIGH, null, 2)), !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.f72904m).a()), this.H), this.b, this.f72894c);
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void init() {
        if (this.I) {
            return;
        }
        this.I = true;
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.q;
        io.reactivex.disposables.b bVarSubscribe = iVar.f77250j.subscribe(new in.swiggy.android.tejas.payment.manager.b(new h(this, 0), 12), new in.swiggy.android.widget.dish.compose.factory.d(3, new b0(5)));
        io.reactivex.internal.disposables.a aVar = this.o;
        aVar.b(bVarSubscribe);
        aVar.b(iVar.f77246f.subscribe(new in.swiggy.android.tejas.payment.manager.b(new h(this, 1), 13), new in.swiggy.android.widget.dish.compose.factory.d(4, new b0(6))));
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.L;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void j0() {
        this.X = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final boolean j1() {
        return ((Boolean) this.f72900i.invoke()).booleanValue();
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.p;
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        LinkedHashMap linkedHashMapS = kotlin.collections.p0.s((Map) this.Y.getF87262a());
        Restaurant restaurant = this.E;
        coil3.svg.internal.a.g(restaurant, linkedHashMapS);
        String strC = in.swiggy.android.tejas.commons.utils.a.a().c(o0.b(new Pair("PH", String.valueOf(h0.T(restaurant) || restaurant.pocketHeroMenuPopup != null))));
        strC.getClass();
        linkedHashMapS.put("category", strC);
        m(linkedHashMapS);
    }

    public final String o() {
        StringBuilder sb = new StringBuilder();
        Restaurant restaurant = this.E;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(restaurant);
        String subHeader = aggregatedDiscountInfoV3X != null ? aggregatedDiscountInfoV3X.getSubHeader() : null;
        if (subHeader != null && subHeader.length() != 0) {
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X2 = h0.x(restaurant);
            sb.append(aggregatedDiscountInfoV3X2 != null ? aggregatedDiscountInfoV3X2.getSubHeader() : null);
            AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X3 = h0.x(restaurant);
            String secondaryDiscountCallout = aggregatedDiscountInfoV3X3 != null ? aggregatedDiscountInfoV3X3.getSecondaryDiscountCallout() : null;
            if (secondaryDiscountCallout != null && secondaryDiscountCallout.length() != 0) {
                AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X4 = h0.x(restaurant);
                sb.append("\n" + (aggregatedDiscountInfoV3X4 != null ? aggregatedDiscountInfoV3X4.getSecondaryDiscountCallout() : null));
            }
        }
        return sb.toString();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.P;
    }

    public final void p() {
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) this.n).T();
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.q;
        Restaurant restaurant = this.E;
        if (!zT) {
            String str = restaurant.mId;
            str.getClass();
            iVar.getClass();
            iVar.f77252l = str;
            this.r.f69854a.a(new h1("login", null, null, null, null, null, null, null, 254));
            return;
        }
        s(!this.H);
        CollectionMetadata collectionMetadata = this.f72893a.getCollectionMetadata();
        String theme = collectionMetadata != null ? collectionMetadata.getTheme() : null;
        String strD = (theme == null || StringsKt.T(theme)) ? "" : w.D("t=", theme, "~");
        String str2 = this.f72897f;
        if (!StringsKt.T(str2)) {
            strD = w.m(strD, "collid=", str2);
        }
        LinkedHashMap linkedHashMapS = kotlin.collections.p0.s((Map) this.Y.getF87262a());
        linkedHashMapS.put("Favorite", String.valueOf(this.H));
        linkedHashMapS.put("collid", str2);
        this.p.d(this.p.s(this.L, "click-favorite-button-item", restaurant.mId, this.f72901j + 1, strD + "~Favorite=" + this.H, linkedHashMapS));
        in.swiggy.android.tejas.oldapi.network.requests.o oVar = new in.swiggy.android.tejas.oldapi.network.requests.o(this.H, restaurant.mId);
        iVar.getClass();
        iVar.f77248h.invoke(oVar);
    }

    public final void s(boolean z) {
        if (this.H == z) {
            return;
        }
        this.H = z;
        String strH = h(z);
        this.P = strH;
        this.S = strH;
        c0 c0Var = (c0) this.Z.getF87262a();
        c2 c2VarI = i();
        q0 q0Var = (q0) c0Var;
        q0Var.getClass();
        q0Var.l(null, c2VarI);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.U;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void u(in.swiggy.android.analytics.gtm.c cVar) {
        RequestContextMetadata contextMetadata = this.f72893a.getContextMetadata();
        HighPriorityMetaData highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null;
        this.G.getClass();
        in.swiggy.android.analytics.gtm.c cVarN = v.n(cVar, highPriorityMetaData, this.E);
        if (!this.J) {
            this.p.r(cVarN);
        }
        this.J = true;
    }
}
