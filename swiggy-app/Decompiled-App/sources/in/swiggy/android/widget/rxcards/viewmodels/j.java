package in.swiggy.android.widget.rxcards.viewmodels;

import android.text.SpannableString;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dls.IconAlignment;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.t;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.feature.search.u;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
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
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.d0;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.e0;
import in.swiggy.dls.componentkit.restaurantlist.enums.ConfigurableRatingType;
import in.swiggy.dls.componentkit.restaurantlist.enums.RatingAssetBracket;
import in.swiggy.dls.componentkit.restaurantlist.enums.XPKeys;
import io.reactivex.s;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b implements in.swiggy.android.widget.rxcards.kit.contracts.f {
    public final in.swiggy.android.widget.restaurant.commons.services.i A;
    public final Integer A0;
    public in.swiggy.dls.componentkit.restaurantcollection.e A1;
    public final in.swiggy.android.commonsui.utils.dls.j B;
    public final in.swiggy.android.commonsui.utils.dls.i C;
    public final String C0;
    public final ObservableBoolean C1;
    public final in.swiggy.android.widget.commons.relevance.b D;
    public final in.swiggy.android.discovery.pageskeleton.datamanager.b E;
    public final in.swiggy.android.listingkit.interfaces.k F;
    public final io.reactivex.internal.disposables.a G;
    public final in.swiggy.android.repositories.interfaces.a H;
    public final in.swiggy.android.apputils.configurablerating.b I;
    public final IFeatureFlags J;
    public final in.swiggy.android.perfmetrics.l K;
    public final in.swiggy.android.widget.compact.item.v2.compose.factory.j L;
    public final c0 M;
    public final in.swiggy.android.mxn_common.helpers.b N;
    public final in.swiggy.android.apputils.usecase.d O;
    public final in.swiggy.android.commons.utils.a P;
    public final io.reactivex.android.schedulers.e Q;
    public final s R;
    public final Restaurant S;
    public final int T;
    public boolean T1;
    public final int U;
    public final u U1;
    public final int V;
    public final Lazy W;
    public final ObservableField X;
    public final ObservableField Y;
    public boolean Z;
    public final g c0;
    public String c1;
    public String e1;
    public final String g1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RestaurantEntity f77987k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f77988l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f77989m;
    public final kotlin.jvm.functions.c n;
    public final String o;
    public final int p;
    public final String p0;
    public final Lazy p1;
    public final in.swiggy.android.mvvm.services.k q;
    public final String r;
    public final String s;
    public final String t;
    public final HashMap u;
    public final WidgetType v;
    public final int w;
    public final WidgetTheme x;
    public final Lazy x1;
    public final String y;
    public final Lazy y1;
    public final boolean z;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public j(RestaurantEntity restaurantEntity, String str, in.swiggy.android.analytics.interfaces.a aVar, kotlin.jvm.functions.c cVar, String str2, int i2, in.swiggy.android.mvvm.services.k kVar, String str3, String str4, String str5, HashMap map, WidgetType widgetType, int i3, WidgetTheme widgetTheme, String str6, boolean z, in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2) {
        String impressionObjectName;
        String clickObjectName;
        String header;
        restaurantEntity.getClass();
        str.getClass();
        aVar.getClass();
        kVar.getClass();
        str4.getClass();
        str6.getClass();
        aVar2.getClass();
        AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
        Object[] objArr = 0;
        if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
            String str7 = restaurantEntity.getData().adTrackingID;
            str7.getClass();
            impressionObjectName = (StringsKt.T(str7) || StringsKt.K("impression-similar-restaurant-item", "-ad", false)) ? "impression-similar-restaurant-item" : "impression-similar-restaurant-item-ad";
        }
        String str8 = impressionObjectName;
        String str9 = restaurantEntity.getData().mId;
        String strN = in.swiggy.android.widget.grid.meals.view.di.a.N(str2, restaurantEntity.getData().isFavourite);
        AnalyticsData analyticsData2 = restaurantEntity.getAnalyticsData();
        if (analyticsData2 == null || (clickObjectName = analyticsData2.getClickObjectName()) == null) {
            String str10 = restaurantEntity.getData().adTrackingID;
            str10.getClass();
            clickObjectName = (StringsKt.T(str10) || StringsKt.K("click-similar-restaurant-item", "-ad", false)) ? "click-similar-restaurant-item" : "click-similar-restaurant-item-ad";
        }
        super(aVar, str8, str9, strN, clickObjectName, restaurantEntity.getData().mId, str2, i2);
        this.f77987k = restaurantEntity;
        this.f77988l = str;
        this.f77989m = aVar;
        this.n = cVar;
        this.o = str2;
        this.p = i2;
        this.q = kVar;
        this.r = str3;
        this.s = str4;
        this.t = str5;
        this.u = map;
        this.v = widgetType;
        this.w = i3;
        this.x = widgetTheme;
        this.y = str6;
        this.z = z;
        this.A = aVar2.t;
        this.B = aVar2.f72928c;
        this.C = aVar2.f72929d;
        this.D = aVar2.G;
        this.E = aVar2.f72933h;
        this.F = aVar2.f72932g;
        this.G = aVar2.u;
        this.H = aVar2.s;
        this.I = aVar2.f72936k;
        this.J = aVar2.f72938m;
        this.K = aVar2.H;
        this.L = aVar2.w;
        this.M = aVar2.r;
        this.N = aVar2.z;
        this.O = aVar2.p;
        this.P = aVar2.q;
        this.Q = io.reactivex.android.schedulers.b.a();
        s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.R = sVar;
        Restaurant data = restaurantEntity.getData();
        this.S = data;
        this.W = LazyKt.lazy(new g(this, objArr == true ? 1 : 0));
        String str11 = "";
        this.X = new ObservableField("");
        this.Y = new ObservableField("");
        this.T = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_115dp);
        this.U = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_92dp);
        this.V = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_112dp);
        this.c0 = new g(this, 1);
        this.p0 = data.mId;
        this.A0 = Integer.valueOf(i2);
        this.C0 = "collection";
        this.c1 = in.swiggy.android.widget.grid.meals.view.di.a.N(str2, restaurantEntity.getData().isFavourite);
        this.e1 = in.swiggy.android.widget.grid.meals.view.di.a.N(str2, restaurantEntity.getData().isFavourite);
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3X = h0.x(data);
        if (aggregatedDiscountInfoV3X != null && (header = aggregatedDiscountInfoV3X.getHeader()) != null) {
            str11 = header;
        }
        this.g1 = str11;
        this.p1 = LazyKt.lazy(new g(this, 2));
        int i4 = 3;
        this.x1 = LazyKt.lazy(new g(this, i4));
        this.y1 = LazyKt.lazy(new g(this, 4));
        this.C1 = new ObservableBoolean(data.isFavourite);
        this.T1 = i2 == 0;
        this.U1 = new u(this, i4);
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.e1;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.t;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b
    public final void I0(Map map) {
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : null;
        if (linkedHashMap != null) {
            Restaurant data = this.f77987k.getData();
            data.getClass();
            String strC = in.swiggy.android.tejas.commons.utils.a.a().c(o0.b(new Pair("PH", String.valueOf(h0.T(data) || data.pocketHeroMenuPopup != null))));
            strC.getClass();
            linkedHashMap.put("category", strC);
        }
        m(linkedHashMap);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134  */
    /* JADX WARN: Code duplicated, block: B:74:0x014f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0175  */
    public final in.swiggy.dls.componentkit.restaurantcollection.e M0() {
        in.swiggy.android.dls.imageloading.e eVar;
        boolean z;
        IconColor iconColor;
        TextColor textColor;
        String strO;
        ThemeInfo defaultMode;
        ThemeInfo defaultMode2;
        in.swiggy.dls.componentkit.restaurantcollection.e eVar2 = this.A1;
        if (eVar2 != null) {
            return eVar2;
        }
        Restaurant restaurant = this.S;
        String str = restaurant.mImagePath;
        if (str == null || StringsKt.T(str)) {
            eVar = null;
        } else {
            String str2 = restaurant.mImagePath;
            str2.getClass();
            eVar = new in.swiggy.android.dls.imageloading.e(str2, in.swiggy.android.commonsui.utils.dls.j.b(this.B, false, Integer.valueOf(this.U), Integer.valueOf(this.V), false, false, 505), in.swiggy.android.commonsui.utils.dls.i.c(this.C, 0, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 25));
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        String strO2 = restaurant.o();
        if (strO2 == null) {
            strO2 = "";
        }
        ref$ObjectRef.f87429a = strO2;
        String str3 = restaurant.mId;
        str3.getClass();
        String strF = ((in.swiggy.android.discovery.datamanager.c) this.E).f(str3);
        if (strF != null && !StringsKt.T(strF)) {
            ref$ObjectRef.f87429a = strF;
        }
        in.swiggy.android.dls.u tVar = (!restaurant.sla.a() || StringsKt.T((CharSequence) ref$ObjectRef.f87429a)) ? new t((String) ref$ObjectRef.f87429a) : new in.swiggy.android.dls.s((String) ref$ObjectRef.f87429a, this.q.f(in.swiggy.android.dls.i.dls_ic_bolt_12dp), IconAlignment.End);
        in.swiggy.android.dls.c cVar = new in.swiggy.android.dls.c(this.C1.b, new RestaurantCollectionItemViewModel$asDataModel$1$favoriteInfo$1(0, this, j.class, "onFavoriteIconClick", "onFavoriteIconClick()V", 0), new g(this, 5), new g(this, 6));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        XPKeys xPKeys = XPKeys.SLA_FONT_MIGRATION_ENABLED;
        String strV = this.L.v();
        if (strV == null) {
            strV = "";
        }
        linkedHashMap.put(xPKeys, strV);
        linkedHashMap.put(XPKeys.USE_OVERLAY2, String.valueOf(this.M.b()));
        SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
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
        RestaurantSla restaurantSla = restaurant.sla;
        boolean z2 = (restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS;
        Icon icon = (z2 && restaurant.q()) ? Icon.ONE_BLCK_EXPRESS_14_DP : null;
        WidgetTheme widgetTheme = this.x;
        if (z) {
            if (((widgetTheme == null || (defaultMode2 = widgetTheme.getDefaultMode()) == null) ? null : defaultMode2.getThemeType()) != ThemeType.THEME_TYPE_DARK) {
                iconColor = IconColor.COLOR_SECONDARY_ONE_BLCK;
            } else {
                iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            }
        } else {
            iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        if (z && z2) {
            if (((widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null) ? null : defaultMode.getThemeType()) != ThemeType.THEME_TYPE_DARK) {
                textColor = TextColor.COLOR_SECONDARY_ONE_BLCK;
            } else {
                textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            }
        } else {
            textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        d0 d0Var = new d0(icon, iconColor, textColor);
        String str4 = restaurant.contentDescription;
        str4.getClass();
        if (str4.length() == 0) {
            String str5 = restaurant.mName;
            str5.getClass();
            if (StringsKt.T(str5)) {
                strO = restaurant.contentDescription;
            } else {
                strO = androidx.camera.camera2.internal.l.o(restaurant.mName, " Restaurant");
            }
        } else {
            strO = restaurant.contentDescription;
        }
        String str6 = strO;
        String str7 = restaurant.mName;
        str7.getClass();
        SpannableString spannableString = (SpannableString) this.x1.getF87262a();
        String string = spannableString != null ? spannableString.toString() : null;
        String str8 = string == null ? "" : string;
        String strL = restaurant.l();
        in.swiggy.android.apputils.configurablerating.b bVar = this.I;
        bVar.getClass();
        if (strL == null) {
            strL = "--";
        }
        TextColor textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        RatingAssetBracket ratingAssetBracketA = bVar.a(restaurant.l());
        restaurant.l();
        e0 e0Var = new e0(strL, textColor2, ratingAssetBracketA, RatingAssetBracket.EXPERIMENT_OFF, ConfigurableRatingType.FILLED, "");
        str6.getClass();
        String str9 = restaurant.actionContentDescription;
        String str10 = str9 == null ? "" : str9;
        in.swiggy.android.perfmetrics.utils.b bVar2 = in.swiggy.android.perfmetrics.utils.b.f62146a;
        IFeatureFlags iFeatureFlags = this.J;
        in.swiggy.dls.componentkit.restaurantcollection.e eVar3 = new in.swiggy.dls.componentkit.restaurantcollection.e(str7, str8, e0Var, tVar, d0Var, str6, str10, eVar, cVar, bVar2.a(iFeatureFlags), new in.swiggy.dls.componentkit.restaurantcollection.c(new in.swiggy.dls.componentkit.restaurantcollection.a((in.swiggy.android.dls.onelabel.f) this.y1.getF87262a(), (in.swiggy.dls.componentkit.overlay.d) this.p1.getF87262a(), Boolean.valueOf(restaurant.isPromoted), p0.g(new Pair(XPKeys.ASYNCVIEWSTUB_ENABLED, String.valueOf(com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_async_viewstub"), false))), new Pair(XPKeys.POCKET_HERO_4_XP, g0.f(iFeatureFlags) ? "true" : v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)), new f(this, 1))), linkedHashMap, !com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.P).a()));
        this.A1 = eVar3;
        return eVar3;
    }

    public final void P0() {
        in.swiggy.android.imshoppinglist.databinding.f fVar = new in.swiggy.android.imshoppinglist.databinding.f(this.q);
        ObservableBoolean observableBoolean = this.C1;
        in.swiggy.android.rx.favorite.usecase.a aVarN = fVar.n(this.f77987k.getData().mName, observableBoolean.b, this.Z);
        this.X.f(aVarN.f62957a);
        this.Y.f(aVarN.b);
        this.Z = observableBoolean.b;
    }

    public final String Q0() {
        StringBuilder sb = new StringBuilder();
        Restaurant restaurant = this.S;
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

    public final void R0() {
        String screenName;
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) this.H).T();
        in.swiggy.android.widget.restaurant.commons.services.i iVar = this.A;
        Restaurant restaurant = this.S;
        ObservableBoolean observableBoolean = this.C1;
        if (!zT) {
            String str = restaurant.mId;
            str.getClass();
            iVar.getClass();
            iVar.f77252l = str;
            observableBoolean.b();
            in.swiggy.android.listingkit.interfaces.k.v(this.F, "login", null, null, 6);
            return;
        }
        observableBoolean.f(!observableBoolean.b);
        AnalyticsData analyticsData = this.f77987k.getAnalyticsData();
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "-";
        }
        String str2 = screenName;
        String str3 = restaurant.mId;
        boolean z = observableBoolean.b;
        String str4 = this.o;
        this.f77989m.d(this.f77989m.s(str2, "click-favorite-button-item", str3, this.p, in.swiggy.android.widget.grid.meals.view.di.a.N(str4, z), (Map) this.W.getF87262a()));
        P0();
        in.swiggy.android.tejas.oldapi.network.requests.o oVar = new in.swiggy.android.tejas.oldapi.network.requests.o(observableBoolean.b, restaurant.mId);
        iVar.getClass();
        iVar.f77248h.invoke(oVar);
        this.c1 = in.swiggy.android.widget.grid.meals.view.di.a.N(str4, observableBoolean.b);
        this.e1 = in.swiggy.android.widget.grid.meals.view.di.a.N(str4, observableBoolean.b);
    }

    public final void T0(in.swiggy.android.apputils.models.d dVar) {
        dVar.getClass();
        if (Intrinsics.e(dVar.f30364a, this.S.mId)) {
            boolean z = dVar.b;
            ObservableBoolean observableBoolean = this.C1;
            boolean z2 = observableBoolean.b;
            if (z != z2) {
                observableBoolean.f(!z2);
                P0();
                boolean z3 = observableBoolean.b;
                String str = this.o;
                this.c1 = in.swiggy.android.widget.grid.meals.view.di.a.N(str, z3);
                this.e1 = in.swiggy.android.widget.grid.meals.view.di.a.N(str, observableBoolean.b);
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.C0;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return this.A0;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return Integer.valueOf(this.p);
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.s;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f77989m;
    }

    @Override // in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b, in.swiggy.android.listingkit.interfaces.c
    public final String o2() {
        return this.c1;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.p0;
    }
}
