package in.swiggy.android.tejas.feature.home.transformers.stackedwidgets;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.im.v1.DynamicCard;
import com.swiggy.im.v1.ItemCollectionCard;
import com.swiggy.im.v1.MultiCategoryCard;
import com.swiggy.presentation.food.v2.DishCollection;
import com.swiggy.presentation.food.v2.DynamicContentList;
import com.swiggy.presentation.food.v2.FavouriteRestaurantInfoWithStyle;
import com.swiggy.presentation.food.v2.ProductItemCard;
import com.swiggy.presentation.food.v2.SimilarCartCollection;
import com.swiggy.presentation.food.v2.SkuCollections;
import com.swiggy.presentation.food.v2.StackedWidget;
import com.swiggy.presentation.food.v2.StackedWidgetDinersoneRestaurants;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.GridGenericDinersoneRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDiscoveryCartSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.SeparatorConfigTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers.StackedWidgetDinersoneRestaurantsTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.GridSkuCollectionsSectionTransformer;
import in.swiggy.android.tejas.feature.dineout.restaurantcollection.p;
import in.swiggy.android.tejas.feature.home.model.stackedwidget.CtaType;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.c0;
import in.swiggy.android.tejas.im.dynamicItemCard.transformer.DynamicCardTransformer;
import in.swiggy.android.tejas.im.grid.transformers.InstamartItemsCollectionTransformer;
import in.swiggy.android.tejas.im.multicategory.transformers.InstamartMultiCategoryTransformer;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final CtaTransformer ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dineoutRestaurantSectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.dishfirst.a dishFirstItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicItemCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c favouritesEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridDiscoveryCartTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.listing.grid.transformer.v2.media.b gridMediaLayoutTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridSkuCollectionsSectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c imageInfoLayoutTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c instamartItemsCollectionTransformer;

    @NotNull
    private final InstamartMultiCategoryTransformer instamartMultiCategoryTransformer;

    @NotNull
    private final in.swiggy.android.tejas.giftStore.transformers.c productCardWidgetSectionTransformer;

    @NotNull
    private final SeparatorConfigTransformer separatorConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c stackedWidgetDinersoneRestaurantsTransformer;

    public d(c0 c0Var, in.swiggy.android.tejas.feature.listing.grid.transformer.v2.media.b bVar, in.swiggy.android.tejas.feature.home.grid.transformers.favourites.b bVar2, in.swiggy.android.tejas.feature.listing.grid.transformer.v2.discoverycarts.a aVar, StackedWidgetDinersoneRestaurantsTransformer stackedWidgetDinersoneRestaurantsTransformer, InstamartItemsCollectionTransformer instamartItemsCollectionTransformer, in.swiggy.android.tejas.feature.dishfirst.a aVar2, CtaTransformer ctaTransformer, SeparatorConfigTransformer separatorConfigTransformer, in.swiggy.android.tejas.giftStore.transformers.c cVar, InstamartMultiCategoryTransformer instamartMultiCategoryTransformer, GridSkuCollectionsSectionTransformer gridSkuCollectionsSectionTransformer, DynamicCardTransformer dynamicCardTransformer, p pVar) {
        this.imageInfoLayoutTransformer = c0Var;
        this.gridMediaLayoutTransformer = bVar;
        this.favouritesEntityTransformer = bVar2;
        this.gridDiscoveryCartTransformer = aVar;
        this.stackedWidgetDinersoneRestaurantsTransformer = stackedWidgetDinersoneRestaurantsTransformer;
        this.instamartItemsCollectionTransformer = instamartItemsCollectionTransformer;
        this.dishFirstItemTransformer = aVar2;
        this.ctaTransformer = ctaTransformer;
        this.separatorConfigTransformer = separatorConfigTransformer;
        this.productCardWidgetSectionTransformer = cVar;
        this.instamartMultiCategoryTransformer = instamartMultiCategoryTransformer;
        this.gridSkuCollectionsSectionTransformer = gridSkuCollectionsSectionTransformer;
        this.dynamicItemCardTransformer = dynamicCardTransformer;
        this.dineoutRestaurantSectionTransformer = pVar;
    }

    public final GridWidgetItem a(StackedWidget.StackedDetails stackedDetails, String str) {
        DynamicCard dynamic_card;
        GridGenericDinersoneRestaurantSection gridGenericDinersoneRestaurantSection;
        GridDiscoveryCartSection gridDiscoveryCartSection;
        WidgetType widgetType;
        if (stackedDetails.getFav_restaurant_info_card() != null) {
            FavouriteRestaurantInfoWithStyle fav_restaurant_info_card = stackedDetails.getFav_restaurant_info_card();
            if (fav_restaurant_info_card != null) {
                return (GridWidgetItem) this.favouritesEntityTransformer.transform(fav_restaurant_info_card);
            }
            return null;
        }
        if (stackedDetails.getImage_info_card() != null) {
            ImageInfoLayoutCard image_info_card = stackedDetails.getImage_info_card();
            if (image_info_card == null || image_info_card.getInfo().isEmpty()) {
                return null;
            }
            in.swiggy.android.tejas.commons.transformers.c cVar = this.imageInfoLayoutTransformer;
            ImageInfoLayoutCard image_info_card2 = stackedDetails.getImage_info_card();
            image_info_card2.getClass();
            return (GridWidgetItem) cVar.transform(image_info_card2);
        }
        if (stackedDetails.getMedia_info_card() != null) {
            MediaInfoLayoutCard media_info_card = stackedDetails.getMedia_info_card();
            if (media_info_card == null || media_info_card.getInfo().isEmpty()) {
                return null;
            }
            return this.gridMediaLayoutTransformer.transform(media_info_card);
        }
        if (stackedDetails.getDiscovery_cart_collection() != null) {
            SimilarCartCollection discovery_cart_collection = stackedDetails.getDiscovery_cart_collection();
            if (discovery_cart_collection == null || (gridDiscoveryCartSection = (GridDiscoveryCartSection) this.gridDiscoveryCartTransformer.transform(discovery_cart_collection)) == null || (widgetType = gridDiscoveryCartSection.getWidgetType()) == null || widgetType != WidgetType.WIDGET_TYPE_DISCOVERY_CARTS) {
                return null;
            }
            return gridDiscoveryCartSection;
        }
        if (stackedDetails.getDineout_restaurants() != null) {
            StackedWidgetDinersoneRestaurants dineout_restaurants = stackedDetails.getDineout_restaurants();
            if (dineout_restaurants == null || (gridGenericDinersoneRestaurantSection = (GridGenericDinersoneRestaurantSection) this.stackedWidgetDinersoneRestaurantsTransformer.transform(dineout_restaurants)) == null) {
                return null;
            }
            DinersoneRestaurantType dinersoneRestaurantType = (str.equals("FULL_BLEED") || str.equals("WIDGET_TYPE_GENERIC_LARGE_V2")) ? DinersoneRestaurantType.WIDGET_TYPE_GENERIC_LARGE_V2 : DinersoneRestaurantType.MINIATURE;
            List<DinersoneRestaurantEntity> restaurants = gridGenericDinersoneRestaurantSection.getRestaurants();
            ArrayList arrayList = new ArrayList(b0.q(restaurants, 10));
            for (DinersoneRestaurantEntity dinersoneRestaurantEntity : restaurants) {
                arrayList.add(new DinersoneRestaurantEntity(dinersoneRestaurantType, dinersoneRestaurantEntity.getData(), dinersoneRestaurantEntity.getCta(), dinersoneRestaurantEntity.getSecondaryCta(), dinersoneRestaurantEntity.getAnalyticsData()));
            }
            return GridGenericDinersoneRestaurantSection.copy$default(gridGenericDinersoneRestaurantSection, null, arrayList, null, null, null, 29, null);
        }
        if (stackedDetails.getDineout_dynamic_list() != null) {
            DynamicContentList dineout_dynamic_list = stackedDetails.getDineout_dynamic_list();
            if (dineout_dynamic_list == null) {
                return null;
            }
            DineoutRestaurantSection dineoutRestaurantSection = (DineoutRestaurantSection) this.dineoutRestaurantSectionTransformer.transform(dineout_dynamic_list);
            return dineoutRestaurantSection == null ? new DineoutRestaurantSection(EmptyList.f87280a, null, dineout_dynamic_list.getWidget_id(), 2, null) : dineoutRestaurantSection;
        }
        if (stackedDetails.getItem_collection_card() != null) {
            ItemCollectionCard item_collection_card = stackedDetails.getItem_collection_card();
            if (item_collection_card != null) {
                return (GridWidgetItem) this.instamartItemsCollectionTransformer.transform(item_collection_card);
            }
            return null;
        }
        if (stackedDetails.getDish_collection() != null) {
            DishCollection dish_collection = stackedDetails.getDish_collection();
            if (dish_collection != null) {
                return this.dishFirstItemTransformer.transform(dish_collection);
            }
            return null;
        }
        if (stackedDetails.getProduct_item_card() != null) {
            ProductItemCard product_item_card = stackedDetails.getProduct_item_card();
            if (product_item_card != null) {
                return this.productCardWidgetSectionTransformer.transform(product_item_card);
            }
            return null;
        }
        if (stackedDetails.getMulti_category_card() != null) {
            MultiCategoryCard multi_category_card = stackedDetails.getMulti_category_card();
            if (multi_category_card != null) {
                return this.instamartMultiCategoryTransformer.transform(multi_category_card);
            }
            return null;
        }
        if (stackedDetails.getVoucher_sku() != null) {
            SkuCollections voucher_sku = stackedDetails.getVoucher_sku();
            if (voucher_sku != null) {
                return (GridSkuCollectionsSection) this.gridSkuCollectionsSectionTransformer.transform(voucher_sku);
            }
            return null;
        }
        if (stackedDetails.getDynamic_card() == null || (dynamic_card = stackedDetails.getDynamic_card()) == null) {
            return null;
        }
        return (in.swiggy.android.tejas.im.dynamicItemCard.a) this.dynamicItemCardTransformer.transform(dynamic_card);
    }

    public final in.swiggy.android.tejas.feature.home.model.stackedwidget.a b(StackedWidget.CtaDetail ctaDetail) {
        Cta image_cta;
        CTA ctaTransform;
        CTA ctaTransform2;
        if (ctaDetail.getText_cta() != null) {
            Cta text_cta = ctaDetail.getText_cta();
            if (text_cta == null || (ctaTransform2 = this.ctaTransformer.transform(text_cta)) == null) {
                return null;
            }
            SeparatorConfigTransformer separatorConfigTransformer = this.separatorConfigTransformer;
            Layout.SeparatorConfig cta_separator_config = ctaDetail.getCta_separator_config();
            if (cta_separator_config == null) {
                cta_separator_config = new Layout.SeparatorConfig(false, null, null, null, null, null, 63, null);
            }
            return new in.swiggy.android.tejas.feature.home.model.stackedwidget.a(separatorConfigTransformer.transform(cta_separator_config), CtaType.TEXT_CTA, ctaTransform2);
        }
        if (ctaDetail.getImage_cta() == null || (image_cta = ctaDetail.getImage_cta()) == null || (ctaTransform = this.ctaTransformer.transform(image_cta)) == null) {
            return null;
        }
        SeparatorConfigTransformer separatorConfigTransformer2 = this.separatorConfigTransformer;
        Layout.SeparatorConfig cta_separator_config2 = ctaDetail.getCta_separator_config();
        if (cta_separator_config2 == null) {
            cta_separator_config2 = new Layout.SeparatorConfig(false, null, null, null, null, null, 63, null);
        }
        return new in.swiggy.android.tejas.feature.home.model.stackedwidget.a(separatorConfigTransformer2.transform(cta_separator_config2), CtaType.IMAGE_CTA, ctaTransform);
    }
}
