package in.swiggy.android.tejas.feature.dineout.restaurantcollection;

import com.swiggy.gandalf.widgets.v2.ExploreMoreCard;
import com.swiggy.presentation.food.v2.ContentBanner;
import com.swiggy.presentation.food.v2.DineoutRestaurant;
import com.swiggy.presentation.food.v2.DynamicContent;
import com.swiggy.presentation.food.v2.DynamicContentList;
import com.swiggy.presentation.food.v2.Style;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSectionItem;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutButton;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutContentBannerEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantExploreMoreCardData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantLuxeTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import in.swiggy.android.tejas.commons.feature.listing.grid.transformer.ProtoDimensionUtil;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c contentBannerEntityTransformer;

    @NotNull
    private final DimensionTransformer dimensionTransformer;

    @NotNull
    private final m exploreMoreCardTransformer;

    @NotNull
    private final o luxeTileEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c smallTileEntityTransformer;

    public p(r rVar, o oVar, m mVar, b bVar, DimensionTransformer dimensionTransformer) {
        this.smallTileEntityTransformer = rVar;
        this.luxeTileEntityTransformer = oVar;
        this.exploreMoreCardTransformer = mVar;
        this.contentBannerEntityTransformer = bVar;
        this.dimensionTransformer = dimensionTransformer;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0076  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        DineoutRestaurantSmallTileEntity entity;
        DineoutRestaurantSmallTileData data;
        DineoutButton primaryButton;
        TextInfoV2 text;
        Dimension width;
        Dimension height;
        com.swiggy.gandalf.widgets.v2.Dimension height2;
        com.swiggy.gandalf.widgets.v2.Dimension width2;
        DineoutRestaurantSmallTileEntity dineoutRestaurantSmallTileEntity;
        DineoutRestaurantSectionItem restaurant;
        DineoutRestaurantSectionItem exploreMoreCard;
        DineoutRestaurantExploreMoreCardData dineoutRestaurantExploreMoreCardDataTransform;
        DineoutContentBannerEntity dineoutContentBannerEntity;
        DynamicContentList dynamicContentList = (DynamicContentList) obj;
        dynamicContentList.getClass();
        if (!dynamicContentList.equals(new DynamicContentList(null, null, null, null, null, 31, null))) {
            String str = c.DINEOUT_SIMILAR_CUISINE_THEME;
            boolean z = true;
            boolean zQ = x.q(dynamicContentList.getTheme(), "DINEOUT_SIMILAR_CUISINE", true);
            List<DynamicContent> content_list = dynamicContentList.getContent_list();
            ArrayList arrayList = new ArrayList();
            for (DynamicContent dynamicContent : content_list) {
                ContentBanner banner = dynamicContent.getBanner();
                if (banner == null || (dineoutContentBannerEntity = (DineoutContentBannerEntity) this.contentBannerEntityTransformer.transform(banner)) == null) {
                    ExploreMoreCard explore_more_card = dynamicContent.getExplore_more_card();
                    if (explore_more_card == null || (dineoutRestaurantExploreMoreCardDataTransform = this.exploreMoreCardTransformer.transform(explore_more_card)) == null) {
                        DineoutRestaurant entity2 = dynamicContent.getEntity();
                        if (entity2 == null) {
                            exploreMoreCard = null;
                        } else if (Intrinsics.e(entity2.getWidget_type(), DineoutRestaurant.WidgetType.WIDGET_TYPE_LUXE.INSTANCE)) {
                            DineoutRestaurantLuxeTileEntity dineoutRestaurantLuxeTileEntityTransform = this.luxeTileEntityTransformer.transform(entity2);
                            if (dineoutRestaurantLuxeTileEntityTransform != null) {
                                restaurant = new DineoutRestaurantSectionItem.Restaurant(null, dineoutRestaurantLuxeTileEntityTransform, 1, null);
                                exploreMoreCard = restaurant;
                            } else {
                                exploreMoreCard = null;
                            }
                        } else {
                            DineoutRestaurant.WidgetType widget_type = entity2.getWidget_type();
                            DineoutRestaurant.WidgetType.WIDGET_TYPE_SMALL_TILE widget_type_small_tile = DineoutRestaurant.WidgetType.WIDGET_TYPE_SMALL_TILE.INSTANCE;
                            if (Intrinsics.e(widget_type, widget_type_small_tile)) {
                                dineoutRestaurantSmallTileEntity = (DineoutRestaurantSmallTileEntity) this.smallTileEntityTransformer.transform(entity2);
                                if (dineoutRestaurantSmallTileEntity != null) {
                                    restaurant = new DineoutRestaurantSectionItem.Restaurant(dineoutRestaurantSmallTileEntity, null, 2, null);
                                    exploreMoreCard = restaurant;
                                }
                            } else if (zQ) {
                                entity2 = DineoutRestaurant.a(entity2, null, null, null, widget_type_small_tile, null, null, 55);
                                dineoutRestaurantSmallTileEntity = (DineoutRestaurantSmallTileEntity) this.smallTileEntityTransformer.transform(entity2);
                                if (dineoutRestaurantSmallTileEntity != null) {
                                    restaurant = new DineoutRestaurantSectionItem.Restaurant(dineoutRestaurantSmallTileEntity, null, 2, null);
                                    exploreMoreCard = restaurant;
                                }
                            }
                            exploreMoreCard = null;
                        }
                    } else {
                        exploreMoreCard = new DineoutRestaurantSectionItem.ExploreMoreCard(dineoutRestaurantExploreMoreCardDataTransform);
                    }
                } else {
                    exploreMoreCard = new DineoutRestaurantSectionItem.ContentBanner(dineoutContentBannerEntity);
                }
                if (exploreMoreCard != null) {
                    arrayList.add(exploreMoreCard);
                }
            }
            if (arrayList.isEmpty()) {
                z = false;
                break;
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                DineoutRestaurantSectionItem dineoutRestaurantSectionItem = (DineoutRestaurantSectionItem) it.next();
                DineoutRestaurantSectionItem.Restaurant restaurant2 = dineoutRestaurantSectionItem instanceof DineoutRestaurantSectionItem.Restaurant ? (DineoutRestaurantSectionItem.Restaurant) dineoutRestaurantSectionItem : null;
                String title = (restaurant2 == null || (entity = restaurant2.getEntity()) == null || (data = entity.getData()) == null || (primaryButton = data.getPrimaryButton()) == null || (text = primaryButton.getText()) == null) ? null : text.getTitle();
                if (title != null && !StringsKt.T(title)) {
                    break;
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                Style style = dynamicContentList.getStyle();
                ItemStyle itemStyleDefaultItemStyle = DineoutRestaurantSection.INSTANCE.defaultItemStyle(z);
                if (style == null || (width2 = style.getWidth()) == null || (width = this.dimensionTransformer.transform(width2)) == null) {
                    width = itemStyleDefaultItemStyle.getWidth();
                }
                Dimension dimension = width;
                if (style == null || (height2 = style.getHeight()) == null || (height = this.dimensionTransformer.transform(height2)) == null) {
                    height = itemStyleDefaultItemStyle.getHeight();
                }
                ItemStyle itemStyle = new ItemStyle(dimension, height, null, null, null, null, 60, null);
                ItemStyle itemStyle2 = ProtoDimensionUtil.INSTANCE.validateDimensions(itemStyle.getWidth(), itemStyle.getHeight()) ? itemStyle : null;
                if (itemStyle2 != null) {
                    itemStyleDefaultItemStyle = itemStyle2;
                }
                return new DineoutRestaurantSection(arrayList, itemStyleDefaultItemStyle, dynamicContentList.getWidget_id());
            }
        }
        return null;
    }
}
