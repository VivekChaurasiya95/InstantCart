package in.swiggy.android.widget.rxcards.viewmodels.item;

import android.text.SpannableString;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.IconAlignment;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.CollectionMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.d0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.e0;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public class p extends in.swiggy.android.widget.rxcards.viewmodels.q implements in.swiggy.android.viewtypeinfo.a, in.swiggy.android.widget.rxcards.kit.contracts.b {
    public static final /* synthetic */ int a2 = 0;
    public final WidgetType A;
    public final String A0;
    public final int A1;
    public final String B;
    public final in.swiggy.android.mvvm.services.k C;
    public final String C0;
    public final m C1;
    public final String D;
    public final in.swiggy.android.listingkit.interfaces.k E;
    public final io.reactivex.internal.disposables.a F;
    public final Map G;
    public final Pair H;
    public final WidgetTheme I;
    public final Function0 J;
    public final String K;
    public final String L;
    public String M;
    public String N;
    public final in.swiggy.android.commonsui.utils.dls.j O;
    public final in.swiggy.android.commonsui.utils.dls.i P;
    public final in.swiggy.android.widget.restaurant.commons.services.i Q;
    public final in.swiggy.android.repositories.interfaces.a R;
    public final IFeatureFlags S;
    public final in.swiggy.android.apputils.configurablerating.b T;
    public final ObservableBoolean T1;
    public final in.swiggy.android.widget.compact.item.v2.compose.factory.j U;
    public boolean U1;
    public final c0 V;
    public final com.google.android.gms.measurement.internal.v V1;
    public final in.swiggy.android.mxn_common.helpers.b W;
    public final String W1;
    public final in.swiggy.android.apputils.usecase.d X;
    public final Lazy X1;
    public final in.swiggy.android.commons.utils.a Y;
    public final Lazy Y1;
    public final io.reactivex.android.schedulers.e Z;
    public in.swiggy.dls.componentkit.restaurantcollection.e Z1;
    public final io.reactivex.s c0;
    public final Integer c1;
    public final String e1;
    public final ObservableField g1;
    public final Restaurant p0;
    public final ObservableField p1;
    public final RestaurantEntity x;
    public boolean x1;
    public final Integer y;
    public final Lazy y1;
    public final Integer z;

    /* JADX WARN: Illegal instructions before constructor call */
    public p(RestaurantEntity restaurantEntity, Integer num, Integer num2, WidgetType widgetType, String str, int i2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, String str2, kotlin.jvm.functions.c cVar2, String str3, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, in.swiggy.android.listingkit.interfaces.k kVar2, io.reactivex.internal.disposables.a aVar2, HashMap map, Pair pair, WidgetTheme widgetTheme, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3, Function0 function0) throws JSONException {
        String impressionObjectName;
        String clickObjectName;
        HashMap mapJ;
        String str4;
        String str5;
        int iN;
        String header;
        String freeDelMessage;
        String exclusiveOfferMessage;
        SwiggyOneLogo logoCtx;
        String text;
        SwiggyOneLogo logoCtx2;
        String screenName;
        str.getClass();
        str2.getClass();
        aVar3.getClass();
        function0.getClass();
        AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            String str6 = restaurantEntity.getData().adTrackingID;
            str6.getClass();
            int i3 = widgetType == null ? -1 : q.f77973a[widgetType.ordinal()];
            if (i3 == 1) {
                impressionObjectName = "impression-brand-carousel-item";
            } else if (i3 != 2) {
                impressionObjectName = "impression-favorite-restaurant-item";
            } else if (str2.equals("collection")) {
                impressionObjectName = !StringsKt.T(str6) ? "impression-restaurant" : "";
            } else {
                impressionObjectName = "impression-delivering-now";
            }
        }
        String str7 = impressionObjectName;
        AnalyticsData analyticsData2 = restaurantEntity.getAnalyticsData();
        if (analyticsData2 == null || (clickObjectName = analyticsData2.getClickObjectName()) == null) {
            int i4 = widgetType == null ? -1 : q.f77973a[widgetType.ordinal()];
            if (i4 == 1) {
                clickObjectName = "click-brand-carousel-item";
            } else if (i4 != 2) {
                clickObjectName = "click-favorite-restaurant-item";
            } else {
                clickObjectName = str2.equals("collection") ? "click-restaurant" : "click-delivering-now";
            }
        }
        String str8 = clickObjectName;
        String str9 = restaurantEntity.getData().mId;
        str9.getClass();
        AnalyticsData analyticsData3 = restaurantEntity.getAnalyticsData();
        String logo = null;
        String context = analyticsData3 != null ? analyticsData3.getContext() : null;
        String str10 = restaurantEntity.getAnalyticsData() != null ? "" : restaurantEntity.getData().adTrackingID;
        str10.getClass();
        String strM = in.swiggy.android.widget.grid.meals.view.di.a.M(restaurantEntity, context, str10, restaurantEntity.getData().isFavourite, widgetType, str, new Pair(str3, str2));
        String str11 = restaurantEntity.getAnalyticsData() != null ? "" : restaurantEntity.getData().adTrackingID;
        str11.getClass();
        int iN2 = 0;
        if (map == null || map.isEmpty()) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
            String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
            Restaurant data = restaurantEntity.getData();
            data.getClass();
            String strL = x0.l("PH", String.valueOf(h0.T(data) || data.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a());
            Restaurant data2 = restaurantEntity.getData();
            aVar4.getClass();
            mapJ = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.j(requestId, str, strL, data2);
        } else {
            HashMap map2 = kotlin.jvm.internal.u.K(map) ? map : null;
            if (map2 != null) {
                coil3.svg.internal.a.g(restaurantEntity.getData(), map2);
            }
            mapJ = map;
        }
        in.swiggy.android.feature.egregiouscart.d.k0(new LinkedHashMap(mapJ), restaurantEntity.getData().priceComparisonComms);
        boolean z = true;
        super(restaurantEntity, cVar, kVar, aVar, i2, str7, str8, str9, strM, str11, cVar2, bVar, mapJ);
        this.x = restaurantEntity;
        this.y = num;
        this.z = num2;
        this.A = widgetType;
        this.B = str;
        this.C = kVar;
        this.D = str3;
        this.E = kVar2;
        this.F = aVar2;
        this.G = map;
        this.H = pair;
        this.I = widgetTheme;
        this.J = function0;
        if (restaurantEntity.getAnalyticsData() != null) {
            str4 = "";
        } else {
            String str12 = restaurantEntity.getData().adTrackingID;
            str12.getClass();
            str4 = str12;
        }
        this.K = str4;
        AnalyticsData analyticsData4 = restaurantEntity.getAnalyticsData();
        this.L = (analyticsData4 == null || (screenName = analyticsData4.getScreenName()) == null) ? str2 : screenName;
        AnalyticsData analyticsData5 = restaurantEntity.getAnalyticsData();
        this.M = in.swiggy.android.widget.grid.meals.view.di.a.M(restaurantEntity, analyticsData5 != null ? analyticsData5.getContext() : null, str4, restaurantEntity.getData().isFavourite, widgetType, str, new Pair(str3, str2));
        AnalyticsData analyticsData6 = restaurantEntity.getAnalyticsData();
        this.N = in.swiggy.android.widget.grid.meals.view.di.a.M(restaurantEntity, analyticsData6 != null ? analyticsData6.getContext() : null, str4, restaurantEntity.getData().isFavourite, widgetType, str, new Pair(str3, str2));
        this.O = aVar3.f72928c;
        this.P = aVar3.f72929d;
        this.Q = aVar3.t;
        this.R = aVar3.s;
        this.S = aVar3.f72938m;
        this.T = aVar3.f72936k;
        this.U = aVar3.w;
        this.V = aVar3.r;
        this.W = aVar3.z;
        this.X = aVar3.p;
        this.Y = aVar3.q;
        this.Z = io.reactivex.android.schedulers.b.a();
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.c0 = sVar;
        Restaurant data3 = restaurantEntity.getData();
        this.p0 = data3;
        int i5 = widgetType != null ? q.f77973a[widgetType.ordinal()] : -1;
        int i6 = 4;
        int i7 = 3;
        int i8 = 2;
        if (i5 != 2) {
            str5 = (i5 == 3 || i5 == 4) ? "byo_widget" : "favorites_carousel";
        } else {
            str5 = "delivering_now";
        }
        this.A0 = str5;
        this.C0 = data3.mId;
        this.c1 = Integer.valueOf(i2);
        this.e1 = "restaurant";
        this.g1 = new ObservableField("");
        this.p1 = new ObservableField("");
        this.y1 = LazyKt.lazy(new m(this, i8));
        boolean z2 = widgetType == WidgetType.WIDGET_TYPE_RYL || widgetType == WidgetType.WIDGET_TYPE_BYO || widgetType == WidgetType.WIDGET_TYPE_NEW_RX_DISCOVERY;
        SwiggyOneInfo swiggyOneInfo = data3.swiggyOneInfo;
        int iN3 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp);
        int iN4 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_69dp);
        if (swiggyOneInfo != null && (logoCtx2 = swiggyOneInfo.getLogoCtx()) != null) {
            logo = logoCtx2.getLogo();
        }
        in.swiggy.android.commons.utils.contextservice.c.l(cVar, iN3, iN4, logo, null, 56);
        com.bumptech.glide.d.D0((swiggyOneInfo == null || (logoCtx = swiggyOneInfo.getLogoCtx()) == null || (text = logoCtx.getText()) == null) ? "" : text);
        String strD0 = com.bumptech.glide.d.D0((swiggyOneInfo == null || (exclusiveOfferMessage = swiggyOneInfo.getExclusiveOfferMessage()) == null) ? "" : exclusiveOfferMessage);
        String strD1 = com.bumptech.glide.d.D0((swiggyOneInfo == null || (freeDelMessage = swiggyOneInfo.getFreeDelMessage()) == null) ? "" : freeDelMessage);
        if (!com.google.android.play.core.appupdate.b.v0(strD0) && !com.google.android.play.core.appupdate.b.v0(strD1)) {
            z = false;
        }
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_11dp);
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_35dp);
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_10dp);
        kVar.n(in.swiggy.android.commonsui.ui.g.dimen_23dp);
        boolean zV0 = com.google.android.play.core.appupdate.b.v0(strD1);
        if (strD0.length() == 0) {
            strD1 = "";
        } else if (zV0) {
            strD1 = defpackage.w.k("+ ", strD1);
        }
        int i9 = this.t;
        if (z2) {
            int iN5 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_57dp);
            if (z) {
                iN2 = strD1.length() == 0 ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_30dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_48dp);
            }
            iN = iN2 + iN5;
        } else {
            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_68dp);
        }
        this.A1 = i9 + iN;
        this.C1 = new m(this, i7);
        this.T1 = new ObservableBoolean(data3.isFavourite);
        this.V1 = new com.google.android.gms.measurement.internal.v(28);
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(data3);
        this.W1 = (aggregatedDiscountInfoV3X == null || (header = aggregatedDiscountInfoV3X.getHeader()) == null) ? "" : header;
        this.X1 = LazyKt.lazy(new m(this, i6));
        this.Y1 = LazyKt.lazy(new m(this, 5));
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.N;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final boolean C0() {
        return ((Boolean) this.J.invoke()).booleanValue();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.A0;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b
    public final void I0(Map map) {
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : null;
        RestaurantEntity restaurantEntity = this.x;
        if (linkedHashMap != null) {
            coil3.svg.internal.a.g(restaurantEntity.getData(), linkedHashMap);
        }
        if (linkedHashMap != null) {
            Restaurant data = restaurantEntity.getData();
            data.getClass();
            String strC = in.swiggy.android.tejas.commons.utils.a.a().c(o0.b(new Pair("PH", String.valueOf(h0.T(data) || data.pocketHeroMenuPopup != null))));
            strC.getClass();
            linkedHashMap.put("category", strC);
        }
        if (linkedHashMap != null) {
            in.swiggy.android.feature.egregiouscart.d.k0(linkedHashMap, restaurantEntity.getData().priceComparisonComms);
        }
        m(linkedHashMap);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final void M2(in.swiggy.android.analytics.gtm.c cVar) {
        RestaurantEntity restaurantEntity = this.x;
        RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
        HighPriorityMetaData highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null;
        Restaurant data = restaurantEntity.getData();
        this.V1.getClass();
        this.f69570a.b(com.google.android.gms.measurement.internal.v.n(cVar, highPriorityMetaData, data));
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.q
    public Map P0() {
        return this.G;
    }

    @Override // in.swiggy.android.widget.rxcards.viewmodels.q
    public final Map Q0() {
        return (Map) this.y1.getF87262a();
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.e1;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.c1;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00de  */
    /* JADX WARN: Code duplicated, block: B:61:0x011b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0136  */
    /* JADX WARN: Code duplicated, block: B:79:0x015d  */
    public final in.swiggy.dls.componentkit.restaurantcollection.e Y0() {
        in.swiggy.android.dls.imageloading.e eVar;
        boolean z;
        IconColor iconColor;
        TextColor textColor;
        String strO;
        ThemeInfo defaultMode;
        ThemeInfo defaultMode2;
        in.swiggy.dls.componentkit.restaurantcollection.e eVar2 = this.Z1;
        if (eVar2 != null) {
            return eVar2;
        }
        Restaurant restaurant = this.p0;
        String str = restaurant.mImagePath;
        in.swiggy.android.mvvm.services.k kVar = this.C;
        if (str == null || StringsKt.T(str)) {
            eVar = null;
        } else {
            String str2 = restaurant.mImagePath;
            str2.getClass();
            Integer num = this.y;
            Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_76dp));
            Integer num2 = this.z;
            eVar = new in.swiggy.android.dls.imageloading.e(str2, in.swiggy.android.commonsui.utils.dls.j.b(this.O, false, numValueOf, Integer.valueOf(num2 != null ? num2.intValue() : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_88dp)), false, false, 505), in.swiggy.android.commonsui.utils.dls.i.c(this.P, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 25));
        }
        String strF1 = f1();
        in.swiggy.android.dls.u tVar = (!restaurant.sla.a() || StringsKt.T(strF1)) ? new in.swiggy.android.dls.t(strF1) : new in.swiggy.android.dls.s(strF1, kVar.f(in.swiggy.android.dls.i.dls_ic_bolt_12dp), IconAlignment.End);
        in.swiggy.android.dls.c cVar = new in.swiggy.android.dls.c(this.T1.b, new ItemFavouriteViewModelV2$asDataModel$1$favoriteInfo$1(0, this, p.class, "onFavoriteIconClick", "onFavoriteIconClick()V", 0), new m(this, 0), new m(this, 1));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        XPKeys xPKeys = XPKeys.SLA_FONT_MIGRATION_ENABLED;
        String strV = this.U.v();
        if (strV == null) {
            strV = "";
        }
        linkedHashMap.put(xPKeys, strV);
        RestaurantEntity restaurantEntity = this.x;
        SwiggyOneInfo swiggyOneInfo = restaurantEntity.getData().swiggyOneInfo;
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
        RestaurantSla restaurantSla = restaurantEntity.getData().sla;
        int i2 = (restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS ? 1 : 0;
        Icon icon = (i2 == 0 || !restaurantEntity.getData().q()) ? null : Icon.ONE_BLCK_EXPRESS_14_DP;
        WidgetTheme widgetTheme = this.I;
        if (z) {
            if (((widgetTheme == null || (defaultMode2 = widgetTheme.getDefaultMode()) == null) ? null : defaultMode2.getThemeType()) != ThemeType.THEME_TYPE_DARK) {
                iconColor = IconColor.COLOR_SECONDARY_ONE_BLCK;
            } else {
                iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            }
        } else {
            iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        if (!z || i2 == 0) {
            textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        } else {
            if (((widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null) ? null : defaultMode.getThemeType()) != ThemeType.THEME_TYPE_DARK) {
                textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
            } else {
                textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            }
        }
        d0 d0Var = new d0(icon, iconColor, textColor);
        String str3 = restaurant.contentDescription;
        str3.getClass();
        if (str3.length() == 0) {
            String str4 = restaurant.mName;
            str4.getClass();
            if (StringsKt.T(str4)) {
                strO = restaurant.contentDescription;
            } else {
                strO = androidx.camera.camera2.internal.l.o(restaurant.mName, " Restaurant");
            }
        } else {
            strO = restaurant.contentDescription;
        }
        String str5 = strO;
        String str6 = restaurant.mName;
        str6.getClass();
        SpannableString spannableStringA1 = a1();
        String string = spannableStringA1 != null ? spannableStringA1.toString() : null;
        String str7 = string == null ? "" : string;
        String strL = restaurant.l();
        in.swiggy.android.apputils.configurablerating.b bVar = this.T;
        bVar.getClass();
        if (strL == null) {
            strL = "--";
        }
        TextColor textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        RatingAssetBracket ratingAssetBracketA = bVar.a(restaurant.l());
        restaurant.l();
        e0 e0Var = new e0(strL, textColor2, ratingAssetBracketA, RatingAssetBracket.EXPERIMENT_OFF, ConfigurableRatingType.FILLED, "");
        str5.getClass();
        String str8 = restaurant.actionContentDescription;
        in.swiggy.dls.componentkit.restaurantcollection.e eVar3 = new in.swiggy.dls.componentkit.restaurantcollection.e(str6, str7, e0Var, tVar, d0Var, str5, str8 == null ? "" : str8, eVar, cVar, in.swiggy.android.perfmetrics.utils.b.f62146a.a(this.S), d1(), linkedHashMap, !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.Y).a()));
        this.Z1 = eVar3;
        return eVar3;
    }

    public SpannableString a1() {
        RestaurantEntity restaurantEntity = this.x;
        String strC = restaurantEntity.getData().c();
        strC.getClass();
        if (strC.length() > 0) {
            return new SpannableString(restaurantEntity.getData().c());
        }
        return null;
    }

    public in.swiggy.dls.componentkit.restaurantcollection.b d1() {
        in.swiggy.android.dls.onelabel.f fVar = (in.swiggy.android.dls.onelabel.f) this.Y1.getF87262a();
        in.swiggy.dls.componentkit.overlay.d dVar = (in.swiggy.dls.componentkit.overlay.d) this.X1.getF87262a();
        Boolean boolValueOf = Boolean.valueOf(this.p0.isPromoted);
        XPKeys xPKeys = XPKeys.ASYNCVIEWSTUB_ENABLED;
        IFeatureFlags iFeatureFlags = this.S;
        iFeatureFlags.getClass();
        return new in.swiggy.dls.componentkit.restaurantcollection.c(new in.swiggy.dls.componentkit.restaurantcollection.a(fVar, dVar, boolValueOf, p0.g(new Pair(xPKeys, String.valueOf(com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_async_viewstub"), false))), new Pair(XPKeys.POCKET_HERO_4_XP, g0.f(iFeatureFlags) ? "true" : in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), new Pair(XPKeys.USE_OVERLAY2, String.valueOf(this.V.b()))), new n(this, 1)));
    }

    public final String f1() {
        String strF;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Restaurant restaurant = this.p0;
        String strO = restaurant.o();
        if (strO == null) {
            strO = "";
        }
        ref$ObjectRef.f87429a = strO;
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.o;
        if (bVar != null) {
            String str = restaurant.mId;
            str.getClass();
            strF = ((in.swiggy.android.discovery.datamanager.c) bVar).f(str);
        } else {
            strF = null;
        }
        if (strF != null && !StringsKt.T(strF)) {
            ref$ObjectRef.f87429a = strF;
        }
        return (String) ref$ObjectRef.f87429a;
    }

    public final void h1() {
        i1();
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.Q;
        io.reactivex.subjects.b bVar = iVar.f77250j;
        io.reactivex.s sVar = this.c0;
        io.reactivex.j jVarSubscribeOn = bVar.subscribeOn(sVar);
        io.reactivex.android.schedulers.e eVar = this.Z;
        int i2 = 2;
        io.reactivex.disposables.b bVarSubscribe = jVarSubscribeOn.observeOn(eVar).subscribe(new in.swiggy.android.widget.rdg.compose.factory.b(5, new n(this, i2)), new in.swiggy.android.widget.rdg.compose.factory.b(i2, new in.swiggy.android.widget.rig.compose.p0(13)));
        io.reactivex.internal.disposables.a aVar = this.F;
        aVar.b(bVarSubscribe);
        aVar.b(iVar.f77246f.subscribeOn(sVar).observeOn(eVar).subscribe(new in.swiggy.android.widget.rdg.compose.factory.b(3, new n(this, 0)), new in.swiggy.android.widget.rdg.compose.factory.b(4, new in.swiggy.android.widget.rig.compose.p0(12))));
    }

    public final void i1() {
        in.swiggy.android.imshoppinglist.databinding.f fVar = new in.swiggy.android.imshoppinglist.databinding.f(this.C);
        ObservableBoolean observableBoolean = this.T1;
        in.swiggy.android.rx.favorite.usecase.a aVarN = fVar.n(this.x.getData().mName, observableBoolean.b, this.x1);
        this.g1.f(aVarN.f62957a);
        this.p1.f(aVarN.b);
        this.x1 = observableBoolean.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.L;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final boolean j1() {
        return ((Boolean) this.J.invoke()).booleanValue();
    }

    @Override // in.swiggy.android.viewtypeinfo.a
    public final in.swiggy.android.commonsui.rv.i k0() {
        Pair pair = this.H;
        return new in.swiggy.android.mxn_common.interfaces.b(pair != null ? ((Number) pair.f87263a).intValue() : 0, pair != null ? ((Number) pair.b).intValue() : 0);
    }

    public final String k1() {
        StringBuilder sb = new StringBuilder();
        Restaurant restaurant = this.p0;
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

    public final void l1() {
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) this.R).T();
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.Q;
        Restaurant restaurant = this.p0;
        ObservableBoolean observableBoolean = this.T1;
        if (!zT) {
            String str = restaurant.mId;
            str.getClass();
            iVar.getClass();
            iVar.f77252l = str;
            observableBoolean.b();
            in.swiggy.android.listingkit.interfaces.k.v(this.E, "login", null, null, 6);
            return;
        }
        observableBoolean.f(!observableBoolean.b);
        RestaurantEntity restaurantEntity = this.x;
        CollectionMetadata collectionMetadata = restaurantEntity.getCollectionMetadata();
        String theme = collectionMetadata != null ? collectionMetadata.getTheme() : null;
        String str2 = this.B;
        str2.getClass();
        String strD = (theme == null || StringsKt.T(theme)) ? "" : defpackage.w.D("t=", theme, "~");
        if (!StringsKt.T(str2)) {
            strD = defpackage.w.m(strD, "collid=", str2);
        }
        LinkedHashMap linkedHashMapS = p0.s(Q0());
        linkedHashMapS.put("Favorite", String.valueOf(observableBoolean.b));
        linkedHashMapS.put("collid", str2);
        this.f69570a.d(this.f69570a.s(this.L, "click-favorite-button-item", restaurant.mId, this.f69576h + 1, strD + "~Favorite=" + observableBoolean.b, linkedHashMapS));
        i1();
        in.swiggy.android.tejas.oldapi.network.requests.o oVar = new in.swiggy.android.tejas.oldapi.network.requests.o(observableBoolean.b, restaurant.mId);
        iVar.getClass();
        iVar.f77248h.invoke(oVar);
        AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
        String context = analyticsData != null ? analyticsData.getContext() : null;
        boolean z = observableBoolean.b;
        String str3 = this.D;
        String str4 = this.L;
        this.M = in.swiggy.android.widget.grid.meals.view.di.a.M(restaurantEntity, context, this.K, z, this.A, this.B, new Pair(str3, str4));
        AnalyticsData analyticsData2 = restaurantEntity.getAnalyticsData();
        this.N = in.swiggy.android.widget.grid.meals.view.di.a.M(restaurantEntity, analyticsData2 != null ? analyticsData2.getContext() : null, this.K, observableBoolean.b, this.A, this.B, new Pair(str3, str4));
    }

    public final void m1(in.swiggy.android.apputils.models.d dVar) {
        dVar.getClass();
        if (Intrinsics.e(dVar.f30364a, this.p0.mId)) {
            boolean z = dVar.b;
            ObservableBoolean observableBoolean = this.T1;
            boolean z2 = observableBoolean.b;
            if (z != z2) {
                observableBoolean.f(!z2);
                i1();
                RestaurantEntity restaurantEntity = this.x;
                AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
                String context = analyticsData != null ? analyticsData.getContext() : null;
                boolean z3 = observableBoolean.b;
                String str = this.D;
                String str2 = this.L;
                this.M = in.swiggy.android.widget.grid.meals.view.di.a.M(restaurantEntity, context, this.K, z3, this.A, this.B, new Pair(str, str2));
                AnalyticsData analyticsData2 = restaurantEntity.getAnalyticsData();
                this.N = in.swiggy.android.widget.grid.meals.view.di.a.M(restaurantEntity, analyticsData2 != null ? analyticsData2.getContext() : null, this.K, observableBoolean.b, this.A, this.B, new Pair(str, str2));
            }
        }
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.M;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.C0;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void u(in.swiggy.android.analytics.gtm.c cVar) {
        RestaurantEntity restaurantEntity = this.x;
        RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
        HighPriorityMetaData highPriorityMetaData = contextMetadata != null ? contextMetadata.getHighPriorityMetaData() : null;
        Restaurant data = restaurantEntity.getData();
        this.V1.getClass();
        in.swiggy.android.analytics.gtm.c cVarN = com.google.android.gms.measurement.internal.v.n(cVar, highPriorityMetaData, data);
        if (!this.U1) {
            this.f69570a.r(cVarN);
        }
        this.U1 = true;
    }

    public /* synthetic */ p(RestaurantEntity restaurantEntity, Integer num, Integer num2, WidgetType widgetType, String str, int i2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, String str2, kotlin.jvm.functions.c cVar2, String str3, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, in.swiggy.android.listingkit.interfaces.k kVar2, io.reactivex.internal.disposables.a aVar2, HashMap map, WidgetTheme widgetTheme, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3, int i3) {
        this(restaurantEntity, num, num2, widgetType, str, i2, cVar, kVar, aVar, str2, cVar2, str3, (i3 & 4096) != 0 ? null : bVar, kVar2, aVar2, map, null, widgetTheme, aVar3, new in.swiggy.android.widget.restaurant.commons.i(11));
    }
}
