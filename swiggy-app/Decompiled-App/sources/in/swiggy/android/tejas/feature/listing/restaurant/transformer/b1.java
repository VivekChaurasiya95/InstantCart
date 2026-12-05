package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.HelpCard;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import com.swiggy.ordercategoryservice.v1.RestaurantCategory;
import com.swiggy.presentation.food.v2.AdsUI;
import com.swiggy.presentation.food.v2.AggregatedDiscountInfo;
import com.swiggy.presentation.food.v2.AggregatedRating;
import com.swiggy.presentation.food.v2.BackgroundImageOverlayInfo;
import com.swiggy.presentation.food.v2.CategoryOrderValueConstraints;
import com.swiggy.presentation.food.v2.DisabledInfo;
import com.swiggy.presentation.food.v2.DishStyle;
import com.swiggy.presentation.food.v2.ExternalRatings;
import com.swiggy.presentation.food.v2.FeaturedSectionInfo;
import com.swiggy.presentation.food.v2.FeeDetails;
import com.swiggy.presentation.food.v2.GeneralPurposeOuterInfo;
import com.swiggy.presentation.food.v2.HeaderBanner;
import com.swiggy.presentation.food.v2.ItemNudge;
import com.swiggy.presentation.food.v2.MediaDetails;
import com.swiggy.presentation.food.v2.MenuHeaderLottie;
import com.swiggy.presentation.food.v2.MenuScrollConfig;
import com.swiggy.presentation.food.v2.NearestOutletNudge;
import com.swiggy.presentation.food.v2.NudgeBanner;
import com.swiggy.presentation.food.v2.OrderabilityCommunication;
import com.swiggy.presentation.food.v2.PocketHeroMenuHeaderPopUp;
import com.swiggy.presentation.food.v2.PositionedWidgetBadgeList;
import com.swiggy.presentation.food.v2.PriceComparisonComms;
import com.swiggy.presentation.food.v2.RatingDisposition;
import com.swiggy.presentation.food.v2.RatingSlab;
import com.swiggy.presentation.food.v2.RatingsPresentationConfig;
import com.swiggy.presentation.food.v2.RestaurantAvailability;
import com.swiggy.presentation.food.v2.RestaurantBadges;
import com.swiggy.presentation.food.v2.RestaurantFooterInfo;
import com.swiggy.presentation.food.v2.RestaurantInfo;
import com.swiggy.presentation.food.v2.RestaurantLabel;
import com.swiggy.presentation.food.v2.RestaurantOfferPresentationInfo;
import com.swiggy.presentation.food.v2.RestaurantSla;
import com.swiggy.presentation.food.v2.RestaurantSlugs;
import com.swiggy.presentation.food.v2.ReviewsSummary;
import com.swiggy.presentation.food.v2.RxPersonalizedMarker;
import com.swiggy.presentation.food.v2.ShowAllOutlet;
import com.swiggy.presentation.food.v2.TrainOrderDetails;
import com.swiggy.presentation.food.v2.UserLastRatingDetails;
import com.swiggy.rng.growth.offersfoodbusiness.v1.AggregatedDiscountInfoV3;
import com.swiggy.rng.growth.offersfoodbusiness.v1.AggregatedDiscountInfoV4;
import com.swiggy.rng.growth.offersfoodbusiness.v1.LoyaltyDiscoverPresentationInfo;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.feature.listing.help.HelpCardWidget;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantFooterInfoDto;
import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.feature.menu.reviews.model.ReadReviewsCta;
import in.swiggy.android.tejas.commons.feature.menu.reviews.model.ReviewSummary;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuRatingDisposition;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AdsUIData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Badges;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.CartOrderabilityNudgeBanner;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ExpectationNotifier;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.FeaturedSection;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.GpInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MediaItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuOfferNudge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestAttributes;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBackgroundOverlay;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisabledInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantDisplayType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantFee;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantItemNudge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSlug;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RibbonInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RxPersonalisationMarker;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ShowMoreOutletsData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.TradeCampaignHeader;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.TrainOrderDetailsData;
import in.swiggy.android.tejas.feature.home.model.pageconfig.RatingsDisplayPreferenceType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b1 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c adsUiTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c availabilityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c backgroundOverlayTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c cartOrderabilityNudgeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c disabledInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c dishStyleTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c expectationNotifierTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c featuredSectionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c gpInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c headerBannerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c helpCardTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c labelTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c mediaItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuHeaderLottieTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuScrollConfigItemTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c menuTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c nearestOutletBannerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c nudgeOfferBannerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerDescriptionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerDescriptionV3Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c offerDescriptionV4Transformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c orderabilityCommunicationTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c pocketHeroMenuHeaderPopUpTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c priceComparisonCommsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ratingDispositionTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ratingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ratingsDisplayPreferenceTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ratingsPresentationConfigTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c readReviewsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restAttributeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantBadgesTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantDisplayTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantFeeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantFooterInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantItemNudgeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantOfferPresentationTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c restaurantSlugTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c reviewSummaryTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ribbonTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c rxPersonalisationMarkerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c showMoreOutletsTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c slaTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c stringArrayTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c swiggyOneInfoTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c tradeCampaignHeaderTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c trainOrderDetailsDataTransformer;

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c widgetBadgesTransformer;

    public b1(g1 g1Var, y0 y0Var, l0 l0Var, q0 q0Var, z0 z0Var, k kVar, l lVar, m mVar, m0 m0Var, in.swiggy.android.tejas.commons.transformers.c cVar, h0 h0Var, l1 l1Var, u0 u0Var, y yVar, t tVar, j1 j1Var, in.swiggy.android.tejas.feature.listing.restaurant.transformer.gpsinfo.c cVar2, e0 e0Var, i1 i1Var, k0 k0Var, in.swiggy.android.tejas.feature.menu.orderability.transformer.b bVar, n0 n0Var, in.swiggy.android.tejas.feature.menu.header.transformer.c cVar3, h hVar, e1 e1Var, in.swiggy.android.tejas.feature.menu.reviews.transformer.a aVar, in.swiggy.android.tejas.feature.menu.reviews.transformer.b bVar2, o0 o0Var, d1 d1Var, k1 k1Var, b0 b0Var, n nVar, in.swiggy.android.tejas.feature.listing.help.a aVar2, v0 v0Var, i0 i0Var, c0 c0Var, w0 w0Var, in.swiggy.android.tejas.feature.menu.pockethero.transformer.b bVar3, u uVar, in.swiggy.android.tejas.feature.menu.pockethero.transformer.a aVar3, p pVar, in.swiggy.android.tejas.commons.transformers.c cVar4, in.swiggy.android.tejas.feature.listing.dish.transformer.t tVar2, in.swiggy.android.tejas.feature.listing.dish.transformer.r rVar, r0 r0Var, t0 t0Var, in.swiggy.android.tejas.feature.listing.dish.transformer.b0 b0Var2, in.swiggy.android.tejas.commons.transformers.c cVar5) {
        j4.u(cVar, cVar4, cVar5);
        this.stringArrayTransformer = g1Var;
        this.slaTransformer = y0Var;
        this.availabilityTransformer = l0Var;
        this.restaurantFeeTransformer = q0Var;
        this.restaurantSlugTransformer = z0Var;
        this.offerDescriptionTransformer = kVar;
        this.offerDescriptionV3Transformer = lVar;
        this.offerDescriptionV4Transformer = mVar;
        this.restaurantBadgesTransformer = m0Var;
        this.ribbonTransformer = cVar;
        this.ratingDispositionTransformer = h0Var;
        this.ratingTransformer = l1Var;
        this.labelTransformer = u0Var;
        this.headerBannerTransformer = yVar;
        this.expectationNotifierTransformer = tVar;
        this.tradeCampaignHeaderTransformer = j1Var;
        this.gpInfoTransformer = cVar2;
        this.nudgeOfferBannerTransformer = e0Var;
        this.swiggyOneInfoTransformer = i1Var;
        this.restAttributeTransformer = k0Var;
        this.orderabilityCommunicationTransformer = bVar;
        this.disabledInfoTransformer = n0Var;
        this.nearestOutletBannerTransformer = cVar3;
        this.adsUiTransformer = hVar;
        this.showMoreOutletsTransformer = e1Var;
        this.readReviewsTransformer = aVar;
        this.reviewSummaryTransformer = bVar2;
        this.restaurantDisplayTypeTransformer = o0Var;
        this.rxPersonalisationMarkerTransformer = d1Var;
        this.trainOrderDetailsDataTransformer = k1Var;
        this.mediaItemTransformer = b0Var;
        this.cartOrderabilityNudgeTransformer = nVar;
        this.helpCardTransformer = aVar2;
        this.restaurantOfferPresentationTransformer = v0Var;
        this.ratingsDisplayPreferenceTransformer = i0Var;
        this.menuTypeTransformer = c0Var;
        this.backgroundOverlayTransformer = w0Var;
        this.pocketHeroMenuHeaderPopUpTransformer = bVar3;
        this.featuredSectionTransformer = uVar;
        this.menuHeaderLottieTransformer = aVar3;
        this.dishStyleTransformer = pVar;
        this.ctaTransformer = cVar4;
        this.ratingsPresentationConfigTransformer = tVar2;
        this.menuScrollConfigItemTransformer = rVar;
        this.restaurantFooterInfoTransformer = r0Var;
        this.restaurantItemNudgeTransformer = t0Var;
        this.widgetBadgesTransformer = b0Var2;
        this.priceComparisonCommsTransformer = cVar5;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0138  */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String strValueOf;
        String avg_rating_string;
        String source_icon_image_id;
        String strValueOf2;
        String total_ratings_string;
        RestaurantItemNudge restaurantItemNudge;
        AggregatedRating aggregated_rating;
        AggregatedRating aggregated_rating2;
        AggregatedRating aggregated_rating3;
        AggregatedRating aggregated_rating4;
        RestaurantInfo restaurantInfo = (RestaurantInfo) obj;
        restaurantInfo.getClass();
        Restaurant restaurant = new Restaurant();
        restaurant.parentId = String.valueOf(restaurantInfo.getParent_id());
        restaurant.mId = restaurantInfo.getId();
        restaurant.mName = StringsKt.u0(restaurantInfo.getName()).toString();
        restaurant.mUuid = restaurantInfo.getUnique_id();
        restaurant.newAreaName = restaurantInfo.getArea_name();
        restaurant.mCuisinesList = (String[]) this.stringArrayTransformer.transform(restaurantInfo.getCuisines());
        restaurant.mImagePath = restaurantInfo.getCloudinary_image_id();
        restaurant.isSld = restaurantInfo.getSld();
        restaurant.isPromoted = restaurantInfo.getPromoted();
        restaurant.isVeg = restaurantInfo.getVeg();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.restaurantSlugTransformer;
        RestaurantSlugs slugs = restaurantInfo.getSlugs();
        if (slugs == null) {
            slugs = new RestaurantSlugs(null, null, null, 7, null);
        }
        restaurant.mRestaurantSlug = (RestaurantSlug) cVar.transform(slugs);
        restaurant.fullAddress = restaurantInfo.getAddress();
        restaurant.locality = restaurantInfo.getLocality();
        restaurant.mCostForTwoString = restaurantInfo.getCost_for_two();
        restaurant.mCostForTwoMessage = restaurantInfo.getCost_for_two_message();
        in.swiggy.android.tejas.commons.transformers.c cVar2 = this.ratingsPresentationConfigTransformer;
        RatingsPresentationConfig ratings_presentation_config = restaurantInfo.getRatings_presentation_config();
        if (ratings_presentation_config == null) {
            ratings_presentation_config = new RatingsPresentationConfig(null, null, null, null, null, null, null, null, null, 511, null);
        }
        restaurant.ratingPresentationConfig = (in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig) cVar2.transform(ratings_presentation_config);
        Object objTransform = this.ratingsDisplayPreferenceTransformer.transform(restaurantInfo.getRatings_display_preference());
        RatingsDisplayPreferenceType ratingsDisplayPreferenceType = RatingsDisplayPreferenceType.SHOW_EXTERNAL;
        if (objTransform == ratingsDisplayPreferenceType) {
            ExternalRatings external_ratings = restaurantInfo.getExternal_ratings();
            strValueOf = (external_ratings == null || (aggregated_rating4 = external_ratings.getAggregated_rating()) == null) ? null : aggregated_rating4.getRating();
            if (strValueOf == null) {
                strValueOf = "";
            }
        } else {
            float avg_rating = restaurantInfo.getAvg_rating();
            Float fValueOf = Float.valueOf(avg_rating);
            if (((int) avg_rating) == 0) {
                fValueOf = null;
            }
            strValueOf = fValueOf != null ? String.valueOf(fValueOf.floatValue()) : null;
        }
        restaurant.averageRating = strValueOf;
        if (this.ratingsDisplayPreferenceTransformer.transform(restaurantInfo.getRatings_display_preference()) == ratingsDisplayPreferenceType) {
            ExternalRatings external_ratings2 = restaurantInfo.getExternal_ratings();
            avg_rating_string = (external_ratings2 == null || (aggregated_rating3 = external_ratings2.getAggregated_rating()) == null) ? null : aggregated_rating3.getRating();
            if (avg_rating_string == null) {
                avg_rating_string = "";
            }
        } else {
            avg_rating_string = restaurantInfo.getAvg_rating_string();
        }
        restaurant.mAvgRatingString = avg_rating_string;
        if (this.ratingsDisplayPreferenceTransformer.transform(restaurantInfo.getRatings_display_preference()) != ratingsDisplayPreferenceType) {
            source_icon_image_id = "";
        } else {
            ExternalRatings external_ratings3 = restaurantInfo.getExternal_ratings();
            source_icon_image_id = external_ratings3 != null ? external_ratings3.getSource_icon_image_id() : null;
            if (source_icon_image_id == null) {
                source_icon_image_id = "";
            }
        }
        restaurant.externalRatingsImageUrl = source_icon_image_id;
        if (this.ratingsDisplayPreferenceTransformer.transform(restaurantInfo.getRatings_display_preference()) == ratingsDisplayPreferenceType) {
            ExternalRatings external_ratings4 = restaurantInfo.getExternal_ratings();
            strValueOf2 = (external_ratings4 == null || (aggregated_rating2 = external_ratings4.getAggregated_rating()) == null) ? null : aggregated_rating2.getRating_count();
            if (strValueOf2 == null) {
                strValueOf2 = "";
            }
        } else {
            strValueOf2 = String.valueOf(restaurantInfo.getTotal_ratings());
        }
        restaurant.totalRatings = strValueOf2;
        if (this.ratingsDisplayPreferenceTransformer.transform(restaurantInfo.getRatings_display_preference()) == ratingsDisplayPreferenceType) {
            ExternalRatings external_ratings5 = restaurantInfo.getExternal_ratings();
            total_ratings_string = (external_ratings5 == null || (aggregated_rating = external_ratings5.getAggregated_rating()) == null) ? null : aggregated_rating.getRating_count();
            if (total_ratings_string == null) {
                total_ratings_string = "";
            }
        } else {
            total_ratings_string = restaurantInfo.getTotal_ratings_string();
        }
        restaurant.mTotalRatingsString = total_ratings_string;
        restaurant.mLogo = restaurantInfo.getLogo();
        restaurant.availabilityServiceabilityMessage = restaurantInfo.getAvailability_serviceability_message();
        RatingSlab rating_slab = restaurantInfo.getRating_slab();
        restaurant.ratingslab = rating_slab != null ? in.swiggy.android.tejas.commons.oldapi.models.restaurant.RatingSlab.valueOf(rating_slab instanceof RatingSlab.Unrecognized ? "UNRECOGNIZED" : rating_slab.toString()) : null;
        restaurant.brandHeaderText = restaurantInfo.getBrand_header_text();
        in.swiggy.android.tejas.commons.transformers.c cVar3 = this.disabledInfoTransformer;
        DisabledInfo disabled_info = restaurantInfo.getDisabled_info();
        if (disabled_info == null) {
            disabled_info = new DisabledInfo(false, null, null, 7, null);
        }
        restaurant.disabledInfo = (RestaurantDisabledInfo) cVar3.transform(disabled_info);
        in.swiggy.android.tejas.commons.transformers.c cVar4 = this.adsUiTransformer;
        AdsUI differentiated_ui = restaurantInfo.getDifferentiated_ui();
        if (differentiated_ui == null) {
            differentiated_ui = new AdsUI(null, null, null, 7, null);
        }
        restaurant.adsUI = (AdsUIData) cVar4.transform(differentiated_ui);
        in.swiggy.android.tejas.commons.transformers.c cVar5 = this.showMoreOutletsTransformer;
        ShowAllOutlet show_all_outlet = restaurantInfo.getShow_all_outlet();
        if (show_all_outlet == null) {
            show_all_outlet = new ShowAllOutlet(null, null, null, 7, null);
        }
        restaurant.showMoreOutlets = (ShowMoreOutletsData) cVar5.transform(show_all_outlet);
        restaurant.restaurantDisplayType = (RestaurantDisplayType) this.restaurantDisplayTypeTransformer.transform(restaurantInfo.getDisplay_type());
        List<MediaDetails> media_details = restaurantInfo.getMedia_details();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(media_details, 10));
        Iterator<T> it = media_details.iterator();
        while (it.hasNext()) {
            arrayList.add((MediaItem) this.mediaItemTransformer.transform((MediaDetails) it.next()));
        }
        restaurant.mediaItems = arrayList;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = restaurantInfo.getRibbon().iterator();
        while (it2.hasNext()) {
            RibbonInfo ribbonInfo = (RibbonInfo) this.ribbonTransformer.transform((Ribbon) it2.next());
            if (ribbonInfo != null) {
                arrayList2.add(ribbonInfo);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = restaurantInfo.getAttributes().iterator();
        while (it3.hasNext()) {
            RestAttributes restAttributes = (RestAttributes) this.restAttributeTransformer.transform((com.swiggy.presentation.food.v2.RestAttributes) it3.next());
            if (restAttributes != null) {
                arrayList3.add(restAttributes);
            }
        }
        restaurant.attributes = arrayList3;
        restaurant.mRibbonsList = arrayList2;
        restaurant.mRestaurantSlugString = restaurantInfo.getSlug_string();
        restaurant.multiOutlet = restaurantInfo.getMulti_outlet();
        restaurant.newUserDefaultString = restaurantInfo.getNew_user_default_string();
        ArrayList<MenuRatingDisposition> arrayList4 = new ArrayList<>();
        Iterator<T> it4 = restaurantInfo.getRating_disposition_list().iterator();
        while (it4.hasNext()) {
            MenuRatingDisposition menuRatingDisposition = (MenuRatingDisposition) this.ratingDispositionTransformer.transform((RatingDisposition) it4.next());
            if (menuRatingDisposition != null) {
                arrayList4.add(menuRatingDisposition);
            }
        }
        restaurant.ratingDispositionList = arrayList4;
        restaurant.isCafe = restaurantInfo.getIs_cafe();
        restaurant.unOrderableMessage = restaurantInfo.getUnorderable_message();
        restaurant.mIsOpen = restaurantInfo.getIs_open();
        ArrayList arrayList5 = new ArrayList();
        Iterator<T> it5 = restaurantInfo.getLabels().iterator();
        while (it5.hasNext()) {
            in.swiggy.android.tejas.commons.oldapi.models.restaurant.j jVar = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.j) this.labelTransformer.transform((RestaurantLabel) it5.next());
            if (jVar != null) {
                arrayList5.add(jVar);
            }
        }
        in.swiggy.android.tejas.commons.transformers.c cVar6 = this.headerBannerTransformer;
        HeaderBanner header_banner = restaurantInfo.getHeader_banner();
        if (header_banner == null) {
            header_banner = new HeaderBanner(null, null, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 31, null);
        }
        restaurant.headerBanner = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.HeaderBanner) cVar6.transform(header_banner);
        ArrayList arrayList6 = new ArrayList();
        Iterator<T> it6 = restaurantInfo.getExpectation_notifiers().iterator();
        while (it6.hasNext()) {
            ExpectationNotifier expectationNotifier = (ExpectationNotifier) this.expectationNotifierTransformer.transform((com.swiggy.presentation.food.v2.ExpectationNotifier) it6.next());
            if (expectationNotifier != null) {
                arrayList6.add(expectationNotifier);
            }
        }
        restaurant.expectationNotifiers = arrayList6;
        ArrayList arrayList7 = new ArrayList();
        Iterator<T> it7 = restaurantInfo.getTrade_campaign_headers_v2().iterator();
        while (it7.hasNext()) {
            TradeCampaignHeader tradeCampaignHeader = (TradeCampaignHeader) this.tradeCampaignHeaderTransformer.transform((com.swiggy.presentation.food.v2.TradeCampaignHeader) it7.next());
            if (tradeCampaignHeader != null) {
                arrayList7.add(tradeCampaignHeader);
            }
        }
        restaurant.mTradeCampaignHeaders = arrayList7;
        ArrayList arrayList8 = new ArrayList();
        Iterator<T> it8 = restaurantInfo.getGeneral_purpose_info_list_v2().iterator();
        while (it8.hasNext()) {
            GpInfo gpInfo = (GpInfo) this.gpInfoTransformer.transform((GeneralPurposeOuterInfo) it8.next());
            if (gpInfo != null) {
                arrayList8.add(gpInfo);
            }
        }
        restaurant.gpInfoList = arrayList8;
        RestaurantInfo.Accessibility accessibility = restaurantInfo.getAccessibility();
        String alt_text = accessibility != null ? accessibility.getAlt_text() : null;
        if (alt_text == null) {
            alt_text = "";
        }
        restaurant.contentDescription = alt_text;
        RestaurantInfo.Accessibility accessibility2 = restaurantInfo.getAccessibility();
        String alt_text_cta = accessibility2 != null ? accessibility2.getAlt_text_cta() : null;
        restaurant.actionContentDescription = alt_text_cta != null ? alt_text_cta : "";
        restaurant.hasHealthyItems = Boolean.valueOf(restaurantInfo.getHas_healthy_items());
        restaurant.hasBestsellerItems = Boolean.valueOf(restaurantInfo.getHas_bestseller_items());
        restaurant.hasGuiltFreeItems = Boolean.valueOf(restaurantInfo.getHas_guiltfree_items());
        restaurant.isGuiltFreeBrand = Boolean.valueOf(restaurantInfo.getIs_guiltfree_brand());
        restaurant.hasKidsCategoryItems = Boolean.valueOf(restaurantInfo.getHas_kidscategory_items());
        restaurant.backgroundImage = restaurantInfo.getBackground_image();
        in.swiggy.android.tejas.commons.transformers.c cVar7 = this.nearestOutletBannerTransformer;
        NearestOutletNudge nearest_outlet_nudge = restaurantInfo.getNearest_outlet_nudge();
        if (nearest_outlet_nudge == null) {
            nearest_outlet_nudge = new NearestOutletNudge(null, null, null, null, 15, null);
        }
        restaurant.fasterOutletBanner = (FasterOutletBanner) cVar7.transform(nearest_outlet_nudge);
        restaurant.mCity = restaurantInfo.getCity();
        in.swiggy.android.tejas.commons.transformers.c cVar8 = this.readReviewsTransformer;
        Cta read_reviews_cta = restaurantInfo.getRead_reviews_cta();
        if (read_reviews_cta == null) {
            read_reviews_cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        restaurant.readReviewsCta = (ReadReviewsCta) cVar8.transform(read_reviews_cta);
        in.swiggy.android.tejas.commons.transformers.c cVar9 = this.reviewSummaryTransformer;
        ReviewsSummary reviews_summary = restaurantInfo.getReviews_summary();
        if (reviews_summary == null) {
            reviews_summary = new ReviewsSummary(0, null, null, false, null, 31, null);
        }
        restaurant.reviewSummary = (ReviewSummary) cVar9.transform(reviews_summary);
        restaurant.enableBulkEditQuantity = restaurantInfo.getEnable_menuv2_bulk_edit_quantity();
        in.swiggy.android.tejas.commons.transformers.c cVar10 = this.cartOrderabilityNudgeTransformer;
        CategoryOrderValueConstraints constraints = restaurantInfo.getConstraints();
        if (constraints == null) {
            constraints = new CategoryOrderValueConstraints(null, 0L, null, null, null, 31, null);
        }
        restaurant.cartOrderabilityNudge = (CartOrderabilityNudgeBanner) cVar10.transform(constraints);
        restaurant.restaurantDescription = restaurantInfo.getRestaurant_description();
        RestaurantCategory restaurant_category = restaurantInfo.getRestaurant_category();
        restaurant_category.getClass();
        restaurant.restaurantCategoryName = restaurant_category instanceof RestaurantCategory.Unrecognized ? "UNRECOGNIZED" : restaurant_category.toString();
        in.swiggy.android.tejas.commons.transformers.c cVar11 = this.helpCardTransformer;
        HelpCard help_card = restaurantInfo.getHelp_card();
        if (help_card == null) {
            help_card = new HelpCard(null, null, null, null, null, null, null, 127, null);
        }
        restaurant.helpCard = (HelpCardWidget) cVar11.transform(help_card);
        restaurant.menuType = (MenuType) this.menuTypeTransformer.transform(restaurantInfo.getMenu_page_display_type());
        in.swiggy.android.tejas.commons.transformers.c cVar12 = this.backgroundOverlayTransformer;
        BackgroundImageOverlayInfo background_image_overlay_info = restaurantInfo.getBackground_image_overlay_info();
        if (background_image_overlay_info == null) {
            background_image_overlay_info = new BackgroundImageOverlayInfo(false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, 31, null);
        }
        restaurant.restaurantBackgroundOverlay = (RestaurantBackgroundOverlay) cVar12.transform(background_image_overlay_info);
        in.swiggy.android.tejas.commons.transformers.c cVar13 = this.featuredSectionTransformer;
        FeaturedSectionInfo featured_section_info = restaurantInfo.getFeatured_section_info();
        if (featured_section_info == null) {
            featured_section_info = new FeaturedSectionInfo(false, null, null, 7, null);
        }
        restaurant.featuredSectionInfo = (FeaturedSection) cVar13.transform(featured_section_info);
        restaurant.campaignId = restaurantInfo.getCampaign_id();
        restaurant.disableSearch = Boolean.valueOf(restaurantInfo.getDisable_search());
        restaurant.hasBoltItems = Boolean.valueOf(restaurantInfo.getHas_bolt_items());
        in.swiggy.android.tejas.commons.transformers.c cVar14 = this.dishStyleTransformer;
        DishStyle dish_style = restaurantInfo.getDish_style();
        if (dish_style == null) {
            dish_style = new DishStyle(null, null, 3, null);
        }
        restaurant.dishStyle = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishStyle) cVar14.transform(dish_style);
        in.swiggy.android.tejas.commons.transformers.c cVar15 = this.ctaTransformer;
        Cta cta = restaurantInfo.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        restaurant.redirectionCta = (CTA) cVar15.transform(cta);
        List<PositionedWidgetBadgeList> widget_badges = restaurantInfo.getWidget_badges();
        ArrayList arrayList9 = new ArrayList();
        Iterator<T> it9 = widget_badges.iterator();
        while (it9.hasNext()) {
            in.swiggy.android.tejas.commons.oldapi.models.menu.d dVar = (in.swiggy.android.tejas.commons.oldapi.models.menu.d) this.widgetBadgesTransformer.transform((PositionedWidgetBadgeList) it9.next());
            if (dVar != null) {
                arrayList9.add(dVar);
            }
        }
        restaurant.widgetBadges = arrayList9;
        in.swiggy.android.tejas.commons.transformers.c cVar16 = this.ratingsPresentationConfigTransformer;
        RatingsPresentationConfig ratings_presentation_config2 = restaurantInfo.getRatings_presentation_config();
        if (ratings_presentation_config2 == null) {
            ratings_presentation_config2 = new RatingsPresentationConfig(null, null, null, null, null, null, null, null, null, 511, null);
        }
        restaurant.ratingPresentationConfig = (in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig) cVar16.transform(ratings_presentation_config2);
        restaurant.adTrackingID = restaurantInfo.getAd_tracking_id();
        restaurant.requestContexts = restaurantInfo.getRequest_contexts();
        restaurant.hasSurge = restaurantInfo.getHas_surge();
        ArrayList arrayList10 = new ArrayList();
        Iterator<T> it10 = restaurantInfo.getNudge_banners().iterator();
        while (it10.hasNext()) {
            MenuOfferNudge menuOfferNudge = (MenuOfferNudge) this.nudgeOfferBannerTransformer.transform((NudgeBanner) it10.next());
            if (menuOfferNudge != null) {
                arrayList10.add(menuOfferNudge);
            }
        }
        restaurant.nudgeBanners = arrayList10;
        restaurant.pocketHeroCartType = restaurantInfo.getPocket_hero_cart_type();
        restaurant.hideGroupOrder = Boolean.valueOf(restaurantInfo.getHide_group_order());
        restaurant.hideAdditionalOptions = Boolean.valueOf(restaurantInfo.getHide_additional_options());
        in.swiggy.android.tejas.commons.transformers.c cVar17 = this.slaTransformer;
        RestaurantSla sla = restaurantInfo.getSla();
        if (sla == null) {
            sla = new RestaurantSla(null, 0, 0, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, false, false, null, 0, null, null, null, null, 524287, null);
        }
        restaurant.sla = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla) cVar17.transform(sla);
        in.swiggy.android.tejas.commons.transformers.c cVar18 = this.availabilityTransformer;
        RestaurantAvailability availability = restaurantInfo.getAvailability();
        if (availability == null) {
            availability = new RestaurantAvailability(null, null, null, null, null, null, null, false, false, null, null, 2047, null);
        }
        restaurant.availability = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantAvailability) cVar18.transform(availability);
        in.swiggy.android.tejas.commons.transformers.c cVar19 = this.restaurantFeeTransformer;
        FeeDetails fee_details = restaurantInfo.getFee_details();
        if (fee_details == null) {
            fee_details = new FeeDetails(0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, 511, null);
        }
        restaurant.feeDetails = (RestaurantFee) cVar19.transform(fee_details);
        in.swiggy.android.tejas.commons.transformers.c cVar20 = this.swiggyOneInfoTransformer;
        LoyaltyDiscoverPresentationInfo loyalty_discover_presentation_info = restaurantInfo.getLoyalty_discover_presentation_info();
        if (loyalty_discover_presentation_info == null) {
            loyalty_discover_presentation_info = new LoyaltyDiscoverPresentationInfo(null, null, null, null, null, null, null, null, 255, null);
        }
        restaurant.swiggyOneInfo = (SwiggyOneInfo) cVar20.transform(loyalty_discover_presentation_info);
        in.swiggy.android.tejas.commons.transformers.c cVar21 = this.offerDescriptionTransformer;
        AggregatedDiscountInfo aggregated_discount_info_v2 = restaurantInfo.getAggregated_discount_info_v2();
        if (aggregated_discount_info_v2 == null) {
            aggregated_discount_info_v2 = new AggregatedDiscountInfo(null, null, null, null, false, null, null, null, null, 511, null);
        }
        restaurant.mAggregatedDiscountInfo = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfo) cVar21.transform(aggregated_discount_info_v2);
        in.swiggy.android.tejas.commons.transformers.c cVar22 = this.offerDescriptionV3Transformer;
        AggregatedDiscountInfoV3 aggregated_discount_info_v3 = restaurantInfo.getAggregated_discount_info_v3();
        if (aggregated_discount_info_v3 == null) {
            aggregated_discount_info_v3 = new AggregatedDiscountInfoV3(null, null, null, null, null, null, null, null, null, null, 1023, null);
        }
        restaurant.mAggregatedDiscountInfoV3 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3) cVar22.transform(aggregated_discount_info_v3);
        in.swiggy.android.tejas.commons.transformers.c cVar23 = this.offerDescriptionV4Transformer;
        AggregatedDiscountInfoV4 aggregated_discount_info_v4 = restaurantInfo.getAggregated_discount_info_v4();
        if (aggregated_discount_info_v4 == null) {
            aggregated_discount_info_v4 = new AggregatedDiscountInfoV4(null, null, null, 7, null);
        }
        restaurant.mAggregatedDiscountInfoV4 = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV4) cVar23.transform(aggregated_discount_info_v4);
        in.swiggy.android.tejas.commons.transformers.c cVar24 = this.restaurantBadgesTransformer;
        RestaurantBadges badges = restaurantInfo.getBadges();
        if (badges == null) {
            badges = new RestaurantBadges(null, null, null, 0, null, 31, null);
        }
        restaurant.restaurantBadges = (Badges) cVar24.transform(badges);
        in.swiggy.android.tejas.commons.transformers.c cVar25 = this.rxPersonalisationMarkerTransformer;
        RxPersonalizedMarker rx_personalized_marker = restaurantInfo.getRx_personalized_marker();
        if (rx_personalized_marker == null) {
            rx_personalized_marker = new RxPersonalizedMarker(null, null, null, null, null, null, null, null, 255, null);
        }
        restaurant.rxPersonalisationMarker = (RxPersonalisationMarker) cVar25.transform(rx_personalized_marker);
        in.swiggy.android.tejas.commons.transformers.c cVar26 = this.trainOrderDetailsDataTransformer;
        TrainOrderDetails train_order_details = restaurantInfo.getTrain_order_details();
        if (train_order_details == null) {
            train_order_details = new TrainOrderDetails(null, null, null, null, 15, null);
        }
        restaurant.trainOrderDetails = (TrainOrderDetailsData) cVar26.transform(train_order_details);
        in.swiggy.android.tejas.commons.transformers.c cVar27 = this.orderabilityCommunicationTransformer;
        OrderabilityCommunication orderability_communication = restaurantInfo.getOrderability_communication();
        if (orderability_communication == null) {
            orderability_communication = new OrderabilityCommunication(null, null, null, null, false, false, null, null, 255, null);
        }
        restaurant.orderabilityCommunication = (in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication) cVar27.transform(orderability_communication);
        in.swiggy.android.tejas.commons.transformers.c cVar28 = this.restaurantOfferPresentationTransformer;
        RestaurantOfferPresentationInfo restaurant_offer_presentation_info = restaurantInfo.getRestaurant_offer_presentation_info();
        if (restaurant_offer_presentation_info == null) {
            restaurant_offer_presentation_info = new RestaurantOfferPresentationInfo(null, null, 3, null);
        }
        restaurant.restaurantOfferPresentationInfo = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantOfferPresentationInfo) cVar28.transform(restaurant_offer_presentation_info);
        in.swiggy.android.tejas.commons.transformers.c cVar29 = this.pocketHeroMenuHeaderPopUpTransformer;
        PocketHeroMenuHeaderPopUp pocket_hero_menu_popup = restaurantInfo.getPocket_hero_menu_popup();
        if (pocket_hero_menu_popup == null) {
            pocket_hero_menu_popup = new PocketHeroMenuHeaderPopUp(null, null, false, null, null, null, null, null, null, 511, null);
        }
        restaurant.pocketHeroMenuPopup = (in.swiggy.android.tejas.commons.feature.menu.pockethero.PocketHeroMenuHeaderPopUp) cVar29.transform(pocket_hero_menu_popup);
        in.swiggy.android.tejas.commons.transformers.c cVar30 = this.menuHeaderLottieTransformer;
        MenuHeaderLottie menu_header_lottie = restaurantInfo.getMenu_header_lottie();
        if (menu_header_lottie == null) {
            menu_header_lottie = new MenuHeaderLottie(null, null, null, null, null, 31, null);
        }
        restaurant.menuHeaderLottie = (in.swiggy.android.tejas.commons.feature.menu.pockethero.MenuHeaderLottie) cVar30.transform(menu_header_lottie);
        restaurant.isFavourite = restaurantInfo.getFavourite();
        in.swiggy.android.tejas.commons.transformers.c cVar31 = this.ratingTransformer;
        UserLastRatingDetails user_last_rating_details = restaurantInfo.getUser_last_rating_details();
        if (user_last_rating_details == null) {
            user_last_rating_details = new UserLastRatingDetails(null, null, null, null, 15, null);
        }
        restaurant.userLastRatingDetails = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.UserLastRatingDetails) cVar31.transform(user_last_rating_details);
        in.swiggy.android.tejas.commons.transformers.c cVar32 = this.dishStyleTransformer;
        DishStyle dish_style2 = restaurantInfo.getDish_style();
        if (dish_style2 == null) {
            dish_style2 = new DishStyle(null, null, 3, null);
        }
        restaurant.dishStyle = (in.swiggy.android.tejas.commons.oldapi.models.restaurant.DishStyle) cVar32.transform(dish_style2);
        in.swiggy.android.tejas.commons.transformers.c cVar33 = this.ctaTransformer;
        Cta cta2 = restaurantInfo.getCta();
        if (cta2 == null) {
            cta2 = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        restaurant.redirectionCta = (CTA) cVar33.transform(cta2);
        in.swiggy.android.tejas.commons.transformers.c cVar34 = this.menuScrollConfigItemTransformer;
        MenuScrollConfig menu_scroll_config = restaurantInfo.getMenu_scroll_config();
        if (menu_scroll_config == null) {
            menu_scroll_config = new MenuScrollConfig(false, null, null, 7, null);
        }
        restaurant.menuScrollConfigItem = (in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig) cVar34.transform(menu_scroll_config);
        in.swiggy.android.tejas.commons.transformers.c cVar35 = this.restaurantFooterInfoTransformer;
        RestaurantFooterInfo restaurant_footer_info = restaurantInfo.getRestaurant_footer_info();
        if (restaurant_footer_info == null) {
            restaurant_footer_info = new RestaurantFooterInfo(null, null, null, 7, null);
        }
        restaurant.restaurantFooterInfoDto = (RestaurantFooterInfoDto) cVar35.transform(restaurant_footer_info);
        restaurant.showEoOffer = restaurantInfo.getShow_eo_offer();
        restaurant.hideRatings = restaurantInfo.getHide_ratings();
        List<PositionedWidgetBadgeList> widget_badges2 = restaurantInfo.getWidget_badges();
        ArrayList arrayList11 = new ArrayList();
        Iterator<T> it11 = widget_badges2.iterator();
        while (it11.hasNext()) {
            in.swiggy.android.tejas.commons.oldapi.models.menu.d dVar2 = (in.swiggy.android.tejas.commons.oldapi.models.menu.d) this.widgetBadgesTransformer.transform((PositionedWidgetBadgeList) it11.next());
            if (dVar2 != null) {
                arrayList11.add(dVar2);
            }
        }
        restaurant.widgetBadges = arrayList11;
        HashMap<String, RestaurantItemNudge> map = new HashMap<>();
        for (String str : restaurantInfo.getItem_nudges().keySet()) {
            ItemNudge itemNudge = restaurantInfo.getItem_nudges().get(str);
            if (itemNudge != null && (restaurantItemNudge = (RestaurantItemNudge) this.restaurantItemNudgeTransformer.transform(itemNudge)) != null) {
                map.put(str, restaurantItemNudge);
            }
        }
        restaurant.itemNudgesMap = map;
        restaurant.enableWidgetBadges = restaurantInfo.getEnable_widget_badges();
        List<PositionedWidgetBadgeList> widget_badges3 = restaurantInfo.getWidget_badges();
        ArrayList arrayList12 = new ArrayList();
        Iterator<T> it12 = widget_badges3.iterator();
        while (it12.hasNext()) {
            in.swiggy.android.tejas.commons.oldapi.models.menu.d dVar3 = (in.swiggy.android.tejas.commons.oldapi.models.menu.d) this.widgetBadgesTransformer.transform((PositionedWidgetBadgeList) it12.next());
            if (dVar3 != null) {
                arrayList12.add(dVar3);
            }
        }
        restaurant.widgetBadges = arrayList12;
        PriceComparisonComms price_comparison_comms = restaurantInfo.getPrice_comparison_comms();
        restaurant.priceComparisonComms = price_comparison_comms != null ? (in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms) this.priceComparisonCommsTransformer.transform(price_comparison_comms) : null;
        return restaurant;
    }
}
