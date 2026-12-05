package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.gandalf.widgets.v2.InlineSeparatorConfig;
import com.swiggy.presentation.food.v2.PositionedWidgetBadgeList;
import com.swiggy.presentation.food.v2.WidgetBadgeElement;
import in.swiggy.android.tejas.commons.oldapi.models.menu.BadgePosition;
import in.swiggy.android.tejas.commons.oldapi.models.menu.LayoutStyleType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c elementTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c inlineSeparatorConfigTransformer;

    public b0(a0 a0Var, in.swiggy.android.tejas.commons.transformers.d dVar) {
        this.elementTransformer = a0Var;
        this.inlineSeparatorConfigTransformer = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0194  */
    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0191  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        BadgePosition badgePosition;
        in.swiggy.android.tejas.commons.model.a aVar;
        LayoutStyleType layoutStyleType;
        PositionedWidgetBadgeList positionedWidgetBadgeList = (PositionedWidgetBadgeList) obj;
        positionedWidgetBadgeList.getClass();
        in.swiggy.android.tejas.commons.oldapi.models.menu.c cVar = null;
        if (!positionedWidgetBadgeList.equals(new PositionedWidgetBadgeList(null, null, null, null, null, 31, null))) {
            List<WidgetBadgeElement> badges = positionedWidgetBadgeList.getBadges();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = badges.iterator();
            while (it.hasNext()) {
                in.swiggy.android.tejas.commons.oldapi.models.menu.e eVar = (in.swiggy.android.tejas.commons.oldapi.models.menu.e) this.elementTransformer.transform((WidgetBadgeElement) it.next());
                if (eVar != null) {
                    arrayList.add(eVar);
                }
            }
            com.swiggy.presentation.food.v2.BadgePosition position = positionedWidgetBadgeList.getPosition();
            if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_INVALID.INSTANCE)) {
                badgePosition = null;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME.INSTANCE)) {
                badgePosition = BadgePosition.MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_NAME;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT.INSTANCE)) {
                badgePosition = BadgePosition.MENU_ITEM_CATEGORY_TWO_COL_IMAGE_TOP_LEFT;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT.INSTANCE)) {
                badgePosition = BadgePosition.MENU_ITEM_CATEGORY_TWO_COL_DISH_IMAGE_TOP_RIGHT;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_NAME;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_NAME.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_NAME;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_NAME.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_NAME;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_IMAGE_TOP_LEFT.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_IMAGE_TOP_LEFT;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_HALF_CARD_IMAGE_TOP_LEFT.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_MENU_ITEM_HALF_CARD_IMAGE_TOP_LEFT;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_DISH_IMAGE_TOP_RIGHT.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_DISH_IMAGE_TOP_RIGHT;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_HALF_CARD_DISH_IMAGE_TOP_RIGHT.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_MENU_ITEM_HALF_CARD_DISH_IMAGE_TOP_RIGHT;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_BELOW_DISH_TITLE;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_BELOW_DISH_RATING.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_BELOW_DISH_RATING;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_HALF_CARD_BELOW_DISH_RATING.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_MENU_ITEM_HALF_CARD_BELOW_DISH_RATING;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_BELOW_DISH_TITLE.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_BELOW_DISH_TITLE;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_TWO_COL_ABOVE_DISH_DESCRIPTION;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_DESCRIPTION.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_MENU_ITEM_CATEGORY_ONE_COL_ABOVE_DISH_DESCRIPTION;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_DESCRIPTION.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_MENU_ITEM_HALF_CARD_ABOVE_DISH_DESCRIPTION;
            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_DESCRIPTION.INSTANCE)) {
                badgePosition = BadgePosition.BADGE_POSITION_DIGITAL_MENU_SPECIAL_ITEM_ABOVE_DISH_DESCRIPTION;
            } else {
                com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING badge_position_collection_rig_above_rx_name_toing = com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING.INSTANCE;
                if (Intrinsics.e(position, badge_position_collection_rig_above_rx_name_toing)) {
                    badgePosition = BadgePosition.BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING;
                } else {
                    com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_SEARCH_RIG_ABOVE_RX_NAME_TOING badge_position_search_rig_above_rx_name_toing = com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_SEARCH_RIG_ABOVE_RX_NAME_TOING.INSTANCE;
                    if (Intrinsics.e(position, badge_position_search_rig_above_rx_name_toing)) {
                        badgePosition = BadgePosition.BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING;
                    } else {
                        com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING badge_position_collection_rig_top_right_corner_toing = com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING.INSTANCE;
                        if (Intrinsics.e(position, badge_position_collection_rig_top_right_corner_toing)) {
                            badgePosition = BadgePosition.BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING;
                        } else {
                            com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_SEARCH_RIG_TOP_RIGHT_CORNER_TOING badge_position_search_rig_top_right_corner_toing = com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_SEARCH_RIG_TOP_RIGHT_CORNER_TOING.INSTANCE;
                            if (Intrinsics.e(position, badge_position_search_rig_top_right_corner_toing)) {
                                badgePosition = BadgePosition.BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING;
                            } else if (Intrinsics.e(position, badge_position_search_rig_top_right_corner_toing)) {
                                badgePosition = BadgePosition.BADGE_POSITION_SEARCH_RIG_TOP_RIGHT_CORNER_TOING;
                            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_SEARCH_RX_SMALL_CARD_ABOVE_RX_NAME_TOING.INSTANCE)) {
                                badgePosition = BadgePosition.BADGE_POSITION_SEARCH_RX_SMALL_CARD_ABOVE_RX_NAME_TOING;
                            } else if (Intrinsics.e(position, badge_position_search_rig_above_rx_name_toing)) {
                                badgePosition = BadgePosition.BADGE_POSITION_SEARCH_RIG_ABOVE_RX_NAME_TOING;
                            } else if (Intrinsics.e(position, badge_position_collection_rig_above_rx_name_toing)) {
                                badgePosition = BadgePosition.BADGE_POSITION_COLLECTION_RIG_ABOVE_RX_NAME_TOING;
                            } else if (Intrinsics.e(position, badge_position_collection_rig_top_right_corner_toing)) {
                                badgePosition = BadgePosition.BADGE_POSITION_COLLECTION_RIG_TOP_RIGHT_CORNER_TOING;
                            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_RX_HEADER_TOP_RIGHT_CORNER_TOING.INSTANCE)) {
                                badgePosition = BadgePosition.BADGE_POSITION_MENU_RX_HEADER_TOP_RIGHT_CORNER_TOING;
                            } else if (Intrinsics.e(position, com.swiggy.presentation.food.v2.BadgePosition.BADGE_POSITION_MENU_RX_HEADER_ABOVE_RX_NAME_TOING.INSTANCE)) {
                                badgePosition = BadgePosition.BADGE_POSITION_MENU_RX_HEADER_ABOVE_RX_NAME_TOING;
                            } else {
                                badgePosition = null;
                            }
                        }
                    }
                }
            }
            if (!arrayList.isEmpty() && badgePosition != null) {
                InlineSeparatorConfig inline_separator_config = positionedWidgetBadgeList.getInline_separator_config();
                if (inline_separator_config == null || (aVar = (in.swiggy.android.tejas.commons.model.a) this.inlineSeparatorConfigTransformer.transform(inline_separator_config)) == null) {
                    aVar = null;
                }
                if (positionedWidgetBadgeList.getStyle() != null) {
                    PositionedWidgetBadgeList.LayoutStyle style = positionedWidgetBadgeList.getStyle();
                    style.getClass();
                    PositionedWidgetBadgeList.LayoutStyleType type = style.getType();
                    if (Intrinsics.e(type, PositionedWidgetBadgeList.LayoutStyleType.LAYOUT_STYLE_TYPE_DEFAULT.INSTANCE)) {
                        layoutStyleType = LayoutStyleType.LAYOUT_STYLE_TYPE_DEFAULT;
                    } else if (Intrinsics.e(type, PositionedWidgetBadgeList.LayoutStyleType.LAYOUT_STYLE_TYPE_FLEX.INSTANCE)) {
                        layoutStyleType = LayoutStyleType.LAYOUT_STYLE_TYPE_FLEX;
                    } else {
                        layoutStyleType = Intrinsics.e(type, PositionedWidgetBadgeList.LayoutStyleType.LAYOUT_STYLE_TYPE_INVALID.INSTANCE) ? LayoutStyleType.LAYOUT_STYLE_TYPE_INVALID : LayoutStyleType.LAYOUT_STYLE_TYPE_INVALID;
                    }
                    cVar = new in.swiggy.android.tejas.commons.oldapi.models.menu.c(layoutStyleType);
                }
                return new in.swiggy.android.tejas.commons.oldapi.models.menu.d(badgePosition, arrayList, cVar, aVar);
            }
        }
        return null;
    }
}
