package in.swiggy.android.feature.menuv2.usecase.impl.dishgrid;

import com.swiggy.presentation.food.v2.CategoryType;
import com.swiggy.presentation.food.v2.DishCollectionType;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dash.timeline.list.viewModel.t;
import in.swiggy.android.menu.category.h;
import in.swiggy.android.menu.category.m;
import in.swiggy.android.menucommons.intefaces.c;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.CategoryStyle;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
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
import in.swiggy.android.tejas.feature.menu.itemcategory.models.d;
import in.swiggy.android.tejas.feature.menu.nestedCategory.model.e;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widgetitem.dishfirst.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.feature.listing.factories.c f49578a;
    public final in.swiggy.android.differentialapps.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f49579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f49580d;

    public a(String str, in.swiggy.android.feature.listing.factories.c cVar, in.swiggy.android.differentialapps.b bVar, in.swiggy.android.commons.utils.a aVar, IFeatureFlags iFeatureFlags) {
        str.getClass();
        cVar.getClass();
        bVar.getClass();
        aVar.getClass();
        iFeatureFlags.getClass();
        this.f49578a = cVar;
        this.b = bVar;
        this.f49579c = iFeatureFlags;
        this.f49580d = LazyKt.lazy(new in.swiggy.android.feature.landing.service.a(this, 3));
    }

    public static GridLayout b(CategoryStyle categoryStyle, int i2, int i3, boolean z, Style style) {
        categoryStyle.getClass();
        style.getClass();
        if (i2 == 0) {
            return GridLayout.copy$default(categoryStyle.getLayout(), 0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, ContainerStyle.copy$default(categoryStyle.getLayout().getContainerStyle(), Padding.copy$default(categoryStyle.getLayout().getContainerStyle().getContainerPadding(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (z || i3 != 1) ? categoryStyle.getLayout().getContainerStyle().getContainerPadding().getBottom() : 0.0f, 5, null), null, null, null, null, null, null, null, null, 510, null), null, false, (z || i3 != 1) ? null : new SeparatorConfig(false, null, new SeparatorStyle("#1502060C", 1.0f, new Padding(16.0f, 24.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), style), null, null, 1, null), null, null, null, new WidgetTheme(new ThemeInfo(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR, ThemeType.THEME_TYPE_LIGHT), null), null, null, null, null, null, null, null, null, 16742143, null);
        }
        if (i2 != i3 - 1) {
            return categoryStyle.getLayout();
        }
        return GridLayout.copy$default(categoryStyle.getLayout(), 0, 0, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, ContainerStyle.copy$default(categoryStyle.getLayout().getContainerStyle(), Padding.copy$default(categoryStyle.getLayout().getContainerStyle().getContainerPadding(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 7, null), null, null, null, null, null, null, null, null, 510, null), null, false, !z ? new SeparatorConfig(false, null, new SeparatorStyle("#1502060C", 1.0f, new Padding(16.0f, 24.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), style), null, null, 1, null) : null, null, null, null, new WidgetTheme(new ThemeInfo(in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR, ThemeType.THEME_TYPE_LIGHT), null), null, null, null, null, null, null, null, null, 16742143, null);
    }

    public static void d(a aVar, h hVar, String str, BusinessLine businessLine, int i2) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            aVar.b.getClass();
            businessLine = BusinessLine.Food;
        }
        aVar.c(hVar, str2, null, businessLine, null);
    }

    @Override // in.swiggy.android.menucommons.intefaces.c
    public void a(h hVar) {
        d(this, hVar, null, null, 30);
    }

    public final void c(h hVar, String str, in.swiggy.android.docamerapaybill.fragments.a aVar, BusinessLine businessLine, String str2) {
        businessLine.getClass();
        CategoryStyle categoryStyle = hVar.f55696k;
        ArrayList arrayList = hVar.f55691f;
        if (categoryStyle == null) {
            return;
        }
        ListingCardEntity listingCardEntity = hVar.f55690e;
        if (listingCardEntity instanceof d) {
            d dVar = (d) listingCardEntity;
            List listH = dVar.c().h();
            in.swiggy.android.mvvm.base.a aVar2 = CollectionsKt.d0(arrayList) instanceof in.swiggy.android.menu.category.d ? (in.swiggy.android.mvvm.base.a) CollectionsKt.c0(arrayList) : null;
            arrayList.clear();
            boolean z = false;
            ArrayList arrayListF = f(dVar, categoryStyle, hVar.f55689d.j(), businessLine == BusinessLine.DigitalMenu, str2 == null ? dVar.getWidgetId() : str2);
            HashMap mapE = dVar.getWidgetType() == WidgetType.WIDGET_TYPE_DIGITAL_MENU ? p0.e(new Pair(q.a(u.class), WidgetVariant.VARIANT_DO_DIGITAL_MENU)) : null;
            if (arrayListF.size() > 2 && !((Boolean) this.f49580d.getF87262a()).booleanValue()) {
                z = true;
            }
            arrayList.addAll(g0.g(arrayListF, z, new t(this, listH, hVar, mapE, businessLine, str, aVar, dVar)));
            if (aVar2 != null) {
                arrayList.add(aVar2);
            }
        }
    }

    public final void e(m mVar, String str, BusinessLine businessLine) {
        boolean z;
        ArrayList arrayList;
        businessLine.getClass();
        e eVar = mVar.f55713e;
        CategoryStyle categoryStyleC = eVar.b().c();
        ArrayList arrayList2 = mVar.f55714f;
        if (categoryStyleC == null) {
            return;
        }
        List listF = eVar.b().f();
        boolean z2 = false;
        BusinessLine businessLine2 = businessLine;
        boolean z3 = businessLine2 == BusinessLine.DigitalMenu;
        arrayList2.clear();
        String strF = mVar.f55712d.f();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        List listF2 = eVar.b().f();
        DishCollectionType.DISH_COLLECTION_TYPE_INVALID dish_collection_type_invalid = DishCollectionType.DISH_COLLECTION_TYPE_INVALID.INSTANCE;
        ArrayList arrayList3 = new ArrayList();
        int iG = eVar.b().g();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : listF2) {
            if (obj instanceof MenuItemV2Entity) {
                arrayList4.add(obj);
            }
        }
        ArrayList arrayListM = CollectionsKt.M(arrayList4, categoryStyleC.getLayout().getColumns());
        ArrayList arrayList5 = arrayListM;
        if (categoryStyleC.getSupportsEvenItemsOnly()) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj2 : arrayListM) {
                if (((List) obj2).size() == categoryStyleC.getLayout().getColumns()) {
                    arrayList6.add(obj2);
                }
            }
            arrayList5 = arrayList6;
        }
        boolean z4 = true;
        List listW0 = arrayList5;
        if (iG > 0) {
            int size = arrayList5.size();
            listW0 = arrayList5;
            if (size >= iG) {
                listW0 = CollectionsKt.w0(arrayList5, iG);
            }
        }
        int size2 = (!categoryStyleC.getSupportsEvenItemsOnly() || listF2.size() % 2 == 0) ? listF2.size() : listF2.size() - 1;
        int size3 = listW0.size();
        int i2 = 0;
        for (Object obj3 : listW0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            List list = (List) obj3;
            GridLayout gridLayoutB = b(categoryStyleC, i2, size3, z2, Style.NORMAL);
            List<MenuItemV2Entity> list2 = list;
            ArrayList arrayList7 = new ArrayList(b0.q(list2, 10));
            for (MenuItemV2Entity menuItemV2Entity : list2) {
                ListingMenuItem data = menuItemV2Entity.getData();
                CTA cta = menuItemV2Entity.getCta();
                AnalyticsData analyticsData = z3 ? menuItemV2Entity.getAnalyticsData() : menuItemV2Entity.getRestaurantAnalyticsData();
                int i4 = ref$IntRef.f87427a;
                ref$IntRef.f87427a = i4 + 1;
                arrayList7.add(new in.swiggy.android.tejas.commons.feature.dishfirst.a(data, cta, menuItemV2Entity.getData().getRestaurant().redirectionCta, analyticsData, true, Integer.valueOf(i4), false, 7936));
                eVar = eVar;
            }
            e eVar2 = eVar;
            WidgetType widgetType = categoryStyleC.getWidgetType();
            in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE.getClass();
            GridEntity gridEntity = new GridEntity(new CardGrid(null, gridLayoutB, new GridDishFirstSection(arrayList7, widgetType, in.swiggy.android.tejas.feature.dishfirst.c.c(list), "", "", categoryStyleC.getStyle(), dish_collection_type_invalid, strF, i2 == 0, size2, null, in.swiggy.android.tejas.feature.dishfirst.c.a(list), GridDishFirstSection.Source.CATEGORY, 1024, null), "", null, null, false, null, null, true, false, null, null, null, 15856, null), eVar2.getWidgetId(), null, null, null, false, null, null, null, 508, null);
            gridEntity.setContextMetadata(eVar2.getContextMetadata());
            arrayList3.add(gridEntity);
            i2 = i3;
            eVar = eVar2;
            z2 = false;
        }
        HashMap mapE = z3 ? p0.e(new Pair(q.a(u.class), WidgetVariant.VARIANT_DO_DIGITAL_MENU)) : null;
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            HashMap map = mapE;
            in.swiggy.android.mvvm.base.a aVarC = this.f49578a.c(listF.size(), (ListingCardEntity) it.next(), arrayList2, map, businessLine2, null, null);
            if (aVarC != null) {
                z = z4;
                if ((!StringsKt.T(str)) == z) {
                    in.swiggy.android.mxn.grid.basevm.d dVar = aVarC instanceof in.swiggy.android.mxn.grid.basevm.d ? (in.swiggy.android.mxn.grid.basevm.d) aVarC : null;
                    if (dVar != null && (arrayList = dVar.I) != null) {
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj4 : arrayList) {
                            if (obj4 instanceof in.swiggy.android.widgetitem.dishfirst.kit.interfaces.a) {
                                arrayList8.add(obj4);
                            }
                        }
                        Iterator it2 = arrayList8.iterator();
                        while (it2.hasNext()) {
                            o oVar = (o) ((in.swiggy.android.widgetitem.dishfirst.kit.interfaces.a) it2.next());
                            oVar.getClass();
                            oVar.K = str;
                        }
                    }
                }
                arrayList2.add(aVarC);
            } else {
                z = z4;
            }
            businessLine2 = businessLine;
            z4 = z;
            mapE = map;
        }
    }

    public ArrayList f(d dVar, CategoryStyle categoryStyle, String str, boolean z, String str2) {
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
            GridLayout gridLayoutB = b(categoryStyle, i2, size2, dVar.c().f() != null, style);
            AnalyticsData analyticsDataB = dVar.b();
            List<MenuItemV2Entity> list2 = list;
            int i4 = i2;
            ArrayList arrayList4 = new ArrayList(b0.q(list2, 10));
            for (MenuItemV2Entity menuItemV2Entity : list2) {
                AnalyticsData analyticsData = z ? menuItemV2Entity.getAnalyticsData() : menuItemV2Entity.getRestaurantAnalyticsData();
                ListingMenuItem data = menuItemV2Entity.getData();
                CTA cta = menuItemV2Entity.getCta();
                int i5 = ref$IntRef.f87427a;
                ref$IntRef.f87427a = i5 + 1;
                arrayList4.add(new in.swiggy.android.tejas.commons.feature.dishfirst.a(data, cta, menuItemV2Entity.getData().getRestaurant().redirectionCta, analyticsData, true, Integer.valueOf(i5), false, 7936));
            }
            WidgetType widgetType = categoryStyle.getWidgetType();
            in.swiggy.android.tejas.feature.dishfirst.c.INSTANCE.getClass();
            Ref$IntRef ref$IntRef2 = ref$IntRef;
            ArrayList arrayList5 = arrayList;
            GridEntity gridEntity = new GridEntity(new CardGrid(null, gridLayoutB, new GridDishFirstSection(arrayList4, widgetType, in.swiggy.android.tejas.feature.dishfirst.c.c(list), "", "", categoryStyle.getStyle(), dishCollectionType, str, i4 == 0, size, null, in.swiggy.android.tejas.feature.dishfirst.c.a(list), GridDishFirstSection.Source.CATEGORY, 1024, null), "", null, null, false, analyticsDataB, null, true, false, null, null, null, 15728, null), str2, null, null, null, false, null, null, null, 508, null);
            gridEntity.setContextMetadata(dVar.getContextMetadata());
            arrayList5.add(gridEntity);
            arrayList = arrayList5;
            i2 = i3;
            ref$IntRef = ref$IntRef2;
        }
        return arrayList;
    }
}
