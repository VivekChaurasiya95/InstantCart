package in.swiggy.android.tejas.feature.listing.dish.transformer;

import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TextWithLimiter;
import com.swiggy.gandalf.widgets.v2.VideoCardInfo;
import com.swiggy.presentation.food.v2.AggregatedRating;
import com.swiggy.presentation.food.v2.DishAttribute;
import com.swiggy.presentation.food.v2.DishInfo;
import com.swiggy.presentation.food.v2.DishPersonalizedMarker;
import com.swiggy.presentation.food.v2.ImageBadges;
import com.swiggy.presentation.food.v2.ImageView;
import com.swiggy.presentation.food.v2.ItemInfoTag;
import com.swiggy.presentation.food.v2.MenuScrollConfig;
import com.swiggy.presentation.food.v2.PositionedWidgetBadgeList;
import com.swiggy.presentation.food.v2.PriceComparisonComms;
import com.swiggy.presentation.food.v2.Ratings;
import com.swiggy.presentation.food.v2.RatingsPresentationConfig;
import com.swiggy.presentation.food.v2.ServeSize;
import com.swiggy.presentation.food.v2.SpecialCategoryTag;
import com.swiggy.presentation.food.v2.Variant;
import com.swiggy.presentation.food.v2.VariantsV2;
import in.swiggy.android.tejas.commons.events.grid.model.TextLimiterInternal;
import in.swiggy.android.tejas.commons.feature.menu.health.model.Info;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.oldapi.models.MenuItemOfferCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.AddonGroup;
import in.swiggy.android.tejas.commons.oldapi.models.menu.CustomisationCategory;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ImageSize;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ImageViewState;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemCartCategoryType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuAttributes;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.RelativeSize;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Variants;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishPersonalisationMarker;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c addonGroupTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c customisationCategoryTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dishPersonalisationMarkerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.listing.grid.transformer.v2.footer.a gridFooterTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.staggeredgrid.b imageInfoLayoutCardItemStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c itemAttributeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c itemOfferTagListTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c itemTagsListTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuItemOfferCategoryTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuScrollConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuSpecialCategoryTagTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c priceComparisonCommsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ratingsPresentationConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ribbonDataTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c serveSizeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textWithLimiterV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c variantTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c variantsV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c videoCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c widgetBadgesTransformer;

    public l(y yVar, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, i iVar, b bVar, w wVar, o oVar, in.swiggy.android.tejas.commons.transformers.c cVar3, in.swiggy.android.tejas.feature.menu.health.transformer.b bVar2, in.swiggy.android.tejas.feature.menu.health.transformer.c cVar4, h hVar, f fVar, r rVar, u uVar, t tVar, k kVar, in.swiggy.android.tejas.feature.home.transformers.multicreative.c cVar5, in.swiggy.android.tejas.commons.transformers.c cVar6, in.swiggy.android.tejas.feature.events.grid.transformers.f fVar2, in.swiggy.android.tejas.feature.home.transformers.staggeredgrid.b bVar3, in.swiggy.android.tejas.feature.listing.grid.transformer.v2.footer.a aVar, b0 b0Var) {
        cVar.getClass();
        cVar2.getClass();
        cVar3.getClass();
        cVar6.getClass();
        this.variantsV2Transformer = yVar;
        this.itemAttributeTransformer = cVar;
        this.ribbonDataTransformer = cVar2;
        this.itemTagsListTransformer = iVar;
        this.addonGroupTransformer = bVar;
        this.variantTransformer = wVar;
        this.itemOfferTagListTransformer = oVar;
        this.priceComparisonCommsTransformer = cVar3;
        this.menuItemTransformer = bVar2;
        this.menuSpecialCategoryTagTransformer = cVar4;
        this.dishPersonalisationMarkerTransformer = hVar;
        this.customisationCategoryTransformer = fVar;
        this.menuScrollConfigTransformer = rVar;
        this.serveSizeTransformer = uVar;
        this.ratingsPresentationConfigTransformer = tVar;
        this.menuItemOfferCategoryTransformer = kVar;
        this.videoCardTransformer = cVar5;
        this.textInfoTransformer = cVar6;
        this.textWithLimiterV2Transformer = fVar2;
        this.imageInfoLayoutCardItemStyleTransformer = bVar3;
        this.gridFooterTransformer = aVar;
        this.widgetBadgesTransformer = b0Var;
    }

    public static ArrayList a(List list) {
        if (list == null) {
            return new ArrayList();
        }
        List<ImageBadges> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        for (ImageBadges imageBadges : list2) {
            Padding padding = imageBadges.getPadding();
            in.swiggy.android.tejas.commons.listing.grid.model.Padding padding2 = padding != null ? new in.swiggy.android.tejas.commons.listing.grid.model.Padding(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()) : null;
            String name = imageBadges.getName();
            String image_id = imageBadges.getImage_id();
            ImageBadges.RelativeSize size = imageBadges.getSize();
            float height = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float width = size != null ? size.getWidth() : 0.0f;
            ImageBadges.RelativeSize size2 = imageBadges.getSize();
            if (size2 != null) {
                height = size2.getHeight();
            }
            arrayList.add(new DishImageBadge(name, image_id, new RelativeSize(width, height), padding2));
        }
        return arrayList;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ImageViewState imageViewStateValueOf;
        ItemCartCategoryType itemCartCategoryTypeValueOf;
        ServeSize serve_size;
        AggregatedRating aggregated_rating;
        AggregatedRating aggregated_rating2;
        AggregatedRating aggregated_rating3;
        DishInfo dishInfo = (DishInfo) obj;
        dishInfo.getClass();
        MenuItem menuItem = new MenuItem();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = dishInfo.getItem_info_tags().iterator();
        while (it.hasNext()) {
            Info info = (Info) this.menuItemTransformer.transform((ItemInfoTag) it.next());
            if (info != null) {
                arrayList.add(info);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = dishInfo.getSpecial_category_tags().iterator();
        while (it2.hasNext()) {
            MenuSpecialItemCategoryTags menuSpecialItemCategoryTags = (MenuSpecialItemCategoryTags) this.menuSpecialCategoryTagTransformer.transform((SpecialCategoryTag) it2.next());
            if (menuSpecialItemCategoryTags != null) {
                arrayList2.add(menuSpecialItemCategoryTags);
            }
        }
        menuItem.mId = dishInfo.getId();
        menuItem.parentId = dishInfo.getParent_id();
        menuItem.mName = StringsKt.u0(dishInfo.getName()).toString();
        menuItem.mCategory = dishInfo.getCategory();
        menuItem.mImagePath = dishInfo.getImage_id();
        menuItem.mIsVeg = dishInfo.getIs_veg() == 1;
        menuItem.mIsInStock = dishInfo.getIn_stock() == 1;
        menuItem.mDescription = StringsKt.u0(dishInfo.getDescription()).toString();
        menuItem.mMaxAddons = dishInfo.getMax_addons();
        menuItem.mMaxFreeAddons = dishInfo.getMax_free_addons();
        menuItem.mRestaurantId = dishInfo.getRest_id();
        menuItem.mRewardType = dishInfo.getReward_type();
        menuItem.imageOverlayText = dishInfo.getImage_overlay_text();
        menuItem.boltImageId = dishInfo.getBolt_image_id();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ribbonDataTransformer;
        Ribbon ribbon = dishInfo.getRibbon();
        if (ribbon == null) {
            ribbon = new Ribbon(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
        }
        RibbonInfo ribbonInfo = (RibbonInfo) cVar.transform(ribbon);
        menuItem.ribbonData = ribbonInfo != null ? ribbonInfo.mRibbonData : null;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.itemAttributeTransformer;
        DishAttribute item_attribute = dishInfo.getItem_attribute();
        if (item_attribute == null) {
            item_attribute = new DishAttribute(null, null, null, null, null, null, null, null, false, 0, null, null, 4095, null);
        }
        menuItem.itemAttributes = (MenuAttributes) cVar2.transform(item_attribute);
        menuItem.nudgeType = dishInfo.getItem_nudge_type();
        DishInfo.Accessibility accessibility = dishInfo.getAccessibility();
        String alt_text = accessibility != null ? accessibility.getAlt_text() : null;
        if (alt_text == null) {
            alt_text = "";
        }
        menuItem.contentDescription = alt_text;
        DishInfo.Accessibility accessibility2 = dishInfo.getAccessibility();
        String alt_text_cta = accessibility2 != null ? accessibility2.getAlt_text_cta() : null;
        if (alt_text_cta == null) {
            alt_text_cta = "";
        }
        menuItem.actionContentDescription = alt_text_cta;
        menuItem.isHealthy = Boolean.valueOf(dishInfo.getIs_healthy());
        menuItem.isBestSeller = Boolean.valueOf(dishInfo.getIs_bestseller());
        menuItem.isGuiltFree = Boolean.valueOf(dishInfo.getIs_guiltfree());
        menuItem.isKidCategory = Boolean.valueOf(dishInfo.getIs_kidcategory());
        menuItem.itemInfoTags = arrayList;
        menuItem.newSpecialCategoryTags = arrayList2;
        ImageView image_view = dishInfo.getImage_view();
        if (image_view != null) {
            imageViewStateValueOf = ImageViewState.valueOf(image_view instanceof ImageView.Unrecognized ? "UNRECOGNIZED" : image_view.toString());
        } else {
            imageViewStateValueOf = ImageViewState.UNRECOGNIZED;
        }
        menuItem.imageViewState = imageViewStateValueOf;
        Ratings ratings = dishInfo.getRatings();
        String rating = (ratings == null || (aggregated_rating3 = ratings.getAggregated_rating()) == null) ? null : aggregated_rating3.getRating();
        if (rating == null) {
            rating = "";
        }
        menuItem.rating = rating;
        Ratings ratings2 = dishInfo.getRatings();
        String rating_count = (ratings2 == null || (aggregated_rating2 = ratings2.getAggregated_rating()) == null) ? null : aggregated_rating2.getRating_count();
        if (rating_count == null) {
            rating_count = "";
        }
        menuItem.ratingCount = rating_count;
        Ratings ratings3 = dishInfo.getRatings();
        String rating_count_v2 = (ratings3 == null || (aggregated_rating = ratings3.getAggregated_rating()) == null) ? null : aggregated_rating.getRating_count_v2();
        menuItem.ratingCountV2 = rating_count_v2 != null ? rating_count_v2 : "";
        com.swiggy.cms.catalogintelligence.entityattributes.v1.ItemCartCategoryType item_cart_category_type = dishInfo.getItem_cart_category_type();
        if (item_cart_category_type != null) {
            boolean z = item_cart_category_type instanceof com.swiggy.cms.catalogintelligence.entityattributes.v1.ItemCartCategoryType.Unrecognized;
            if (Intrinsics.e(z ? "UNRECOGNIZED" : item_cart_category_type.toString(), "UNRECOGNIZED")) {
                itemCartCategoryTypeValueOf = ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_INVALID;
            } else {
                itemCartCategoryTypeValueOf = ItemCartCategoryType.valueOf(z ? "UNRECOGNIZED" : item_cart_category_type.toString());
            }
        } else {
            itemCartCategoryTypeValueOf = ItemCartCategoryType.ITEM_CART_CATEGORY_TYPE_INVALID;
        }
        menuItem.itemCartCategoryType = itemCartCategoryTypeValueOf;
        menuItem.preAddedQuantity = dishInfo.getPre_added_quantity();
        menuItem.outOfStockImageId = dishInfo.getOut_of_stock_image_id();
        menuItem.cartContext = dishInfo.getCart_context();
        menuItem.imageBadges = a(dishInfo.getImage_badges());
        menuItem.itemOverlayTags = a(dishInfo.getItem_overlay_tags());
        menuItem.enableWidgetBadges = dishInfo.getEnable_widget_badges();
        List<PositionedWidgetBadgeList> widget_badges = dishInfo.getWidget_badges();
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = widget_badges.iterator();
        while (it3.hasNext()) {
            in.swiggy.android.tejas.commons.oldapi.models.menu.d dVar = (in.swiggy.android.tejas.commons.oldapi.models.menu.d) this.widgetBadgesTransformer.transform((PositionedWidgetBadgeList) it3.next());
            if (dVar != null) {
                arrayList3.add(dVar);
            }
        }
        menuItem.widgetBadges = arrayList3;
        if (dishInfo.getRatings() != null) {
            Ratings ratings4 = dishInfo.getRatings();
            if ((ratings4 != null ? ratings4.getRatings_presentation_config() : null) != null) {
                Ratings ratings5 = dishInfo.getRatings();
                if (!Intrinsics.e(ratings5 != null ? ratings5.getRatings_presentation_config() : null, new RatingsPresentationConfig(null, null, null, null, null, null, null, null, null, 511, null))) {
                    in.swiggy.android.tejas.commons.transformers.c cVar3 = this.ratingsPresentationConfigTransformer;
                    Ratings ratings6 = dishInfo.getRatings();
                    ratings6.getClass();
                    RatingsPresentationConfig ratings_presentation_config = ratings6.getRatings_presentation_config();
                    ratings_presentation_config.getClass();
                    menuItem.ratingsPresentationConfig = (in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig) cVar3.transform(ratings_presentation_config);
                }
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator<T> it4 = dishInfo.getMenu_filter_ids().iterator();
        while (it4.hasNext()) {
            arrayList4.add((String) it4.next());
        }
        menuItem.menuFilterIds = arrayList4;
        ArrayList arrayList5 = new ArrayList();
        Iterator<T> it5 = dishInfo.getCustomisation_categories().iterator();
        while (it5.hasNext()) {
            CustomisationCategory customisationCategory = (CustomisationCategory) this.customisationCategoryTransformer.transform((com.swiggy.presentation.food.v2.CustomisationCategory) it5.next());
            if (customisationCategory != null) {
                arrayList5.add(customisationCategory);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator<T> it6 = dishInfo.getAddons().iterator();
        while (it6.hasNext()) {
            AddonGroup addonGroup = (AddonGroup) this.addonGroupTransformer.transform((com.swiggy.presentation.food.v2.AddonGroup) it6.next());
            if (addonGroup != null) {
                arrayList6.add(addonGroup);
            }
        }
        menuItem.customisationCategory = arrayList5;
        menuItem.mPrice = dishInfo.getPrice();
        menuItem.mFinalPrice = Double.valueOf(dishInfo.getFinal_price());
        menuItem.isBolt = Boolean.valueOf(dishInfo.getIs_bolt());
        menuItem.mOutOfStockMessage = dishInfo.getOut_of_stock_message();
        menuItem.mNextAvailableAtMessage = dishInfo.getNext_available_at_message();
        menuItem.mDefaultPrice = dishInfo.getDefault_price();
        float variants_v2_price = dishInfo.getVariants_v2_price();
        Float fValueOf = Float.valueOf(variants_v2_price);
        if (variants_v2_price == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fValueOf = null;
        }
        menuItem.variantsV2PriceInRupees = fValueOf != null ? Double.valueOf(fValueOf.floatValue()) : null;
        menuItem.maxQuantity = dishInfo.getMax_quantity();
        menuItem.itemLevelDiscount = dishInfo.getItem_level_discount().getF26884a();
        menuItem.isStrikeThrough = Boolean.valueOf(dishInfo.getItem_price_strike_off());
        menuItem.itemLevelOfferTag = (List) this.itemOfferTagListTransformer.transform(dishInfo);
        menuItem.specialCategoryTags = (List) this.itemTagsListTransformer.transform(dishInfo);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.dishPersonalisationMarkerTransformer;
        DishPersonalizedMarker dish_personalized_marker = dishInfo.getDish_personalized_marker();
        if (dish_personalized_marker == null) {
            dish_personalized_marker = new DishPersonalizedMarker(null, null, null, 7, null);
        }
        menuItem.dishPersonalisationMarker = (DishPersonalisationMarker) cVar4.transform(dish_personalized_marker);
        List<String> offer_ids = dishInfo.getOffer_ids();
        ArrayList arrayList7 = new ArrayList(kotlin.collections.b0.q(offer_ids, 10));
        Iterator<T> it7 = offer_ids.iterator();
        while (it7.hasNext()) {
            arrayList7.add((String) it7.next());
        }
        menuItem.offerIds = arrayList7;
        menuItem.itemOfferCartMeta = dishInfo.getItem_offer_cart_meta();
        menuItem.mAddonGroups = arrayList6;
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.variantTransformer;
        Variant variants = dishInfo.getVariants();
        if (variants == null) {
            variants = new Variant(null, null, null, 7, null);
        }
        menuItem.mVariants = (Variants) cVar5.transform(variants);
        in.swiggy.android.tejas.commons.transformers.c cVar6 = this.variantsV2Transformer;
        VariantsV2 variants_v2 = dishInfo.getVariants_v2();
        if (variants_v2 == null) {
            variants_v2 = new VariantsV2(null, null, null, 7, null);
        }
        menuItem.mVariantsV2 = (in.swiggy.android.tejas.commons.oldapi.models.menu.VariantsV2) cVar6.transform(variants_v2);
        ImageBadges.RelativeSize size = dishInfo.getSize();
        float width = size != null ? size.getWidth() : 0.0f;
        ImageBadges.RelativeSize size2 = dishInfo.getSize();
        menuItem.dishImageSize = new ImageSize(width, size2 != null ? size2.getHeight() : 0.0f);
        menuItem.isNinetyNineStoreItem = dishInfo.getIs_ninetyninestore_item();
        menuItem.ninetyNineStoreImage = dishInfo.getNinetyninestore_image();
        menuItem.hideDescription = Boolean.valueOf(dishInfo.getHide_description());
        if (dishInfo.getServe_size() != null && !Intrinsics.e(dishInfo.getServe_size(), new ServeSize(null, null, null, null, null, null, null, null, 255, null)) && (serve_size = dishInfo.getServe_size()) != null) {
            menuItem.serveSize = (in.swiggy.android.tejas.commons.feature.listing.dish.model.ServeSize) this.serveSizeTransformer.transform(serve_size);
        }
        in.swiggy.android.tejas.commons.transformers.c cVar7 = this.menuScrollConfigTransformer;
        MenuScrollConfig menu_scroll_config = dishInfo.getMenu_scroll_config();
        if (menu_scroll_config == null) {
            menu_scroll_config = new MenuScrollConfig(false, null, null, 7, null);
        }
        menuItem.menuScrollConfig = (in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig) cVar7.transform(menu_scroll_config);
        float potential_discounted_price = dishInfo.getPotential_discounted_price();
        Float fValueOf2 = Float.valueOf(potential_discounted_price);
        if (potential_discounted_price == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fValueOf2 = null;
        }
        menuItem.potentialDiscountedPrice = fValueOf2 != null ? Double.valueOf(fValueOf2.floatValue()) : null;
        menuItem.offerCategory = (MenuItemOfferCategory) this.menuItemOfferCategoryTransformer.transform(dishInfo.getOffer_category());
        menuItem.offerHeader = dishInfo.getOffer_header();
        menuItem.offerSubHeader = dishInfo.getOffer_sub_header();
        in.swiggy.android.tejas.commons.transformers.c cVar8 = this.videoCardTransformer;
        VideoCardInfo video_info = dishInfo.getVideo_info();
        if (video_info == null) {
            video_info = new VideoCardInfo(null, null, null, null, false, false, false, null, null, false, null, null, false, false, 0, false, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, Integer.MAX_VALUE, null);
        }
        menuItem.videoCardInfo = (VideoCard) cVar8.transform(video_info);
        in.swiggy.android.tejas.commons.transformers.c cVar9 = this.textInfoTransformer;
        TextInfo name_v2 = dishInfo.getName_v2();
        if (name_v2 == null) {
            name_v2 = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        menuItem.nameV2 = (TextInfoV2) cVar9.transform(name_v2);
        in.swiggy.android.tejas.commons.transformers.c cVar10 = this.textWithLimiterV2Transformer;
        TextWithLimiter description_v2 = dishInfo.getDescription_v2();
        if (description_v2 == null) {
            description_v2 = new TextWithLimiter(null, null, null, 7, null);
        }
        menuItem.descriptionV2 = (TextLimiterInternal) cVar10.transform(description_v2);
        in.swiggy.android.tejas.feature.home.transformers.staggeredgrid.b bVar = this.imageInfoLayoutCardItemStyleTransformer;
        ImageInfoLayoutCard.ItemStyle media_dimensions = dishInfo.getMedia_dimensions();
        if (media_dimensions == null) {
            media_dimensions = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
        }
        menuItem.mediaDimensions = bVar.transform(media_dimensions);
        in.swiggy.android.tejas.feature.listing.grid.transformer.v2.footer.a aVar = this.gridFooterTransformer;
        Footer next_category = dishInfo.getNext_category();
        if (next_category == null) {
            next_category = new Footer(null, null, null, null, null, null, 63, null);
        }
        menuItem.nextCategory = aVar.transform(next_category);
        menuItem.isPromoted = dishInfo.getIs_promoted();
        menuItem.dishType = dishInfo.getType();
        PriceComparisonComms price_comparison_comms = dishInfo.getPrice_comparison_comms();
        menuItem.priceComparisonComms = price_comparison_comms != null ? (in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms) this.priceComparisonCommsTransformer.transform(price_comparison_comms) : null;
        String strR = menuItem.r();
        if (MenuItem.NON_VEG.equals(strR)) {
            menuItem.newVegClassifier |= 1;
            menuItem.crossSellFilterClassifier |= 1;
        }
        if (MenuItem.VEG.equals(strR)) {
            menuItem.newVegClassifier |= 2;
            menuItem.crossSellFilterClassifier |= 2;
        }
        if (MenuItem.EGG.equals(strR)) {
            menuItem.newVegClassifier |= 4;
            menuItem.crossSellFilterClassifier |= 4;
        }
        if (menuItem.isHealthy.booleanValue()) {
            menuItem.newVegClassifier |= 8;
        }
        if (menuItem.isBestSeller.booleanValue()) {
            menuItem.newVegClassifier |= 16;
        }
        if (menuItem.isGuiltFree.booleanValue()) {
            menuItem.newVegClassifier |= 32;
        }
        if (menuItem.v()) {
            if (menuItem.itemLevelOfferTag.get(0).getPosition() != null && menuItem.itemLevelOfferTag.get(0).getPosition().intValue() > 0) {
                menuItem.newVegClassifier = ((int) (Math.pow(2.0d, menuItem.itemLevelOfferTag.get(0).getPosition().intValue()) * 1024.0d)) | menuItem.newVegClassifier;
            }
            menuItem.newVegClassifier |= 64;
        }
        try {
            String str = menuItem.rating;
            if (str != null && !str.isEmpty() && Float.parseFloat(menuItem.rating) >= 4.0d) {
                menuItem.newVegClassifier |= 128;
            }
        } catch (Exception unused) {
        }
        if (menuItem.isKidCategory.booleanValue()) {
            menuItem.newVegClassifier |= 256;
        }
        if (menuItem.isBolt.booleanValue()) {
            menuItem.newVegClassifier |= 512;
        }
        return menuItem;
    }
}
