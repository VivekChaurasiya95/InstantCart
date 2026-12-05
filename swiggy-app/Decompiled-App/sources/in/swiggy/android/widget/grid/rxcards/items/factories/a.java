package in.swiggy.android.widget.grid.rxcards.items.factories;

import android.content.SharedPreferences;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneLogo;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.rig.compose.p0;
import in.swiggy.android.widget.rxcards.viewmodels.f;
import in.swiggy.android.widget.rxcards.viewmodels.h;
import io.reactivex.android.schedulers.e;
import io.reactivex.s;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72993a;
    public in.swiggy.android.widget.grid.rxcards.dependencies.a b;

    public /* synthetic */ a(int i2) {
        this.f72993a = i2;
    }

    public final in.swiggy.android.widget.commons.d a(RestaurantEntity restaurantEntity, int i2, in.swiggy.android.widget.grid.rxcards.items.similar.a aVar) {
        LayoutAlignment layoutAlignment;
        boolean z;
        SwiggyOneInfo swiggyOneInfo;
        SwiggyOneLogo logoCtx;
        switch (this.f72993a) {
            case 0:
                restaurantEntity.getClass();
                in.swiggy.android.widget.grid.rxcards.similar.b bVar = aVar.f73013f;
                GridSimilarRestaurantSection gridSimilarRestaurantSection = aVar.f73009a;
                int i3 = aVar.f73010c;
                if (i3 <= 0) {
                    i3 = bVar.f73031l;
                }
                int i4 = aVar.f73011d;
                if (i4 <= 0) {
                    i4 = bVar.f73032m;
                }
                FavouriteItemStyle favouriteItemStyle = gridSimilarRestaurantSection.getFavouriteItemStyle();
                if (favouriteItemStyle == null || (layoutAlignment = favouriteItemStyle.getLayoutAlignment()) == null) {
                    layoutAlignment = bVar.o;
                }
                LayoutAlignment layoutAlignment2 = layoutAlignment;
                Iterator<T> it = bVar.f73021a.getInfo().iterator();
                int i5 = 0;
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            a0.p();
                            throw null;
                        }
                        Restaurant data = ((RestaurantEntity) next).getData();
                        String logo = (data == null || (swiggyOneInfo = data.swiggyOneInfo) == null || (logoCtx = swiggyOneInfo.getLogoCtx()) == null) ? null : logoCtx.getLogo();
                        if (logo == null || logo.length() == 0) {
                            i5 = i6;
                        } else {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                String str = aVar.f73014g;
                in.swiggy.android.commons.utils.contextservice.c cVar = bVar.f73025f;
                k kVar = bVar.f73026g;
                in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f73027h;
                SharedPreferences sharedPreferences = bVar.s;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                in.swiggy.android.repositories.interfaces.b bVar2 = bVar.r;
                if (bVar2 == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                IFeatureFlags iFeatureFlags = bVar.w;
                if (iFeatureFlags == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                String str2 = aVar.b;
                kotlin.jvm.functions.c cVar2 = bVar.f73028i;
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar3 = bVar.t;
                if (bVar3 == null) {
                    Intrinsics.l("iPageSkeletonDataManager");
                    throw null;
                }
                i iVar = bVar.v;
                if (iVar == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                j jVar = bVar.u;
                if (jVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                String collectionId = gridSimilarRestaurantSection.getCollectionId();
                FavouriteItemStyle favouriteItemStyle2 = gridSimilarRestaurantSection.getFavouriteItemStyle();
                boolean adaptive = favouriteItemStyle2 != null ? favouriteItemStyle2.getAdaptive() : false;
                WidgetTheme widgetTheme = bVar.f73024e.getWidgetTheme();
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar3 = this.b;
                if (aVar3 != null) {
                    return new in.swiggy.android.widget.rxcards.viewmodels.item.d(restaurantEntity, Integer.valueOf(i3), Integer.valueOf(i4), layoutAlignment2, null, str, i2, cVar, kVar, aVar2, sharedPreferences, bVar2, iFeatureFlags, str2, z, bVar3, iVar, jVar, "", collectionId, adaptive, widgetTheme, cVar2, aVar3);
                }
                Intrinsics.l("dependencies");
                throw null;
            default:
                restaurantEntity.getClass();
                in.swiggy.android.widget.grid.rxcards.similar.b bVar4 = aVar.f73013f;
                GridSimilarRestaurantSection gridSimilarRestaurantSection2 = aVar.f73009a;
                GridLayout gridLayout = bVar4.f73024e;
                String str3 = aVar.f73014g;
                String str4 = aVar.b;
                String collectionId2 = gridSimilarRestaurantSection2.getCollectionId();
                in.swiggy.android.analytics.interfaces.a aVar4 = bVar4.f73027h;
                kotlin.jvm.functions.c cVar3 = bVar4.f73028i;
                String strB = bVar4.b(restaurantEntity);
                k kVar2 = bVar4.f73026g;
                String anchorTheme = gridSimilarRestaurantSection2.getAnchorTheme();
                String str5 = bVar4.f73029j;
                String str6 = (x.x(str5, "landing-page-", false) || "ux4-home-page".equals(str5) || "new-fusion-landing".equals(str5) || "ux4-home-page".equals(str5) || "food-page".equals(str5)) ? "similar_rest_widget" : null;
                if (bVar4.f73021a.getWidgetType() == WidgetType.WIDGET_TYPE_BYO) {
                    str6 = "byo_widget";
                }
                if (str6 == null || str6.length() == 0) {
                    str6 = bVar4.b;
                }
                String str7 = str6;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                String requestId = gridSimilarRestaurantSection2.getRequestId();
                String widgetId = gridSimilarRestaurantSection2.getWidgetId();
                Restaurant data2 = restaurantEntity.getData();
                data2.getClass();
                String strL = x0.l("PH", String.valueOf(h0.T(data2) || data2.pocketHeroMenuPopup != null), in.swiggy.android.tejas.commons.utils.a.a());
                Restaurant data3 = restaurantEntity.getData();
                aVar5.getClass();
                HashMap mapJ = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.j(requestId, widgetId, strL, data3);
                in.swiggy.android.widget.grid.rxcards.b.a(mapJ, bVar4.f73030k);
                WidgetType expectedWidgetType = gridSimilarRestaurantSection2.getExpectedWidgetType();
                int size = gridSimilarRestaurantSection2.getInfo().size();
                WidgetTheme widgetTheme2 = gridLayout.getWidgetTheme();
                boolean isCached = gridSimilarRestaurantSection2.getIsCached();
                in.swiggy.android.widget.grid.rxcards.dependencies.a aVar6 = this.b;
                if (aVar6 == null) {
                    Intrinsics.l("dependencies");
                    throw null;
                }
                in.swiggy.android.widget.rxcards.viewmodels.j jVar2 = new in.swiggy.android.widget.rxcards.viewmodels.j(restaurantEntity, collectionId2, aVar4, cVar3, strB, i2, kVar2, anchorTheme, str4, str7, mapJ, expectedWidgetType, size, widgetTheme2, str3, isCached, aVar6);
                jVar2.P0();
                in.swiggy.android.widget.restaurant.commons.services.i iVar2 = jVar2.A;
                io.reactivex.subjects.b bVar5 = iVar2.f77250j;
                s sVar = jVar2.R;
                io.reactivex.j jVarSubscribeOn = bVar5.subscribeOn(sVar);
                e eVar = jVar2.Q;
                io.reactivex.disposables.b bVarSubscribe = jVarSubscribeOn.observeOn(eVar).subscribe(new h(0, new f(jVar2, 0)), new h(1, new p0(8)));
                io.reactivex.internal.disposables.a aVar7 = jVar2.G;
                aVar7.b(bVarSubscribe);
                aVar7.b(iVar2.f77246f.subscribeOn(sVar).observeOn(eVar).subscribe(new h(2, new f(jVar2, 2)), new h(3, new p0(9))));
                jVar2.init();
                return jVar2;
        }
    }
}
