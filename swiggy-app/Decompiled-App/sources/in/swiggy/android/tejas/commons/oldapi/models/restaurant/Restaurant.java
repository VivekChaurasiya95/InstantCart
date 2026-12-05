package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig;
import in.swiggy.android.tejas.commons.feature.listing.help.HelpCardWidget;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantFooterInfoDto;
import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.MenuHeaderLottie;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.PocketHeroMenuHeaderPopUp;
import in.swiggy.android.tejas.commons.feature.menu.reviews.model.ReadReviewsCta;
import in.swiggy.android.tejas.commons.feature.menu.reviews.model.ReviewSummary;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.oldapi.models.cart.Discount;
import in.swiggy.android.tejas.commons.oldapi.models.listing.LongDistanceData;
import in.swiggy.android.tejas.commons.oldapi.models.listing.MerchandizingDishesData;
import in.swiggy.android.tejas.commons.oldapi.models.listing.VideosListing;
import in.swiggy.android.tejas.commons.oldapi.models.menu.Category;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuRatingDisposition;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuScrollConfig;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class Restaurant implements Serializable {
    public static String OCCASION_RESTAURANT_NAME = "RESTAURANT_CATEGORY_BULKORDER";

    @SerializedName("alt_text_cta")
    public String actionContentDescription;

    @SerializedName("adTrackingID")
    public String adTrackingID;

    @SerializedName("differentiated_ui")
    public AdsUIData adsUI;

    @SerializedName(Constants.SessionReplay.OFFLINE_KEY_ATTRIBUTES)
    public List<RestAttributes> attributes;

    @SerializedName("availability")
    public RestaurantAvailability availability;

    @SerializedName("availability_serviceability_message")
    public String availabilityServiceabilityMessage;

    @SerializedName("avgRating")
    public String averageRating;

    @SerializedName("background_image")
    public String backgroundImage;

    @SerializedName("brand_header_text")
    public String brandHeaderText;

    @SerializedName("brandImageId")
    public String brandImageId;

    @SerializedName(FirebaseAnalytics.Param.CAMPAIGN_ID)
    public String campaignId;

    @SerializedName("category_order_value_constraints")
    public CartOrderabilityNudgeBanner cartOrderabilityNudge;

    @SerializedName("alt_text")
    public String contentDescription;

    @SerializedName("coverImageId")
    public String coverImageId;

    @SerializedName("cross_sell_enabled")
    public boolean crossSellEnabled;

    @SerializedName("cross_sell_theme")
    public String crossSellTheme;

    @SerializedName("cta")
    @Deprecated(since = "This CTA object hasn't been initialised in the RestaurantTransformer")
    public CTA cta;

    @SerializedName("disable_search")
    public Boolean disableSearch;

    @SerializedName("disabled_info")
    public RestaurantDisabledInfo disabledInfo;

    @SerializedName("dish_style")
    public DishStyle dishStyle;

    @SerializedName("enable_menuv2_bulk_edit_quantity")
    public boolean enableBulkEditQuantity;

    @SerializedName("enable_widget_badges")
    public boolean enableWidgetBadges;

    @SerializedName("expectationNotifiers")
    public List<ExpectationNotifier> expectationNotifiers;

    @SerializedName("external_ratings_image_url")
    public String externalRatingsImageUrl;

    @SerializedName("nearest_outlet_nudge")
    public FasterOutletBanner fasterOutletBanner;

    @SerializedName("featured_section_info")
    public FeaturedSection featuredSectionInfo;

    @SerializedName("feeDetails")
    public RestaurantFee feeDetails;

    @SerializedName("address")
    public String fullAddress;

    @SerializedName("gpInfoList")
    public List<GpInfo> gpInfoList;

    @SerializedName("hasBestsellerItems")
    public Boolean hasBestsellerItems;

    @SerializedName("has_bolt_items")
    public Boolean hasBoltItems;

    @SerializedName("has_guiltfree_items")
    public Boolean hasGuiltFreeItems;

    @SerializedName("hasHealthyItems")
    public Boolean hasHealthyItems;

    @SerializedName("has_kidscategory_items")
    public Boolean hasKidsCategoryItems;

    @SerializedName("hasSurge")
    public boolean hasSurge;

    @SerializedName("headerBanner")
    public HeaderBanner headerBanner;

    @SerializedName("helpCard")
    public HelpCardWidget helpCard;

    @SerializedName("hide_additional_options")
    public Boolean hideAdditionalOptions;

    @SerializedName("hide_group_order")
    public Boolean hideGroupOrder;

    @SerializedName("hide_ratings")
    public boolean hideRatings;

    @SerializedName(in.swiggy.android.tejas.commons.oldapi.models.reorder.a.CAFE_ORDER)
    public boolean isCafe;

    @SerializedName("is_guiltfree_brand")
    public Boolean isGuiltFreeBrand;

    @SerializedName("promoted")
    public boolean isPromoted;

    @SerializedName("sld")
    public boolean isSld;

    @SerializedName("isVeg")
    public boolean isVeg;

    @SerializedName("itemNudges")
    public HashMap<String, RestaurantItemNudge> itemNudgesMap;

    @SerializedName("lastMileTravelString")
    public String lastMileTravelString;

    @SerializedName(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY)
    public String locality;

    @SerializedName("longDistanceMeta")
    public LongDistanceData longDistanceData;

    @SerializedName("aggregatedDiscountInfoV2")
    public AggregatedDiscountInfo mAggregatedDiscountInfo;

    @SerializedName("aggregatedDiscountInfoV3")
    public AggregatedDiscountInfoV3 mAggregatedDiscountInfoV3;

    @SerializedName("aggregatedDiscountInfoV4")
    public AggregatedDiscountInfoV4 mAggregatedDiscountInfoV4;

    @SerializedName(EntityTileTextContainer.AREA)
    public String mArea;

    @SerializedName("avgRatingString")
    public String mAvgRatingString;

    @SerializedName("bgColor")
    public String mBGColor;

    @SerializedName("videos")
    public VideosListing mBigCardDisplayVideos;

    @SerializedName(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY)
    public String mCity;

    @SerializedName("costForTwo")
    public double mCostForTwo;

    @SerializedName("costForTwoMessage")
    public String mCostForTwoMessage;

    @SerializedName("costForTwoString")
    public String mCostForTwoString;

    @SerializedName("cuisine")
    public String[] mCuisine;

    @SerializedName("cuisines")
    public String[] mCuisinesList;

    @SerializedName("deliveryCharge")
    public double mDeliveryCharge;

    @SerializedName("ruleDiscount")
    public Discount mDiscount;

    @SerializedName("deliveryTime")
    public int mEstimatedDeliveryTimeInMinutes;

    @SerializedName("id")
    public String mId;

    @SerializedName("cloudinaryImageId")
    public String mImagePath;

    @SerializedName("cloudinary_image_id")
    public String mImagePath1;

    @SerializedName("opened")
    public boolean mIsOpen;

    @SerializedName("tmpClosed")
    public boolean mIsTmpClosed;

    @SerializedName("logo")
    public String mLogo;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    public MerchandizingDishesData mMerchandizingDishesData;

    @SerializedName("minimumOrder")
    public double mMinimumOrder;

    @SerializedName("name")
    public String mName;

    @SerializedName("nextOpen")
    public String mNextAvailableSlot;

    @SerializedName("nextCloseMessage")
    public String mNextCloseMessage;

    @SerializedName("nextOpenMessage")
    public String mNextOpenMessage;

    @SerializedName("avg_rating")
    public String mPopularity;

    @SerializedName("slugs")
    public RestaurantSlug mRestaurantSlug;

    @SerializedName("slug")
    public String mRestaurantSlugString;

    @SerializedName("ribbon")
    public List<RibbonInfo> mRibbonsList;

    @SerializedName("signatures")
    public Map<String, String> mSignatures;

    @SerializedName("slaString")
    public String mSlaString;
    private transient List<RestaurantChain> mTempChainComponentList;

    @SerializedName("totalRatingsString")
    public String mTotalRatingsString;

    @SerializedName("uuid")
    public String mUuid;

    @SerializedName("maxDeliveryTime")
    public int maxDeliveryTime;

    @SerializedName("media_items")
    public List<MediaItem> mediaItems;

    @SerializedName("menu_header_lottie")
    public MenuHeaderLottie menuHeaderLottie;

    @SerializedName("menu_scroll_config")
    public MenuScrollConfig menuScrollConfigItem;

    @SerializedName("menu_page_display_type")
    public MenuType menuType;

    @SerializedName("minDeliveryTime")
    public int minDeliveryTime;

    @SerializedName("multiOutlet")
    public boolean multiOutlet;

    @SerializedName("area_name")
    public String newAreaName;

    @SerializedName("newUserDefaultStr")
    public String newUserDefaultString;

    @SerializedName("nudgeBanners")
    public List<MenuOfferNudge> nudgeBanners;

    @SerializedName("occasion_date")
    public long occasionDate;

    @SerializedName("orderabilityCommunication")
    public OrderabilityCommunication orderabilityCommunication;

    @SerializedName("parentId")
    public String parentId;

    @SerializedName("pocket_hero_cart_type")
    public String pocketHeroCartType;

    @SerializedName("pocket_hero_menu_popup")
    public PocketHeroMenuHeaderPopUp pocketHeroMenuPopup;

    @SerializedName("price_comparison_comms")
    public PriceComparisonComms priceComparisonComms;

    @SerializedName("ratings_presentation_config")
    public RatingsPresentationConfig ratingPresentationConfig;

    @SerializedName("rating_slab")
    public RatingSlab ratingslab;

    @SerializedName("read_reviews_cta")
    public ReadReviewsCta readReviewsCta;

    @SerializedName("redirectionCta")
    public in.swiggy.android.tejas.commons.listing.cta.model.CTA redirectionCta;

    @SerializedName("menu_cart_reject_relevance")
    public Relevance relevance;

    @SerializedName("request_contexts")
    public List<String> requestContexts;

    @SerializedName("background_image_overlay_info")
    public RestaurantBackgroundOverlay restaurantBackgroundOverlay;

    @SerializedName("badges")
    public Badges restaurantBadges;

    @SerializedName("restaurantCategoryName")
    public String restaurantCategoryName;

    @SerializedName("restaurantDescription")
    public String restaurantDescription;

    @SerializedName("restaurant_display_type")
    public RestaurantDisplayType restaurantDisplayType;

    @SerializedName("restaurant_footer_info")
    public RestaurantFooterInfoDto restaurantFooterInfoDto;

    @SerializedName("restaurant_offer_presentation_info")
    public RestaurantOfferPresentationInfo restaurantOfferPresentationInfo;

    @SerializedName("review_summary")
    public ReviewSummary reviewSummary;

    @SerializedName("rx_personalized_marker")
    public RxPersonalisationMarker rxPersonalisationMarker;

    @SerializedName("show_eo_offer")
    public boolean showEoOffer;

    @SerializedName("show_all_outlet")
    public ShowMoreOutletsData showMoreOutlets;

    @SerializedName("similarRestaurantAvailable")
    public boolean similarRestaurantAvailable;

    @SerializedName("sla")
    public RestaurantSla sla;

    @SerializedName("loyaltyDiscoverPresentationInfo")
    public SwiggyOneInfo swiggyOneInfo;

    @SerializedName("textColor")
    public String textColor;

    @SerializedName("widget_theme")
    public ThemeType themeType;

    @SerializedName("totalRatings")
    public String totalRatings;

    @SerializedName("train_order_details")
    public TrainOrderDetailsData trainOrderDetails;

    @SerializedName("unOrderableMessage")
    public String unOrderableMessage;

    @SerializedName("userLastRatingDetails")
    public UserLastRatingDetails userLastRatingDetails;
    public transient List<in.swiggy.android.tejas.commons.oldapi.models.menu.d> widgetBadges;

    @SerializedName("ratingDispositionsList")
    public ArrayList<MenuRatingDisposition> ratingDispositionList = new ArrayList<>(1);

    @SerializedName("tradeCampaignHeaders")
    public List<TradeCampaignHeader> mTradeCampaignHeaders = new ArrayList(1);

    @SerializedName("chain")
    public List<Restaurant> mRestaurantChains = new ArrayList();

    @SerializedName("chains")
    public List<RestaurantChain> mChainComponentsList = new ArrayList();

    @SerializedName("favourite")
    public boolean isFavourite = false;

    @SerializedName("unserviceable")
    public boolean isUnserviceable = false;

    @SerializedName("long_distance")
    public boolean mIsLongDistance = false;
    public transient boolean mFakeRestaurant = false;
    private transient HashMap<Integer, Discount> mListCategoryDiscount = new HashMap<>();
    private transient LinkedHashMap<Category, List<MenuItem>> mCategoryToListMenuItemMapping = null;
    private transient LinkedHashMap<Category, List<MenuItem>> mCategoryToRecoListMenuItemMapping = null;
    public String corporatePasscode = null;

    public final String a() {
        return this.isPromoted ? "ad" : "organic";
    }

    public final String b() {
        return com.bumptech.glide.d.d0(this.newAreaName) ? this.newAreaName : this.mArea;
    }

    public final String c() {
        String[] strArr = this.mCuisine;
        if (strArr != null && strArr.length > 0) {
            return com.bumptech.glide.d.i0(", ", strArr.length, strArr);
        }
        String[] strArr2 = this.mCuisinesList;
        return (strArr2 == null || strArr2.length <= 0) ? "" : com.bumptech.glide.d.i0(", ", strArr2.length, strArr2);
    }

    public final String d(int i2) {
        String[] strArr = this.mCuisine;
        if (strArr != null && strArr.length > 0) {
            return com.bumptech.glide.d.i0(", ", strArr.length, strArr);
        }
        String[] strArr2 = this.mCuisinesList;
        return (strArr2 == null || strArr2.length <= 0) ? "" : com.bumptech.glide.d.i0(", ", Math.min(strArr2.length, i2), strArr2);
    }

    public final MovComputationType e() {
        RestaurantItemNudge restaurantItemNudgeM = m();
        return restaurantItemNudgeM != null ? restaurantItemNudgeM.getMovComputationType() : MovComputationType.MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE;
    }

    public final Double f() {
        RestaurantItemNudge restaurantItemNudgeM = m();
        return (restaurantItemNudgeM == null || restaurantItemNudgeM.getMaxValue() == null) ? Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) : restaurantItemNudgeM.getMaxValue();
    }

    public final String g() {
        Badges badges = this.restaurantBadges;
        return (badges == null || badges.getImageBadges() == null || this.restaurantBadges.getImageBadges().isEmpty()) ? "" : ((ImageBadge) this.restaurantBadges.getImageBadges().get(0)).getImageId();
    }

    public final String h() {
        if (com.bumptech.glide.d.d0(this.lastMileTravelString)) {
            return this.lastMileTravelString;
        }
        RestaurantSla restaurantSla = this.sla;
        if (restaurantSla != null) {
            return restaurantSla.lastMileDistanceString;
        }
        return null;
    }

    public final String i() {
        RestaurantAvailability restaurantAvailability = this.availability;
        if (restaurantAvailability == null || com.bumptech.glide.d.a0(restaurantAvailability.nextCloseMessage)) {
            return !com.bumptech.glide.d.a0(this.mNextCloseMessage) ? this.mNextCloseMessage : "";
        }
        return this.availability.nextCloseMessage;
    }

    public final TextMessage j() {
        OrderabilityCommunication orderabilityCommunication = this.orderabilityCommunication;
        return (orderabilityCommunication == null || orderabilityCommunication.getMessage() == null || com.bumptech.glide.d.a0(this.orderabilityCommunication.getMessage().getText())) ? new TextMessage("", null) : this.orderabilityCommunication.getMessage();
    }

    public final String k() {
        RestaurantSla restaurantSla = this.sla;
        String str = (restaurantSla == null || !com.bumptech.glide.d.e0(restaurantSla.slaString)) ? null : this.sla.slaString;
        if (com.bumptech.glide.d.a0(str) && com.bumptech.glide.d.e0(this.mSlaString)) {
            str = this.mSlaString;
        }
        return com.bumptech.glide.d.a0(str) ? n() : str;
    }

    public final String l() {
        if (com.bumptech.glide.d.e0(this.mAvgRatingString)) {
            return this.mAvgRatingString;
        }
        return com.bumptech.glide.d.e0(this.mPopularity) ? this.mPopularity : this.averageRating;
    }

    public final RestaurantItemNudge m() {
        HashMap<String, RestaurantItemNudge> map = this.itemNudgesMap;
        if (map != null) {
            return map.get(in.swiggy.android.tejas.commons.oldapi.utils.a.EO);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    public final String n() {
        String strValueOf;
        int i2;
        int i3;
        RestaurantSla restaurantSla = this.sla;
        if (restaurantSla != null) {
            int i4 = restaurantSla.minDeliveryTime;
            if (i4 <= 0 || (i3 = restaurantSla.maxDeliveryTime) <= 0 || i3 <= i4) {
                int i5 = restaurantSla.deliveryTime;
                if (i5 > 0) {
                    strValueOf = String.valueOf(i5);
                } else {
                    strValueOf = null;
                }
            } else {
                strValueOf = String.valueOf(this.sla.minDeliveryTime) + "-" + String.valueOf(this.sla.maxDeliveryTime);
            }
        } else {
            int i6 = this.minDeliveryTime;
            if (i6 <= 0 || (i2 = this.maxDeliveryTime) <= 0 || i2 <= i6) {
                int i7 = this.mEstimatedDeliveryTimeInMinutes;
                if (i7 > 0) {
                    strValueOf = String.valueOf(i7);
                } else {
                    strValueOf = null;
                }
            } else {
                strValueOf = String.valueOf(this.minDeliveryTime) + "-" + String.valueOf(this.maxDeliveryTime);
            }
        }
        return com.bumptech.glide.d.e0(strValueOf) ? androidx.camera.camera2.internal.l.o(strValueOf, " mins") : strValueOf;
    }

    public final String o() {
        RestaurantSla restaurantSla = this.sla;
        String lowerCase = (restaurantSla == null || !com.bumptech.glide.d.e0(restaurantSla.slaString)) ? null : this.sla.slaString.toLowerCase();
        if (com.bumptech.glide.d.a0(lowerCase) && com.bumptech.glide.d.e0(this.mSlaString)) {
            lowerCase = this.mSlaString.toLowerCase();
        }
        return com.bumptech.glide.d.a0(lowerCase) ? n() : lowerCase;
    }

    public final boolean p() {
        String str = this.restaurantCategoryName;
        return str != null && str.equals(OCCASION_RESTAURANT_NAME);
    }

    public final boolean q() {
        RestaurantAvailability restaurantAvailability = this.availability;
        if (restaurantAvailability != null) {
            return restaurantAvailability.isOpen && r();
        }
        return this.mIsOpen && r();
    }

    public final boolean r() {
        RestaurantSla restaurantSla = this.sla;
        if (restaurantSla != null) {
            return restaurantSla.serviceability.equalsIgnoreCase("SERVICEABLE");
        }
        return (this.mIsTmpClosed || this.isUnserviceable) ? false : true;
    }

    public final boolean s() {
        return !r();
    }

    public final boolean t() {
        RestaurantSla restaurantSla;
        IconType iconType;
        SwiggyOneInfo swiggyOneInfo = this.swiggyOneInfo;
        return (swiggyOneInfo == null || swiggyOneInfo.getBadgeType() == null || (restaurantSla = this.sla) == null || (iconType = restaurantSla.iconType) == null || iconType != IconType.ICON_TYPE_EXPRESS || this.swiggyOneInfo.getBadgeType().intValue() != SwiggyOneBadgeType.BADGE_TYPE_ONE_BLACK.getBadgeType()) ? false : true;
    }

    public final String toString() {
        return m.t().c(this);
    }
}
