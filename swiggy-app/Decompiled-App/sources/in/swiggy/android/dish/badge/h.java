package in.swiggy.android.dish.badge;

import androidx.work.impl.model.p;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends a {
    @Override // in.swiggy.android.dish.badge.a
    public final BadgePosition a(Enum r1) {
        OneColDishBadgeSlotProvider$BadgePosition oneColDishBadgeSlotProvider$BadgePosition = (OneColDishBadgeSlotProvider$BadgePosition) r1;
        oneColDishBadgeSlotProvider$BadgePosition.getClass();
        int i2 = g.f43351a[oneColDishBadgeSlotProvider$BadgePosition.ordinal()];
        if (i2 == 1) {
            return BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME;
        }
        if (i2 == 2) {
            return BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_IMAGE_TOP_LEFT;
        }
        if (i2 == 3) {
            return BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_DISH_IMAGE_TOP_RIGHT;
        }
        if (i2 == 4) {
            return BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_BELOW_DISH_RATING;
        }
        if (i2 == 5) {
            return BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_DESCRIPTION;
        }
        p.j();
        return null;
    }
}
