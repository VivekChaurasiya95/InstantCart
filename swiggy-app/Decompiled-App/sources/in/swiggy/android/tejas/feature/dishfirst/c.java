package in.swiggy.android.tejas.feature.dishfirst;

import com.facebook.appevents.j;
import in.swiggy.android.swiggylynx.plugin.cart.h;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    public static final c INSTANCE = new c();

    private c() {
    }

    public static GridDishFirstSection.DishFirstMetaInfo a(List list) {
        list.getClass();
        return b(list, new h(26), new h(27), new h(28), new h(29), new b(0));
    }

    public static GridDishFirstSection.DishFirstMetaInfo b(List list, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        List list2 = list;
        boolean z6 = list2 instanceof Collection;
        if (!z6 || !list2.isEmpty()) {
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (j.R(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (String) function1.invoke(it.next())) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        if (!z6 || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                }
                CharSequence charSequence = (CharSequence) function2.invoke(it2.next());
                if (charSequence != null && charSequence.length() != 0) {
                    z2 = true;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        if (!z6 || !list2.isEmpty()) {
            Iterator it3 = list2.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    z3 = false;
                    break;
                }
                CharSequence charSequence2 = (CharSequence) function3.invoke(it3.next());
                if (charSequence2 != null && charSequence2.length() != 0) {
                    z3 = true;
                    break;
                }
            }
        } else {
            z3 = false;
            break;
        }
        if (!z6 || !list2.isEmpty()) {
            Iterator it4 = list2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    z4 = false;
                    break;
                }
                if (Intrinsics.e(function4.invoke(it4.next()), Boolean.TRUE)) {
                    z4 = true;
                    break;
                }
            }
        } else {
            z4 = false;
            break;
        }
        if (z6 && list2.isEmpty()) {
            z5 = false;
        } else {
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                if (Intrinsics.e(function5.invoke(it5.next()), Boolean.TRUE)) {
                    z5 = true;
                }
            }
            z5 = false;
        }
        return new GridDishFirstSection.DishFirstMetaInfo(z, z2, z3, z4, z5);
    }

    public static boolean c(List list) {
        list.getClass();
        List<MenuItemV2Entity> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (MenuItemV2Entity menuItemV2Entity : list2) {
            menuItemV2Entity.getClass();
            List<MenuSpecialItemCategoryTags> list3 = menuItemV2Entity.getData().getMenuItem().newSpecialCategoryTags;
            if (list3 != null && !list3.isEmpty()) {
                return true;
            }
        }
        return false;
    }
}
