package in.swiggy.android.menupage.factories;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.menu.header.h0;
import in.swiggy.android.menu.header.l0;
import in.swiggy.android.menu.header.t0;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.menupage.widgetviewmodel.k;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menu.header.model.ViewType;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.grouporder.m;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.viewmodelfactoryutils.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.b f56252a;
    public final h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.b f56253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.b f56254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.b f56255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.b f56256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final m f56257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.grouporder.a f56258h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.grouporder.analytics.a f56259i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f56260j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final FlowContext f56261k;

    public e(in.swiggy.android.listingkit.interfaces.e eVar, dagger.b bVar, h1 h1Var, dagger.b bVar2, dagger.b bVar3, dagger.b bVar4, dagger.b bVar5, m mVar, in.swiggy.grouporder.a aVar, in.swiggy.grouporder.analytics.a aVar2, io.reactivex.internal.disposables.a aVar3, FlowContext flowContext) {
        eVar.getClass();
        bVar.getClass();
        h1Var.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        bVar5.getClass();
        mVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f56252a = bVar;
        this.b = h1Var;
        this.f56253c = bVar2;
        this.f56254d = bVar3;
        this.f56255e = bVar4;
        this.f56256f = bVar5;
        this.f56257g = mVar;
        this.f56258h = aVar;
        this.f56259i = aVar2;
        this.f56260j = aVar3;
        this.f56261k = flowContext;
    }

    @Override // in.swiggy.android.viewmodelfactoryutils.e
    public final Set a() {
        return x.U(new kotlin.reflect.c[]{q.a(in.swiggy.android.tejas.feature.menu.header.model.d.class), q.a(RestaurantEntity.class), q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class), q.a(in.swiggy.android.tejas.feature.menu.filter.model.b.class)});
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00db, code lost:
    
        if ((r23 != null ? (in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant) r23.get(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity.class)) : null) == in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant.VARIANT_V3_BRAND_PAGES) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01cc, code lost:
    
        if ((r23 != null ? (in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant) r23.get(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class)) : null) == in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant.VARIANT_V3_BRAND_PAGES) goto L98;
     */
    @Override // in.swiggy.android.viewmodelfactoryutils.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final in.swiggy.android.mvvm.base.a c(int i2, ListingCardEntity listingCardEntity, List list, HashMap map, BusinessLine businessLine, Function0 function0, HashMap map2) {
        String requestId;
        String requestId2;
        RestaurantEntity restaurantEntity;
        Restaurant data;
        AnalyticsData analyticsDataCopyWithExtraParams;
        String requestId3;
        RestaurantEntity restaurantEntity2;
        Restaurant data2;
        WidgetVariant widgetVariant;
        String requestId4;
        listingCardEntity.getClass();
        list.getClass();
        businessLine.getClass();
        boolean z = listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.filter.model.b;
        String str = "null";
        AnalyticsData analyticsDataCopyWithExtraParams2 = null;
        h1 h1Var = this.b;
        if (z) {
            if (map == null || (widgetVariant = (WidgetVariant) map.get(q.a(FilterUiType.class))) == null) {
                widgetVariant = WidgetVariant.DEFAULT;
            }
            boolean z2 = widgetVariant == WidgetVariant.VARIANT_NEW_FILTERS;
            in.swiggy.android.tejas.feature.menu.filter.model.b bVar = (in.swiggy.android.tejas.feature.menu.filter.model.b) listingCardEntity;
            AnalyticsData analyticsData = bVar.getAnalyticsData();
            if (analyticsData != null) {
                RequestContextMetadata contextMetadata = bVar.getContextMetadata();
                if (contextMetadata != null && (requestId4 = contextMetadata.getRequestId()) != null) {
                    str = requestId4;
                }
                analyticsDataCopyWithExtraParams2 = analyticsData.copyWithExtraParams(str, bVar.getWidgetId());
            }
            k kVar = new k(analyticsDataCopyWithExtraParams2, bVar, h1Var.a(), z2 ? FilterUiType.New : FilterUiType.Old);
            this.f56256f.injectMembers(kVar);
            return kVar;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.header.model.d) {
            in.swiggy.android.menu.category.h hVar = new in.swiggy.android.menu.category.h(((in.swiggy.android.tejas.feature.menu.header.model.d) listingCardEntity).a(), null, false, false, null, null, null, 510);
            this.f56252a.injectMembers(hVar);
            return hVar;
        }
        boolean z3 = listingCardEntity instanceof RestaurantEntity;
        in.swiggy.grouporder.analytics.a aVar = this.f56259i;
        in.swiggy.grouporder.a aVar2 = this.f56258h;
        m mVar = this.f56257g;
        io.reactivex.internal.disposables.a aVar3 = this.f56260j;
        if (z3) {
            RestaurantEntity restaurantEntity3 = (RestaurantEntity) listingCardEntity;
            h1Var.getClass();
            h1Var.f56068f = true;
            h1Var.f56064a = restaurantEntity3;
            Relevance relevance = listingCardEntity.getRelevance();
            if (relevance != null && (restaurantEntity2 = h1Var.f56064a) != null && (data2 = restaurantEntity2.getData()) != null) {
                data2.relevance = relevance;
            }
            aVar3.getClass();
            mVar.getClass();
            aVar2.getClass();
            aVar.getClass();
            WidgetVariant widgetVariant2 = map != null ? (WidgetVariant) map.get(q.a(RestaurantEntity.class)) : null;
            WidgetVariant widgetVariant3 = WidgetVariant.VARIANT_V3;
            if (widgetVariant2 != widgetVariant3) {
            }
            AnalyticsData analyticsData2 = restaurantEntity3.getAnalyticsData();
            if (analyticsData2 != null) {
                RequestContextMetadata contextMetadata2 = restaurantEntity3.getContextMetadata();
                if (contextMetadata2 != null && (requestId3 = contextMetadata2.getRequestId()) != null) {
                    str = requestId3;
                }
                analyticsDataCopyWithExtraParams = analyticsData2.copyWithExtraParams(str, restaurantEntity3.getWidgetId());
            } else {
                analyticsDataCopyWithExtraParams = null;
            }
            WidgetVariant widgetVariant4 = (WidgetVariant) map.get(q.a(RestaurantEntity.class));
            h0 h0Var = new h0(analyticsDataCopyWithExtraParams, restaurantEntity3, aVar3, widgetVariant4 == null ? widgetVariant3 : widgetVariant4, mVar, aVar2, aVar, this.f56261k);
            this.f56253c.injectMembers(h0Var);
            h0Var.r2.f(com.facebook.appevents.f.b);
            h0Var.T1.f(true);
            MenuType menuType = h0Var.f55884l.menuType;
            MenuType menuType2 = MenuType.HOMESTYLE_FOOD;
            ObservableBoolean observableBoolean = h0Var.C1;
            ObservableBoolean observableBoolean2 = h0Var.y1;
            if (menuType == menuType2) {
                observableBoolean2.f(true);
                observableBoolean.f(true);
                return h0Var;
            }
            in.swiggy.android.repositories.interfaces.b bVar2 = h0Var.p;
            if (bVar2 == null) {
                Intrinsics.l("xpExperimentContext");
                throw null;
            }
            observableBoolean2.f(!((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("menu_header_ntr_rtr", "v3").equals("v3"));
            in.swiggy.android.repositories.interfaces.b bVar3 = h0Var.p;
            if (bVar3 != null) {
                observableBoolean.f(((in.swiggy.android.repositories.saveablecontexts.h) bVar3).b("menu_header_ntr_rtr", "v3").equals("v1"));
                return h0Var;
            }
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.header.model.f) {
            in.swiggy.android.tejas.feature.menu.header.model.f fVar = (in.swiggy.android.tejas.feature.menu.header.model.f) listingCardEntity;
            RestaurantEntity restaurantEntityE = fVar.a().e();
            h1Var.getClass();
            restaurantEntityE.getClass();
            h1Var.f56068f = true;
            h1Var.f56064a = restaurantEntityE;
            Relevance relevance2 = listingCardEntity.getRelevance();
            if (relevance2 != null && (restaurantEntity = h1Var.f56064a) != null && (data = restaurantEntity.getData()) != null) {
                data.relevance = relevance2;
            }
            aVar3.getClass();
            mVar.getClass();
            aVar2.getClass();
            aVar.getClass();
            WidgetVariant widgetVariant5 = map != null ? (WidgetVariant) map.get(q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class)) : null;
            WidgetVariant widgetVariant6 = WidgetVariant.VARIANT_V3;
            if (widgetVariant5 != widgetVariant6) {
            }
            ViewType viewTypeF = fVar.a().f();
            ViewType viewType = ViewType.VIEW_TYPE_TOING;
            FlowContext flowContext = this.f56261k;
            if (viewTypeF == viewType) {
                AnalyticsData analyticsData3 = fVar.getAnalyticsData();
                if (analyticsData3 != null) {
                    RequestContextMetadata contextMetadata3 = fVar.getContextMetadata();
                    if (contextMetadata3 != null && (requestId2 = contextMetadata3.getRequestId()) != null) {
                        str = requestId2;
                    }
                    analyticsDataCopyWithExtraParams2 = analyticsData3.copyWithExtraParams(str, fVar.getWidgetId());
                }
                RestaurantEntity restaurantEntityE2 = fVar.a().e();
                WidgetVariant widgetVariant7 = (WidgetVariant) map.get(q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class));
                t0 t0Var = new t0(analyticsDataCopyWithExtraParams2, restaurantEntityE2, aVar3, widgetVariant7 == null ? widgetVariant6 : widgetVariant7, mVar, aVar2, aVar, fVar, flowContext != null);
                this.f56255e.injectMembers(t0Var);
                t0Var.k4();
                return t0Var;
            }
            AnalyticsData analyticsData4 = fVar.getAnalyticsData();
            if (analyticsData4 != null) {
                RequestContextMetadata contextMetadata4 = fVar.getContextMetadata();
                if (contextMetadata4 != null && (requestId = contextMetadata4.getRequestId()) != null) {
                    str = requestId;
                }
                analyticsDataCopyWithExtraParams2 = analyticsData4.copyWithExtraParams(str, fVar.getWidgetId());
            }
            RestaurantEntity restaurantEntityE3 = fVar.a().e();
            WidgetVariant widgetVariant8 = (WidgetVariant) map.get(q.a(in.swiggy.android.tejas.feature.menu.header.model.f.class));
            l0 l0Var = new l0(analyticsDataCopyWithExtraParams2, restaurantEntityE3, aVar3, widgetVariant8 == null ? widgetVariant6 : widgetVariant8, mVar, aVar2, aVar, fVar, flowContext != null);
            this.f56254d.injectMembers(l0Var);
            l0Var.k4();
            return l0Var;
        }
        return null;
    }
}
