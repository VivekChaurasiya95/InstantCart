package in.swiggy.android.tejas.commons.feature.listing.analytics.helpers;

import com.swiggy.rng.growth.offersfoodbusiness.v1.BadgeType;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class c {

    @NotNull
    private static final String BADGE_TYPE_BLACK = "blck";

    @NotNull
    private static final String BADGE_TYPE_LITE = "lite";

    @NotNull
    private static final String BADGE_TYPE_OFFER_PACK = "offerPack";

    @NotNull
    private static final String BADGE_TYPE_ONE = "one";

    @NotNull
    private static final String SLA_TYPE_BOLT = "bolt";

    @NotNull
    private static final String SLA_TYPE_EXPRESS = "express";

    public static final String a(Restaurant restaurant) {
        Integer badgeType;
        restaurant.getClass();
        SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
        if (swiggyOneInfo == null || (badgeType = swiggyOneInfo.getBadgeType()) == null) {
            return "";
        }
        int iIntValue = badgeType.intValue();
        if (iIntValue == BadgeType.BADGE_TYPE_ONE_BLACK.INSTANCE.f27146a) {
            return BADGE_TYPE_BLACK;
        }
        if (iIntValue == BadgeType.BADGE_TYPE_ONE_LITE.INSTANCE.f27146a) {
            return BADGE_TYPE_LITE;
        }
        return iIntValue == BadgeType.BADGE_TYPE_OFFER_PACK.INSTANCE.f27146a ? BADGE_TYPE_OFFER_PACK : BADGE_TYPE_ONE;
    }

    public static final String b(Restaurant restaurant) {
        restaurant.getClass();
        RestaurantSla restaurantSla = restaurant.sla;
        IconType iconType = restaurantSla != null ? restaurantSla.iconType : null;
        int i2 = iconType == null ? -1 : b.$EnumSwitchMapping$0[iconType.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? "" : SLA_TYPE_BOLT;
        }
        return SLA_TYPE_EXPRESS;
    }
}
