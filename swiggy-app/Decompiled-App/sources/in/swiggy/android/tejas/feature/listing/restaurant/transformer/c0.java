package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.presentation.food.v2.MenuPageDisplayType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c0 implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MenuPageDisplayType menuPageDisplayType = (MenuPageDisplayType) obj;
        menuPageDisplayType.getClass();
        if (Intrinsics.e(menuPageDisplayType, MenuPageDisplayType.MENU_PAGE_DISPLAY_TYPE_HOMESTYLE.INSTANCE)) {
            return MenuType.HOMESTYLE_FOOD;
        }
        return Intrinsics.e(menuPageDisplayType, MenuPageDisplayType.MENU_PAGE_DISPLAY_TYPE_CAFE.INSTANCE) ? MenuType.CAFE : MenuType.DEFAULT;
    }
}
