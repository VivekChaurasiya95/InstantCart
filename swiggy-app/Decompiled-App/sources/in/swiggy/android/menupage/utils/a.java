package in.swiggy.android.menupage.utils;

import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.feature.menu.freebieItem.model.b;
import in.swiggy.android.tejas.feature.menu.header.model.c;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.d;
import in.swiggy.android.tejas.feature.menu.nestedCategory.model.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.x;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f56716a = 0;

    static {
        x.U(new String[]{MenuItem.VEG, MenuItem.EGG, MenuItem.NON_VEG});
    }

    public static ArrayList a(List list, List list2) {
        boolean zD;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
            if (listingCardEntity instanceof MenuItemV2Entity) {
                List list3 = ((MenuItemV2Entity) listingCardEntity).getData().getMenuItem().menuFilterIds;
                if (list3 == null) {
                    list3 = EmptyList.f87280a;
                }
                zD = d(list3, list2);
            } else if (listingCardEntity instanceof MenuComboEntity) {
                List<String> menuFilterIds = ((MenuComboEntity) listingCardEntity).getData().getMenuFilterIds();
                if (menuFilterIds == null) {
                    menuFilterIds = EmptyList.f87280a;
                }
                zD = d(menuFilterIds, list2);
            } else {
                zD = false;
            }
            if (zD) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static LinkedHashSet b(List list) {
        List<String> menuFilterIds;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            if (listingCardEntity instanceof MenuItemV2Entity) {
                menuFilterIds = ((MenuItemV2Entity) listingCardEntity).getData().getMenuItem().menuFilterIds;
                if (menuFilterIds == null) {
                    menuFilterIds = EmptyList.f87280a;
                }
            } else if (listingCardEntity instanceof MenuComboEntity) {
                menuFilterIds = ((MenuComboEntity) listingCardEntity).getData().getMenuFilterIds();
                if (menuFilterIds == null) {
                    menuFilterIds = EmptyList.f87280a;
                }
            } else {
                menuFilterIds = EmptyList.f87280a;
            }
            f0.u(menuFilterIds, linkedHashSet);
        }
        return linkedHashSet;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0148  */
    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList c(List list, List list2) {
        c cVarA;
        c cVarA2;
        boolean zD;
        e eVarA;
        list.getClass();
        list2.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            Object cVar = null;
            if (listingCardEntity instanceof d) {
                d dVar = (d) listingCardEntity;
                ArrayList arrayListA = a(dVar.c().h(), list2);
                if (!arrayListA.isEmpty()) {
                    arrayList.add(d.a(dVar, in.swiggy.android.tejas.feature.menu.itemcategory.models.c.a(dVar.c(), null, arrayListA, null, null, 2045), null, null, 126));
                }
            } else if ((listingCardEntity instanceof b) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.progressivebanner.c) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.restaddress.model.b) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.restlicense.model.b)) {
                arrayList.add(listingCardEntity);
            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.carousel.model.c) {
                in.swiggy.android.tejas.feature.menu.carousel.model.c cVar2 = (in.swiggy.android.tejas.feature.menu.carousel.model.c) listingCardEntity;
                List listA = cVar2.a().a();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listA) {
                    MenuItemV2Entity menuItemV2EntityC = ((in.swiggy.android.tejas.feature.menu.carousel.model.b) obj).c();
                    if (menuItemV2EntityC != null) {
                        List list3 = menuItemV2EntityC.getData().getMenuItem().menuFilterIds;
                        if (list3 == null) {
                            list3 = EmptyList.f87280a;
                        }
                        zD = d(list3, list2);
                    } else {
                        zD = false;
                    }
                    if (zD) {
                        arrayList2.add(obj);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    in.swiggy.android.tejas.feature.menu.carousel.model.a aVar = new in.swiggy.android.tejas.feature.menu.carousel.model.a(arrayList2);
                    in.swiggy.android.tejas.feature.menu.header.model.d dVarB = cVar2.b();
                    String strJ = (dVarB == null || (cVarA2 = dVarB.a()) == null) ? null : cVarA2.j();
                    in.swiggy.android.tejas.feature.menu.header.model.d dVarB2 = cVar2.b();
                    if (dVarB2 != null && (cVarA = dVarB2.a()) != null) {
                        cVar = cVarA.f();
                    }
                    cVar = new in.swiggy.android.tejas.feature.menu.carousel.model.c(aVar, new in.swiggy.android.tejas.feature.menu.header.model.d(new c(strJ, cVar, arrayList2.size(), false, null, null, 1016), "null"), "null");
                }
                if (cVar != null) {
                    arrayList.add(cVar);
                }
            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) {
                in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar2 = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity;
                List<ListingCardEntity> listH = aVar2.b().h();
                ArrayList arrayList3 = new ArrayList();
                for (ListingCardEntity listingCardEntity2 : listH) {
                    if (listingCardEntity2 instanceof e) {
                        e eVar = (e) listingCardEntity2;
                        ArrayList arrayListA2 = a(eVar.b().f(), list2);
                        if (arrayListA2.isEmpty()) {
                            arrayListA2 = null;
                        }
                        if (arrayListA2 != null) {
                            eVarA = e.a(eVar, in.swiggy.android.tejas.feature.menu.nestedCategory.model.d.a(eVar.b(), arrayListA2));
                        } else {
                            eVarA = null;
                        }
                    } else {
                        eVarA = null;
                    }
                    if (eVarA != null) {
                        arrayList3.add(eVarA);
                    }
                }
                cVar = arrayList3.isEmpty() ? null : in.swiggy.android.tejas.feature.menu.nestedCategory.model.a.a(aVar2, in.swiggy.android.tejas.feature.menu.itemcategory.models.c.a(aVar2.b(), null, arrayList3, null, null, 2045));
                if (cVar != null) {
                    arrayList.add(cVar);
                }
            } else if (listingCardEntity instanceof MenuItemV2Entity) {
                ArrayList arrayListA3 = a(z.c(listingCardEntity), list2);
                if (!arrayListA3.isEmpty()) {
                    arrayList.addAll(arrayListA3);
                }
            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b) {
                in.swiggy.android.tejas.feature.menu.reorder.model.b bVar = (in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity;
                ArrayList arrayListA4 = a(bVar.a().a(), list2);
                if (arrayListA4.isEmpty()) {
                    arrayListA4 = null;
                }
                if (arrayListA4 != null) {
                    in.swiggy.android.tejas.feature.menu.header.model.d dVarB3 = bVar.b();
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj2 : arrayListA4) {
                        if (obj2 instanceof MenuItemV2Entity) {
                            arrayList4.add(obj2);
                        }
                    }
                    cVar = z.c(new in.swiggy.android.tejas.feature.menu.reorder.model.b(dVarB3, new in.swiggy.android.tejas.feature.menu.reorder.model.a(arrayList4), "null", bVar.getWidgetType()));
                }
                if (cVar == null) {
                    cVar = EmptyList.f87280a;
                }
                arrayList.addAll((Collection) cVar);
            } else if (listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) {
                in.swiggy.android.tejas.feature.menu.virtualcombos.model.a aVar3 = (in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) listingCardEntity;
                ArrayList arrayListA5 = a(aVar3.d(), list2);
                if (!arrayListA5.isEmpty()) {
                    arrayList.add(in.swiggy.android.tejas.feature.menu.virtualcombos.model.a.a(aVar3, arrayListA5, arrayListA5.size()));
                }
            } else if (listingCardEntity instanceof GridEntity) {
                GridEntity gridEntity = (GridEntity) listingCardEntity;
                if (gridEntity.getData().getWidgetItem() instanceof GridDishFirstSection) {
                    GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
                    widgetItem.getClass();
                    GridDishFirstSection gridDishFirstSection = (GridDishFirstSection) widgetItem;
                    List<in.swiggy.android.tejas.commons.feature.dishfirst.a> items = gridDishFirstSection.getItems();
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj3 : items) {
                        List list4 = ((in.swiggy.android.tejas.commons.feature.dishfirst.a) obj3).getMenuItem().getMenuItem().menuFilterIds;
                        if (list4 == null) {
                            list4 = EmptyList.f87280a;
                        }
                        if (d(list4, list2)) {
                            arrayList5.add(obj3);
                        }
                    }
                    if (!arrayList5.isEmpty()) {
                        CardGrid data = gridEntity.getData();
                        arrayList.add(new GridEntity(data.copy((16382 & 1) != 0 ? data.header : null, (16382 & 2) != 0 ? data.layout : null, (16382 & 4) != 0 ? data.widgetItem : GridDishFirstSection.copy$default(gridDishFirstSection, arrayList5, null, false, null, null, null, null, null, false, 0, null, null, null, 8190, null), (16382 & 8) != 0 ? data.id : null, (16382 & 16) != 0 ? data.footer : null, (16382 & 32) != 0 ? data.type : null, (16382 & 64) != 0 ? data.isMenuVisitable : false, (16382 & 128) != 0 ? data.analytics : null, (16382 & 256) != 0 ? data.animationConfig : null, (16382 & 512) != 0 ? data.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data.entityType : null, (16382 & 4096) != 0 ? data.frequencyCapping : null, (16382 & 8192) != 0 ? data.entityId : null), null, null, null, null, false, null, null, null, 510, null));
                    }
                } else {
                    arrayList.add(gridEntity);
                }
            }
        }
        return arrayList;
    }

    public static boolean d(List list, List list2) {
        boolean z;
        boolean z2;
        List list3 = list;
        ArrayList arrayList = new ArrayList(b0.q(list3, 10));
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            String upperCase = ((String) it.next()).toUpperCase(Locale.ROOT);
            upperCase.getClass();
            arrayList.add(upperCase);
        }
        List list4 = list2;
        ArrayList arrayList2 = new ArrayList(b0.q(list4, 10));
        Iterator it2 = list4.iterator();
        while (it2.hasNext()) {
            String upperCase2 = ((String) it2.next()).toUpperCase(Locale.ROOT);
            upperCase2.getClass();
            arrayList2.add(upperCase2);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (in.swiggy.android.accounts.utils.b.v().contains((String) obj)) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (!in.swiggy.android.accounts.utils.b.v().contains((String) obj2)) {
                arrayList4.add(obj2);
            }
        }
        if (arrayList3.isEmpty()) {
            z = true;
        } else {
            if (!arrayList3.isEmpty()) {
                Iterator it3 = arrayList3.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (arrayList.contains((String) it3.next())) {
                            z = true;
                        }
                    }
                }
            }
            z = false;
        }
        if (arrayList4.isEmpty()) {
            z2 = true;
            break;
        }
        Iterator it4 = arrayList4.iterator();
        while (true) {
            if (!it4.hasNext()) {
                z2 = true;
                break;
            }
            if (!arrayList.contains((String) it4.next())) {
                z2 = false;
                break;
            }
        }
        return z && z2;
    }
}
