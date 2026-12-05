package in.swiggy.android.dish.browsability;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.LayoutAlignment;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.tejas.feature.menu.header.model.c;
import in.swiggy.android.tejas.feature.menu.nestedCategory.model.d;
import in.swiggy.android.tejas.feature.menu.nestedCategory.model.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IFeatureFlags f43352a;

    public a(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f43352a = iFeatureFlags;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:117:0x01a9 A[SYNTHETIC] */
    public static GridEntity a(String str, List list) {
        Object next;
        ListingCardEntity listingCardEntity;
        in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.a aVar;
        c cVarA;
        String strJ;
        ListingMenuItem data;
        MenuItem menuItem;
        d dVarB;
        List listF;
        Object next2;
        Object next3;
        c cVarA2;
        String strJ2;
        ListingMenuItem data2;
        MenuItem menuItem2;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.a aVar2 = null;
            str = null;
            str = null;
            String str2 = null;
            str = null;
            str = null;
            String str3 = null;
            if (!it.hasNext()) {
                ArrayList arrayList2 = new ArrayList(arrayList);
                if (((int) Math.ceil(arrayList2.size() / 3.0f)) == 0) {
                    return null;
                }
                GridLayout gridLayout = new GridLayout((int) Math.ceil(arrayList2.size() / 3.0f), 3, false, true, 16.0f, 13.0f, new Padding(b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO, b.DEFAULT_ASPECT_RATIO), null, new ContainerStyle(new Padding(16.0f, 16.0f, 16.0f, 16.0f), null, null, null, null, null, null, null, null, 510, null), null, false, null, null, null, null, null, GridItemOrdering.ROW_WISE, null, null, null, null, null, null, null, 16709760, null);
                DimensionType dimensionType = DimensionType.TYPE_RELATIVE;
                return new GridEntity(new CardGrid(null, gridLayout, new in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.b(arrayList2, new FavouriteItemStyle(new Dimension(dimensionType, 0.33f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_CONTAINER_WIDTH), new Dimension(dimensionType, 0.91f, DimensionReference.RELATIVE_DIMENSION_REFERENCE_WIDTH), LayoutAlignment.LAYOUT_ALIGNMENT_LEFT, true), str), "widget_menu_browsability", null, null, false, null, null, false, false, null, null, null, 16368, null), "widget_menu_browsability", null, null, null, false, null, null, null, 508, null);
            }
            Object next4 = it.next();
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            ListingCardEntity listingCardEntity2 = (ListingCardEntity) next4;
            String str4 = "";
            if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.itemcategory.models.d) {
                in.swiggy.android.tejas.feature.menu.itemcategory.models.d dVar = (in.swiggy.android.tejas.feature.menu.itemcategory.models.d) listingCardEntity2;
                Iterator it2 = dVar.c().h().iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it2.next();
                    ListingCardEntity listingCardEntity3 = (ListingCardEntity) next3;
                    if (listingCardEntity3 instanceof MenuItemV2Entity) {
                        String str5 = ((MenuItemV2Entity) listingCardEntity3).getData().getMenuItem().mImagePath;
                        str5.getClass();
                        if (str5.length() > 0) {
                            break;
                        }
                    }
                }
                MenuItemV2Entity menuItemV2Entity = next3 instanceof MenuItemV2Entity ? (MenuItemV2Entity) next3 : null;
                if (menuItemV2Entity != null && (data2 = menuItemV2Entity.getData()) != null && (menuItem2 = data2.getMenuItem()) != null) {
                    str2 = menuItem2.mImagePath;
                }
                if (str2 == null) {
                    str2 = "";
                }
                in.swiggy.android.tejas.feature.menu.header.model.d dVarG = dVar.c().g();
                if (dVarG != null && (cVarA2 = dVarG.a()) != null && (strJ2 = cVarA2.j()) != null) {
                    str4 = strJ2;
                }
                aVar = new in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.a(dVar.c().h().size(), i2, str2, str4);
            } else {
                if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) {
                    in.swiggy.android.tejas.feature.menu.nestedCategory.model.a aVar3 = (in.swiggy.android.tejas.feature.menu.nestedCategory.model.a) listingCardEntity2;
                    Iterator it3 = aVar3.b().h().iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it3.next();
                        ListingCardEntity listingCardEntity4 = (ListingCardEntity) next;
                        if ((listingCardEntity4 instanceof e) && !((e) listingCardEntity4).b().f().isEmpty()) {
                            break;
                        }
                    }
                    e eVar = next instanceof e ? (e) next : null;
                    if (eVar == null || (dVarB = eVar.b()) == null || (listF = dVarB.f()) == null) {
                        listingCardEntity = null;
                    } else {
                        Iterator it4 = listF.iterator();
                        while (true) {
                            if (!it4.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it4.next();
                            ListingCardEntity listingCardEntity5 = (ListingCardEntity) next2;
                            if (listingCardEntity5 instanceof MenuItemV2Entity) {
                                String str6 = ((MenuItemV2Entity) listingCardEntity5).getData().getMenuItem().mImagePath;
                                str6.getClass();
                                if (str6.length() > 0) {
                                    break;
                                }
                            }
                        }
                        listingCardEntity = (ListingCardEntity) next2;
                    }
                    MenuItemV2Entity menuItemV2Entity2 = listingCardEntity instanceof MenuItemV2Entity ? (MenuItemV2Entity) listingCardEntity : null;
                    if (menuItemV2Entity2 != null && (data = menuItemV2Entity2.getData()) != null && (menuItem = data.getMenuItem()) != null) {
                        str3 = menuItem.mImagePath;
                    }
                    List listH = aVar3.b().h();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : listH) {
                        if (obj instanceof e) {
                            arrayList3.add(obj);
                        }
                    }
                    Iterator it5 = arrayList3.iterator();
                    int size = 0;
                    while (it5.hasNext()) {
                        size += ((e) it5.next()).b().f().size();
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    in.swiggy.android.tejas.feature.menu.header.model.d dVarG2 = aVar3.b().g();
                    if (dVarG2 != null && (cVarA = dVarG2.a()) != null && (strJ = cVarA.j()) != null) {
                        str4 = strJ;
                    }
                    aVar = new in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.a(size, i2, str3, str4);
                }
                if (aVar2 != null) {
                    arrayList.add(aVar2);
                }
                i2 = i3;
            }
            aVar2 = aVar;
            if (aVar2 != null) {
                arrayList.add(aVar2);
            }
            i2 = i3;
        }
    }

    public static void b(String str, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            if ((listingCardEntity instanceof GridEntity) && (((GridEntity) listingCardEntity).getData().getWidgetItem() instanceof in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.b)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1) {
            return;
        }
        GridEntity gridEntityA = a(str, arrayList);
        if (gridEntityA != null) {
            arrayList.set(i2, gridEntityA);
        } else {
            arrayList.remove(i2).getClass();
        }
    }
}
