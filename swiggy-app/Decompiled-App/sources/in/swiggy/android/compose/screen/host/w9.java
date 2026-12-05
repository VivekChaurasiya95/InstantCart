package in.swiggy.android.compose.screen.host;

import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ImageViewState;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.feature.menu.filter.model.MenuFilterType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.ListBuilder;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class w9 {
    public static final void a(ListingCardEntity listingCardEntity, ListingCardEntity listingCardEntity2) {
        listingCardEntity2.setAnalyticsData(listingCardEntity.getAnalyticsData());
        listingCardEntity2.setContextMetadata(listingCardEntity.getContextMetadata());
        listingCardEntity2.setMenuVisitable(listingCardEntity.getIsMenuVisitable());
        listingCardEntity2.setCurrentPageTab(listingCardEntity.getCurrentPageTab());
        listingCardEntity2.setRelevance(listingCardEntity.getRelevance());
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    public static final ListBuilder b(MenuItem menuItem) {
        String strR;
        ListBuilder listBuilderB = kotlin.collections.z.b();
        Collection collection = menuItem.menuFilterIds;
        if (collection == null) {
            collection = EmptyList.f87280a;
        }
        listBuilderB.addAll(collection);
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            strR = menuItem.r();
            if (!e(strR)) {
                strR = null;
            }
            if (strR != null) {
                listBuilderB.add(strR);
            }
        } else {
            Iterator it = collection2.iterator();
            while (it.hasNext()) {
                if (e((String) it.next())) {
                }
            }
            strR = menuItem.r();
            if (!e(strR)) {
                strR = null;
            }
            if (strR != null) {
                listBuilderB.add(strR);
            }
        }
        return kotlin.collections.z.a(listBuilderB);
    }

    public static final ArrayList c(List list, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, Set set, ImageViewState imageViewState) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ListingCardEntity listingCardEntityL = (ListingCardEntity) it.next();
            if ((listingCardEntityL instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) || (listingCardEntityL instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) || (listingCardEntityL instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) || (listingCardEntityL instanceof MenuItemV2Entity) || (listingCardEntityL instanceof in.swiggy.android.tejas.feature.menu.carousel.model.c) || (listingCardEntityL instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) || (listingCardEntityL instanceof in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) || (listingCardEntityL instanceof MenuComboEntity) || (listingCardEntityL instanceof GridEntity)) {
                listingCardEntityL = l(listingCardEntityL, linkedHashSet, linkedHashSet2, set, imageViewState);
            }
            if (listingCardEntityL != null) {
                arrayList.add(listingCardEntityL);
            }
        }
        return arrayList;
    }

    public static final boolean d(in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar, Set set) {
        if (cVar.getFilterType() == MenuFilterType.FILTER_TYPE_INVALID) {
            return false;
        }
        if (cVar.getFilterType().isPureVegDisplay()) {
            return true;
        }
        String filterId = cVar.getFilterId();
        if (filterId != null && !StringsKt.T(filterId)) {
            if (cVar.getFilterType().isAlwaysEligible()) {
                return true;
            }
            if (cVar.getFilterType().isVegOrNonVegToggle()) {
                Set set2 = set;
                if ((set2 instanceof Collection) && set2.isEmpty()) {
                    return false;
                }
                Iterator it = set2.iterator();
                while (it.hasNext()) {
                    if (e((String) it.next())) {
                        return true;
                    }
                }
                return false;
            }
            Set set3 = set;
            if ((set3 instanceof Collection) && set3.isEmpty()) {
                return false;
            }
            Iterator it2 = set3.iterator();
            while (it2.hasNext()) {
                if (kotlin.text.x.q((String) it2.next(), cVar.getFilterId(), true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean e(String str) {
        ArrayList arrayListV = in.swiggy.android.accounts.utils.b.v();
        if (arrayListV.isEmpty()) {
            return false;
        }
        Iterator it = arrayListV.iterator();
        while (it.hasNext()) {
            if (kotlin.text.x.q((String) it.next(), str, true)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean f(List list, LinkedHashSet linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return true;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Locale locale = Locale.ROOT;
            locale.getClass();
            String upperCase = str.toUpperCase(locale);
            upperCase.getClass();
            linkedHashSet2.add(upperCase);
        }
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            Locale locale2 = Locale.ROOT;
            locale2.getClass();
            String upperCase2 = str2.toUpperCase(locale2);
            upperCase2.getClass();
            linkedHashSet3.add(upperCase2);
        }
        Set setI0 = CollectionsKt.I0(in.swiggy.android.accounts.utils.b.v());
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        for (Object obj : linkedHashSet3) {
            if (setI0.contains((String) obj)) {
                linkedHashSet4.add(obj);
            }
        }
        Set setH = kotlin.collections.z0.h(linkedHashSet3, setI0);
        if (!linkedHashSet4.isEmpty()) {
            if (linkedHashSet4.isEmpty()) {
                return false;
            }
            Iterator it3 = linkedHashSet4.iterator();
            while (it3.hasNext()) {
                if (linkedHashSet2.contains((String) it3.next())) {
                }
            }
            return false;
        }
        Set set = setH;
        if ((set instanceof Collection) && set.isEmpty()) {
            return true;
        }
        Iterator it4 = set.iterator();
        while (it4.hasNext()) {
            if (!linkedHashSet2.contains((String) it4.next())) {
                return false;
            }
        }
        return true;
    }

    public static final boolean g(in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar, String str) {
        if (cVar.getFilterType().isVegToggle()) {
            return kotlin.text.x.q(str, MenuItem.VEG, true) || kotlin.text.x.q(str, MenuItem.EGG, true);
        }
        return kotlin.text.x.q(cVar.getFilterId(), str, true);
    }

    public static final xb h(in.swiggy.android.tejas.f fVar) {
        fVar.getClass();
        if (fVar instanceof in.swiggy.android.tejas.g) {
            return new xb(EmptyList.f87280a, EmptySet.f87282a, null);
        }
        if (!(fVar instanceof in.swiggy.android.tejas.h)) {
            androidx.work.impl.model.p.j();
            return null;
        }
        in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
        List listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (obj instanceof in.swiggy.android.tejas.feature.menu.filter.model.b) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            kotlin.collections.f0.u(((in.swiggy.android.tejas.feature.menu.filter.model.b) it.next()).a().b(), arrayList2);
        }
        List listI2 = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = listI2.iterator();
        while (it2.hasNext()) {
            kotlin.collections.f0.u(i((ListingCardEntity) it2.next()), linkedHashSet);
        }
        in.swiggy.android.tejas.feature.menu.filter.model.b bVar = (in.swiggy.android.tejas.feature.menu.filter.model.b) CollectionsKt.firstOrNull(arrayList);
        return new xb(arrayList2, linkedHashSet, bVar != null ? bVar.getRelevance() : null);
    }

    public static final List i(ListingCardEntity listingCardEntity) {
        List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items;
        ListingMenuItem data;
        MenuItem menuItem;
        if (listingCardEntity instanceof MenuItemV2Entity) {
            return b(((MenuItemV2Entity) listingCardEntity).getData().getMenuItem());
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
            List listH = ((in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity).c().h();
            ArrayList arrayList = new ArrayList();
            Iterator it = listH.iterator();
            while (it.hasNext()) {
                kotlin.collections.f0.u(i((ListingCardEntity) it.next()), arrayList);
            }
            return arrayList;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) {
            List listH2 = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity).b().h();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = listH2.iterator();
            while (it2.hasNext()) {
                kotlin.collections.f0.u(i((ListingCardEntity) it2.next()), arrayList2);
            }
            return arrayList2;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
            List listF = ((in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntity).b().f();
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = listF.iterator();
            while (it3.hasNext()) {
                kotlin.collections.f0.u(i((ListingCardEntity) it3.next()), arrayList3);
            }
            return arrayList3;
        }
        ArrayList arrayList4 = null;
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.carousel.model.c) {
            List listA = ((in.swiggy.android.tejas.feature.menu.carousel.model.c) listingCardEntity).a().a();
            ArrayList arrayList5 = new ArrayList();
            Iterator it4 = listA.iterator();
            while (it4.hasNext()) {
                MenuItemV2Entity menuItemV2EntityC = ((in.swiggy.android.tejas.feature.menu.carousel.model.b) it4.next()).c();
                Iterable iterableB = (menuItemV2EntityC == null || (data = menuItemV2EntityC.getData()) == null || (menuItem = data.getMenuItem()) == null) ? null : b(menuItem);
                if (iterableB == null) {
                    iterableB = EmptyList.f87280a;
                }
                kotlin.collections.f0.u(iterableB, arrayList5);
            }
            return arrayList5;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) {
            List listA2 = ((in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity).a().a();
            ArrayList arrayList6 = new ArrayList();
            Iterator it5 = listA2.iterator();
            while (it5.hasNext()) {
                kotlin.collections.f0.u(b(((MenuItemV2Entity) it5.next()).getData().getMenuItem()), arrayList6);
            }
            return arrayList6;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) {
            List listD = ((in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) listingCardEntity).d();
            ArrayList arrayList7 = new ArrayList();
            Iterator it6 = listD.iterator();
            while (it6.hasNext()) {
                kotlin.collections.f0.u(i((ListingCardEntity) it6.next()), arrayList7);
            }
            return arrayList7;
        }
        if (listingCardEntity instanceof MenuComboEntity) {
            List<String> menuFilterIds = ((MenuComboEntity) listingCardEntity).getData().getMenuFilterIds();
            return menuFilterIds == null ? EmptyList.f87280a : menuFilterIds;
        }
        if (!(listingCardEntity instanceof GridEntity)) {
            return EmptyList.f87280a;
        }
        GridWidgetItem widgetItem = ((GridEntity) listingCardEntity).getData().getWidgetItem();
        GridDishFirstSection gridDishFirstSection = widgetItem instanceof GridDishFirstSection ? (GridDishFirstSection) widgetItem : null;
        if (gridDishFirstSection != null && (items = gridDishFirstSection.getItems()) != null) {
            arrayList4 = new ArrayList();
            Iterator<T> it7 = items.iterator();
            while (it7.hasNext()) {
                kotlin.collections.f0.u(b(((in.swiggy.android.tejas.commons.feature.dishfirst.a) it7.next()).getMenuItem().getMenuItem()), arrayList4);
            }
        }
        return arrayList4 == null ? EmptyList.f87280a : arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:78:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0099 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[LOOP:3: B:39:0x009d->B:87:?, LOOP_END, SYNTHETIC] */
    public static final ac j(xb xbVar, Set set) {
        MenuDietaryFilterPreference menuDietaryFilterPreference;
        List list;
        Iterator it;
        in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar;
        Set set2;
        Iterator it2;
        xbVar.getClass();
        set.getClass();
        List list2 = xbVar.f35904a;
        List list3 = list2;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            list = list2;
            if (list instanceof Collection) {
                it = list.iterator();
                loop2: while (true) {
                    if (!it.hasNext()) {
                        menuDietaryFilterPreference = MenuDietaryFilterPreference.NONE;
                        break;
                    }
                    cVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) it.next();
                    if (cVar.getFilterType().isNonVegToggle()) {
                        set2 = set;
                        if (set2 instanceof Collection) {
                        }
                        it2 = set2.iterator();
                        while (it2.hasNext()) {
                            if (g(cVar, (String) it2.next())) {
                                menuDietaryFilterPreference = MenuDietaryFilterPreference.NON_VEG;
                                break loop2;
                            }
                        }
                    }
                }
            } else {
                it = list.iterator();
                loop2: while (true) {
                    if (!it.hasNext()) {
                        menuDietaryFilterPreference = MenuDietaryFilterPreference.NONE;
                        break;
                    }
                    cVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) it.next();
                    if (cVar.getFilterType().isNonVegToggle()) {
                        set2 = set;
                        if (set2 instanceof Collection) {
                        }
                        it2 = set2.iterator();
                        while (it2.hasNext()) {
                            if (g(cVar, (String) it2.next())) {
                                menuDietaryFilterPreference = MenuDietaryFilterPreference.NON_VEG;
                                break loop2;
                            }
                        }
                    }
                }
            }
        } else {
            Iterator it3 = list3.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    list = list2;
                    if ((list instanceof Collection) && list.isEmpty()) {
                        menuDietaryFilterPreference = MenuDietaryFilterPreference.NONE;
                        break;
                    }
                    it = list.iterator();
                    loop2: while (true) {
                        if (!it.hasNext()) {
                            menuDietaryFilterPreference = MenuDietaryFilterPreference.NONE;
                            break;
                        }
                        cVar = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) it.next();
                        if (cVar.getFilterType().isNonVegToggle()) {
                            set2 = set;
                            if ((set2 instanceof Collection) || !set2.isEmpty()) {
                                it2 = set2.iterator();
                                while (it2.hasNext()) {
                                    if (g(cVar, (String) it2.next())) {
                                        menuDietaryFilterPreference = MenuDietaryFilterPreference.NON_VEG;
                                        break loop2;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar2 = (in.swiggy.android.tejas.feature.menu.vegfilter.model.c) it3.next();
                    if (cVar2.getFilterType().isVegToggle()) {
                        Set set3 = set;
                        if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                            Iterator it4 = set3.iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    continue;
                                } else if (g(cVar2, (String) it4.next())) {
                                    menuDietaryFilterPreference = MenuDietaryFilterPreference.VEG;
                                }
                            }
                        }
                    }
                }
            }
        }
        List<in.swiggy.android.tejas.feature.menu.vegfilter.model.c> list4 = list2;
        boolean z = false;
        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
            loop0: for (in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVar3 : list4) {
                if (cVar3.getFilterType().isImageViewEnlarged()) {
                    Set set4 = set;
                    if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                        Iterator it5 = set4.iterator();
                        while (it5.hasNext()) {
                            if (g(cVar3, (String) it5.next())) {
                                z = true;
                                break loop0;
                            }
                        }
                    }
                }
            }
        }
        return new ac(menuDietaryFilterPreference, z);
    }

    public static final in.swiggy.android.tejas.feature.menu.header.model.d k(in.swiggy.android.tejas.feature.menu.header.model.d dVar, int i2) {
        in.swiggy.android.tejas.feature.menu.header.model.d dVar2 = new in.swiggy.android.tejas.feature.menu.header.model.d(in.swiggy.android.tejas.feature.menu.header.model.c.a(dVar.a(), null, i2, null, 1019), dVar.getWidgetId());
        a(dVar, dVar2);
        return dVar2;
    }

    /* JADX WARN: Code duplicated, block: B:242:0x0486 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:258:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00b2 A[EDGE_INSN: B:36:0x00b2->B:37:0x00b3 BREAK  A[LOOP:3: B:31:0x009d->B:260:?]] */
    public static final ListingCardEntity l(ListingCardEntity listingCardEntity, LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, Set set, ImageViewState imageViewState) {
        boolean zF;
        ListingMenuItem data;
        MenuItem menuItem;
        MenuItemV2Entity menuItemV2EntityC;
        ListingMenuItem data2;
        MenuItem menuItem2;
        String filterId;
        boolean z;
        String str;
        Iterator it;
        String str2;
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.filter.model.b) {
            in.swiggy.android.tejas.feature.menu.filter.model.b bVar = (in.swiggy.android.tejas.feature.menu.filter.model.b) listingCardEntity;
            in.swiggy.android.tejas.feature.menu.filter.model.c cVarA = bVar.a();
            List listB = bVar.a().b();
            ArrayList<in.swiggy.android.tejas.feature.menu.vegfilter.model.c> arrayList = new ArrayList();
            for (Object obj : listB) {
                if (d((in.swiggy.android.tejas.feature.menu.vegfilter.model.c) obj, set)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
            for (in.swiggy.android.tejas.feature.menu.vegfilter.model.c cVarA2 : arrayList) {
                if (!cVarA2.getFilterType().isPureVegDisplay()) {
                    if (cVarA2.getFilterType().isVegToggle()) {
                        if (linkedHashSet.isEmpty()) {
                            if (linkedHashSet.isEmpty()) {
                                str = null;
                                break;
                            }
                            it = linkedHashSet.iterator();
                            do {
                                if (it.hasNext()) {
                                    str = null;
                                    break;
                                }
                                str2 = (String) it.next();
                                str = MenuItem.VEG;
                            } while (!kotlin.text.x.q(str2, MenuItem.VEG, true));
                        } else {
                            Iterator it2 = linkedHashSet.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    String str3 = (String) it2.next();
                                    str = MenuItem.EGG;
                                    if (kotlin.text.x.q(str3, MenuItem.EGG, true)) {
                                    }
                                } else {
                                    if (linkedHashSet.isEmpty()) {
                                        str = null;
                                        break;
                                    }
                                    it = linkedHashSet.iterator();
                                    do {
                                        if (it.hasNext()) {
                                            str = null;
                                            break;
                                        }
                                        str2 = (String) it.next();
                                        str = MenuItem.VEG;
                                    } while (!kotlin.text.x.q(str2, MenuItem.VEG, true));
                                }
                            }
                        }
                        cVarA2 = in.swiggy.android.tejas.feature.menu.vegfilter.model.c.a(cVarA2, str != null, str == null ? cVarA2.getFilterId() : str, 463);
                    } else if (cVarA2.getFilterType() != MenuFilterType.FILTER_TYPE_INVALID && (filterId = cVarA2.getFilterId()) != null && !StringsKt.T(filterId)) {
                        if (linkedHashSet.isEmpty()) {
                            z = false;
                            break;
                        }
                        Iterator it3 = linkedHashSet.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z = false;
                                break;
                            }
                            if (kotlin.text.x.q((String) it3.next(), cVarA2.getFilterId(), true)) {
                                z = true;
                                break;
                            }
                        }
                        cVarA2 = in.swiggy.android.tejas.feature.menu.vegfilter.model.c.a(cVarA2, z, null, 495);
                    }
                }
                arrayList2.add(cVarA2);
            }
            in.swiggy.android.tejas.feature.menu.filter.model.b bVar2 = new in.swiggy.android.tejas.feature.menu.filter.model.b(in.swiggy.android.tejas.feature.menu.filter.model.c.a(cVarA, arrayList2), bVar.getWidgetId());
            a(bVar, bVar2);
            return bVar2;
        }
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
            in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity;
            ArrayList arrayListC = c(dVar.c().h(), linkedHashSet, linkedHashSet2, set, imageViewState);
            ArrayList arrayList3 = !arrayListC.isEmpty() ? arrayListC : null;
            if (arrayList3 != null) {
                in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVarA = in.swiggy.android.tejas.feature.menu.itemcategory.models.d.a(dVar, in.swiggy.android.tejas.feature.menu.itemcategory.models.c.a(dVar.c(), null, arrayList3, null, null, 2045), null, null, 126);
                a(dVar, dVarA);
                return dVarA;
            }
        } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) {
            in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity;
            ArrayList arrayListC2 = c(aVar.b().h(), linkedHashSet, linkedHashSet2, set, imageViewState);
            ArrayList arrayList4 = !arrayListC2.isEmpty() ? arrayListC2 : null;
            if (arrayList4 != null) {
                in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVarA = in.swiggy.android.tejas.feature.menu.nestedCategory.model.a.a(aVar, in.swiggy.android.tejas.feature.menu.itemcategory.models.c.a(aVar.b(), null, arrayList4, null, null, 2045));
                a(aVar, aVarA);
                return aVarA;
            }
        } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) {
            in.swiggy.android.tejas.feature.menu.nestedCategory.model.e eVar = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.e) listingCardEntity;
            ArrayList arrayListC3 = c(eVar.b().f(), linkedHashSet, linkedHashSet2, set, imageViewState);
            if (arrayListC3.isEmpty()) {
                arrayListC3 = null;
            }
            if (arrayListC3 != null) {
                in.swiggy.android.tejas.feature.menu.nestedCategory.model.e eVarA = in.swiggy.android.tejas.feature.menu.nestedCategory.model.e.a(eVar, in.swiggy.android.tejas.feature.menu.nestedCategory.model.d.a(eVar.b(), arrayListC3));
                a(eVar, eVarA);
                return eVarA;
            }
        } else if (listingCardEntity instanceof MenuItemV2Entity) {
            MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
            if (imageViewState != null) {
                menuItemV2Entity.getData().getMenuItem().imageViewState = imageViewState;
            }
            if (f(b(menuItemV2Entity.getData().getMenuItem()), linkedHashSet2)) {
                return listingCardEntity;
            }
        } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.carousel.model.c) {
            in.swiggy.android.tejas.feature.menu.carousel.model.c cVar = (in.swiggy.android.tejas.feature.menu.carousel.model.c) listingCardEntity;
            List<in.swiggy.android.tejas.feature.menu.carousel.model.b> listA = cVar.a().a();
            for (in.swiggy.android.tejas.feature.menu.carousel.model.b bVar3 : listA) {
                if (imageViewState != null && (menuItemV2EntityC = bVar3.c()) != null && (data2 = menuItemV2EntityC.getData()) != null && (menuItem2 = data2.getMenuItem()) != null) {
                    menuItem2.imageViewState = imageViewState;
                }
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : listA) {
                MenuItemV2Entity menuItemV2EntityC2 = ((in.swiggy.android.tejas.feature.menu.carousel.model.b) obj2).c();
                List listB2 = (menuItemV2EntityC2 == null || (data = menuItemV2EntityC2.getData()) == null || (menuItem = data.getMenuItem()) == null) ? null : b(menuItem);
                if (listB2 == null) {
                    listB2 = EmptyList.f87280a;
                }
                if (f(listB2, linkedHashSet2)) {
                    arrayList5.add(obj2);
                }
            }
            if (arrayList5.isEmpty()) {
                arrayList5 = null;
            }
            if (arrayList5 != null) {
                cVar.a().getClass();
                in.swiggy.android.tejas.feature.menu.carousel.model.a aVar2 = new in.swiggy.android.tejas.feature.menu.carousel.model.a(arrayList5);
                in.swiggy.android.tejas.feature.menu.header.model.d dVarB = cVar.b();
                in.swiggy.android.tejas.feature.menu.carousel.model.c cVar2 = new in.swiggy.android.tejas.feature.menu.carousel.model.c(aVar2, dVarB != null ? k(dVarB, arrayList5.size()) : null, cVar.getWidgetId());
                a(cVar, cVar2);
                return cVar2;
            }
        } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) {
            in.swiggy.android.tejas.feature.menu.reorder.model.b bVar4 = (in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity;
            List<MenuItemV2Entity> listA2 = bVar4.a().a();
            for (MenuItemV2Entity menuItemV2Entity2 : listA2) {
                if (imageViewState != null) {
                    menuItemV2Entity2.getData().getMenuItem().imageViewState = imageViewState;
                }
            }
            ArrayList arrayList6 = new ArrayList();
            for (Object obj3 : listA2) {
                if (f(b(((MenuItemV2Entity) obj3).getData().getMenuItem()), linkedHashSet2)) {
                    arrayList6.add(obj3);
                }
            }
            if (arrayList6.isEmpty()) {
                arrayList6 = null;
            }
            if (arrayList6 != null) {
                in.swiggy.android.tejas.feature.menu.header.model.d dVarB2 = bVar4.b();
                in.swiggy.android.tejas.feature.menu.header.model.d dVarK = dVarB2 != null ? k(dVarB2, arrayList6.size()) : null;
                bVar4.a().getClass();
                in.swiggy.android.tejas.feature.menu.reorder.model.b bVar5 = new in.swiggy.android.tejas.feature.menu.reorder.model.b(dVarK, new in.swiggy.android.tejas.feature.menu.reorder.model.a(arrayList6), bVar4.getWidgetId(), bVar4.getWidgetType());
                a(bVar4, bVar5);
                return bVar5;
            }
        } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) {
            in.swiggy.android.tejas.feature.menu.virtualcombos.model.a aVar3 = (in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) listingCardEntity;
            List<ListingCardEntity> listD = aVar3.d();
            for (ListingCardEntity listingCardEntity2 : listD) {
                if ((listingCardEntity2 instanceof MenuComboEntity) && imageViewState != null) {
                    ((MenuComboEntity) listingCardEntity2).getData().setCardType(imageViewState == ImageViewState.IMAGE_VIEW_ENLARGED);
                }
            }
            ArrayList arrayList7 = new ArrayList();
            for (Object obj4 : listD) {
                ListingCardEntity listingCardEntity3 = (ListingCardEntity) obj4;
                if (listingCardEntity3 instanceof MenuComboEntity) {
                    List<String> menuFilterIds = ((MenuComboEntity) listingCardEntity3).getData().getMenuFilterIds();
                    if (menuFilterIds == null) {
                        menuFilterIds = EmptyList.f87280a;
                    }
                    zF = f(menuFilterIds, linkedHashSet2);
                } else {
                    zF = listingCardEntity3 instanceof MenuItemV2Entity ? f(b(((MenuItemV2Entity) listingCardEntity3).getData().getMenuItem()), linkedHashSet2) : true;
                }
                if (zF) {
                    arrayList7.add(obj4);
                }
            }
            if (arrayList7.isEmpty()) {
                arrayList7 = null;
            }
            if (arrayList7 != null) {
                in.swiggy.android.tejas.feature.menu.virtualcombos.model.a aVarA2 = in.swiggy.android.tejas.feature.menu.virtualcombos.model.a.a(aVar3, arrayList7, arrayList7.size());
                a(aVar3, aVarA2);
                return aVarA2;
            }
        } else {
            if (!(listingCardEntity instanceof MenuComboEntity)) {
                if (listingCardEntity instanceof GridEntity) {
                    GridEntity gridEntity = (GridEntity) listingCardEntity;
                    if (!(gridEntity.getData().getWidgetItem() instanceof GridDishFirstSection)) {
                        return gridEntity;
                    }
                    GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                    GridDishFirstSection gridDishFirstSection = widgetItem instanceof GridDishFirstSection ? (GridDishFirstSection) widgetItem : null;
                    if (gridDishFirstSection != null) {
                        List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items = gridDishFirstSection.getItems();
                        for (in.swiggy.android.tejas.commons.feature.dishfirst.a aVar4 : items) {
                            if (imageViewState != null) {
                                aVar4.getMenuItem().getMenuItem().imageViewState = imageViewState;
                            }
                        }
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj5 : items) {
                            if (f(b(((in.swiggy.android.tejas.commons.feature.dishfirst.a) obj5).getMenuItem().getMenuItem()), linkedHashSet2)) {
                                arrayList8.add(obj5);
                            }
                        }
                        ArrayList arrayList9 = !arrayList8.isEmpty() ? arrayList8 : null;
                        if (arrayList9 != null) {
                            CardGrid data3 = gridEntity.getData();
                            GridEntity gridEntityCopy$default = GridEntity.copy$default(gridEntity, data3.copy((16382 & 1) != 0 ? data3.header : null, (16382 & 2) != 0 ? data3.layout : null, (16382 & 4) != 0 ? data3.widgetItem : GridDishFirstSection.copy$default(gridDishFirstSection, arrayList9, null, false, null, null, null, null, null, false, 0, null, null, null, 8190, null), (16382 & 8) != 0 ? data3.id : null, (16382 & 16) != 0 ? data3.footer : null, (16382 & 32) != 0 ? data3.type : null, (16382 & 64) != 0 ? data3.isMenuVisitable : false, (16382 & 128) != 0 ? data3.analytics : null, (16382 & 256) != 0 ? data3.animationConfig : null, (16382 & 512) != 0 ? data3.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data3.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data3.entityType : null, (16382 & 4096) != 0 ? data3.frequencyCapping : null, (16382 & 8192) != 0 ? data3.entityId : null), null, null, null, null, false, null, null, null, 510, null);
                            a(gridEntity, gridEntityCopy$default);
                            return gridEntityCopy$default;
                        }
                    }
                }
                return listingCardEntity;
            }
            MenuComboEntity menuComboEntity = (MenuComboEntity) listingCardEntity;
            if (imageViewState != null) {
                menuComboEntity.getData().setCardType(imageViewState == ImageViewState.IMAGE_VIEW_ENLARGED);
            }
            List<String> menuFilterIds2 = menuComboEntity.getData().getMenuFilterIds();
            if (menuFilterIds2 == null) {
                menuFilterIds2 = EmptyList.f87280a;
            }
            if (f(menuFilterIds2, linkedHashSet2)) {
                return listingCardEntity;
            }
        }
        return null;
    }
}
