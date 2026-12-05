package in.swiggy.android.dish.badge;

import androidx.work.impl.model.p;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends a {
    @Override // in.swiggy.android.dish.badge.a
    public final BadgePosition a(Enum r1) {
        DigitalMenuDishBadgeSlotProvider$BadgePosition digitalMenuDishBadgeSlotProvider$BadgePosition = (DigitalMenuDishBadgeSlotProvider$BadgePosition) r1;
        digitalMenuDishBadgeSlotProvider$BadgePosition.getClass();
        int i2 = b.f43342a[digitalMenuDishBadgeSlotProvider$BadgePosition.ordinal()];
        if (i2 == 1) {
            return BadgePosition.BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_NAME;
        }
        if (i2 == 2) {
            return BadgePosition.BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_BELOW_DISH_TITLE;
        }
        if (i2 == 3) {
            return BadgePosition.BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_DESCRIPTION;
        }
        p.j();
        return null;
    }
}
