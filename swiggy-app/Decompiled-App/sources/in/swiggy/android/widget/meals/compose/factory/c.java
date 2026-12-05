package in.swiggy.android.widget.meals.compose.factory;

import com.google.android.exoplayer2.util.r;
import com.swiggy.android.dw.schema.model.v2.SystemTheme;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.c6;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicCreativeConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.f2;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.m;
import in.swiggy.android.widget.compose.kit.p;
import in.swiggy.android.widget.dish.compose.kit.q0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dynamicwidget.common.theme.d f74853a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f74854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f74855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.dynamicwidget.network.a f74856e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f74857f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.a f74858g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dynamicwidget.utils.a f74859h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final IFeatureFlags f74860i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f74861j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74862k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b2 f74863l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f74864m;
    public final ICartServiceProvider n;
    public final String o;

    public c(in.swiggy.android.dynamicwidget.common.theme.d dVar, dagger.a aVar, dagger.a aVar2, i iVar, in.swiggy.android.tejas.feature.dynamicwidget.network.a aVar3, dagger.a aVar4, dagger.a aVar5, in.swiggy.android.mxn.feature.dynamicwidget.utils.a aVar6, IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.analytics.interfaces.a aVar7, b2 b2Var, in.swiggy.android.cappingsdk.b bVar2, in.swiggy.android.dish.impl.a aVar8, ICartServiceProvider iCartServiceProvider, String str) {
        aVar.getClass();
        aVar2.getClass();
        iVar.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        aVar6.getClass();
        iFeatureFlags.getClass();
        bVar.getClass();
        aVar7.getClass();
        b2Var.getClass();
        bVar2.getClass();
        iCartServiceProvider.getClass();
        str.getClass();
        this.f74853a = dVar;
        this.b = aVar;
        this.f74854c = aVar2;
        this.f74855d = iVar;
        this.f74856e = aVar3;
        this.f74857f = aVar4;
        this.f74858g = aVar5;
        this.f74859h = aVar6;
        this.f74860i = iFeatureFlags;
        this.f74861j = bVar;
        this.f74862k = aVar7;
        this.f74863l = b2Var;
        this.f74864m = bVar2;
        this.n = iCartServiceProvider;
        this.o = str;
    }

    @Override // in.swiggy.android.widget.compose.kit.p
    public final Set a() {
        return x0.b(q.a(GridMealsSection.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34 */
    /* JADX WARN: Type inference failed for: r0v35, types: [com.swiggy.android.dw.schema.model.v2.a1] */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42, types: [com.swiggy.android.dw.schema.model.v2.a1] */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v44, types: [com.swiggy.android.dw.schema.properties.c6] */
    /* JADX WARN: Type inference failed for: r0v65 */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r20v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r54v0, types: [java.lang.Throwable] */
    @Override // in.swiggy.android.widget.compose.kit.p
    public final List b(GridWidgetItem gridWidgetItem, GridLayout gridLayout, final m mVar) {
        ?? C;
        List list;
        ThemeType themeType;
        ArrayList arrayList;
        String str;
        String requestId;
        int i2;
        c6 c6Var;
        Map<String, String> extraData;
        List list2;
        Object context;
        List list3;
        Object obj;
        Map<String, String> metaData;
        Dimension height;
        Dimension width;
        gridWidgetItem.getClass();
        gridLayout.getClass();
        List list4 = null;
        GridMealsSection gridMealsSection = gridWidgetItem instanceof GridMealsSection ? (GridMealsSection) gridWidgetItem : null;
        if (gridMealsSection == null) {
            return null;
        }
        h hVar = mVar.f69926a;
        Map map = mVar.f69927c;
        GridEntity gridEntity = mVar.b;
        String str2 = hVar.f69878c;
        if (StringsKt.T(str2)) {
            str2 = null;
        }
        String str3 = this.o;
        String str4 = str2 == null ? str3 : str2;
        FavouriteItemStyle itemStyle = gridMealsSection.getItemStyle();
        in.swiggy.android.widget.griddishfirst.view.di.a f2Var = (itemStyle == null || (width = itemStyle.getWidth()) == null) ? new f2(1.0f) : in.swiggy.android.orderdetails.utils.b.n0(width);
        FavouriteItemStyle itemStyle2 = gridMealsSection.getItemStyle();
        in.swiggy.android.widget.griddishfirst.view.di.a e2Var = (itemStyle2 == null || (height = itemStyle2.getHeight()) == null) ? new e2(320.0f) : in.swiggy.android.orderdetails.utils.b.n0(height);
        RequestContextMetadata contextMetadata = gridEntity.getContextMetadata();
        String str5 = "collection_id";
        String str6 = (contextMetadata == null || (metaData = contextMetadata.getMetaData()) == null) ? null : metaData.get("collection_id");
        String str7 = str6 == null ? "" : str6;
        int i3 = hVar.f69877a;
        List<MealEntity> items = gridMealsSection.getItems();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        for (Object obj2 : items) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                ?? r54 = list4;
                a0.p();
                throw r54;
            }
            MealEntity mealEntity = (MealEntity) obj2;
            DynamicWidgetConfig dynamicWidgetConfig = mealEntity.getDynamicWidgetConfig();
            if (dynamicWidgetConfig == null) {
                i2 = i3;
                List list5 = list4;
                gridMealsSection = gridMealsSection;
                str = str5;
                arrayList = arrayList2;
                obj = list5;
                list3 = list5;
            } else {
                String str8 = hVar.f69878c;
                boolean zT = StringsKt.T(str8);
                Object obj3 = str8;
                if (zT) {
                    obj3 = list4;
                }
                ?? r23 = obj3 == null ? str3 : obj3;
                String strA = in.swiggy.android.widget.instamart.item.kit.marker.c.A(mealEntity.getRestaurant().getData().mId, mealEntity.getId());
                if (StringsKt.T(str7)) {
                    AnalyticsData analyticsData = mealEntity.getAnalyticsData();
                    if (analyticsData != null) {
                        context = analyticsData.getContext();
                        list2 = list4;
                    } else {
                        List list6 = list4;
                        list2 = list6;
                        context = list6;
                    }
                    C = context;
                    list = list2;
                } else {
                    in.swiggy.android.commons.utils.gson.c cVarC = in.swiggy.android.tejas.commons.utils.a.c();
                    Pair pair = new Pair(str5, str7);
                    List list7 = list4;
                    i4 = i4;
                    Pair pair2 = new Pair("category_name", gridMealsSection.getCollectionId());
                    List<MenuItemV2Entity> dishes = mealEntity.getDishes();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = dishes.iterator();
                    while (it.hasNext()) {
                        Iterator it2 = it;
                        String str9 = ((MenuItemV2Entity) it.next()).getData().getMenuItem().mId;
                        int i6 = i3;
                        Object objS0 = str9 != null ? StringsKt.s0(10, str9) : list7;
                        if (objS0 != null) {
                            arrayList3.add(objS0);
                        }
                        i3 = i6;
                        it = it2;
                    }
                    i3 = i3;
                    C = cVarC.c(p0.g(pair, pair2, new Pair("constituent_items", arrayList3), new Pair("base_price", Float.valueOf(mealEntity.getPrice() / 100.0f)), new Pair("final_price", Float.valueOf(mealEntity.getFinalPrice() / 100.0f))));
                    list = list7;
                }
                MapBuilder mapBuilder = new MapBuilder();
                AnalyticsData analyticsData2 = mealEntity.getAnalyticsData();
                if (analyticsData2 != null && (extraData = analyticsData2.getExtraData()) != null) {
                    mapBuilder.putAll(extraData);
                }
                mapBuilder.putAll(map);
                String strP = androidx.camera.core.impl.utils.executor.i.p(gridMealsSection.getType());
                if (strP != null) {
                    mapBuilder.put("meal_card_type", strP);
                }
                final AnalyticsData analyticsData3 = new AnalyticsData(r23, strA, C, "impression-meal-item", "click-meal-item", null, null, mapBuilder.b(), 96, null);
                int i7 = i4;
                int i8 = i3;
                in.swiggy.android.composer.feature.remindNudge.d dVar = new in.swiggy.android.composer.feature.remindNudge.d(i7, i8, 3, this, analyticsData3);
                in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.b bVar = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.b(mVar, analyticsData3, i8, 3);
                final int i9 = 0;
                in.swiggy.android.widget.item.meals.g gVar = new in.swiggy.android.widget.item.meals.g(mealEntity, bVar, new Function1() { // from class: in.swiggy.android.widget.meals.compose.factory.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        int i10 = i9;
                        AnalyticsData analyticsData4 = analyticsData3;
                        m mVar2 = mVar;
                        switch (i10) {
                            case 0:
                                ListingCardEntity listingCardEntity = (ListingCardEntity) obj4;
                                listingCardEntity.getClass();
                                Object data = listingCardEntity.getData();
                                MenuComboItem menuComboItem = data instanceof MenuComboItem ? (MenuComboItem) data : null;
                                if (menuComboItem != null) {
                                    mVar2.f69926a.p.invoke(new q0(menuComboItem, analyticsData4));
                                }
                                break;
                            default:
                                com.swiggy.android.dw.renderer.compose.g gVar2 = (com.swiggy.android.dw.renderer.compose.g) obj4;
                                gVar2.getClass();
                                String str10 = gVar2.f25503a;
                                if (str10 != null) {
                                    mVar2.f69926a.p.invoke(new in.swiggy.android.widget.meals.compose.kit.c(str10, gVar2.b, analyticsData4.getScreenName()));
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, new in.swiggy.android.widget.instamart.item.component.reels.b(dVar, 4));
                boolean z = hVar.f69879d;
                ThemeCategories themeCategories = mVar.f69929e;
                BusinessLine businessLine = hVar.f69886k;
                themeCategories.getClass();
                businessLine.getClass();
                ArrayList arrayList4 = arrayList2;
                if (themeCategories == ThemeCategories.THEME_GOURMET) {
                    themeType = ThemeType.GOURMET_DARK;
                } else if (themeCategories == ThemeCategories.THEME_DINEOUT_DARK) {
                    themeType = ThemeType.DINEOUT_DARK;
                } else if (businessLine == BusinessLine.Dineout) {
                    themeType = z ? ThemeType.DINEOUT_DARK : ThemeType.DINEOUT_LIGHT;
                } else if (z) {
                    themeType = ThemeType.DARK;
                } else {
                    if (z) {
                        androidx.work.impl.model.p.j();
                        return list;
                    }
                    themeType = ThemeType.LIGHT;
                }
                in.swiggy.android.dynamicwidget.common.theme.b bVarB = this.f74853a.b(themeType);
                r rVar = bVarB.f47581a;
                SystemTheme systemTheme = bVarB.b;
                CTA cta = gridMealsSection.getCta();
                if (cta == null) {
                    cta = new CTA(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
                }
                DynamicCreativeConfig dynamicCreativeConfig = new DynamicCreativeConfig(dynamicWidgetConfig, cta, analyticsData3, false, null, false, null, null, 248, null);
                String id = gridEntity.getData().getId();
                String str10 = str5;
                m1 m1Var = dynamicWidgetConfig.getTemplatingConfig().get("bannerEntityType");
                ?? r0 = m1Var instanceof a1 ? (a1) m1Var : list;
                ?? M = (r0 == 0 || (c6Var = r0.f25993d) == null) ? list : in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(c6Var);
                m1 m1Var2 = dynamicWidgetConfig.getTemplatingConfig().get("bannerId");
                ?? r1 = m1Var2 instanceof a1 ? (a1) m1Var2 : list;
                String strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(r1 != 0 ? r1.f25993d : list);
                if (strM == null) {
                    strM = "";
                }
                String str11 = strM;
                arrayList = arrayList4;
                str = str10;
                String strA2 = coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(M, false, str11, str4, gridEntity.getData().getId()));
                String strG = androidx.compose.ui.unit.a.g();
                RequestContextMetadata contextMetadata2 = gridEntity.getContextMetadata();
                if (contextMetadata2 == null || (requestId = contextMetadata2.getRequestId()) == null) {
                    requestId = "null";
                }
                String str12 = requestId;
                String str13 = (String) map.get("order_id");
                BusinessLine businessLine2 = hVar.f69886k;
                int columns = gridLayout.getColumns();
                int rows = gridLayout.getRows();
                HashMap map2 = hVar.f69881f;
                GridItemOrdering itemOrdering = gridLayout.getItemOrdering();
                if (itemOrdering == null) {
                    itemOrdering = GridItemOrdering.COLUMN_WISE;
                }
                Function0 function0 = hVar.f69882g;
                Object obj4 = this.f74857f.get();
                obj4.getClass();
                in.swiggy.android.widget.dynamic.widget.compose.factory.a aVar = (in.swiggy.android.widget.dynamic.widget.compose.factory.a) obj4;
                Object obj5 = this.f74858g.get();
                obj5.getClass();
                in.swiggy.android.widget.dynamic.widget.compose.factory.b bVar2 = (in.swiggy.android.widget.dynamic.widget.compose.factory.b) obj5;
                List listC = z.c(gVar);
                IFeatureFlags iFeatureFlags = this.f74860i;
                boolean zS = in.swiggy.android.widget.instamart.item.kit.marker.c.s(iFeatureFlags);
                final int i10 = 0;
                final int i11 = 1;
                List listJ = a0.j(new g(mealEntity, this.n, true, dVar, zS, new Function1() { // from class: in.swiggy.android.widget.meals.compose.factory.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        int i12 = i10;
                        m mVar2 = mVar;
                        in.swiggy.android.widget.meals.compose.kit.b bVar3 = (in.swiggy.android.widget.meals.compose.kit.b) obj6;
                        switch (i12) {
                            case 0:
                                bVar3.getClass();
                                mVar2.f69926a.p.invoke(new in.swiggy.android.widget.meals.compose.kit.a(bVar3));
                                break;
                            default:
                                bVar3.getClass();
                                mVar2.f69926a.p.invoke(new in.swiggy.android.widget.meals.compose.kit.a(bVar3));
                                break;
                        }
                        return Unit.f87273a;
                    }
                }), new g(mealEntity, this.n, false, dVar, in.swiggy.android.widget.instamart.item.kit.marker.c.s(iFeatureFlags), new Function1() { // from class: in.swiggy.android.widget.meals.compose.factory.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        int i12 = i11;
                        m mVar2 = mVar;
                        in.swiggy.android.widget.meals.compose.kit.b bVar3 = (in.swiggy.android.widget.meals.compose.kit.b) obj6;
                        switch (i12) {
                            case 0:
                                bVar3.getClass();
                                mVar2.f69926a.p.invoke(new in.swiggy.android.widget.meals.compose.kit.a(bVar3));
                                break;
                            default:
                                bVar3.getClass();
                                mVar2.f69926a.p.invoke(new in.swiggy.android.widget.meals.compose.kit.a(bVar3));
                                break;
                        }
                        return Unit.f87273a;
                    }
                }));
                String str14 = str4;
                in.swiggy.android.widget.dynamic.widget.compose.factory.f fVar = new in.swiggy.android.widget.dynamic.widget.compose.factory.f(dynamicCreativeConfig, this.b, this.f74854c, this.f74855d, this.f74856e, this.f74859h, this.f74860i, id, str14, strA2, i8, i7, this.f74861j, strG, str12, str13, businessLine2, columns, rows, map2, itemOrdering, true, function0, this.f74862k, f2Var, e2Var, this.f74863l, this.f74864m, aVar, bVar2, listJ, listC, null, rVar, systemTheme, 0, 3);
                str4 = str14;
                i2 = i8;
                final int i12 = 1;
                fVar.W = new Function1() { // from class: in.swiggy.android.widget.meals.compose.factory.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        int i13 = i12;
                        AnalyticsData analyticsData4 = analyticsData3;
                        m mVar2 = mVar;
                        switch (i13) {
                            case 0:
                                ListingCardEntity listingCardEntity = (ListingCardEntity) obj6;
                                listingCardEntity.getClass();
                                Object data = listingCardEntity.getData();
                                MenuComboItem menuComboItem = data instanceof MenuComboItem ? (MenuComboItem) data : null;
                                if (menuComboItem != null) {
                                    mVar2.f69926a.p.invoke(new q0(menuComboItem, analyticsData4));
                                }
                                break;
                            default:
                                com.swiggy.android.dw.renderer.compose.g gVar2 = (com.swiggy.android.dw.renderer.compose.g) obj6;
                                gVar2.getClass();
                                String str15 = gVar2.f25503a;
                                if (str15 != null) {
                                    mVar2.f69926a.p.invoke(new in.swiggy.android.widget.meals.compose.kit.c(str15, gVar2.b, analyticsData4.getScreenName()));
                                }
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
                obj = fVar;
                list3 = list;
            }
            if (obj != null) {
                arrayList.add(obj);
            }
            arrayList2 = arrayList;
            i3 = i2;
            i4 = i5;
            list4 = list3;
            gridMealsSection = gridMealsSection;
            str7 = str7;
            str5 = str;
        }
        return arrayList2;
    }
}
