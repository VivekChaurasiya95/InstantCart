package in.swiggy.android.tejas.feature.listing.grid.transformer.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.AnimatedMediaCards;
import com.swiggy.gandalf.widgets.v2.BannerCardInfoWithStyle;
import com.swiggy.gandalf.widgets.v2.BrandPagesInfoCard;
import com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestionList;
import com.swiggy.gandalf.widgets.v2.GridElements;
import com.swiggy.gandalf.widgets.v2.GridWidget;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MxNFlipTextCardInfo;
import com.swiggy.gandalf.widgets.v2.MxNSwiggyOneNBAWidget;
import com.swiggy.gandalf.widgets.v2.NBAV2Widgets;
import com.swiggy.gandalf.widgets.v2.NBAWidgetV2;
import com.swiggy.gandalf.widgets.v2.ReminderNudgeWidgetListWithStyle;
import com.swiggy.gandalf.widgets.v2.TextBoxV2;
import com.swiggy.im.v1.CategoryCollectionCard;
import com.swiggy.im.v1.CompositeMediaLayoutCard;
import com.swiggy.im.v1.ItemCollectionCard;
import com.swiggy.im.v1.MarkerCard;
import com.swiggy.im.v1.MultiCategoryCard;
import com.swiggy.im.v1.MultiCollectionOfferCard;
import com.swiggy.im.v1.PreBookDetailsCard;
import com.swiggy.im.v1.ReelsCollectionCard;
import com.swiggy.im.v1.TopPicksCard;
import com.swiggy.presentation.dinersone.v1.DinersoneRestaurants;
import com.swiggy.presentation.dinersone.v1.EntityTileList;
import com.swiggy.presentation.dinersone.v1.FeaturedDineoutRestaurants;
import com.swiggy.presentation.dinersone.v1.NearByDinersoneRestaurants;
import com.swiggy.presentation.dinersone.v1.SimilarDinersoneRestaurants;
import com.swiggy.presentation.food.v2.CollectionDiscoverCard;
import com.swiggy.presentation.food.v2.DineoutRestaurant;
import com.swiggy.presentation.food.v2.DishCollection;
import com.swiggy.presentation.food.v2.DynamicContent;
import com.swiggy.presentation.food.v2.DynamicContentList;
import com.swiggy.presentation.food.v2.FavouriteRestaurantInfoWithStyle;
import com.swiggy.presentation.food.v2.ItemCollectionWidget;
import com.swiggy.presentation.food.v2.MealsCollection;
import com.swiggy.presentation.food.v2.OfferInfoWithStyle;
import com.swiggy.presentation.food.v2.OfferWidgetBanner;
import com.swiggy.presentation.food.v2.ProductItemCard;
import com.swiggy.presentation.food.v2.RestaurantInfoWithStyle;
import com.swiggy.presentation.food.v2.SimilarCartCollection;
import com.swiggy.presentation.food.v2.SimilarRestaurantsInfoWithStyle;
import com.swiggy.presentation.food.v2.SkuCollections;
import com.swiggy.presentation.food.v2.StoryDiscoverCard;
import com.swiggy.presentation.stores.v1.StoresInfoWithStyle;
import in.swiggy.android.tejas.commons.feature.dineout.grid.model.DineoutRestaurantSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridNBAWidgetV2Section;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAWidgetV2Data;
import in.swiggy.android.tejas.commons.feature.listing.grid.transformer.v2.CategoryCollectionCardTransformer;
import in.swiggy.android.tejas.commons.listing.grid.model.GridBannerSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCollectionDiscoveryCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDiscoveryCartSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridStoryDiscoveryCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.reminderWidgetV2.transformer.ReminderNudgeWidgetListWithStyleEntityTransformer;
import in.swiggy.android.tejas.im.grid.transformers.InstamartItemsCollectionTransformer;
import in.swiggy.android.tejas.im.multicategory.transformers.InstamartMultiCategoryTransformer;
import in.swiggy.android.tejas.im.prebook.transformer.PrebookedListItemTransformer;
import in.swiggy.android.tejas.im.reels.transformers.ImReelsCollectionTransformer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class v {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c bannerCardInfoWithStyle;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c brandPagesTransformer;

    @NotNull
    private final CategoryCollectionCardTransformer categoryCollectionCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c collectionDiscoveryCardTransformer;

    @NotNull
    private final i compositeMediaLayoutTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dineoutRestaurantSectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.d dinersoneGridItemFactory;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c discoveryCartsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.dishfirst.a dishFirstItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicFlipTextSectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c favouritesEntityTransformer;

    @NotNull
    private final n globalAutoSuggestionListEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridImageInfoLayoutTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridMediaCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridPageHeaderSectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridTextBoxSectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c imReelsCollectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.giftStore.transformers.a imToProductSectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c imageInfoLayoutTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c instamartItemCollectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c instamartMultiCategoryTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.discovery.b itemCollectionSectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c loudOfferTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c markerCardSectionTransfer;

    @NotNull
    private final in.swiggy.android.tejas.feature.meal.c mealsCollectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c prebookedListItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.giftStore.transformers.c productCardWidgetSectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c reminderNudgeWidgetListWithStyleEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c remoteLottieSectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantCollectionEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c similarRestaurantTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c storesLayoutTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c storyDiscoveryCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c swiggyOneNBASectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c timeBoundOfferTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c topPicksTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c valuePerceptionTransformer;

    public v(b0 b0Var, c0 c0Var, in.swiggy.android.tejas.feature.home.grid.transformers.stores.a aVar, in.swiggy.android.tejas.feature.menu.offer.transformer.a aVar2, in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.transformer.a aVar3, in.swiggy.android.tejas.feature.home.grid.transformers.restaurants.a aVar4, in.swiggy.android.tejas.feature.home.grid.transformers.favourites.b bVar, in.swiggy.android.tejas.feature.home.grid.transformers.restaurant.a aVar5, in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.e eVar, in.swiggy.android.tejas.feature.listing.grid.transformer.v1.a aVar6, in.swiggy.android.tejas.feature.home.grid.transformers.fliptext.c cVar, in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.e eVar2, in.swiggy.android.tejas.feature.listing.grid.transformer.v2.media.b bVar2, in.swiggy.android.tejas.feature.listing.grid.transformer.v2.brandPages.a aVar7, in.swiggy.android.tejas.feature.home.grid.transformers.swiggyonenba.b bVar3, i0 i0Var, h hVar, in.swiggy.android.tejas.feature.listing.grid.transformer.v2.discoverycarts.a aVar8, ReminderNudgeWidgetListWithStyleEntityTransformer reminderNudgeWidgetListWithStyleEntityTransformer, in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.b bVar4, in.swiggy.android.tejas.im.valuePerception.b bVar5, InstamartItemsCollectionTransformer instamartItemsCollectionTransformer, InstamartMultiCategoryTransformer instamartMultiCategoryTransformer, in.swiggy.android.tejas.im.topPicks.e eVar3, in.swiggy.android.tejas.feature.discovery.b bVar6, in.swiggy.android.tejas.feature.dishfirst.a aVar9, in.swiggy.android.tejas.feature.meal.c cVar2, CategoryCollectionCardTransformer categoryCollectionCardTransformer, in.swiggy.android.tejas.giftStore.transformers.c cVar3, in.swiggy.android.tejas.giftStore.transformers.a aVar10, i iVar, n nVar, in.swiggy.android.tejas.feature.listing.marker.transformer.a aVar11, in.swiggy.android.tejas.commons.d dVar, PrebookedListItemTransformer prebookedListItemTransformer, ImReelsCollectionTransformer imReelsCollectionTransformer, in.swiggy.android.tejas.feature.dineout.restaurantcollection.p pVar) {
        dVar.getClass();
        this.imageInfoLayoutTransformer = b0Var;
        this.gridImageInfoLayoutTransformer = c0Var;
        this.storesLayoutTransformer = aVar;
        this.loudOfferTransformer = aVar2;
        this.timeBoundOfferTransformer = aVar3;
        this.similarRestaurantTransformer = aVar4;
        this.favouritesEntityTransformer = bVar;
        this.restaurantCollectionEntityTransformer = aVar5;
        this.remoteLottieSectionTransformer = eVar;
        this.bannerCardInfoWithStyle = aVar6;
        this.dynamicFlipTextSectionTransformer = cVar;
        this.gridTextBoxSectionTransformer = eVar2;
        this.gridMediaCardTransformer = bVar2;
        this.brandPagesTransformer = aVar7;
        this.swiggyOneNBASectionTransformer = bVar3;
        this.storyDiscoveryCardTransformer = i0Var;
        this.collectionDiscoveryCardTransformer = hVar;
        this.discoveryCartsTransformer = aVar8;
        this.reminderNudgeWidgetListWithStyleEntityTransformer = reminderNudgeWidgetListWithStyleEntityTransformer;
        this.gridPageHeaderSectionTransformer = bVar4;
        this.valuePerceptionTransformer = bVar5;
        this.instamartItemCollectionTransformer = instamartItemsCollectionTransformer;
        this.instamartMultiCategoryTransformer = instamartMultiCategoryTransformer;
        this.topPicksTransformer = eVar3;
        this.itemCollectionSectionTransformer = bVar6;
        this.dishFirstItemTransformer = aVar9;
        this.mealsCollectionTransformer = cVar2;
        this.categoryCollectionCardTransformer = categoryCollectionCardTransformer;
        this.productCardWidgetSectionTransformer = cVar3;
        this.imToProductSectionTransformer = aVar10;
        this.compositeMediaLayoutTransformer = iVar;
        this.globalAutoSuggestionListEntityTransformer = nVar;
        this.markerCardSectionTransfer = aVar11;
        this.dinersoneGridItemFactory = dVar;
        this.prebookedListItemTransformer = prebookedListItemTransformer;
        this.imReelsCollectionTransformer = imReelsCollectionTransformer;
        this.dineoutRestaurantSectionTransformer = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:590:0x08da  */
    public final GridWidgetItem a(GridWidget gridWidget) {
        GridWidgetItem gridWidgetItem;
        AnyMessage info_with_style;
        GridNBAWidgetV2Section gridNBAWidgetV2Section;
        AnyMessage info_with_style2;
        ReelsCollectionCard reelsCollectionCard;
        AnyMessage info_with_style3;
        AnyMessage info_with_style4;
        PreBookDetailsCard preBookDetailsCard;
        AnyMessage info_with_style5;
        AnyMessage info_with_style6;
        MarkerCard markerCard;
        AnyMessage info_with_style7;
        AnyMessage info_with_style8;
        GlobalAutoSuggestionList globalAutoSuggestionList;
        AnyMessage info_with_style9;
        AnyMessage info_with_style10;
        CompositeMediaLayoutCard compositeMediaLayoutCard;
        AnyMessage info_with_style11;
        AnyMessage info_with_style12;
        ProductItemCard productItemCard;
        AnyMessage info_with_style13;
        AnyMessage info_with_style14;
        CategoryCollectionCard categoryCollectionCard;
        AnyMessage info_with_style15;
        AnyMessage info_with_style16;
        ItemCollectionWidget itemCollectionWidget;
        AnyMessage info_with_style17;
        AnyMessage info_with_style18;
        TopPicksCard topPicksCard;
        AnyMessage info_with_style19;
        AnyMessage info_with_style20;
        MultiCategoryCard multiCategoryCard;
        AnyMessage info_with_style21;
        AnyMessage info_with_style22;
        ItemCollectionCard itemCollectionCard;
        AnyMessage info_with_style23;
        AnyMessage info_with_style24;
        MultiCollectionOfferCard multiCollectionOfferCard;
        AnyMessage info_with_style25;
        AnyMessage info_with_style26;
        Header header;
        AnyMessage info_with_style27;
        AnyMessage info_with_style28;
        ReminderNudgeWidgetListWithStyle reminderNudgeWidgetListWithStyle;
        AnyMessage info_with_style29;
        AnyMessage info_with_style30;
        SimilarCartCollection similarCartCollection;
        AnyMessage info_with_style31;
        AnyMessage info_with_style32;
        CollectionDiscoverCard collectionDiscoverCard;
        AnyMessage info_with_style33;
        AnyMessage info_with_style34;
        StoryDiscoverCard storyDiscoverCard;
        AnyMessage info_with_style35;
        AnyMessage info_with_style36;
        MxNSwiggyOneNBAWidget mxNSwiggyOneNBAWidget;
        AnyMessage info_with_style37;
        AnyMessage info_with_style38;
        BrandPagesInfoCard brandPagesInfoCard;
        AnyMessage info_with_style39;
        AnyMessage info_with_style40;
        MediaInfoLayoutCard mediaInfoLayoutCard;
        AnyMessage info_with_style41;
        AnyMessage info_with_style42;
        TextBoxV2 textBoxV2;
        AnyMessage info_with_style43;
        AnyMessage info_with_style44;
        MxNFlipTextCardInfo mxNFlipTextCardInfo;
        AnyMessage info_with_style45;
        AnyMessage info_with_style46;
        BannerCardInfoWithStyle bannerCardInfoWithStyle;
        AnyMessage info_with_style47;
        AnyMessage info_with_style48;
        OfferWidgetBanner offerWidgetBanner;
        AnyMessage info_with_style49;
        AnyMessage info_with_style50;
        LotteInfoLayoutCard lotteInfoLayoutCard;
        AnyMessage info_with_style51;
        AnyMessage info_with_style52;
        FavouriteRestaurantInfoWithStyle favouriteRestaurantInfoWithStyle;
        AnyMessage info_with_style53;
        AnyMessage info_with_style54;
        RestaurantInfoWithStyle restaurantInfoWithStyle;
        AnyMessage info_with_style55;
        AnyMessage info_with_style56;
        MealsCollection mealsCollection;
        AnyMessage info_with_style57;
        AnyMessage info_with_style58;
        DishCollection dishCollection;
        AnyMessage info_with_style59;
        AnyMessage info_with_style60;
        SimilarRestaurantsInfoWithStyle similarRestaurantsInfoWithStyle;
        AnyMessage info_with_style61;
        AnyMessage info_with_style62;
        OfferInfoWithStyle offerInfoWithStyle;
        AnyMessage info_with_style63;
        AnyMessage info_with_style64;
        StoresInfoWithStyle storesInfoWithStyle;
        AnyMessage info_with_style65;
        AnyMessage info_with_style66;
        DynamicContentList dynamicContentListA;
        AnyMessage info_with_style67;
        AnyMessage info_with_style68;
        ImageInfoLayoutCard imageInfoLayoutCard;
        AnyMessage info_with_style69;
        List<ImageInfoLayoutCard.ImageCardInfo> info;
        gridWidget.getClass();
        if (gridWidget.getImage_grid_cards() != null) {
            ImageInfoLayoutCard image_grid_cards = gridWidget.getImage_grid_cards();
            if (image_grid_cards == null || (info = image_grid_cards.getInfo()) == null) {
                info = EmptyList.f87280a;
            }
            if (!info.isEmpty()) {
                return (GridImageSection) this.imageInfoLayoutTransformer.transform(gridWidget);
            }
        }
        GridElements grid_elements = gridWidget.getGrid_elements();
        if (((grid_elements == null || (info_with_style69 = grid_elements.getInfo_with_style()) == null) ? null : (ImageInfoLayoutCard) info_with_style69.unpackOrNull(ImageInfoLayoutCard.ADAPTER)) != null) {
            GridElements grid_elements2 = gridWidget.getGrid_elements();
            if (grid_elements2 != null && (info_with_style68 = grid_elements2.getInfo_with_style()) != null && (imageInfoLayoutCard = (ImageInfoLayoutCard) info_with_style68.unpackOrNull(ImageInfoLayoutCard.ADAPTER)) != null) {
                return (GridImageSection) this.gridImageInfoLayoutTransformer.transform(imageInfoLayoutCard);
            }
        } else {
            GridElements grid_elements3 = gridWidget.getGrid_elements();
            if (((grid_elements3 == null || (info_with_style67 = grid_elements3.getInfo_with_style()) == null) ? null : (DynamicContentList) info_with_style67.unpackOrNull(DynamicContentList.ADAPTER)) != null) {
                GridElements grid_elements4 = gridWidget.getGrid_elements();
                if (grid_elements4 != null && (info_with_style66 = grid_elements4.getInfo_with_style()) != null && (dynamicContentListA = (DynamicContentList) info_with_style66.unpackOrNull(DynamicContentList.ADAPTER)) != null) {
                    List<DynamicContent> content_list = dynamicContentListA.getContent_list();
                    boolean z = false;
                    if (!(content_list instanceof Collection) || !content_list.isEmpty()) {
                        Iterator<T> it = content_list.iterator();
                        while (it.hasNext()) {
                            DineoutRestaurant entity = ((DynamicContent) it.next()).getEntity();
                            if (Intrinsics.e(entity != null ? entity.getWidget_type() : null, DineoutRestaurant.WidgetType.WIDGET_TYPE_LUXE.INSTANCE)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    Layout layout = gridWidget.getLayout();
                    if (kotlin.text.x.q(layout != null ? layout.getDisplay_style() : null, "MINIATURE", true) && !z) {
                        List<DynamicContent> content_list2 = dynamicContentListA.getContent_list();
                        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(content_list2, 10));
                        for (DynamicContent dynamicContentA : content_list2) {
                            DineoutRestaurant entity2 = dynamicContentA.getEntity();
                            if (entity2 != null) {
                                dynamicContentA = DynamicContent.a(dynamicContentA, DineoutRestaurant.a(entity2, null, null, null, DineoutRestaurant.WidgetType.WIDGET_TYPE_SMALL_TILE.INSTANCE, null, null, 55));
                            }
                            arrayList.add(dynamicContentA);
                        }
                        dynamicContentListA = DynamicContentList.a(dynamicContentListA, arrayList, null, null, 30);
                    }
                    return (DineoutRestaurantSection) this.dineoutRestaurantSectionTransformer.transform(dynamicContentListA);
                }
            } else {
                GridElements grid_elements5 = gridWidget.getGrid_elements();
                if (((grid_elements5 == null || (info_with_style65 = grid_elements5.getInfo_with_style()) == null) ? null : (StoresInfoWithStyle) info_with_style65.unpackOrNull(StoresInfoWithStyle.ADAPTER)) != null) {
                    GridElements grid_elements6 = gridWidget.getGrid_elements();
                    if (grid_elements6 != null && (info_with_style64 = grid_elements6.getInfo_with_style()) != null && (storesInfoWithStyle = (StoresInfoWithStyle) info_with_style64.unpackOrNull(StoresInfoWithStyle.ADAPTER)) != null) {
                        return (in.swiggy.android.tejas.feature.home.grid.model.stores.c) this.storesLayoutTransformer.transform(storesInfoWithStyle);
                    }
                } else {
                    GridElements grid_elements7 = gridWidget.getGrid_elements();
                    if (((grid_elements7 == null || (info_with_style63 = grid_elements7.getInfo_with_style()) == null) ? null : (OfferInfoWithStyle) info_with_style63.unpackOrNull(OfferInfoWithStyle.ADAPTER)) != null) {
                        GridElements grid_elements8 = gridWidget.getGrid_elements();
                        if (grid_elements8 != null && (info_with_style62 = grid_elements8.getInfo_with_style()) != null && (offerInfoWithStyle = (OfferInfoWithStyle) info_with_style62.unpackOrNull(OfferInfoWithStyle.ADAPTER)) != null) {
                            return (in.swiggy.android.tejas.feature.menu.offer.model.a) this.loudOfferTransformer.transform(offerInfoWithStyle);
                        }
                    } else {
                        GridElements grid_elements9 = gridWidget.getGrid_elements();
                        if (((grid_elements9 == null || (info_with_style61 = grid_elements9.getInfo_with_style()) == null) ? null : (SimilarRestaurantsInfoWithStyle) info_with_style61.unpackOrNull(SimilarRestaurantsInfoWithStyle.ADAPTER)) != null) {
                            GridElements grid_elements10 = gridWidget.getGrid_elements();
                            if (grid_elements10 != null && (info_with_style60 = grid_elements10.getInfo_with_style()) != null && (similarRestaurantsInfoWithStyle = (SimilarRestaurantsInfoWithStyle) info_with_style60.unpackOrNull(SimilarRestaurantsInfoWithStyle.ADAPTER)) != null) {
                                return (GridSimilarRestaurantSection) this.similarRestaurantTransformer.transform(similarRestaurantsInfoWithStyle);
                            }
                        } else {
                            GridElements grid_elements11 = gridWidget.getGrid_elements();
                            if (((grid_elements11 == null || (info_with_style59 = grid_elements11.getInfo_with_style()) == null) ? null : (DishCollection) info_with_style59.unpackOrNull(DishCollection.ADAPTER)) != null) {
                                GridElements grid_elements12 = gridWidget.getGrid_elements();
                                if (grid_elements12 != null && (info_with_style58 = grid_elements12.getInfo_with_style()) != null && (dishCollection = (DishCollection) info_with_style58.unpackOrNull(DishCollection.ADAPTER)) != null) {
                                    return this.dishFirstItemTransformer.transform(dishCollection);
                                }
                            } else {
                                GridElements grid_elements13 = gridWidget.getGrid_elements();
                                if (((grid_elements13 == null || (info_with_style57 = grid_elements13.getInfo_with_style()) == null) ? null : (MealsCollection) info_with_style57.unpackOrNull(MealsCollection.ADAPTER)) != null) {
                                    GridElements grid_elements14 = gridWidget.getGrid_elements();
                                    if (grid_elements14 != null && (info_with_style56 = grid_elements14.getInfo_with_style()) != null && (mealsCollection = (MealsCollection) info_with_style56.unpackOrNull(MealsCollection.ADAPTER)) != null) {
                                        return this.mealsCollectionTransformer.transform(mealsCollection);
                                    }
                                } else {
                                    GridElements grid_elements15 = gridWidget.getGrid_elements();
                                    if (((grid_elements15 == null || (info_with_style55 = grid_elements15.getInfo_with_style()) == null) ? null : (RestaurantInfoWithStyle) info_with_style55.unpackOrNull(RestaurantInfoWithStyle.ADAPTER)) != null) {
                                        GridElements grid_elements16 = gridWidget.getGrid_elements();
                                        if (grid_elements16 != null && (info_with_style54 = grid_elements16.getInfo_with_style()) != null && (restaurantInfoWithStyle = (RestaurantInfoWithStyle) info_with_style54.unpackOrNull(RestaurantInfoWithStyle.ADAPTER)) != null) {
                                            return (in.swiggy.android.tejas.feature.home.grid.model.restaurants.a) this.restaurantCollectionEntityTransformer.transform(restaurantInfoWithStyle);
                                        }
                                    } else {
                                        GridElements grid_elements17 = gridWidget.getGrid_elements();
                                        if (((grid_elements17 == null || (info_with_style53 = grid_elements17.getInfo_with_style()) == null) ? null : (FavouriteRestaurantInfoWithStyle) info_with_style53.unpackOrNull(FavouriteRestaurantInfoWithStyle.ADAPTER)) != null) {
                                            GridElements grid_elements18 = gridWidget.getGrid_elements();
                                            if (grid_elements18 != null && (info_with_style52 = grid_elements18.getInfo_with_style()) != null && (favouriteRestaurantInfoWithStyle = (FavouriteRestaurantInfoWithStyle) info_with_style52.unpackOrNull(FavouriteRestaurantInfoWithStyle.ADAPTER)) != null) {
                                                return (in.swiggy.android.tejas.feature.home.grid.model.favourite.b) this.favouritesEntityTransformer.transform(favouriteRestaurantInfoWithStyle);
                                            }
                                        } else {
                                            GridElements grid_elements19 = gridWidget.getGrid_elements();
                                            if (((grid_elements19 == null || (info_with_style51 = grid_elements19.getInfo_with_style()) == null) ? null : (LotteInfoLayoutCard) info_with_style51.unpackOrNull(LotteInfoLayoutCard.ADAPTER)) != null) {
                                                GridElements grid_elements20 = gridWidget.getGrid_elements();
                                                if (grid_elements20 != null && (info_with_style50 = grid_elements20.getInfo_with_style()) != null && (lotteInfoLayoutCard = (LotteInfoLayoutCard) info_with_style50.unpackOrNull(LotteInfoLayoutCard.ADAPTER)) != null) {
                                                    return (in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) this.remoteLottieSectionTransformer.transform(lotteInfoLayoutCard);
                                                }
                                            } else {
                                                GridElements grid_elements21 = gridWidget.getGrid_elements();
                                                if (((grid_elements21 == null || (info_with_style49 = grid_elements21.getInfo_with_style()) == null) ? null : (OfferWidgetBanner) info_with_style49.unpackOrNull(OfferWidgetBanner.ADAPTER)) != null) {
                                                    GridElements grid_elements22 = gridWidget.getGrid_elements();
                                                    if (grid_elements22 != null && (info_with_style48 = grid_elements22.getInfo_with_style()) != null && (offerWidgetBanner = (OfferWidgetBanner) info_with_style48.unpackOrNull(OfferWidgetBanner.ADAPTER)) != null) {
                                                        return (in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.a) this.timeBoundOfferTransformer.transform(offerWidgetBanner);
                                                    }
                                                } else {
                                                    GridElements grid_elements23 = gridWidget.getGrid_elements();
                                                    if (((grid_elements23 == null || (info_with_style47 = grid_elements23.getInfo_with_style()) == null) ? null : (BannerCardInfoWithStyle) info_with_style47.unpackOrNull(BannerCardInfoWithStyle.ADAPTER)) != null) {
                                                        GridElements grid_elements24 = gridWidget.getGrid_elements();
                                                        if (grid_elements24 != null && (info_with_style46 = grid_elements24.getInfo_with_style()) != null && (bannerCardInfoWithStyle = (BannerCardInfoWithStyle) info_with_style46.unpackOrNull(BannerCardInfoWithStyle.ADAPTER)) != null) {
                                                            return (GridBannerSection) this.bannerCardInfoWithStyle.transform(bannerCardInfoWithStyle);
                                                        }
                                                    } else {
                                                        GridElements grid_elements25 = gridWidget.getGrid_elements();
                                                        if (((grid_elements25 == null || (info_with_style45 = grid_elements25.getInfo_with_style()) == null) ? null : (MxNFlipTextCardInfo) info_with_style45.unpackOrNull(MxNFlipTextCardInfo.ADAPTER)) != null) {
                                                            GridElements grid_elements26 = gridWidget.getGrid_elements();
                                                            if (grid_elements26 != null && (info_with_style44 = grid_elements26.getInfo_with_style()) != null && (mxNFlipTextCardInfo = (MxNFlipTextCardInfo) info_with_style44.unpackOrNull(MxNFlipTextCardInfo.ADAPTER)) != null) {
                                                                return (in.swiggy.android.tejas.feature.home.grid.model.fliptext.c) this.dynamicFlipTextSectionTransformer.transform(mxNFlipTextCardInfo);
                                                            }
                                                        } else {
                                                            GridElements grid_elements27 = gridWidget.getGrid_elements();
                                                            if (((grid_elements27 == null || (info_with_style43 = grid_elements27.getInfo_with_style()) == null) ? null : (TextBoxV2) info_with_style43.unpackOrNull(TextBoxV2.ADAPTER)) != null) {
                                                                GridElements grid_elements28 = gridWidget.getGrid_elements();
                                                                if (grid_elements28 != null && (info_with_style42 = grid_elements28.getInfo_with_style()) != null && (textBoxV2 = (TextBoxV2) info_with_style42.unpackOrNull(TextBoxV2.ADAPTER)) != null) {
                                                                    return (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.d) this.gridTextBoxSectionTransformer.transform(textBoxV2);
                                                                }
                                                            } else {
                                                                GridElements grid_elements29 = gridWidget.getGrid_elements();
                                                                if (((grid_elements29 == null || (info_with_style41 = grid_elements29.getInfo_with_style()) == null) ? null : (MediaInfoLayoutCard) info_with_style41.unpackOrNull(MediaInfoLayoutCard.ADAPTER)) != null) {
                                                                    GridElements grid_elements30 = gridWidget.getGrid_elements();
                                                                    if (grid_elements30 != null && (info_with_style40 = grid_elements30.getInfo_with_style()) != null && (mediaInfoLayoutCard = (MediaInfoLayoutCard) info_with_style40.unpackOrNull(MediaInfoLayoutCard.ADAPTER)) != null) {
                                                                        return (GridMediaSection) this.gridMediaCardTransformer.transform(mediaInfoLayoutCard);
                                                                    }
                                                                } else {
                                                                    GridElements grid_elements31 = gridWidget.getGrid_elements();
                                                                    if (((grid_elements31 == null || (info_with_style39 = grid_elements31.getInfo_with_style()) == null) ? null : (BrandPagesInfoCard) info_with_style39.unpackOrNull(BrandPagesInfoCard.ADAPTER)) != null) {
                                                                        GridElements grid_elements32 = gridWidget.getGrid_elements();
                                                                        if (grid_elements32 != null && (info_with_style38 = grid_elements32.getInfo_with_style()) != null && (brandPagesInfoCard = (BrandPagesInfoCard) info_with_style38.unpackOrNull(BrandPagesInfoCard.ADAPTER)) != null) {
                                                                            return (in.swiggy.android.tejas.commons.oldapi.models.restaurant.a) this.brandPagesTransformer.transform(brandPagesInfoCard);
                                                                        }
                                                                    } else {
                                                                        GridElements grid_elements33 = gridWidget.getGrid_elements();
                                                                        if (((grid_elements33 == null || (info_with_style37 = grid_elements33.getInfo_with_style()) == null) ? null : (MxNSwiggyOneNBAWidget) info_with_style37.unpackOrNull(MxNSwiggyOneNBAWidget.ADAPTER)) != null) {
                                                                            GridElements grid_elements34 = gridWidget.getGrid_elements();
                                                                            if (grid_elements34 != null && (info_with_style36 = grid_elements34.getInfo_with_style()) != null && (mxNSwiggyOneNBAWidget = (MxNSwiggyOneNBAWidget) info_with_style36.unpackOrNull(MxNSwiggyOneNBAWidget.ADAPTER)) != null) {
                                                                                return (in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.c) this.swiggyOneNBASectionTransformer.transform(mxNSwiggyOneNBAWidget);
                                                                            }
                                                                        } else {
                                                                            GridElements grid_elements35 = gridWidget.getGrid_elements();
                                                                            if (((grid_elements35 == null || (info_with_style35 = grid_elements35.getInfo_with_style()) == null) ? null : (StoryDiscoverCard) info_with_style35.unpackOrNull(StoryDiscoverCard.ADAPTER)) != null) {
                                                                                GridElements grid_elements36 = gridWidget.getGrid_elements();
                                                                                if (grid_elements36 != null && (info_with_style34 = grid_elements36.getInfo_with_style()) != null && (storyDiscoverCard = (StoryDiscoverCard) info_with_style34.unpackOrNull(StoryDiscoverCard.ADAPTER)) != null) {
                                                                                    return (GridStoryDiscoveryCardSection) this.storyDiscoveryCardTransformer.transform(storyDiscoverCard);
                                                                                }
                                                                            } else {
                                                                                GridElements grid_elements37 = gridWidget.getGrid_elements();
                                                                                if (((grid_elements37 == null || (info_with_style33 = grid_elements37.getInfo_with_style()) == null) ? null : (CollectionDiscoverCard) info_with_style33.unpackOrNull(CollectionDiscoverCard.ADAPTER)) != null) {
                                                                                    GridElements grid_elements38 = gridWidget.getGrid_elements();
                                                                                    if (grid_elements38 != null && (info_with_style32 = grid_elements38.getInfo_with_style()) != null && (collectionDiscoverCard = (CollectionDiscoverCard) info_with_style32.unpackOrNull(CollectionDiscoverCard.ADAPTER)) != null) {
                                                                                        return (GridCollectionDiscoveryCardSection) this.collectionDiscoveryCardTransformer.transform(collectionDiscoverCard);
                                                                                    }
                                                                                } else {
                                                                                    GridElements grid_elements39 = gridWidget.getGrid_elements();
                                                                                    if (((grid_elements39 == null || (info_with_style31 = grid_elements39.getInfo_with_style()) == null) ? null : (SimilarCartCollection) info_with_style31.unpackOrNull(SimilarCartCollection.ADAPTER)) != null) {
                                                                                        GridElements grid_elements40 = gridWidget.getGrid_elements();
                                                                                        if (grid_elements40 != null && (info_with_style30 = grid_elements40.getInfo_with_style()) != null && (similarCartCollection = (SimilarCartCollection) info_with_style30.unpackOrNull(SimilarCartCollection.ADAPTER)) != null) {
                                                                                            return (GridDiscoveryCartSection) this.discoveryCartsTransformer.transform(similarCartCollection);
                                                                                        }
                                                                                    } else {
                                                                                        GridElements grid_elements41 = gridWidget.getGrid_elements();
                                                                                        if (((grid_elements41 == null || (info_with_style29 = grid_elements41.getInfo_with_style()) == null) ? null : (ReminderNudgeWidgetListWithStyle) info_with_style29.unpackOrNull(ReminderNudgeWidgetListWithStyle.ADAPTER)) != null) {
                                                                                            GridElements grid_elements42 = gridWidget.getGrid_elements();
                                                                                            if (grid_elements42 != null && (info_with_style28 = grid_elements42.getInfo_with_style()) != null && (reminderNudgeWidgetListWithStyle = (ReminderNudgeWidgetListWithStyle) info_with_style28.unpackOrNull(ReminderNudgeWidgetListWithStyle.ADAPTER)) != null) {
                                                                                                return (in.swiggy.android.tejas.commons.reminderWidgetV2.models.e) this.reminderNudgeWidgetListWithStyleEntityTransformer.transform(reminderNudgeWidgetListWithStyle);
                                                                                            }
                                                                                        } else {
                                                                                            GridElements grid_elements43 = gridWidget.getGrid_elements();
                                                                                            if (((grid_elements43 == null || (info_with_style27 = grid_elements43.getInfo_with_style()) == null) ? null : (Header) info_with_style27.unpackOrNull(Header.ADAPTER)) != null) {
                                                                                                GridElements grid_elements44 = gridWidget.getGrid_elements();
                                                                                                if (grid_elements44 != null && (info_with_style26 = grid_elements44.getInfo_with_style()) != null && (header = (Header) info_with_style26.unpackOrNull(Header.ADAPTER)) != null) {
                                                                                                    return (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.a) this.gridPageHeaderSectionTransformer.transform(header);
                                                                                                }
                                                                                            } else {
                                                                                                GridElements grid_elements45 = gridWidget.getGrid_elements();
                                                                                                if (((grid_elements45 == null || (info_with_style25 = grid_elements45.getInfo_with_style()) == null) ? null : (MultiCollectionOfferCard) info_with_style25.unpackOrNull(MultiCollectionOfferCard.ADAPTER)) != null) {
                                                                                                    GridElements grid_elements46 = gridWidget.getGrid_elements();
                                                                                                    if (grid_elements46 != null && (info_with_style24 = grid_elements46.getInfo_with_style()) != null && (multiCollectionOfferCard = (MultiCollectionOfferCard) info_with_style24.unpackOrNull(MultiCollectionOfferCard.ADAPTER)) != null) {
                                                                                                        return (in.swiggy.android.tejas.im.valuePerception.a) this.valuePerceptionTransformer.transform(multiCollectionOfferCard);
                                                                                                    }
                                                                                                } else {
                                                                                                    GridElements grid_elements47 = gridWidget.getGrid_elements();
                                                                                                    if (((grid_elements47 == null || (info_with_style23 = grid_elements47.getInfo_with_style()) == null) ? null : (ItemCollectionCard) info_with_style23.unpackOrNull(ItemCollectionCard.ADAPTER)) != null) {
                                                                                                        GridElements grid_elements48 = gridWidget.getGrid_elements();
                                                                                                        if (grid_elements48 != null && (info_with_style22 = grid_elements48.getInfo_with_style()) != null && (itemCollectionCard = (ItemCollectionCard) info_with_style22.unpackOrNull(ItemCollectionCard.ADAPTER)) != null) {
                                                                                                            return Intrinsics.e(itemCollectionCard.getView_type(), ItemCollectionCard.ViewType.VIEW_TYPE_GIFTING_ITEM_SMALL.INSTANCE) ? this.imToProductSectionTransformer.transform(itemCollectionCard) : (GridWidgetItem) this.instamartItemCollectionTransformer.transform(itemCollectionCard);
                                                                                                        }
                                                                                                    } else {
                                                                                                        GridElements grid_elements49 = gridWidget.getGrid_elements();
                                                                                                        if (((grid_elements49 == null || (info_with_style21 = grid_elements49.getInfo_with_style()) == null) ? null : (MultiCategoryCard) info_with_style21.unpackOrNull(MultiCategoryCard.ADAPTER)) != null) {
                                                                                                            GridElements grid_elements50 = gridWidget.getGrid_elements();
                                                                                                            if (grid_elements50 != null && (info_with_style20 = grid_elements50.getInfo_with_style()) != null && (multiCategoryCard = (MultiCategoryCard) info_with_style20.unpackOrNull(MultiCategoryCard.ADAPTER)) != null) {
                                                                                                                return (in.swiggy.android.tejas.im.multicategory.models.b) this.instamartMultiCategoryTransformer.transform(multiCategoryCard);
                                                                                                            }
                                                                                                        } else {
                                                                                                            GridElements grid_elements51 = gridWidget.getGrid_elements();
                                                                                                            if (((grid_elements51 == null || (info_with_style19 = grid_elements51.getInfo_with_style()) == null) ? null : (TopPicksCard) info_with_style19.unpackOrNull(TopPicksCard.ADAPTER)) != null) {
                                                                                                                GridElements grid_elements52 = gridWidget.getGrid_elements();
                                                                                                                if (grid_elements52 != null && (info_with_style18 = grid_elements52.getInfo_with_style()) != null && (topPicksCard = (TopPicksCard) info_with_style18.unpackOrNull(TopPicksCard.ADAPTER)) != null) {
                                                                                                                    return (in.swiggy.android.tejas.im.topPicks.c) this.topPicksTransformer.transform(topPicksCard);
                                                                                                                }
                                                                                                            } else {
                                                                                                                GridElements grid_elements53 = gridWidget.getGrid_elements();
                                                                                                                if (((grid_elements53 == null || (info_with_style17 = grid_elements53.getInfo_with_style()) == null) ? null : (ItemCollectionWidget) info_with_style17.unpackOrNull(ItemCollectionWidget.ADAPTER)) != null) {
                                                                                                                    GridElements grid_elements54 = gridWidget.getGrid_elements();
                                                                                                                    if (grid_elements54 != null && (info_with_style16 = grid_elements54.getInfo_with_style()) != null && (itemCollectionWidget = (ItemCollectionWidget) info_with_style16.unpackOrNull(ItemCollectionWidget.ADAPTER)) != null) {
                                                                                                                        return this.itemCollectionSectionTransformer.transform(itemCollectionWidget);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    GridElements grid_elements55 = gridWidget.getGrid_elements();
                                                                                                                    if (((grid_elements55 == null || (info_with_style15 = grid_elements55.getInfo_with_style()) == null) ? null : (CategoryCollectionCard) info_with_style15.unpackOrNull(CategoryCollectionCard.ADAPTER)) != null) {
                                                                                                                        GridElements grid_elements56 = gridWidget.getGrid_elements();
                                                                                                                        if (grid_elements56 != null && (info_with_style14 = grid_elements56.getInfo_with_style()) != null && (categoryCollectionCard = (CategoryCollectionCard) info_with_style14.unpackOrNull(CategoryCollectionCard.ADAPTER)) != null) {
                                                                                                                            return this.categoryCollectionCardTransformer.transform(categoryCollectionCard);
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        GridElements grid_elements57 = gridWidget.getGrid_elements();
                                                                                                                        if (((grid_elements57 == null || (info_with_style13 = grid_elements57.getInfo_with_style()) == null) ? null : (ProductItemCard) info_with_style13.unpackOrNull(ProductItemCard.ADAPTER)) != null) {
                                                                                                                            GridElements grid_elements58 = gridWidget.getGrid_elements();
                                                                                                                            if (grid_elements58 != null && (info_with_style12 = grid_elements58.getInfo_with_style()) != null && (productItemCard = (ProductItemCard) info_with_style12.unpackOrNull(ProductItemCard.ADAPTER)) != null) {
                                                                                                                                return this.productCardWidgetSectionTransformer.transform(productItemCard);
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            GridElements grid_elements59 = gridWidget.getGrid_elements();
                                                                                                                            if (((grid_elements59 == null || (info_with_style11 = grid_elements59.getInfo_with_style()) == null) ? null : (CompositeMediaLayoutCard) info_with_style11.unpackOrNull(CompositeMediaLayoutCard.ADAPTER)) != null) {
                                                                                                                                GridElements grid_elements60 = gridWidget.getGrid_elements();
                                                                                                                                if (grid_elements60 != null && (info_with_style10 = grid_elements60.getInfo_with_style()) != null && (compositeMediaLayoutCard = (CompositeMediaLayoutCard) info_with_style10.unpackOrNull(CompositeMediaLayoutCard.ADAPTER)) != null) {
                                                                                                                                    return this.compositeMediaLayoutTransformer.transform(compositeMediaLayoutCard);
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                GridElements grid_elements61 = gridWidget.getGrid_elements();
                                                                                                                                if (((grid_elements61 == null || (info_with_style9 = grid_elements61.getInfo_with_style()) == null) ? null : (GlobalAutoSuggestionList) info_with_style9.unpackOrNull(GlobalAutoSuggestionList.ADAPTER)) != null) {
                                                                                                                                    GridElements grid_elements62 = gridWidget.getGrid_elements();
                                                                                                                                    if (grid_elements62 != null && (info_with_style8 = grid_elements62.getInfo_with_style()) != null && (globalAutoSuggestionList = (GlobalAutoSuggestionList) info_with_style8.unpackOrNull(GlobalAutoSuggestionList.ADAPTER)) != null) {
                                                                                                                                        return this.globalAutoSuggestionListEntityTransformer.transform(globalAutoSuggestionList);
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    GridElements grid_elements63 = gridWidget.getGrid_elements();
                                                                                                                                    if (((grid_elements63 == null || (info_with_style7 = grid_elements63.getInfo_with_style()) == null) ? null : (MarkerCard) info_with_style7.unpackOrNull(MarkerCard.ADAPTER)) != null) {
                                                                                                                                        GridElements grid_elements64 = gridWidget.getGrid_elements();
                                                                                                                                        if (grid_elements64 != null && (info_with_style6 = grid_elements64.getInfo_with_style()) != null && (markerCard = (MarkerCard) info_with_style6.unpackOrNull(MarkerCard.ADAPTER)) != null) {
                                                                                                                                            return (in.swiggy.android.tejas.feature.listing.marker.model.a) this.markerCardSectionTransfer.transform(markerCard);
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        GridElements grid_elements65 = gridWidget.getGrid_elements();
                                                                                                                                        if (((grid_elements65 == null || (info_with_style5 = grid_elements65.getInfo_with_style()) == null) ? null : (PreBookDetailsCard) info_with_style5.unpackOrNull(PreBookDetailsCard.ADAPTER)) != null) {
                                                                                                                                            GridElements grid_elements66 = gridWidget.getGrid_elements();
                                                                                                                                            if (grid_elements66 != null && (info_with_style4 = grid_elements66.getInfo_with_style()) != null && (preBookDetailsCard = (PreBookDetailsCard) info_with_style4.unpackOrNull(PreBookDetailsCard.ADAPTER)) != null) {
                                                                                                                                                return (in.swiggy.android.tejas.im.prebook.b) this.prebookedListItemTransformer.transform(preBookDetailsCard);
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            GridElements grid_elements67 = gridWidget.getGrid_elements();
                                                                                                                                            if (((grid_elements67 == null || (info_with_style3 = grid_elements67.getInfo_with_style()) == null) ? null : (ReelsCollectionCard) info_with_style3.unpackOrNull(ReelsCollectionCard.ADAPTER)) != null) {
                                                                                                                                                GridElements grid_elements68 = gridWidget.getGrid_elements();
                                                                                                                                                if (grid_elements68 != null && (info_with_style2 = grid_elements68.getInfo_with_style()) != null && (reelsCollectionCard = (ReelsCollectionCard) info_with_style2.unpackOrNull(ReelsCollectionCard.ADAPTER)) != null) {
                                                                                                                                                    return (in.swiggy.android.tejas.im.reels.models.b) this.imReelsCollectionTransformer.transform(reelsCollectionCard);
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                in.swiggy.android.transformersPlugin.feature.listing.grid.transformer.v2.a aVar = (in.swiggy.android.transformersPlugin.feature.listing.grid.transformer.v2.a) this.dinersoneGridItemFactory;
                                                                                                                                                aVar.getClass();
                                                                                                                                                GridElements grid_elements69 = gridWidget.getGrid_elements();
                                                                                                                                                if (grid_elements69 == null || (info_with_style = grid_elements69.getInfo_with_style()) == null) {
                                                                                                                                                    gridWidgetItem = null;
                                                                                                                                                } else {
                                                                                                                                                    ProtoAdapter<DynamicContentList> protoAdapter = DynamicContentList.ADAPTER;
                                                                                                                                                    if (info_with_style.unpackOrNull(protoAdapter) != null) {
                                                                                                                                                        gridWidgetItem = (GridWidgetItem) aVar.f67937j.transform(info_with_style.unpack(protoAdapter));
                                                                                                                                                    } else {
                                                                                                                                                        ProtoAdapter<NearByDinersoneRestaurants> protoAdapter2 = NearByDinersoneRestaurants.ADAPTER;
                                                                                                                                                        if (info_with_style.unpackOrNull(protoAdapter2) != null) {
                                                                                                                                                            gridWidgetItem = (GridWidgetItem) aVar.f67929a.transform(info_with_style.unpack(protoAdapter2));
                                                                                                                                                        } else {
                                                                                                                                                            ProtoAdapter<SimilarDinersoneRestaurants> protoAdapter3 = SimilarDinersoneRestaurants.ADAPTER;
                                                                                                                                                            if (info_with_style.unpackOrNull(protoAdapter3) != null) {
                                                                                                                                                                gridWidgetItem = (GridWidgetItem) aVar.b.transform(info_with_style.unpack(protoAdapter3));
                                                                                                                                                            } else {
                                                                                                                                                                ProtoAdapter<DinersoneRestaurants> protoAdapter4 = DinersoneRestaurants.ADAPTER;
                                                                                                                                                                if (info_with_style.unpackOrNull(protoAdapter4) != null) {
                                                                                                                                                                    gridWidgetItem = (GridWidgetItem) aVar.f67930c.transform(info_with_style.unpack(protoAdapter4));
                                                                                                                                                                } else {
                                                                                                                                                                    ProtoAdapter<EntityTileList> protoAdapter5 = EntityTileList.ADAPTER;
                                                                                                                                                                    if (info_with_style.unpackOrNull(protoAdapter5) != null) {
                                                                                                                                                                        gridWidgetItem = (GridWidgetItem) aVar.f67931d.transform(info_with_style.unpack(protoAdapter5));
                                                                                                                                                                    } else {
                                                                                                                                                                        ProtoAdapter<FeaturedDineoutRestaurants> protoAdapter6 = FeaturedDineoutRestaurants.ADAPTER;
                                                                                                                                                                        if (info_with_style.unpackOrNull(protoAdapter6) != null) {
                                                                                                                                                                            gridWidgetItem = (GridWidgetItem) aVar.f67932e.transform(info_with_style.unpack(protoAdapter6));
                                                                                                                                                                        } else {
                                                                                                                                                                            ProtoAdapter<SkuCollections> protoAdapter7 = SkuCollections.ADAPTER;
                                                                                                                                                                            if (info_with_style.unpackOrNull(protoAdapter7) != null) {
                                                                                                                                                                                gridWidgetItem = (GridWidgetItem) aVar.f67933f.transform(info_with_style.unpack(protoAdapter7));
                                                                                                                                                                            } else {
                                                                                                                                                                                ProtoAdapter<NBAV2Widgets> protoAdapter8 = NBAV2Widgets.ADAPTER;
                                                                                                                                                                                if (info_with_style.unpackOrNull(protoAdapter8) != null) {
                                                                                                                                                                                    NBAWidgetV2Data nBAWidgetV2Data = (NBAWidgetV2Data) aVar.f67934g.transform(info_with_style.unpack(protoAdapter8));
                                                                                                                                                                                    if (nBAWidgetV2Data != null) {
                                                                                                                                                                                        gridNBAWidgetV2Section = new GridNBAWidgetV2Section(nBAWidgetV2Data);
                                                                                                                                                                                        gridWidgetItem = gridNBAWidgetV2Section;
                                                                                                                                                                                    } else {
                                                                                                                                                                                        gridWidgetItem = null;
                                                                                                                                                                                    }
                                                                                                                                                                                } else {
                                                                                                                                                                                    ProtoAdapter<NBAWidgetV2> protoAdapter9 = NBAWidgetV2.ADAPTER;
                                                                                                                                                                                    if (info_with_style.unpackOrNull(protoAdapter9) != null) {
                                                                                                                                                                                        NBAWidgetV2Data nBAWidgetV2Data2 = (NBAWidgetV2Data) aVar.f67935h.transform(info_with_style.unpack(protoAdapter9));
                                                                                                                                                                                        if (nBAWidgetV2Data2 != null) {
                                                                                                                                                                                            gridNBAWidgetV2Section = new GridNBAWidgetV2Section(nBAWidgetV2Data2);
                                                                                                                                                                                            gridWidgetItem = gridNBAWidgetV2Section;
                                                                                                                                                                                        }
                                                                                                                                                                                    } else {
                                                                                                                                                                                        ProtoAdapter<AnimatedMediaCards> protoAdapter10 = AnimatedMediaCards.ADAPTER;
                                                                                                                                                                                        if (info_with_style.unpackOrNull(protoAdapter10) != null) {
                                                                                                                                                                                            gridWidgetItem = (GridWidgetItem) aVar.f67936i.transform(info_with_style.unpack(protoAdapter10));
                                                                                                                                                                                        }
                                                                                                                                                                                    }
                                                                                                                                                                                    gridWidgetItem = null;
                                                                                                                                                                                }
                                                                                                                                                                            }
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                if (gridWidgetItem != null) {
                                                                                                                                                    return gridWidgetItem;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
}
