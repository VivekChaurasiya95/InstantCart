package in.swiggy.android.tejas.feature.listing;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.Action;
import com.swiggy.gandalf.widgets.v2.ActionWidget;
import com.swiggy.gandalf.widgets.v2.ActionableInfoPanel;
import com.swiggy.gandalf.widgets.v2.AiSuggestions;
import com.swiggy.gandalf.widgets.v2.AnimatedCarouselCard;
import com.swiggy.gandalf.widgets.v2.BackgroundLayoutWidget;
import com.swiggy.gandalf.widgets.v2.BalanceSummaryWidget;
import com.swiggy.gandalf.widgets.v2.BenefitTrackerWidget;
import com.swiggy.gandalf.widgets.v2.BlPathwaysWidget;
import com.swiggy.gandalf.widgets.v2.BotSummary;
import com.swiggy.gandalf.widgets.v2.BottomBar;
import com.swiggy.gandalf.widgets.v2.Bytes;
import com.swiggy.gandalf.widgets.v2.CollectionMasthead;
import com.swiggy.gandalf.widgets.v2.Container;
import com.swiggy.gandalf.widgets.v2.ContainerWithElements;
import com.swiggy.gandalf.widgets.v2.EventTriggerCtaConfig;
import com.swiggy.gandalf.widgets.v2.FYIBanner;
import com.swiggy.gandalf.widgets.v2.FacetWidget;
import com.swiggy.gandalf.widgets.v2.FaqsWidget;
import com.swiggy.gandalf.widgets.v2.FlipTextCommunication;
import com.swiggy.gandalf.widgets.v2.FloatingActionWidget;
import com.swiggy.gandalf.widgets.v2.FloatingProgressButton;
import com.swiggy.gandalf.widgets.v2.FollowupNudges;
import com.swiggy.gandalf.widgets.v2.Gallery;
import com.swiggy.gandalf.widgets.v2.GenericWidgetWithBottomButton;
import com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestNudge;
import com.swiggy.gandalf.widgets.v2.GlobalAutoSuggestion;
import com.swiggy.gandalf.widgets.v2.GridElements;
import com.swiggy.gandalf.widgets.v2.GridWidget;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.HeaderWidget;
import com.swiggy.gandalf.widgets.v2.IMCrossSellDummyWidget;
import com.swiggy.gandalf.widgets.v2.IRCTCHeader;
import com.swiggy.gandalf.widgets.v2.InlineViewFilterSortWidget;
import com.swiggy.gandalf.widgets.v2.InstamartUnserviceableBanner;
import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import com.swiggy.gandalf.widgets.v2.Label;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.MapWidgetImmersiveAdsContainer;
import com.swiggy.gandalf.widgets.v2.MartMenuItem;
import com.swiggy.gandalf.widgets.v2.Masthead;
import com.swiggy.gandalf.widgets.v2.MastheadSearch;
import com.swiggy.gandalf.widgets.v2.MediaCard;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.MenuImages;
import com.swiggy.gandalf.widgets.v2.MxNFlipTextCardInfo;
import com.swiggy.gandalf.widgets.v2.Navigation;
import com.swiggy.gandalf.widgets.v2.OrderDetailsBillingWidget;
import com.swiggy.gandalf.widgets.v2.OrderInfoInstructionsWidget;
import com.swiggy.gandalf.widgets.v2.OrderInfoToolbarWidget;
import com.swiggy.gandalf.widgets.v2.PageHeader;
import com.swiggy.gandalf.widgets.v2.PageSectionNavigator;
import com.swiggy.gandalf.widgets.v2.PathwaysWidget;
import com.swiggy.gandalf.widgets.v2.PollingWidget;
import com.swiggy.gandalf.widgets.v2.PrimaryFacetWidget;
import com.swiggy.gandalf.widgets.v2.ProgressiveBannerInfoWidget;
import com.swiggy.gandalf.widgets.v2.ProgressiveBannerType;
import com.swiggy.gandalf.widgets.v2.RecentSearches;
import com.swiggy.gandalf.widgets.v2.Redirect;
import com.swiggy.gandalf.widgets.v2.ReminderNudgeWidget;
import com.swiggy.gandalf.widgets.v2.ReminderWidget;
import com.swiggy.gandalf.widgets.v2.RemoveFilter;
import com.swiggy.gandalf.widgets.v2.ReviewSummary;
import com.swiggy.gandalf.widgets.v2.SearchBar;
import com.swiggy.gandalf.widgets.v2.SearchBarSuggestions;
import com.swiggy.gandalf.widgets.v2.SearchFilterSortWidget;
import com.swiggy.gandalf.widgets.v2.SearchQueryList;
import com.swiggy.gandalf.widgets.v2.SearchSuggestionTooltip;
import com.swiggy.gandalf.widgets.v2.SearchTabHeader;
import com.swiggy.gandalf.widgets.v2.ShareButton;
import com.swiggy.gandalf.widgets.v2.SpellCorrection;
import com.swiggy.gandalf.widgets.v2.StaggeredGrid;
import com.swiggy.gandalf.widgets.v2.SuperPlanValidityWidget;
import com.swiggy.gandalf.widgets.v2.SuperPlanWidget;
import com.swiggy.gandalf.widgets.v2.SuperSavingsWidget;
import com.swiggy.gandalf.widgets.v2.SwiggyOnePotentialSavingsWidget;
import com.swiggy.gandalf.widgets.v2.Tabs;
import com.swiggy.gandalf.widgets.v2.TextBanner;
import com.swiggy.gandalf.widgets.v2.TextInfoWidget;
import com.swiggy.gandalf.widgets.v2.TicketListing;
import com.swiggy.im.v1.ActionCard;
import com.swiggy.im.v1.AddToCartCard;
import com.swiggy.im.v1.ClusterCard;
import com.swiggy.im.v1.ClusterCardContainer;
import com.swiggy.im.v1.CrossSellWidget;
import com.swiggy.im.v1.CustomizeGiftCardItemWidget;
import com.swiggy.im.v1.CustomizedItemCard;
import com.swiggy.im.v1.FeaturedProductsCard;
import com.swiggy.im.v1.FeedbackWidget;
import com.swiggy.im.v1.InfoCard;
import com.swiggy.im.v1.InlineBanner;
import com.swiggy.im.v1.InlineFilterCard;
import com.swiggy.im.v1.ItemCollectionWithBannerCard;
import com.swiggy.im.v1.ItemWidget;
import com.swiggy.im.v1.LoudCalloutCard;
import com.swiggy.im.v1.NavigationCard;
import com.swiggy.im.v1.NoItemWidget;
import com.swiggy.im.v1.OOSItemCollectionCard;
import com.swiggy.im.v1.OffersCard;
import com.swiggy.im.v1.OverviewCard;
import com.swiggy.im.v1.PrintPreviewCard;
import com.swiggy.im.v1.ReelWidget;
import com.swiggy.im.v1.RetryFeedbackWidget;
import com.swiggy.im.v1.StackedDiscoveryWidget;
import com.swiggy.im.v1.TabularCard;
import com.swiggy.im.v1.UserPassWidget;
import com.swiggy.presentation.food.v2.COCList;
import com.swiggy.presentation.food.v2.ComboCollection;
import com.swiggy.presentation.food.v2.CompactMenuHeader;
import com.swiggy.presentation.food.v2.DineoutRestaurant;
import com.swiggy.presentation.food.v2.DiscoverMilestoneWidget;
import com.swiggy.presentation.food.v2.Dish;
import com.swiggy.presentation.food.v2.DishGroup;
import com.swiggy.presentation.food.v2.DishGroupCollectionWithCTA;
import com.swiggy.presentation.food.v2.DynamicContent;
import com.swiggy.presentation.food.v2.DynamicContentList;
import com.swiggy.presentation.food.v2.EgregiousCartResponse;
import com.swiggy.presentation.food.v2.ExpansionCta;
import com.swiggy.presentation.food.v2.FreebieItem;
import com.swiggy.presentation.food.v2.ItemCategory;
import com.swiggy.presentation.food.v2.ItemCollectionWidget;
import com.swiggy.presentation.food.v2.MenuCarousel;
import com.swiggy.presentation.food.v2.MenuCrossSell;
import com.swiggy.presentation.food.v2.MenuReorder;
import com.swiggy.presentation.food.v2.MenuVegFilterAndBadgeV2;
import com.swiggy.presentation.food.v2.NestedItemCategory;
import com.swiggy.presentation.food.v2.OffersMenuProgressBarNudgeResponse;
import com.swiggy.presentation.food.v2.PopUpCrouton;
import com.swiggy.presentation.food.v2.Restaurant;
import com.swiggy.presentation.food.v2.RestaurantAddress;
import com.swiggy.presentation.food.v2.RestaurantCollection;
import com.swiggy.presentation.food.v2.RestaurantDishGroup;
import com.swiggy.presentation.food.v2.RestaurantLicenseInfo;
import com.swiggy.presentation.food.v2.RxDishGroupDynamicCollection;
import com.swiggy.presentation.food.v2.StackedWidget;
import com.swiggy.presentation.food.v2.ToolBarItem;
import com.swiggy.presentation.food.v2.ToolBarItemList;
import com.swiggy.rng.growth.offersfoodbusiness.v1.LoyaltyDiscoverPresentationInfo;
import in.swiggy.android.dagger.t2;
import in.swiggy.android.tejas.commons.feature.dineout.gallery.model.GalleryEntity;
import in.swiggy.android.tejas.commons.feature.dineout.menu.model.MenuImagesEntity;
import in.swiggy.android.tejas.commons.feature.dineout.pagesection.model.PageSectionNavigatorEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.AnimatedCarouselCardEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BalanceSummaryWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantBigTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantCollectionEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantSmallTileEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextBannerEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.TextInfoWidgetEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.bot.AIReviewSummaryEntity;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.transformers.bot.AIReviewSummaryTransformer;
import in.swiggy.android.tejas.commons.feature.events.grid.model.ContainerWithElementsV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarEntity;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderWidgetEntity;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabsEntity;
import in.swiggy.android.tejas.commons.listing.navigation.transformers.TabsEntityTransformer;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.ReminderWidgetV2Entity;
import in.swiggy.android.tejas.dinersone.feature.dineout.gallery.transformer.GalleryEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.menu.transformers.MenuImagesEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers.MediaCardEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.model.transformers.TextBannerEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.AnimatedCarouselCardTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.BalanceSummaryWidgetEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.TextInfoWidgetEntityTransformer;
import in.swiggy.android.tejas.feature.listing.grid.transformer.v2.e0;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.h1;
import in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity;
import in.swiggy.android.tejas.im.clustercard.transformers.ClusterCardContainerTransformer;
import in.swiggy.android.tejas.im.clustercard.transformers.ClusterCardTransformer;
import in.swiggy.android.tejas.im.configs.CustomizeItemCardEntity;
import in.swiggy.android.tejas.im.crossitems.data.CrossSellItemsEntity;
import in.swiggy.android.tejas.im.crossitems.transformers.CrossSellItemsTransformer;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuItemEntity;
import in.swiggy.android.tejas.im.featuredproducts.data.FeaturedProductsEntity;
import in.swiggy.android.tejas.im.feedback.data.IMFeedbackEntity;
import in.swiggy.android.tejas.im.feedback.transformers.IMFeedbackWidgetTransformer;
import in.swiggy.android.tejas.im.infoWidget.data.InfoWidgetEntity;
import in.swiggy.android.tejas.im.infoWidget.transformers.InfoWidgetTransformer;
import in.swiggy.android.tejas.im.inlinebanner.data.InlineBannerEntity;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.tejas.im.itemscard.transformers.ItemsClusterCardTransformer;
import in.swiggy.android.tejas.im.oos.data.OutOfStockEntity;
import in.swiggy.android.tejas.im.oos.transformers.OutOfStockTransformer;
import in.swiggy.android.tejas.im.pdp.data.ActionCardEntity;
import in.swiggy.android.tejas.im.pdp.data.ImOffersEntity;
import in.swiggy.android.tejas.im.pdp.data.InfoCardEntity;
import in.swiggy.android.tejas.im.pdp.data.LoudCalloutEntity;
import in.swiggy.android.tejas.im.pdp.data.TabularCardEntity;
import in.swiggy.android.tejas.im.pdp.transformer.ActionCardTransformer;
import in.swiggy.android.tejas.im.pdp.transformer.ImOfferTransformer;
import in.swiggy.android.tejas.im.pdp.transformer.InfoCardTransformer;
import in.swiggy.android.tejas.im.pdp.transformer.LoudCalloutTransformer;
import in.swiggy.android.tejas.im.pdp.transformer.TabularCardTransformer;
import in.swiggy.android.tejas.im.reels.ImReelWidgetEntity;
import in.swiggy.android.tejas.im.retryfeedback.data.RetryFeedbackWidgetEntity;
import in.swiggy.android.tejas.im.retryfeedback.transformers.RetryFeedbackWidgetTransformer;
import in.swiggy.android.tejas.im.shoppingList.ItemWidgetEntity;
import in.swiggy.android.tejas.im.shoppingList.transformer.ItemWidgetTransformer;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryWidgetEntity;
import in.swiggy.android.tejas.im.userpass.UserPassWidgetEntity;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c, a {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c actionCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c actionEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c actionWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c actionableInfoPanelTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c addToCartCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c aiReviewSummaryTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c aiSuggestionsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c animatedCarouselCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c backgroundLayoutWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c balanceSummaryWidgetEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c blPathwaysWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c botSummaryTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c bottomBarTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c clusterCardContainerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c clusterCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c cocCollectionEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c cocListEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c collectionMastHeadTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c collectionTransformer;

    @NotNull
    private final dagger.a containerEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c containerWithElementsV2EntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c crossSellItemsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c crossSellMetaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c customizeGiftCardWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c customizeItemCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c didYouMeanEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dineoutGalleryEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dineoutMenuImagesEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dineoutRestaurantBigTileEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dineoutRestaurantCollectionGridTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dineoutRestaurantEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dineoutRestaurantSmallTileEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.e dinersoneListingEntityFactory;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c discoverMilestonesTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dynamicFlipTextTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c egregiousCartEntity;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c eventTriggerCtaConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c expandableCtaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c facetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c faqWidgetTrasformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c featuredProductsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c flipTextCommTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c floatingProgressButtonTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c floatingWidgetV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c followUpNudgeEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c foodReelsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c fyiBannerListingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gridTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c imFeedbackWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c imPdpLoudOfferTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c imPdpOfferTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c imReelsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c imRetryFeedbackWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c infoCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c infoWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c inlineBannerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c inlineFilterWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c inlineViewFilterSortWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c instamartHeaderTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c iplFloatyWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c irctcHeaderWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.discovery.d itemCollectionWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c itemsCollectionCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c labelEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c martMenuItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mastHeadSearchEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mastheadTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaCardEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuCarousalTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuCombosHeaderEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuCrossSellEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuEntityV2Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuFilterTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuFreebieItemEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuHeaderTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuItemCategoryTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuNestedCategoryTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuReorderTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c navigationEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offersMenuProgressBarNudgeResponse;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c orderDetailsBillingWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c orderInfoInstructionsWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c orderInfoToolbarTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c outOfStockTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c pageHeaderTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c pageHeaderV2EntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c pageSectionNavigatorTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c pathwayTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c popUpCroutonTrasformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c preSearchQueryListEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c primaryFilterTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c printPreviewCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c progressiveBannerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c rdgEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c recentSearchesTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c redirectionEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c reelsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c reminderBannerEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c reminderWidgetV2EnitityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c removeFilterEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantAddressTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantCollectionEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantCollectionWithCtaEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantDishGroupCollectionEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantLicenseInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c rigEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c searchBarEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c searchBarHintEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c searchFilterSortTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c searchSuggestionEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c searchSuggestionNudgeEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c searchSuggestionsTooltipEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c shareButtonEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c shoppingListItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c splitCardErrorTransformer;

    @NotNull
    private final dagger.a splitCardNavigationTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c stackedDiscoveryTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c stackedWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c staggeredGridTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c stickyBottomButtonTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c superBenefitTrackerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c superPlanValidityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c superPlanWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c superSavingsWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c swiggyOneInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c swiggyOnePotentialSavingsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c tabsEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c tabularCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textBannerEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c textInfoWidgetEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ticketListingEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c toolbarItemEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c toolbarItemListEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c trackMediaEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c unserviceableBannerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c userPassWidgetTransformer;

    public i(p0 p0Var, in.swiggy.android.tejas.feature.dineout.restaurantcollection.i iVar, in.swiggy.android.tejas.feature.dineout.restaurantcollection.k kVar, in.swiggy.android.tejas.feature.dineout.restaurantcollection.l lVar, in.swiggy.android.tejas.feature.dineout.restaurantcollection.d dVar, in.swiggy.android.tejas.feature.dineout.restaurantcollection.r rVar, in.swiggy.android.tejas.feature.listing.collection.transformers.f fVar, in.swiggy.android.tejas.feature.listing.collection.transformers.g gVar, in.swiggy.android.tejas.feature.listing.rig.transformer.b bVar, in.swiggy.android.tejas.feature.listing.restaurantcollection.transformer.b bVar2, in.swiggy.android.tejas.feature.listing.navigation.transformers.b bVar3, TabsEntityTransformer tabsEntityTransformer, in.swiggy.android.tejas.feature.listing.cta.transformer.a aVar, in.swiggy.android.tejas.feature.listing.dish.transformer.j jVar, in.swiggy.android.tejas.feature.listing.label.transformer.d dVar2, in.swiggy.android.tejas.feature.listing.collection.transformers.d dVar3, e0 e0Var, in.swiggy.android.tejas.feature.dineout.restaurantcollection.h hVar, in.swiggy.android.tejas.feature.listing.recentsearch.transformer.b bVar4, in.swiggy.android.tejas.feature.menu.carousel.transformer.b bVar5, in.swiggy.android.tejas.commons.transformers.c cVar, in.swiggy.android.tejas.commons.transformers.c cVar2, in.swiggy.android.tejas.feature.menu.restaddress.transformer.a aVar2, in.swiggy.android.tejas.feature.menu.restlicense.transformer.a aVar3, in.swiggy.android.tejas.feature.listing.searchbar.transformer.a aVar4, in.swiggy.android.tejas.feature.listing.sharebutton.transformer.b bVar6, in.swiggy.android.tejas.feature.listing.removefilter.transformers.a aVar5, in.swiggy.android.tejas.feature.menu.reorder.transformer.a aVar6, in.swiggy.android.tejas.feature.menu.filter.transformer.a aVar7, in.swiggy.android.tejas.feature.menu.freebieItem.transformer.a aVar8, in.swiggy.android.tejas.feature.listing.facets.transformer.e eVar, in.swiggy.android.tejas.feature.listing.facets.transformer.h hVar2, in.swiggy.android.tejas.feature.listing.pageheader.transformer.a aVar9, in.swiggy.android.tejas.feature.listing.didyoumean.transformers.a aVar10, in.swiggy.android.tejas.feature.restaurant.transformer.b bVar7, in.swiggy.android.tejas.feature.listing.presearchquery.transformer.b bVar8, in.swiggy.android.tejas.feature.listing.aisuggestions.transformer.a aVar11, in.swiggy.android.tejas.feature.listing.redirect.transformer.a aVar12, in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer.b bVar9, in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer.a aVar13, in.swiggy.android.tejas.feature.listing.facets.transformer.g gVar2, in.swiggy.android.tejas.feature.restaurant.transformer.k kVar2, in.swiggy.android.tejas.feature.restaurant.transformer.j jVar2, in.swiggy.android.tejas.feature.restaurant.transformer.l lVar2, h1 h1Var, in.swiggy.android.tejas.feature.listing.faq.transformer.b bVar10, in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.c cVar3, in.swiggy.android.tejas.feature.listing.fliptext.transformer.a aVar14, in.swiggy.android.tejas.feature.home.grid.transformers.fliptext.a aVar15, in.swiggy.android.tejas.feature.listing.unserviceability.transformers.a aVar16, in.swiggy.android.tejas.feature.listing.instamart.transformers.d dVar4, in.swiggy.android.tejas.feature.listing.instamartheader.transformers.a aVar17, in.swiggy.android.tejas.feature.listing.collection.transformers.e eVar2, in.swiggy.android.tejas.feature.menu.crossSell.transformer.a aVar18, in.swiggy.android.tejas.feature.menu.cartreject.transformer.a aVar19, in.swiggy.android.tejas.feature.listing.searchbarhint.transformer.b bVar11, in.swiggy.android.tejas.feature.restaurant.transformer.c cVar4, in.swiggy.android.tejas.feature.listing.timernudge.transformer.b bVar12, in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.g gVar3, in.swiggy.android.tejas.feature.home.transformers.stackedwidgets.c cVar5, in.swiggy.android.tejas.feature.home.transformers.staggeredgrid.e eVar3, in.swiggy.android.tejas.feature.events.grid.transformers.c cVar6, in.swiggy.android.tejas.feature.listing.rdg.transformer.a aVar20, in.swiggy.android.tejas.feature.menuprogressbar.transformer.c cVar7, in.swiggy.android.tejas.feature.egregiouscart.transformer.d dVar5, in.swiggy.android.tejas.feature.listing.collection.transformers.k kVar3, in.swiggy.android.tejas.feature.listing.fyibanner.transformer.a aVar21, in.swiggy.android.tejas.feature.search.suggestions.transformers.g gVar4, in.swiggy.android.tejas.feature.search.suggestionnudge.transformers.a aVar22, in.swiggy.android.tejas.feature.search.suggestionstooltip.transformers.a aVar23, in.swiggy.android.tejas.feature.listing.habitforming.transformers.h hVar3, in.swiggy.android.tejas.feature.restaurant.transformer.a aVar24, in.swiggy.android.tejas.feature.menu.virtualcombos.tranformer.b bVar13, in.swiggy.android.tejas.feature.irctc.transformer.d dVar6, in.swiggy.android.tejas.feature.discovery.d dVar7, in.swiggy.android.tejas.feature.home.transformers.progressivebanner.c cVar8, TextBannerEntityTransformer textBannerEntityTransformer, dagger.a aVar25, CrossSellItemsTransformer crossSellItemsTransformer, in.swiggy.android.tejas.im.inlinebanner.trasnformers.a aVar26, in.swiggy.android.tejas.im.featuredproducts.f fVar2, in.swiggy.android.tejas.im.stackedDiscovery.c cVar9, in.swiggy.android.tejas.instamart.inlineFilters.a aVar27, dagger.a aVar28, in.swiggy.android.tejas.feature.instamart.pathways.transformer.e eVar4, in.swiggy.android.tejas.feature.listing.splitcard.transformer.b bVar14, IMFeedbackWidgetTransformer iMFeedbackWidgetTransformer, RetryFeedbackWidgetTransformer retryFeedbackWidgetTransformer, in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.b bVar15, in.swiggy.android.tejas.feature.restaurant.transformer.d dVar8, MediaCardEntityTransformer mediaCardEntityTransformer, TextInfoWidgetEntityTransformer textInfoWidgetEntityTransformer, MenuImagesEntityTransformer menuImagesEntityTransformer, OutOfStockTransformer outOfStockTransformer, ItemsClusterCardTransformer itemsClusterCardTransformer, ClusterCardContainerTransformer clusterCardContainerTransformer, ClusterCardTransformer clusterCardTransformer, InfoWidgetTransformer infoWidgetTransformer, GalleryEntityTransformer galleryEntityTransformer, in.swiggy.android.tejas.feature.trackv4.c cVar10, in.swiggy.android.tejas.dinersone.feature.dineout.pagesection.a aVar29, in.swiggy.android.tejas.commons.feature.reels.b bVar16, in.swiggy.android.tejas.feature.reels.food.a aVar30, in.swiggy.android.tejas.feature.menu.header.transformer.a aVar31, in.swiggy.android.tejas.feature.listing.trackImmersiveAds.d dVar9, in.swiggy.android.tejas.feature.events.ticketPurchase.transformers.i iVar2, in.swiggy.android.tejas.feature.events.ticketPurchase.transformers.f fVar3, ActionCardTransformer actionCardTransformer, TabularCardTransformer tabularCardTransformer, InfoCardTransformer infoCardTransformer, AnimatedCarouselCardTransformer animatedCarouselCardTransformer, in.swiggy.android.tejas.print.transformers.b bVar17, in.swiggy.android.tejas.print.transformers.a aVar32, in.swiggy.android.tejas.feature.bot.transformers.a aVar33, in.swiggy.android.tejas.feature.bot.transformers.b bVar18, in.swiggy.android.tejas.feature.scenefloatingwidget.transformer.d dVar10, AIReviewSummaryTransformer aIReviewSummaryTransformer, BalanceSummaryWidgetEntityTransformer balanceSummaryWidgetEntityTransformer, in.swiggy.android.tejas.commons.transformers.c cVar11, in.swiggy.android.tejas.feature.floatingprogressbutton.transformer.a aVar34, in.swiggy.android.tejas.feature.listing.sharebutton.transformer.a aVar35, in.swiggy.android.tejas.feature.home.transformers.pageconfig.eventtriggercta.a aVar36, in.swiggy.android.tejas.feature.listing.toolbaritem.transformer.a aVar37, in.swiggy.android.tejas.feature.listing.toolbaritem.transformer.b bVar19, ItemWidgetTransformer itemWidgetTransformer, t2 t2Var, ImOfferTransformer imOfferTransformer, LoudCalloutTransformer loudCalloutTransformer, in.swiggy.android.tejas.im.reels.b bVar20, in.swiggy.android.tejas.im.userpass.b bVar21, in.swiggy.android.tejas.feature.blpathways.a aVar38, in.swiggy.android.tejas.feature.listing.trackactions.transformers.b bVar22, in.swiggy.android.tejas.feature.listing.trackactions.transformers.e eVar5, in.swiggy.android.tejas.feature.listing.trackactions.transformers.d dVar11, in.swiggy.android.tejas.feature.listing.trackactions.transformers.c cVar12, in.swiggy.android.tejas.feature.listing.trackactions.transformers.a aVar39, in.swiggy.android.tejas.im.configs.b bVar23, in.swiggy.android.tejas.im.configs.a aVar40) {
        cVar.getClass();
        cVar2.getClass();
        aVar25.getClass();
        aVar28.getClass();
        cVar11.getClass();
        this.restaurantEntityTransformer = p0Var;
        this.cocListEntityTransformer = iVar;
        this.cocCollectionEntityTransformer = kVar;
        this.dineoutRestaurantEntityTransformer = lVar;
        this.dineoutRestaurantBigTileEntityTransformer = dVar;
        this.dineoutRestaurantSmallTileEntityTransformer = rVar;
        this.restaurantCollectionEntityTransformer = fVar;
        this.restaurantDishGroupCollectionEntityTransformer = gVar;
        this.rigEntityTransformer = bVar;
        this.restaurantCollectionWithCtaEntityTransformer = bVar2;
        this.navigationEntityTransformer = bVar3;
        this.tabsEntityTransformer = tabsEntityTransformer;
        this.actionEntityTransformer = aVar;
        this.menuEntityV2Transformer = jVar;
        this.labelEntityTransformer = dVar2;
        this.collectionTransformer = dVar3;
        this.gridTransformer = e0Var;
        this.dineoutRestaurantCollectionGridTransformer = hVar;
        this.recentSearchesTransformer = bVar4;
        this.menuCarousalTransformer = bVar5;
        this.menuItemCategoryTransformer = cVar;
        this.menuNestedCategoryTransformer = cVar2;
        this.restaurantAddressTransformer = aVar2;
        this.restaurantLicenseInfoTransformer = aVar3;
        this.searchBarEntityTransformer = aVar4;
        this.shareButtonEntityTransformer = bVar6;
        this.removeFilterEntityTransformer = aVar5;
        this.menuReorderTransformer = aVar6;
        this.menuFilterTransformer = aVar7;
        this.menuFreebieItemEntityTransformer = aVar8;
        this.facetTransformer = eVar;
        this.searchFilterSortTransformer = hVar2;
        this.pageHeaderTransformer = aVar9;
        this.didYouMeanEntityTransformer = aVar10;
        this.collectionMastHeadTransformer = bVar7;
        this.preSearchQueryListEntityTransformer = bVar8;
        this.aiSuggestionsTransformer = aVar11;
        this.redirectionEntityTransformer = aVar12;
        this.mastheadTransformer = bVar9;
        this.mastHeadSearchEntityTransformer = aVar13;
        this.inlineViewFilterSortWidgetTransformer = gVar2;
        this.superPlanWidgetTransformer = kVar2;
        this.superPlanValidityTransformer = jVar2;
        this.superSavingsWidgetTransformer = lVar2;
        this.swiggyOneInfoTransformer = h1Var;
        this.faqWidgetTrasformer = bVar10;
        this.bottomBarTransformer = cVar3;
        this.flipTextCommTransformer = aVar14;
        this.dynamicFlipTextTransformer = aVar15;
        this.unserviceableBannerTransformer = aVar16;
        this.martMenuItemTransformer = dVar4;
        this.instamartHeaderTransformer = aVar17;
        this.expandableCtaTransformer = eVar2;
        this.menuCrossSellEntityTransformer = aVar18;
        this.popUpCroutonTrasformer = aVar19;
        this.searchBarHintEntityTransformer = bVar11;
        this.swiggyOnePotentialSavingsTransformer = cVar4;
        this.reminderBannerEntityTransformer = bVar12;
        this.reminderWidgetV2EnitityTransformer = gVar3;
        this.stackedWidgetTransformer = cVar5;
        this.staggeredGridTransformer = eVar3;
        this.containerWithElementsV2EntityTransformer = cVar6;
        this.rdgEntityTransformer = aVar20;
        this.offersMenuProgressBarNudgeResponse = cVar7;
        this.egregiousCartEntity = dVar5;
        this.stickyBottomButtonTransformer = kVar3;
        this.fyiBannerListingTransformer = aVar21;
        this.searchSuggestionEntityTransformer = gVar4;
        this.searchSuggestionNudgeEntityTransformer = aVar22;
        this.searchSuggestionsTooltipEntityTransformer = aVar23;
        this.discoverMilestonesTransformer = hVar3;
        this.superBenefitTrackerTransformer = aVar24;
        this.menuCombosHeaderEntityTransformer = bVar13;
        this.irctcHeaderWidgetTransformer = dVar6;
        this.itemCollectionWidgetTransformer = dVar7;
        this.progressiveBannerTransformer = cVar8;
        this.textBannerEntityTransformer = textBannerEntityTransformer;
        this.containerEntityTransformer = aVar25;
        this.crossSellItemsTransformer = crossSellItemsTransformer;
        this.inlineBannerTransformer = aVar26;
        this.featuredProductsTransformer = fVar2;
        this.stackedDiscoveryTransformer = cVar9;
        this.inlineFilterWidgetTransformer = aVar27;
        this.splitCardNavigationTransformer = aVar28;
        this.pathwayTransformer = eVar4;
        this.splitCardErrorTransformer = bVar14;
        this.imFeedbackWidgetTransformer = iMFeedbackWidgetTransformer;
        this.imRetryFeedbackWidgetTransformer = retryFeedbackWidgetTransformer;
        this.backgroundLayoutWidgetTransformer = bVar15;
        this.primaryFilterTransformer = dVar8;
        this.mediaCardEntityTransformer = mediaCardEntityTransformer;
        this.textInfoWidgetEntityTransformer = textInfoWidgetEntityTransformer;
        this.dineoutMenuImagesEntityTransformer = menuImagesEntityTransformer;
        this.outOfStockTransformer = outOfStockTransformer;
        this.itemsCollectionCardTransformer = itemsClusterCardTransformer;
        this.clusterCardContainerTransformer = clusterCardContainerTransformer;
        this.clusterCardTransformer = clusterCardTransformer;
        this.infoWidgetTransformer = infoWidgetTransformer;
        this.dineoutGalleryEntityTransformer = galleryEntityTransformer;
        this.crossSellMetaTransformer = cVar10;
        this.pageSectionNavigatorTransformer = aVar29;
        this.reelsTransformer = bVar16;
        this.foodReelsTransformer = aVar30;
        this.menuHeaderTransformer = aVar31;
        this.trackMediaEntityTransformer = dVar9;
        this.ticketListingEntityTransformer = iVar2;
        this.pageHeaderV2EntityTransformer = fVar3;
        this.actionCardTransformer = actionCardTransformer;
        this.tabularCardTransformer = tabularCardTransformer;
        this.infoCardTransformer = infoCardTransformer;
        this.animatedCarouselCardTransformer = animatedCarouselCardTransformer;
        this.printPreviewCardTransformer = bVar17;
        this.addToCartCardTransformer = aVar32;
        this.botSummaryTransformer = aVar33;
        this.followUpNudgeEntityTransformer = bVar18;
        this.floatingWidgetV2Transformer = dVar10;
        this.aiReviewSummaryTransformer = aIReviewSummaryTransformer;
        this.balanceSummaryWidgetEntityTransformer = balanceSummaryWidgetEntityTransformer;
        this.headerWidgetTransformer = cVar11;
        this.floatingProgressButtonTransformer = aVar34;
        this.iplFloatyWidgetTransformer = aVar35;
        this.eventTriggerCtaConfigTransformer = aVar36;
        this.toolbarItemEntityTransformer = aVar37;
        this.toolbarItemListEntityTransformer = bVar19;
        this.shoppingListItemTransformer = itemWidgetTransformer;
        this.dinersoneListingEntityFactory = t2Var;
        this.imPdpOfferTransformer = imOfferTransformer;
        this.imPdpLoudOfferTransformer = loudCalloutTransformer;
        this.imReelsTransformer = bVar20;
        this.userPassWidgetTransformer = bVar21;
        this.blPathwaysWidgetTransformer = aVar38;
        this.actionableInfoPanelTransformer = bVar22;
        this.orderInfoToolbarTransformer = eVar5;
        this.orderInfoInstructionsWidgetTransformer = dVar11;
        this.orderDetailsBillingWidgetTransformer = cVar12;
        this.actionWidgetTransformer = aVar39;
        this.customizeItemCardTransformer = bVar23;
        this.customizeGiftCardWidgetTransformer = aVar40;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab A[RETURN] */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List transform(AnyMessage anyMessage) {
        in.swiggy.android.tejas.feature.listing.rdg.model.c cVar;
        DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntity;
        AnyMessage info_with_style;
        DynamicContentList dynamicContentList;
        List list;
        anyMessage.getClass();
        ProtoAdapter<GridWidget> protoAdapter = GridWidget.ADAPTER;
        GridWidget gridWidget = (GridWidget) anyMessage.unpackOrNull(protoAdapter);
        if (gridWidget != null) {
            GridElements grid_elements = gridWidget.getGrid_elements();
            if (grid_elements != null && (info_with_style = grid_elements.getInfo_with_style()) != null && (dynamicContentList = (DynamicContentList) info_with_style.unpackOrNull(DynamicContentList.ADAPTER)) != null) {
                String str = in.swiggy.android.tejas.feature.dineout.restaurantcollection.c.DINEOUT_SIMILAR_CUISINE_THEME;
                if (x.q(dynamicContentList.getTheme(), "DINEOUT_SIMILAR_CUISINE", true)) {
                    list = (List) this.gridTransformer.transform(gridWidget);
                    if (list != null) {
                        return list;
                    }
                } else {
                    Layout layout = gridWidget.getLayout();
                    if (x.q(layout != null ? layout.getDisplay_style() : null, DinersoneRestaurantType.MINIATURE.toString(), true)) {
                        list = (List) this.gridTransformer.transform(gridWidget);
                        if (list != null) {
                            return list;
                        }
                    } else {
                        List<DynamicContent> content_list = dynamicContentList.getContent_list();
                        if (!(content_list instanceof Collection) || !content_list.isEmpty()) {
                            Iterator<T> it = content_list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    DynamicContent dynamicContent = (DynamicContent) it.next();
                                    if (dynamicContent.getBanner() == null) {
                                        DineoutRestaurant entity = dynamicContent.getEntity();
                                        if (!Intrinsics.e(entity != null ? entity.getWidget_type() : null, DineoutRestaurant.WidgetType.WIDGET_TYPE_SMALL_TILE.INSTANCE)) {
                                            DineoutRestaurant entity2 = dynamicContent.getEntity();
                                            if (Intrinsics.e(entity2 != null ? entity2.getWidget_type() : null, DineoutRestaurant.WidgetType.WIDGET_TYPE_LUXE.INSTANCE)) {
                                            }
                                        }
                                    }
                                    list = (List) this.gridTransformer.transform(gridWidget);
                                    if (list != null) {
                                        return list;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntity2 = (DineoutRestaurantCollectionEntity) this.dineoutRestaurantCollectionGridTransformer.transform(gridWidget);
            if (dineoutRestaurantCollectionEntity2 != null) {
                return z.c(dineoutRestaurantCollectionEntity2);
            }
        }
        ProtoAdapter<COCList> protoAdapter2 = COCList.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter2) != null) {
            DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntity3 = (DineoutRestaurantCollectionEntity) this.cocListEntityTransformer.transform(anyMessage.unpack(protoAdapter2));
            if (dineoutRestaurantCollectionEntity3 != null) {
                return z.c(dineoutRestaurantCollectionEntity3);
            }
        } else {
            ProtoAdapter<COCList.Collection> protoAdapter3 = COCList.Collection.ADAPTER;
            if (anyMessage.unpackOrNull(protoAdapter3) != null) {
                DineoutRestaurantCollectionEntity dineoutRestaurantCollectionEntity4 = (DineoutRestaurantCollectionEntity) this.cocCollectionEntityTransformer.transform(anyMessage.unpack(protoAdapter3));
                if (dineoutRestaurantCollectionEntity4 != null) {
                    return z.c(dineoutRestaurantCollectionEntity4);
                }
            } else {
                ProtoAdapter<DineoutRestaurant> protoAdapter4 = DineoutRestaurant.ADAPTER;
                if (anyMessage.unpackOrNull(protoAdapter4) != null) {
                    DineoutRestaurant dineoutRestaurant = (DineoutRestaurant) anyMessage.unpack(protoAdapter4);
                    DineoutRestaurant.WidgetType widget_type = dineoutRestaurant.getWidget_type();
                    if (Intrinsics.e(widget_type, DineoutRestaurant.WidgetType.WIDGET_TYPE_LARGE_TILE.INSTANCE)) {
                        DineoutRestaurantBigTileEntity dineoutRestaurantBigTileEntity = (DineoutRestaurantBigTileEntity) this.dineoutRestaurantBigTileEntityTransformer.transform(dineoutRestaurant);
                        if (dineoutRestaurantBigTileEntity != null) {
                            return z.c(dineoutRestaurantBigTileEntity);
                        }
                    } else if (Intrinsics.e(widget_type, DineoutRestaurant.WidgetType.WIDGET_TYPE_SMALL_TILE.INSTANCE)) {
                        DineoutRestaurantSmallTileEntity dineoutRestaurantSmallTileEntity = (DineoutRestaurantSmallTileEntity) this.dineoutRestaurantSmallTileEntityTransformer.transform(dineoutRestaurant);
                        if (dineoutRestaurantSmallTileEntity != null) {
                            return z.c(dineoutRestaurantSmallTileEntity);
                        }
                    } else if (!Intrinsics.e(widget_type, DineoutRestaurant.WidgetType.WIDGET_TYPE_LUXE.INSTANCE) && (dineoutRestaurantCollectionEntity = (DineoutRestaurantCollectionEntity) this.dineoutRestaurantEntityTransformer.transform(dineoutRestaurant)) != null) {
                        return z.c(dineoutRestaurantCollectionEntity);
                    }
                } else {
                    ProtoAdapter<Restaurant> protoAdapter5 = Restaurant.ADAPTER;
                    if (anyMessage.unpackOrNull(protoAdapter5) != null) {
                        RestaurantEntity restaurantEntity = (RestaurantEntity) this.restaurantEntityTransformer.transform(anyMessage.unpack(protoAdapter5));
                        if (restaurantEntity != null) {
                            return z.c(restaurantEntity);
                        }
                    } else {
                        ProtoAdapter<RestaurantCollection> protoAdapter6 = RestaurantCollection.ADAPTER;
                        if (anyMessage.unpackOrNull(protoAdapter6) != null) {
                            return (List) this.restaurantCollectionEntityTransformer.transform(anyMessage.unpack(protoAdapter6));
                        }
                        ProtoAdapter<RxDishGroupDynamicCollection> protoAdapter7 = RxDishGroupDynamicCollection.ADAPTER;
                        if (anyMessage.unpackOrNull(protoAdapter7) != null) {
                            return (List) this.restaurantDishGroupCollectionEntityTransformer.transform(anyMessage.unpack(protoAdapter7));
                        }
                        ProtoAdapter<DishGroup> protoAdapter8 = DishGroup.ADAPTER;
                        if (anyMessage.unpackOrNull(protoAdapter8) != null) {
                            RIGEntity rIGEntity = (RIGEntity) this.rigEntityTransformer.transform(anyMessage.unpack(protoAdapter8));
                            if (rIGEntity != null) {
                                return z.c(rIGEntity);
                            }
                        } else {
                            ProtoAdapter<DishGroupCollectionWithCTA> protoAdapter9 = DishGroupCollectionWithCTA.ADAPTER;
                            if (anyMessage.unpackOrNull(protoAdapter9) != null) {
                                in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a aVar = (in.swiggy.android.tejas.feature.listing.restaurantcollection.model.a) this.restaurantCollectionWithCtaEntityTransformer.transform(anyMessage.unpack(protoAdapter9));
                                if (aVar != null) {
                                    return z.c(aVar);
                                }
                            } else {
                                ProtoAdapter<MenuCrossSell> protoAdapter10 = MenuCrossSell.ADAPTER;
                                if (anyMessage.unpackOrNull(protoAdapter10) != null) {
                                    in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar2 = (in.swiggy.android.tejas.feature.menu.crossSell.model.a) this.menuCrossSellEntityTransformer.transform(anyMessage.unpack(protoAdapter10));
                                    if (aVar2 != null) {
                                        return z.c(aVar2);
                                    }
                                } else {
                                    ProtoAdapter<Navigation> protoAdapter11 = Navigation.ADAPTER;
                                    if (anyMessage.unpackOrNull(protoAdapter11) != null) {
                                        in.swiggy.android.tejas.feature.listing.navigation.model.d dVar = (in.swiggy.android.tejas.feature.listing.navigation.model.d) this.navigationEntityTransformer.transform(anyMessage.unpack(protoAdapter11));
                                        if (dVar != null) {
                                            return z.c(dVar);
                                        }
                                    } else {
                                        ProtoAdapter<Action> protoAdapter12 = Action.ADAPTER;
                                        if (anyMessage.unpackOrNull(protoAdapter12) != null) {
                                            in.swiggy.android.tejas.feature.listing.cta.model.a aVar3 = (in.swiggy.android.tejas.feature.listing.cta.model.a) this.actionEntityTransformer.transform(anyMessage.unpack(protoAdapter12));
                                            if (aVar3 != null) {
                                                return z.c(aVar3);
                                            }
                                        } else {
                                            ProtoAdapter<Dish> protoAdapter13 = Dish.ADAPTER;
                                            if (anyMessage.unpackOrNull(protoAdapter13) != null) {
                                                MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) this.menuEntityV2Transformer.transform(anyMessage.unpack(protoAdapter13));
                                                if (menuItemV2Entity != null) {
                                                    return z.c(menuItemV2Entity);
                                                }
                                            } else {
                                                ProtoAdapter<com.swiggy.gandalf.widgets.v2.Collection> protoAdapter14 = com.swiggy.gandalf.widgets.v2.Collection.ADAPTER;
                                                if (anyMessage.unpackOrNull(protoAdapter14) != null) {
                                                    return (List) this.collectionTransformer.transform(anyMessage.unpack(protoAdapter14));
                                                }
                                                ProtoAdapter<Label> protoAdapter15 = Label.ADAPTER;
                                                if (anyMessage.unpackOrNull(protoAdapter15) != null) {
                                                    LabelEntity labelEntity = (LabelEntity) this.labelEntityTransformer.transform(anyMessage.unpack(protoAdapter15));
                                                    if (labelEntity != null) {
                                                        return z.c(labelEntity);
                                                    }
                                                } else if (anyMessage.unpackOrNull(protoAdapter) != null) {
                                                    List list2 = (List) this.gridTransformer.transform(anyMessage.unpack(protoAdapter));
                                                    if (list2 != null) {
                                                        return list2;
                                                    }
                                                } else {
                                                    ProtoAdapter<RecentSearches> protoAdapter16 = RecentSearches.ADAPTER;
                                                    if (anyMessage.unpackOrNull(protoAdapter16) != null) {
                                                        in.swiggy.android.tejas.feature.listing.recentsearch.model.c cVar2 = (in.swiggy.android.tejas.feature.listing.recentsearch.model.c) this.recentSearchesTransformer.transform(anyMessage.unpack(protoAdapter16));
                                                        if (cVar2 != null) {
                                                            return z.c(cVar2);
                                                        }
                                                    } else {
                                                        ProtoAdapter<MenuCarousel> protoAdapter17 = MenuCarousel.ADAPTER;
                                                        if (anyMessage.unpackOrNull(protoAdapter17) != null) {
                                                            return (List) this.menuCarousalTransformer.transform(anyMessage.unpack(protoAdapter17));
                                                        }
                                                        ProtoAdapter<ItemCategory> protoAdapter18 = ItemCategory.ADAPTER;
                                                        if (anyMessage.unpackOrNull(protoAdapter18) != null) {
                                                            return (List) this.menuItemCategoryTransformer.transform(anyMessage.unpack(protoAdapter18));
                                                        }
                                                        ProtoAdapter<NestedItemCategory> protoAdapter19 = NestedItemCategory.ADAPTER;
                                                        if (anyMessage.unpackOrNull(protoAdapter19) != null) {
                                                            return (List) this.menuNestedCategoryTransformer.transform(anyMessage.unpack(protoAdapter19));
                                                        }
                                                        ProtoAdapter<RestaurantAddress> protoAdapter20 = RestaurantAddress.ADAPTER;
                                                        if (anyMessage.unpackOrNull(protoAdapter20) != null) {
                                                            in.swiggy.android.tejas.feature.menu.restaddress.model.b bVar = (in.swiggy.android.tejas.feature.menu.restaddress.model.b) this.restaurantAddressTransformer.transform(anyMessage.unpack(protoAdapter20));
                                                            if (bVar != null) {
                                                                return z.c(bVar);
                                                            }
                                                        } else {
                                                            ProtoAdapter<RestaurantLicenseInfo> protoAdapter21 = RestaurantLicenseInfo.ADAPTER;
                                                            if (anyMessage.unpackOrNull(protoAdapter21) != null) {
                                                                in.swiggy.android.tejas.feature.menu.restlicense.model.b bVar2 = (in.swiggy.android.tejas.feature.menu.restlicense.model.b) this.restaurantLicenseInfoTransformer.transform(anyMessage.unpack(protoAdapter21));
                                                                if (bVar2 != null) {
                                                                    return z.c(bVar2);
                                                                }
                                                            } else {
                                                                ProtoAdapter<SearchBar> protoAdapter22 = SearchBar.ADAPTER;
                                                                if (anyMessage.unpackOrNull(protoAdapter22) != null) {
                                                                    SearchBarEntity searchBarEntity = (SearchBarEntity) this.searchBarEntityTransformer.transform(anyMessage.unpack(protoAdapter22));
                                                                    if (searchBarEntity != null) {
                                                                        return z.c(searchBarEntity);
                                                                    }
                                                                } else {
                                                                    ProtoAdapter<ShareButton> protoAdapter23 = ShareButton.ADAPTER;
                                                                    if (anyMessage.unpackOrNull(protoAdapter23) != null) {
                                                                        in.swiggy.android.tejas.feature.listing.sharebutton.model.a aVar4 = (in.swiggy.android.tejas.feature.listing.sharebutton.model.a) this.shareButtonEntityTransformer.transform(anyMessage.unpack(protoAdapter23));
                                                                        if (aVar4 != null) {
                                                                            return z.c(aVar4);
                                                                        }
                                                                    } else {
                                                                        ProtoAdapter<IplFloatyWidget> protoAdapter24 = IplFloatyWidget.ADAPTER;
                                                                        if (anyMessage.unpackOrNull(protoAdapter24) != null) {
                                                                            in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.b bVar3 = (in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.b) this.iplFloatyWidgetTransformer.transform(anyMessage.unpack(protoAdapter24));
                                                                            if (bVar3 != null) {
                                                                                return z.c(bVar3);
                                                                            }
                                                                        } else {
                                                                            ProtoAdapter<EventTriggerCtaConfig> protoAdapter25 = EventTriggerCtaConfig.ADAPTER;
                                                                            if (anyMessage.unpackOrNull(protoAdapter25) != null) {
                                                                                in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.a aVar5 = (in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.a) this.eventTriggerCtaConfigTransformer.transform(anyMessage.unpack(protoAdapter25));
                                                                                if (aVar5 != null) {
                                                                                    return z.c(aVar5);
                                                                                }
                                                                            } else {
                                                                                ProtoAdapter<RemoveFilter> protoAdapter26 = RemoveFilter.ADAPTER;
                                                                                if (anyMessage.unpackOrNull(protoAdapter26) != null) {
                                                                                    in.swiggy.android.tejas.feature.listing.removefilter.model.i iVar = (in.swiggy.android.tejas.feature.listing.removefilter.model.i) this.removeFilterEntityTransformer.transform(anyMessage.unpack(protoAdapter26));
                                                                                    if (iVar != null) {
                                                                                        return z.c(iVar);
                                                                                    }
                                                                                } else {
                                                                                    ProtoAdapter<SearchBarSuggestions> protoAdapter27 = SearchBarSuggestions.ADAPTER;
                                                                                    if (anyMessage.unpackOrNull(protoAdapter27) != null) {
                                                                                        in.swiggy.android.tejas.feature.listing.searchbarhint.model.c cVar3 = (in.swiggy.android.tejas.feature.listing.searchbarhint.model.c) this.searchBarHintEntityTransformer.transform(anyMessage.unpack(protoAdapter27));
                                                                                        if (cVar3 != null) {
                                                                                            return z.c(cVar3);
                                                                                        }
                                                                                    } else {
                                                                                        ProtoAdapter<MenuReorder> protoAdapter28 = MenuReorder.ADAPTER;
                                                                                        if (anyMessage.unpackOrNull(protoAdapter28) != null) {
                                                                                            return (List) this.menuReorderTransformer.transform(anyMessage.unpack(protoAdapter28));
                                                                                        }
                                                                                        ProtoAdapter<MenuVegFilterAndBadgeV2> protoAdapter29 = MenuVegFilterAndBadgeV2.ADAPTER;
                                                                                        if (anyMessage.unpackOrNull(protoAdapter29) != null) {
                                                                                            in.swiggy.android.tejas.feature.menu.filter.model.b bVar4 = (in.swiggy.android.tejas.feature.menu.filter.model.b) this.menuFilterTransformer.transform(anyMessage.unpack(protoAdapter29));
                                                                                            if (bVar4 != null) {
                                                                                                return z.c(bVar4);
                                                                                            }
                                                                                        } else {
                                                                                            ProtoAdapter<FreebieItem> protoAdapter30 = FreebieItem.ADAPTER;
                                                                                            if (anyMessage.unpackOrNull(protoAdapter30) != null) {
                                                                                                in.swiggy.android.tejas.feature.menu.freebieItem.model.b bVar5 = (in.swiggy.android.tejas.feature.menu.freebieItem.model.b) this.menuFreebieItemEntityTransformer.transform(anyMessage.unpack(protoAdapter30));
                                                                                                if (bVar5 != null) {
                                                                                                    return z.c(bVar5);
                                                                                                }
                                                                                            } else {
                                                                                                ProtoAdapter<FacetWidget> protoAdapter31 = FacetWidget.ADAPTER;
                                                                                                if (anyMessage.unpackOrNull(protoAdapter31) != null) {
                                                                                                    in.swiggy.android.tejas.feature.listing.facets.model.b bVar6 = (in.swiggy.android.tejas.feature.listing.facets.model.b) this.facetTransformer.transform(anyMessage.unpack(protoAdapter31));
                                                                                                    if (bVar6 != null) {
                                                                                                        return z.c(bVar6);
                                                                                                    }
                                                                                                } else {
                                                                                                    ProtoAdapter<SearchFilterSortWidget> protoAdapter32 = SearchFilterSortWidget.ADAPTER;
                                                                                                    if (anyMessage.unpackOrNull(protoAdapter32) != null) {
                                                                                                        in.swiggy.android.tejas.feature.listing.facets.model.b bVar7 = (in.swiggy.android.tejas.feature.listing.facets.model.b) this.searchFilterSortTransformer.transform(anyMessage.unpack(protoAdapter32));
                                                                                                        if (bVar7 != null) {
                                                                                                            return z.c(bVar7);
                                                                                                        }
                                                                                                    } else {
                                                                                                        ProtoAdapter<Header> protoAdapter33 = Header.ADAPTER;
                                                                                                        if (anyMessage.unpackOrNull(protoAdapter33) != null) {
                                                                                                            in.swiggy.android.tejas.feature.listing.pageheader.model.a aVar6 = (in.swiggy.android.tejas.feature.listing.pageheader.model.a) this.pageHeaderTransformer.transform(anyMessage.unpack(protoAdapter33));
                                                                                                            if (aVar6 != null) {
                                                                                                                return z.c(aVar6);
                                                                                                            }
                                                                                                        } else {
                                                                                                            ProtoAdapter<MapWidgetImmersiveAdsContainer> protoAdapter34 = MapWidgetImmersiveAdsContainer.ADAPTER;
                                                                                                            if (anyMessage.unpackOrNull(protoAdapter34) != null) {
                                                                                                                MediaInfoLayoutCard media_card = ((MapWidgetImmersiveAdsContainer) anyMessage.unpack(protoAdapter34)).getMedia_card();
                                                                                                                if (media_card != null && (cVar = (in.swiggy.android.tejas.feature.listing.rdg.model.c) this.trackMediaEntityTransformer.transform(media_card)) != null) {
                                                                                                                    return z.c(cVar);
                                                                                                                }
                                                                                                            } else {
                                                                                                                ProtoAdapter<MediaInfoLayoutCard> protoAdapter35 = MediaInfoLayoutCard.ADAPTER;
                                                                                                                if (anyMessage.unpackOrNull(protoAdapter35) != null) {
                                                                                                                    in.swiggy.android.tejas.feature.listing.rdg.model.c cVar4 = (in.swiggy.android.tejas.feature.listing.rdg.model.c) this.trackMediaEntityTransformer.transform(anyMessage.unpack(protoAdapter35));
                                                                                                                    if (cVar4 != null) {
                                                                                                                        return z.c(cVar4);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    ProtoAdapter<SpellCorrection> protoAdapter36 = SpellCorrection.ADAPTER;
                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter36) != null) {
                                                                                                                        in.swiggy.android.tejas.feature.listing.didyoumean.model.a aVar7 = (in.swiggy.android.tejas.feature.listing.didyoumean.model.a) this.didYouMeanEntityTransformer.transform(anyMessage.unpack(protoAdapter36));
                                                                                                                        if (aVar7 != null) {
                                                                                                                            return z.c(aVar7);
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        ProtoAdapter<CollectionMasthead> protoAdapter37 = CollectionMasthead.ADAPTER;
                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter37) != null) {
                                                                                                                            in.swiggy.android.tejas.feature.restaurant.model.b bVar8 = (in.swiggy.android.tejas.feature.restaurant.model.b) this.collectionMastHeadTransformer.transform(anyMessage.unpack(protoAdapter37));
                                                                                                                            if (bVar8 != null) {
                                                                                                                                return z.c(bVar8);
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            ProtoAdapter<SearchQueryList> protoAdapter38 = SearchQueryList.ADAPTER;
                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter38) != null) {
                                                                                                                                in.swiggy.android.tejas.feature.listing.presearchquery.model.b bVar9 = (in.swiggy.android.tejas.feature.listing.presearchquery.model.b) this.preSearchQueryListEntityTransformer.transform(anyMessage.unpack(protoAdapter38));
                                                                                                                                if (bVar9 != null) {
                                                                                                                                    return z.c(bVar9);
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                ProtoAdapter<AiSuggestions> protoAdapter39 = AiSuggestions.ADAPTER;
                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter39) != null) {
                                                                                                                                    in.swiggy.android.tejas.feature.listing.aisuggestions.model.c cVar5 = (in.swiggy.android.tejas.feature.listing.aisuggestions.model.c) this.aiSuggestionsTransformer.transform(anyMessage.unpack(protoAdapter39));
                                                                                                                                    if (cVar5 != null) {
                                                                                                                                        return z.c(cVar5);
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    ProtoAdapter<Redirect> protoAdapter40 = Redirect.ADAPTER;
                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter40) != null) {
                                                                                                                                        in.swiggy.android.tejas.feature.listing.redirect.model.a aVar8 = (in.swiggy.android.tejas.feature.listing.redirect.model.a) this.redirectionEntityTransformer.transform(anyMessage.unpack(protoAdapter40));
                                                                                                                                        if (aVar8 != null) {
                                                                                                                                            return z.c(aVar8);
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        ProtoAdapter<InlineViewFilterSortWidget> protoAdapter41 = InlineViewFilterSortWidget.ADAPTER;
                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter41) != null) {
                                                                                                                                            in.swiggy.android.tejas.feature.listing.facets.model.b bVar10 = (in.swiggy.android.tejas.feature.listing.facets.model.b) this.inlineViewFilterSortWidgetTransformer.transform(anyMessage.unpack(protoAdapter41));
                                                                                                                                            if (bVar10 != null) {
                                                                                                                                                return z.c(bVar10);
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            ProtoAdapter<PrimaryFacetWidget> protoAdapter42 = PrimaryFacetWidget.ADAPTER;
                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter42) != null) {
                                                                                                                                                in.swiggy.android.tejas.feature.home.model.primaryfilter.d dVar2 = (in.swiggy.android.tejas.feature.home.model.primaryfilter.d) this.primaryFilterTransformer.transform(anyMessage.unpack(protoAdapter42));
                                                                                                                                                if (dVar2 != null) {
                                                                                                                                                    return z.c(dVar2);
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                ProtoAdapter<Masthead> protoAdapter43 = Masthead.ADAPTER;
                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter43) != null) {
                                                                                                                                                    in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a aVar9 = (in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a) this.mastheadTransformer.transform(anyMessage.unpack(protoAdapter43));
                                                                                                                                                    if (aVar9 != null) {
                                                                                                                                                        return z.c(aVar9);
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    ProtoAdapter<MastheadSearch> protoAdapter44 = MastheadSearch.ADAPTER;
                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter44) != null) {
                                                                                                                                                        in.swiggy.android.tejas.feature.listing.mastheadsearch.model.b bVar11 = (in.swiggy.android.tejas.feature.listing.mastheadsearch.model.b) this.mastHeadSearchEntityTransformer.transform(anyMessage.unpack(protoAdapter44));
                                                                                                                                                        if (bVar11 != null) {
                                                                                                                                                            return z.c(bVar11);
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        ProtoAdapter<SuperPlanWidget> protoAdapter45 = SuperPlanWidget.ADAPTER;
                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter45) != null) {
                                                                                                                                                            in.swiggy.android.tejas.feature.restaurant.model.p pVar = (in.swiggy.android.tejas.feature.restaurant.model.p) this.superPlanWidgetTransformer.transform(anyMessage.unpack(protoAdapter45));
                                                                                                                                                            if (pVar != null) {
                                                                                                                                                                return z.c(pVar);
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            ProtoAdapter<SuperPlanValidityWidget> protoAdapter46 = SuperPlanValidityWidget.ADAPTER;
                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter46) != null) {
                                                                                                                                                                in.swiggy.android.tejas.feature.restaurant.model.m mVar = (in.swiggy.android.tejas.feature.restaurant.model.m) this.superPlanValidityTransformer.transform(anyMessage.unpack(protoAdapter46));
                                                                                                                                                                if (mVar != null) {
                                                                                                                                                                    return z.c(mVar);
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                ProtoAdapter<SuperSavingsWidget> protoAdapter47 = SuperSavingsWidget.ADAPTER;
                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter47) != null) {
                                                                                                                                                                    in.swiggy.android.tejas.feature.restaurant.model.q qVar = (in.swiggy.android.tejas.feature.restaurant.model.q) this.superSavingsWidgetTransformer.transform(anyMessage.unpack(protoAdapter47));
                                                                                                                                                                    if (qVar != null) {
                                                                                                                                                                        return z.c(qVar);
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    ProtoAdapter<LoyaltyDiscoverPresentationInfo> protoAdapter48 = LoyaltyDiscoverPresentationInfo.ADAPTER;
                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter48) != null) {
                                                                                                                                                                        in.swiggy.android.tejas.feature.menu.swiggyone.a aVar10 = (in.swiggy.android.tejas.feature.menu.swiggyone.a) this.swiggyOneInfoTransformer.transform(anyMessage.unpack(protoAdapter48));
                                                                                                                                                                        if (aVar10 != null) {
                                                                                                                                                                            return z.c(aVar10);
                                                                                                                                                                        }
                                                                                                                                                                    } else {
                                                                                                                                                                        ProtoAdapter<FaqsWidget> protoAdapter49 = FaqsWidget.ADAPTER;
                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter49) != null) {
                                                                                                                                                                            in.swiggy.android.tejas.feature.listing.faq.model.a aVar11 = (in.swiggy.android.tejas.feature.listing.faq.model.a) this.faqWidgetTrasformer.transform(anyMessage.unpack(protoAdapter49));
                                                                                                                                                                            if (aVar11 != null) {
                                                                                                                                                                                return z.c(aVar11);
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                            ProtoAdapter<BottomBar> protoAdapter50 = BottomBar.ADAPTER;
                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter50) != null) {
                                                                                                                                                                                return (List) this.bottomBarTransformer.transform(anyMessage.unpack(protoAdapter50));
                                                                                                                                                                            }
                                                                                                                                                                            ProtoAdapter<PrintPreviewCard> protoAdapter51 = PrintPreviewCard.ADAPTER;
                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter51) != null) {
                                                                                                                                                                                in.swiggy.android.tejas.print.data.v vVar = (in.swiggy.android.tejas.print.data.v) this.printPreviewCardTransformer.transform(anyMessage.unpack(protoAdapter51));
                                                                                                                                                                                if (vVar != null) {
                                                                                                                                                                                    return z.c(vVar);
                                                                                                                                                                                }
                                                                                                                                                                            } else {
                                                                                                                                                                                ProtoAdapter<AddToCartCard> protoAdapter52 = AddToCartCard.ADAPTER;
                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter52) != null) {
                                                                                                                                                                                    in.swiggy.android.tejas.print.data.b bVar12 = (in.swiggy.android.tejas.print.data.b) this.addToCartCardTransformer.transform(anyMessage.unpack(protoAdapter52));
                                                                                                                                                                                    if (bVar12 != null) {
                                                                                                                                                                                        return z.c(bVar12);
                                                                                                                                                                                    }
                                                                                                                                                                                } else {
                                                                                                                                                                                    ProtoAdapter<FlipTextCommunication> protoAdapter53 = FlipTextCommunication.ADAPTER;
                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter53) != null) {
                                                                                                                                                                                        in.swiggy.android.tejas.feature.listing.fliptext.model.a aVar12 = (in.swiggy.android.tejas.feature.listing.fliptext.model.a) this.flipTextCommTransformer.transform(anyMessage.unpack(protoAdapter53));
                                                                                                                                                                                        if (aVar12 != null) {
                                                                                                                                                                                            return z.c(aVar12);
                                                                                                                                                                                        }
                                                                                                                                                                                    } else {
                                                                                                                                                                                        ProtoAdapter<InstamartUnserviceableBanner> protoAdapter54 = InstamartUnserviceableBanner.ADAPTER;
                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter54) != null) {
                                                                                                                                                                                            in.swiggy.android.tejas.feature.listing.unserviceability.model.b bVar13 = (in.swiggy.android.tejas.feature.listing.unserviceability.model.b) this.unserviceableBannerTransformer.transform(anyMessage.unpack(protoAdapter54));
                                                                                                                                                                                            if (bVar13 != null) {
                                                                                                                                                                                                return z.c(bVar13);
                                                                                                                                                                                            }
                                                                                                                                                                                        } else {
                                                                                                                                                                                            ProtoAdapter<MartMenuItem> protoAdapter55 = MartMenuItem.ADAPTER;
                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter55) != null) {
                                                                                                                                                                                                MartMenuItemEntity martMenuItemEntity = (MartMenuItemEntity) this.martMenuItemTransformer.transform(anyMessage.unpack(protoAdapter55));
                                                                                                                                                                                                if (martMenuItemEntity != null) {
                                                                                                                                                                                                    return z.c(martMenuItemEntity);
                                                                                                                                                                                                }
                                                                                                                                                                                            } else {
                                                                                                                                                                                                ProtoAdapter<SearchTabHeader> protoAdapter56 = SearchTabHeader.ADAPTER;
                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter56) != null) {
                                                                                                                                                                                                    in.swiggy.android.tejas.feature.listing.instamartheader.model.b bVar14 = (in.swiggy.android.tejas.feature.listing.instamartheader.model.b) this.instamartHeaderTransformer.transform(anyMessage.unpack(protoAdapter56));
                                                                                                                                                                                                    if (bVar14 != null) {
                                                                                                                                                                                                        return z.c(bVar14);
                                                                                                                                                                                                    }
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    ProtoAdapter<ExpansionCta> protoAdapter57 = ExpansionCta.ADAPTER;
                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter57) != null) {
                                                                                                                                                                                                        in.swiggy.android.tejas.feature.listing.collection.model.d dVar3 = (in.swiggy.android.tejas.feature.listing.collection.model.d) this.expandableCtaTransformer.transform(anyMessage.unpack(protoAdapter57));
                                                                                                                                                                                                        if (dVar3 != null) {
                                                                                                                                                                                                            return z.c(dVar3);
                                                                                                                                                                                                        }
                                                                                                                                                                                                    } else {
                                                                                                                                                                                                        ProtoAdapter<GlobalAutoSuggestion> protoAdapter58 = GlobalAutoSuggestion.ADAPTER;
                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter58) != null) {
                                                                                                                                                                                                            in.swiggy.android.tejas.feature.search.suggestions.model.f fVar = (in.swiggy.android.tejas.feature.search.suggestions.model.f) this.searchSuggestionEntityTransformer.transform(anyMessage.unpack(protoAdapter58));
                                                                                                                                                                                                            if (fVar != null) {
                                                                                                                                                                                                                return z.c(fVar);
                                                                                                                                                                                                            }
                                                                                                                                                                                                        } else {
                                                                                                                                                                                                            ProtoAdapter<GlobalAutoSuggestNudge> protoAdapter59 = GlobalAutoSuggestNudge.ADAPTER;
                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter59) != null) {
                                                                                                                                                                                                                in.swiggy.android.tejas.feature.search.suggestionnudge.model.b bVar15 = (in.swiggy.android.tejas.feature.search.suggestionnudge.model.b) this.searchSuggestionNudgeEntityTransformer.transform(anyMessage.unpack(protoAdapter59));
                                                                                                                                                                                                                if (bVar15 != null) {
                                                                                                                                                                                                                    return z.c(bVar15);
                                                                                                                                                                                                                }
                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                ProtoAdapter<SearchSuggestionTooltip> protoAdapter60 = SearchSuggestionTooltip.ADAPTER;
                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter60) != null) {
                                                                                                                                                                                                                    in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b bVar16 = (in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b) this.searchSuggestionsTooltipEntityTransformer.transform(anyMessage.unpack(protoAdapter60));
                                                                                                                                                                                                                    if (bVar16 != null) {
                                                                                                                                                                                                                        return z.c(bVar16);
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                    ProtoAdapter<PopUpCrouton> protoAdapter61 = PopUpCrouton.ADAPTER;
                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter61) != null) {
                                                                                                                                                                                                                        in.swiggy.android.tejas.feature.menu.cartreject.model.b bVar17 = (in.swiggy.android.tejas.feature.menu.cartreject.model.b) this.popUpCroutonTrasformer.transform(anyMessage.unpack(protoAdapter61));
                                                                                                                                                                                                                        if (bVar17 != null) {
                                                                                                                                                                                                                            return z.c(bVar17);
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                        ProtoAdapter<SwiggyOnePotentialSavingsWidget> protoAdapter62 = SwiggyOnePotentialSavingsWidget.ADAPTER;
                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter62) != null) {
                                                                                                                                                                                                                            in.swiggy.android.tejas.feature.restaurant.model.u uVar = (in.swiggy.android.tejas.feature.restaurant.model.u) this.swiggyOnePotentialSavingsTransformer.transform(anyMessage.unpack(protoAdapter62));
                                                                                                                                                                                                                            if (uVar != null) {
                                                                                                                                                                                                                                return z.c(uVar);
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                            ProtoAdapter<ReminderWidget> protoAdapter63 = ReminderWidget.ADAPTER;
                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter63) != null) {
                                                                                                                                                                                                                                in.swiggy.android.tejas.feature.listing.timernudge.model.b bVar18 = (in.swiggy.android.tejas.feature.listing.timernudge.model.b) this.reminderBannerEntityTransformer.transform((ReminderWidget) anyMessage.unpack(protoAdapter63));
                                                                                                                                                                                                                                if (bVar18 != null) {
                                                                                                                                                                                                                                    return z.c(bVar18);
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                ProtoAdapter<ReminderNudgeWidget> protoAdapter64 = ReminderNudgeWidget.ADAPTER;
                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter64) != null) {
                                                                                                                                                                                                                                    ReminderWidgetV2Entity reminderWidgetV2Entity = (ReminderWidgetV2Entity) this.reminderWidgetV2EnitityTransformer.transform((ReminderNudgeWidget) anyMessage.unpack(protoAdapter64));
                                                                                                                                                                                                                                    if (reminderWidgetV2Entity != null) {
                                                                                                                                                                                                                                        return z.c(reminderWidgetV2Entity);
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                    ProtoAdapter<StackedWidget> protoAdapter65 = StackedWidget.ADAPTER;
                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter65) != null) {
                                                                                                                                                                                                                                        in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar = (in.swiggy.android.tejas.feature.home.model.stackedwidget.e) this.stackedWidgetTransformer.transform(anyMessage.unpack(protoAdapter65));
                                                                                                                                                                                                                                        if (eVar != null) {
                                                                                                                                                                                                                                            return z.c(eVar);
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                        ProtoAdapter<StackedWidget.InfoWithStyle> protoAdapter66 = StackedWidget.InfoWithStyle.ADAPTER;
                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter66) != null) {
                                                                                                                                                                                                                                            in.swiggy.android.tejas.feature.home.model.stackedwidget.e eVar2 = (in.swiggy.android.tejas.feature.home.model.stackedwidget.e) this.stackedWidgetTransformer.transform(new StackedWidget(null, null, null, null, null, z.c(anyMessage.unpack(protoAdapter66)), null, null, null, null, null, null, null, null, false, null, null, null, 262111, null));
                                                                                                                                                                                                                                            if (eVar2 != null) {
                                                                                                                                                                                                                                                return z.c(eVar2);
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                            ProtoAdapter<StaggeredGrid> protoAdapter67 = StaggeredGrid.ADAPTER;
                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter67) != null) {
                                                                                                                                                                                                                                                in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar4 = (in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) this.staggeredGridTransformer.transform(anyMessage.unpack(protoAdapter67));
                                                                                                                                                                                                                                                if (dVar4 != null) {
                                                                                                                                                                                                                                                    return z.c(dVar4);
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                ProtoAdapter<ContainerWithElements> protoAdapter68 = ContainerWithElements.ADAPTER;
                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter68) != null) {
                                                                                                                                                                                                                                                    ContainerWithElementsV2Entity containerWithElementsV2Entity = (ContainerWithElementsV2Entity) this.containerWithElementsV2EntityTransformer.transform(anyMessage.unpack(protoAdapter68));
                                                                                                                                                                                                                                                    if (containerWithElementsV2Entity != null) {
                                                                                                                                                                                                                                                        return z.c(containerWithElementsV2Entity);
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                    ProtoAdapter<RestaurantDishGroup> protoAdapter69 = RestaurantDishGroup.ADAPTER;
                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter69) != null) {
                                                                                                                                                                                                                                                        in.swiggy.android.tejas.feature.listing.rdg.model.a aVar13 = (in.swiggy.android.tejas.feature.listing.rdg.model.a) this.rdgEntityTransformer.transform(anyMessage.unpack(protoAdapter69));
                                                                                                                                                                                                                                                        if (aVar13 != null) {
                                                                                                                                                                                                                                                            return z.c(aVar13);
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                        ProtoAdapter<OffersMenuProgressBarNudgeResponse> protoAdapter70 = OffersMenuProgressBarNudgeResponse.ADAPTER;
                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter70) != null) {
                                                                                                                                                                                                                                                            in.swiggy.android.tejas.feature.menuprogressbar.model.a aVar14 = (in.swiggy.android.tejas.feature.menuprogressbar.model.a) this.offersMenuProgressBarNudgeResponse.transform(anyMessage.unpack(protoAdapter70));
                                                                                                                                                                                                                                                            if (aVar14 != null) {
                                                                                                                                                                                                                                                                return z.c(aVar14);
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                            ProtoAdapter<EgregiousCartResponse> protoAdapter71 = EgregiousCartResponse.ADAPTER;
                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter71) != null) {
                                                                                                                                                                                                                                                                in.swiggy.android.tejas.feature.egregiouscart.model.b bVar19 = (in.swiggy.android.tejas.feature.egregiouscart.model.b) this.egregiousCartEntity.transform(anyMessage.unpack(protoAdapter71));
                                                                                                                                                                                                                                                                if (bVar19 != null) {
                                                                                                                                                                                                                                                                    return z.c(bVar19);
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                ProtoAdapter<GenericWidgetWithBottomButton> protoAdapter72 = GenericWidgetWithBottomButton.ADAPTER;
                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter72) != null) {
                                                                                                                                                                                                                                                                    in.swiggy.android.tejas.feature.listing.collection.model.h hVar = (in.swiggy.android.tejas.feature.listing.collection.model.h) this.stickyBottomButtonTransformer.transform(anyMessage.unpack(protoAdapter72));
                                                                                                                                                                                                                                                                    if (hVar != null) {
                                                                                                                                                                                                                                                                        return z.c(hVar);
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                    ProtoAdapter<FYIBanner> protoAdapter73 = FYIBanner.ADAPTER;
                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter73) != null) {
                                                                                                                                                                                                                                                                        in.swiggy.android.tejas.feature.fyibanner.model.b bVar20 = (in.swiggy.android.tejas.feature.fyibanner.model.b) this.fyiBannerListingTransformer.transform(anyMessage.unpack(protoAdapter73));
                                                                                                                                                                                                                                                                        if (bVar20 != null) {
                                                                                                                                                                                                                                                                            return z.c(bVar20);
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                        ProtoAdapter<ComboCollection> protoAdapter74 = ComboCollection.ADAPTER;
                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter74) != null) {
                                                                                                                                                                                                                                                                            in.swiggy.android.tejas.feature.menu.virtualcombos.model.a aVar15 = (in.swiggy.android.tejas.feature.menu.virtualcombos.model.a) this.menuCombosHeaderEntityTransformer.transform(anyMessage.unpack(protoAdapter74));
                                                                                                                                                                                                                                                                            if (aVar15 != null) {
                                                                                                                                                                                                                                                                                return z.c(aVar15);
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                            ProtoAdapter<DiscoverMilestoneWidget> protoAdapter75 = DiscoverMilestoneWidget.ADAPTER;
                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter75) != null) {
                                                                                                                                                                                                                                                                                in.swiggy.android.tejas.feature.listing.habitforming.models.a aVar16 = (in.swiggy.android.tejas.feature.listing.habitforming.models.a) this.discoverMilestonesTransformer.transform(anyMessage.unpack(protoAdapter75));
                                                                                                                                                                                                                                                                                if (aVar16 != null) {
                                                                                                                                                                                                                                                                                    return z.c(aVar16);
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                ProtoAdapter<BenefitTrackerWidget> protoAdapter76 = BenefitTrackerWidget.ADAPTER;
                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter76) != null) {
                                                                                                                                                                                                                                                                                    in.swiggy.android.tejas.feature.restaurant.model.j jVar = (in.swiggy.android.tejas.feature.restaurant.model.j) this.superBenefitTrackerTransformer.transform(anyMessage.unpack(protoAdapter76));
                                                                                                                                                                                                                                                                                    if (jVar != null) {
                                                                                                                                                                                                                                                                                        return z.c(jVar);
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                    ProtoAdapter<IRCTCHeader> protoAdapter77 = IRCTCHeader.ADAPTER;
                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter77) != null) {
                                                                                                                                                                                                                                                                                        in.swiggy.android.tejas.feature.irctc.model.d dVar5 = (in.swiggy.android.tejas.feature.irctc.model.d) this.irctcHeaderWidgetTransformer.transform(anyMessage.unpack(protoAdapter77));
                                                                                                                                                                                                                                                                                        if (dVar5 != null) {
                                                                                                                                                                                                                                                                                            return z.c(dVar5);
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                        ProtoAdapter<ProgressiveBannerInfoWidget> protoAdapter78 = ProgressiveBannerInfoWidget.ADAPTER;
                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter78) != null) {
                                                                                                                                                                                                                                                                                            in.swiggy.android.tejas.feature.home.model.progressivebanner.f fVar2 = (in.swiggy.android.tejas.feature.home.model.progressivebanner.f) this.progressiveBannerTransformer.transform(anyMessage.unpack(protoAdapter78));
                                                                                                                                                                                                                                                                                            if (fVar2 != null) {
                                                                                                                                                                                                                                                                                                ProgressiveBannerType progressiveBannerTypeE = fVar2.e();
                                                                                                                                                                                                                                                                                                if (Intrinsics.e(progressiveBannerTypeE, ProgressiveBannerType.PROGRESSIVE_BANNER_TYPE_PROFILING_FEEDBACK.INSTANCE)) {
                                                                                                                                                                                                                                                                                                    return z.c(new in.swiggy.android.tejas.feature.home.model.progressivebanner.c(fVar2));
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                if (Intrinsics.e(progressiveBannerTypeE, ProgressiveBannerType.PROGRESSIVE_BANNER_TYPE_PROFILING_ENTRY_POINT.INSTANCE)) {
                                                                                                                                                                                                                                                                                                    return z.c(new in.swiggy.android.tejas.feature.home.model.progressivebanner.e(fVar2));
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                if (Intrinsics.e(progressiveBannerTypeE, ProgressiveBannerType.PROGRESSIVE_BANNER_TYPE_PROFILING_BOTTOM_SHEET.INSTANCE)) {
                                                                                                                                                                                                                                                                                                    return z.c(new in.swiggy.android.tejas.feature.home.model.progressivebanner.b(fVar2));
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                            ProtoAdapter<ItemCollectionWidget> protoAdapter79 = ItemCollectionWidget.ADAPTER;
                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter79) != null) {
                                                                                                                                                                                                                                                                                                in.swiggy.android.tejas.feature.discovery.c cVarTransform = this.itemCollectionWidgetTransformer.transform((ItemCollectionWidget) anyMessage.unpack(protoAdapter79));
                                                                                                                                                                                                                                                                                                if (cVarTransform != null) {
                                                                                                                                                                                                                                                                                                    return z.c(cVarTransform);
                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                ProtoAdapter<MxNFlipTextCardInfo.FlipTextCardInfo> protoAdapter80 = MxNFlipTextCardInfo.FlipTextCardInfo.ADAPTER;
                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter80) != null) {
                                                                                                                                                                                                                                                                                                    in.swiggy.android.tejas.feature.home.grid.model.fliptext.a aVar17 = (in.swiggy.android.tejas.feature.home.grid.model.fliptext.a) this.dynamicFlipTextTransformer.transform(anyMessage.unpack(protoAdapter80));
                                                                                                                                                                                                                                                                                                    if (aVar17 != null) {
                                                                                                                                                                                                                                                                                                        return z.c(aVar17);
                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                    ProtoAdapter<TextBanner> protoAdapter81 = TextBanner.ADAPTER;
                                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter81) != null) {
                                                                                                                                                                                                                                                                                                        TextBannerEntity textBannerEntity = (TextBannerEntity) this.textBannerEntityTransformer.transform(anyMessage.unpack(protoAdapter81));
                                                                                                                                                                                                                                                                                                        if (textBannerEntity != null) {
                                                                                                                                                                                                                                                                                                            return z.c(textBannerEntity);
                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                        ProtoAdapter<Container> protoAdapter82 = Container.ADAPTER;
                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter82) != null) {
                                                                                                                                                                                                                                                                                                            in.swiggy.android.tejas.feature.container.model.a aVar18 = (in.swiggy.android.tejas.feature.container.model.a) ((in.swiggy.android.tejas.commons.transformers.c) this.containerEntityTransformer.get()).transform(anyMessage.unpack(protoAdapter82));
                                                                                                                                                                                                                                                                                                            if (aVar18 != null) {
                                                                                                                                                                                                                                                                                                                return z.c(aVar18);
                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                            ProtoAdapter<CrossSellWidget> protoAdapter83 = CrossSellWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter83) != null) {
                                                                                                                                                                                                                                                                                                                CrossSellItemsEntity crossSellItemsEntity = (CrossSellItemsEntity) this.crossSellItemsTransformer.transform(anyMessage.unpack(protoAdapter83));
                                                                                                                                                                                                                                                                                                                if (crossSellItemsEntity != null) {
                                                                                                                                                                                                                                                                                                                    return z.c(crossSellItemsEntity);
                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                ProtoAdapter<InlineBanner> protoAdapter84 = InlineBanner.ADAPTER;
                                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter84) != null) {
                                                                                                                                                                                                                                                                                                                    InlineBannerEntity inlineBannerEntity = (InlineBannerEntity) this.inlineBannerTransformer.transform(anyMessage.unpack(protoAdapter84));
                                                                                                                                                                                                                                                                                                                    if (inlineBannerEntity != null) {
                                                                                                                                                                                                                                                                                                                        return z.c(inlineBannerEntity);
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                    ProtoAdapter<FeaturedProductsCard> protoAdapter85 = FeaturedProductsCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter85) != null) {
                                                                                                                                                                                                                                                                                                                        FeaturedProductsEntity featuredProductsEntity = (FeaturedProductsEntity) this.featuredProductsTransformer.transform(anyMessage.unpack(protoAdapter85));
                                                                                                                                                                                                                                                                                                                        if (featuredProductsEntity != null) {
                                                                                                                                                                                                                                                                                                                            return z.c(featuredProductsEntity);
                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                        ProtoAdapter<StackedDiscoveryWidget> protoAdapter86 = StackedDiscoveryWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter86) != null) {
                                                                                                                                                                                                                                                                                                                            StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity = (StackedDiscoveryWidgetEntity) this.stackedDiscoveryTransformer.transform(anyMessage.unpack(protoAdapter86));
                                                                                                                                                                                                                                                                                                                            if (stackedDiscoveryWidgetEntity != null) {
                                                                                                                                                                                                                                                                                                                                return z.c(stackedDiscoveryWidgetEntity);
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                            ProtoAdapter<InlineFilterCard> protoAdapter87 = InlineFilterCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter87) != null) {
                                                                                                                                                                                                                                                                                                                                in.swiggy.android.tejas.instamart.inlineFilters.data.b bVar21 = (in.swiggy.android.tejas.instamart.inlineFilters.data.b) this.inlineFilterWidgetTransformer.transform(anyMessage.unpack(protoAdapter87));
                                                                                                                                                                                                                                                                                                                                if (bVar21 != null) {
                                                                                                                                                                                                                                                                                                                                    return z.c(bVar21);
                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                ProtoAdapter<NavigationCard> protoAdapter88 = NavigationCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter88) != null) {
                                                                                                                                                                                                                                                                                                                                    in.swiggy.android.tejas.feature.listing.splitcard.model.b bVar22 = (in.swiggy.android.tejas.feature.listing.splitcard.model.b) ((in.swiggy.android.tejas.commons.transformers.c) this.splitCardNavigationTransformer.get()).transform(anyMessage.unpack(protoAdapter88));
                                                                                                                                                                                                                                                                                                                                    if (bVar22 != null) {
                                                                                                                                                                                                                                                                                                                                        return z.c(bVar22);
                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                    ProtoAdapter<PathwaysWidget> protoAdapter89 = PathwaysWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter89) != null) {
                                                                                                                                                                                                                                                                                                                                        in.swiggy.android.tejas.feature.instamart.pathways.model.d dVar6 = (in.swiggy.android.tejas.feature.instamart.pathways.model.d) this.pathwayTransformer.transform(anyMessage.unpack(protoAdapter89));
                                                                                                                                                                                                                                                                                                                                        if (dVar6 != null) {
                                                                                                                                                                                                                                                                                                                                            return z.c(dVar6);
                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                                        ProtoAdapter<NoItemWidget> protoAdapter90 = NoItemWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter90) != null) {
                                                                                                                                                                                                                                                                                                                                            in.swiggy.android.tejas.feature.listing.splitcard.model.d dVar7 = (in.swiggy.android.tejas.feature.listing.splitcard.model.d) this.splitCardErrorTransformer.transform(anyMessage.unpack(protoAdapter90));
                                                                                                                                                                                                                                                                                                                                            if (dVar7 != null) {
                                                                                                                                                                                                                                                                                                                                                return z.c(dVar7);
                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                                            ProtoAdapter<FeedbackWidget> protoAdapter91 = FeedbackWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter91) != null) {
                                                                                                                                                                                                                                                                                                                                                IMFeedbackEntity iMFeedbackEntity = (IMFeedbackEntity) this.imFeedbackWidgetTransformer.transform(anyMessage.unpack(protoAdapter91));
                                                                                                                                                                                                                                                                                                                                                if (iMFeedbackEntity != null) {
                                                                                                                                                                                                                                                                                                                                                    return z.c(iMFeedbackEntity);
                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                ProtoAdapter<TextInfoWidget> protoAdapter92 = TextInfoWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter92) != null) {
                                                                                                                                                                                                                                                                                                                                                    TextInfoWidgetEntity textInfoWidgetEntity = (TextInfoWidgetEntity) this.textInfoWidgetEntityTransformer.transform(anyMessage.unpack(protoAdapter92));
                                                                                                                                                                                                                                                                                                                                                    if (textInfoWidgetEntity != null) {
                                                                                                                                                                                                                                                                                                                                                        return z.c(textInfoWidgetEntity);
                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                                    ProtoAdapter<RetryFeedbackWidget> protoAdapter93 = RetryFeedbackWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter93) != null) {
                                                                                                                                                                                                                                                                                                                                                        RetryFeedbackWidgetEntity retryFeedbackWidgetEntity = (RetryFeedbackWidgetEntity) this.imRetryFeedbackWidgetTransformer.transform(anyMessage.unpack(protoAdapter93));
                                                                                                                                                                                                                                                                                                                                                        if (retryFeedbackWidgetEntity != null) {
                                                                                                                                                                                                                                                                                                                                                            return z.c(retryFeedbackWidgetEntity);
                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                                                        ProtoAdapter<PollingWidget> protoAdapter94 = PollingWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter94) != null) {
                                                                                                                                                                                                                                                                                                                                                            PollingWidget pollingWidget = (PollingWidget) anyMessage.unpack(protoAdapter94);
                                                                                                                                                                                                                                                                                                                                                            return z.c(new in.swiggy.android.tejas.feature.trackv4.d(pollingWidget.getInfo() != null ? pollingWidget.getInfo() : null, pollingWidget.getId(), pollingWidget.getUpdate_interval_seconds()));
                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                        ProtoAdapter<BackgroundLayoutWidget> protoAdapter95 = BackgroundLayoutWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter95) != null) {
                                                                                                                                                                                                                                                                                                                                                            in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a aVar19 = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.a) this.backgroundLayoutWidgetTransformer.transform(anyMessage.unpack(protoAdapter95));
                                                                                                                                                                                                                                                                                                                                                            if (aVar19 != null) {
                                                                                                                                                                                                                                                                                                                                                                return z.c(aVar19);
                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                                                            ProtoAdapter<MediaCard> protoAdapter96 = MediaCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter96) != null) {
                                                                                                                                                                                                                                                                                                                                                                MediaCardEntity mediaCardEntity = (MediaCardEntity) this.mediaCardEntityTransformer.transform(anyMessage.unpack(protoAdapter96));
                                                                                                                                                                                                                                                                                                                                                                if (mediaCardEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                    return z.c(mediaCardEntity);
                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                                ProtoAdapter<MenuImages> protoAdapter97 = MenuImages.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter97) != null) {
                                                                                                                                                                                                                                                                                                                                                                    MenuImagesEntity menuImagesEntity = (MenuImagesEntity) this.dineoutMenuImagesEntityTransformer.transform(anyMessage.unpack(protoAdapter97));
                                                                                                                                                                                                                                                                                                                                                                    if (menuImagesEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                        return z.c(menuImagesEntity);
                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                                                    ProtoAdapter<OOSItemCollectionCard> protoAdapter98 = OOSItemCollectionCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter98) != null) {
                                                                                                                                                                                                                                                                                                                                                                        OutOfStockEntity outOfStockEntity = (OutOfStockEntity) this.outOfStockTransformer.transform(anyMessage.unpack(protoAdapter98));
                                                                                                                                                                                                                                                                                                                                                                        if (outOfStockEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                            return z.c(outOfStockEntity);
                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                                                                        ProtoAdapter<ItemCollectionWithBannerCard> protoAdapter99 = ItemCollectionWithBannerCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter99) != null) {
                                                                                                                                                                                                                                                                                                                                                                            ItemsCollectionCardEntity itemsCollectionCardEntity = (ItemsCollectionCardEntity) this.itemsCollectionCardTransformer.transform(anyMessage.unpack(protoAdapter99));
                                                                                                                                                                                                                                                                                                                                                                            if (itemsCollectionCardEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                return z.c(itemsCollectionCardEntity);
                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                                                                            ProtoAdapter<ClusterCardContainer> protoAdapter100 = ClusterCardContainer.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter100) != null) {
                                                                                                                                                                                                                                                                                                                                                                                ClusterCardContainerEntity clusterCardContainerEntity = (ClusterCardContainerEntity) this.clusterCardContainerTransformer.transform(anyMessage.unpack(protoAdapter100));
                                                                                                                                                                                                                                                                                                                                                                                if (clusterCardContainerEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                    return z.c(clusterCardContainerEntity);
                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                                                ProtoAdapter<ClusterCard> protoAdapter101 = ClusterCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter101) != null) {
                                                                                                                                                                                                                                                                                                                                                                                    in.swiggy.android.tejas.im.clustercard.data.h hVar2 = (in.swiggy.android.tejas.im.clustercard.data.h) this.clusterCardTransformer.transform(anyMessage.unpack(protoAdapter101));
                                                                                                                                                                                                                                                                                                                                                                                    if (hVar2 != null) {
                                                                                                                                                                                                                                                                                                                                                                                        return z.c(hVar2);
                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                                                                    ProtoAdapter<OverviewCard> protoAdapter102 = OverviewCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter102) != null) {
                                                                                                                                                                                                                                                                                                                                                                                        InfoWidgetEntity infoWidgetEntity = (InfoWidgetEntity) this.infoWidgetTransformer.transform(anyMessage.unpack(protoAdapter102));
                                                                                                                                                                                                                                                                                                                                                                                        if (infoWidgetEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                            return z.c(infoWidgetEntity);
                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                                                                                        ProtoAdapter<Gallery> protoAdapter103 = Gallery.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter103) != null) {
                                                                                                                                                                                                                                                                                                                                                                                            GalleryEntity galleryEntity = (GalleryEntity) this.dineoutGalleryEntityTransformer.transform(anyMessage.unpack(protoAdapter103));
                                                                                                                                                                                                                                                                                                                                                                                            if (galleryEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                return z.c(galleryEntity);
                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                                                                                            ProtoAdapter<PageSectionNavigator> protoAdapter104 = PageSectionNavigator.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter104) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                PageSectionNavigatorEntity pageSectionNavigatorEntity = (PageSectionNavigatorEntity) this.pageSectionNavigatorTransformer.transform(anyMessage.unpack(protoAdapter104));
                                                                                                                                                                                                                                                                                                                                                                                                if (pageSectionNavigatorEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                    return z.c(pageSectionNavigatorEntity);
                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                                                                ProtoAdapter<Tabs> protoAdapter105 = Tabs.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter105) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                    TabsEntity tabsEntity = (TabsEntity) this.tabsEntityTransformer.transform(anyMessage.unpack(protoAdapter105));
                                                                                                                                                                                                                                                                                                                                                                                                    if (tabsEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                        return z.c(tabsEntity);
                                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                                                                                    ProtoAdapter<Bytes> protoAdapter106 = Bytes.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter106) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                        ReelListingEntity reelListingEntity = (ReelListingEntity) this.reelsTransformer.transform(anyMessage.unpack(protoAdapter106));
                                                                                                                                                                                                                                                                                                                                                                                                        if (reelListingEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                            return z.c(reelListingEntity);
                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                                                                                                        ProtoAdapter<com.swiggy.presentation.food.v2.Bytes> protoAdapter107 = com.swiggy.presentation.food.v2.Bytes.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter107) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                            ReelListingEntity reelListingEntity2 = (ReelListingEntity) this.foodReelsTransformer.transform(anyMessage.unpack(protoAdapter107));
                                                                                                                                                                                                                                                                                                                                                                                                            if (reelListingEntity2 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                return z.c(reelListingEntity2);
                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                                                                                                            ProtoAdapter<CompactMenuHeader> protoAdapter108 = CompactMenuHeader.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter108) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                in.swiggy.android.tejas.feature.menu.header.model.f fVar3 = (in.swiggy.android.tejas.feature.menu.header.model.f) this.menuHeaderTransformer.transform(anyMessage.unpack(protoAdapter108));
                                                                                                                                                                                                                                                                                                                                                                                                                if (fVar3 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                    return z.c(fVar3);
                                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                                                                                ProtoAdapter<IMCrossSellDummyWidget> protoAdapter109 = IMCrossSellDummyWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter109) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                    in.swiggy.android.tejas.feature.trackv4.b bVar23 = (in.swiggy.android.tejas.feature.trackv4.b) this.crossSellMetaTransformer.transform(anyMessage.unpack(protoAdapter109));
                                                                                                                                                                                                                                                                                                                                                                                                                    if (bVar23 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                        return z.c(bVar23);
                                                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                                                                                                    ProtoAdapter<TicketListing> protoAdapter110 = TicketListing.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter110) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                        in.swiggy.android.tejas.feature.events.ticketPurchase.model.l lVar = (in.swiggy.android.tejas.feature.events.ticketPurchase.model.l) this.ticketListingEntityTransformer.transform(anyMessage.unpack(protoAdapter110));
                                                                                                                                                                                                                                                                                                                                                                                                                        if (lVar != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                            return z.c(lVar);
                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                                                                                                                        ProtoAdapter<PageHeader> protoAdapter111 = PageHeader.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter111) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                            in.swiggy.android.tejas.feature.events.ticketPurchase.model.i iVar2 = (in.swiggy.android.tejas.feature.events.ticketPurchase.model.i) this.pageHeaderV2EntityTransformer.transform(anyMessage.unpack(protoAdapter111));
                                                                                                                                                                                                                                                                                                                                                                                                                            if (iVar2 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                return z.c(iVar2);
                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                                                                                                                            ProtoAdapter<ActionCard> protoAdapter112 = ActionCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter112) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                ActionCardEntity actionCardEntity = (ActionCardEntity) this.actionCardTransformer.transform(anyMessage.unpack(protoAdapter112));
                                                                                                                                                                                                                                                                                                                                                                                                                                if (actionCardEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                    return z.c(actionCardEntity);
                                                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                ProtoAdapter<TabularCard> protoAdapter113 = TabularCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter113) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                    TabularCardEntity tabularCardEntity = (TabularCardEntity) this.tabularCardTransformer.transform(anyMessage.unpack(protoAdapter113));
                                                                                                                                                                                                                                                                                                                                                                                                                                    if (tabularCardEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                        return z.c(tabularCardEntity);
                                                                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                    ProtoAdapter<InfoCard> protoAdapter114 = InfoCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter114) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                        InfoCardEntity infoCardEntity = (InfoCardEntity) this.infoCardTransformer.transform(anyMessage.unpack(protoAdapter114));
                                                                                                                                                                                                                                                                                                                                                                                                                                        if (infoCardEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                            return z.c(infoCardEntity);
                                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                        ProtoAdapter<AnimatedCarouselCard> protoAdapter115 = AnimatedCarouselCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter115) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                            AnimatedCarouselCardEntity animatedCarouselCardEntity = (AnimatedCarouselCardEntity) this.animatedCarouselCardTransformer.transform(anyMessage.unpack(protoAdapter115));
                                                                                                                                                                                                                                                                                                                                                                                                                                            if (animatedCarouselCardEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                return z.c(animatedCarouselCardEntity);
                                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                            ProtoAdapter<FollowupNudges> protoAdapter116 = FollowupNudges.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter116) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                in.swiggy.android.tejas.feature.bot.d dVar8 = (in.swiggy.android.tejas.feature.bot.d) this.followUpNudgeEntityTransformer.transform(anyMessage.unpack(protoAdapter116));
                                                                                                                                                                                                                                                                                                                                                                                                                                                if (dVar8 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                    return z.c(dVar8);
                                                                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                ProtoAdapter<BotSummary> protoAdapter117 = BotSummary.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter117) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                    in.swiggy.android.tejas.feature.bot.b bVar24 = (in.swiggy.android.tejas.feature.bot.b) this.botSummaryTransformer.transform(anyMessage.unpack(protoAdapter117));
                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (bVar24 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                        return z.c(bVar24);
                                                                                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                    ProtoAdapter<FloatingActionWidget> protoAdapter118 = FloatingActionWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter118) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                        in.swiggy.android.tejas.feature.scenefloatingwidget.model.b bVar25 = (in.swiggy.android.tejas.feature.scenefloatingwidget.model.b) this.floatingWidgetV2Transformer.transform(anyMessage.unpack(protoAdapter118));
                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (bVar25 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                            return z.c(bVar25);
                                                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                        ProtoAdapter<ReviewSummary> protoAdapter119 = ReviewSummary.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter119) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                            AIReviewSummaryEntity aIReviewSummaryEntity = (AIReviewSummaryEntity) this.aiReviewSummaryTransformer.transform(anyMessage.unpack(protoAdapter119));
                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (aIReviewSummaryEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                return z.c(aIReviewSummaryEntity);
                                                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                            ProtoAdapter<BalanceSummaryWidget> protoAdapter120 = BalanceSummaryWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter120) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                BalanceSummaryWidgetEntity balanceSummaryWidgetEntity = (BalanceSummaryWidgetEntity) this.balanceSummaryWidgetEntityTransformer.transform(anyMessage.unpack(protoAdapter120));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (balanceSummaryWidgetEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                    return z.c(balanceSummaryWidgetEntity);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                ProtoAdapter<HeaderWidget> protoAdapter121 = HeaderWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter121) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                    HeaderWidgetEntity headerWidgetEntity = (HeaderWidgetEntity) this.headerWidgetTransformer.transform(anyMessage.unpack(protoAdapter121));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (headerWidgetEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        return z.c(headerWidgetEntity);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ProtoAdapter<FloatingProgressButton> protoAdapter122 = FloatingProgressButton.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter122) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        in.swiggy.android.tejas.feature.floatingprogressbutton.model.c cVar6 = (in.swiggy.android.tejas.feature.floatingprogressbutton.model.c) this.floatingProgressButtonTransformer.transform(anyMessage.unpack(protoAdapter122));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (cVar6 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            return z.c(cVar6);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        ProtoAdapter<ItemWidget> protoAdapter123 = ItemWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter123) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ItemWidgetEntity itemWidgetEntity = (ItemWidgetEntity) this.shoppingListItemTransformer.transform(anyMessage.unpack(protoAdapter123));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (itemWidgetEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                return z.c(itemWidgetEntity);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ProtoAdapter<ToolBarItem> protoAdapter124 = ToolBarItem.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter124) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                in.swiggy.android.tejas.feature.listing.toolbaritem.model.b bVar26 = (in.swiggy.android.tejas.feature.listing.toolbaritem.model.b) this.toolbarItemEntityTransformer.transform(anyMessage.unpack(protoAdapter124));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (bVar26 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    return z.c(bVar26);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                ProtoAdapter<ToolBarItemList> protoAdapter125 = ToolBarItemList.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter125) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    in.swiggy.android.tejas.feature.listing.toolbaritem.model.d dVar9 = (in.swiggy.android.tejas.feature.listing.toolbaritem.model.d) this.toolbarItemListEntityTransformer.transform(anyMessage.unpack(protoAdapter125));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (dVar9 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        return z.c(dVar9);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ProtoAdapter<OffersCard> protoAdapter126 = OffersCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter126) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        ImOffersEntity imOffersEntity = (ImOffersEntity) this.imPdpOfferTransformer.transform(anyMessage.unpack(protoAdapter126));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (imOffersEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            return z.c(imOffersEntity);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        ProtoAdapter<LoudCalloutCard> protoAdapter127 = LoudCalloutCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter127) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            LoudCalloutEntity loudCalloutEntity = (LoudCalloutEntity) this.imPdpLoudOfferTransformer.transform(anyMessage.unpack(protoAdapter127));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (loudCalloutEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                return z.c(loudCalloutEntity);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ProtoAdapter<ReelWidget> protoAdapter128 = ReelWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter128) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                ImReelWidgetEntity imReelWidgetEntity = (ImReelWidgetEntity) this.imReelsTransformer.transform(anyMessage.unpack(protoAdapter128));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (imReelWidgetEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    return z.c(imReelWidgetEntity);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                ProtoAdapter<UserPassWidget> protoAdapter129 = UserPassWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter129) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    UserPassWidgetEntity userPassWidgetEntity = (UserPassWidgetEntity) this.userPassWidgetTransformer.transform(anyMessage.unpack(protoAdapter129));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (userPassWidgetEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        return z.c(userPassWidgetEntity);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ProtoAdapter<BlPathwaysWidget> protoAdapter130 = BlPathwaysWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter130) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        in.swiggy.android.tejas.feature.blpathways.model.a aVar20 = (in.swiggy.android.tejas.feature.blpathways.model.a) this.blPathwaysWidgetTransformer.transform(anyMessage.unpack(protoAdapter130));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (aVar20 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            return z.c(aVar20);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        ProtoAdapter<OrderInfoToolbarWidget> protoAdapter131 = OrderInfoToolbarWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter131) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            in.swiggy.android.tejas.feature.listing.trackactions.model.d dVar10 = (in.swiggy.android.tejas.feature.listing.trackactions.model.d) this.orderInfoToolbarTransformer.transform(anyMessage.unpack(protoAdapter131));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (dVar10 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                return z.c(dVar10);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ProtoAdapter<OrderInfoInstructionsWidget> protoAdapter132 = OrderInfoInstructionsWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter132) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                in.swiggy.android.tejas.feature.listing.trackactions.model.c cVar7 = (in.swiggy.android.tejas.feature.listing.trackactions.model.c) this.orderInfoInstructionsWidgetTransformer.transform(anyMessage.unpack(protoAdapter132));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (cVar7 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    return z.c(cVar7);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                ProtoAdapter<OrderDetailsBillingWidget> protoAdapter133 = OrderDetailsBillingWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter133) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    in.swiggy.android.tejas.feature.listing.trackactions.model.b bVar27 = (in.swiggy.android.tejas.feature.listing.trackactions.model.b) this.orderDetailsBillingWidgetTransformer.transform(anyMessage.unpack(protoAdapter133));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (bVar27 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        return z.c(bVar27);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    ProtoAdapter<ActionableInfoPanel> protoAdapter134 = ActionableInfoPanel.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    if (anyMessage.unpackOrNull(protoAdapter134) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        in.swiggy.android.tejas.feature.listing.trackactions.model.e eVar3 = (in.swiggy.android.tejas.feature.listing.trackactions.model.e) this.actionableInfoPanelTransformer.transform(anyMessage.unpack(protoAdapter134));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (eVar3 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            return z.c(eVar3);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        ProtoAdapter<ActionWidget> protoAdapter135 = ActionWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        if (anyMessage.unpackOrNull(protoAdapter135) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            in.swiggy.android.tejas.feature.listing.trackactions.model.a aVar21 = (in.swiggy.android.tejas.feature.listing.trackactions.model.a) this.actionWidgetTransformer.transform(anyMessage.unpack(protoAdapter135));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (aVar21 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                return z.c(aVar21);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            ProtoAdapter<CustomizedItemCard> protoAdapter136 = CustomizedItemCard.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            if (anyMessage.unpackOrNull(protoAdapter136) != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                CustomizeItemCardEntity customizeItemCardEntity = (CustomizeItemCardEntity) this.customizeItemCardTransformer.transform(anyMessage.unpack(protoAdapter136));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (customizeItemCardEntity != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    return z.c(customizeItemCardEntity);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                ProtoAdapter<CustomizeGiftCardItemWidget> protoAdapter137 = CustomizeGiftCardItemWidget.ADAPTER;
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (anyMessage.unpackOrNull(protoAdapter137) == null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    return ((t2) this.dinersoneListingEntityFactory).a(anyMessage);
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                CustomizeItemCardEntity customizeItemCardEntity2 = (CustomizeItemCardEntity) this.customizeGiftCardWidgetTransformer.transform(anyMessage.unpack(protoAdapter137));
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                if (customizeItemCardEntity2 != null) {
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    return z.c(customizeItemCardEntity2);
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
