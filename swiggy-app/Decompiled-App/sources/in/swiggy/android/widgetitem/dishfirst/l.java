package in.swiggy.android.widgetitem.dishfirst;

import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.SwiggyOneBadgeType;
import in.swiggy.dls.componentkit.restaurantlist.datamodels.d0;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends o {
    @Override // in.swiggy.android.widgetitem.dishfirst.o
    public final d0 x1() {
        Restaurant restaurant = this.U;
        if (restaurant.q()) {
            RestaurantSla restaurantSla = restaurant.sla;
            if ((restaurantSla != null ? restaurantSla.iconType : null) == IconType.ICON_TYPE_EXPRESS) {
                return new d0(Icon.ONE_BLCK_EXPRESS_12_DP, restaurant.t() ? IconColor.COLOR_PRIMARY_ONE_BLCK_SUB : IconColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE, restaurant.t() ? TextColor.COLOR_PRIMARY_ONE_BLCK_SUB : TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            }
        }
        SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
        if (swiggyOneInfo != null) {
            Integer badgeType = swiggyOneInfo.getBadgeType();
            int badgeType2 = SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType();
            if (badgeType != null && badgeType.intValue() == badgeType2) {
                return new d0(null, null, TextColor.COLOR_PRIMARY_ONE_BLCK_SUB);
            }
        }
        return new d0(null, null, TextColor.TEXT_COLOR_HIGH_EMPHASIS);
    }
}
