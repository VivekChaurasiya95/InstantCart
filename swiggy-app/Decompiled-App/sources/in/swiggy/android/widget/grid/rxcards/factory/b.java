package in.swiggy.android.widget.grid.rxcards.factory;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.handlers.c;
import in.swiggy.android.mxn.feature.dynamicwidget.g;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.FeaturedSection;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType;
import in.swiggy.android.tejas.feature.listing.rig.model.DishGroupViewType;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.viewmodelfactoryutils.e;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.rxcards.viewmodels.p;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.j;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.l;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.n;
import in.swiggy.android.widget.rxcards.viewmodels.rig.r;
import in.swiggy.android.widget.rxcards.viewmodels.rig.t;
import in.swiggy.android.widget.rxcards.viewmodels.rig.u;
import in.swiggy.android.widget.rxcards.viewmodels.rig.w;
import in.swiggy.dls.componentkit.restaurantcard.datamodel.DotIndicatorPosition;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.RestaurantEntityExtraDetails;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.e f72940a;
    public final in.swiggy.android.listingkit.interfaces.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f72941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f72942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f72943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f72944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f72945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g f72946h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f72947i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f72948j;

    public b(in.swiggy.android.listingkit.interfaces.e eVar, in.swiggy.android.listingkit.interfaces.e eVar2, c cVar, String str, io.reactivex.internal.disposables.a aVar, boolean z, IFeatureFlags iFeatureFlags) {
        eVar.getClass();
        eVar2.getClass();
        str.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        this.f72940a = eVar;
        this.b = eVar2;
        this.f72941c = str;
        this.f72942d = aVar;
        this.f72943e = z;
        this.f72944f = iFeatureFlags;
        this.f72947i = true;
        this.f72948j = LazyKt.lazy(new s(this, 17));
    }

    public static AnalyticsData d(AnalyticsData analyticsData, String str, String str2, String str3, Restaurant restaurant, HashMap map, DishGroupViewType dishGroupViewType) {
        Map<String, String> extraData;
        restaurant.getClass();
        dishGroupViewType.getClass();
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        if (str == null) {
            str = "null";
        }
        if (str2 == null) {
            str2 = "null";
        }
        if (str3 == null) {
            str3 = "null";
        }
        aVar.getClass();
        HashMap mapM = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.m(str, str2, str3);
        coil3.svg.internal.a.g(restaurant, mapM);
        Map mapC = map;
        if (map == null) {
            mapC = p0.c();
        }
        mapM.putAll(mapC);
        if (dishGroupViewType == DishGroupViewType.DISH_GROUP_VIEW_TYPE_BIG_CARD) {
            mapM.put("display_type", "BIG_CARD");
        }
        if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
            mapM.putAll(extraData);
        }
        if (analyticsData != null) {
            return analyticsData.copyWithExtraParams(mapM);
        }
        return null;
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(RestaurantEntity.class), q.a(in.swiggy.android.tejas.feature.listing.rdg.model.a.class), q.a(RIGEntity.class)});
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        in.swiggy.android.mvvm.base.a xVar;
        AnalyticsData analyticsDataCopyWithExtraParams;
        WidgetVariant widgetVariant;
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        AnalyticsData analyticsData = (AnalyticsData) this.f72940a.a(i2, listingCardEntity);
        in.swiggy.android.listingkit.interfaces.e eVar = this.b;
        in.swiggy.android.analytics.attribution.b bVar = (in.swiggy.android.analytics.attribution.b) eVar.a(i2, listingCardEntity);
        if (listingCardEntity instanceof RestaurantEntity) {
            f fVarA = q.a(in.swiggy.android.listingkit.interfaces.a.class);
            f fVarA2 = q.a(in.swiggy.android.widget.rxcards.kit.contracts.e.class);
            int size = i2 + 1;
            if (list.size() <= size) {
                size = list.size();
            }
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                if (fVarA.g(list.get(i4)) && !fVarA2.g(list.get(i4))) {
                    i3++;
                }
            }
            int i5 = i3 + 1;
            if (analyticsData != null) {
                Integer position = analyticsData.getPosition();
                if (position == null) {
                    position = Integer.valueOf(i5);
                }
                analyticsData.setPosition(position);
            }
            RestaurantEntity restaurantEntity = (RestaurantEntity) listingCardEntity;
            restaurantEntity.setAnalyticsData(analyticsData);
            boolean z = restaurantEntity.getData() != null && restaurantEntity.getData().t();
            RestaurantEntityExtraDetails restaurantEntityExtraDetails = new RestaurantEntityExtraDetails(this.f72947i && z);
            in.swiggy.android.analytics.attribution.b bVar2 = (in.swiggy.android.analytics.attribution.b) eVar.a(i2, listingCardEntity);
            if (map == null || (widgetVariant = (WidgetVariant) map.get(q.a(RestaurantEntity.class))) == null) {
                widgetVariant = WidgetVariant.DEFAULT;
            }
            p pVarG = g(restaurantEntity, analyticsData, bVar2, widgetVariant, restaurantEntityExtraDetails, null);
            pVarG.T0();
            if (z) {
                this.f72947i = false;
            }
            return pVarG;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.rdg.model.a) {
            if (analyticsData != null) {
                analyticsData.setPosition(Integer.valueOf(i2 + 1));
            }
            in.swiggy.android.tejas.feature.listing.rdg.model.a aVar = (in.swiggy.android.tejas.feature.listing.rdg.model.a) listingCardEntity;
            RequestContextMetadata contextMetadata = aVar.getContextMetadata();
            String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
            String widgetId = aVar.getWidgetId();
            if (analyticsData != null) {
                if (requestId == null) {
                    requestId = "null";
                }
                Pair pair = new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId);
                if (widgetId == null) {
                    widgetId = "null";
                }
                LinkedHashMap linkedHashMapI = p0.i(pair, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, widgetId));
                linkedHashMapI.putAll(map2 != null ? map2 : p0.c());
                linkedHashMapI.putAll(p0.c());
                analyticsDataCopyWithExtraParams = analyticsData.copyWithExtraParams(linkedHashMapI);
            } else {
                analyticsDataCopyWithExtraParams = null;
            }
            aVar.setAnalyticsData(analyticsDataCopyWithExtraParams);
            if (aVar.a().c() == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING || aVar.a().c() == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD || aVar.a().c() == WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_BOLD_V2) {
                AnalyticsData analyticsData2 = aVar.getAnalyticsData();
                String strValueOf = String.valueOf(i2);
                String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
                Object obj = e().get();
                obj.getClass();
                return new l(aVar, analyticsData2, this.f72942d, strValueOf, bVar, screenName, map2, (in.swiggy.android.widget.grid.rxcards.dependencies.a) obj);
            }
            if (aVar.a().c() != WidgetType.WIDGET_TYPE_DISH_FIRST_TOING_V2) {
                AnalyticsData analyticsData3 = aVar.getAnalyticsData();
                String strValueOf2 = String.valueOf(i2);
                Object obj2 = e().get();
                obj2.getClass();
                return new j(aVar, analyticsData3, this.f72942d, strValueOf2, bVar, map2, (in.swiggy.android.widget.grid.rxcards.dependencies.a) obj2);
            }
            AnalyticsData analyticsData4 = aVar.getAnalyticsData();
            String strValueOf3 = String.valueOf(i2);
            String screenName2 = analyticsData != null ? analyticsData.getScreenName() : null;
            Object obj3 = e().get();
            obj3.getClass();
            in.swiggy.android.widget.grid.rxcards.dependencies.a aVar2 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) obj3;
            g gVar = this.f72946h;
            if (gVar != null) {
                return new n(aVar, analyticsData4, this.f72942d, strValueOf3, bVar, screenName2, map2, aVar2, gVar);
            }
            Intrinsics.l("dynamicWidgetBadgeProvider");
            throw null;
        }
        if (!(listingCardEntity instanceof RIGEntity)) {
            return null;
        }
        RIGEntity rIGEntity = (RIGEntity) listingCardEntity;
        AnalyticsData restaurantAnalyticsData = rIGEntity.getData().getRestaurantAnalyticsData();
        if (restaurantAnalyticsData != null) {
            restaurantAnalyticsData.setPosition(Integer.valueOf(i2 + 1));
        }
        if (rIGEntity.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_TOING) {
            AnalyticsData restaurantAnalyticsData2 = rIGEntity.getData().getRestaurantAnalyticsData();
            RequestContextMetadata contextMetadata2 = rIGEntity.getContextMetadata();
            String requestId2 = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
            String widgetId2 = rIGEntity.getWidgetId();
            FeaturedSection featuredSection = rIGEntity.getData().getRestaurant().featuredSectionInfo;
            AnalyticsData analyticsDataD = d(restaurantAnalyticsData2, requestId2, widgetId2, featuredSection != null ? featuredSection.getSectionTitle() : null, rIGEntity.getData().getRestaurant(), map2, DishGroupViewType.DISH_GROUP_VIEW_TYPE_DEFAULT);
            Object obj4 = e().get();
            obj4.getClass();
            xVar = new t(rIGEntity, analyticsDataD, bVar, this.f72942d, (in.swiggy.android.widget.grid.rxcards.dependencies.a) obj4, this.f72943e, f());
        } else {
            if (rIGEntity.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_TOING_V2) {
                AnalyticsData restaurantAnalyticsData3 = rIGEntity.getData().getRestaurantAnalyticsData();
                RequestContextMetadata contextMetadata3 = rIGEntity.getContextMetadata();
                String requestId3 = contextMetadata3 != null ? contextMetadata3.getRequestId() : null;
                String widgetId3 = rIGEntity.getWidgetId();
                FeaturedSection featuredSection2 = rIGEntity.getData().getRestaurant().featuredSectionInfo;
                AnalyticsData analyticsDataD2 = d(restaurantAnalyticsData3, requestId3, widgetId3, featuredSection2 != null ? featuredSection2.getSectionTitle() : null, rIGEntity.getData().getRestaurant(), map2, DishGroupViewType.DISH_GROUP_VIEW_TYPE_DEFAULT);
                Object obj5 = e().get();
                obj5.getClass();
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = (in.swiggy.android.widget.grid.rxcards.dependencies.a) obj5;
                boolean zF = f();
                g gVar2 = this.f72946h;
                if (gVar2 != null) {
                    return new u(rIGEntity, analyticsDataD2, bVar, this.f72942d, aVar3, this.f72943e, zF, gVar2);
                }
                Intrinsics.l("dynamicWidgetBadgeProvider");
                throw null;
            }
            if (rIGEntity.getData().getDishGroupViewType() != DishGroupViewType.DISH_GROUP_VIEW_TYPE_BIG_CARD) {
                if (rIGEntity.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_WITHOUT_THUMBNAIL || rIGEntity.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_ENLARGED_WITHOUT_THUMBNAIL) {
                    AnalyticsData restaurantAnalyticsData4 = rIGEntity.getData().getRestaurantAnalyticsData();
                    RequestContextMetadata contextMetadata4 = rIGEntity.getContextMetadata();
                    String requestId4 = contextMetadata4 != null ? contextMetadata4.getRequestId() : null;
                    String widgetId4 = rIGEntity.getWidgetId();
                    FeaturedSection featuredSection3 = rIGEntity.getData().getRestaurant().featuredSectionInfo;
                    AnalyticsData analyticsDataD3 = d(restaurantAnalyticsData4, requestId4, widgetId4, featuredSection3 != null ? featuredSection3.getSectionTitle() : null, rIGEntity.getData().getRestaurant(), map2, DishGroupViewType.DISH_GROUP_VIEW_TYPE_DEFAULT);
                    Object obj6 = e().get();
                    obj6.getClass();
                    return new in.swiggy.android.widget.rxcards.viewmodels.rig.s(rIGEntity, analyticsDataD3, bVar, this.f72942d, (in.swiggy.android.widget.grid.rxcards.dependencies.a) obj6, this.f72943e, rIGEntity.getData().getDishGroupViewType(), f());
                }
                if (rIGEntity.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_WITH_THUMBNAIL || rIGEntity.getData().getDishGroupViewType() == DishGroupViewType.DISH_GROUP_VIEW_TYPE_ENLARGED_WITH_THUMBNAIL) {
                    AnalyticsData restaurantAnalyticsData5 = rIGEntity.getData().getRestaurantAnalyticsData();
                    RequestContextMetadata contextMetadata5 = rIGEntity.getContextMetadata();
                    String requestId5 = contextMetadata5 != null ? contextMetadata5.getRequestId() : null;
                    String widgetId5 = rIGEntity.getWidgetId();
                    FeaturedSection featuredSection4 = rIGEntity.getData().getRestaurant().featuredSectionInfo;
                    AnalyticsData analyticsDataD4 = d(restaurantAnalyticsData5, requestId5, widgetId5, featuredSection4 != null ? featuredSection4.getSectionTitle() : null, rIGEntity.getData().getRestaurant(), map2, DishGroupViewType.DISH_GROUP_VIEW_TYPE_DEFAULT);
                    Object obj7 = e().get();
                    obj7.getClass();
                    return new w(rIGEntity, analyticsDataD4, bVar, this.f72942d, (in.swiggy.android.widget.grid.rxcards.dependencies.a) obj7, this.f72943e, rIGEntity.getData().getDishGroupViewType(), f(), 16);
                }
                AnalyticsData restaurantAnalyticsData6 = rIGEntity.getData().getRestaurantAnalyticsData();
                RequestContextMetadata contextMetadata6 = rIGEntity.getContextMetadata();
                String requestId6 = contextMetadata6 != null ? contextMetadata6.getRequestId() : null;
                String widgetId6 = rIGEntity.getWidgetId();
                FeaturedSection featuredSection5 = rIGEntity.getData().getRestaurant().featuredSectionInfo;
                AnalyticsData analyticsDataD5 = d(restaurantAnalyticsData6, requestId6, widgetId6, featuredSection5 != null ? featuredSection5.getSectionTitle() : null, rIGEntity.getData().getRestaurant(), map2, DishGroupViewType.DISH_GROUP_VIEW_TYPE_DEFAULT);
                Object obj8 = e().get();
                obj8.getClass();
                return new r(rIGEntity, analyticsDataD5, bVar, this.f72942d, null, (in.swiggy.android.widget.grid.rxcards.dependencies.a) obj8, this.f72943e, f(), businessLine, 208);
            }
            AnalyticsData restaurantAnalyticsData7 = rIGEntity.getData().getRestaurantAnalyticsData();
            RequestContextMetadata contextMetadata7 = rIGEntity.getContextMetadata();
            String requestId7 = contextMetadata7 != null ? contextMetadata7.getRequestId() : null;
            String widgetId7 = rIGEntity.getWidgetId();
            FeaturedSection featuredSection6 = rIGEntity.getData().getRestaurant().featuredSectionInfo;
            AnalyticsData analyticsDataD6 = d(restaurantAnalyticsData7, requestId7, widgetId7, featuredSection6 != null ? featuredSection6.getSectionTitle() : null, rIGEntity.getData().getRestaurant(), map2, rIGEntity.getData().getDishGroupViewType());
            RestaurantEntity restaurantEntity2 = new RestaurantEntity(rIGEntity.getData().getRestaurant(), analyticsDataD6, null, null, null, null, false, null, null, 508, null);
            Object obj9 = e().get();
            obj9.getClass();
            xVar = new in.swiggy.android.widget.rxcards.viewmodels.rig.x(rIGEntity, restaurantEntity2, analyticsDataD6, bVar, this.f72941c, (in.swiggy.android.widget.grid.rxcards.dependencies.a) obj9);
        }
        return xVar;
    }

    public final dagger.a e() {
        dagger.a aVar = this.f72945g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dependencies");
        throw null;
    }

    public final boolean f() {
        return ((Boolean) this.f72948j.getF87262a()).booleanValue();
    }

    public final p g(RestaurantEntity restaurantEntity, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, WidgetVariant widgetVariant, RestaurantEntityExtraDetails restaurantEntityExtraDetails, a aVar) {
        restaurantEntity.getClass();
        widgetVariant.getClass();
        if (aVar != null || restaurantEntity.getData().restaurantDisplayType == RestaurantDisplayType.BigCard || (restaurantEntity.getData().restaurantDisplayType == RestaurantDisplayType.WithoutPslaAndRating && widgetVariant == WidgetVariant.VARIANT_BIG_CARD)) {
            String str = this.f72941c;
            DotIndicatorPosition dotIndicatorPosition = Intrinsics.e(str, "explore") ? DotIndicatorPosition.Hidden : DotIndicatorPosition.TopCenter;
            Object obj = e().get();
            obj.getClass();
            return new in.swiggy.android.widget.rxcards.viewmodels.e(restaurantEntity, analyticsData, bVar, this.f72941c, (in.swiggy.android.widget.grid.rxcards.dependencies.a) obj, !Intrinsics.e(str, "explore"), dotIndicatorPosition, aVar != null ? aVar.f72939a : -1, aVar != null, aVar == null ? 16 : 0, 112);
        }
        g gVar = this.f72946h;
        if (gVar == null) {
            Intrinsics.l("dynamicWidgetBadgeProvider");
            throw null;
        }
        Object obj2 = e().get();
        obj2.getClass();
        p pVar = new p(restaurantEntity, analyticsData, bVar, this.f72941c, null, false, 0L, restaurantEntityExtraDetails, gVar, (in.swiggy.android.widget.grid.rxcards.dependencies.a) obj2, 368);
        pVar.k2 = this.f72943e;
        return pVar;
    }
}
