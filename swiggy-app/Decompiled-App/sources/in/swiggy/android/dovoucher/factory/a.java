package in.swiggy.android.dovoucher.factory;

import android.content.SharedPreferences;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.assure.v1.x0;
import dagger.b;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dovoucher.viewmodels.f;
import in.swiggy.android.dovoucher.viewmodels.j;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DinersoneSectionType;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.LocationInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Category;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.CategoryType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferInfoV3;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferPresentationV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuInfoData;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.commons.d;
import in.swiggy.android.widget.grid.rxcards.RxWidgetType;
import in.swiggy.android.widget_item_dinersone_restaurant.c;
import in.swiggy.android.widget_item_dinersone_restaurant.n;
import in.swiggy.android.widget_item_dinersone_restaurant.q;
import in.swiggy.android.widget_item_dinersone_restaurant.r;
import in.swiggy.android.widget_item_dinersone_restaurant.t;
import in.swiggy.android.widget_item_dinersone_restaurant.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.gridsectionfactory.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47388a;
    public b b;

    public /* synthetic */ a(int i2) {
        this.f47388a = i2;
    }

    /* JADX WARN: Code duplicated, block: B:143:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:145:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:204:0x0729  */
    /* JADX WARN: Code duplicated, block: B:210:0x073f  */
    /* JADX WARN: Code duplicated, block: B:212:0x0747  */
    /* JADX WARN: Code duplicated, block: B:217:0x078b  */
    /* JADX WARN: Code duplicated, block: B:220:0x0793  */
    /* JADX WARN: Code duplicated, block: B:221:0x0797  */
    /* JADX WARN: Code duplicated, block: B:223:0x079b  */
    /* JADX WARN: Code duplicated, block: B:22:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:230:0x07b1 A[LOOP:5: B:228:0x07ab->B:230:0x07b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:233:0x07c8  */
    /* JADX WARN: Code duplicated, block: B:236:0x07d2 A[LOOP:6: B:234:0x07cc->B:236:0x07d2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:239:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:23:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:240:0x07f8  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:305:0x05c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x05bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x07a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x079e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0123  */
    /* JADX WARN: Code duplicated, block: B:41:0x015e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0169  */
    /* JADX WARN: Code duplicated, block: B:47:0x0185  */
    /* JADX WARN: Code duplicated, block: B:48:0x018a  */
    /* JADX WARN: Code duplicated, block: B:51:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:57:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:64:0x0207  */
    /* JADX WARN: Code duplicated, block: B:66:0x0210  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v109 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v55, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v67 */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r1v73 */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r25v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r34v2 */
    /* JADX WARN: Type inference failed for: r34v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r34v5 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.String] */
    @Override // in.swiggy.android.gridsectionfactory.interfaces.a
    public final in.swiggy.android.widget.commons.grid.a a(GridWidgetItem gridWidgetItem, in.swiggy.android.gridsectionfactory.models.a aVar, MapBuilder mapBuilder) {
        in.swiggy.android.mvvm.base.a jVar;
        Category category;
        Iterator it;
        int i2;
        int iMax;
        int i3;
        Integer num;
        int iIntValue;
        Object next;
        int i4;
        Map map;
        d dVarA;
        in.swiggy.android.widget.rxcards.viewmodels.a aVar2;
        in.swiggy.android.widget.grid.rxcards.items.factories.b bVar;
        int i5;
        String str;
        d dVarA2;
        in.swiggy.android.widget.grid.rxcards.items.factories.b bVar2;
        Object next2;
        int iN;
        int size;
        int i6;
        int i7;
        DinersoneRestaurantEntity dinersoneRestaurantEntity;
        DinersoneRestaurantType widgetType;
        DinersoneRestaurantType dinersoneRestaurantType;
        AnalyticsData analyticsData;
        String str2;
        AnalyticsData analyticsData2;
        int i8;
        String str3;
        LocalOfferInfoV3 offerInfoV3;
        ?? title;
        ?? r25;
        int i9;
        LocationInfo locationInfo;
        ?? distanceString;
        int i10;
        String adTrackingId;
        AnalyticsData analyticsData3;
        String str4;
        AnalyticsData analyticsData4;
        ?? extraData;
        DinersoneRestaurantEntity dinersoneRestaurantEntity2;
        String screenName;
        LocalOfferPresentationV2 vendorOffer;
        ?? r26;
        Map map2;
        ?? r1;
        in.swiggy.android.widget_grid_dinersone_restaurant.items.factories.a aVar3;
        c jVar2;
        Object obj;
        LocalOfferInfoV3 offerInfoV4;
        int i11 = 0;
        ?? r8 = 0;
        switch (this.f47388a) {
            case 0:
                gridWidgetItem.getClass();
                if (gridWidgetItem instanceof GridSkuCollectionsSection) {
                    Object obj2 = mapBuilder.get("MXN_INJECT_SERVICE");
                    e eVar = obj2 instanceof e ? (e) obj2 : null;
                    if (eVar != null) {
                        GridSkuCollectionsSection gridSkuCollectionsSection = (GridSkuCollectionsSection) gridWidgetItem;
                        GridLayout gridLayout = aVar.b;
                        BusinessLine businessLine = aVar.f51715h;
                        String str5 = aVar.f51713f;
                        in.swiggy.android.dovoucher.viewmodels.section.b bVar3 = new in.swiggy.android.dovoucher.viewmodels.section.b(gridSkuCollectionsSection, gridLayout, businessLine, str5, eVar);
                        b bVar4 = this.b;
                        if (bVar4 == null) {
                            Intrinsics.l("memberInjector");
                            throw null;
                        }
                        bVar4.injectMembers(bVar3);
                        FavouriteItemStyle style = gridSkuCollectionsSection.getStyle();
                        if (style != null) {
                            in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, style.getWidth(), style.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                            eVar.g(dVar);
                            bVar3.f47562d = dVar.e();
                            bVar3.f47563e = dVar.d();
                        }
                        for (SkuData skuData : gridSkuCollectionsSection.getSkuDataList()) {
                            SkuInfoData info = skuData.getInfo();
                            CategoryType categoryType = (info == null || (category = info.getCategory()) == null) ? null : category.getCategoryType();
                            int i12 = categoryType == null ? -1 : in.swiggy.android.dovoucher.viewmodels.section.a.f47559a[categoryType.ordinal()];
                            int i13 = bVar3.f47562d;
                            int i14 = bVar3.f47563e;
                            if (i12 == 1) {
                                jVar = new f(skuData, i13, i14, str5);
                                b bVar5 = bVar3.b;
                                if (bVar5 == null) {
                                    Intrinsics.l("dineCashVoucherCardViewModelMembersInjector");
                                    throw null;
                                }
                                bVar5.injectMembers(jVar);
                            } else {
                                jVar = new j(skuData, i13, i14, str5);
                                b bVar6 = bVar3.f47560a;
                                if (bVar6 == null) {
                                    Intrinsics.l("voucherCardViewModelMembersInjector");
                                    throw null;
                                }
                                bVar6.injectMembers(jVar);
                            }
                            jVar.init();
                            bVar3.f47561c.add(jVar);
                        }
                        return bVar3;
                    }
                }
                return null;
            case 1:
                gridWidgetItem.getClass();
                if (!(gridWidgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.restaurants.a)) {
                    return null;
                }
                in.swiggy.android.tejas.feature.home.grid.model.restaurants.a aVar4 = (in.swiggy.android.tejas.feature.home.grid.model.restaurants.a) gridWidgetItem;
                String collectionId = aVar4.getCollectionId();
                GridLayout gridLayout2 = aVar.b;
                int i15 = aVar.f51710c;
                int i16 = aVar.f51711d;
                in.swiggy.android.widget.grid.rxcards.a aVar5 = new in.swiggy.android.widget.grid.rxcards.a(aVar4, collectionId, gridLayout2, i15, i16, aVar.f51716i, aVar.f51713f, aVar4.getTheme(), aVar.f51714g, aVar.f51709a);
                b bVar7 = this.b;
                if (bVar7 == null) {
                    Intrinsics.l("memberInjector");
                    throw null;
                }
                bVar7.injectMembers(aVar5);
                ArrayList<d> arrayList = new ArrayList();
                FavouriteItemStyle favouriteItemStyle = aVar4.getFavouriteItemStyle();
                boolean zE = Intrinsics.e(favouriteItemStyle != null ? Boolean.valueOf(favouriteItemStyle.getAdaptive()) : null, Boolean.TRUE);
                String str6 = aVar5.f72921i;
                List list = aVar5.B;
                ArrayList<d> arrayList2 = aVar5.z;
                if (zE) {
                    IFeatureFlags iFeatureFlags = aVar5.w;
                    if (iFeatureFlags == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    if (com.facebook.appevents.j.O(iFeatureFlags.getValue("show_adaptive_tile"), false)) {
                        int i17 = 0;
                        for (Object obj3 : list) {
                            int i18 = i17 + 1;
                            if (i17 < 0) {
                                a0.p();
                                throw null;
                            }
                            RestaurantEntity restaurantEntity = (RestaurantEntity) obj3;
                            FavouriteItemStyle favouriteItemStyle2 = aVar4.getFavouriteItemStyle();
                            if (favouriteItemStyle2 != null) {
                                aVar5.A = new in.swiggy.swiggy.mxn_kit.common.d(aVar5.f72915c, favouriteItemStyle2.getWidth(), favouriteItemStyle2.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                                aVar5.f72923k = aVar5.a().e();
                                aVar5.f72924l = aVar5.a().d();
                                aVar5.n = favouriteItemStyle2.getLayoutAlignment();
                            }
                            b bVar8 = aVar5.y;
                            if (bVar8 == null) {
                                Intrinsics.l("memberInjectorDimensionHelper");
                                throw null;
                            }
                            bVar8.injectMembers(aVar5.a());
                            AnalyticsData analyticsData5 = restaurantEntity.getAnalyticsData();
                            if (analyticsData5 != null) {
                                Restaurant data = restaurantEntity.getData();
                                data.getClass();
                                analyticsData5.addExtraParam(new Pair("category", x0.l("PH", String.valueOf((boolean) ((h0.T(data) || data.pocketHeroMenuPopup != null) ? 1 : i11)), in.swiggy.android.tejas.commons.utils.a.a())));
                            }
                            Map map3 = aVar5.x;
                            if (map3 == null || (bVar2 = (in.swiggy.android.widget.grid.rxcards.items.factories.b) map3.get(RxWidgetType.CHICLET)) == null) {
                                str = str6;
                                dVarA2 = null;
                            } else {
                                str = str6;
                                dVarA2 = bVar2.a(restaurantEntity, i17, new in.swiggy.android.widget.grid.rxcards.items.a(aVar5.f72914a, aVar5.f72919g, aVar5.f72923k, aVar5.f72924l, str, aVar5, aVar5.b, 0, 0, "", null));
                            }
                            if (dVarA2 != null) {
                                arrayList2.add(dVarA2);
                            }
                            i17 = i18;
                            str6 = str;
                            i11 = 0;
                        }
                        i3 = i11;
                    } else {
                        it = list.iterator();
                        i2 = 0;
                        while (it.hasNext()) {
                            next = it.next();
                            i4 = i2 + 1;
                            if (i2 >= 0) {
                                a0.p();
                                throw null;
                            }
                            RestaurantEntity restaurantEntity2 = (RestaurantEntity) next;
                            map = aVar5.x;
                            if (map != null) {
                                dVarA = null;
                            } else {
                                dVarA = null;
                            }
                            if (dVarA instanceof in.swiggy.android.widget.rxcards.viewmodels.a) {
                                aVar2 = (in.swiggy.android.widget.rxcards.viewmodels.a) dVarA;
                            } else {
                                aVar2 = null;
                            }
                            if (aVar2 != null) {
                                arrayList.add(dVarA);
                            }
                            it = it;
                            i2 = i4;
                        }
                        iMax = 0;
                        for (d dVar2 : arrayList) {
                            dVar2.getClass();
                            iMax = Math.max(iMax, ((in.swiggy.android.widget.rxcards.viewmodels.a) dVar2).G2);
                        }
                        aVar5.f72924l = iMax;
                        if (i16 > 1) {
                            for (d dVar3 : arrayList) {
                                dVar3.getClass();
                                ((in.swiggy.android.widget.rxcards.viewmodels.a) dVar3).G2 = aVar5.f72924l;
                            }
                        }
                        arrayList2.addAll(arrayList);
                        i3 = 0;
                        Object obj4 = arrayList2.get(0);
                        obj4.getClass();
                        num = ((in.swiggy.android.widget.rxcards.viewmodels.a) obj4).F2;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        aVar5.f72923k = iIntValue;
                    }
                } else {
                    it = list.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        next = it.next();
                        i4 = i2 + 1;
                        if (i2 >= 0) {
                            a0.p();
                            throw null;
                        }
                        RestaurantEntity restaurantEntity3 = (RestaurantEntity) next;
                        map = aVar5.x;
                        if (map != null || (bVar = (in.swiggy.android.widget.grid.rxcards.items.factories.b) map.get(RxWidgetType.GRID_RESTAURANT)) == null) {
                            dVarA = null;
                        } else {
                            dVarA = bVar.a(restaurantEntity3, i2, new in.swiggy.android.widget.grid.rxcards.items.a(aVar5.f72914a, aVar5.f72919g, aVar5.f72923k, aVar5.f72924l, str6, aVar5, aVar5.b, aVar5.f72916d, aVar5.f72917e, aVar5.f72922j, aVar5.f72920h));
                        }
                        if (dVarA instanceof in.swiggy.android.widget.rxcards.viewmodels.a) {
                            aVar2 = (in.swiggy.android.widget.rxcards.viewmodels.a) dVarA;
                        } else {
                            aVar2 = null;
                        }
                        if (aVar2 != null) {
                            arrayList.add(dVarA);
                        }
                        it = it;
                        i2 = i4;
                    }
                    iMax = 0;
                    while (r1.hasNext()) {
                        dVar2.getClass();
                        iMax = Math.max(iMax, ((in.swiggy.android.widget.rxcards.viewmodels.a) dVar2).G2);
                    }
                    aVar5.f72924l = iMax;
                    if (i16 > 1) {
                        while (r1.hasNext()) {
                            dVar3.getClass();
                            ((in.swiggy.android.widget.rxcards.viewmodels.a) dVar3).G2 = aVar5.f72924l;
                        }
                    }
                    arrayList2.addAll(arrayList);
                    i3 = 0;
                    Object obj5 = arrayList2.get(0);
                    obj5.getClass();
                    num = ((in.swiggy.android.widget.rxcards.viewmodels.a) obj5).F2;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    aVar5.f72923k = iIntValue;
                }
                int i19 = aVar5.f72924l;
                if (i16 == 1) {
                    i5 = i3;
                    for (d dVar4 : arrayList2) {
                        dVar4.getClass();
                        i5 += ((in.swiggy.android.widget.rxcards.viewmodels.a) dVar4).G2;
                    }
                } else {
                    i5 = i19 * aVar5.f72916d;
                }
                aVar5.f72925m = i5;
                return aVar5;
            default:
                gridWidgetItem.getClass();
                if (!(gridWidgetItem instanceof GridGenericDinersoneRestaurantSection)) {
                    return null;
                }
                GridGenericDinersoneRestaurantSection gridGenericDinersoneRestaurantSection = (GridGenericDinersoneRestaurantSection) gridWidgetItem;
                AnalyticsData analyticsData6 = new AnalyticsData(aVar.f51713f, null, m.t().c(o0.b(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.COLLECTION_NAME, aVar.s))), null, null, null, null, null, AnalyticsEvent.EVENT_TYPE_LIMIT, null);
                int i20 = aVar.f51711d;
                GridLayout gridLayout3 = aVar.b;
                kotlin.jvm.functions.c cVar = aVar.f51716i;
                String str7 = aVar.f51713f;
                int i21 = aVar.f51712e;
                String str8 = aVar.f51709a;
                in.swiggy.android.widget_grid_dinersone_restaurant.b bVar9 = new in.swiggy.android.widget_grid_dinersone_restaurant.b(gridGenericDinersoneRestaurantSection, analyticsData6, i20, gridLayout3, cVar, str7, i21, str8, aVar.f51714g);
                GridGenericDinersoneRestaurantSection gridGenericDinersoneRestaurantSection2 = gridGenericDinersoneRestaurantSection;
                int i22 = i21;
                b bVar10 = this.b;
                if (bVar10 == null) {
                    Intrinsics.l("memberInjector");
                    throw null;
                }
                bVar10.injectMembers(bVar9);
                in.swiggy.swiggy.mxn_kit.common.d dVar5 = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout3, gridGenericDinersoneRestaurantSection2.getStyle().getWidth(), gridGenericDinersoneRestaurantSection2.getStyle().getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
                b bVar11 = bVar9.x;
                if (bVar11 == null) {
                    Intrinsics.l("memberInjectorDimensionHelper");
                    throw null;
                }
                bVar11.injectMembers(dVar5);
                bVar9.B = dVar5.e();
                bVar9.C = dVar5.d();
                Iterator it2 = gridGenericDinersoneRestaurantSection2.getRestaurants().iterator();
                do {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        offerInfoV4 = ((DinersoneRestaurantEntity) next2).getData().getOfferInfoV3();
                    } else {
                        next2 = null;
                    }
                    if (((DinersoneRestaurantEntity) next2) != null) {
                        iN = bVar9.n().n(g.dimen_20dp);
                    } else {
                        iN = 0;
                    }
                    bVar9.D = Math.max(bVar9.D, iN + bVar9.C);
                    size = gridGenericDinersoneRestaurantSection2.getRestaurants().size();
                    i6 = 0;
                    for (Object obj6 : gridGenericDinersoneRestaurantSection2.getRestaurants()) {
                        i7 = i6 + 1;
                        if (i6 >= 0) {
                            ?? r27 = r8;
                            a0.p();
                            throw r27;
                        }
                        dinersoneRestaurantEntity = (DinersoneRestaurantEntity) obj6;
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar6 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                        String strValueOf = String.valueOf(i22);
                        aVar6.getClass();
                        String str9 = bVar9.f78995f;
                        HashMap mapD = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.d(str9, str8, r8, strValueOf);
                        widgetType = dinersoneRestaurantEntity.getWidgetType();
                        dinersoneRestaurantType = DinersoneRestaurantType.NEARBY_PAY_CX;
                        analyticsData = bVar9.f78991a;
                        str2 = "";
                        if (widgetType != dinersoneRestaurantType || dinersoneRestaurantEntity.getWidgetType() == DinersoneRestaurantType.NEARBY_PAY_CX_SINGLE) {
                            analyticsData2 = analyticsData;
                            i8 = i6;
                            str3 = bVar9.f78992c;
                            str3.getClass();
                            offerInfoV3 = dinersoneRestaurantEntity.getData().getOfferInfoV3();
                            if (offerInfoV3 != null || (vendorOffer = offerInfoV3.getVendorOffer()) == null) {
                                title = r8;
                            } else {
                                title = vendorOffer.getTitle();
                            }
                            r25 = r8;
                            i9 = size;
                            Pair pair = new Pair("horizontal_postion", Integer.valueOf(i7));
                            locationInfo = dinersoneRestaurantEntity.getData().getLocationInfo();
                            if (locationInfo != null) {
                                distanceString = locationInfo.getDistanceString();
                            } else {
                                distanceString = r25;
                            }
                            i10 = i22;
                            String string = JSONObjectInstrumentation.toString(new JSONObject(p0.g(pair, new Pair("rx_distance", distanceString), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.RESTAURANT_COUNT, Integer.valueOf(i9)), new Pair("displayed_offer", title), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str8))));
                            string.getClass();
                            adTrackingId = dinersoneRestaurantEntity.getData().getAdTrackingId();
                            if (adTrackingId != null && !StringsKt.T(adTrackingId)) {
                                str2 = "-ad";
                            }
                            analyticsData3 = dinersoneRestaurantEntity.getAnalyticsData();
                            if (analyticsData3 != null || (screenName = analyticsData3.getScreenName()) == null) {
                                str4 = str3;
                            } else {
                                str4 = screenName;
                            }
                            String id = dinersoneRestaurantEntity.getData().getId();
                            String strConcat = "impression-rx".concat(str2);
                            String strConcat2 = "click-rx".concat(str2);
                            Integer numValueOf = Integer.valueOf(i10);
                            analyticsData4 = dinersoneRestaurantEntity.getAnalyticsData();
                            if (analyticsData4 != null) {
                                extraData = analyticsData4.getExtraData();
                            } else {
                                extraData = r25;
                            }
                            dinersoneRestaurantEntity2 = new DinersoneRestaurantEntity(dinersoneRestaurantEntity.getWidgetType(), dinersoneRestaurantEntity.getData(), dinersoneRestaurantEntity.getCta(), dinersoneRestaurantEntity.getSecondaryCta(), new AnalyticsData(str4, id, string, strConcat, strConcat2, numValueOf, null, extraData, 64, null));
                            r26 = r25;
                        } else {
                            DinersoneSectionType widgetType2 = gridGenericDinersoneRestaurantSection2.getWidgetType();
                            String collectionId2 = gridGenericDinersoneRestaurantSection2.getCollectionId();
                            analyticsData2 = analyticsData;
                            int i23 = i6;
                            i8 = i23;
                            i9 = size;
                            i10 = i22;
                            dinersoneRestaurantEntity2 = in.swiggy.android.dodineoutwidgets.di.a.g(dinersoneRestaurantEntity, widgetType2, bVar9.f78992c, i23, analyticsData2, mapD, collectionId2 != null ? collectionId2 : "");
                            r26 = r8;
                        }
                        in.swiggy.android.widget_grid_dinersone_restaurant.b bVar12 = bVar9;
                        in.swiggy.android.widget_grid_dinersone_restaurant.items.a aVar7 = new in.swiggy.android.widget_grid_dinersone_restaurant.items.a(bVar12, gridGenericDinersoneRestaurantSection2.getWidgetType(), analyticsData2, bVar9.B, bVar9.C, bVar9.D, bVar9.f78993d, bVar9.f78992c, bVar9.f78994e, str9);
                        bVar9 = bVar12;
                        map2 = bVar9.w;
                        if (map2 == null && (aVar3 = (in.swiggy.android.widget_grid_dinersone_restaurant.items.factories.a) map2.get(dinersoneRestaurantEntity2.getWidgetType())) != null) {
                            CTA cta = gridGenericDinersoneRestaurantSection2.getCta();
                            gridGenericDinersoneRestaurantSection2.getCollectionId();
                            int i24 = aVar3.f79012a;
                            in.swiggy.android.widget_grid_dinersone_restaurant.b bVar13 = aVar7.f79003a;
                            switch (i24) {
                                case 0:
                                    int i25 = i8;
                                    i9 = i9;
                                    in.swiggy.android.widget_item_dinersone_restaurant.f fVar = new in.swiggy.android.widget_item_dinersone_restaurant.f(dinersoneRestaurantEntity2, aVar7.f79005d, aVar7.f79007f, aVar7.f79008g, bVar13.i(), aVar7.f79009h, i25, BusinessLine.Dineout, bVar13.k());
                                    io.reactivex.processors.b bVar14 = bVar13.y;
                                    if (bVar14 == null) {
                                        Intrinsics.l("foregroundSubject");
                                        throw r26;
                                    }
                                    fVar.P = bVar14;
                                    SharedPreferences sharedPreferences = bVar13.u;
                                    if (sharedPreferences == null) {
                                        Intrinsics.l("sharedPreferences");
                                        throw r26;
                                    }
                                    fVar.C0 = sharedPreferences;
                                    dagger.a aVar8 = bVar13.z;
                                    if (aVar8 == null) {
                                        Intrinsics.l("analyticsHandler");
                                        throw r26;
                                    }
                                    Object obj7 = aVar8.get();
                                    obj7.getClass();
                                    fVar.Y1 = (in.swiggy.android.dochatbot.events.f) obj7;
                                    in.swiggy.android.commons.utils.contextservice.c cVar2 = bVar13.f78996g;
                                    if (cVar2 == null) {
                                        Intrinsics.l("contextService");
                                        throw r26;
                                    }
                                    fVar.c0 = cVar2;
                                    fVar.p0 = bVar13.l();
                                    in.swiggy.android.apputils.configurablerating.b bVar15 = bVar13.f78999j;
                                    if (bVar15 == null) {
                                        Intrinsics.l("configurableRatingUtil");
                                        throw r26;
                                    }
                                    fVar.A0 = bVar15;
                                    fVar.p = bVar13.p();
                                    fVar.q = bVar13.a();
                                    fVar.s = bVar13.f79002m;
                                    fVar.t = bVar13.c();
                                    fVar.u = bVar13.f();
                                    fVar.v = bVar13.e();
                                    fVar.w = bVar13.b();
                                    fVar.x = bVar13.n();
                                    obj = fVar;
                                    r1 = obj;
                                    break;
                                    break;
                                case 1:
                                    jVar2 = new in.swiggy.android.widget_item_dinersone_restaurant.j(dinersoneRestaurantEntity2, aVar7.f79005d, aVar7.f79006e, aVar7.f79008g, bVar13.i(), aVar7.f79009h, bVar13.k());
                                    jVar2.p = bVar13.p();
                                    jVar2.q = bVar13.a();
                                    jVar2.s = bVar13.f79002m;
                                    jVar2.t = bVar13.c();
                                    jVar2.u = bVar13.f();
                                    jVar2.v = bVar13.e();
                                    jVar2.w = bVar13.b();
                                    jVar2.x = bVar13.n();
                                    r1 = jVar2;
                                    break;
                                case 2:
                                    i9 = i9;
                                    in.swiggy.android.analytics.interfaces.a aVarI = bVar13.i();
                                    in.swiggy.android.exoplayer.b bVarK = bVar13.k();
                                    aVarI.getClass();
                                    String str10 = aVar7.f79009h;
                                    str10.getClass();
                                    bVarK.getClass();
                                    n nVar = new n(dinersoneRestaurantEntity2, aVar7.f79005d, aVar7.f79007f, aVar7.f79008g, aVarI, str10, true, bVarK);
                                    io.reactivex.processors.b bVar16 = bVar13.y;
                                    if (bVar16 == null) {
                                        Intrinsics.l("foregroundSubject");
                                        throw r26;
                                    }
                                    nVar.P = bVar16;
                                    in.swiggy.android.commons.utils.contextservice.c cVar3 = bVar13.f78996g;
                                    if (cVar3 == null) {
                                        Intrinsics.l("contextService");
                                        throw r26;
                                    }
                                    nVar.c0 = cVar3;
                                    nVar.p0 = bVar13.l();
                                    in.swiggy.android.apputils.configurablerating.b bVar17 = bVar13.f78999j;
                                    if (bVar17 == null) {
                                        Intrinsics.l("configurableRatingUtil");
                                        throw r26;
                                    }
                                    nVar.A0 = bVar17;
                                    nVar.p = bVar13.p();
                                    nVar.q = bVar13.a();
                                    nVar.s = bVar13.f79002m;
                                    nVar.t = bVar13.c();
                                    nVar.u = bVar13.f();
                                    nVar.v = bVar13.e();
                                    nVar.w = bVar13.b();
                                    nVar.x = bVar13.n();
                                    SharedPreferences sharedPreferences2 = bVar13.u;
                                    if (sharedPreferences2 == null) {
                                        Intrinsics.l("sharedPreferences");
                                        throw r26;
                                    }
                                    nVar.C0 = sharedPreferences2;
                                    nVar.c1 = new in.swiggy.android.widget.menu.header.compose.a0(aVar7, 20);
                                    nVar.e1 = new in.swiggy.android.widget.instamart.item.component.reels.b(aVar7, 25);
                                    r1 = nVar;
                                    break;
                                    break;
                                case 3:
                                    jVar2 = new q(dinersoneRestaurantEntity2, aVar7.f79005d, aVar7.f79006e, aVar7.f79008g, bVar13.i(), aVar7.f79009h, bVar13.k(), bVar13.l());
                                    jVar2.p = bVar13.p();
                                    jVar2.q = bVar13.a();
                                    jVar2.s = bVar13.f79002m;
                                    jVar2.t = bVar13.c();
                                    jVar2.u = bVar13.f();
                                    jVar2.v = bVar13.e();
                                    jVar2.w = bVar13.b();
                                    jVar2.x = bVar13.n();
                                    r1 = jVar2;
                                    break;
                                case 4:
                                    jVar2 = new r(dinersoneRestaurantEntity2, aVar7.f79005d, aVar7.f79006e, aVar7.f79008g, bVar13.i(), aVar7.f79009h, bVar13.k(), bVar13.l());
                                    jVar2.p = bVar13.p();
                                    jVar2.q = bVar13.a();
                                    jVar2.s = bVar13.f79002m;
                                    jVar2.t = bVar13.c();
                                    jVar2.u = bVar13.f();
                                    jVar2.v = bVar13.e();
                                    jVar2.w = bVar13.b();
                                    jVar2.x = bVar13.n();
                                    in.swiggy.android.analytics.impl.a aVar9 = bVar13.t;
                                    if (aVar9 == null) {
                                        Intrinsics.l("swiggyEventLogger");
                                        throw r26;
                                    }
                                    jVar2.r = aVar9;
                                    r1 = jVar2;
                                    break;
                                    break;
                                case 5:
                                    int i26 = i9;
                                    int i27 = i8;
                                    in.swiggy.android.analytics.interfaces.a aVarI2 = bVar13.i();
                                    SharedPreferences sharedPreferences3 = bVar13.u;
                                    if (sharedPreferences3 == null) {
                                        Intrinsics.l("sharedPreferences");
                                        throw r26;
                                    }
                                    t tVar = new t(dinersoneRestaurantEntity2, cta, aVar7.f79005d, aVar7.f79006e, aVar7.f79008g, i27, aVarI2, aVar7.f79009h, i26, aVar7.f79010i, aVar7.b, sharedPreferences3, bVar13.k(), bVar13.l());
                                    i9 = i26;
                                    in.swiggy.android.apputils.configurablerating.b bVar18 = bVar13.f78999j;
                                    if (bVar18 == null) {
                                        Intrinsics.l("configurableRatingUtil");
                                        throw r26;
                                    }
                                    tVar.U = bVar18;
                                    tVar.p = bVar13.p();
                                    tVar.q = bVar13.a();
                                    tVar.s = bVar13.f79002m;
                                    tVar.t = bVar13.c();
                                    tVar.u = bVar13.f();
                                    tVar.v = bVar13.e();
                                    tVar.w = bVar13.b();
                                    tVar.x = bVar13.n();
                                    in.swiggy.android.analytics.impl.a aVar10 = bVar13.t;
                                    if (aVar10 == null) {
                                        Intrinsics.l("swiggyEventLogger");
                                        throw r26;
                                    }
                                    tVar.r = aVar10;
                                    obj = tVar;
                                    r1 = obj;
                                    break;
                                    break;
                                default:
                                    in.swiggy.android.analytics.interfaces.a aVarI3 = bVar13.i();
                                    SharedPreferences sharedPreferences4 = bVar13.u;
                                    if (sharedPreferences4 == null) {
                                        Intrinsics.l("sharedPreferences");
                                        throw r26;
                                    }
                                    in.swiggy.android.exoplayer.b bVarK2 = bVar13.k();
                                    IFeatureFlags iFeatureFlagsL = bVar13.l();
                                    String str11 = aVar7.f79009h;
                                    str11.getClass();
                                    String str12 = aVar7.f79010i;
                                    str12.getClass();
                                    DinersoneSectionType dinersoneSectionType = aVar7.b;
                                    dinersoneSectionType.getClass();
                                    int i28 = i9;
                                    u uVar = new u(dinersoneRestaurantEntity2, null, aVar7.f79005d, aVar7.f79006e, aVar7.f79008g, i8, aVarI3, str11, i28, str12, dinersoneSectionType, sharedPreferences4, bVarK2, iFeatureFlagsL);
                                    in.swiggy.android.apputils.configurablerating.b bVar19 = bVar13.f78999j;
                                    if (bVar19 == null) {
                                        Intrinsics.l("configurableRatingUtil");
                                        throw r26;
                                    }
                                    uVar.U = bVar19;
                                    uVar.p = bVar13.p();
                                    uVar.q = bVar13.a();
                                    uVar.s = bVar13.f79002m;
                                    uVar.t = bVar13.c();
                                    uVar.u = bVar13.f();
                                    uVar.v = bVar13.e();
                                    uVar.w = bVar13.b();
                                    uVar.x = bVar13.n();
                                    r1 = uVar;
                                    i9 = i28;
                                    break;
                                    break;
                            }
                        } else {
                            i9 = i9;
                            r1 = r26;
                        }
                        if (r1 != 0) {
                            bVar9.A.add(r1);
                        }
                        gridGenericDinersoneRestaurantSection2 = gridGenericDinersoneRestaurantSection2;
                        i22 = i10;
                        i6 = i7;
                        size = i9;
                        r8 = r26;
                    }
                    return bVar9;
                } while ((offerInfoV4 != null ? offerInfoV4.getCouponOffer() : null) == null);
                if (((DinersoneRestaurantEntity) next2) != null) {
                    iN = bVar9.n().n(g.dimen_20dp);
                } else {
                    iN = 0;
                }
                bVar9.D = Math.max(bVar9.D, iN + bVar9.C);
                size = gridGenericDinersoneRestaurantSection2.getRestaurants().size();
                i6 = 0;
                while (r4.hasNext()) {
                    i7 = i6 + 1;
                    if (i6 >= 0) {
                        ?? r28 = r8;
                        a0.p();
                        throw r28;
                    }
                    dinersoneRestaurantEntity = (DinersoneRestaurantEntity) obj6;
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar11 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    String strValueOf2 = String.valueOf(i22);
                    aVar11.getClass();
                    String str13 = bVar9.f78995f;
                    HashMap mapD2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.d(str13, str8, r8, strValueOf2);
                    widgetType = dinersoneRestaurantEntity.getWidgetType();
                    dinersoneRestaurantType = DinersoneRestaurantType.NEARBY_PAY_CX;
                    analyticsData = bVar9.f78991a;
                    str2 = "";
                    if (widgetType != dinersoneRestaurantType) {
                        analyticsData2 = analyticsData;
                        i8 = i6;
                        str3 = bVar9.f78992c;
                        str3.getClass();
                        offerInfoV3 = dinersoneRestaurantEntity.getData().getOfferInfoV3();
                        if (offerInfoV3 != null) {
                            title = r8;
                        } else {
                            title = r8;
                        }
                        r25 = r8;
                        i9 = size;
                        Pair pair2 = new Pair("horizontal_postion", Integer.valueOf(i7));
                        locationInfo = dinersoneRestaurantEntity.getData().getLocationInfo();
                        if (locationInfo != null) {
                            distanceString = locationInfo.getDistanceString();
                        } else {
                            distanceString = r25;
                        }
                        i10 = i22;
                        String string2 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(pair2, new Pair("rx_distance", distanceString), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.RESTAURANT_COUNT, Integer.valueOf(i9)), new Pair("displayed_offer", title), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str8))));
                        string2.getClass();
                        adTrackingId = dinersoneRestaurantEntity.getData().getAdTrackingId();
                        if (adTrackingId != null) {
                            str2 = "-ad";
                        }
                        analyticsData3 = dinersoneRestaurantEntity.getAnalyticsData();
                        if (analyticsData3 != null) {
                            str4 = str3;
                        } else {
                            str4 = str3;
                        }
                        String id2 = dinersoneRestaurantEntity.getData().getId();
                        String strConcat3 = "impression-rx".concat(str2);
                        String strConcat4 = "click-rx".concat(str2);
                        Integer numValueOf2 = Integer.valueOf(i10);
                        analyticsData4 = dinersoneRestaurantEntity.getAnalyticsData();
                        if (analyticsData4 != null) {
                            extraData = analyticsData4.getExtraData();
                        } else {
                            extraData = r25;
                        }
                        dinersoneRestaurantEntity2 = new DinersoneRestaurantEntity(dinersoneRestaurantEntity.getWidgetType(), dinersoneRestaurantEntity.getData(), dinersoneRestaurantEntity.getCta(), dinersoneRestaurantEntity.getSecondaryCta(), new AnalyticsData(str4, id2, string2, strConcat3, strConcat4, numValueOf2, null, extraData, 64, null));
                        r26 = r25;
                    } else {
                        analyticsData2 = analyticsData;
                        i8 = i6;
                        str3 = bVar9.f78992c;
                        str3.getClass();
                        offerInfoV3 = dinersoneRestaurantEntity.getData().getOfferInfoV3();
                        if (offerInfoV3 != null) {
                            title = r8;
                        } else {
                            title = r8;
                        }
                        r25 = r8;
                        i9 = size;
                        Pair pair3 = new Pair("horizontal_postion", Integer.valueOf(i7));
                        locationInfo = dinersoneRestaurantEntity.getData().getLocationInfo();
                        if (locationInfo != null) {
                            distanceString = locationInfo.getDistanceString();
                        } else {
                            distanceString = r25;
                        }
                        i10 = i22;
                        String string3 = JSONObjectInstrumentation.toString(new JSONObject(p0.g(pair3, new Pair("rx_distance", distanceString), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.RESTAURANT_COUNT, Integer.valueOf(i9)), new Pair("displayed_offer", title), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, str8))));
                        string3.getClass();
                        adTrackingId = dinersoneRestaurantEntity.getData().getAdTrackingId();
                        if (adTrackingId != null) {
                            str2 = "-ad";
                        }
                        analyticsData3 = dinersoneRestaurantEntity.getAnalyticsData();
                        if (analyticsData3 != null) {
                            str4 = str3;
                        } else {
                            str4 = str3;
                        }
                        String id3 = dinersoneRestaurantEntity.getData().getId();
                        String strConcat5 = "impression-rx".concat(str2);
                        String strConcat6 = "click-rx".concat(str2);
                        Integer numValueOf3 = Integer.valueOf(i10);
                        analyticsData4 = dinersoneRestaurantEntity.getAnalyticsData();
                        if (analyticsData4 != null) {
                            extraData = analyticsData4.getExtraData();
                        } else {
                            extraData = r25;
                        }
                        dinersoneRestaurantEntity2 = new DinersoneRestaurantEntity(dinersoneRestaurantEntity.getWidgetType(), dinersoneRestaurantEntity.getData(), dinersoneRestaurantEntity.getCta(), dinersoneRestaurantEntity.getSecondaryCta(), new AnalyticsData(str4, id3, string3, strConcat5, strConcat6, numValueOf3, null, extraData, 64, null));
                        r26 = r25;
                    }
                    in.swiggy.android.widget_grid_dinersone_restaurant.b bVar110 = bVar9;
                    in.swiggy.android.widget_grid_dinersone_restaurant.items.a aVar12 = new in.swiggy.android.widget_grid_dinersone_restaurant.items.a(bVar110, gridGenericDinersoneRestaurantSection2.getWidgetType(), analyticsData2, bVar9.B, bVar9.C, bVar9.D, bVar9.f78993d, bVar9.f78992c, bVar9.f78994e, str13);
                    bVar9 = bVar110;
                    map2 = bVar9.w;
                    if (map2 == null) {
                        i9 = i9;
                        r1 = r26;
                    } else {
                        i9 = i9;
                        r1 = r26;
                    }
                    if (r1 != 0) {
                        bVar9.A.add(r1);
                    }
                    gridGenericDinersoneRestaurantSection2 = gridGenericDinersoneRestaurantSection2;
                    i22 = i10;
                    i6 = i7;
                    size = i9;
                    r8 = r26;
                }
                return bVar9;
        }
    }
}
