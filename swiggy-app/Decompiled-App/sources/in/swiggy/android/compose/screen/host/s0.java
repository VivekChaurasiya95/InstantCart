package in.swiggy.android.compose.screen.host;

import android.view.View;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f35541a = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(15), false, -543320258);
    public static final androidx.compose.runtime.internal.f b = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.b(16), false, -2109582742);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f35542c = new androidx.compose.runtime.internal.f(new androidx.compose.animation.graphics.res.e(3), false, -425332106);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.compose.animation.core.x f35543d = new androidx.compose.animation.core.x(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i1 f35544e = new i1(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final androidx.compose.animation.core.x f35545f = new androidx.compose.animation.core.x(9);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.compose.animation.core.x f35546g = new androidx.compose.animation.core.x(10);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile q1 f35547h;

    public static final List A(ListingCardEntity listingCardEntity, Restaurant restaurant) {
        Restaurant data;
        Restaurant data2;
        listingCardEntity.getClass();
        if (listingCardEntity instanceof MenuItemV2Entity) {
            MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
            MenuItem menuItem = menuItemV2Entity.getData().getMenuItem();
            if (restaurant == null) {
                restaurant = menuItemV2Entity.getData().getRestaurant();
            }
            return kotlin.collections.z.c(new ListingMenuItem(menuItem, restaurant, menuItemV2Entity.getAnalyticsData(), null, null, 24, null));
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
            in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity;
            List<ListingCardEntity> listH = dVar.c().h();
            ArrayList arrayList = new ArrayList();
            for (ListingCardEntity listingCardEntity2 : listH) {
                RestaurantEntity restaurantEntityI = dVar.c().i();
                if (restaurantEntityI == null || (data2 = restaurantEntityI.getData()) == null) {
                    data2 = restaurant;
                }
                kotlin.collections.f0.u(A(listingCardEntity2, data2), arrayList);
            }
            return arrayList;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) {
            in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity;
            List<ListingCardEntity> listH2 = aVar.b().h();
            ArrayList arrayList2 = new ArrayList();
            for (ListingCardEntity listingCardEntity3 : listH2) {
                RestaurantEntity restaurantEntityI2 = aVar.b().i();
                if (restaurantEntityI2 == null || (data = restaurantEntityI2.getData()) == null) {
                    data = restaurant;
                }
                kotlin.collections.f0.u(A(listingCardEntity3, data), arrayList2);
            }
            return arrayList2;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
            List listF = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntity).b().f();
            ArrayList arrayList3 = new ArrayList();
            Iterator it = listF.iterator();
            while (it.hasNext()) {
                kotlin.collections.f0.u(A((ListingCardEntity) it.next(), restaurant), arrayList3);
            }
            return arrayList3;
        }
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b)) {
            return EmptyList.f87280a;
        }
        List listA = ((in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity).a().a();
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = listA.iterator();
        while (it2.hasNext()) {
            kotlin.collections.f0.u(A((MenuItemV2Entity) it2.next(), restaurant), arrayList4);
        }
        return arrayList4;
    }

    public static final List B(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        if (listingCardEntity instanceof MenuItemV2Entity) {
            return kotlin.collections.z.c(listingCardEntity);
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) {
            return ((in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity).a().a();
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
            List listH = ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity).c().h();
            ArrayList arrayList = new ArrayList();
            Iterator it = listH.iterator();
            while (it.hasNext()) {
                kotlin.collections.f0.u(B((ListingCardEntity) it.next()), arrayList);
            }
            return arrayList;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) {
            List listH2 = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity).b().h();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listH2.iterator();
            while (it2.hasNext()) {
                kotlin.collections.f0.u(B((ListingCardEntity) it2.next()), arrayList2);
            }
            return arrayList2;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
            List listF = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntity).b().f();
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = listF.iterator();
            while (it3.hasNext()) {
                kotlin.collections.f0.u(B((ListingCardEntity) it3.next()), arrayList3);
            }
            return arrayList3;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.carousel.model.c) {
            List listA = ((in.swiggy.android.tejas.feature.menu.carousel.model.c) listingCardEntity).a().a();
            ArrayList arrayList4 = new ArrayList();
            Iterator it4 = listA.iterator();
            while (it4.hasNext()) {
                MenuItemV2Entity menuItemV2EntityC = ((in.swiggy.android.tejas.feature.menu.carousel.model.b) it4.next()).c();
                if (menuItemV2EntityC != null) {
                    arrayList4.add(menuItemV2EntityC);
                }
            }
            return arrayList4;
        }
        if (!(listingCardEntity instanceof GridEntity)) {
            return EmptyList.f87280a;
        }
        GridEntity gridEntity = (GridEntity) listingCardEntity;
        GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
        GridDishFirstSection gridDishFirstSection = widgetItem instanceof GridDishFirstSection ? (GridDishFirstSection) widgetItem : null;
        List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items = gridDishFirstSection != null ? gridDishFirstSection.getItems() : null;
        if (items == null) {
            items = EmptyList.f87280a;
        }
        List<in.swiggy.android.tejas.commons.feature.dishfirst.a> list = items;
        ArrayList arrayList5 = new ArrayList(kotlin.collections.b0.q(list, 10));
        for (in.swiggy.android.tejas.commons.feature.dishfirst.a aVar : list) {
            MenuItemV2Entity menuItemV2Entity = new MenuItemV2Entity(aVar.getMenuItem(), aVar.getRestaurantAnalyticsData(), false, aVar.getMenuItem().getItemAnalyticsData(), aVar.getCta(), gridEntity.getWidgetId(), null, 64, null);
            menuItemV2Entity.setContextMetadata(gridEntity.getContextMetadata());
            arrayList5.add(menuItemV2Entity);
        }
        return arrayList5;
    }

    public static final List C(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        if (listingCardEntity instanceof MenuItemV2Entity) {
            return kotlin.collections.z.c(listingCardEntity);
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) {
            return ((in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity).a().a();
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
            List listH = ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity).c().h();
            ArrayList arrayList = new ArrayList();
            Iterator it = listH.iterator();
            while (it.hasNext()) {
                kotlin.collections.f0.u(C((ListingCardEntity) it.next()), arrayList);
            }
            return arrayList;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) {
            List listH2 = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity).b().h();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listH2.iterator();
            while (it2.hasNext()) {
                kotlin.collections.f0.u(C((ListingCardEntity) it2.next()), arrayList2);
            }
            return arrayList2;
        }
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e)) {
            return EmptyList.f87280a;
        }
        List listF = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntity).b().f();
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = listF.iterator();
        while (it3.hasNext()) {
            kotlin.collections.f0.u(C((ListingCardEntity) it3.next()), arrayList3);
        }
        return arrayList3;
    }

    public static final String D(MenuRoute menuRoute) {
        menuRoute.getClass();
        String strJ = J(menuRoute.f34496a);
        return strJ == null ? J(menuRoute.b) : strJ;
    }

    public static final long E(long j2, float f2, float f3, float f4, long j3) {
        int i2 = (int) (j2 >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32)) - Float.intBitsToFloat(i2);
        int i3 = (int) (j2 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L)) - Float.intBitsToFloat(i3);
        float fIntBitsToFloat3 = (((fIntBitsToFloat * f2) + Float.intBitsToFloat(i2)) - (fIntBitsToFloat2 * f3)) + f4;
        float f5 = fIntBitsToFloat2 * f2;
        float fIntBitsToFloat4 = f5 + (fIntBitsToFloat * f3) + Float.intBitsToFloat(i3);
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L);
    }

    public static final String F() {
        return androidx.compose.ui.unit.a.g();
    }

    public static final ArrayList G(List list, int i2, c8 c8Var) {
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        int i3 = 0;
        for (Object obj : list2) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            if (i3 == i2) {
                obj = c8Var;
            }
            arrayList.add(obj);
            i3 = i4;
        }
        return arrayList;
    }

    public static final v4 H(ComposeHostRoute composeHostRoute, f2 f2Var) {
        a3 a3VarA = f2Var.a(composeHostRoute);
        if (Intrinsics.e(a3VarA, z2.f35960a) || Intrinsics.e(a3VarA, y2.f35927a)) {
            return new v4(composeHostRoute, null);
        }
        if (a3VarA instanceof x2) {
            return null;
        }
        if (a3VarA != null) {
            androidx.work.impl.model.p.j();
            return null;
        }
        throw new IllegalStateException((kotlin.jvm.internal.q.a(composeHostRoute.getClass()).e() + " is not a registered ComposeHost route").toString());
    }

    public static final String I(MenuRoute menuRoute) {
        menuRoute.getClass();
        String strJ = J(menuRoute.f34496a);
        if (strJ != null || (strJ = J(menuRoute.b)) != null || (strJ = J(menuRoute.f34497c)) != null) {
            return strJ;
        }
        String strJ2 = J(menuRoute.f34498d);
        return strJ2 == null ? "Unknown restaurant" : strJ2;
    }

    public static final String J(String str) {
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        return str;
    }

    public static final in.swiggy.android.tejas.commons.oldapi.models.restaurant.a K(ListingCardEntity listingCardEntity) {
        CardGrid data;
        listingCardEntity.getClass();
        GridEntity gridEntity = listingCardEntity instanceof GridEntity ? (GridEntity) listingCardEntity : null;
        GridWidgetItem widgetItem = (gridEntity == null || (data = gridEntity.getData()) == null) ? null : data.getWidgetItem();
        if (widgetItem instanceof in.swiggy.android.tejas.commons.oldapi.models.restaurant.a) {
            return (in.swiggy.android.tejas.commons.oldapi.models.restaurant.a) widgetItem;
        }
        return null;
    }

    public static final in.swiggy.android.widget.compose.kit.h0 L(in.swiggy.android.widget.compose.kit.h0 h0Var, kotlinx.coroutines.d0 d0Var, kotlinx.coroutines.flow.m0 m0Var) {
        h0Var.getClass();
        d0Var.getClass();
        kotlinx.coroutines.flow.p0 p0Var = h0Var.f69889a;
        kotlinx.coroutines.flow.e0 e0VarU = kotlinx.coroutines.flow.i.u(new h1(p0Var, 2), d0Var, m0Var, M((in.swiggy.android.widget.compose.kit.c2) p0Var.getValue()));
        String str = h0Var.f69896i;
        return new in.swiggy.android.widget.compose.kit.h0(e0VarU, h0Var.t, h0Var.u, null, h0Var.f69890c, h0Var.f69891d, h0Var.f69892e, h0Var.f69893f, null, h0Var.f69895h, str, h0Var.f69897j, h0Var.v, null, null, null, 57608);
    }

    public static final in.swiggy.android.widget.compose.kit.c2 M(in.swiggy.android.widget.compose.kit.c2 c2Var) {
        c2Var.getClass();
        in.swiggy.android.widget.dish.compose.kit.b0 b0Var = c2Var instanceof in.swiggy.android.widget.dish.compose.kit.b0 ? (in.swiggy.android.widget.dish.compose.kit.b0) c2Var : null;
        if (b0Var == null) {
            return c2Var;
        }
        in.swiggy.android.widget.dish.compose.kit.a0 a0Var = b0Var.f70858h;
        return !a0Var.v ? b0Var : in.swiggy.android.widget.dish.compose.kit.b0.n(b0Var, in.swiggy.android.widget.dish.compose.kit.a0.a(a0Var, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, -2097153, 33554431));
    }

    public static final in.swiggy.android.widget.compose.kit.c2 N(in.swiggy.android.widget.compose.kit.c2 c2Var) {
        c2Var.getClass();
        in.swiggy.android.widget.grid.compose.i1 i1Var = c2Var instanceof in.swiggy.android.widget.grid.compose.i1 ? (in.swiggy.android.widget.grid.compose.i1) c2Var : null;
        if (i1Var == null) {
            return c2Var;
        }
        in.swiggy.android.widget.grid.compose.n nVar = i1Var.F;
        in.swiggy.android.widget.grid.compose.n nVar2 = new in.swiggy.android.widget.grid.compose.n(nVar.f71667a, nVar.b, nVar.f71668c, nVar.f71669d, nVar.f71670e, null, nVar.f71672g, nVar.f71673h);
        in.swiggy.android.widget.grid.compose.m1 m1Var = i1Var.K;
        return in.swiggy.android.widget.grid.compose.i1.n(i1Var, nVar2, null, m1Var != null ? new in.swiggy.android.widget.grid.compose.m1(m1Var.f71666a, null) : null, -1073741825, 47);
    }

    public static final kotlinx.collections.immutable.b O(List list, ArrayList arrayList, Function2 function2, Function1 function1) {
        int iNextIndex;
        list.getClass();
        if (arrayList.isEmpty()) {
            return org.slf4j.helpers.g.j0(list);
        }
        ArrayList<Pair> arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) it.next();
            in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar = (in.swiggy.android.widget.menu.cross.sell.compose.factory.f) pair.f87263a;
            in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) pair.b;
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (((Boolean) function2.invoke(((in.swiggy.android.widget.compose.kit.h0) listIterator.previous()).f69889a.getValue(), fVar.b)).booleanValue()) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            Pair pair2 = iNextIndex >= 0 ? new Pair(Integer.valueOf(iNextIndex), h0Var) : null;
            if (pair2 != null) {
                arrayList2.add(pair2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair3 : arrayList2) {
            Integer numValueOf = Integer.valueOf(((Number) pair3.f87263a).intValue());
            Object arrayList3 = linkedHashMap.get(numValueOf);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(numValueOf, arrayList3);
            }
            ((List) arrayList3).add((in.swiggy.android.widget.compose.kit.h0) pair3.b);
        }
        ListBuilder listBuilderB = kotlin.collections.z.b();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) obj;
            List list2 = (List) linkedHashMap.get(Integer.valueOf(i2));
            if (list2 != null) {
                h0Var2 = (in.swiggy.android.widget.compose.kit.h0) function1.invoke(h0Var2);
            }
            listBuilderB.add(h0Var2);
            if (list2 != null) {
                listBuilderB.addAll(list2);
            }
            i2 = i3;
        }
        return org.slf4j.helpers.g.j0(kotlin.collections.z.a(listBuilderB));
    }

    public static final kotlinx.collections.immutable.b P(ArrayList arrayList, kotlinx.coroutines.d0 d0Var) {
        d0Var.getClass();
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
        int i2 = 0;
        for (Object obj : arrayList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            in.swiggy.android.widget.compose.kit.h0 h0VarL = (in.swiggy.android.widget.compose.kit.h0) obj;
            in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) CollectionsKt.W(i3, arrayList);
            if ((h0VarL.f69889a.getValue() instanceof in.swiggy.android.widget.dish.compose.kit.b0) && h0Var != null && !(h0Var.f69889a.getValue() instanceof in.swiggy.android.widget.dish.compose.kit.b0)) {
                h0VarL = L(h0VarL, d0Var, new kotlinx.coroutines.flow.o0(0L, Long.MAX_VALUE));
            }
            arrayList2.add(h0VarL);
            i2 = i3;
        }
        return org.slf4j.helpers.g.j0(arrayList2);
    }

    public static final void a(y yVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVar2;
        yVar.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1279348795);
        if ((i2 & 6) == 0) {
            i3 = i2 | (i0Var.g(yVar) ? 4 : 2);
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 36.0f, 50.0f, 36.0f, 320.0f);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarN);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(yVar.f35919c, i0Var, 0), null, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(nVar, 250.0f), 125.0f), null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25016, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            com.facebook.internal.x.g(yVar.f35920d, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 36.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 2, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 28080, 0, 8128);
            com.facebook.internal.x.g(yVar.f35921e, TextStyleV2.BODY2_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 4, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 28080, 0, 8128);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.core.i1(yVar, qVar2, i2, 17);
        }
    }

    public static final void b(final boolean z, final boolean z2, final float f2, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, final int i2) {
        final androidx.compose.ui.q qVar2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1369751217);
        int i3 = i2 | (i0Var.h(z) ? 4 : 2) | (i0Var.h(z2) ? 32 : 16) | (i0Var.d(f2) ? 256 : 128) | 3072;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarB = androidx.compose.ui.draw.n.b(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b));
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.commonsui.ui.arch.b(17);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.layout.z2.a(androidx.compose.ui.semantics.r.a(qVarB, (Function1) objU), null, false, androidx.compose.runtime.internal.g.d(-775297991, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.screen.host.a0
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    boolean z3;
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fD = yVar.d();
                        i0Var2.j0(468356887);
                        androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                        in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
                        i0Var2.s(false);
                        long jL1 = wVar2.l1();
                        i0Var2.j0(468356887);
                        in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var2.k(z2Var);
                        i0Var2.s(false);
                        long jQ1 = wVar3.Q1();
                        float fV0 = ((androidx.compose.ui.unit.d) i0Var2.k(androidx.compose.ui.platform.i1.f8066h)).v0(fD);
                        if (fV0 < 1.0f) {
                            fV0 = 1.0f;
                        }
                        long jK = androidx.compose.ui.graphics.i0.k(0.3f, jL1, jQ1);
                        androidx.compose.animation.core.h0 h0VarB = androidx.compose.animation.core.u1.b(androidx.compose.animation.core.u1.h("collection_filter_shimmer", i0Var2, 0), -fV0, 2.0f * fV0, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1500, 0, androidx.compose.animation.core.a0.f2464d, 2), RepeatMode.Restart), "collection_filter_shimmer_offset", i0Var2, 28680, 0);
                        androidx.compose.ui.graphics.m0 m0VarG = com.moengage.pushbase.a.G(new Pair[]{new Pair(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), new androidx.compose.ui.graphics.a0(jL1)), new Pair(Float.valueOf(0.25f), new androidx.compose.ui.graphics.a0(jL1)), new Pair(Float.valueOf(0.499f), new androidx.compose.ui.graphics.a0(jK)), new Pair(Float.valueOf(0.501f), new androidx.compose.ui.graphics.a0(jK)), new Pair(Float.valueOf(0.75f), new androidx.compose.ui.graphics.a0(jL1)), new Pair(Float.valueOf(1.0f), new androidx.compose.ui.graphics.a0(jL1))}, (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue())) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue() + fV0)) << 32) | (((long) Float.floatToRawIntBits(fV0 * 0.36f)) & 4294967295L), 8);
                        androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarE2 = androidx.compose.foundation.layout.n2.e(nVar2, 1.0f);
                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, 0);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarE2);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, a0VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
                        androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                        androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
                        androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
                        if (z) {
                            i0Var2.j0(2126611714);
                            z3 = false;
                            s0.t(m0VarG, i0Var2, 0);
                        } else {
                            z3 = false;
                            i0Var2.j0(2120801663);
                        }
                        i0Var2.s(z3);
                        if (z2) {
                            i0Var2.j0(2126736427);
                            s0.c(m0VarG, i0Var2, z3 ? 1 : 0);
                            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(nVar2, 1.0f), 10.0f), com.moengage.pushbase.a.W(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.f7014j), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(444497534))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6), i0Var2, 6);
                            z3 = false;
                        } else {
                            i0Var2.j0(2120801663);
                        }
                        i0Var2.s(z3);
                        androidx.compose.foundation.layout.n1.a(i0Var2, androidx.compose.foundation.layout.n2.g(nVar2, f2));
                        i0Var2.j0(-1871033031);
                        for (int i4 = 0; i4 < 7; i4++) {
                            androidx.compose.foundation.layout.n1.a(i0Var2, androidx.compose.foundation.layout.n2.g(nVar2, 32.0f));
                            s0.v(m0VarG, i0Var2, 0);
                        }
                        i0Var2.s(false);
                        i0Var2.s(true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 3072, 6);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(z, z2, f2, qVar2, i2) { // from class: in.swiggy.android.compose.screen.host.b0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f34658a;
                public final /* synthetic */ boolean b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ float f34659c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.q f34660d;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    s0.b(this.f34658a, this.b, this.f34659c, this.f34660d, (androidx.compose.runtime.m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(androidx.compose.ui.graphics.m0 m0Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(763571923);
        int i3 = i2 | (i0Var.g(m0Var) ? 4 : 2);
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 6);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-1877809877);
            int i5 = 0;
            while (i5 < 5) {
                w(m0Var, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 5.0f, 10.0f, 5.0f, 1), i5 == 0 ? 56.0f : 100.0f), 27.0f), androidx.compose.foundation.shape.g.b(8.0f), i0Var, i3 & 14, 0);
                i5++;
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c0(m0Var, i2, i4);
        }
    }

    public static final void d(androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1188913305);
        int i3 = i2 | 6;
        int i4 = 0;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            i0Var.j0(468356887);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jR0 = wVar.r0();
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            final long jQ1 = wVar2.Q1();
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            final long jL1 = wVar3.l1();
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(androidx.compose.foundation.layout.n2.f3607c, jR0, androidx.compose.ui.graphics.i0.b);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.commonsui.ui.arch.b(23);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.layout.z2.a(androidx.compose.ui.semantics.r.a(qVarD, (Function1) objU), null, false, androidx.compose.runtime.internal.g.d(-1074161347, new kotlin.jvm.functions.c() { // from class: in.swiggy.android.compose.screen.host.o4
                @Override // kotlin.jvm.functions.c
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    yVar.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                    }
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                    if (i0Var2.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fD = yVar.d();
                        float f2 = ((androidx.compose.ui.unit.g) com.swiggy.gandalf.widgets.v2.h.n(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.unit.g(fD - 30.0f))).f8729a;
                        float f3 = 0.9f * f2;
                        float f4 = f2 * 0.1f;
                        androidx.compose.foundation.layout.k0 k0Var = androidx.compose.foundation.layout.n2.f3607c;
                        androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                        androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                        androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var2, 0);
                        int iHashCode = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var2.m();
                        androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, k0Var);
                        androidx.compose.ui.node.g.N0.getClass();
                        Function0 function0 = androidx.compose.ui.node.f.b;
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        Function2 function2 = androidx.compose.ui.node.f.f7797g;
                        androidx.compose.runtime.j.r(i0Var2, a0VarA, function2);
                        Function2 function3 = androidx.compose.ui.node.f.f7796f;
                        androidx.compose.runtime.j.r(i0Var2, kVarM, function3);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        Function2 function4 = androidx.compose.ui.node.f.f7800j;
                        androidx.compose.runtime.j.r(i0Var2, numValueOf, function4);
                        Function1 function1 = androidx.compose.ui.node.f.f7801k;
                        androidx.compose.runtime.j.q(i0Var2, function1);
                        Function2 function5 = androidx.compose.ui.node.f.f7794d;
                        androidx.compose.runtime.j.r(i0Var2, qVarD2, function5);
                        androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                        androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f, 3));
                        long j2 = jQ1;
                        androidx.compose.ui.graphics.u0 u0Var = androidx.compose.ui.graphics.i0.b;
                        androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(qVarA, j2, u0Var), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, 7);
                        androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var2, 0);
                        int iHashCode2 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                        androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarO);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, a0VarA2, function2);
                        androidx.compose.runtime.j.r(i0Var2, kVarM2, function3);
                        androidx.activity.a.u(iHashCode2, i0Var2, function4, i0Var2, function1);
                        androidx.compose.runtime.j.r(i0Var2, qVarD3, function5);
                        androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 500.0f), androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 24.0f, 3));
                        long j3 = jL1;
                        s0.e(fD, 0, j3, i0Var2, qVarA2);
                        s0.e(160.0f, 48, j3, i0Var2, androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(androidx.compose.foundation.layout.k.o(nVar, 20.0f, 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 160.0f), 16.0f), androidx.compose.foundation.shape.g.b(4.0f)));
                        s0.e(230.0f, 48, j3, i0Var2, androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(androidx.compose.foundation.layout.k.o(nVar, 20.0f, 10.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 230.0f), 16.0f), androidx.compose.foundation.shape.g.b(4.0f)));
                        androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 20.0f, 40.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12);
                        androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, 0);
                        int iHashCode3 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                        androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarO2);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, i2VarA, function2);
                        androidx.compose.runtime.j.r(i0Var2, kVarM3, function3);
                        androidx.activity.a.u(iHashCode3, i0Var2, function4, i0Var2, function1);
                        androidx.compose.runtime.j.r(i0Var2, qVarD4, function5);
                        s0.e(f3, 0, j3, i0Var2, androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(nVar, f3), 110.0f), androidx.compose.foundation.shape.g.b(4.0f)));
                        androidx.compose.foundation.layout.n1.a(i0Var2, androidx.compose.foundation.layout.n2.s(nVar, 10.0f));
                        s0.e(f4, 0, j3, i0Var2, androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(nVar, f4), 110.0f), androidx.compose.foundation.shape.g.b(4.0f)));
                        i0Var2.s(true);
                        i0Var2.s(true);
                        androidx.compose.ui.q qVarD5 = androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.e(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), j2, u0Var);
                        androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                        int iHashCode4 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                        androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarD5);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function0);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, z0VarD, function2);
                        androidx.compose.runtime.j.r(i0Var2, kVarM4, function3);
                        androidx.activity.a.u(iHashCode4, i0Var2, function4, i0Var2, function1);
                        androidx.compose.runtime.j.r(i0Var2, qVarD6, function5);
                        s0.e(fD, 0, j3, i0Var2, androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 400.0f), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)));
                        i0Var2.s(true);
                        i0Var2.s(true);
                    } else {
                        i0Var2.c0();
                    }
                    return Unit.f87273a;
                }
            }, i0Var), i0Var, 3072, 6);
            qVar = androidx.compose.ui.n.b;
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new p4(qVar, i2, i4);
        }
    }

    public static final void e(float f2, int i2, long j2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1700722899);
        int i3 = i2 | (i0Var.f(j2) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i3 |= i0Var.d(f2) ? 32 : 16;
        }
        int i4 = i3 | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            float fV0 = ((androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h)).v0(f2);
            if (fV0 < 1.0f) {
                fV0 = 1.0f;
            }
            androidx.compose.animation.core.h0 h0VarB = androidx.compose.animation.core.u1.b(androidx.compose.animation.core.u1.h("gourmet_loading_shimmer", i0Var, 0), -fV0, 2.0f * fV0, androidx.compose.animation.core.c.d(4, 0L, androidx.compose.animation.core.c.i(1000, 0, androidx.compose.animation.core.a0.f2464d, 2), RepeatMode.Restart), "gourmet_loading_shimmer_offset", i0Var, 28680, 0);
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(qVar, com.moengage.pushbase.a.G(new Pair[]{new Pair(Float.valueOf(0.25f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.3f, j2, 14))), new Pair(Float.valueOf(0.4995f), new androidx.compose.ui.graphics.a0(j2)), new Pair(Float.valueOf(0.5005f), new androidx.compose.ui.graphics.a0(j2)), new Pair(Float.valueOf(0.75f), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.3f, j2, 14)))}, (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue())) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(((Number) h0VarB.getValue()).floatValue() + fV0)) << 32) | (((long) Float.floatToRawIntBits(fV0 * 0.36397022f)) & 4294967295L), 8), null, 6), i0Var, 0);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q4(j2, f2, qVar, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [boolean, int] */
    public static final void f(f5 f5Var, boolean z, Function0 function0, Function0 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.n nVar;
        Function0 function2;
        Function2 function3;
        Function2 function4;
        androidx.compose.foundation.layout.f fVar;
        Function2 function5;
        ?? r6;
        boolean z2;
        Function0 function6;
        boolean z3;
        f5Var.getClass();
        String str = f5Var.f34897c;
        function0.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1502668762);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(f5Var) : i0Var.i(f5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.g(qVar) ? 16384 : 8192;
        }
        if (i0Var.Z(i3 & 1, (i3 & 9363) != 9362)) {
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(qVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.z2.m(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.ui.graphics.i0.b)), 64.0f);
            androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.f fVar3 = androidx.compose.foundation.layout.k.f3586a;
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(fVar3, fVar2, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarG);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function7 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function7);
            } else {
                i0Var.w0();
            }
            Function2 function8 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function9);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function10 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function10);
            Function1 function11 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function12);
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            int i4 = i3;
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z) {
                i0Var.j0(1769801185);
                androidx.compose.ui.q qVarThen = androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(nVar2, 44.0f), 56.0f).then(new androidx.compose.foundation.layout.v2(androidx.compose.ui.b.f6887j));
                Object objU = i0Var.U();
                if (objU == w0Var) {
                    objU = androidx.camera.camera2.internal.l.e(i0Var);
                }
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
                function5 = function8;
                fVar = fVar3;
                androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarThen, lVar, null, false, null, null, function0, 28);
                androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarI);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function7);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, z0VarD, function5);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function9);
                androidx.activity.a.u(iHashCode2, i0Var, function10, i0Var, function11);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function12);
                in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
                if (bVar == null) {
                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                    in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
                }
                in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
                function3 = function12;
                nVar = nVar2;
                function2 = function7;
                function4 = function9;
                r6 = 1;
                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, "Go back", null, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, false, i0Var, 3120, 20);
                i0Var.s(true);
                z2 = false;
            } else {
                nVar = nVar2;
                function2 = function7;
                function3 = function12;
                function4 = function9;
                fVar = fVar3;
                function5 = function8;
                r6 = 1;
                z2 = false;
                i0Var.j0(1767173284);
            }
            i0Var.s(z2);
            androidx.compose.ui.q qVarC = androidx.compose.foundation.layout.n2.c(androidx.compose.foundation.layout.k.o(new androidx.compose.foundation.layout.r1(1.0f, r6), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 1.0f);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.ui.q qVarI2 = androidx.compose.foundation.p.i(qVarC, (androidx.compose.foundation.interaction.l) objU2, null, false, null, null, function1, 28);
            ?? r11 = ((i4 & 14) == 4 || ((i4 & 8) != 0 && i0Var.i(f5Var))) ? r6 : 0;
            Object objU3 = i0Var.U();
            if (r11 != 0 || objU3 == w0Var) {
                objU3 = new eg(f5Var, 3);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.ui.semantics.r.b(qVarI2, r6, (Function1) objU3), z ? 0.0f : 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3589e, eVar, i0Var, 6);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarO);
            i0Var.n0();
            if (i0Var.S) {
                function6 = function2;
                i0Var.l(function6);
            } else {
                function6 = function2;
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function5);
            Function2 function13 = function4;
            androidx.compose.runtime.j.r(i0Var, kVarM3, function13);
            androidx.activity.a.u(iHashCode3, i0Var, function10, i0Var, function11);
            Function2 function14 = function3;
            androidx.compose.runtime.j.r(i0Var, qVarD3, function14);
            androidx.compose.ui.n nVar3 = nVar;
            androidx.compose.ui.q qVarH = androidx.compose.foundation.layout.n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, r6, nVar3);
            androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, eVar, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function13);
            androidx.activity.a.u(iHashCode4, i0Var, function10, i0Var, function11);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function14);
            androidx.compose.foundation.layout.i2 i2VarA2 = androidx.compose.foundation.layout.g2.a(fVar, fVar2, i0Var, 48);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, nVar3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function6);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function5);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function13);
            androidx.activity.a.u(iHashCode5, i0Var, function10, i0Var, function11);
            androidx.compose.runtime.j.r(i0Var, qVarD5, function14);
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(f5Var.f34899e, null, androidx.compose.foundation.layout.n2.o(nVar3, 20.0f), IconColor.COLOR_PRIMARY, false, i0Var, 3504, 16);
            androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.s(nVar3, 8.0f));
            com.facebook.internal.x.g(f5Var.b, TextStyleV2.HEADER2_NEUTRAL_BLACK, TextColor.TEXT_COLOR_HIGH_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
            i0Var = i0Var;
            androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.s(nVar3, 4.0f));
            in.swiggy.android.dls.icon.compose.b bVar3 = androidx.transition.o.f12124c;
            if (bVar3 == null) {
                bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_chevron_down_12dp);
                androidx.transition.o.f12124c = bVar3;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar3, null, androidx.compose.foundation.layout.n2.o(nVar3, 16.0f), IconColor.TEXT_COLOR_MED_EMPHASIS, false, i0Var, 3504, 16);
            i0Var.s(true);
            if (StringsKt.T(str)) {
                z3 = false;
                i0Var.j0(-1501037384);
            } else {
                i0Var.j0(-1495772499);
                com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_LOW_EMPHASIS, null, 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8104);
                i0Var = i0Var;
                z3 = false;
            }
            i0Var.s(z3);
            androidx.appcompat.widget.a1.x(i0Var, true, true, true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.material.y(f5Var, z, function0, function1, qVar, i2, 3);
        }
    }

    public static final void g(String str, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-573466879);
        int i3 = 2;
        int i4 = (i0Var.g(str) ? 4 : 2) | i2;
        if (!i0Var.Z(i4 & 1, (i4 & 3) != 2)) {
            i0Var.c0();
        } else {
            if (StringsKt.T(str)) {
                androidx.compose.runtime.y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new y8(str, i2, i3);
                    return;
                }
                return;
            }
            androidx.compose.foundation.p.a(coil.compose.b.h(str, i0Var, i4 & 14), null, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(androidx.compose.ui.n.b, 24.0f), 24.0f), null, androidx.compose.ui.layout.o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 25008, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        }
        androidx.compose.runtime.y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new y8(str, i2, 3);
        }
    }

    public static final void h(in.swiggy.android.widget.menu.header.compose.kit.a aVar, androidx.compose.ui.q qVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVar2;
        boolean z2;
        boolean z3;
        Function2 function2;
        Function1 function1;
        Function2 function3;
        Integer num;
        in.swiggy.android.widget.menu.header.compose.kit.a aVar2 = aVar;
        aVar2.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1967342457);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(aVar2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 3504;
        if (!i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            i0Var.c0();
            qVar2 = qVar;
            z2 = z;
        } else {
            if (!aVar2.b) {
                androidx.compose.runtime.y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new androidx.compose.foundation.lazy.m(aVar2, i2);
                    return;
                }
                return;
            }
            in.swiggy.android.widget.menu.header.compose.kit.o1 o1Var = aVar2.f75484j;
            List list = o1Var != null ? o1Var.f75592a : null;
            if (list == null) {
                list = EmptyList.f87280a;
            }
            List listC = list;
            if (listC.isEmpty()) {
                listC = kotlin.collections.z.c(aVar2.f75478d);
            }
            List list2 = listC;
            boolean zG = i0Var.g(list2);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = androidx.compose.runtime.j.p(0);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.g1 g1Var = (androidx.compose.runtime.g1) objU;
            int i5 = 1;
            Long lValueOf = o1Var != null ? Long.valueOf(o1Var.b) : null;
            boolean zG2 = i0Var.g(g1Var) | i0Var.g(o1Var) | i0Var.i(list2);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new MenuClosingTimerKt$MenuClosingTimer$2$1(o1Var, list2, g1Var, null);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.i(list2, lValueOf, (Function2) objU2, i0Var);
            String str = (String) CollectionsKt.W(((androidx.compose.runtime.s2) g1Var).i(), list2);
            if (str == null) {
                str = "";
            }
            String str2 = str;
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU3);
            }
            androidx.compose.animation.core.b bVar = (androidx.compose.animation.core.b) objU3;
            Object objU4 = i0Var.U();
            if (objU4 == w0Var) {
                objU4 = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                i0Var.t0(objU4);
            }
            androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU4;
            Object objU5 = i0Var.U();
            if (objU5 == w0Var) {
                objU5 = androidx.compose.runtime.t.n(0L);
                i0Var.t0(objU5);
            }
            androidx.compose.runtime.u2 u2Var = (androidx.compose.runtime.u2) objU5;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            boolean zG3 = i0Var.g(o1Var) | i0Var.i(bVar2);
            Object objU6 = i0Var.U();
            if (zG3 || objU6 == w0Var) {
                objU6 = new MenuClosingTimerKt$MenuClosingTimer$3$1(o1Var, bVar2, null);
                i0Var.t0(objU6);
            }
            androidx.compose.runtime.j.h(true, o1Var, null, (Function2) objU6, i0Var);
            Long lValueOf2 = Long.valueOf(aVar2.f75481g);
            boolean zI = i0Var.i(bVar) | ((i4 & 14) == 4) | i0Var.i(view);
            Object objU7 = i0Var.U();
            if (zI || objU7 == w0Var) {
                MenuClosingTimerKt$MenuClosingTimer$4$1 menuClosingTimerKt$MenuClosingTimer$4$1 = new MenuClosingTimerKt$MenuClosingTimer$4$1(aVar2, u2Var, bVar, view, null);
                i0Var.t0(menuClosingTimerKt$MenuClosingTimer$4$1);
                objU7 = menuClosingTimerKt$MenuClosingTimer$4$1;
            }
            androidx.compose.runtime.j.i(lValueOf2, o1Var, (Function2) objU7, i0Var);
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.compose.menu.c.menu_closing_timer_content_description, new Object[]{str2, aVar2.f75479e}, i0Var);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(30.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 60.0f));
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function4 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function4);
            Function2 function5 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function6 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function6);
            Function1 function7 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function7);
            Function2 function8 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function8);
            androidx.compose.ui.q qVarE = androidx.compose.foundation.layout.n2.e(nVar, 1.0f);
            boolean zI2 = i0Var.i(bVar) | i0Var.i(bVar2);
            Object objU8 = i0Var.U();
            if (zI2 || objU8 == w0Var) {
                objU8 = new w8(bVar, bVar2, i5);
                i0Var.t0(objU8);
            }
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(androidx.compose.ui.graphics.i0.h(qVarE, (Function1) objU8), (o1Var == null || (num = o1Var.f75594d) == null) ? androidx.compose.ui.graphics.i0.c(4279967268L) : androidx.compose.ui.graphics.i0.b(num.intValue()), androidx.compose.foundation.shape.g.b(28.0f)), o1Var != null ? 6.0f : 12.0f, o1Var != null ? 6.0f : 8.0f);
            boolean zG4 = i0Var.g(strZ);
            Object objU9 = i0Var.U();
            if (zG4 || objU9 == w0Var) {
                objU9 = new s3(strZ, 7);
                i0Var.t0(objU9);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarL, (Function1) objU9);
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6888k;
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function4);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function5);
            androidx.activity.a.u(iHashCode2, i0Var, function6, i0Var, function7);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function8);
            if (o1Var == null) {
                i0Var.j0(-510758628);
                z3 = false;
                l7.a(aVar2.f75480f, null, i0Var, 0);
                i0Var.s(false);
            } else {
                z3 = false;
                i0Var.j0(-510668542);
                g(o1Var.f75593c, i0Var, 0);
                i0Var.s(false);
            }
            androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.s(nVar, 8.0f));
            if (o1Var == null) {
                i0Var.j0(-510492555);
                function2 = function5;
                function3 = function4;
                function1 = function7;
                com.facebook.internal.x.g(str2, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.j2.a(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 7), 0, null, 0, false, null, false, null, null, null, i0Var, 432, 0, 8176);
                i0Var = i0Var;
                i0Var.s(z3);
            } else {
                boolean z4 = z3;
                function2 = function5;
                function1 = function7;
                function3 = function4;
                i0Var.j0(-510033135);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.j2.a(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 7);
                Object objU10 = i0Var.U();
                if (objU10 == w0Var) {
                    objU10 = new a8(15);
                    i0Var.t0(objU10);
                }
                androidx.compose.animation.f.b(str2, qVarO, (Function1) objU10, null, "menu-match-hour-message", null, f35542c, i0Var, 1597824, 40);
                i0Var.s(z4);
            }
            androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.s(nVar, 2.0f));
            androidx.compose.ui.q qVarL2 = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.f(androidx.compose.foundation.layout.n2.s(nVar, 64.0f), 1.0f, androidx.compose.ui.graphics.a0.c(0.3f, androidx.compose.ui.graphics.i0.c(4294967295L), 14), androidx.compose.foundation.shape.g.b(28.0f)), 6.0f, 4.0f);
            androidx.compose.foundation.layout.i2 i2VarA2 = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3589e, fVar, i0Var, 54);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarL2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function3);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function2);
            androidx.activity.a.u(iHashCode3, i0Var, function6, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function8);
            aVar2 = aVar;
            androidx.compose.runtime.i0 i0Var2 = i0Var;
            com.facebook.internal.x.g(aVar2.f75479e, TextStyleV2.BODY2_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, null, 1, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var2, 25008, 0, 8136);
            i0Var = i0Var2;
            androidx.appcompat.widget.a1.x(i0Var, true, true, true);
            z2 = true;
            qVar2 = nVar;
        }
        androidx.compose.runtime.y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new androidx.compose.foundation.text.selection.q0(aVar2, qVar2, z2, i2, 1);
        }
    }

    public static final void i(androidx.compose.ui.q qVar, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(570610728);
        if ((i2 & 48) == 0) {
            i3 = (i0Var.g(qVar) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(fVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 145) != 144)) {
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU;
            androidx.compose.ui.q qVarThen = qVar.then(androidx.compose.foundation.layout.n2.f3607c);
            Object objU2 = i0Var.U();
            if (objU2 == w0Var) {
                objU2 = new r1(19);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarThen, lVar, null, false, null, null, (Function0) objU2, 28);
            Object objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new a8(22);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.semantics.r.a(qVarI, (Function1) objU3);
            int i4 = (i3 << 3) & 7168;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarA);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            fVar.invoke(androidx.compose.foundation.layout.w.f3660a, i0Var, Integer.valueOf(((i4 >> 6) & 112) | 6));
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.text.contextmenu.internal.i(qVar, fVar, i2, 4, (byte) 0);
        }
    }

    public static final void j(String str, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        function0.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1501611249);
        int i3 = (i0Var.g(str) ? 32 : 16) | i2 | (i0Var.i(function0) ? 256 : 128) | 3072;
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(1495028049, new y6(i4, str, function0), i0Var);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            i(nVar, fVarD, i0Var, 438);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new ja(str, function0, qVar2, i2, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0127  */
    public static final void k(List list, boolean z, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        ArrayList arrayListS;
        boolean z2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(443539297);
        int i3 = i2 | (i0Var.i(list) ? 4 : 2) | (i0Var.h(z) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            boolean zG = i0Var.g(list) | ((i3 & 112) == 32);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                if (!z) {
                    arrayListS = androidx.activity.a.s(list);
                    Ref$IntRef ref$IntRef = new Ref$IntRef();
                    boolean z3 = true;
                    boolean z4 = false;
                    boolean z5 = false;
                    boolean z6 = true;
                    boolean z7 = false;
                    while (true) {
                        z2 = true;
                        if (ref$IntRef.f87427a >= list.size()) {
                            break;
                        }
                        if (z3) {
                            if (kc.l(ref$IntRef, list)) {
                                int i4 = ref$IntRef.f87427a;
                                List listSubList = list.subList(i4, i4 + 3);
                                arrayListS.add(new re(kc.o("a", listSubList), listSubList, z6));
                                ref$IntRef.f87427a += 3;
                                z6 = !z6;
                                z4 = true;
                            } else {
                                z5 = true;
                            }
                            z3 = false;
                        } else if (z4) {
                            if (kc.l(ref$IntRef, list)) {
                                int i5 = ref$IntRef.f87427a;
                                List listSubList2 = list.subList(i5, i5 + 3);
                                arrayListS.add(new se(kc.o("b", listSubList2), listSubList2));
                                ref$IntRef.f87427a += 3;
                            }
                            z5 = true;
                            z4 = false;
                        } else if (z5) {
                            if (z7 || !kc.l(ref$IntRef, list)) {
                                xe xeVar = (xe) list.get(ref$IntRef.f87427a);
                                arrayListS.add(new te("c_".concat(xeVar.f35908a), xeVar));
                                ref$IntRef.f87427a++;
                                if (kc.l(ref$IntRef, list)) {
                                    z3 = true;
                                    z5 = false;
                                } else {
                                    z5 = true;
                                }
                            } else {
                                z3 = true;
                                z5 = false;
                            }
                            z7 = !z7;
                        }
                    }
                } else {
                    arrayListS = androidx.activity.a.s(list);
                    int size = 0;
                    boolean z8 = true;
                    while (size < list.size()) {
                        if (list.size() - size >= 9) {
                            int i6 = size + 9;
                            List listSubList3 = list.subList(size, i6);
                            arrayListS.add(new ue(kc.o(PayUAnalyticsConstant.PA_CT_DATA_PARAM, listSubList3), listSubList3, z8));
                            z8 = !z8;
                            size = i6;
                        } else {
                            List listSubList4 = list.subList(size, list.size());
                            arrayListS.add(new ve(kc.o("e", listSubList4), listSubList4));
                            size = list.size();
                        }
                    }
                    z2 = true;
                }
                objU = arrayListS;
                i0Var.t0(objU);
            } else {
                z2 = true;
            }
            List list2 = (List) objU;
            androidx.compose.ui.platform.f2 f2Var = (androidx.compose.ui.platform.f2) i0Var.k(androidx.compose.ui.platform.i1.q);
            androidx.compose.ui.q qVarThen = qVar.then(androidx.compose.foundation.layout.n2.f3607c);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarThen, wVar.Q1(), androidx.compose.ui.graphics.i0.b);
            boolean zG2 = i0Var.g(f2Var);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new me(f2Var, 0);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarA = androidx.compose.ui.input.pointer.f0.a(qVarD, f2Var, (PointerInputEventHandler) objU2);
            androidx.compose.foundation.layout.c2 c2Var = new androidx.compose.foundation.layout.c2(16.0f, 6.0f, 16.0f, 116.0f);
            androidx.compose.foundation.layout.h hVar = new androidx.compose.foundation.layout.h(12.0f, z2, new androidx.appcompat.app.c0(false));
            boolean zI = i0Var.i(list2) | ((i3 & 896) == 256);
            Object objU3 = i0Var.U();
            if (zI || objU3 == w0Var) {
                objU3 = new t7(1, list2, function1);
                i0Var.t0(objU3);
            }
            androidx.compose.foundation.lazy.s.a(qVarA, null, c2Var, hVar, null, null, false, null, (Function1) objU3, i0Var, 24960, 490);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new defpackage.o(list, z, function1, qVar, i2, 9);
        }
    }

    public static final void l(xe xeVar, float f2, float f3, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.n nVar;
        androidx.compose.foundation.layout.w wVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1258581923);
        int i3 = i2 | (i0Var.g(xeVar) ? 4 : 2) | (i0Var.d(f2) ? 32 : 16) | (i0Var.d(f3) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024);
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(androidx.compose.ui.platform.i1.f8066h);
            int iS = dVar.S(f2);
            int iS2 = dVar.S(f3);
            String str = xeVar.f35910d;
            int i4 = xeVar.f35913g;
            boolean zG = i0Var.g(str) | i0Var.e(iS) | i0Var.e(iS2);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                objU = in.swiggy.android.widget.compose.kit.r.a(iS, iS2, 248, null, xeVar.f35910d, false, false, false, false);
                i0Var.t0(objU);
            }
            String str2 = (String) objU;
            i0Var.j0(1866375751);
            in.swiggy.android.dls.compose.theme.b0 b0Var = (in.swiggy.android.dls.compose.theme.b0) i0Var.k(in.swiggy.android.dls.compose.theme.c0.f44682a);
            i0Var.s(false);
            androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(b0Var.f44669a, i0Var, 0);
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.compose.menu.c.menu_pre_search_added_item, new Object[]{Integer.valueOf(i4)}, i0Var);
            String strM = xeVar.f35909c;
            if (i4 > 0) {
                strM = defpackage.w.m(strM, ", ", strZ);
            }
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarF = androidx.compose.foundation.p.f(androidx.compose.ui.draw.n.a(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(in.swiggy.android.widget.compose.kit.e.j(nVar2, "menu_pre_search_item"), f2), f3), androidx.compose.foundation.shape.g.b(16.0f)), 1.0f, in.swiggy.android.dls.compose.theme.a.r0, androidx.compose.foundation.shape.g.b(16.0f));
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarF, wVar2.r0(), androidx.compose.ui.graphics.i0.b);
            boolean zG2 = i0Var.g(strM);
            Object objU2 = i0Var.U();
            if (zG2 || objU2 == w0Var) {
                objU2 = new s3(strM, 9);
                i0Var.t0(objU2);
            }
            androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarD, false, (Function1) objU2);
            boolean z = (i3 & 7168) == 2048;
            int i5 = i3 & 14;
            boolean z2 = (i5 == 4) | z;
            Object objU3 = i0Var.U();
            if (z2 || objU3 == w0Var) {
                objU3 = new lc(10, function1, xeVar);
                i0Var.t0(objU3);
            }
            androidx.compose.ui.q qVarK = androidx.compose.foundation.p.k(qVarB, false, null, null, null, (Function0) objU3, 15);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarK);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            coil.compose.l.b(str2, null, in.swiggy.android.widget.compose.kit.e.j(androidx.compose.foundation.layout.n2.f3607c, "image_card"), cVarA0, cVarA0, cVarA0, null, null, null, androidx.compose.ui.layout.o.f7679a, null, i0Var, 299056, 6, 15296);
            i0Var = i0Var;
            String str3 = xeVar.f35911e;
            String str4 = (str3 == null || StringsKt.T(str3)) ? null : str3;
            androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3660a;
            if (str4 == null) {
                i0Var.j0(-1708709882);
                i0Var.s(false);
                wVar = wVar3;
                nVar = nVar2;
            } else {
                i0Var.j0(-1708709881);
                float f4 = 0.35f * f3;
                nVar = nVar2;
                wVar = wVar3;
                coil.compose.l.a(in.swiggy.android.widget.compose.kit.r.a(iS, dVar.S(f4), 232, null, str4, true, false, false, false), null, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.k.k(wVar3.a(nVar, androidx.compose.ui.b.f6880c), 8.0f), f4), null, null, androidx.compose.ui.layout.o.b, null, i0Var, 1572912, 952);
                i0Var.s(false);
            }
            m(xeVar, wVar.a(nVar, androidx.compose.ui.b.f6885h), i0Var, i5);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new u4(xeVar, f2, f3, function1, i2, 1);
        }
    }

    public static final void m(xe xeVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        boolean z;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1368696313);
        int i4 = i2 | (i0Var.g(xeVar) ? 4 : 2) | (i0Var.g(qVar) ? 32 : 16);
        int i5 = 0;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            boolean z2 = xeVar.f35913g > 0;
            i0Var.j0(468356887);
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jB = wVar.B();
            androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, androidx.compose.foundation.p.c(androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.e(qVar, 1.0f), 40.0f), com.moengage.pushbase.a.W(kotlin.collections.a0.j(new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(z2 ? 0.5f : 0.0f, jB, 14)), new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.a0.c(0.9f, jB, 14))), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), null, 6));
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(z2 ? androidx.compose.ui.b.f6882e : androidx.compose.ui.b.f6884g, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2) {
                i0Var.j0(347420319);
                String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.compose.menu.c.menu_pre_search_added_item, new Object[]{Integer.valueOf(xeVar.f35913g)}, i0Var);
                TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                Object objU = i0Var.U();
                if (objU == w0Var) {
                    objU = new le(i5);
                    i0Var.t0(objU);
                }
                com.facebook.internal.x.g(strZ, textStyleV2, textColor, androidx.compose.ui.semantics.r.a(nVar, (Function1) objU), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var = i0Var;
                i0Var.s(false);
                z = true;
            } else {
                i0Var.j0(347971747);
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 7);
                androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(new androidx.compose.foundation.layout.h(4.0f, true, new androidx.appcompat.app.c0(false)), androidx.compose.ui.b.f6888k, i0Var, 54);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarO);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function0);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
                androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
                int i6 = pe.f35397a[xeVar.f35912f.ordinal()];
                if (i6 == 1) {
                    i3 = in.swiggy.android.dls.i.dls_ic_veg_12dp;
                } else {
                    if (i6 != 2) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    i3 = in.swiggy.android.dls.i.dls_ic_non_veg_12dp;
                }
                androidx.compose.ui.graphics.painter.c cVarA0 = com.google.android.play.core.appupdate.b.A0(i3, i0Var, 0);
                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.n2.o(nVar, 12.0f);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
                i0Var.s(false);
                androidx.compose.foundation.p.a(cVarA0, null, androidx.compose.foundation.p.d(qVarO2, wVar2.Q1(), androidx.compose.foundation.shape.g.f4514a), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 56, 120);
                String str = xeVar.f35909c;
                TextStyleV2 textStyleV3 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                TextColor textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                Object objU2 = i0Var.U();
                if (objU2 == w0Var) {
                    objU2 = new le(1);
                    i0Var.t0(objU2);
                }
                com.facebook.internal.x.g(str, textStyleV3, textColor2, androidx.compose.ui.semantics.r.a(nVar, (Function1) objU2), 1, null, 2, false, null, false, null, null, null, i0Var, 1597872, 0, 8096);
                i0Var = i0Var;
                z = true;
                i0Var.s(true);
                i0Var.s(false);
            }
            i0Var.s(z);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h7(xeVar, qVar, i2, 12);
        }
    }

    public static final void n(List list, Function1 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        list.getClass();
        function1.getClass();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1281357400);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            androidx.compose.foundation.layout.z2.a(qVar, null, false, androidx.compose.runtime.internal.g.d(543700802, new y6(3, list, function1), i0Var), i0Var, ((i3 >> 6) & 14) | 3072, 6);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new je(list, function1, qVar, i2, 0);
        }
    }

    public static final void o(re reVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-175247725);
        int i3 = (i0Var.g(reVar) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.layout.z2.a(androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), null, false, androidx.compose.runtime.internal.g.d(-1101235863, new y6(5, reVar, function1), i0Var), i0Var, 3078, 6);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h7(reVar, function1, i2, 11);
        }
    }

    public static final void p(se seVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1293731029);
        int i3 = 4;
        int i4 = (i0Var.g(seVar) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.foundation.layout.z2.a(androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), null, false, androidx.compose.runtime.internal.g.d(367742891, new y6(i3, seVar, function1), i0Var), i0Var, 3078, 6);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h7(seVar, function1, i2, 10);
        }
    }

    public static final void q(te teVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1532257513);
        int i3 = (i0Var.g(teVar) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.layout.z2.a(androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), null, false, androidx.compose.runtime.internal.g.d(1836721645, new y6(7, teVar, function1), i0Var), i0Var, 3078, 6);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h7(teVar, function1, i2, 14);
        }
    }

    public static final void r(ue ueVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-63278759);
        int i3 = (i0Var.g(ueVar) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.layout.z2.a(androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), null, false, androidx.compose.runtime.internal.g.d(-989266897, new y6(6, ueVar, function1), i0Var), i0Var, 3078, 6);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h7(ueVar, function1, i2, 13);
        }
    }

    public static final void s(ve veVar, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(1405699995);
        int i3 = (i0Var.g(veVar) ? 4 : 2) | i2 | (i0Var.i(function1) ? 32 : 16);
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            androidx.compose.foundation.layout.z2.a(androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), null, false, androidx.compose.runtime.internal.g.d(479711857, new y6(8, veVar, function1), i0Var), i0Var, 3078, 6);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h7(veVar, function1, i2, 9);
        }
    }

    public static final void t(androidx.compose.ui.graphics.m0 m0Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.graphics.m0 m0Var2 = m0Var;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1305234931);
        int i3 = i2 | (i0Var.g(m0Var2) ? 4 : 2);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 16.0f, 5.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 4);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-1102228961);
            for (int i5 = 0; i5 < 6; i5++) {
                androidx.compose.ui.q qVarS = androidx.compose.foundation.layout.n2.s(nVar, 48.0f);
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.n, i0Var, 48);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarS);
                androidx.compose.ui.node.g.N0.getClass();
                Function0 function1 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function1);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                int i6 = (i3 & 14) | 48;
                w(m0Var2, androidx.compose.foundation.layout.n2.o(nVar, 48.0f), androidx.compose.foundation.shape.g.f4514a, i0Var, i6, 0);
                androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.g(nVar, 2.0f));
                m0Var2 = m0Var;
                w(m0Var2, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n2.s(nVar, 45.0f), 12.0f), androidx.compose.foundation.shape.g.b(12.0f), i0Var, i6, 0);
                i0Var.s(true);
                androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.s(nVar, 12.0f));
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c0(m0Var2, i2, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:30:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    public static final void u(final androidx.compose.ui.graphics.m0 m0Var, float f2, final float f3, float f4, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        float f5;
        boolean z;
        float f6;
        androidx.compose.runtime.y1 y1VarW;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1278885304);
        int i4 = (i0Var.g(m0Var) ? 4 : 2) | i2;
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                f5 = f4;
                i4 |= i0Var.d(f5) ? Barcode.FORMAT_PDF417 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                if (i5 != 0) {
                    f5 = 0.0f;
                }
                f6 = f2;
                w(m0Var, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, 1, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11)), f6), null, i0Var, i4 & 14, 4);
            } else {
                f6 = f2;
                i0Var.c0();
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                final float f7 = f6;
                final float f8 = f5;
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.d0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        s0.u(m0Var, f7, f3, f8, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i4 |= 3072;
        f5 = f4;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            if (i5 != 0) {
                f5 = 0.0f;
            }
            f6 = f2;
            w(m0Var, androidx.compose.foundation.layout.n2.g(androidx.compose.foundation.layout.n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f5, 1, androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.e(androidx.compose.ui.n.b, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11)), f6), null, i0Var, i4 & 14, 4);
        } else {
            f6 = f2;
            i0Var.c0();
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            final float f9 = f6;
            final float f10 = f5;
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.compose.screen.host.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    s0.u(m0Var, f9, f3, f10, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void v(androidx.compose.ui.graphics.m0 m0Var, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.graphics.m0 m0Var2 = m0Var;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(761412085);
        int i3 = (i0Var.g(m0Var2) ? 4 : 2) | i2;
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.n2.e(nVar, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
            androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            int i4 = i3 & 14;
            w(m0Var2, androidx.compose.foundation.layout.n2.p(nVar, 88.0f, 108.0f), null, i0Var, i4 | 48, 4);
            i0Var = i0Var;
            androidx.compose.foundation.layout.n1.a(i0Var, androidx.compose.foundation.layout.n2.s(nVar, 16.0f));
            androidx.compose.ui.q qVarG = androidx.compose.foundation.layout.n2.g(new androidx.compose.foundation.layout.r1(1.0f, true), 108.0f);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            m0Var2 = m0Var;
            u(m0Var2, 10.0f, 44.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, i4 | 432, 8);
            int i5 = i4 | 3504;
            u(m0Var2, 14.0f, 110.0f, 22.0f, i0Var, i5, 0);
            u(m0Var2, 8.0f, 24.0f, 48.0f, i0Var, i5, 0);
            u(m0Var2, 2.0f, 24.0f, 70.0f, i0Var, i5, 0);
            u(m0Var2, 20.0f, 44.0f, 86.0f, i0Var, i5, 0);
            i0Var.s(true);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new c0(m0Var2, i2, 2);
        }
    }

    public static final void w(androidx.compose.ui.graphics.m0 m0Var, androidx.compose.ui.q qVar, androidx.compose.ui.graphics.z0 z0Var, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        androidx.compose.ui.graphics.z0 z0Var2;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-195882837);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.g(m0Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.g(qVar) ? 32 : 16;
        }
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= i0Var.g(z0Var) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            z0Var2 = i5 != 0 ? androidx.compose.ui.graphics.i0.b : z0Var;
            androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(androidx.compose.ui.draw.n.a(qVar, z0Var2), m0Var, null, 6), i0Var, 0);
        } else {
            i0Var.c0();
            z0Var2 = z0Var;
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.lazy.layout.y0(m0Var, qVar, z0Var2, i2, i3, 5);
        }
    }

    public static void x(String str) {
        str.getClass();
        q1 q1Var = f35547h;
        if (Intrinsics.e(q1Var != null ? q1Var.f35433a : null, str)) {
            f35547h = null;
        }
    }

    public static final boolean y(ListingCardEntity listingCardEntity) {
        List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items;
        listingCardEntity.getClass();
        if (listingCardEntity instanceof MenuItemV2Entity) {
            return true;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
            List listH = ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity).c().h();
            if ((listH instanceof Collection) && listH.isEmpty()) {
                return false;
            }
            Iterator it = listH.iterator();
            while (it.hasNext()) {
                if (y((ListingCardEntity) it.next())) {
                    return true;
                }
            }
            return false;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) {
            List listH2 = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity).b().h();
            if ((listH2 instanceof Collection) && listH2.isEmpty()) {
                return false;
            }
            Iterator it2 = listH2.iterator();
            while (it2.hasNext()) {
                if (y((ListingCardEntity) it2.next())) {
                    return true;
                }
            }
            return false;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
            List listF = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntity).b().f();
            if ((listF instanceof Collection) && listF.isEmpty()) {
                return false;
            }
            Iterator it3 = listF.iterator();
            while (it3.hasNext()) {
                if (y((ListingCardEntity) it3.next())) {
                    return true;
                }
            }
            return false;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.carousel.model.c) {
            List listA = ((in.swiggy.android.tejas.feature.menu.carousel.model.c) listingCardEntity).a().a();
            if ((listA instanceof Collection) && listA.isEmpty()) {
                return false;
            }
            Iterator it4 = listA.iterator();
            while (it4.hasNext()) {
                if (((in.swiggy.android.tejas.feature.menu.carousel.model.b) it4.next()).c() != null) {
                    return true;
                }
            }
            return false;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) {
            return !((in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity).a().a().isEmpty();
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) {
            List listD = ((in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) listingCardEntity).d();
            if ((listD instanceof Collection) && listD.isEmpty()) {
                return false;
            }
            Iterator it5 = listD.iterator();
            while (it5.hasNext()) {
                if (y((ListingCardEntity) it5.next())) {
                    return true;
                }
            }
            return false;
        }
        if (listingCardEntity instanceof MenuComboEntity) {
            return true;
        }
        if (listingCardEntity instanceof GridEntity) {
            GridWidgetItem widgetItem = ((GridEntity) listingCardEntity).getData().getWidgetItem();
            GridDishFirstSection gridDishFirstSection = widgetItem instanceof GridDishFirstSection ? (GridDishFirstSection) widgetItem : null;
            if (gridDishFirstSection != null && (items = gridDishFirstSection.getItems()) != null && (!items.isEmpty())) {
                return true;
            }
        }
        return false;
    }

    public static final float z(wb wbVar, vb vbVar) {
        Object next;
        int i2 = vbVar.f35803d;
        Iterator it = wbVar.f35846h.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((vb) next).f35801a.equals(wbVar.f35842d));
        vb vbVar2 = (vb) next;
        return i2 >= (vbVar2 != null ? vbVar2.f35803d : i2) ? 1.0f : -1.0f;
    }
}
