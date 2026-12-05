package in.swiggy.android.tejas.feature.menu.reorder.transformer;

import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.MenuReorder;
import com.swiggy.presentation.food.v2.WidgetType;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.listing.dish.transformer.j;
import in.swiggy.android.tejas.feature.menu.header.model.d;
import in.swiggy.android.tejas.feature.menu.reorder.model.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final c transformer;

    public a(j jVar) {
        this.transformer = jVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Object next;
        MenuReorder menuReorder = (MenuReorder) obj;
        menuReorder.getClass();
        if (!menuReorder.equals(new MenuReorder(null, null, null, null, null, null, null, 127, null))) {
            ArrayList arrayList = new ArrayList();
            d dVar = menuReorder.getName().length() > 0 ? new d(new in.swiggy.android.tejas.feature.menu.header.model.c(StringsKt.u0(menuReorder.getName()).toString(), menuReorder.getSubtitle(), 0, false, null, menuReorder.getScroll_identifier(), 508), "null") : null;
            in.swiggy.android.tejas.utils.j jVar = in.swiggy.android.tejas.utils.j.INSTANCE;
            WidgetType widget_type = menuReorder.getWidget_type();
            in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetType = in.swiggy.android.tejas.commons.listing.grid.model.WidgetType.INVALID;
            jVar.getClass();
            in.swiggy.android.tejas.commons.listing.grid.model.WidgetType widgetTypeA = in.swiggy.android.tejas.utils.j.a(widget_type, widgetType);
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = menuReorder.getDishes().iterator();
            while (it.hasNext()) {
                MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) this.transformer.transform((Dish) it.next());
                if (menuItemV2Entity != null) {
                    arrayList2.add(menuItemV2Entity);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                List<MenuSpecialItemCategoryTags> list = ((MenuItemV2Entity) next).getData().getMenuItem().newSpecialCategoryTags;
                if (list != null && !list.isEmpty()) {
                    break;
                }
            }
            boolean z = next != null;
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                ((MenuItemV2Entity) it3.next()).getData().setParentHasTags(z);
            }
            if (com.facebook.appevents.j.C(Boolean.valueOf(arrayList2.isEmpty()))) {
                arrayList.add(new b(dVar, new in.swiggy.android.tejas.feature.menu.reorder.model.a(arrayList2), "null", widgetTypeA));
            }
            if (!arrayList2.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }
}
