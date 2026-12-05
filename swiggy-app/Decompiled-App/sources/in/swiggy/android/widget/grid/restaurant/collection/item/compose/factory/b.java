package in.swiggy.android.widget.grid.restaurant.collection.item.compose.factory;

import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.m;
import in.swiggy.android.widget.compose.kit.n;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.q;
import in.swiggy.android.widget.compose.kit.w1;
import in.swiggy.android.widget.restaurant.commons.services.i;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72875a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f72876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f72877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f72878e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b2 f72879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f72880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f72881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.apputils.configurablerating.b f72882i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f72883j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f72884k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j f72885l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget.commons.relevance.b f72886m;
    public final c n;
    public final Optional o;

    public b(String str, boolean z, i iVar, k kVar, in.swiggy.android.repositories.interfaces.a aVar, b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar2, io.reactivex.internal.disposables.a aVar3, in.swiggy.android.apputils.configurablerating.b bVar, in.swiggy.android.commons.utils.a aVar4, in.swiggy.android.commonsui.utils.dls.i iVar2, j jVar, in.swiggy.android.widget.commons.relevance.b bVar2, c cVar, Optional optional) {
        str.getClass();
        iVar.getClass();
        kVar.getClass();
        aVar.getClass();
        b2Var.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        iVar2.getClass();
        jVar.getClass();
        bVar2.getClass();
        cVar.getClass();
        optional.getClass();
        this.f72875a = str;
        this.b = z;
        this.f72876c = iVar;
        this.f72877d = kVar;
        this.f72878e = aVar;
        this.f72879f = b2Var;
        this.f72880g = aVar2;
        this.f72881h = aVar3;
        this.f72882i = bVar;
        this.f72883j = aVar4;
        this.f72884k = iVar2;
        this.f72885l = jVar;
        this.f72886m = bVar2;
        this.n = cVar;
        this.o = optional;
    }

    @Override // in.swiggy.android.widget.compose.kit.n
    public final boolean a(Object obj) {
        obj.getClass();
        return obj instanceof RestaurantEntity;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0180  */
    @Override // in.swiggy.android.widget.compose.kit.n
    public final o b(Object obj, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2, q qVar) {
        String str;
        WidgetType widgetType;
        String collectionId;
        w1 w1Var;
        String link;
        RestaurantEntity restaurantEntity;
        AnalyticsData analyticsDataCopy$default;
        obj.getClass();
        m mVar = qVar.f69942a;
        GridEntity gridEntity = mVar.b;
        h hVar = mVar.f69926a;
        String str2 = hVar.f69878c;
        if (StringsKt.T(str2)) {
            str2 = this.f72875a;
        }
        String str3 = str2;
        GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
        in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar = widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b ? (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem : null;
        GridWidgetItem widgetItem2 = gridEntity.getData().getWidgetItem();
        GridSimilarRestaurantSection gridSimilarRestaurantSection = widgetItem2 instanceof GridSimilarRestaurantSection ? (GridSimilarRestaurantSection) widgetItem2 : null;
        if (gridSimilarRestaurantSection == null || !(obj instanceof RestaurantEntity)) {
            gridEntity = gridEntity;
            str = str3;
        } else {
            RestaurantEntity restaurantEntity2 = (RestaurantEntity) obj;
            AnalyticsData analyticsData = restaurantEntity2.getAnalyticsData();
            String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
            if (screenName == null || StringsKt.T(screenName)) {
                AnalyticsData analyticsData2 = restaurantEntity2.getAnalyticsData();
                if (analyticsData2 != null) {
                    str = str3;
                    restaurantEntity = restaurantEntity2;
                    analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData2, str, null, null, null, null, null, null, null, 254, null);
                } else {
                    restaurantEntity = restaurantEntity2;
                    str = str3;
                    analyticsDataCopy$default = null;
                }
                restaurantEntity.setAnalyticsData(analyticsDataCopy$default);
            } else {
                gridEntity = gridEntity;
                str = str3;
            }
        }
        GridWidgetItem widgetItem3 = gridEntity.getData().getWidgetItem();
        if (bVar != null && (widgetType = bVar.getWidgetType()) != null) {
            widgetType = widgetType;
        } else if (gridSimilarRestaurantSection != null) {
            WidgetType widgetType2 = gridSimilarRestaurantSection.getWidgetType();
            widgetType = widgetType2;
        } else {
            widgetType = null;
        }
        if (bVar == null || (collectionId = bVar.getCollectionId()) == null) {
            collectionId = gridSimilarRestaurantSection != null ? gridSimilarRestaurantSection.getCollectionId() : null;
        }
        WidgetTheme widgetTheme = gridEntity.getData().getLayout().getWidgetTheme();
        String strB = bVar != null ? bVar.b() : null;
        Map map = qVar.f69943c;
        final in.swiggy.android.widget.animated.carousel.compose.factory.a aVar3 = new in.swiggy.android.widget.animated.carousel.compose.factory.a(10, qVar, obj);
        in.swiggy.android.analytics.attribution.b bVar2 = (in.swiggy.android.analytics.attribution.b) this.o.map(new Function() { // from class: in.swiggy.android.widget.grid.restaurant.collection.item.compose.factory.a
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                return (in.swiggy.android.analytics.attribution.b) aVar3.invoke(obj2);
            }
        }).orElse(null);
        RestaurantEntity restaurantEntity3 = (RestaurantEntity) obj;
        if (collectionId == null) {
            collectionId = "";
        }
        FavouriteItemStyle favouriteItemStyle = bVar != null ? bVar.getFavouriteItemStyle() : null;
        boolean z = (bVar != null ? bVar.getWidgetType() : null) == WidgetType.WIDGET_TYPE_FAVOURITES;
        boolean z2 = widgetItem3 instanceof GridSimilarRestaurantSection;
        String widgetId = z2 ? gridEntity.getWidgetId() : "";
        GridSimilarRestaurantSection gridSimilarRestaurantSection2 = z2 ? (GridSimilarRestaurantSection) widgetItem3 : null;
        boolean isCached = gridSimilarRestaurantSection2 != null ? gridSimilarRestaurantSection2.getIsCached() : false;
        int i2 = qVar.b;
        boolean z3 = gridSimilarRestaurantSection != null;
        String anchorTheme = gridSimilarRestaurantSection != null ? gridSimilarRestaurantSection.getAnchorTheme() : null;
        Relevance relevance = gridEntity.getRelevance();
        if (relevance == null) {
            w1Var = null;
        } else {
            if (relevance.getType() != RelevanceType.HYBRID_RESTAURANTS_WIDGET) {
                relevance = null;
            }
            if (relevance != null) {
                String str4 = hVar.f69883h;
                CTA cta = restaurantEntity3.getCta();
                if (cta == null || (link = cta.getLink()) == null) {
                    link = restaurantEntity3.getData().mId;
                }
                link.getClass();
                w1Var = new w1(str4, link, relevance.getSectionId(), bVar != null ? bVar.getTheme() : null);
            } else {
                w1Var = null;
            }
        }
        return new in.swiggy.android.widget.grid.restaurant.collection.item.compose.k(restaurantEntity3, aVar, aVar2, widgetTheme, str, widgetType, collectionId, strB, map, new s(this, 16), i2, this.f72882i, this.f72877d, this.f72883j, this.f72878e, this.f72881h, this.f72880g, this.f72876c, this.f72879f, this.f72884k, this.f72885l, this.f72886m, z3, anchorTheme, widgetId, isCached, w1Var, bVar2, favouriteItemStyle, this.n, z);
    }
}
