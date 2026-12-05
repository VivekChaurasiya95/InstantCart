package in.swiggy.android.feature.menuv2.usecase.impl.dishgrid;

import com.swiggy.presentation.food.v2.CategoryType;
import com.swiggy.presentation.food.v2.DishCollectionType;
import in.swiggy.android.commonapp.navigator.d;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.feature.listing.factories.c;
import in.swiggy.android.menu.category.h;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.CategoryStyle;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Style;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f49581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f49582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.docamerapaybill.fragments.a f49583g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, c cVar, d dVar, in.swiggy.android.differentialapps.b bVar, in.swiggy.android.commons.utils.a aVar, IFeatureFlags iFeatureFlags) {
        super(str, cVar, bVar, aVar, iFeatureFlags);
        str.getClass();
        cVar.getClass();
        bVar.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        this.f49581e = dVar;
        this.f49582f = LazyKt.lazy(new in.swiggy.android.feature.landing.service.a(bVar, 4));
        this.f49583g = new in.swiggy.android.docamerapaybill.fragments.a(this, 12);
    }

    public static GridEntity g(List list, CategoryStyle categoryStyle, String str, int i2, int i3, int i4, boolean z, DishCollectionType dishCollectionType, String str2, RequestContextMetadata requestContextMetadata, Restaurant restaurant, int i5, boolean z2) {
        GridLayout layout;
        list.getClass();
        categoryStyle.getClass();
        dishCollectionType.getClass();
        str2.getClass();
        Style style = Style.NORMAL;
        style.getClass();
        if (i2 == 0) {
            layout = GridLayout.copy$default(categoryStyle.getLayout(), 0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, ContainerStyle.copy$default(categoryStyle.getLayout().getContainerStyle(), Padding.copy$default(categoryStyle.getLayout().getContainerStyle().getContainerPadding(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z2 ? categoryStyle.getLayout().getContainerStyle().getContainerPadding().getTop() : 0.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (z || i3 != 1) ? categoryStyle.getLayout().getContainerStyle().getContainerPadding().getBottom() : 0.0f, 5, null), null, null, null, null, null, null, null, null, 510, null), null, false, (z || i3 != 1) ? null : new SeparatorConfig(false, null, new SeparatorStyle("#1502060C", 1.0f, new Padding(16.0f, 24.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), style), null, null, 1, null), null, null, null, new WidgetTheme(new ThemeInfo(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR, ThemeType.THEME_TYPE_LIGHT), null), null, null, null, null, null, null, null, null, 16742143, null);
        } else if (i2 == i3 - 1) {
            layout = GridLayout.copy$default(categoryStyle.getLayout(), 0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, ContainerStyle.copy$default(categoryStyle.getLayout().getContainerStyle(), Padding.copy$default(categoryStyle.getLayout().getContainerStyle().getContainerPadding(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, z2 ? categoryStyle.getLayout().getContainerStyle().getContainerPadding().getBottom() : 0.0f, 7, null), null, null, null, null, null, null, null, null, 510, null), null, false, !z ? new SeparatorConfig(false, null, new SeparatorStyle("#1502060C", 1.0f, new Padding(16.0f, 24.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), style), null, null, 1, null) : null, null, null, null, new WidgetTheme(new ThemeInfo(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR, ThemeType.THEME_TYPE_LIGHT), null), null, null, null, null, null, null, null, null, 16742143, null);
        } else {
            layout = categoryStyle.getLayout();
        }
        GridLayout gridLayout = layout;
        List<MenuItemV2Entity> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        int i6 = i5;
        for (MenuItemV2Entity menuItemV2Entity : list2) {
            menuItemV2Entity.getData().setRestaurant(restaurant);
            arrayList.add(new in.swiggy.android.tejas.commons.feature.dishfirst.a(menuItemV2Entity.getData(), menuItemV2Entity.getCta(), menuItemV2Entity.getData().getRestaurant().redirectionCta, menuItemV2Entity.getRestaurantAnalyticsData(), true, Integer.valueOf(i6), false, 7936));
            i6++;
        }
        WidgetType widgetType = categoryStyle.getWidgetType();
        in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE.getClass();
        GridEntity gridEntity = new GridEntity(new CardGrid(null, gridLayout, new GridDishFirstSection(arrayList, widgetType, in.swiggy.android.tejas.feature.dishfirst.c.c(list), "", "", categoryStyle.getStyle(), dishCollectionType, str, i2 == 0, i4, null, in.swiggy.android.tejas.feature.dishfirst.c.a(list), GridDishFirstSection.Source.CATEGORY, 1024, null), "", null, null, false, null, null, true, false, null, null, null, 15856, null), str2, null, null, null, false, null, null, null, 508, null);
        gridEntity.setContextMetadata(requestContextMetadata);
        return gridEntity;
    }

    @Override // in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a, in.swiggy.android.menucommons.intefaces.c
    public final void a(h hVar) {
        ArrayList arrayList;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        ArrayList arrayList2;
        Restaurant restaurant;
        Restaurant restaurant2;
        CategoryStyle categoryStyle = hVar.f55696k;
        if (categoryStyle == null) {
            return;
        }
        ListingCardEntity listingCardEntity = hVar.f55690e;
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
            in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity;
            boolean zB = dVar.d().b();
            Lazy lazy = this.f49582f;
            if (!zB) {
                c(hVar, "", this.f49583g, (BusinessLine) lazy.getF87262a(), "df_item_category_widget");
                return;
            }
            List listH = dVar.c().h();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listH) {
                if (obj instanceof MenuItemV2Entity) {
                    arrayList3.add(obj);
                }
            }
            if (!arrayList3.isEmpty()) {
                if (!arrayList3.isEmpty()) {
                    Iterator it = arrayList3.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!((MenuItemV2Entity) it.next()).getData().getMenuItem().mIsInStock);
                }
                c(hVar, "", this.f49583g, (BusinessLine) lazy.getF87262a(), "df_item_category_widget");
                return;
            }
            ArrayList arrayList4 = hVar.f55691f;
            String strJ = null;
            in.swiggy.android.mvvm.base.a aVar = CollectionsKt.d0(arrayList4) instanceof in.swiggy.android.menu.category.d ? (in.swiggy.android.mvvm.base.a) CollectionsKt.c0(arrayList4) : null;
            arrayList4.clear();
            String strJ2 = hVar.f55689d.j();
            String widgetId = dVar.getWidgetId();
            widgetId.getClass();
            List listH2 = dVar.c().h();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : listH2) {
                if (obj2 instanceof MenuItemV2Entity) {
                    arrayList5.add(obj2);
                }
            }
            this.f49581e.getClass();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            for (Object obj3 : arrayList5) {
                MenuItem menuItem = ((MenuItemV2Entity) obj3).getData().getMenuItem();
                if (menuItem == null || menuItem.mIsInStock) {
                    arrayList7.add(obj3);
                } else {
                    arrayList6.add(obj3);
                }
            }
            boolean z = true;
            List listP = arrayList6;
            if (arrayList7.size() % 2 != 0) {
                boolean zIsEmpty = arrayList6.isEmpty();
                listP = arrayList6;
                if (!zIsEmpty) {
                    arrayList7 = CollectionsKt.k0(CollectionsKt.U(arrayList6), arrayList7);
                    listP = CollectionsKt.P(arrayList6, 1);
                }
            }
            List list = listP;
            list.getClass();
            int size = list.size();
            DishCollectionType dishCollectionType = Intrinsics.e(dVar.c().d(), CategoryType.CATEGORY_TYPE_RECOMMENDED.INSTANCE) ? DishCollectionType.DISH_COLLECTION_TYPE_RECOMMENDED.INSTANCE : DishCollectionType.DISH_COLLECTION_TYPE_INVALID.INSTANCE;
            ArrayList arrayList8 = new ArrayList();
            Integer numK = dVar.c().k();
            int iIntValue = numK != null ? numK.intValue() : 0;
            ArrayList arrayListM = CollectionsKt.M(arrayList7, categoryStyle.getLayout().getColumns());
            if (categoryStyle.getSupportsEvenItemsOnly()) {
                ArrayList arrayList9 = new ArrayList();
                for (Object obj4 : arrayListM) {
                    ArrayList arrayList10 = arrayList4;
                    CategoryStyle categoryStyle2 = categoryStyle;
                    if (((List) obj4).size() == categoryStyle.getLayout().getColumns()) {
                        arrayList9.add(obj4);
                    }
                    arrayList4 = arrayList10;
                    categoryStyle = categoryStyle2;
                }
                arrayList = arrayList9;
            } else {
                arrayList = arrayListM;
            }
            ArrayList arrayList11 = arrayList4;
            CategoryStyle categoryStyle3 = categoryStyle;
            List listW0 = arrayList;
            if (iIntValue > 0) {
                int size2 = arrayList.size();
                listW0 = arrayList;
                if (size2 >= iIntValue) {
                    listW0 = CollectionsKt.w0(arrayList, iIntValue);
                }
            }
            int size3 = (!categoryStyle3.getSupportsEvenItemsOnly() || arrayList7.size() % 2 == 0) ? arrayList7.size() : arrayList7.size() - 1;
            List list2 = list;
            int size4 = CollectionsKt.M(list2, categoryStyle3.getLayout().getColumns()).size() + listW0.size();
            in.swiggy.android.mvvm.base.a aVar2 = aVar;
            int i2 = 0;
            int size5 = 0;
            for (Object obj5 : listW0) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                List list3 = (List) obj5;
                boolean z2 = dVar.c().f() != null ? z : false;
                int i4 = size;
                int i5 = size3;
                RequestContextMetadata contextMetadata = dVar.getContextMetadata();
                RestaurantEntity restaurantEntityI = dVar.c().i();
                if (restaurantEntityI == null || (restaurant2 = restaurantEntityI.getData()) == null) {
                    restaurant2 = new Restaurant();
                }
                in.swiggy.android.mvvm.base.a aVar3 = aVar2;
                String str = strJ2;
                int i6 = size4;
                List list4 = list2;
                CategoryStyle categoryStyle4 = categoryStyle3;
                boolean z3 = z;
                Lazy lazy2 = lazy;
                ArrayList arrayList12 = arrayList8;
                arrayList12.add(g(list3, categoryStyle4, str, i2, i6, i5, z2, dishCollectionType, widgetId, contextMetadata, restaurant2, size5, false));
                size5 += list3.size();
                strJ2 = str;
                size4 = i6;
                size3 = i5;
                dishCollectionType = dishCollectionType;
                arrayList8 = arrayList12;
                lazy = lazy2;
                z = z3;
                i2 = i3;
                dVar = dVar;
                aVar2 = aVar3;
                size = i4;
                categoryStyle3 = categoryStyle4;
                list2 = list4;
            }
            String str2 = strJ2;
            int i7 = size4;
            List list5 = list2;
            int i8 = size;
            in.swiggy.android.mvvm.base.a aVar4 = aVar2;
            in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar2 = dVar;
            Lazy lazy3 = lazy;
            CategoryStyle categoryStyle5 = categoryStyle3;
            ArrayList arrayList13 = arrayList8;
            ArrayList arrayList14 = new ArrayList();
            if (!list.isEmpty()) {
                DishCollectionType.DISH_COLLECTION_TYPE_INVALID dish_collection_type_invalid = DishCollectionType.DISH_COLLECTION_TYPE_INVALID.INSTANCE;
                int i9 = 0;
                int size6 = 0;
                for (Object obj6 : CollectionsKt.M(list5, categoryStyle5.getLayout().getColumns())) {
                    int i10 = i9 + 1;
                    if (i9 < 0) {
                        a0.p();
                        throw null;
                    }
                    List list6 = (List) obj6;
                    ArrayList arrayList15 = arrayList14;
                    int size7 = list.size();
                    String widgetId2 = dVar2.getWidgetId();
                    RequestContextMetadata contextMetadata2 = dVar2.getContextMetadata();
                    RestaurantEntity restaurantEntityI2 = dVar2.c().i();
                    if (restaurantEntityI2 == null || (restaurant = restaurantEntityI2.getData()) == null) {
                        restaurant = new Restaurant();
                    }
                    arrayList15.add(g(list6, categoryStyle5, str2, i9, i7, size7, true, dish_collection_type_invalid, widgetId2, contextMetadata2, restaurant, size6, dVar2.d().b()));
                    size6 += list6.size();
                    arrayList14 = arrayList15;
                    i9 = i10;
                    arrayList13 = arrayList13;
                }
            }
            ArrayList<ListingCardEntity> arrayList16 = arrayList13;
            ArrayList arrayList17 = arrayList14;
            for (ListingCardEntity listingCardEntity2 : arrayList16) {
                in.swiggy.android.mvvm.base.a aVarC = this.f49578a.c(arrayList16.size(), listingCardEntity2, hVar.f55691f, null, (BusinessLine) lazy3.getF87262a(), null, null);
                if (aVarC != null) {
                    this.f49583g.getClass();
                    listingCardEntity2.setRelevance(dVar2.getRelevance());
                    arrayList2 = arrayList11;
                    arrayList2.add(aVarC);
                } else {
                    arrayList2 = arrayList11;
                }
                arrayList11 = arrayList2;
            }
            ArrayList arrayList18 = arrayList11;
            if (!arrayList17.isEmpty()) {
                ArrayList arrayList19 = new ArrayList();
                Iterator it2 = arrayList17.iterator();
                while (it2.hasNext()) {
                    in.swiggy.android.mvvm.base.a aVarC2 = this.f49578a.c(arrayList17.size(), (ListingCardEntity) it2.next(), hVar.f55691f, null, (BusinessLine) lazy3.getF87262a(), null, null);
                    if (aVarC2 != null) {
                        arrayList19.add(aVarC2);
                    }
                }
                in.swiggy.android.tejas.feature.menu.header.model.d dVarG = dVar2.c().g();
                if (dVarG != null && (cVarA = dVarG.a()) != null) {
                    strJ = cVarA.j();
                }
                e eVarD = dVar2.d();
                RequestContextMetadata contextMetadata3 = dVar2.getContextMetadata();
                eVarD.getClass();
                in.swiggy.android.mxn.oos.a aVar5 = new in.swiggy.android.mxn.oos.a(new in.swiggy.android.mxn.oos.b(arrayList19, i8, strJ, eVarD));
                aVar5.setContextMetadata(contextMetadata3);
                in.swiggy.android.mvvm.base.a aVarC3 = this.f49578a.c(0, aVar5, arrayList19, null, (BusinessLine) lazy3.getF87262a(), null, null);
                if (aVarC3 != null) {
                    arrayList18.add(aVarC3);
                }
            }
            if (aVar4 != null) {
                arrayList18.add(aVar4);
            }
        }
    }

    @Override // in.swiggy.android.feature.menuv2.usecase.impl.dishgrid.a
    public final ArrayList f(in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar, CategoryStyle categoryStyle, String str, boolean z, String str2) {
        Restaurant restaurant;
        dVar.getClass();
        categoryStyle.getClass();
        str2.getClass();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        List listH = dVar.c().h();
        DishCollectionType dishCollectionType = Intrinsics.e(dVar.c().d(), CategoryType.CATEGORY_TYPE_RECOMMENDED.INSTANCE) ? DishCollectionType.DISH_COLLECTION_TYPE_RECOMMENDED.INSTANCE : DishCollectionType.DISH_COLLECTION_TYPE_INVALID.INSTANCE;
        CategoryStyle categoryStyleC = dVar.c().c();
        Style style = (categoryStyleC != null ? categoryStyleC.getWidgetType() : null) == WidgetType.WIDGET_TYPE_DISH_FIRST_REVAMPED_V2 ? Style.DASHED : Style.NORMAL;
        ArrayList arrayList = new ArrayList();
        Integer numK = dVar.c().k();
        int iIntValue = numK != null ? numK.intValue() : 0;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listH) {
            if (obj instanceof MenuItemV2Entity) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayListM = CollectionsKt.M(arrayList2, categoryStyle.getLayout().getColumns());
        List listW0 = arrayListM;
        if (categoryStyle.getSupportsEvenItemsOnly()) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayListM) {
                if (((List) obj2).size() == categoryStyle.getLayout().getColumns()) {
                    arrayList3.add(obj2);
                }
            }
            listW0 = arrayList3;
        }
        if (iIntValue > 0 && listW0.size() >= iIntValue) {
            listW0 = CollectionsKt.w0(listW0, iIntValue);
        }
        int size = (!categoryStyle.getSupportsEvenItemsOnly() || listH.size() % 2 == 0) ? listH.size() : listH.size() - 1;
        int size2 = listW0.size();
        int i2 = 0;
        for (Object obj3 : listW0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            List list = (List) obj3;
            GridLayout gridLayoutB = a.b(categoryStyle, i2, size2, dVar.c().f() != null, style);
            List<MenuItemV2Entity> list2 = list;
            int i4 = i2;
            ArrayList arrayList4 = new ArrayList(b0.q(list2, 10));
            for (MenuItemV2Entity menuItemV2Entity : list2) {
                ListingMenuItem data = menuItemV2Entity.getData();
                RestaurantEntity restaurantEntityI = dVar.c().i();
                if (restaurantEntityI == null || (restaurant = restaurantEntityI.getData()) == null) {
                    restaurant = new Restaurant();
                }
                data.setRestaurant(restaurant);
                ListingMenuItem data2 = menuItemV2Entity.getData();
                CTA cta = menuItemV2Entity.getCta();
                AnalyticsData restaurantAnalyticsData = menuItemV2Entity.getRestaurantAnalyticsData();
                int i5 = ref$IntRef.f87427a;
                ref$IntRef.f87427a = i5 + 1;
                arrayList4.add(new in.swiggy.android.tejas.commons.feature.dishfirst.a(data2, cta, menuItemV2Entity.getData().getRestaurant().redirectionCta, restaurantAnalyticsData, true, Integer.valueOf(i5), false, 7936));
            }
            WidgetType widgetType = categoryStyle.getWidgetType();
            in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE.getClass();
            Ref$IntRef ref$IntRef2 = ref$IntRef;
            ArrayList arrayList5 = arrayList;
            GridEntity gridEntity = new GridEntity(new CardGrid(null, gridLayoutB, new GridDishFirstSection(arrayList4, widgetType, in.swiggy.android.tejas.feature.dishfirst.c.c(list), "", "", categoryStyle.getStyle(), dishCollectionType, str, i4 == 0, size, null, in.swiggy.android.tejas.feature.dishfirst.c.a(list), GridDishFirstSection.Source.CATEGORY, 1024, null), "", null, null, false, null, null, true, false, null, null, null, 15856, null), str2, null, null, null, false, null, null, null, 508, null);
            gridEntity.setContextMetadata(dVar.getContextMetadata());
            arrayList5.add(gridEntity);
            arrayList = arrayList5;
            i2 = i3;
            ref$IntRef = ref$IntRef2;
        }
        return arrayList;
    }
}
