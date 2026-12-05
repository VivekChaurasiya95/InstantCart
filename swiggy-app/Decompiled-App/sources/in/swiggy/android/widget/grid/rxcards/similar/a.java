package in.swiggy.android.widget.grid.rxcards.similar;

import com.facebook.appevents.j;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dynamicwidget.common.theme.d;
import in.swiggy.android.mvvm.h;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.grid.rxcards.RxWidgetType;
import in.swiggy.android.widget.instamart.grid.viewModel.section.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.gridsectionfactory.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73017a = 0;
    public dagger.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f73018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f73019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f73020e;

    public a(d dVar, h hVar, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar, dagger.b bVar) {
        aVar.getClass();
        bVar.getClass();
        this.f73018c = dVar;
        this.f73019d = hVar;
        this.f73020e = aVar;
        this.b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:118:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:120:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:125:0x032b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0331  */
    /* JADX WARN: Code duplicated, block: B:148:0x0339 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x0334 A[SYNTHETIC] */
    @Override // in.swiggy.android.gridsectionfactory.interfaces.a
    public final in.swiggy.android.widget.commons.grid.a a(GridWidgetItem gridWidgetItem, in.swiggy.android.gridsectionfactory.models.a aVar, MapBuilder mapBuilder) throws Throwable {
        ArrayList arrayList;
        Iterator it;
        int i2;
        Object next;
        int i3;
        Map map;
        in.swiggy.android.widget.commons.d dVarA;
        in.swiggy.android.widget.grid.rxcards.items.factories.a aVar2;
        String impressionObjectName;
        String clickObjectName;
        String requestId;
        Throwable th;
        ArrayList arrayList2;
        Object objA;
        in.swiggy.android.widget.grid.rxcards.items.factories.a aVar3;
        ThemeType themeType;
        boolean z = true;
        Throwable th2 = null;
        switch (this.f73017a) {
            case 0:
                gridWidgetItem.getClass();
                if (!(gridWidgetItem instanceof GridSimilarRestaurantSection)) {
                    return null;
                }
                GridSimilarRestaurantSection gridSimilarRestaurantSection = (GridSimilarRestaurantSection) gridWidgetItem;
                String str = aVar.f51709a;
                String str2 = aVar.f51714g;
                int i4 = aVar.f51710c;
                GridLayout gridLayout = aVar.b;
                c cVar = (c) this.f73018c;
                if (cVar == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                k kVar = (k) this.f73019d;
                if (kVar == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) this.f73020e;
                if (aVar4 == null) {
                    Intrinsics.l("eventHandler");
                    throw null;
                }
                b bVar = new b(gridSimilarRestaurantSection, str, str2, i4, gridLayout, cVar, kVar, aVar4, aVar.f51716i, aVar.f51713f, aVar.u);
                dagger.b bVar2 = this.b;
                if (bVar2 == null) {
                    Intrinsics.l("gridSimilarRestaurantSectionViewModelV2MembersInjector");
                    throw null;
                }
                bVar2.injectMembers(bVar);
                FavouriteItemStyle favouriteItemStyle = gridSimilarRestaurantSection.getFavouriteItemStyle();
                boolean zE = Intrinsics.e(favouriteItemStyle != null ? Boolean.valueOf(favouriteItemStyle.getAdaptive()) : null, Boolean.TRUE);
                boolean z2 = false;
                String str3 = bVar.f73022c;
                ArrayList arrayList3 = bVar.p;
                if (zE) {
                    IFeatureFlags iFeatureFlags = bVar.w;
                    if (iFeatureFlags == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    if (j.O(iFeatureFlags.getValue("show_adaptive_tile"), false)) {
                        int i5 = 0;
                        for (Iterator it2 = gridSimilarRestaurantSection.getInfo().iterator(); it2.hasNext(); it2 = it2) {
                            Object next2 = it2.next();
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                Throwable th3 = th2;
                                a0.p();
                                throw th3;
                            }
                            RestaurantEntity restaurantEntity = (RestaurantEntity) next2;
                            FavouriteItemStyle favouriteItemStyle2 = gridSimilarRestaurantSection.getFavouriteItemStyle();
                            if (favouriteItemStyle2 != null) {
                                bVar.q = new in.swiggy.swiggy.mxn_kit.common.d(bVar.f73024e, favouriteItemStyle2.getWidth(), favouriteItemStyle2.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                                dagger.b bVar3 = bVar.y;
                                if (bVar3 == null) {
                                    Intrinsics.l("memberInjectorDimensionHelper");
                                    throw th2;
                                }
                                bVar3.injectMembers(bVar.c());
                                bVar.f73031l = bVar.c().e();
                                bVar.f73032m = bVar.c().d();
                                bVar.o = favouriteItemStyle2.getLayoutAlignment();
                            }
                            String str4 = restaurantEntity.getData().mId;
                            String strN = in.swiggy.android.widget.grid.meals.view.di.a.N(bVar.b(restaurantEntity), restaurantEntity.getData().isFavourite);
                            AnalyticsData analyticsData = restaurantEntity.getAnalyticsData();
                            if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
                                String str5 = restaurantEntity.getData().adTrackingID;
                                str5.getClass();
                                impressionObjectName = (StringsKt.T(str5) || StringsKt.K("impression-similar-restaurant-item", "-ad", z2)) ? "impression-similar-restaurant-item" : "impression-similar-restaurant-item-ad";
                            }
                            String str6 = impressionObjectName;
                            AnalyticsData analyticsData2 = restaurantEntity.getAnalyticsData();
                            if (analyticsData2 == null || (clickObjectName = analyticsData2.getClickObjectName()) == null) {
                                String str7 = restaurantEntity.getData().adTrackingID;
                                str7.getClass();
                                clickObjectName = (StringsKt.T(str7) || StringsKt.K("click-similar-restaurant-item", "-ad", z2)) ? "click-similar-restaurant-item" : "click-similar-restaurant-item-ad";
                            }
                            String str8 = clickObjectName;
                            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar5 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                            RequestContextMetadata contextMetadata = restaurantEntity.getContextMetadata();
                            if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                                requestId = str3;
                            }
                            Restaurant data = restaurantEntity.getData();
                            data.getClass();
                            boolean z3 = z2;
                            String strL = x0.l("PH", String.valueOf((h0.T(data) || data.pocketHeroMenuPopup != null) ? z : z3 ? 1 : 0), in.swiggy.android.tejas.commons.utils.a.a());
                            Restaurant data2 = restaurantEntity.getData();
                            aVar5.getClass();
                            HashMap mapJ = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.j(requestId, bVar.b, strL, data2);
                            in.swiggy.android.widget.grid.rxcards.b.a(mapJ, bVar.f73030k);
                            restaurantEntity.setAnalyticsData(new AnalyticsData(bVar.f73029j, str4, strN, str6, str8, Integer.valueOf(z3 ? 1 : 0), null, mapJ, 64, null));
                            Map map2 = bVar.x;
                            if (map2 == null || (aVar3 = (in.swiggy.android.widget.grid.rxcards.items.factories.a) map2.get(RxWidgetType.SIMILAR_CHICLET)) == null) {
                                th = th2;
                                arrayList2 = arrayList3;
                                objA = th;
                            } else {
                                th = th2;
                                arrayList2 = arrayList3;
                                objA = aVar3.a(restaurantEntity, i5, new in.swiggy.android.widget.grid.rxcards.items.similar.a(bVar.f73021a, bVar.f73029j, bVar.f73031l, bVar.f73032m, str3, bVar, bVar.b, bVar.f73023d, gridLayout.getColumns()));
                            }
                            if (objA != null) {
                                arrayList2.add(objA);
                            }
                            z2 = z3 ? 1 : 0;
                            arrayList3 = arrayList2;
                            i5 = i6;
                            th2 = th;
                            z = true;
                        }
                        bVar.n = b.e(arrayList3) * i4;
                    } else {
                        bVar.f73031l = kVar.n(g.dimen_96dp);
                        arrayList = new ArrayList();
                        it = gridSimilarRestaurantSection.getInfo().iterator();
                        i2 = 0;
                        while (it.hasNext()) {
                            next = it.next();
                            i3 = i2 + 1;
                            if (i2 >= 0) {
                                a0.p();
                                throw null;
                            }
                            RestaurantEntity restaurantEntity2 = (RestaurantEntity) next;
                            map = bVar.x;
                            if (map != null) {
                                dVarA = null;
                            } else {
                                dVarA = null;
                            }
                            if (dVarA != null) {
                                arrayList.add(dVarA);
                            }
                            it = it;
                            i2 = i3;
                        }
                        arrayList3.addAll(arrayList);
                        int iE = b.e(arrayList3) * i4;
                        bVar.n = iE;
                        bVar.f73032m = iE;
                    }
                } else {
                    bVar.f73031l = kVar.n(g.dimen_96dp);
                    arrayList = new ArrayList();
                    it = gridSimilarRestaurantSection.getInfo().iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        next = it.next();
                        i3 = i2 + 1;
                        if (i2 >= 0) {
                            a0.p();
                            throw null;
                        }
                        RestaurantEntity restaurantEntity3 = (RestaurantEntity) next;
                        map = bVar.x;
                        if (map != null || (aVar2 = (in.swiggy.android.widget.grid.rxcards.items.factories.a) map.get(RxWidgetType.RESTAURANT_COLLECTION)) == null) {
                            dVarA = null;
                        } else {
                            dVarA = aVar2.a(restaurantEntity3, i2, new in.swiggy.android.widget.grid.rxcards.items.similar.a(bVar.f73021a, bVar.f73029j, bVar.f73031l, bVar.f73032m, str3, bVar, bVar.b, bVar.f73023d, gridLayout.getColumns()));
                        }
                        if (dVarA != null) {
                            arrayList.add(dVarA);
                        }
                        it = it;
                        i2 = i3;
                    }
                    arrayList3.addAll(arrayList);
                    int iE2 = b.e(arrayList3) * i4;
                    bVar.n = iE2;
                    bVar.f73032m = iE2;
                }
                return bVar;
            default:
                ThemeInfo themeInfo = aVar.r;
                gridWidgetItem.getClass();
                if (!(gridWidgetItem instanceof in.swiggy.android.tejas.im.dynamicItemCard.a)) {
                    return null;
                }
                Object obj = mapBuilder.get("INSTAMART_CART_UPDATE_MANAGER");
                in.swiggy.android.imCart.listeners.k kVar2 = obj instanceof in.swiggy.android.imCart.listeners.k ? (in.swiggy.android.imCart.listeners.k) obj : null;
                if (kVar2 == null) {
                    return null;
                }
                Object obj2 = mapBuilder.get("INSTAMART_ACTION_EVENT");
                Function1 function1 = u.H(1, obj2) ? (Function1) obj2 : null;
                in.swiggy.android.dynamicwidget.common.theme.b bVarB = ((d) this.f73018c).b((themeInfo != null ? themeInfo.getThemeType() : null) == ThemeType.THEME_TYPE_DARK ? in.swiggy.android.dls.theme.ThemeType.INSTAMART_DARK : in.swiggy.android.dls.theme.ThemeType.INSTAMART_LIGHT);
                in.swiggy.android.tejas.im.dynamicItemCard.a aVar6 = (in.swiggy.android.tejas.im.dynamicItemCard.a) gridWidgetItem;
                Map map3 = aVar.f51718k;
                int i7 = aVar.f51710c;
                int i8 = aVar.f51711d;
                GridLayout gridLayout2 = aVar.b;
                kotlin.jvm.functions.d dVar = aVar.f51717j;
                String str9 = aVar.f51713f;
                int i9 = aVar.f51712e;
                String str10 = aVar.f51709a;
                String str11 = aVar.f51714g;
                h hVar = (h) this.f73019d;
                BusinessLine businessLine = aVar.f51715h;
                Function0 function0 = aVar.f51719l;
                HashMap map4 = aVar.n;
                in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar7 = (in.swiggy.android.widget.instamart.item.kit.dependencies.a) this.f73020e;
                if (themeInfo == null || (themeType = themeInfo.getThemeType()) == null) {
                    themeType = ThemeType.THEME_TYPE_LIGHT;
                }
                e eVar = new e(bVarB, aVar6, map3, i7, i8, gridLayout2, dVar, function1, str9, i9, str10, str11, hVar, businessLine, kVar2, function0, map4, aVar7, themeType, aVar.x, mapBuilder, this.b);
                eVar.b();
                return eVar;
        }
    }

    public /* synthetic */ a() {
    }
}
