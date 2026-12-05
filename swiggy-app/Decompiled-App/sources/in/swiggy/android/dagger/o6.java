package in.swiggy.android.dagger;

import in.swiggy.android.tejas.commons.container.transformers.AnimationTypeTransformer;
import in.swiggy.android.tejas.commons.container.transformers.ContainerAnimationTransformer;
import in.swiggy.android.tejas.commons.events.grid.transformers.ContainerStyleV2Transformer;
import in.swiggy.android.tejas.commons.feature.container.transformers.ContainerStyleTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.transformers.MediaTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.transformers.bot.AIReviewSummaryTransformer;
import in.swiggy.android.tejas.commons.feature.home.grid.transformers.favourites.WidgetV2StyleTransformer;
import in.swiggy.android.tejas.commons.feature.home.transformers.config.splash.TextInfoTransformer;
import in.swiggy.android.tejas.commons.feature.listing.cta.transformer.ToolTipInfoTransformer;
import in.swiggy.android.tejas.commons.home.transformers.pageconfig.floatywidget.FloatyWidgetPositionTransformer;
import in.swiggy.android.tejas.commons.listing.analytics.transformer.AnalyticsTransformer;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.AutoscrollTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.AutoscrollTypeTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.DimensionTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.FontTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridPaddingTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridScrollDotIndicatorTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.GridThemeTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.ScrollAnchorTransformer;
import in.swiggy.android.tejas.commons.listing.grid.transformer.v2.SeparatorConfigTransformer;
import in.swiggy.android.tejas.commons.listing.navigation.transformers.TabEntityTransformer;
import in.swiggy.android.tejas.commons.listing.navigation.transformers.TabsEntityTransformer;
import in.swiggy.android.tejas.commons.reminderWidgetV2.transformer.CreativePositionTransformer;
import in.swiggy.android.tejas.commons.widgets.transformers.ChevronTypeTransformer;
import in.swiggy.android.tejas.commons.widgets.transformers.NudgeChevronTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.CombinedInventoryDatesTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.CombinedInventoryEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.CombinedInventoryOffersTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.CombinedInventoryTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.DateAndGuestWidgetTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.DealDateInfoDisplayTypeTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.DealNoteTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.SlotGroupHeaderTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.SlotStyleTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.TicketDetailTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.TicketIdCtxTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.TicketListingTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.transformer.CategoryParentTypeMapperDataTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.gallery.transformer.GalleryEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.gallery.transformer.GalleryTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.grid.transformers.StackedWidgetDinersoneRestaurantsTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.menu.transformers.MediaImagesTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.menu.transformers.MenuImagesEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.DayWiseOfferInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.DealAndOfferInfoEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.DealAndOfferInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.DealNoteEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.DealNoteInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.DineoutOfferTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.OfferTermsAndConditionsTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.OffersInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.OffersTabTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.SegmentInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.TabsOfferInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.transformer.ParentCategoryWithTransitionTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.CtaListEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.CtaListStateTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.CtaListTypeTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput.AccessInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput.BillToPayTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput.PayBillInputEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput.PayBillInputValidationTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput.ScanBoxTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.billinput.ScanWidgetTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.generatebill.GenerateBillWidgetTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.offers.PayBillRestaurantOffersEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.offers.PayBillRestaurantOffersListTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.offers.PayBillRestaurantOffersOrientationTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.offers.PayBillRestaurantOffersTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.restaurant.PayBillRestaurantInfoEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.restaurant.RestaurantBackgroundTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.restaurant.RestaurantDistanceTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers.ActionButtonTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers.BadgeTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers.CallOutTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers.EntityInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers.EntityInfoWithMastheadEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers.MediaCardEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers.RestaurantFavoriteEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers.RestaurantShareEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers.RestaurantShortInfoStyleTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers.TimingsInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.AdditionalInfoDataTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.CityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.ContentBlockV2Transformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.LocationInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.LogoCtxTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.OfferTimerTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.RatingTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.StackedWidgetCityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.StackedWidgetDinersoneRestaurantInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.StackedWidgetDinersoneRestaurantTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.StackedWidgetLocationInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.StackedWidgetLogoCtxTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.StackedWidgetOfferInfoV3Transformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.StackedWidgetOfferPresentationV2Transformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.StackedWidgetVendorHighlightsTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.model.transformers.RestaurantHighlightsTypeTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.model.transformers.TextBannerEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.model.transformers.TextBannerTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.AnimatedCarouselCardTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.BadgeDataTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.BalanceSummaryWidgetEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.BalanceSummaryWidgetTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.BookingDataTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.CategoryTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.DateAndGuestEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.DateDisplayTypeTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.DealInformationTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.DealTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.DineCashPriceTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.GridSkuCollectionsSectionTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.GuestDisplayTypeTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NBAHeaderDataTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NBALiteMediaDataTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NBAWidgetV2EntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NBAWidgetV2ItemTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NBAWidgetV2Transformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NudgeContentTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NudgeFrequencyTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NudgeListingCardEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.NudgeTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.PopUpDetailTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.RestaurantHighlightsEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.RestaurantHighlightsTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.RxShortInfoEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.RxShortInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.SkuEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.SkuInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.SkuTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.TextInfoWidgetEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.TextInfoWidgetTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.TicketDetailEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.VendorInfoTransformer;
import in.swiggy.android.tejas.im.actionMenu.transformer.ActionMenuTransformer;
import in.swiggy.android.tejas.im.clustercard.transformers.ClusterCardContainerTransformer;
import in.swiggy.android.tejas.im.clustercard.transformers.ClusterCardMediaLayoutTransformer;
import in.swiggy.android.tejas.im.clustercard.transformers.ClusterCardTransformer;
import in.swiggy.android.tejas.im.crossitems.transformers.CrossSellItemsTransformer;
import in.swiggy.android.tejas.im.dynamicItemCard.transformer.DynamicCardTransformer;
import in.swiggy.android.tejas.im.feature.multivariants.transformer.MultiVariateTransformer;
import in.swiggy.android.tejas.im.feedback.transformers.IMFeedbackWidgetTransformer;
import in.swiggy.android.tejas.im.grid.transformers.FestiveItemStyleTransformer;
import in.swiggy.android.tejas.im.grid.transformers.InstamartItemsCollectionTransformer;
import in.swiggy.android.tejas.im.grid.transformers.InstamartItemsViewTypeTransformer;
import in.swiggy.android.tejas.im.grid.transformers.ItemPlaceholderStyleTransformer;
import in.swiggy.android.tejas.im.infoWidget.transformers.InfoWidgetTransformer;
import in.swiggy.android.tejas.im.itemscard.transformers.ItemsClusterCardTransformer;
import in.swiggy.android.tejas.im.itemscard.transformers.StackedItemsClusterCardTransformer;
import in.swiggy.android.tejas.im.multicategory.transformers.InstamartMultiCategoryTransformer;
import in.swiggy.android.tejas.im.multicategory.transformers.InstamartMultiCategoryViewTypeTransformer;
import in.swiggy.android.tejas.im.multicategory.transformers.MultiCategoryItemTransformer;
import in.swiggy.android.tejas.im.oos.transformers.OutOfStockTransformer;
import in.swiggy.android.tejas.im.pdp.transformer.ActionCardTransformer;
import in.swiggy.android.tejas.im.pdp.transformer.ImOfferTransformer;
import in.swiggy.android.tejas.im.pdp.transformer.InfoCardTransformer;
import in.swiggy.android.tejas.im.pdp.transformer.LoudCalloutTransformer;
import in.swiggy.android.tejas.im.pdp.transformer.NutrientTransformer;
import in.swiggy.android.tejas.im.pdp.transformer.TabularCardTransformer;
import in.swiggy.android.tejas.im.retryfeedback.transformers.RetryFeedbackWidgetTransformer;
import in.swiggy.android.tejas.im.shoppingList.transformer.ItemWidgetTransformer;

/* JADX INFO: loaded from: classes.dex */
public final class o6 implements fa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u6 f40070a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.internal.e f40071c = dagger.internal.f.a(new n6(this, 1));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.internal.e f40072d = dagger.internal.f.a(new n6(this, 2));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.internal.e f40073e = dagger.internal.f.a(new n6(this, 4));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.internal.e f40074f = dagger.internal.f.a(new n6(this, 3));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dagger.internal.e f40075g = dagger.internal.f.a(new n6(this, 5));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.internal.e f40076h = dagger.internal.f.a(new n6(this, 6));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.internal.e f40077i = dagger.internal.f.a(new n6(this, 7));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.internal.e f40078j = dagger.internal.f.a(new n6(this, 8));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.internal.e f40079k = dagger.internal.f.a(new n6(this, 9));

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.internal.e f40080l = dagger.internal.f.a(new n6(this, 0));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.internal.e f40081m = dagger.internal.f.a(new n6(this, 11));
    public final dagger.internal.e n = dagger.internal.f.a(new n6(this, 10));
    public final dagger.internal.e o = dagger.internal.f.a(new n6(this, 13));
    public final dagger.internal.e p = dagger.internal.f.a(new n6(this, 14));
    public final dagger.internal.e q = dagger.internal.f.a(new n6(this, 15));
    public final dagger.internal.e r = dagger.internal.f.a(new n6(this, 12));
    public final dagger.internal.e s = dagger.internal.f.a(new n6(this, 17));
    public final dagger.internal.e t = dagger.internal.f.a(new n6(this, 18));
    public final dagger.internal.e u = dagger.internal.f.a(new n6(this, 16));
    public final dagger.internal.e v = dagger.internal.f.a(new n6(this, 21));
    public final dagger.internal.e w = dagger.internal.f.a(new n6(this, 20));
    public final dagger.internal.e x = dagger.internal.f.a(new n6(this, 19));
    public final dagger.internal.e y = dagger.internal.f.a(new n6(this, 22));
    public final dagger.internal.e z = dagger.internal.f.a(new n6(this, 25));
    public final dagger.internal.e A = dagger.internal.f.a(new n6(this, 27));
    public final dagger.internal.e B = dagger.internal.f.a(new n6(this, 26));
    public final dagger.internal.e C = dagger.internal.f.a(new n6(this, 24));
    public final dagger.internal.e D = dagger.internal.f.a(new n6(this, 23));
    public final n6 E = new n6(this, 28);
    public final n6 F = new n6(this, 29);
    public final dagger.internal.e G = dagger.internal.f.a(new n6(this, 30));
    public final dagger.internal.e H = dagger.internal.f.a(new n6(this, 31));
    public final n6 I = new n6(this, 32);
    public final n6 J = new n6(this, 34);
    public final n6 K = new n6(this, 35);
    public final dagger.internal.e L = dagger.internal.f.a(new n6(this, 36));
    public final dagger.internal.e M = dagger.internal.f.a(new n6(this, 37));
    public final dagger.internal.e N = dagger.internal.f.a(new n6(this, 33));

    public o6(u6 u6Var, in.swiggy.android.commons.utils.contextservice.c cVar) {
        this.f40070a = u6Var;
        this.b = cVar;
    }

    public static in.swiggy.android.tejas.feature.egregiouscart.transformer.h T() {
        return new in.swiggy.android.tejas.feature.egregiouscart.transformer.h(new in.swiggy.android.tejas.feature.egregiouscart.transformer.g());
    }

    public static ContainerAnimationTransformer e() {
        return new ContainerAnimationTransformer(new AnimationTypeTransformer());
    }

    public static in.swiggy.android.tejas.feature.home.transformers.config.splash.a g() {
        return new in.swiggy.android.tejas.feature.home.transformers.config.splash.a(new in.swiggy.android.tejas.feature.home.transformers.config.splash.b());
    }

    public static in.swiggy.android.tejas.feature.listing.grid.transformer.v2.h0 l0() {
        return new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.h0(new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.b());
    }

    public final in.swiggy.android.tejas.feature.listing.grid.transformer.v2.footer.a A() {
        return new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.footer.a(M(), h(), e(), (in.swiggy.android.tejas.commons.transformers.c) this.f40073e.get());
    }

    public final in.swiggy.android.tejas.feature.listing.grid.transformer.v2.s B() {
        return new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.s((in.swiggy.android.tejas.commons.transformers.c) this.f40073e.get(), new in.swiggy.android.tejas.commons.gradient.a());
    }

    public final in.swiggy.android.tejas.feature.listing.grid.transformer.v2.u C() {
        return new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.u(B(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.g(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40073e.get(), new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.j(new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.f(), r0()));
    }

    public final in.swiggy.android.tejas.feature.menu.offer.transformer.a D() {
        return new in.swiggy.android.tejas.feature.menu.offer.transformer.a(new in.swiggy.android.tejas.feature.menu.offer.transformer.b(new FontTransformer(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get()), new in.swiggy.android.tejas.feature.menu.offer.transformer.c(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), new in.swiggy.android.tejas.feature.listing.habitforming.transformers.e(new in.swiggy.android.tejas.feature.listing.habitforming.transformers.c((in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get())), new in.swiggy.android.tejas.feature.listing.restaurant.transformer.i1());
    }

    public final in.swiggy.android.tejas.feature.listing.grid.transformer.v2.media.b E() {
        in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.d dVarG0 = g0();
        dagger.internal.e eVar = this.q;
        in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) eVar.get();
        dagger.internal.e eVar2 = this.f40075g;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = (in.swiggy.android.tejas.commons.transformers.c) eVar2.get();
        in.swiggy.android.tejas.feature.home.transformers.multicreative.c cVarW0 = w0();
        in.swiggy.android.tejas.feature.dynamicwidget.transformer.a aVarP = p();
        dagger.internal.e eVar3 = this.f40074f;
        return new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.media.b(dVarG0, cVar, cVar2, cVarW0, aVarP, (in.swiggy.android.tejas.commons.transformers.c) eVar3.get(), l0(), (in.swiggy.android.tejas.commons.transformers.c) this.f40077i.get(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.f(), W(), new in.swiggy.android.tejas.commons.gradient.a(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.o(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.r(), new in.swiggy.android.imshoppinglist.databinding.f(new in.swiggy.android.transformersPlugin.feature.home.transformers.eatapp.b((in.swiggy.android.tejas.commons.transformers.c) this.f40078j.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar3.get(), S(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), new in.swiggy.android.transformersPlugin.feature.home.transformers.eatapp.a((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new in.swiggy.android.tejas.feature.events.grid.transformers.d())), 14), new in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a());
    }

    public final in.swiggy.android.tejas.feature.home.transformers.discovery.configs.b F() {
        in.swiggy.android.tejas.feature.home.transformers.config.video.a aVar = new in.swiggy.android.tejas.feature.home.transformers.config.video.a();
        dagger.internal.e eVar = this.f40074f;
        in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) eVar.get();
        in.swiggy.android.tejas.feature.home.transformers.config.video.b bVar = new in.swiggy.android.tejas.feature.home.transformers.config.video.b();
        dagger.internal.e eVar2 = this.f40077i;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = (in.swiggy.android.tejas.commons.transformers.c) eVar2.get();
        dagger.internal.e eVar3 = this.f40075g;
        in.swiggy.android.tejas.feature.home.transformers.config.video.c cVar3 = new in.swiggy.android.tejas.feature.home.transformers.config.video.c(aVar, new in.swiggy.android.tejas.feature.home.transformers.config.video.e(cVar, bVar, cVar2, (in.swiggy.android.tejas.commons.transformers.c) eVar3.get()), new in.swiggy.android.tejas.feature.home.transformers.config.video.d());
        in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup.h hVar = new in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup.h(new in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup.f(), new in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup.e(), new in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup.d(), new in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup.g(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup.b(new in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup.a()), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), new in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup.i(new in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup.c()), new in.swiggy.android.tejas.feature.home.transformers.f(), q());
        in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup.d dVar = new in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup.d(new in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup.f(), (in.swiggy.android.tejas.commons.transformers.c) this.v.get(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup.c(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup.i(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup.j()), g(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup.g(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup.a(), (in.swiggy.android.tejas.commons.transformers.c) this.f40078j.get(), q()), (in.swiggy.android.tejas.commons.transformers.c) this.L.get(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup.e(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup.b(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup.f(), new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.f());
        in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.e eVar4 = new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.e();
        in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.d dVar2 = new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.d(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.c(), new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.f());
        in.swiggy.android.tejas.feature.home.transformers.config.splash.a aVarG = g();
        in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.b bVar2 = new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.b();
        dagger.internal.e eVar5 = this.f40081m;
        in.swiggy.android.tejas.feature.home.transformers.discovery.configs.video.a aVar2 = new in.swiggy.android.tejas.feature.home.transformers.discovery.configs.video.a(cVar3, hVar, dVar, new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.a(eVar4, dVar2, aVarG, bVar2, (in.swiggy.android.tejas.commons.transformers.c) eVar5.get()), in.swiggy.android.tejas.dinersone.feature.dineout.a.i(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.productexpiryalert.d(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.c(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.e(), g(), q0(), (in.swiggy.android.tejas.commons.transformers.c) eVar5.get()), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.productexpiryalert.e()), (in.swiggy.android.tejas.commons.transformers.c) this.M.get(), new in.swiggy.android.tejas.feature.tracking.remindNudge.transformers.a(new in.swiggy.android.tejas.feature.tracking.remindNudge.transformers.d(), new in.swiggy.android.tejas.feature.tracking.remindNudge.transformers.b(), new in.swiggy.android.tejas.feature.tracking.remindNudge.transformers.c(new in.swiggy.android.tejas.feature.tracking.remindNudge.transformers.b()), (in.swiggy.android.tejas.commons.transformers.c) eVar5.get()), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.b(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.d(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.e(r0(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.b(), q()), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new in.swiggy.android.tejas.feature.home.transformers.e()), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.c(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.e(r0(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.b(), q()), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.d()), new in.swiggy.android.tejas.feature.home.transformers.config.multictapopup.a(r0(), h(), new in.swiggy.android.tejas.feature.home.transformers.config.multictapopup.b(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.d(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.c(), new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.f()), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.f((in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), new AnalyticsTransformer()), new in.swiggy.android.tejas.feature.bot.transformers.c((in.swiggy.android.tejas.commons.transformers.c) this.G.get(), new in.swiggy.android.tejas.feature.bot.transformers.d()), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.eventtriggercta.b(new in.swiggy.android.tejas.commons.gradient.d(), (in.swiggy.android.tejas.commons.transformers.c) eVar3.get()), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottomstickywidget.a(g(), T(), new AnalyticsTransformer(), new in.swiggy.android.tejas.commons.gradient.a()));
        in.swiggy.android.tejas.feature.home.transformers.discovery.configs.crouton.a aVar3 = new in.swiggy.android.tejas.feature.home.transformers.discovery.configs.crouton.a(new in.swiggy.android.tejas.feature.home.transformers.config.crouton.b());
        in.swiggy.android.tejas.feature.home.transformers.config.crouton.a aVar4 = new in.swiggy.android.tejas.feature.home.transformers.config.crouton.a();
        in.swiggy.android.tejas.feature.home.transformers.discovery.configs.splash.a aVar5 = new in.swiggy.android.tejas.feature.home.transformers.discovery.configs.splash.a(new in.swiggy.android.tejas.feature.home.transformers.config.splash.c(q0(), g()), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get());
        in.swiggy.android.tejas.feature.home.transformers.config.m mVar = new in.swiggy.android.tejas.feature.home.transformers.config.m(new in.swiggy.android.tejas.feature.themeDrop.a(new GridThemeTransformer(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.i()));
        in.swiggy.android.tejas.feature.home.transformers.config.b bVar3 = new in.swiggy.android.tejas.feature.home.transformers.config.b(new in.swiggy.android.tejas.feature.home.transformers.b(h()));
        in.swiggy.android.tejas.feature.home.transformers.config.actionbutton.a aVar6 = new in.swiggy.android.tejas.feature.home.transformers.config.actionbutton.a(new in.swiggy.android.tejas.feature.home.transformers.config.swiggyoneentrypoint.a(h0(), e()), new in.swiggy.android.tejas.feature.home.transformers.config.c(new in.swiggy.android.tejas.feature.home.transformers.c(f(), (in.swiggy.android.tejas.commons.transformers.c) this.f40076h.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar3.get())));
        dagger.internal.e eVar6 = this.u;
        in.swiggy.android.tejas.feature.home.transformers.config.k kVar = new in.swiggy.android.tejas.feature.home.transformers.config.k((in.swiggy.android.tejas.commons.transformers.c) eVar6.get());
        in.swiggy.android.tejas.feature.home.transformers.config.a aVar7 = new in.swiggy.android.tejas.feature.home.transformers.config.a(new in.swiggy.android.tejas.feature.home.transformers.a(h()));
        in.swiggy.android.tejas.feature.home.transformers.config.d dVar3 = new in.swiggy.android.tejas.feature.home.transformers.config.d((in.swiggy.android.tejas.commons.transformers.c) eVar6.get());
        in.swiggy.android.tejas.im.configs.h hVar2 = new in.swiggy.android.tejas.im.configs.h((in.swiggy.android.tejas.commons.transformers.c) this.f40073e.get());
        CtaTransformer ctaTransformerH = h();
        n6 n6Var = this.I;
        return new in.swiggy.android.tejas.feature.home.transformers.discovery.configs.b(aVar2, aVar3, aVar4, aVar5, mVar, bVar3, aVar6, kVar, aVar7, dVar3, hVar2, new in.swiggy.android.tejas.im.configs.e(ctaTransformerH, dagger.internal.b.a(n6Var), new in.swiggy.android.tejas.im.configs.b(dagger.internal.b.a(n6Var))), new in.swiggy.android.tejas.feature.home.transformers.config.l(), new in.swiggy.android.tejas.feature.home.transformers.config.f(new in.swiggy.android.tejas.feature.listing.pageheader.transformer.a((in.swiggy.android.tejas.commons.transformers.c) this.z.get()), (in.swiggy.android.tejas.commons.transformers.c) eVar3.get()), new in.swiggy.android.tejas.feature.home.transformers.config.n(new in.swiggy.android.tejas.feature.home.transformers.config.o((in.swiggy.android.tejas.commons.transformers.c) eVar.get())), new in.swiggy.android.tejas.feature.home.transformers.config.h((in.swiggy.android.tejas.commons.transformers.c) this.f40080l.get()), new in.swiggy.android.tejas.feature.home.transformers.discovery.configs.dineoutLoyalty.a(z(), h0()), new ActionMenuTransformer(), new in.swiggy.android.tejas.feature.header.transformer.a(q(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.f(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.g(), (in.swiggy.android.tejas.commons.transformers.c) eVar5.get())), new in.swiggy.android.tejas.feature.home.transformers.config.j((in.swiggy.android.tejas.commons.transformers.c) eVar6.get()), new in.swiggy.android.tejas.feature.home.transformers.config.e(), new in.swiggy.android.tejas.feature.home.transformers.config.g());
    }

    public final in.swiggy.android.tejas.feature.listing.grid.transformer.v2.c0 G() {
        return new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.c0((in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), l0(), (in.swiggy.android.tejas.commons.transformers.c) this.f40077i.get(), s0(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.f(), c0(), W(), new in.swiggy.android.tejas.commons.gradient.a(), new in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a());
    }

    public final in.swiggy.android.tejas.feature.listing.facets.transformer.g H() {
        return new in.swiggy.android.tejas.feature.listing.facets.transformer.g(t(), new in.swiggy.android.tejas.feature.listing.facets.transformer.i((in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get()), new in.swiggy.android.tejas.feature.listing.facets.transformer.f(), new in.swiggy.android.tejas.feature.restaurant.transformer.g(new in.swiggy.android.tejas.feature.restaurant.transformer.t()), (in.swiggy.android.tejas.commons.transformers.c) this.w.get(), new AnalyticsTransformer(), E());
    }

    public final InstamartItemsCollectionTransformer I() {
        return new InstamartItemsCollectionTransformer(K(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a(), new InstamartItemsViewTypeTransformer(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.f(), new FestiveItemStyleTransformer(), new MultiVariateTransformer(), new NutrientTransformer((in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get()), new ItemPlaceholderStyleTransformer((in.swiggy.android.tejas.commons.transformers.c) this.q.get()), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get());
    }

    public final InstamartMultiCategoryTransformer J() {
        return new InstamartMultiCategoryTransformer(new MultiCategoryItemTransformer((in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), new in.swiggy.android.tejas.commons.gradient.d(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a()), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a(), new InstamartMultiCategoryViewTypeTransformer());
    }

    public final in.swiggy.android.tejas.im.product.a K() {
        return new in.swiggy.android.tejas.im.product.a(new FontTransformer(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get());
    }

    public final ItemsClusterCardTransformer L() {
        in.swiggy.android.tejas.im.product.a aVarK = K();
        dagger.internal.e eVar = this.f40075g;
        return new ItemsClusterCardTransformer(new ItemWidgetTransformer(aVarK, (in.swiggy.android.tejas.commons.transformers.c) eVar.get()), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), q());
    }

    public final in.swiggy.android.tejas.feature.listing.label.transformer.d M() {
        return new in.swiggy.android.tejas.feature.listing.label.transformer.d(new in.swiggy.android.tejas.feature.listing.label.transformer.b(), new in.swiggy.android.tejas.feature.listing.label.transformer.a(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), new in.swiggy.android.tejas.feature.listing.label.transformer.c(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get());
    }

    public final in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.h N() {
        return new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.h(dagger.internal.b.a(this.u), dagger.internal.b.a(this.J), dagger.internal.b.a(this.K));
    }

    public final in.swiggy.android.tejas.feature.listing.i O() {
        in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0 p0VarI0 = i0();
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.i iVar = new in.swiggy.android.tejas.feature.dineout.restaurantcollection.i(k(), new in.swiggy.android.tejas.feature.dineout.restaurantcollection.j(new DimensionTransformer()));
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.k kVarK = k();
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.l lVar = new in.swiggy.android.tejas.feature.dineout.restaurantcollection.l(m(), j(), new in.swiggy.android.tejas.feature.dineout.restaurantcollection.j(new DimensionTransformer()));
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.d dVar = new in.swiggy.android.tejas.feature.dineout.restaurantcollection.d(j());
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.t tVarN = n();
        dagger.internal.e eVar = this.f40075g;
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.r rVar = new in.swiggy.android.tejas.feature.dineout.restaurantcollection.r(tVarN, (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.feature.listing.collection.transformers.c cVar = new in.swiggy.android.tejas.feature.listing.collection.transformers.c((in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0 p0VarI1 = i0();
        dagger.internal.e eVar2 = this.f40074f;
        in.swiggy.android.tejas.feature.listing.collection.transformers.f fVar = new in.swiggy.android.tejas.feature.listing.collection.transformers.f(cVar, p0VarI1, new in.swiggy.android.tejas.feature.listing.collection.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), new in.swiggy.android.tejas.feature.listing.collection.transformers.e(M()));
        in.swiggy.android.tejas.feature.listing.collection.transformers.g gVar = new in.swiggy.android.tejas.feature.listing.collection.transformers.g(new in.swiggy.android.tejas.feature.listing.collection.transformers.j((in.swiggy.android.tejas.commons.transformers.c) eVar.get()), i0(), new in.swiggy.android.tejas.feature.listing.collection.transformers.i((in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), e0(), new in.swiggy.android.tejas.feature.listing.collection.transformers.e(M()));
        in.swiggy.android.tejas.feature.listing.rig.transformer.b bVarE0 = e0();
        in.swiggy.android.tejas.feature.listing.restaurantcollection.transformer.b bVar = new in.swiggy.android.tejas.feature.listing.restaurantcollection.transformer.b(new in.swiggy.android.tejas.feature.listing.restaurantcollection.transformer.a(e0(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), M()));
        in.swiggy.android.tejas.feature.listing.navigation.transformers.b bVar2 = new in.swiggy.android.tejas.feature.listing.navigation.transformers.b(o0(), new in.swiggy.android.tejas.feature.listing.navigation.transformers.a((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new in.swiggy.android.tejas.feature.listing.marketplace.transformer.a()));
        TabsEntityTransformer tabsEntityTransformer = new TabsEntityTransformer(o0(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.feature.listing.cta.transformer.a aVar = new in.swiggy.android.tejas.feature.listing.cta.transformer.a((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), f());
        in.swiggy.android.tejas.feature.listing.dish.transformer.j jVarY = Y();
        in.swiggy.android.tejas.feature.listing.label.transformer.d dVarM = M();
        dagger.a aVarA = dagger.internal.b.a(this.u);
        dagger.internal.e eVar3 = this.x;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = (in.swiggy.android.tejas.commons.transformers.c) eVar3.get();
        dagger.internal.e eVar4 = this.y;
        in.swiggy.android.tejas.feature.listing.collection.transformers.d dVar2 = new in.swiggy.android.tejas.feature.listing.collection.transformers.d(aVarA, cVar2, (in.swiggy.android.tejas.commons.transformers.c) eVar4.get(), i0(), Y());
        in.swiggy.android.tejas.feature.listing.grid.transformer.v2.e0 e0Var = new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.e0(new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.g0(), z());
        dagger.internal.e eVar5 = this.n;
        in.swiggy.android.tejas.commons.transformers.c cVar3 = (in.swiggy.android.tejas.commons.transformers.c) eVar5.get();
        dagger.internal.e eVar6 = this.z;
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.u uVar = new in.swiggy.android.tejas.feature.dineout.restaurantcollection.u(cVar3, (in.swiggy.android.tejas.commons.transformers.c) eVar6.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), m(), new in.swiggy.android.tejas.feature.dineout.restaurantcollection.j(new DimensionTransformer()));
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.i iVar2 = new in.swiggy.android.tejas.feature.dineout.restaurantcollection.i(k(), new in.swiggy.android.tejas.feature.dineout.restaurantcollection.j(new DimensionTransformer()));
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.k kVarK2 = k();
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.l lVar2 = new in.swiggy.android.tejas.feature.dineout.restaurantcollection.l(m(), j(), new in.swiggy.android.tejas.feature.dineout.restaurantcollection.j(new DimensionTransformer()));
        dagger.internal.e eVar7 = this.w;
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.h hVar = new in.swiggy.android.tejas.feature.dineout.restaurantcollection.h(uVar, iVar2, kVarK2, lVar2, (in.swiggy.android.tejas.commons.transformers.c) eVar7.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar6.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.feature.listing.recentsearch.transformer.b bVar3 = new in.swiggy.android.tejas.feature.listing.recentsearch.transformer.b(new in.swiggy.android.tejas.feature.listing.recentsearch.transformer.c(new in.swiggy.android.tejas.feature.listing.recentsearch.transformer.a((in.swiggy.android.tejas.commons.transformers.c) eVar2.get())));
        in.swiggy.android.tejas.feature.menu.carousel.transformer.b bVar4 = new in.swiggy.android.tejas.feature.menu.carousel.transformer.b(new in.swiggy.android.tejas.feature.menu.carousel.transformer.a(Y()));
        in.swiggy.android.tejas.commons.transformers.c cVar4 = (in.swiggy.android.tejas.commons.transformers.c) eVar3.get();
        in.swiggy.android.tejas.commons.transformers.c cVar5 = (in.swiggy.android.tejas.commons.transformers.c) eVar4.get();
        in.swiggy.android.tejas.feature.menu.restaddress.transformer.a aVar2 = new in.swiggy.android.tejas.feature.menu.restaddress.transformer.a();
        in.swiggy.android.tejas.feature.menu.restlicense.transformer.a aVar3 = new in.swiggy.android.tejas.feature.menu.restlicense.transformer.a(new in.swiggy.android.tejas.feature.listing.restaurant.transformer.g1());
        in.swiggy.android.tejas.feature.listing.searchbar.transformer.a aVar4 = new in.swiggy.android.tejas.feature.listing.searchbar.transformer.a(new in.swiggy.android.tejas.feature.listing.searchbar.transformer.b(h()));
        in.swiggy.android.tejas.feature.listing.sharebutton.transformer.b bVar5 = new in.swiggy.android.tejas.feature.listing.sharebutton.transformer.b(new in.swiggy.android.tejas.feature.listing.sharebutton.transformer.c(h()));
        in.swiggy.android.tejas.feature.listing.removefilter.transformers.a aVar5 = new in.swiggy.android.tejas.feature.listing.removefilter.transformers.a(new in.swiggy.android.tejas.feature.listing.removefilter.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar.get()));
        in.swiggy.android.tejas.feature.menu.reorder.transformer.a aVar6 = new in.swiggy.android.tejas.feature.menu.reorder.transformer.a(Y());
        in.swiggy.android.tejas.feature.menu.filter.transformer.a aVar7 = new in.swiggy.android.tejas.feature.menu.filter.transformer.a(new in.swiggy.android.tejas.feature.listing.restaurant.transformer.m0(new in.swiggy.android.tejas.feature.listing.restaurant.transformer.s0(), new in.swiggy.android.tejas.feature.listing.restaurant.transformer.a1()), new in.swiggy.android.tejas.feature.menu.vegfilter.transformer.d(new in.swiggy.android.tejas.feature.menu.vegfilter.transformer.a()), new in.swiggy.android.tejas.feature.menu.vegfilter.transformer.b(new in.swiggy.android.tejas.feature.menu.vegfilter.transformer.c()));
        in.swiggy.android.tejas.feature.menu.freebieItem.transformer.a aVar8 = new in.swiggy.android.tejas.feature.menu.freebieItem.transformer.a(new in.swiggy.android.tejas.feature.menu.freebieItem.transformer.b(new in.swiggy.android.tejas.generic.a()), Y());
        in.swiggy.android.tejas.feature.listing.facets.transformer.e eVar8 = new in.swiggy.android.tejas.feature.listing.facets.transformer.e(t());
        in.swiggy.android.tejas.feature.listing.facets.transformer.h hVar2 = new in.swiggy.android.tejas.feature.listing.facets.transformer.h(t(), new in.swiggy.android.tejas.feature.listing.facets.transformer.i((in.swiggy.android.tejas.commons.transformers.c) eVar.get()), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.feature.listing.pageheader.transformer.a aVar9 = new in.swiggy.android.tejas.feature.listing.pageheader.transformer.a((in.swiggy.android.tejas.commons.transformers.c) eVar6.get());
        dagger.internal.e eVar9 = this.f40073e;
        in.swiggy.android.tejas.feature.listing.didyoumean.transformers.a aVar10 = new in.swiggy.android.tejas.feature.listing.didyoumean.transformers.a(new in.swiggy.android.tejas.feature.listing.didyoumean.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar9.get()), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.feature.restaurant.transformer.b bVar6 = new in.swiggy.android.tejas.feature.restaurant.transformer.b((in.swiggy.android.tejas.commons.transformers.c) eVar2.get());
        in.swiggy.android.tejas.feature.listing.presearchquery.transformer.b bVar7 = new in.swiggy.android.tejas.feature.listing.presearchquery.transformer.b(new in.swiggy.android.tejas.feature.listing.presearchquery.transformer.c(new in.swiggy.android.tejas.feature.listing.presearchquery.transformer.a((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get()), (in.swiggy.android.tejas.commons.transformers.c) eVar.get()));
        in.swiggy.android.tejas.feature.listing.aisuggestions.transformer.a aVar11 = new in.swiggy.android.tejas.feature.listing.aisuggestions.transformer.a(M(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.feature.listing.redirect.transformer.a aVar12 = new in.swiggy.android.tejas.feature.listing.redirect.transformer.a(new in.swiggy.android.tejas.feature.listing.redirect.transformer.b((in.swiggy.android.tejas.commons.transformers.c) eVar2.get()));
        in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer.b bVar8 = new in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer.b(dagger.internal.b.a(this.t));
        in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer.a aVar13 = new in.swiggy.android.tejas.feature.listing.mastheadsearch.transformer.a(new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.e0(new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.g0(), z()), new in.swiggy.android.tejas.feature.listing.searchbar.transformer.a(new in.swiggy.android.tejas.feature.listing.searchbar.transformer.b(h())));
        in.swiggy.android.tejas.feature.listing.facets.transformer.g gVarH = H();
        in.swiggy.android.tejas.feature.restaurant.transformer.k kVar = new in.swiggy.android.tejas.feature.restaurant.transformer.k(new in.swiggy.android.tejas.feature.restaurant.transformer.o(new in.swiggy.android.tejas.feature.restaurant.transformer.p((in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), new in.swiggy.android.tejas.feature.restaurant.transformer.n(new in.swiggy.android.tejas.feature.restaurant.transformer.q()), new in.swiggy.android.tejas.feature.restaurant.transformer.i()));
        in.swiggy.android.tejas.feature.restaurant.transformer.j jVar = new in.swiggy.android.tejas.feature.restaurant.transformer.j();
        in.swiggy.android.tejas.feature.restaurant.transformer.l lVar3 = new in.swiggy.android.tejas.feature.restaurant.transformer.l((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), new in.swiggy.android.tejas.feature.restaurant.transformer.m());
        in.swiggy.android.tejas.feature.listing.restaurant.transformer.h1 h1Var = new in.swiggy.android.tejas.feature.listing.restaurant.transformer.h1(new in.swiggy.android.tejas.feature.listing.restaurant.transformer.i1());
        in.swiggy.android.tejas.feature.listing.faq.transformer.b bVar9 = new in.swiggy.android.tejas.feature.listing.faq.transformer.b(new in.swiggy.android.tejas.feature.listing.faq.transformer.a((in.swiggy.android.tejas.commons.transformers.c) eVar2.get()));
        dagger.internal.e eVar10 = this.f40076h;
        in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.c cVar6 = new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.c((in.swiggy.android.tejas.feature.listing.accessibility.transformers.a) eVar10.get(), T(), new AnalyticsTransformer(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a(), new FontTransformer(), f(), new in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.b(new DimensionTransformer()), new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.d(), r());
        in.swiggy.android.tejas.feature.listing.fliptext.transformer.a aVar14 = new in.swiggy.android.tejas.feature.listing.fliptext.transformer.a();
        in.swiggy.android.tejas.feature.home.grid.transformers.fliptext.a aVar15 = new in.swiggy.android.tejas.feature.home.grid.transformers.fliptext.a(new in.swiggy.android.tejas.feature.home.grid.transformers.fliptext.b((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get());
        in.swiggy.android.tejas.feature.listing.unserviceability.transformers.a aVar16 = new in.swiggy.android.tejas.feature.listing.unserviceability.transformers.a();
        in.swiggy.android.tejas.feature.listing.instamart.transformers.d dVar3 = new in.swiggy.android.tejas.feature.listing.instamart.transformers.d(new in.swiggy.android.tejas.feature.listing.instamart.transformers.k(new in.swiggy.android.tejas.feature.listing.instamart.transformers.g(new in.swiggy.android.tejas.feature.listing.instamart.transformers.f()), new in.swiggy.android.tejas.feature.listing.instamart.transformers.e(), new in.swiggy.android.tejas.feature.listing.instamart.transformers.a(), new in.swiggy.android.tejas.feature.listing.instamart.transformers.b(), new in.swiggy.android.tejas.feature.listing.instamart.transformers.c(), new in.swiggy.android.tejas.feature.listing.instamart.transformers.h()), new in.swiggy.android.tejas.feature.listing.instamart.transformers.j(new in.swiggy.android.tejas.feature.listing.instamart.transformers.i()));
        in.swiggy.android.tejas.feature.listing.instamartheader.transformers.a aVar17 = new in.swiggy.android.tejas.feature.listing.instamartheader.transformers.a(h());
        in.swiggy.android.tejas.feature.listing.collection.transformers.e eVar11 = new in.swiggy.android.tejas.feature.listing.collection.transformers.e(M());
        dagger.internal.e eVar12 = this.r;
        in.swiggy.android.tejas.commons.transformers.c cVar7 = (in.swiggy.android.tejas.commons.transformers.c) eVar12.get();
        in.swiggy.android.tejas.commons.transformers.c cVar8 = (in.swiggy.android.tejas.commons.transformers.c) eVar.get();
        dagger.internal.e eVar13 = this.f40080l;
        in.swiggy.android.tejas.feature.menu.crossSell.transformer.a aVar18 = new in.swiggy.android.tejas.feature.menu.crossSell.transformer.a(new in.swiggy.android.tejas.feature.menu.crossSell.transformer.b(cVar7, cVar8, (in.swiggy.android.tejas.commons.transformers.c) eVar13.get()), r0());
        in.swiggy.android.tejas.feature.menu.cartreject.transformer.a aVar19 = new in.swiggy.android.tejas.feature.menu.cartreject.transformer.a(new in.swiggy.android.tejas.feature.menu.orderability.transformer.b(new in.swiggy.android.tejas.feature.menu.orderability.transformer.c(), new in.swiggy.android.tejas.feature.menu.orderability.transformer.a()), new in.swiggy.android.tejas.feature.menu.cartreject.transformer.b(new in.swiggy.android.tejas.feature.menu.orderability.transformer.c()));
        in.swiggy.android.tejas.feature.listing.searchbarhint.transformer.b bVar10 = new in.swiggy.android.tejas.feature.listing.searchbarhint.transformer.b(new in.swiggy.android.tejas.feature.listing.searchbarhint.transformer.a(new in.swiggy.android.tejas.feature.listing.searchbarhint.transformer.c()));
        in.swiggy.android.tejas.feature.restaurant.transformer.c cVar9 = new in.swiggy.android.tejas.feature.restaurant.transformer.c();
        in.swiggy.android.tejas.feature.listing.timernudge.transformer.b bVar11 = new in.swiggy.android.tejas.feature.listing.timernudge.transformer.b(new in.swiggy.android.tejas.feature.listing.timernudge.transformer.c(q0(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.e(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.d(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.c(), new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.f()), g(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.b(), (in.swiggy.android.tejas.commons.transformers.c) this.f40081m.get(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.g()), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.g gVarF0 = f0();
        in.swiggy.android.tejas.feature.listing.grid.transformer.v2.c0 c0VarG = G();
        in.swiggy.android.tejas.feature.listing.grid.transformer.v2.media.b bVarE = E();
        in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0 p0VarI2 = i0();
        in.swiggy.android.tejas.feature.home.transformers.stackedwidgets.c cVar10 = new in.swiggy.android.tejas.feature.home.transformers.stackedwidgets.c(new in.swiggy.android.tejas.feature.home.transformers.stackedwidgets.d(c0VarG, bVarE, new in.swiggy.android.tejas.feature.home.grid.transformers.favourites.b((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), u(), p0VarI2), y(), new StackedWidgetDinersoneRestaurantsTransformer(new StackedWidgetDinersoneRestaurantTransformer(new StackedWidgetDinersoneRestaurantInfoTransformer(new RatingTransformer(), X(), new StackedWidgetLocationInfoTransformer(new StackedWidgetCityTransformer()), new StackedWidgetOfferInfoV3Transformer(new StackedWidgetLogoCtxTransformer(), new StackedWidgetOfferPresentationV2Transformer((in.swiggy.android.tejas.commons.transformers.c) eVar9.get())), new in.swiggy.android.tejas.feature.listing.restaurant.transformer.s0(), new in.swiggy.android.tejas.feature.listing.restaurant.transformer.x0(r()), new StackedWidgetVendorHighlightsTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar9.get()), (in.swiggy.android.tejas.commons.transformers.c) eVar10.get(), p0()), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), u()), I(), o(), h(), new SeparatorConfigTransformer(), d0(), J(), new GridSkuCollectionsSectionTransformer(k0(), u(), new VendorInfoTransformer(r0(), new RatingTransformer(), h())), new DynamicCardTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a(), I(), E()), l()), C(), (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.x) eVar7.get(), o0(), new GridThemeTransformer(), new SeparatorConfigTransformer(), new in.swiggy.android.tejas.feature.home.transformers.e(), (in.swiggy.android.tejas.commons.transformers.c) this.s.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new ContainerStyleTransformer(), new AutoscrollTransformer(new AutoscrollTypeTransformer()), new in.swiggy.android.tejas.feature.home.transformers.stackedwidgets.a(), new DimensionTransformer());
        in.swiggy.android.tejas.feature.home.transformers.staggeredgrid.e eVarM0 = m0();
        in.swiggy.android.tejas.feature.events.grid.transformers.c cVar11 = new in.swiggy.android.tejas.feature.events.grid.transformers.c(new in.swiggy.android.transformersPlugin.feature.events.grid.transformers.a(s(), (in.swiggy.android.tejas.commons.transformers.c) eVar7.get(), new in.swiggy.android.tejas.feature.events.grid.transformers.b(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new in.swiggy.android.tejas.feature.container.transformers.a()), (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.x) eVar7.get());
        in.swiggy.android.tejas.commons.transformers.c cVar12 = (in.swiggy.android.tejas.commons.transformers.c) eVar12.get();
        in.swiggy.android.tejas.commons.transformers.c cVar13 = (in.swiggy.android.tejas.commons.transformers.c) eVar13.get();
        in.swiggy.android.tejas.commons.transformers.c cVar14 = (in.swiggy.android.tejas.commons.transformers.c) eVar.get();
        in.swiggy.android.tejas.commons.transformers.c cVar15 = (in.swiggy.android.tejas.commons.transformers.c) eVar2.get();
        in.swiggy.android.tejas.feature.listing.rig.transformer.headerAction.b bVar12 = new in.swiggy.android.tejas.feature.listing.rig.transformer.headerAction.b(new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.f());
        dagger.internal.e eVar14 = this.f40078j;
        in.swiggy.android.tejas.feature.listing.rdg.transformer.a aVar20 = new in.swiggy.android.tejas.feature.listing.rdg.transformer.a(new in.swiggy.android.tejas.feature.listing.rdg.transformer.b(cVar12, cVar13, cVar14, cVar15, new in.swiggy.android.tejas.feature.listing.rig.transformer.headerAction.a(bVar12, (in.swiggy.android.tejas.commons.transformers.c) eVar14.get())));
        in.swiggy.android.tejas.feature.menuprogressbar.transformer.c cVar16 = new in.swiggy.android.tejas.feature.menuprogressbar.transformer.c(new in.swiggy.android.tejas.feature.menuprogressbar.transformer.a(new in.swiggy.android.tejas.feature.menuprogressbar.transformer.b()));
        in.swiggy.android.tejas.feature.egregiouscart.transformer.d dVar4 = new in.swiggy.android.tejas.feature.egregiouscart.transformer.d(new in.swiggy.android.tejas.feature.egregiouscart.transformer.e(new in.swiggy.android.tejas.feature.egregiouscart.transformer.b(new in.swiggy.android.tejas.feature.egregiouscart.transformer.a(), new in.swiggy.android.tejas.feature.egregiouscart.transformer.c()), new in.swiggy.android.tejas.feature.egregiouscart.transformer.f(T())));
        in.swiggy.android.tejas.commons.transformers.c cVar17 = (in.swiggy.android.tejas.commons.transformers.c) eVar2.get();
        in.swiggy.android.tejas.feature.calendar.transformer.a aVar21 = new in.swiggy.android.tejas.feature.calendar.transformer.a((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), new in.swiggy.android.tejas.feature.calendar.transformer.b());
        in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.d dVarG0 = g0();
        in.swiggy.android.tejas.commons.transformers.c cVar18 = (in.swiggy.android.tejas.commons.transformers.c) eVar.get();
        in.swiggy.android.tejas.feature.listing.grid.transformer.v2.h0 h0VarL0 = l0();
        dagger.internal.e eVar15 = this.f40077i;
        in.swiggy.android.tejas.feature.listing.collection.transformers.k kVar2 = new in.swiggy.android.tejas.feature.listing.collection.transformers.k(cVar17, aVar21, new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.media.a(dVarG0, cVar18, h0VarL0, (in.swiggy.android.tejas.commons.transformers.c) eVar15.get(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.f(), W(), new in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a()));
        in.swiggy.android.tejas.feature.listing.fyibanner.transformer.a aVarW = w();
        in.swiggy.android.tejas.feature.search.suggestions.transformers.g gVar2 = new in.swiggy.android.tejas.feature.search.suggestions.transformers.g(x(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.feature.search.suggestionnudge.transformers.a aVar22 = new in.swiggy.android.tejas.feature.search.suggestionnudge.transformers.a(new in.swiggy.android.tejas.feature.search.suggestionnudge.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get()));
        in.swiggy.android.tejas.feature.search.suggestionstooltip.transformers.a aVar23 = new in.swiggy.android.tejas.feature.search.suggestionstooltip.transformers.a(new in.swiggy.android.tejas.feature.search.suggestionstooltip.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get()));
        in.swiggy.android.tejas.feature.listing.habitforming.transformers.h hVar3 = new in.swiggy.android.tejas.feature.listing.habitforming.transformers.h(new in.swiggy.android.tejas.feature.listing.habitforming.transformers.g(new in.swiggy.android.tejas.feature.listing.habitforming.transformers.f(), new in.swiggy.android.tejas.feature.listing.habitforming.transformers.a(), new in.swiggy.android.tejas.feature.listing.habitforming.transformers.c((in.swiggy.android.tejas.commons.transformers.c) eVar2.get())), new in.swiggy.android.tejas.feature.listing.habitforming.transformers.c((in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), new in.swiggy.android.tejas.feature.listing.habitforming.transformers.b(), new in.swiggy.android.tejas.feature.listing.habitforming.transformers.d());
        in.swiggy.android.tejas.feature.restaurant.transformer.a aVar24 = new in.swiggy.android.tejas.feature.restaurant.transformer.a(new in.swiggy.android.tejas.feature.restaurant.transformer.h());
        in.swiggy.android.tejas.feature.menu.virtualcombos.tranformer.b bVar13 = new in.swiggy.android.tejas.feature.menu.virtualcombos.tranformer.b(new in.swiggy.android.tejas.feature.menu.virtualcombos.tranformer.a((in.swiggy.android.tejas.commons.transformers.c) eVar12.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar13.get()), B(), (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.x) eVar7.get(), u());
        in.swiggy.android.tejas.feature.irctc.transformer.d dVar5 = new in.swiggy.android.tejas.feature.irctc.transformer.d(new in.swiggy.android.tejas.feature.irctc.transformer.c(new in.swiggy.android.tejas.feature.irctc.transformer.a(), new in.swiggy.android.tejas.feature.irctc.transformer.b((in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), new in.swiggy.android.tejas.feature.irctc.transformer.g(new in.swiggy.android.tejas.feature.irctc.transformer.e(), new in.swiggy.android.tejas.feature.irctc.transformer.f())));
        in.swiggy.android.tejas.feature.discovery.d dVar6 = new in.swiggy.android.tejas.feature.discovery.d(Y(), i0(), new in.swiggy.android.tejas.feature.discovery.guidedshopping.transformer.a(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a());
        in.swiggy.android.tejas.feature.home.transformers.progressivebanner.c cVar19 = new in.swiggy.android.tejas.feature.home.transformers.progressivebanner.c((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar15.get(), new in.swiggy.android.tejas.feature.home.transformers.progressivebanner.a(), (in.swiggy.android.tejas.commons.transformers.c) eVar10.get());
        TextBannerEntityTransformer textBannerEntityTransformer = new TextBannerEntityTransformer(new TextBannerTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar10.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar9.get(), new AnalyticsTransformer()));
        dagger.a aVarA2 = dagger.internal.b.a(this.E);
        CrossSellItemsTransformer crossSellItemsTransformer = new CrossSellItemsTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), K(), (in.swiggy.android.tejas.commons.transformers.c) eVar7.get(), new InstamartItemsViewTypeTransformer());
        in.swiggy.android.tejas.im.inlinebanner.trasnformers.a aVar25 = new in.swiggy.android.tejas.im.inlinebanner.trasnformers.a((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), K(), new InstamartItemsViewTypeTransformer(), (in.swiggy.android.tejas.commons.transformers.c) eVar7.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar6.get(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a());
        in.swiggy.android.tejas.im.featuredproducts.f fVar2 = new in.swiggy.android.tejas.im.featuredproducts.f(K(), new in.swiggy.android.tejas.commons.gradient.d(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), p());
        in.swiggy.android.tejas.im.stackedDiscovery.c cVar20 = new in.swiggy.android.tejas.im.stackedDiscovery.c((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new in.swiggy.android.tejas.im.stackedDiscovery.b((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), I(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), new in.swiggy.android.tejas.im.stackedDiscovery.a(T(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.b()), (in.swiggy.android.tejas.commons.transformers.c) eVar6.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar7.get());
        in.swiggy.android.tejas.instamart.inlineFilters.a aVar26 = new in.swiggy.android.tejas.instamart.inlineFilters.a((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), t(), (in.swiggy.android.tejas.commons.transformers.c) eVar6.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar7.get(), new in.swiggy.android.tejas.feature.listing.facets.transformer.i((in.swiggy.android.tejas.commons.transformers.c) eVar.get()));
        dagger.a aVarA3 = dagger.internal.b.a(this.F);
        in.swiggy.android.tejas.feature.instamart.pathways.transformer.e eVar16 = new in.swiggy.android.tejas.feature.instamart.pathways.transformer.e(new in.swiggy.android.tejas.feature.instamart.pathways.transformer.b((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new in.swiggy.android.tejas.feature.instamart.pathways.transformer.d((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), j0()), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), T(), new in.swiggy.android.tejas.feature.themeDrop.a(new GridThemeTransformer(), (in.swiggy.android.tejas.commons.transformers.c) eVar15.get(), new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.i())));
        in.swiggy.android.tejas.feature.listing.splitcard.transformer.b bVar14 = new in.swiggy.android.tejas.feature.listing.splitcard.transformer.b();
        IMFeedbackWidgetTransformer iMFeedbackWidgetTransformer = new IMFeedbackWidgetTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        RetryFeedbackWidgetTransformer retryFeedbackWidgetTransformer = new RetryFeedbackWidgetTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new in.swiggy.android.tejas.feature.listing.presearchquery.transformer.a((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get()));
        in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.b bVar15 = new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.b((in.swiggy.android.tejas.commons.transformers.c) eVar15.get(), new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.d(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), j0());
        in.swiggy.android.tejas.feature.restaurant.transformer.d dVar7 = new in.swiggy.android.tejas.feature.restaurant.transformer.d(new in.swiggy.android.tejas.feature.listing.media.a(new in.swiggy.android.tejas.feature.home.transformers.multicreative.a()), new in.swiggy.android.tejas.feature.restaurant.transformer.s((in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), new GridThemeTransformer(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), new in.swiggy.android.tejas.feature.restaurant.transformer.f(new in.swiggy.android.tejas.feature.listing.media.a(new in.swiggy.android.tejas.feature.home.transformers.multicreative.a()), new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.e((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.d(new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.f(), new FontTransformer())), (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.x) eVar7.get(), y0()), new in.swiggy.android.tejas.commons.gradient.d(), new in.swiggy.android.tejas.feature.restaurant.transformer.r((in.swiggy.android.tejas.commons.transformers.c) eVar9.get()));
        MediaCardEntityTransformer mediaCardEntityTransformerV = V();
        TextInfoWidgetEntityTransformer textInfoWidgetEntityTransformer = new TextInfoWidgetEntityTransformer(new TextInfoWidgetTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar14.get(), new in.swiggy.android.tejas.feature.events.grid.transformers.f((in.swiggy.android.tejas.commons.transformers.c) eVar14.get()), new GridThemeTransformer(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), b(), new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.f()), new ScrollAnchorTransformer());
        MenuImagesEntityTransformer menuImagesEntityTransformer = new MenuImagesEntityTransformer(new MediaImagesTransformer(V(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new GridThemeTransformer(), f(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), new ScrollAnchorTransformer());
        OutOfStockTransformer outOfStockTransformer = new OutOfStockTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), K(), new InstamartItemsViewTypeTransformer(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a());
        ItemsClusterCardTransformer itemsClusterCardTransformerL = L();
        ClusterCardContainerTransformer clusterCardContainerTransformer = new ClusterCardContainerTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar7.get(), (in.swiggy.android.tejas.commons.transformers.c) this.q.get(), new in.swiggy.android.tejas.feature.listing.pagination.transformer.a(), c());
        ClusterCardTransformer clusterCardTransformerC = c();
        InfoWidgetTransformer infoWidgetTransformer = new InfoWidgetTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.b());
        GalleryEntityTransformer galleryEntityTransformer = new GalleryEntityTransformer(new GalleryTransformer(V()));
        in.swiggy.android.tejas.feature.trackv4.c cVar21 = new in.swiggy.android.tejas.feature.trackv4.c();
        TabEntityTransformer tabEntityTransformerO0 = o0();
        dagger.internal.e eVar17 = this.v;
        in.swiggy.android.tejas.dinersone.feature.dineout.pagesection.a aVar27 = new in.swiggy.android.tejas.dinersone.feature.dineout.pagesection.a(tabEntityTransformerO0, (in.swiggy.android.tejas.commons.transformers.c) eVar17.get(), new SeparatorConfigTransformer(), new ContainerStyleTransformer(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.commons.feature.reels.b bVar16 = new in.swiggy.android.tejas.commons.feature.reels.b(new in.swiggy.android.tejas.commons.feature.reels.c((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get()));
        in.swiggy.android.tejas.feature.reels.food.a aVarV = v();
        in.swiggy.android.tejas.feature.menu.header.transformer.a aVar28 = new in.swiggy.android.tejas.feature.menu.header.transformer.a(i0(), D(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.e(new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.m0(s0()), new in.swiggy.android.tejas.feature.listing.media.a(new in.swiggy.android.tejas.feature.home.transformers.multicreative.a()), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), new in.swiggy.android.tejas.commons.gradient.d()), new in.swiggy.android.tejas.feature.menu.header.transformer.d());
        in.swiggy.android.tejas.feature.listing.trackImmersiveAds.d dVar8 = new in.swiggy.android.tejas.feature.listing.trackImmersiveAds.d(new in.swiggy.android.tejas.feature.listing.trackImmersiveAds.e(g0(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), w0(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), new in.swiggy.android.tejas.feature.dynamicwidget.transformer.b()));
        in.swiggy.android.tejas.feature.events.ticketPurchase.transformers.i iVar3 = new in.swiggy.android.tejas.feature.events.ticketPurchase.transformers.i(new in.swiggy.android.tejas.feature.events.ticketPurchase.transformers.j(new in.swiggy.android.tejas.feature.events.ticketPurchase.transformers.d(new in.swiggy.android.tejas.feature.events.ticketPurchase.transformers.e((in.swiggy.android.tejas.commons.transformers.c) eVar14.get()), new in.swiggy.android.tejas.feature.events.ticketPurchase.transformers.c((in.swiggy.android.tejas.commons.transformers.c) eVar14.get()), new in.swiggy.android.tejas.feature.events.ticketPurchase.transformers.a((in.swiggy.android.tejas.commons.transformers.c) eVar14.get()), new in.swiggy.android.tejas.feature.events.ticketPurchase.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar14.get()), new in.swiggy.android.tejas.feature.events.ticketPurchase.transformers.h((in.swiggy.android.tejas.commons.transformers.c) eVar14.get()), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get())));
        in.swiggy.android.tejas.feature.events.ticketPurchase.transformers.f fVar3 = new in.swiggy.android.tejas.feature.events.ticketPurchase.transformers.f(new in.swiggy.android.tejas.feature.events.ticketPurchase.transformers.g(M(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get()));
        ActionCardTransformer actionCardTransformer = new ActionCardTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        TabularCardTransformer tabularCardTransformer = new TabularCardTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        InfoCardTransformer infoCardTransformer = new InfoCardTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        AnimatedCarouselCardTransformer animatedCarouselCardTransformer = new AnimatedCarouselCardTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar6.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar7.get(), f(), e(), p(), v(), U(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.print.transformers.b bVar17 = new in.swiggy.android.tejas.print.transformers.b(new in.swiggy.android.tejas.print.transformers.c());
        in.swiggy.android.tejas.print.transformers.a aVar29 = new in.swiggy.android.tejas.print.transformers.a();
        in.swiggy.android.tejas.feature.bot.transformers.a aVar30 = new in.swiggy.android.tejas.feature.bot.transformers.a(M());
        in.swiggy.android.tejas.feature.bot.transformers.b bVar18 = new in.swiggy.android.tejas.feature.bot.transformers.b((in.swiggy.android.tejas.commons.transformers.c) this.G.get(), new in.swiggy.android.tejas.feature.bot.transformers.d());
        in.swiggy.android.tejas.feature.scenefloatingwidget.transformer.d dVar9 = new in.swiggy.android.tejas.feature.scenefloatingwidget.transformer.d(f(), new in.swiggy.android.tejas.feature.scenefloatingwidget.transformer.b(), new in.swiggy.android.tejas.feature.scenefloatingwidget.transformer.a(), new in.swiggy.android.tejas.feature.scenefloatingwidget.transformer.c((in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), (in.swiggy.android.tejas.commons.transformers.c) eVar10.get(), new AnalyticsTransformer());
        AIReviewSummaryTransformer aIReviewSummaryTransformer = new AIReviewSummaryTransformer(V(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), new in.swiggy.android.tejas.commons.gradient.d(), new in.swiggy.android.tejas.feature.home.transformers.multicreative.a(), new ScrollAnchorTransformer());
        BalanceSummaryWidgetEntityTransformer balanceSummaryWidgetEntityTransformer = new BalanceSummaryWidgetEntityTransformer(new BalanceSummaryWidgetTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar14.get(), new ContentBlockV2Transformer(r0(), h(), X(), r()), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.g(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get()));
        in.swiggy.android.tejas.commons.transformers.c cVar22 = (in.swiggy.android.tejas.commons.transformers.c) eVar5.get();
        in.swiggy.android.tejas.feature.floatingprogressbutton.transformer.a aVar31 = new in.swiggy.android.tejas.feature.floatingprogressbutton.transformer.a(new in.swiggy.android.tejas.feature.events.grid.transformers.d(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), new in.swiggy.android.tejas.feature.events.grid.transformers.a(new in.swiggy.android.tejas.commons.gradient.d()), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), f(), r0());
        in.swiggy.android.tejas.feature.listing.sharebutton.transformer.a aVar32 = new in.swiggy.android.tejas.feature.listing.sharebutton.transformer.a(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.b(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.d(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.e(r0(), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.b(), q()), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), new in.swiggy.android.tejas.feature.home.transformers.e()));
        in.swiggy.android.tejas.feature.home.transformers.pageconfig.eventtriggercta.a aVar33 = new in.swiggy.android.tejas.feature.home.transformers.pageconfig.eventtriggercta.a(new in.swiggy.android.tejas.feature.home.transformers.pageconfig.eventtriggercta.b(new in.swiggy.android.tejas.commons.gradient.d(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get()));
        in.swiggy.android.tejas.feature.listing.toolbaritem.transformer.a aVar34 = new in.swiggy.android.tejas.feature.listing.toolbaritem.transformer.a(new in.swiggy.android.tejas.feature.listing.toolbaritem.transformer.d((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get()));
        in.swiggy.android.tejas.feature.listing.toolbaritem.transformer.b bVar19 = new in.swiggy.android.tejas.feature.listing.toolbaritem.transformer.b(new in.swiggy.android.tejas.feature.listing.toolbaritem.transformer.c(new in.swiggy.android.tejas.feature.listing.toolbaritem.transformer.d((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get())));
        ItemWidgetTransformer itemWidgetTransformer = new ItemWidgetTransformer(K(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.commons.transformers.c cVar23 = (in.swiggy.android.tejas.commons.transformers.c) this.A.get();
        BookingDataTransformer bookingDataTransformer = new BookingDataTransformer(new DealTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), r0(), a0()), (in.swiggy.android.tejas.commons.transformers.c) eVar6.get());
        RxShortInfoEntityTransformer rxShortInfoEntityTransformer = new RxShortInfoEntityTransformer(new RxShortInfoTransformer());
        TicketDetailEntityTransformer ticketDetailEntityTransformer = new TicketDetailEntityTransformer(t0());
        CombinedInventoryEntityTransformer combinedInventoryEntityTransformerD = d();
        PayBillRestaurantInfoEntityTransformer payBillRestaurantInfoEntityTransformer = new PayBillRestaurantInfoEntityTransformer(r0(), new RestaurantBackgroundTransformer(new DimensionTransformer()), new RestaurantDistanceTransformer(r0()), R());
        in.swiggy.android.tejas.commons.transformers.g gVarR0 = r0();
        ContainerAnimationTransformer containerAnimationTransformerE = e();
        in.swiggy.android.tejas.commons.transformers.g gVarR1 = r0();
        in.swiggy.android.tejas.commons.transformers.g gVarR2 = r0();
        LogoCtxTransformer logoCtxTransformerS = S();
        OfferTimerTransformer offerTimerTransformer = new OfferTimerTransformer(new in.swiggy.android.tejas.feature.dineout.restaurant.transformers.a((in.swiggy.android.tejas.commons.transformers.c) eVar14.get()));
        dagger.internal.e eVar18 = this.H;
        t2 t2Var = new t2(cVar23, bookingDataTransformer, rxShortInfoEntityTransformer, ticketDetailEntityTransformer, combinedInventoryEntityTransformerD, payBillRestaurantInfoEntityTransformer, new PayBillRestaurantOffersEntityTransformer(gVarR0, containerAnimationTransformerE, new PayBillRestaurantOffersListTransformer(gVarR1, new PayBillRestaurantOffersTransformer(gVarR2, logoCtxTransformerS, offerTimerTransformer, (in.swiggy.android.tejas.commons.transformers.c) eVar18.get()), (in.swiggy.android.tejas.commons.transformers.c) eVar17.get(), new GridScrollDotIndicatorTransformer(), new PayBillRestaurantOffersOrientationTransformer())), new PayBillInputEntityTransformer(r0(), new PayBillInputValidationTransformer(), new BillToPayTransformer(), f(), B()), new GenerateBillWidgetTransformer(f(), new in.swiggy.android.tejas.feature.events.grid.transformers.a(new in.swiggy.android.tejas.commons.gradient.d()), r0(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get()), new CtaListEntityTransformer(h(), q0(), (in.swiggy.android.tejas.commons.transformers.c) eVar14.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new GridThemeTransformer(), new ScrollAnchorTransformer(), a0(), new CtaListTypeTransformer(), new CtaListStateTransformer()), new DealAndOfferInfoEntityTransformer(new DealAndOfferInfoTransformer(new DayWiseOfferInfoTransformer(new SegmentInfoTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar.get()), new TabsOfferInfoTransformer(new OffersTabTransformer(new SegmentInfoTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar.get()), b0()), (in.swiggy.android.tejas.commons.transformers.c) eVar18.get(), o0()), b0()), new in.swiggy.android.tejas.commons.gradient.a(), B(), A(), new AnalyticsTransformer()), new ScrollAnchorTransformer()), new EntityInfoWithMastheadEntityTransformer(new EntityInfoTransformer(R(), new TimingsInfoTransformer(r0(), b(), new AnalyticsTransformer()), new ActionButtonTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), new RatingTransformer(), new RestaurantShortInfoStyleTransformer(y0()), new RestaurantFavoriteEntityTransformer(), new RestaurantShareEntityTransformer(), r0(), new CallOutTransformer(new BadgeTransformer(new AnimationTypeTransformer()), r0(), new AnimationTypeTransformer())), X(), new AutoscrollTransformer(new AutoscrollTypeTransformer()), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new ScrollAnchorTransformer()), new RestaurantHighlightsEntityTransformer(new RestaurantHighlightsTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar14.get(), y0(), (in.swiggy.android.tejas.commons.transformers.c) eVar7.get(), new RestaurantHighlightsTypeTransformer()), new ScrollAnchorTransformer()), new DealNoteEntityTransformer(new DealNoteInfoTransformer(new GridThemeTransformer(), q0(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get())), s(), new ScanWidgetTransformer(r0(), new ScanBoxTransformer(f(), new AccessInfoTransformer(r0(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get())), new AccessInfoTransformer(r0(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get()), (in.swiggy.android.tejas.commons.transformers.c) eVar.get()), new DateAndGuestEntityTransformer(new DateAndGuestWidgetTransformer(t0(), d())), new ParentCategoryWithTransitionTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), f(), e(), A(), s0()), new CategoryParentTypeMapperDataTransformer(f(), (in.swiggy.android.tejas.commons.transformers.c) eVar2.get(), new AnalyticsTransformer()), new SkuEntityTransformer(k0()), new NudgeListingCardEntityTransformer(a0()), new NBAWidgetV2EntityTransformer(new NBAWidgetV2Transformer(Z())));
        ImOfferTransformer imOfferTransformer = new ImOfferTransformer();
        LoudCalloutTransformer loudCalloutTransformer = new LoudCalloutTransformer();
        in.swiggy.android.tejas.im.reels.b bVar20 = new in.swiggy.android.tejas.im.reels.b(z(), new AnalyticsTransformer());
        in.swiggy.android.tejas.im.userpass.b bVarU0 = u0();
        in.swiggy.android.tejas.feature.blpathways.a aVar35 = new in.swiggy.android.tejas.feature.blpathways.a(E(), (in.swiggy.android.tejas.commons.transformers.c) eVar15.get());
        in.swiggy.android.tejas.feature.listing.trackactions.transformers.b bVar21 = new in.swiggy.android.tejas.feature.listing.trackactions.transformers.b((in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.feature.listing.trackactions.transformers.e eVar19 = new in.swiggy.android.tejas.feature.listing.trackactions.transformers.e((in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.feature.listing.trackactions.transformers.d dVar10 = new in.swiggy.android.tejas.feature.listing.trackactions.transformers.d((in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.feature.listing.trackactions.transformers.c cVar24 = new in.swiggy.android.tejas.feature.listing.trackactions.transformers.c();
        in.swiggy.android.tejas.feature.listing.trackactions.transformers.a aVar36 = new in.swiggy.android.tejas.feature.listing.trackactions.transformers.a((in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        n6 n6Var = this.I;
        return new in.swiggy.android.tejas.feature.listing.i(p0VarI0, iVar, kVarK, lVar, dVar, rVar, fVar, gVar, bVarE0, bVar, bVar2, tabsEntityTransformer, aVar, jVarY, dVarM, dVar2, e0Var, hVar, bVar3, bVar4, cVar4, cVar5, aVar2, aVar3, aVar4, bVar5, aVar5, aVar6, aVar7, aVar8, eVar8, hVar2, aVar9, aVar10, bVar6, bVar7, aVar11, aVar12, bVar8, aVar13, gVarH, kVar, jVar, lVar3, h1Var, bVar9, cVar6, aVar14, aVar15, aVar16, dVar3, aVar17, eVar11, aVar18, aVar19, bVar10, cVar9, bVar11, gVarF0, cVar10, eVarM0, cVar11, aVar20, cVar16, dVar4, kVar2, aVarW, gVar2, aVar22, aVar23, hVar3, aVar24, bVar13, dVar5, dVar6, cVar19, textBannerEntityTransformer, aVarA2, crossSellItemsTransformer, aVar25, fVar2, cVar20, aVar26, aVarA3, eVar16, bVar14, iMFeedbackWidgetTransformer, retryFeedbackWidgetTransformer, bVar15, dVar7, mediaCardEntityTransformerV, textInfoWidgetEntityTransformer, menuImagesEntityTransformer, outOfStockTransformer, itemsClusterCardTransformerL, clusterCardContainerTransformer, clusterCardTransformerC, infoWidgetTransformer, galleryEntityTransformer, cVar21, aVar27, bVar16, aVarV, aVar28, dVar8, iVar3, fVar3, actionCardTransformer, tabularCardTransformer, infoCardTransformer, animatedCarouselCardTransformer, bVar17, aVar29, aVar30, bVar18, dVar9, aIReviewSummaryTransformer, balanceSummaryWidgetEntityTransformer, cVar22, aVar31, aVar32, aVar33, aVar34, bVar19, itemWidgetTransformer, t2Var, imOfferTransformer, loudCalloutTransformer, bVar20, bVarU0, aVar35, bVar21, eVar19, dVar10, cVar24, aVar36, new in.swiggy.android.tejas.im.configs.b(dagger.internal.b.a(n6Var)), new in.swiggy.android.tejas.im.configs.a(dagger.internal.b.a(n6Var)));
    }

    public final in.swiggy.android.tejas.feature.listing.k P() {
        return new in.swiggy.android.tejas.feature.listing.k((in.swiggy.android.tejas.commons.transformers.c) this.u.get(), N(), new in.swiggy.android.tejas.feature.listing.v(da.e(this.f40070a)));
    }

    public final in.swiggy.android.tejas.feature.listing.o Q() {
        return new in.swiggy.android.tejas.feature.listing.o((in.swiggy.android.tejas.commons.transformers.c) this.u.get(), P(), new in.swiggy.android.tejas.feature.listing.pagination.transformer.a(), new in.swiggy.android.tejas.feature.listing.metadata.transformers.a(), F(), N(), new in.swiggy.android.tejas.feature.listing.v(da.e(this.f40070a)));
    }

    public final LocationInfoTransformer R() {
        return new LocationInfoTransformer(new CityTransformer(), r0(), b(), new AnalyticsTransformer());
    }

    public final LogoCtxTransformer S() {
        return new LogoCtxTransformer((in.swiggy.android.tejas.commons.transformers.c) this.f40073e.get(), new OfferTimerTransformer(new in.swiggy.android.tejas.feature.dineout.restaurant.transformers.a((in.swiggy.android.tejas.commons.transformers.c) this.f40078j.get())));
    }

    public final in.swiggy.android.tejas.feature.meal.b U() {
        return new in.swiggy.android.tejas.feature.meal.b(Y(), i0(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), new in.swiggy.android.tejas.feature.dynamicwidget.transformer.b(), da.e(this.f40070a), this.b);
    }

    public final MediaCardEntityTransformer V() {
        return new MediaCardEntityTransformer((in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), X(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get());
    }

    public final in.swiggy.android.tejas.feature.scenes.grid.transformers.e W() {
        return new in.swiggy.android.tejas.feature.scenes.grid.transformers.e((in.swiggy.android.tejas.commons.transformers.c) this.f40078j.get(), new in.swiggy.android.tejas.feature.scenes.grid.transformers.b(new in.swiggy.android.tejas.feature.scenes.grid.transformers.c(new in.swiggy.android.tejas.feature.scenes.grid.transformers.a((in.swiggy.android.tejas.commons.transformers.c) this.f40078j.get(), new ContainerStyleTransformer(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.o())), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), new ContainerStyleTransformer()));
    }

    public final MediaTransformer X() {
        return new MediaTransformer(w0(), new FloatyWidgetPositionTransformer(), new DimensionTransformer());
    }

    public final in.swiggy.android.tejas.feature.listing.dish.transformer.j Y() {
        return new in.swiggy.android.tejas.feature.listing.dish.transformer.j((in.swiggy.android.tejas.commons.transformers.c) this.r.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40080l.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), new in.swiggy.android.tejas.feature.listing.dish.transformer.d());
    }

    public final NBAWidgetV2ItemTransformer Z() {
        dagger.internal.e eVar = this.f40078j;
        return new NBAWidgetV2ItemTransformer(new NBAHeaderDataTransformer((in.swiggy.android.tejas.commons.transformers.c) eVar.get()), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), new NBALiteMediaDataTransformer(new DimensionTransformer()), n0());
    }

    public final in.swiggy.android.track.v4.data.actionableinfo.transformer.a a() {
        return new in.swiggy.android.track.v4.data.actionableinfo.transformer.a((in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get());
    }

    public final NudgeTransformer a0() {
        return new NudgeTransformer(new NudgeContentTransformer(r0(), X(), f()), new AnalyticsTransformer(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), new NudgeFrequencyTransformer((in.swiggy.android.tejas.commons.transformers.c) this.f40077i.get()));
    }

    public final AdditionalInfoDataTransformer b() {
        return new AdditionalInfoDataTransformer(h(), r0(), new AnalyticsTransformer(), new ContentBlockV2Transformer(r0(), h(), X(), r()));
    }

    public final OffersInfoTransformer b0() {
        return new OffersInfoTransformer(new GridScrollDotIndicatorTransformer(), (in.swiggy.android.tejas.commons.transformers.c) this.v.get(), new DineoutOfferTransformer((in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), S(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), new OfferTermsAndConditionsTransformer(), q0(), r0(), r(), (in.swiggy.android.tejas.commons.transformers.c) this.f40073e.get()), a0());
    }

    public final ClusterCardTransformer c() {
        return new ClusterCardTransformer(m0(), new ClusterCardMediaLayoutTransformer(p()), L(), new StackedItemsClusterCardTransformer(L(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), q()), new in.swiggy.android.tejas.feature.listing.clusterwidget.transformer.i(), new in.swiggy.android.tejas.im.topPicks.e(new in.swiggy.android.tejas.im.topPicks.a(K(), new in.swiggy.android.tejas.im.topPicks.d(), new in.swiggy.android.tejas.im.topPicks.b())), u0());
    }

    public final in.swiggy.android.tejas.feature.listing.grid.transformer.v2.f0 c0() {
        return new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.f0((in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), new DimensionTransformer());
    }

    public final CombinedInventoryEntityTransformer d() {
        return new CombinedInventoryEntityTransformer(new CombinedInventoryTransformer(new CombinedInventoryOffersTransformer(new TicketListingTransformer(new TicketDetailTransformer(new in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers.DineoutOfferTransformer(), new DealNoteTransformer()), new SlotStyleTransformer())), new CombinedInventoryDatesTransformer(new SlotStyleTransformer(), new TicketIdCtxTransformer(), (in.swiggy.android.tejas.commons.transformers.c) this.f40078j.get(), new DealDateInfoDisplayTypeTransformer()), new SlotStyleTransformer(), new DateDisplayTypeTransformer(), new SlotGroupHeaderTransformer(o0())));
    }

    public final in.swiggy.android.tejas.giftStore.transformers.c d0() {
        return new in.swiggy.android.tejas.giftStore.transformers.c(K(), Y(), new in.swiggy.android.tejas.giftStore.transformers.b(), u(), new in.swiggy.android.tejas.commons.gradient.d(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get());
    }

    public final in.swiggy.android.tejas.feature.listing.rig.transformer.b e0() {
        return new in.swiggy.android.tejas.feature.listing.rig.transformer.b(new in.swiggy.android.tejas.feature.listing.rig.transformer.c((in.swiggy.android.tejas.commons.transformers.c) this.r.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40080l.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), new in.swiggy.android.tejas.feature.listing.cta.transformer.b(), new in.swiggy.android.tejas.feature.listing.rig.transformer.d(), new in.swiggy.android.tejas.feature.listing.rig.transformer.a(), new in.swiggy.android.tejas.feature.listing.rig.transformer.headerAction.a(new in.swiggy.android.tejas.feature.listing.rig.transformer.headerAction.b(new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.f()), (in.swiggy.android.tejas.commons.transformers.c) this.f40078j.get())));
    }

    public final ContainerStyleV2Transformer f() {
        return new ContainerStyleV2Transformer(new GridPaddingTransformer(), new in.swiggy.android.tejas.feature.events.grid.transformers.d(), new in.swiggy.android.tejas.feature.events.grid.transformers.a(new in.swiggy.android.tejas.commons.gradient.d()), y0(), new NudgeChevronTransformer(new ChevronTypeTransformer(), new CreativePositionTransformer()), new in.swiggy.android.tejas.commons.gradient.a());
    }

    public final in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.g f0() {
        return new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.g(new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.h(new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.e((in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.d(new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.f(), new FontTransformer())), new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.c(), new CreativePositionTransformer(), new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.a(new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.b()), new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.k(new FontTransformer()), new in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.f((in.swiggy.android.tejas.commons.transformers.c) this.f40077i.get())));
    }

    public final in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.d g0() {
        return new in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.d((in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40076h.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40077i.get(), new in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a(), new in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.a(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.f(), q(), W(), new in.swiggy.android.tejas.commons.gradient.a(), j0());
    }

    public final CtaTransformer h() {
        return new CtaTransformer(new ToolTipInfoTransformer(new FontTransformer()), new AnalyticsTransformer(), (in.swiggy.android.tejas.commons.transformers.c) this.f40073e.get(), new DimensionTransformer());
    }

    public final in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.e h0() {
        return new in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.e(g0(), new in.swiggy.android.tejas.feature.home.grid.transformers.remotelottie.b((in.swiggy.android.tejas.commons.transformers.c) this.q.get()));
    }

    public final in.swiggy.android.tejas.feature.dineout.restaurantcollection.a i() {
        return new in.swiggy.android.tejas.feature.dineout.restaurantcollection.a((in.swiggy.android.tejas.commons.transformers.c) this.f40078j.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), new DimensionTransformer());
    }

    public final in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0 i0() {
        return new in.swiggy.android.tejas.feature.listing.restaurant.transformer.p0((in.swiggy.android.tejas.commons.transformers.c) this.f40080l.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), new in.swiggy.android.tejas.feature.listing.cta.transformer.b(), new in.swiggy.android.tejas.feature.listing.restaurant.transformer.w(), new GridThemeTransformer());
    }

    public final in.swiggy.android.tejas.feature.dineout.restaurantcollection.f j() {
        return new in.swiggy.android.tejas.feature.dineout.restaurantcollection.f((in.swiggy.android.tejas.commons.transformers.c) this.f40078j.get(), X(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), i());
    }

    public final in.swiggy.android.tejas.feature.home.grid.transformers.remoterive.a j0() {
        return new in.swiggy.android.tejas.feature.home.grid.transformers.remoterive.a((in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get());
    }

    public final in.swiggy.android.tejas.feature.dineout.restaurantcollection.k k() {
        return new in.swiggy.android.tejas.feature.dineout.restaurantcollection.k((in.swiggy.android.tejas.commons.transformers.c) this.n.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), m(), n(), j(), new in.swiggy.android.tejas.feature.dineout.restaurantcollection.j(new DimensionTransformer()));
    }

    public final SkuTransformer k0() {
        in.swiggy.android.tejas.commons.transformers.g gVarR0 = r0();
        MediaTransformer mediaTransformerX = X();
        BadgeDataTransformer badgeDataTransformer = new BadgeDataTransformer(r0(), new in.swiggy.android.tejas.feature.reminderWidgetV2.transformer.k(new FontTransformer()));
        dagger.internal.e eVar = this.f40074f;
        return new SkuTransformer(new SkuInfoTransformer(gVarR0, mediaTransformerX, new DealInformationTransformer(badgeDataTransformer, (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), r0(), new DineCashPriceTransformer(r0())), new VendorInfoTransformer(r0(), new RatingTransformer(), h()), new CategoryTransformer(), new RatingTransformer()), new AnalyticsTransformer(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
    }

    public final in.swiggy.android.tejas.feature.dineout.restaurantcollection.p l() {
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.t tVarN = n();
        dagger.internal.e eVar = this.f40075g;
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.r rVar = new in.swiggy.android.tejas.feature.dineout.restaurantcollection.r(tVarN, (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        dagger.internal.e eVar2 = this.f40078j;
        in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) eVar2.get();
        MediaTransformer mediaTransformerX = X();
        dagger.internal.e eVar3 = this.f40074f;
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.o oVar = new in.swiggy.android.tejas.feature.dineout.restaurantcollection.o(mediaTransformerX, new DimensionTransformer(), cVar, (in.swiggy.android.tejas.commons.transformers.c) eVar3.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get());
        in.swiggy.android.tejas.feature.dineout.restaurantcollection.m mVar = new in.swiggy.android.tejas.feature.dineout.restaurantcollection.m((in.swiggy.android.tejas.commons.transformers.c) eVar3.get());
        in.swiggy.android.tejas.commons.transformers.c cVar2 = (in.swiggy.android.tejas.commons.transformers.c) eVar2.get();
        return new in.swiggy.android.tejas.feature.dineout.restaurantcollection.p(rVar, oVar, mVar, new in.swiggy.android.tejas.feature.dineout.restaurantcollection.b(X(), new DimensionTransformer(), cVar2, (in.swiggy.android.tejas.commons.transformers.c) eVar3.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get()), new DimensionTransformer());
    }

    public final in.swiggy.android.tejas.feature.dineout.restaurantcollection.q m() {
        return new in.swiggy.android.tejas.feature.dineout.restaurantcollection.q((in.swiggy.android.tejas.commons.transformers.c) this.f40078j.get(), X(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get());
    }

    public final in.swiggy.android.tejas.feature.home.transformers.staggeredgrid.e m0() {
        in.swiggy.android.tejas.feature.listing.grid.transformer.v2.x xVar = (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.x) this.w.get();
        dagger.internal.e eVar = this.f40075g;
        return new in.swiggy.android.tejas.feature.home.transformers.staggeredgrid.e(xVar, new in.swiggy.android.tejas.feature.home.transformers.staggeredgrid.f(new in.swiggy.android.tejas.feature.home.transformers.staggeredgrid.c(new in.swiggy.android.tejas.feature.home.transformers.staggeredgrid.a((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), l0(), (in.swiggy.android.tejas.commons.transformers.c) this.f40077i.get(), new in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a(), s0(), W()), g0(), p()), g0(), (in.swiggy.android.tejas.commons.transformers.c) this.f40078j.get()), (in.swiggy.android.tejas.commons.transformers.c) this.z.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new ScrollAnchorTransformer(), e());
    }

    public final in.swiggy.android.tejas.feature.dineout.restaurantcollection.t n() {
        dagger.internal.e eVar = this.f40078j;
        return new in.swiggy.android.tejas.feature.dineout.restaurantcollection.t((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), X(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), new in.swiggy.android.tejas.feature.dineout.restaurantcollection.g((in.swiggy.android.tejas.commons.transformers.c) eVar.get()), new DimensionTransformer(), i());
    }

    public final in.swiggy.android.tejas.feature.superbutton.transformer.a n0() {
        return new in.swiggy.android.tejas.feature.superbutton.transformer.a((in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get());
    }

    public final in.swiggy.android.tejas.feature.dishfirst.a o() {
        return new in.swiggy.android.tejas.feature.dishfirst.a((in.swiggy.android.tejas.commons.transformers.c) this.r.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40080l.get(), new in.swiggy.android.tejas.feature.menu.add_button.a(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), u());
    }

    public final TabEntityTransformer o0() {
        return new TabEntityTransformer((in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40073e.get(), new in.swiggy.android.tejas.feature.listing.media.a(new in.swiggy.android.tejas.feature.home.transformers.multicreative.a()), new AutoscrollTransformer(new AutoscrollTypeTransformer()));
    }

    public final in.swiggy.android.tejas.feature.dynamicwidget.transformer.a p() {
        return new in.swiggy.android.tejas.feature.dynamicwidget.transformer.a(new in.swiggy.android.tejas.feature.dynamicwidget.transformer.b(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40077i.get(), new in.swiggy.android.tejas.feature.listing.doubleverifytracker.transformer.a(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get());
    }

    public final in.swiggy.android.tejas.feature.events.grid.transformers.e p0() {
        dagger.internal.e eVar = this.f40078j;
        return new in.swiggy.android.tejas.feature.events.grid.transformers.e((in.swiggy.android.tejas.commons.transformers.c) eVar.get(), new in.swiggy.android.tejas.feature.events.grid.transformers.f((in.swiggy.android.tejas.commons.transformers.c) eVar.get()), f());
    }

    public final in.swiggy.android.tejas.feature.listing.grid.transformer.v2.k q() {
        return new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.k((in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get());
    }

    public final TextInfoTransformer q0() {
        return new TextInfoTransformer((in.swiggy.android.tejas.commons.transformers.c) this.f40073e.get());
    }

    public final in.swiggy.android.tejas.commons.transformers.b r() {
        return new in.swiggy.android.tejas.commons.transformers.b(r0(), new in.swiggy.android.tejas.commons.transformers.a((in.swiggy.android.tejas.commons.transformers.c) this.f40077i.get()), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get());
    }

    public final in.swiggy.android.tejas.commons.transformers.g r0() {
        return new in.swiggy.android.tejas.commons.transformers.g((in.swiggy.android.tejas.commons.transformers.c) this.f40073e.get());
    }

    public final in.swiggy.android.accounts.order.b s() {
        return new in.swiggy.android.accounts.order.b(new in.swiggy.android.transformersPlugin.feature.events.grid.transformers.b((in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), new in.swiggy.android.accounts.order.c(X(), new in.swiggy.android.accounts.order.c(new in.swiggy.android.tejas.feature.listing.restaurant.transformer.x0(r()), new in.swiggy.android.tejas.feature.listing.restaurant.transformer.gpsinfo.d((in.swiggy.android.tejas.commons.transformers.c) this.f40073e.get()), 4), 6), new in.swiggy.android.accounts.order.c(f(), p0()), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), new in.swiggy.android.transformersPlugin.feature.events.grid.transformers.d()), 6);
    }

    public final in.swiggy.android.tejas.feature.listing.grid.transformer.v2.k0 s0() {
        return new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.k0((in.swiggy.android.tejas.commons.transformers.c) this.f40073e.get(), new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.j0());
    }

    public final in.swiggy.android.tejas.feature.listing.facets.transformer.b t() {
        return new in.swiggy.android.tejas.feature.listing.facets.transformer.b(new in.swiggy.android.tejas.feature.listing.facets.transformer.a(new in.swiggy.android.tejas.feature.listing.facets.transformer.d(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get()), new in.swiggy.android.tejas.feature.restaurant.transformer.e(), new in.swiggy.android.tejas.feature.listing.facets.transformer.c());
    }

    public final in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.TicketDetailTransformer t0() {
        return new in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers.TicketDetailTransformer(new PopUpDetailTransformer((in.swiggy.android.tejas.commons.transformers.c) this.z.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get()), new GuestDisplayTypeTransformer());
    }

    public final in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a u() {
        return new in.swiggy.android.tejas.feature.home.grid.transformers.favourites.a((in.swiggy.android.tejas.commons.transformers.c) this.q.get());
    }

    public final in.swiggy.android.tejas.im.userpass.b u0() {
        return new in.swiggy.android.tejas.im.userpass.b(K(), new in.swiggy.android.tejas.feature.events.grid.transformers.a(new in.swiggy.android.tejas.commons.gradient.d()), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), q());
    }

    public final in.swiggy.android.tejas.feature.reels.food.a v() {
        return new in.swiggy.android.tejas.feature.reels.food.a(new in.swiggy.android.tejas.feature.reels.food.b((in.swiggy.android.tejas.commons.transformers.c) this.r.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40080l.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get()));
    }

    public final in.swiggy.android.tejas.feature.listing.dish.transformer.v v0() {
        return new in.swiggy.android.tejas.feature.listing.dish.transformer.v(new in.swiggy.android.tejas.feature.listing.dish.transformer.x((in.swiggy.android.tejas.commons.transformers.c) this.o.get(), (in.swiggy.android.tejas.commons.transformers.c) this.p.get(), new in.swiggy.android.tejas.feature.listing.restaurant.transformer.f1()));
    }

    public final in.swiggy.android.tejas.feature.listing.fyibanner.transformer.a w() {
        return new in.swiggy.android.tejas.feature.listing.fyibanner.transformer.a(new in.swiggy.android.tejas.feature.fyibanner.transformer.a(), new in.swiggy.android.tejas.feature.fyibanner.transformer.c(new in.swiggy.android.tejas.feature.fyibanner.transformer.d()), (in.swiggy.android.tejas.commons.transformers.c) this.f40081m.get(), new in.swiggy.android.tejas.feature.fyibanner.transformer.b(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get());
    }

    public final in.swiggy.android.tejas.feature.home.transformers.multicreative.c w0() {
        return new in.swiggy.android.tejas.feature.home.transformers.multicreative.c((in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get(), W(), new in.swiggy.android.tejas.feature.scenes.grid.transformers.d(new in.swiggy.android.tejas.feature.events.grid.transformers.d()), new in.swiggy.android.tejas.commons.gradient.a(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get());
    }

    public final in.swiggy.android.tejas.feature.search.suggestions.transformers.c x() {
        dagger.internal.e eVar = this.f40074f;
        in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) eVar.get();
        dagger.internal.e eVar2 = this.f40073e;
        in.swiggy.android.tejas.feature.search.suggestions.transformers.i iVar = new in.swiggy.android.tejas.feature.search.suggestions.transformers.i((in.swiggy.android.tejas.commons.transformers.c) eVar2.get());
        in.swiggy.android.tejas.commons.transformers.c cVar2 = (in.swiggy.android.tejas.commons.transformers.c) eVar2.get();
        in.swiggy.android.tejas.feature.search.suggestions.transformers.h hVar = new in.swiggy.android.tejas.feature.search.suggestions.transformers.h();
        dagger.internal.e eVar3 = this.f40075g;
        in.swiggy.android.tejas.commons.transformers.c cVar3 = (in.swiggy.android.tejas.commons.transformers.c) eVar3.get();
        dagger.internal.e eVar4 = this.f40078j;
        return new in.swiggy.android.tejas.feature.search.suggestions.transformers.c(cVar, iVar, cVar2, hVar, cVar3, (in.swiggy.android.tejas.commons.transformers.c) eVar4.get(), new in.swiggy.android.tejas.feature.search.suggestions.transformers.f(new in.swiggy.android.tejas.feature.search.suggestions.transformers.d(new in.swiggy.android.tejas.feature.search.suggestions.transformers.e((in.swiggy.android.tejas.commons.transformers.c) eVar3.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar.get(), (in.swiggy.android.tejas.commons.transformers.c) eVar4.get()), (in.swiggy.android.tejas.commons.transformers.c) this.w.get()), e(), new in.swiggy.android.tejas.feature.container.transformers.a(), (in.swiggy.android.tejas.commons.transformers.c) this.q.get()), f(), new in.swiggy.android.tejas.feature.search.suggestions.transformers.b(new in.swiggy.android.tejas.feature.search.suggestions.transformers.a()));
    }

    public final in.swiggy.android.tejas.feature.listing.dish.transformer.b0 x0() {
        return new in.swiggy.android.tejas.feature.listing.dish.transformer.b0(new in.swiggy.android.tejas.feature.listing.dish.transformer.a0(new in.swiggy.android.tejas.feature.dynamicwidget.transformer.b(), (in.swiggy.android.tejas.commons.transformers.c) this.f40075g.get()), new in.swiggy.android.tejas.commons.transformers.d(new GridPaddingTransformer(), (in.swiggy.android.tejas.commons.transformers.c) this.f40078j.get()));
    }

    public final in.swiggy.android.tejas.feature.listing.grid.transformer.v2.discoverycarts.a y() {
        return new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.discoverycarts.a(Y(), i0(), new in.swiggy.android.tejas.feature.discovery.guidedshopping.transformer.a(), (in.swiggy.android.tejas.commons.transformers.c) this.f40074f.get(), (in.swiggy.android.tejas.commons.transformers.c) this.f40076h.get(), new in.swiggy.android.tejas.generic.a());
    }

    public final WidgetV2StyleTransformer y0() {
        return new WidgetV2StyleTransformer((in.swiggy.android.tejas.commons.transformers.c) this.q.get());
    }

    public final in.swiggy.android.tejas.feature.listing.grid.transformer.v2.p z() {
        return new in.swiggy.android.tejas.feature.listing.grid.transformer.v2.p((in.swiggy.android.tejas.commons.transformers.c) this.D.get(), new ScrollAnchorTransformer());
    }
}
