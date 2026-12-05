package com.swiggy.presentation.food.v2;

import com.appsflyer.attribution.RequestError;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.HelpCard;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import com.swiggy.gandalf.widgets.v2.cp;
import com.swiggy.ordercategoryservice.v1.RestaurantCategory;
import com.swiggy.rng.growth.offersfoodbusiness.v1.AggregatedDiscountInfoV3;
import com.swiggy.rng.growth.offersfoodbusiness.v1.AggregatedDiscountInfoV4;
import com.swiggy.rng.growth.offersfoodbusiness.v1.LoyaltyDiscoverPresentationInfo;
import com.swiggy.sand.badges.v1.BadgesEntityResponse;
import com.swiggy.storefront.checkout.foodbl.v1.DiscoverCartOrderabilityResponse;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
public final class ga extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27138a;
    public final Lazy b;

    public ga(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.food.v2.RestaurantInfo", syntax, (Object) null, "swiggy/presentation/food/v2/restaurant.proto");
        this.f27138a = LazyKt.lazy(new cp(26));
        this.b = LazyKt.lazy(new cp(27));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RatingSlab.RATING_SLAB_INVALID rating_slab_invalid = RatingSlab.RATING_SLAB_INVALID.INSTANCE;
        ArrayList arrayList12 = new ArrayList();
        RestaurantCategory.RESTAURANT_CATEGORY_INVALID restaurant_category_invalid = RestaurantCategory.RESTAURANT_CATEGORY_INVALID.INSTANCE;
        RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID restaurant_display_type_invalid = RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE;
        ArrayList arrayList13 = new ArrayList();
        ArrayList arrayList14 = new ArrayList();
        RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_INVALID ratings_display_preference_invalid = RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_INVALID.INSTANCE;
        ArrayList arrayList15 = arrayList3;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        MenuPageDisplayType.MENU_PAGE_DISPLAY_TYPE_INVALID menu_page_display_type_invalid = MenuPageDisplayType.MENU_PAGE_DISPLAY_TYPE_INVALID.INSTANCE;
        ArrayList arrayList16 = new ArrayList();
        ArrayList arrayList17 = arrayList5;
        ArrayList arrayList18 = new ArrayList();
        ArrayList arrayList19 = arrayList6;
        ArrayList arrayList20 = new ArrayList();
        ArrayList arrayList21 = arrayList7;
        ArrayList arrayList22 = arrayList8;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        String strDecode12 = strDecode11;
        String strDecode13 = strDecode12;
        String strDecode14 = strDecode13;
        String strDecode15 = strDecode14;
        String strDecode16 = strDecode15;
        String strDecode17 = strDecode16;
        String strDecode18 = strDecode17;
        String strDecode19 = strDecode18;
        String strDecode20 = strDecode19;
        String strDecode21 = strDecode20;
        String strDecode22 = strDecode21;
        String strDecode23 = strDecode22;
        String strDecode24 = strDecode23;
        String strDecode25 = strDecode24;
        String strDecode26 = strDecode25;
        String strDecode27 = strDecode26;
        String strDecode28 = strDecode27;
        String strDecode29 = strDecode28;
        String strDecode30 = strDecode29;
        RestaurantSlugs restaurantSlugsDecode = null;
        FeeDetails feeDetailsDecode = null;
        RestaurantSla restaurantSlaDecode = null;
        RestaurantAvailability restaurantAvailabilityDecode = null;
        AggregatedDiscountInfo aggregatedDiscountInfoDecode = null;
        RestaurantBadges restaurantBadgesDecode = null;
        ToolTip toolTipDecode = null;
        UserLastRatingDetails userLastRatingDetailsDecode = null;
        PreOrderSlot preOrderSlotDecode = null;
        RestaurantTakeawayInfo restaurantTakeawayInfoDecode = null;
        AggregatedDiscountInfo aggregatedDiscountInfoDecode2 = null;
        HeaderBanner headerBannerDecode = null;
        BadgesEntityResponse badgesEntityResponseDecode = null;
        RestaurantInfo.Accessibility accessibilityDecode = null;
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3Decode = null;
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfoDecode = null;
        OrderabilityCommunication orderabilityCommunicationDecode = null;
        BrandPages brandPagesDecode = null;
        NearestOutletNudge nearestOutletNudgeDecode = null;
        Cta ctaDecode = null;
        DisabledInfo disabledInfoDecode = null;
        Cta ctaDecode2 = null;
        AdsUI adsUIDecode = null;
        ReviewsSummary reviewsSummaryDecode = null;
        DiscoverCartOrderabilityResponse discoverCartOrderabilityResponseDecode = null;
        ShowAllOutlet showAllOutletDecode = null;
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4Decode = null;
        RxPersonalizedMarker rxPersonalizedMarkerDecode = null;
        HelpCard helpCardDecode = null;
        CategoryOrderValueConstraints categoryOrderValueConstraintsDecode = null;
        RestaurantOfferPresentationInfo restaurantOfferPresentationInfoDecode = null;
        TrainOrderDetails trainOrderDetailsDecode = null;
        ExternalRatings externalRatingsDecode = null;
        BackgroundImageOverlayInfo backgroundImageOverlayInfoDecode = null;
        PocketHeroMenuHeaderDropDown pocketHeroMenuHeaderDropDownDecode = null;
        PocketHeroToolTip pocketHeroToolTipDecode = null;
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUpDecode = null;
        MenuHeaderLottie menuHeaderLottieDecode = null;
        FeaturedSectionInfo featuredSectionInfoDecode = null;
        StaticRestaurantInfo staticRestaurantInfoDecode = null;
        DishStyle dishStyleDecode = null;
        MenuScrollConfig menuScrollConfigDecode = null;
        RatingsPresentationConfig ratingsPresentationConfigDecode = null;
        RestaurantFooterInfo restaurantFooterInfoDecode = null;
        PriceComparisonComms priceComparisonCommsDecode = null;
        TimingsInfo timingsInfoDecode = null;
        DynamicSla dynamicSlaDecode = null;
        float fFloatValue = 0.0f;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        boolean zBooleanValue5 = false;
        boolean zBooleanValue6 = false;
        boolean zBooleanValue7 = false;
        boolean zBooleanValue8 = false;
        boolean zBooleanValue9 = false;
        boolean zBooleanValue10 = false;
        boolean zBooleanValue11 = false;
        int iIntValue = 0;
        boolean zBooleanValue12 = false;
        boolean zBooleanValue13 = false;
        boolean zBooleanValue14 = false;
        boolean zBooleanValue15 = false;
        boolean zBooleanValue16 = false;
        boolean zBooleanValue17 = false;
        boolean zBooleanValue18 = false;
        boolean zBooleanValue19 = false;
        boolean zBooleanValue20 = false;
        boolean zBooleanValue21 = false;
        boolean zBooleanValue22 = false;
        boolean zBooleanValue23 = false;
        boolean zBooleanValue24 = false;
        boolean zBooleanValue25 = false;
        boolean zBooleanValue26 = false;
        boolean zBooleanValue27 = false;
        boolean zBooleanValue28 = false;
        boolean zBooleanValue29 = false;
        long jLongValue = 0;
        MenuPageDisplayType menuPageDisplayTypeDecode = menu_page_display_type_invalid;
        String strDecode31 = strDecode30;
        String strDecode32 = strDecode31;
        String strDecode33 = strDecode32;
        String strDecode34 = strDecode33;
        String strDecode35 = strDecode34;
        RatingsDisplayPreference ratingsDisplayPreferenceDecode = ratings_display_preference_invalid;
        RestaurantDisplayType restaurantDisplayTypeDecode = restaurant_display_type_invalid;
        RestaurantCategory restaurantCategoryDecode = restaurant_category_invalid;
        RatingSlab ratingSlabDecode = rating_slab_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantInfo(strDecode31, strDecode32, strDecode33, restaurantSlugsDecode, strDecode34, strDecode35, strDecode, strDecode2, strDecode3, strDecode4, strDecode5, arrayList15, fFloatValue, zBooleanValue, zBooleanValue2, feeDetailsDecode, jLongValue, strDecode6, strDecode7, zBooleanValue3, strDecode8, restaurantSlaDecode, restaurantAvailabilityDecode, aggregatedDiscountInfoDecode, restaurantBadgesDecode, zBooleanValue4, zBooleanValue5, toolTipDecode, arrayList4, strDecode9, zBooleanValue6, zBooleanValue7, strDecode10, strDecode11, arrayList17, userLastRatingDetailsDecode, zBooleanValue8, preOrderSlotDecode, zBooleanValue9, zBooleanValue10, restaurantTakeawayInfoDecode, strDecode12, strDecode13, zBooleanValue11, arrayList19, strDecode14, iIntValue, aggregatedDiscountInfoDecode2, zBooleanValue12, strDecode15, strDecode16, strDecode17, strDecode18, arrayList21, zBooleanValue13, headerBannerDecode, arrayList22, arrayList9, arrayList10, arrayList11, linkedHashMap, badgesEntityResponseDecode, strDecode19, accessibilityDecode, aggregatedDiscountInfoV3Decode, loyaltyDiscoverPresentationInfoDecode, ratingSlabDecode, strDecode20, arrayList12, zBooleanValue14, restaurantCategoryDecode, strDecode21, orderabilityCommunicationDecode, zBooleanValue15, zBooleanValue16, zBooleanValue17, strDecode22, brandPagesDecode, nearestOutletNudgeDecode, ctaDecode, disabledInfoDecode, ctaDecode2, adsUIDecode, reviewsSummaryDecode, discoverCartOrderabilityResponseDecode, restaurantDisplayTypeDecode, arrayList13, showAllOutletDecode, zBooleanValue18, arrayList14, aggregatedDiscountInfoV4Decode, strDecode23, strDecode24, rxPersonalizedMarkerDecode, strDecode25, helpCardDecode, categoryOrderValueConstraintsDecode, zBooleanValue19, restaurantOfferPresentationInfoDecode, zBooleanValue20, trainOrderDetailsDecode, externalRatingsDecode, ratingsDisplayPreferenceDecode, backgroundImageOverlayInfoDecode, pocketHeroMenuHeaderDropDownDecode, pocketHeroToolTipDecode, linkedHashMap2, menuPageDisplayTypeDecode, pocketHeroMenuHeaderPopUpDecode, strDecode26, menuHeaderLottieDecode, featuredSectionInfoDecode, strDecode27, zBooleanValue21, zBooleanValue22, zBooleanValue23, arrayList16, zBooleanValue24, zBooleanValue25, staticRestaurantInfoDecode, dishStyleDecode, menuScrollConfigDecode, ratingsPresentationConfigDecode, zBooleanValue26, restaurantFooterInfoDecode, priceComparisonCommsDecode, arrayList18, zBooleanValue27, zBooleanValue28, timingsInfoDecode, strDecode28, strDecode29, strDecode30, arrayList20, dynamicSlaDecode, zBooleanValue29, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    strDecode31 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    strDecode32 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    strDecode33 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    restaurantSlugsDecode = RestaurantSlugs.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    strDecode34 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    strDecode35 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 12:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    arrayList = arrayList15;
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 13:
                    arrayList2 = arrayList17;
                    fFloatValue = ProtoAdapter.FLOAT.decode(protoReader).floatValue();
                    arrayList = arrayList15;
                    break;
                case 14:
                    arrayList2 = arrayList17;
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    break;
                case 15:
                    arrayList2 = arrayList17;
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    break;
                case 16:
                    arrayList2 = arrayList17;
                    feeDetailsDecode = FeeDetails.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    break;
                case 17:
                    arrayList2 = arrayList17;
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    arrayList = arrayList15;
                    break;
                case 18:
                    arrayList2 = arrayList17;
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    arrayList2 = arrayList17;
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    break;
                case 20:
                    arrayList2 = arrayList17;
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    break;
                case 21:
                    arrayList2 = arrayList17;
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    break;
                case 22:
                    arrayList2 = arrayList17;
                    restaurantSlaDecode = RestaurantSla.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    break;
                case 23:
                    arrayList2 = arrayList17;
                    restaurantAvailabilityDecode = RestaurantAvailability.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    break;
                case 24:
                    arrayList2 = arrayList17;
                    aggregatedDiscountInfoDecode = AggregatedDiscountInfo.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    break;
                case 25:
                    arrayList2 = arrayList17;
                    restaurantBadgesDecode = RestaurantBadges.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    break;
                case 26:
                    arrayList2 = arrayList17;
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    arrayList2 = arrayList17;
                    zBooleanValue5 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    break;
                case 28:
                    arrayList2 = arrayList17;
                    toolTipDecode = ToolTip.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    break;
                case 29:
                    arrayList2 = arrayList17;
                    arrayList4.add(Ribbon.ADAPTER.decode(protoReader));
                    arrayList = arrayList15;
                    break;
                case 30:
                    arrayList2 = arrayList17;
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    break;
                case 31:
                    arrayList2 = arrayList17;
                    zBooleanValue6 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    break;
                case 32:
                    arrayList2 = arrayList17;
                    zBooleanValue7 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    break;
                case 33:
                    arrayList2 = arrayList17;
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    break;
                case 34:
                    arrayList2 = arrayList17;
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    arrayList2 = arrayList17;
                    arrayList2.add(RatingDisposition.ADAPTER.decode(protoReader));
                    arrayList = arrayList15;
                    break;
                case 36:
                    arrayList19 = arrayList19;
                    userLastRatingDetailsDecode = UserLastRatingDetails.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    break;
                case 37:
                    arrayList19 = arrayList19;
                    zBooleanValue8 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    break;
                case 38:
                    arrayList19 = arrayList19;
                    preOrderSlotDecode = PreOrderSlot.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    break;
                case 39:
                    arrayList19 = arrayList19;
                    zBooleanValue9 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    break;
                case 40:
                    arrayList19 = arrayList19;
                    zBooleanValue10 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    arrayList19 = arrayList19;
                    restaurantTakeawayInfoDecode = RestaurantTakeawayInfo.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    break;
                case 42:
                    arrayList19 = arrayList19;
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    break;
                case 43:
                    arrayList19 = arrayList19;
                    strDecode13 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    break;
                case 44:
                    arrayList19 = arrayList19;
                    zBooleanValue11 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    break;
                case 45:
                    arrayList19 = arrayList19;
                    arrayList19.add(RestaurantLabel.ADAPTER.decode(protoReader));
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    break;
                case 46:
                    arrayList21 = arrayList21;
                    strDecode14 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    break;
                case 47:
                    arrayList21 = arrayList21;
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    arrayList21 = arrayList21;
                    aggregatedDiscountInfoDecode2 = AggregatedDiscountInfo.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    break;
                case 49:
                    arrayList21 = arrayList21;
                    zBooleanValue12 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    break;
                case 50:
                    arrayList21 = arrayList21;
                    strDecode15 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    break;
                case 51:
                    arrayList21 = arrayList21;
                    strDecode16 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    break;
                case 52:
                    arrayList21 = arrayList21;
                    strDecode17 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    break;
                case 53:
                    arrayList21 = arrayList21;
                    strDecode18 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    break;
                case 54:
                    arrayList21 = arrayList21;
                    arrayList21.add(NudgeBanner.ADAPTER.decode(protoReader));
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    break;
                case 55:
                    arrayList22 = arrayList22;
                    zBooleanValue13 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    break;
                case 56:
                    arrayList22 = arrayList22;
                    headerBannerDecode = HeaderBanner.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    break;
                case 57:
                    arrayList22 = arrayList22;
                    arrayList22.add(GeneralPurposeInfo.ADAPTER.decode(protoReader));
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    break;
                case 58:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList9.add(ExpectationNotifier.ADAPTER.decode(protoReader));
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 59:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList10.add(TradeCampaignHeader.ADAPTER.decode(protoReader));
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList11.add(GeneralPurposeOuterInfo.ADAPTER.decode(protoReader));
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 61:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27138a.getF87262a()).decode(protoReader));
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 62:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    badgesEntityResponseDecode = BadgesEntityResponse.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    strDecode19 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 64:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    accessibilityDecode = RestaurantInfo.Accessibility.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 65:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    aggregatedDiscountInfoV3Decode = AggregatedDiscountInfoV3.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 66:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    loyaltyDiscoverPresentationInfoDecode = LoyaltyDiscoverPresentationInfo.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 67:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    try {
                        ratingSlabDecode = RatingSlab.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 68:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    strDecode20 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 69:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList12.add(RestAttributes.ADAPTER.decode(protoReader));
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    zBooleanValue14 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 71:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    try {
                        restaurantCategoryDecode = RestaurantCategory.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 72:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    strDecode21 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 73:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    orderabilityCommunicationDecode = OrderabilityCommunication.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 74:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    zBooleanValue15 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 75:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    zBooleanValue16 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 76:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    zBooleanValue17 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 77:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    strDecode22 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 78:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    brandPagesDecode = BrandPages.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 79:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    nearestOutletNudgeDecode = NearestOutletNudge.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 81:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    disabledInfoDecode = DisabledInfo.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 82:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    ctaDecode2 = Cta.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 83:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    adsUIDecode = AdsUI.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 84:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    reviewsSummaryDecode = ReviewsSummary.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 85:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    discoverCartOrderabilityResponseDecode = DiscoverCartOrderabilityResponse.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 86:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    try {
                        restaurantDisplayTypeDecode = RestaurantDisplayType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                    }
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 87:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList13.add(MediaDetails.ADAPTER.decode(protoReader));
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 88:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    showAllOutletDecode = ShowAllOutlet.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 89:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    zBooleanValue18 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 90:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList14.add(CreatorContent.ADAPTER.decode(protoReader));
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 91:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    aggregatedDiscountInfoV4Decode = AggregatedDiscountInfoV4.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 92:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    strDecode23 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 93:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    strDecode24 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 94:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    rxPersonalizedMarkerDecode = RxPersonalizedMarker.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 95:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    strDecode25 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 96:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    helpCardDecode = HelpCard.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 97:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    categoryOrderValueConstraintsDecode = CategoryOrderValueConstraints.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 98:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    zBooleanValue19 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 99:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    restaurantOfferPresentationInfoDecode = RestaurantOfferPresentationInfo.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 100:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    zBooleanValue20 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 101:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    trainOrderDetailsDecode = TrainOrderDetails.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 102:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    externalRatingsDecode = ExternalRatings.ADAPTER.decode(protoReader);
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    try {
                        ratingsDisplayPreferenceDecode = RatingsDisplayPreference.ADAPTER.decode(protoReader);
                        arrayList20 = arrayList20;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e5) {
                        arrayList20 = arrayList20;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e5.value));
                    }
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    backgroundImageOverlayInfoDecode = BackgroundImageOverlayInfo.ADAPTER.decode(protoReader);
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    pocketHeroMenuHeaderDropDownDecode = PocketHeroMenuHeaderDropDown.ADAPTER.decode(protoReader);
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    pocketHeroToolTipDecode = PocketHeroToolTip.ADAPTER.decode(protoReader);
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    linkedHashMap2.putAll((Map) ((ProtoAdapter) this.b.getF87262a()).decode(protoReader));
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                    try {
                        menuPageDisplayTypeDecode = MenuPageDisplayType.ADAPTER.decode(protoReader);
                        arrayList16 = arrayList16;
                        arrayList18 = arrayList18;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e6) {
                        arrayList16 = arrayList16;
                        arrayList18 = arrayList18;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e6.value));
                    }
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 109:
                    pocketHeroMenuHeaderPopUpDecode = PocketHeroMenuHeaderPopUp.ADAPTER.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 110:
                    strDecode26 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 111:
                    menuHeaderLottieDecode = MenuHeaderLottie.ADAPTER.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 112:
                    featuredSectionInfoDecode = FeaturedSectionInfo.ADAPTER.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 113:
                    strDecode27 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                    zBooleanValue21 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 115:
                    zBooleanValue22 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 116:
                    zBooleanValue23 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 117:
                    arrayList16.add(ProtoAdapter.STRING.decode(protoReader));
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 118:
                    zBooleanValue24 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 119:
                    zBooleanValue25 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 120:
                    staticRestaurantInfoDecode = StaticRestaurantInfo.ADAPTER.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 121:
                    dishStyleDecode = DishStyle.ADAPTER.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case ModuleDescriptor.MODULE_VERSION /* 122 */:
                    menuScrollConfigDecode = MenuScrollConfig.ADAPTER.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                    ratingsPresentationConfigDecode = RatingsPresentationConfig.ADAPTER.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 124:
                    zBooleanValue26 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 125:
                    restaurantFooterInfoDecode = RestaurantFooterInfo.ADAPTER.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 126:
                    priceComparisonCommsDecode = PriceComparisonComms.ADAPTER.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 127:
                    arrayList18.add(PositionedWidgetBadgeList.ADAPTER.decode(protoReader));
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 128:
                    zBooleanValue27 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 129:
                    zBooleanValue28 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 130:
                    timingsInfoDecode = TimingsInfo.ADAPTER.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 131:
                    strDecode28 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 132:
                    strDecode29 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 133:
                    strDecode30 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 134:
                    arrayList20.add(PreNudgeBanner.ADAPTER.decode(protoReader));
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 135:
                    dynamicSlaDecode = DynamicSla.ADAPTER.decode(protoReader);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                case 136:
                    zBooleanValue29 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    arrayList16 = arrayList16;
                    arrayList18 = arrayList18;
                    arrayList20 = arrayList20;
                    arrayList = arrayList15;
                    arrayList2 = arrayList17;
                    arrayList19 = arrayList19;
                    arrayList21 = arrayList21;
                    arrayList22 = arrayList22;
                    break;
            }
            arrayList15 = arrayList;
            arrayList22 = arrayList22;
            arrayList21 = arrayList21;
            arrayList19 = arrayList19;
            arrayList17 = arrayList2;
            arrayList20 = arrayList20;
            arrayList16 = arrayList16;
            arrayList18 = arrayList18;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantInfo restaurantInfo = (RestaurantInfo) obj;
        if (!Intrinsics.e(restaurantInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantInfo.getId());
        }
        if (!Intrinsics.e(restaurantInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantInfo.getName());
        }
        if (!Intrinsics.e(restaurantInfo.getCity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, restaurantInfo.getCity());
        }
        if (restaurantInfo.getSlugs() != null) {
            RestaurantSlugs.ADAPTER.encodeWithTag(protoWriter, 4, restaurantInfo.getSlugs());
        }
        if (!Intrinsics.e(restaurantInfo.getUnique_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, restaurantInfo.getUnique_id());
        }
        if (!Intrinsics.e(restaurantInfo.getCloudinary_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, restaurantInfo.getCloudinary_image_id());
        }
        if (!Intrinsics.e(restaurantInfo.getAddress(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, restaurantInfo.getAddress());
        }
        if (!Intrinsics.e(restaurantInfo.getLocality(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, restaurantInfo.getLocality());
        }
        if (!Intrinsics.e(restaurantInfo.getArea_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, restaurantInfo.getArea_name());
        }
        if (!Intrinsics.e(restaurantInfo.getCost_for_two(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, restaurantInfo.getCost_for_two());
        }
        if (!Intrinsics.e(restaurantInfo.getCost_for_two_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, restaurantInfo.getCost_for_two_message());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 12, restaurantInfo.getCuisines());
        if (!Float.valueOf(restaurantInfo.getAvg_rating()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(protoWriter, 13, Float.valueOf(restaurantInfo.getAvg_rating()));
        }
        if (restaurantInfo.getVeg()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(restaurantInfo.getVeg()));
        }
        if (restaurantInfo.getFavourite()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 15, Boolean.valueOf(restaurantInfo.getFavourite()));
        }
        if (restaurantInfo.getFee_details() != null) {
            FeeDetails.ADAPTER.encodeWithTag(protoWriter, 16, restaurantInfo.getFee_details());
        }
        if (restaurantInfo.getParent_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 17, Long.valueOf(restaurantInfo.getParent_id()));
        }
        if (!Intrinsics.e(restaurantInfo.getAvg_rating_string(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 18, restaurantInfo.getAvg_rating_string());
        }
        if (!Intrinsics.e(restaurantInfo.getTotal_ratings_string(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 19, restaurantInfo.getTotal_ratings_string());
        }
        if (restaurantInfo.getPromoted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 20, Boolean.valueOf(restaurantInfo.getPromoted()));
        }
        if (!Intrinsics.e(restaurantInfo.getAd_tracking_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 21, restaurantInfo.getAd_tracking_id());
        }
        if (restaurantInfo.getSla() != null) {
            RestaurantSla.ADAPTER.encodeWithTag(protoWriter, 22, restaurantInfo.getSla());
        }
        if (restaurantInfo.getAvailability() != null) {
            RestaurantAvailability.ADAPTER.encodeWithTag(protoWriter, 23, restaurantInfo.getAvailability());
        }
        if (restaurantInfo.getAggregated_discount_info() != null) {
            AggregatedDiscountInfo.ADAPTER.encodeWithTag(protoWriter, 24, restaurantInfo.getAggregated_discount_info());
        }
        if (restaurantInfo.getBadges() != null) {
            RestaurantBadges.ADAPTER.encodeWithTag(protoWriter, 25, restaurantInfo.getBadges());
        }
        if (restaurantInfo.getSelect()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 26, Boolean.valueOf(restaurantInfo.getSelect()));
        }
        if (restaurantInfo.getSld()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 27, Boolean.valueOf(restaurantInfo.getSld()));
        }
        if (restaurantInfo.getTool_tip() != null) {
            ToolTip.ADAPTER.encodeWithTag(protoWriter, 28, restaurantInfo.getTool_tip());
        }
        Ribbon.ADAPTER.asRepeated().encodeWithTag(protoWriter, 29, restaurantInfo.getRibbon());
        if (!Intrinsics.e(restaurantInfo.getSlug_string(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 30, restaurantInfo.getSlug_string());
        }
        if (restaurantInfo.getMulti_outlet()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 31, Boolean.valueOf(restaurantInfo.getMulti_outlet()));
        }
        if (restaurantInfo.getThird_party_address()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 32, Boolean.valueOf(restaurantInfo.getThird_party_address()));
        }
        if (!Intrinsics.e(restaurantInfo.getThird_party_vendor(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 33, restaurantInfo.getThird_party_vendor());
        }
        if (!Intrinsics.e(restaurantInfo.getNew_user_default_string(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 34, restaurantInfo.getNew_user_default_string());
        }
        RatingDisposition.ADAPTER.asRepeated().encodeWithTag(protoWriter, 35, restaurantInfo.getRating_disposition_list());
        if (restaurantInfo.getUser_last_rating_details() != null) {
            UserLastRatingDetails.ADAPTER.encodeWithTag(protoWriter, 36, restaurantInfo.getUser_last_rating_details());
        }
        if (restaurantInfo.getIs_preorderable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 37, Boolean.valueOf(restaurantInfo.getIs_preorderable()));
        }
        if (restaurantInfo.getPre_order_slot() != null) {
            PreOrderSlot.ADAPTER.encodeWithTag(protoWriter, 38, restaurantInfo.getPre_order_slot());
        }
        if (restaurantInfo.getIs_festive_preorder()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 39, Boolean.valueOf(restaurantInfo.getIs_festive_preorder()));
        }
        if (restaurantInfo.getIs_cafe()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 40, Boolean.valueOf(restaurantInfo.getIs_cafe()));
        }
        if (restaurantInfo.getTakeaway_info() != null) {
            RestaurantTakeawayInfo.ADAPTER.encodeWithTag(protoWriter, 41, restaurantInfo.getTakeaway_info());
        }
        if (!Intrinsics.e(restaurantInfo.getUnorderable_message(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 42, restaurantInfo.getUnorderable_message());
        }
        if (!Intrinsics.e(restaurantInfo.getFull_address(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 43, restaurantInfo.getFull_address());
        }
        if (restaurantInfo.getIs_open()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 44, Boolean.valueOf(restaurantInfo.getIs_open()));
        }
        RestaurantLabel.ADAPTER.asRepeated().encodeWithTag(protoWriter, 45, restaurantInfo.getLabels());
        if (!Intrinsics.e(restaurantInfo.getLogo(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 46, restaurantInfo.getLogo());
        }
        if (restaurantInfo.getTotal_ratings() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 47, Integer.valueOf(restaurantInfo.getTotal_ratings()));
        }
        if (restaurantInfo.getAggregated_discount_info_v2() != null) {
            AggregatedDiscountInfo.ADAPTER.encodeWithTag(protoWriter, 48, restaurantInfo.getAggregated_discount_info_v2());
        }
        if (restaurantInfo.getHas_surge()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 49, Boolean.valueOf(restaurantInfo.getHas_surge()));
        }
        if (!Intrinsics.e(restaurantInfo.getType(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 50, restaurantInfo.getType());
        }
        if (!Intrinsics.e(restaurantInfo.getFavorite(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 51, restaurantInfo.getFavorite());
        }
        if (!Intrinsics.e(restaurantInfo.getSimilar_restaurant_available(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 52, restaurantInfo.getSimilar_restaurant_available());
        }
        if (!Intrinsics.e(restaurantInfo.getTrade_campaign_headers(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 53, restaurantInfo.getTrade_campaign_headers());
        }
        NudgeBanner.ADAPTER.asRepeated().encodeWithTag(protoWriter, 54, restaurantInfo.getNudge_banners());
        if (restaurantInfo.getIs_slot_invalid()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 55, Boolean.valueOf(restaurantInfo.getIs_slot_invalid()));
        }
        if (restaurantInfo.getHeader_banner() != null) {
            HeaderBanner.ADAPTER.encodeWithTag(protoWriter, 56, restaurantInfo.getHeader_banner());
        }
        GeneralPurposeInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 57, restaurantInfo.getGeneral_purpose_info_list());
        ExpectationNotifier.ADAPTER.asRepeated().encodeWithTag(protoWriter, 58, restaurantInfo.getExpectation_notifiers());
        TradeCampaignHeader.ADAPTER.asRepeated().encodeWithTag(protoWriter, 59, restaurantInfo.getTrade_campaign_headers_v2());
        GeneralPurposeOuterInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 60, restaurantInfo.getGeneral_purpose_info_list_v2());
        ((ProtoAdapter) this.f27138a.getF87262a()).encodeWithTag(protoWriter, 61, restaurantInfo.getItem_nudges());
        if (restaurantInfo.getBadges_v2() != null) {
            BadgesEntityResponse.ADAPTER.encodeWithTag(protoWriter, 62, restaurantInfo.getBadges_v2());
        }
        if (!Intrinsics.e(restaurantInfo.getAlt_text(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 63, restaurantInfo.getAlt_text());
        }
        if (restaurantInfo.getAccessibility() != null) {
            RestaurantInfo.Accessibility.ADAPTER.encodeWithTag(protoWriter, 64, restaurantInfo.getAccessibility());
        }
        if (restaurantInfo.getAggregated_discount_info_v3() != null) {
            AggregatedDiscountInfoV3.ADAPTER.encodeWithTag(protoWriter, 65, restaurantInfo.getAggregated_discount_info_v3());
        }
        if (restaurantInfo.getLoyalty_discover_presentation_info() != null) {
            LoyaltyDiscoverPresentationInfo.ADAPTER.encodeWithTag(protoWriter, 66, restaurantInfo.getLoyalty_discover_presentation_info());
        }
        if (!Intrinsics.e(restaurantInfo.getRating_slab(), RatingSlab.RATING_SLAB_INVALID.INSTANCE)) {
            RatingSlab.ADAPTER.encodeWithTag(protoWriter, 67, restaurantInfo.getRating_slab());
        }
        if (!Intrinsics.e(restaurantInfo.getAvailability_serviceability_message(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 68, restaurantInfo.getAvailability_serviceability_message());
        }
        RestAttributes.ADAPTER.asRepeated().encodeWithTag(protoWriter, 69, restaurantInfo.getAttributes());
        if (restaurantInfo.getHas_healthy_items()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 70, Boolean.valueOf(restaurantInfo.getHas_healthy_items()));
        }
        if (!Intrinsics.e(restaurantInfo.getRestaurant_category(), RestaurantCategory.RESTAURANT_CATEGORY_INVALID.INSTANCE)) {
            RestaurantCategory.ADAPTER.encodeWithTag(protoWriter, 71, restaurantInfo.getRestaurant_category());
        }
        if (!Intrinsics.e(restaurantInfo.getBackground_image(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 72, restaurantInfo.getBackground_image());
        }
        if (restaurantInfo.getOrderability_communication() != null) {
            OrderabilityCommunication.ADAPTER.encodeWithTag(protoWriter, 73, restaurantInfo.getOrderability_communication());
        }
        if (restaurantInfo.getHas_bestseller_items()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 74, Boolean.valueOf(restaurantInfo.getHas_bestseller_items()));
        }
        if (restaurantInfo.getHas_guiltfree_items()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 75, Boolean.valueOf(restaurantInfo.getHas_guiltfree_items()));
        }
        if (restaurantInfo.getIs_guiltfree_brand()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 76, Boolean.valueOf(restaurantInfo.getIs_guiltfree_brand()));
        }
        if (!Intrinsics.e(restaurantInfo.getBrand_header_text(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 77, restaurantInfo.getBrand_header_text());
        }
        if (restaurantInfo.getBrand_pages() != null) {
            BrandPages.ADAPTER.encodeWithTag(protoWriter, 78, restaurantInfo.getBrand_pages());
        }
        if (restaurantInfo.getNearest_outlet_nudge() != null) {
            NearestOutletNudge.ADAPTER.encodeWithTag(protoWriter, 79, restaurantInfo.getNearest_outlet_nudge());
        }
        if (restaurantInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 80, restaurantInfo.getCta());
        }
        if (restaurantInfo.getDisabled_info() != null) {
            DisabledInfo.ADAPTER.encodeWithTag(protoWriter, 81, restaurantInfo.getDisabled_info());
        }
        if (restaurantInfo.getRead_reviews_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 82, restaurantInfo.getRead_reviews_cta());
        }
        if (restaurantInfo.getDifferentiated_ui() != null) {
            AdsUI.ADAPTER.encodeWithTag(protoWriter, 83, restaurantInfo.getDifferentiated_ui());
        }
        if (restaurantInfo.getReviews_summary() != null) {
            ReviewsSummary.ADAPTER.encodeWithTag(protoWriter, 84, restaurantInfo.getReviews_summary());
        }
        if (restaurantInfo.getCart_orderability_nudge_banner() != null) {
            DiscoverCartOrderabilityResponse.ADAPTER.encodeWithTag(protoWriter, 85, restaurantInfo.getCart_orderability_nudge_banner());
        }
        if (!Intrinsics.e(restaurantInfo.getDisplay_type(), RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE)) {
            RestaurantDisplayType.ADAPTER.encodeWithTag(protoWriter, 86, restaurantInfo.getDisplay_type());
        }
        MediaDetails.ADAPTER.asRepeated().encodeWithTag(protoWriter, 87, restaurantInfo.getMedia_details());
        if (restaurantInfo.getShow_all_outlet() != null) {
            ShowAllOutlet.ADAPTER.encodeWithTag(protoWriter, 88, restaurantInfo.getShow_all_outlet());
        }
        if (restaurantInfo.getIs_newly_onboarded()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 89, Boolean.valueOf(restaurantInfo.getIs_newly_onboarded()));
        }
        CreatorContent.ADAPTER.asRepeated().encodeWithTag(protoWriter, 90, restaurantInfo.getCreator_contents());
        if (restaurantInfo.getAggregated_discount_info_v4() != null) {
            AggregatedDiscountInfoV4.ADAPTER.encodeWithTag(protoWriter, 91, restaurantInfo.getAggregated_discount_info_v4());
        }
        if (!Intrinsics.e(restaurantInfo.getArea_postal_code(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 92, restaurantInfo.getArea_postal_code());
        }
        if (!Intrinsics.e(restaurantInfo.getLat_long(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 93, restaurantInfo.getLat_long());
        }
        if (restaurantInfo.getRx_personalized_marker() != null) {
            RxPersonalizedMarker.ADAPTER.encodeWithTag(protoWriter, 94, restaurantInfo.getRx_personalized_marker());
        }
        if (!Intrinsics.e(restaurantInfo.getRestaurant_description(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 95, restaurantInfo.getRestaurant_description());
        }
        if (restaurantInfo.getHelp_card() != null) {
            HelpCard.ADAPTER.encodeWithTag(protoWriter, 96, restaurantInfo.getHelp_card());
        }
        if (restaurantInfo.getConstraints() != null) {
            CategoryOrderValueConstraints.ADAPTER.encodeWithTag(protoWriter, 97, restaurantInfo.getConstraints());
        }
        if (restaurantInfo.getEnable_menuv2_bulk_edit_quantity()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 98, Boolean.valueOf(restaurantInfo.getEnable_menuv2_bulk_edit_quantity()));
        }
        if (restaurantInfo.getRestaurant_offer_presentation_info() != null) {
            RestaurantOfferPresentationInfo.ADAPTER.encodeWithTag(protoWriter, 99, restaurantInfo.getRestaurant_offer_presentation_info());
        }
        if (restaurantInfo.getHas_kidscategory_items()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 100, Boolean.valueOf(restaurantInfo.getHas_kidscategory_items()));
        }
        if (restaurantInfo.getTrain_order_details() != null) {
            TrainOrderDetails.ADAPTER.encodeWithTag(protoWriter, 101, restaurantInfo.getTrain_order_details());
        }
        if (restaurantInfo.getExternal_ratings() != null) {
            ExternalRatings.ADAPTER.encodeWithTag(protoWriter, 102, restaurantInfo.getExternal_ratings());
        }
        if (!Intrinsics.e(restaurantInfo.getRatings_display_preference(), RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_INVALID.INSTANCE)) {
            RatingsDisplayPreference.ADAPTER.encodeWithTag(protoWriter, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, restaurantInfo.getRatings_display_preference());
        }
        if (restaurantInfo.getBackground_image_overlay_info() != null) {
            BackgroundImageOverlayInfo.ADAPTER.encodeWithTag(protoWriter, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, restaurantInfo.getBackground_image_overlay_info());
        }
        if (restaurantInfo.getPocket_hero_menu_dropdown() != null) {
            PocketHeroMenuHeaderDropDown.ADAPTER.encodeWithTag(protoWriter, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE, restaurantInfo.getPocket_hero_menu_dropdown());
        }
        if (restaurantInfo.getPocket_hero_tool_tip() != null) {
            PocketHeroToolTip.ADAPTER.encodeWithTag(protoWriter, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE, restaurantInfo.getPocket_hero_tool_tip());
        }
        ((ProtoAdapter) this.b.getF87262a()).encodeWithTag(protoWriter, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, restaurantInfo.getOffer_comms_style());
        if (!Intrinsics.e(restaurantInfo.getMenu_page_display_type(), MenuPageDisplayType.MENU_PAGE_DISPLAY_TYPE_INVALID.INSTANCE)) {
            MenuPageDisplayType.ADAPTER.encodeWithTag(protoWriter, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, restaurantInfo.getMenu_page_display_type());
        }
        if (restaurantInfo.getPocket_hero_menu_popup() != null) {
            PocketHeroMenuHeaderPopUp.ADAPTER.encodeWithTag(protoWriter, 109, restaurantInfo.getPocket_hero_menu_popup());
        }
        if (!Intrinsics.e(restaurantInfo.getPocket_hero_cart_type(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 110, restaurantInfo.getPocket_hero_cart_type());
        }
        if (restaurantInfo.getMenu_header_lottie() != null) {
            MenuHeaderLottie.ADAPTER.encodeWithTag(protoWriter, 111, restaurantInfo.getMenu_header_lottie());
        }
        if (restaurantInfo.getFeatured_section_info() != null) {
            FeaturedSectionInfo.ADAPTER.encodeWithTag(protoWriter, 112, restaurantInfo.getFeatured_section_info());
        }
        if (!Intrinsics.e(restaurantInfo.getCampaign_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 113, restaurantInfo.getCampaign_id());
        }
        if (restaurantInfo.getDisable_search()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, Ed448PrivateKeyParameters.SIGNATURE_SIZE, Boolean.valueOf(restaurantInfo.getDisable_search()));
        }
        if (restaurantInfo.getHide_group_order()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 115, Boolean.valueOf(restaurantInfo.getHide_group_order()));
        }
        if (restaurantInfo.getHide_additional_options()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 116, Boolean.valueOf(restaurantInfo.getHide_additional_options()));
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 117, restaurantInfo.getRequest_contexts());
        if (restaurantInfo.getHas_bolt_items()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 118, Boolean.valueOf(restaurantInfo.getHas_bolt_items()));
        }
        if (restaurantInfo.getHas_static_info()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 119, Boolean.valueOf(restaurantInfo.getHas_static_info()));
        }
        if (restaurantInfo.getStatic_info() != null) {
            StaticRestaurantInfo.ADAPTER.encodeWithTag(protoWriter, 120, restaurantInfo.getStatic_info());
        }
        if (restaurantInfo.getDish_style() != null) {
            DishStyle.ADAPTER.encodeWithTag(protoWriter, 121, restaurantInfo.getDish_style());
        }
        if (restaurantInfo.getMenu_scroll_config() != null) {
            MenuScrollConfig.ADAPTER.encodeWithTag(protoWriter, ModuleDescriptor.MODULE_VERSION, restaurantInfo.getMenu_scroll_config());
        }
        if (restaurantInfo.getRatings_presentation_config() != null) {
            RatingsPresentationConfig.ADAPTER.encodeWithTag(protoWriter, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU, restaurantInfo.getRatings_presentation_config());
        }
        if (restaurantInfo.getShow_eo_offer()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 124, Boolean.valueOf(restaurantInfo.getShow_eo_offer()));
        }
        if (restaurantInfo.getRestaurant_footer_info() != null) {
            RestaurantFooterInfo.ADAPTER.encodeWithTag(protoWriter, 125, restaurantInfo.getRestaurant_footer_info());
        }
        if (restaurantInfo.getPrice_comparison_comms() != null) {
            PriceComparisonComms.ADAPTER.encodeWithTag(protoWriter, 126, restaurantInfo.getPrice_comparison_comms());
        }
        PositionedWidgetBadgeList.ADAPTER.asRepeated().encodeWithTag(protoWriter, 127, restaurantInfo.getWidget_badges());
        if (restaurantInfo.getEnable_widget_badges()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 128, Boolean.valueOf(restaurantInfo.getEnable_widget_badges()));
        }
        if (restaurantInfo.getHide_ratings()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 129, Boolean.valueOf(restaurantInfo.getHide_ratings()));
        }
        if (restaurantInfo.getTimings_info() != null) {
            TimingsInfo.ADAPTER.encodeWithTag(protoWriter, 130, restaurantInfo.getTimings_info());
        }
        if (!Intrinsics.e(restaurantInfo.getPhone(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 131, restaurantInfo.getPhone());
        }
        if (!Intrinsics.e(restaurantInfo.getPostal_code(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 132, restaurantInfo.getPostal_code());
        }
        if (!Intrinsics.e(restaurantInfo.getState(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 133, restaurantInfo.getState());
        }
        PreNudgeBanner.ADAPTER.asRepeated().encodeWithTag(protoWriter, 134, restaurantInfo.getPre_nudge_banners());
        if (restaurantInfo.getDynamic_sla() != null) {
            DynamicSla.ADAPTER.encodeWithTag(protoWriter, 135, restaurantInfo.getDynamic_sla());
        }
        if (restaurantInfo.getHide_cuisines()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 136, Boolean.valueOf(restaurantInfo.getHide_cuisines()));
        }
        protoWriter.writeBytes(restaurantInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantInfo restaurantInfo = (RestaurantInfo) obj;
        int iE = restaurantInfo.unknownFields().e();
        if (!Intrinsics.e(restaurantInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantInfo.getId());
        }
        if (!Intrinsics.e(restaurantInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantInfo.getName());
        }
        if (!Intrinsics.e(restaurantInfo.getCity(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, restaurantInfo.getCity());
        }
        if (restaurantInfo.getSlugs() != null) {
            iE += RestaurantSlugs.ADAPTER.encodedSizeWithTag(4, restaurantInfo.getSlugs());
        }
        if (!Intrinsics.e(restaurantInfo.getUnique_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, restaurantInfo.getUnique_id());
        }
        if (!Intrinsics.e(restaurantInfo.getCloudinary_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, restaurantInfo.getCloudinary_image_id());
        }
        if (!Intrinsics.e(restaurantInfo.getAddress(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, restaurantInfo.getAddress());
        }
        if (!Intrinsics.e(restaurantInfo.getLocality(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, restaurantInfo.getLocality());
        }
        if (!Intrinsics.e(restaurantInfo.getArea_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, restaurantInfo.getArea_name());
        }
        if (!Intrinsics.e(restaurantInfo.getCost_for_two(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, restaurantInfo.getCost_for_two());
        }
        if (!Intrinsics.e(restaurantInfo.getCost_for_two_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, restaurantInfo.getCost_for_two_message());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(12, restaurantInfo.getCuisines()) + iE;
        if (!Float.valueOf(restaurantInfo.getAvg_rating()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            iEncodedSizeWithTag += ProtoAdapter.FLOAT.encodedSizeWithTag(13, Float.valueOf(restaurantInfo.getAvg_rating()));
        }
        if (restaurantInfo.getVeg()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(restaurantInfo.getVeg()));
        }
        if (restaurantInfo.getFavourite()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(15, Boolean.valueOf(restaurantInfo.getFavourite()));
        }
        if (restaurantInfo.getFee_details() != null) {
            iEncodedSizeWithTag += FeeDetails.ADAPTER.encodedSizeWithTag(16, restaurantInfo.getFee_details());
        }
        if (restaurantInfo.getParent_id() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT64.encodedSizeWithTag(17, Long.valueOf(restaurantInfo.getParent_id()));
        }
        if (!Intrinsics.e(restaurantInfo.getAvg_rating_string(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(18, restaurantInfo.getAvg_rating_string());
        }
        if (!Intrinsics.e(restaurantInfo.getTotal_ratings_string(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(19, restaurantInfo.getTotal_ratings_string());
        }
        if (restaurantInfo.getPromoted()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(20, Boolean.valueOf(restaurantInfo.getPromoted()));
        }
        if (!Intrinsics.e(restaurantInfo.getAd_tracking_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(21, restaurantInfo.getAd_tracking_id());
        }
        if (restaurantInfo.getSla() != null) {
            iEncodedSizeWithTag += RestaurantSla.ADAPTER.encodedSizeWithTag(22, restaurantInfo.getSla());
        }
        if (restaurantInfo.getAvailability() != null) {
            iEncodedSizeWithTag += RestaurantAvailability.ADAPTER.encodedSizeWithTag(23, restaurantInfo.getAvailability());
        }
        if (restaurantInfo.getAggregated_discount_info() != null) {
            iEncodedSizeWithTag += AggregatedDiscountInfo.ADAPTER.encodedSizeWithTag(24, restaurantInfo.getAggregated_discount_info());
        }
        if (restaurantInfo.getBadges() != null) {
            iEncodedSizeWithTag += RestaurantBadges.ADAPTER.encodedSizeWithTag(25, restaurantInfo.getBadges());
        }
        if (restaurantInfo.getSelect()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(26, Boolean.valueOf(restaurantInfo.getSelect()));
        }
        if (restaurantInfo.getSld()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(27, Boolean.valueOf(restaurantInfo.getSld()));
        }
        if (restaurantInfo.getTool_tip() != null) {
            iEncodedSizeWithTag += ToolTip.ADAPTER.encodedSizeWithTag(28, restaurantInfo.getTool_tip());
        }
        int iEncodedSizeWithTag2 = Ribbon.ADAPTER.asRepeated().encodedSizeWithTag(29, restaurantInfo.getRibbon()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(restaurantInfo.getSlug_string(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(30, restaurantInfo.getSlug_string());
        }
        if (restaurantInfo.getMulti_outlet()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(31, Boolean.valueOf(restaurantInfo.getMulti_outlet()));
        }
        if (restaurantInfo.getThird_party_address()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(32, Boolean.valueOf(restaurantInfo.getThird_party_address()));
        }
        if (!Intrinsics.e(restaurantInfo.getThird_party_vendor(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(33, restaurantInfo.getThird_party_vendor());
        }
        if (!Intrinsics.e(restaurantInfo.getNew_user_default_string(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(34, restaurantInfo.getNew_user_default_string());
        }
        int iEncodedSizeWithTag3 = RatingDisposition.ADAPTER.asRepeated().encodedSizeWithTag(35, restaurantInfo.getRating_disposition_list()) + iEncodedSizeWithTag2;
        if (restaurantInfo.getUser_last_rating_details() != null) {
            iEncodedSizeWithTag3 += UserLastRatingDetails.ADAPTER.encodedSizeWithTag(36, restaurantInfo.getUser_last_rating_details());
        }
        if (restaurantInfo.getIs_preorderable()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(37, Boolean.valueOf(restaurantInfo.getIs_preorderable()));
        }
        if (restaurantInfo.getPre_order_slot() != null) {
            iEncodedSizeWithTag3 += PreOrderSlot.ADAPTER.encodedSizeWithTag(38, restaurantInfo.getPre_order_slot());
        }
        if (restaurantInfo.getIs_festive_preorder()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(39, Boolean.valueOf(restaurantInfo.getIs_festive_preorder()));
        }
        if (restaurantInfo.getIs_cafe()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(40, Boolean.valueOf(restaurantInfo.getIs_cafe()));
        }
        if (restaurantInfo.getTakeaway_info() != null) {
            iEncodedSizeWithTag3 += RestaurantTakeawayInfo.ADAPTER.encodedSizeWithTag(41, restaurantInfo.getTakeaway_info());
        }
        if (!Intrinsics.e(restaurantInfo.getUnorderable_message(), "")) {
            iEncodedSizeWithTag3 += protoAdapter.encodedSizeWithTag(42, restaurantInfo.getUnorderable_message());
        }
        if (!Intrinsics.e(restaurantInfo.getFull_address(), "")) {
            iEncodedSizeWithTag3 += protoAdapter.encodedSizeWithTag(43, restaurantInfo.getFull_address());
        }
        if (restaurantInfo.getIs_open()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(44, Boolean.valueOf(restaurantInfo.getIs_open()));
        }
        int iEncodedSizeWithTag4 = RestaurantLabel.ADAPTER.asRepeated().encodedSizeWithTag(45, restaurantInfo.getLabels()) + iEncodedSizeWithTag3;
        if (!Intrinsics.e(restaurantInfo.getLogo(), "")) {
            iEncodedSizeWithTag4 += protoAdapter.encodedSizeWithTag(46, restaurantInfo.getLogo());
        }
        if (restaurantInfo.getTotal_ratings() != 0) {
            iEncodedSizeWithTag4 += ProtoAdapter.INT32.encodedSizeWithTag(47, Integer.valueOf(restaurantInfo.getTotal_ratings()));
        }
        if (restaurantInfo.getAggregated_discount_info_v2() != null) {
            iEncodedSizeWithTag4 += AggregatedDiscountInfo.ADAPTER.encodedSizeWithTag(48, restaurantInfo.getAggregated_discount_info_v2());
        }
        if (restaurantInfo.getHas_surge()) {
            iEncodedSizeWithTag4 += ProtoAdapter.BOOL.encodedSizeWithTag(49, Boolean.valueOf(restaurantInfo.getHas_surge()));
        }
        if (!Intrinsics.e(restaurantInfo.getType(), "")) {
            iEncodedSizeWithTag4 += protoAdapter.encodedSizeWithTag(50, restaurantInfo.getType());
        }
        if (!Intrinsics.e(restaurantInfo.getFavorite(), "")) {
            iEncodedSizeWithTag4 += protoAdapter.encodedSizeWithTag(51, restaurantInfo.getFavorite());
        }
        if (!Intrinsics.e(restaurantInfo.getSimilar_restaurant_available(), "")) {
            iEncodedSizeWithTag4 += protoAdapter.encodedSizeWithTag(52, restaurantInfo.getSimilar_restaurant_available());
        }
        if (!Intrinsics.e(restaurantInfo.getTrade_campaign_headers(), "")) {
            iEncodedSizeWithTag4 += protoAdapter.encodedSizeWithTag(53, restaurantInfo.getTrade_campaign_headers());
        }
        int iEncodedSizeWithTag5 = NudgeBanner.ADAPTER.asRepeated().encodedSizeWithTag(54, restaurantInfo.getNudge_banners()) + iEncodedSizeWithTag4;
        if (restaurantInfo.getIs_slot_invalid()) {
            iEncodedSizeWithTag5 += ProtoAdapter.BOOL.encodedSizeWithTag(55, Boolean.valueOf(restaurantInfo.getIs_slot_invalid()));
        }
        if (restaurantInfo.getHeader_banner() != null) {
            iEncodedSizeWithTag5 += HeaderBanner.ADAPTER.encodedSizeWithTag(56, restaurantInfo.getHeader_banner());
        }
        int iEncodedSizeWithTag6 = ((ProtoAdapter) this.f27138a.getF87262a()).encodedSizeWithTag(61, restaurantInfo.getItem_nudges()) + GeneralPurposeOuterInfo.ADAPTER.asRepeated().encodedSizeWithTag(60, restaurantInfo.getGeneral_purpose_info_list_v2()) + TradeCampaignHeader.ADAPTER.asRepeated().encodedSizeWithTag(59, restaurantInfo.getTrade_campaign_headers_v2()) + ExpectationNotifier.ADAPTER.asRepeated().encodedSizeWithTag(58, restaurantInfo.getExpectation_notifiers()) + GeneralPurposeInfo.ADAPTER.asRepeated().encodedSizeWithTag(57, restaurantInfo.getGeneral_purpose_info_list()) + iEncodedSizeWithTag5;
        if (restaurantInfo.getBadges_v2() != null) {
            iEncodedSizeWithTag6 += BadgesEntityResponse.ADAPTER.encodedSizeWithTag(62, restaurantInfo.getBadges_v2());
        }
        if (!Intrinsics.e(restaurantInfo.getAlt_text(), "")) {
            iEncodedSizeWithTag6 += protoAdapter.encodedSizeWithTag(63, restaurantInfo.getAlt_text());
        }
        if (restaurantInfo.getAccessibility() != null) {
            iEncodedSizeWithTag6 += RestaurantInfo.Accessibility.ADAPTER.encodedSizeWithTag(64, restaurantInfo.getAccessibility());
        }
        if (restaurantInfo.getAggregated_discount_info_v3() != null) {
            iEncodedSizeWithTag6 += AggregatedDiscountInfoV3.ADAPTER.encodedSizeWithTag(65, restaurantInfo.getAggregated_discount_info_v3());
        }
        if (restaurantInfo.getLoyalty_discover_presentation_info() != null) {
            iEncodedSizeWithTag6 += LoyaltyDiscoverPresentationInfo.ADAPTER.encodedSizeWithTag(66, restaurantInfo.getLoyalty_discover_presentation_info());
        }
        if (!Intrinsics.e(restaurantInfo.getRating_slab(), RatingSlab.RATING_SLAB_INVALID.INSTANCE)) {
            iEncodedSizeWithTag6 += RatingSlab.ADAPTER.encodedSizeWithTag(67, restaurantInfo.getRating_slab());
        }
        if (!Intrinsics.e(restaurantInfo.getAvailability_serviceability_message(), "")) {
            iEncodedSizeWithTag6 += protoAdapter.encodedSizeWithTag(68, restaurantInfo.getAvailability_serviceability_message());
        }
        int iEncodedSizeWithTag7 = RestAttributes.ADAPTER.asRepeated().encodedSizeWithTag(69, restaurantInfo.getAttributes()) + iEncodedSizeWithTag6;
        if (restaurantInfo.getHas_healthy_items()) {
            iEncodedSizeWithTag7 += ProtoAdapter.BOOL.encodedSizeWithTag(70, Boolean.valueOf(restaurantInfo.getHas_healthy_items()));
        }
        if (!Intrinsics.e(restaurantInfo.getRestaurant_category(), RestaurantCategory.RESTAURANT_CATEGORY_INVALID.INSTANCE)) {
            iEncodedSizeWithTag7 += RestaurantCategory.ADAPTER.encodedSizeWithTag(71, restaurantInfo.getRestaurant_category());
        }
        if (!Intrinsics.e(restaurantInfo.getBackground_image(), "")) {
            iEncodedSizeWithTag7 += protoAdapter.encodedSizeWithTag(72, restaurantInfo.getBackground_image());
        }
        if (restaurantInfo.getOrderability_communication() != null) {
            iEncodedSizeWithTag7 += OrderabilityCommunication.ADAPTER.encodedSizeWithTag(73, restaurantInfo.getOrderability_communication());
        }
        if (restaurantInfo.getHas_bestseller_items()) {
            iEncodedSizeWithTag7 += ProtoAdapter.BOOL.encodedSizeWithTag(74, Boolean.valueOf(restaurantInfo.getHas_bestseller_items()));
        }
        if (restaurantInfo.getHas_guiltfree_items()) {
            iEncodedSizeWithTag7 += ProtoAdapter.BOOL.encodedSizeWithTag(75, Boolean.valueOf(restaurantInfo.getHas_guiltfree_items()));
        }
        if (restaurantInfo.getIs_guiltfree_brand()) {
            iEncodedSizeWithTag7 += ProtoAdapter.BOOL.encodedSizeWithTag(76, Boolean.valueOf(restaurantInfo.getIs_guiltfree_brand()));
        }
        if (!Intrinsics.e(restaurantInfo.getBrand_header_text(), "")) {
            iEncodedSizeWithTag7 += protoAdapter.encodedSizeWithTag(77, restaurantInfo.getBrand_header_text());
        }
        if (restaurantInfo.getBrand_pages() != null) {
            iEncodedSizeWithTag7 += BrandPages.ADAPTER.encodedSizeWithTag(78, restaurantInfo.getBrand_pages());
        }
        if (restaurantInfo.getNearest_outlet_nudge() != null) {
            iEncodedSizeWithTag7 += NearestOutletNudge.ADAPTER.encodedSizeWithTag(79, restaurantInfo.getNearest_outlet_nudge());
        }
        if (restaurantInfo.getCta() != null) {
            iEncodedSizeWithTag7 += Cta.ADAPTER.encodedSizeWithTag(80, restaurantInfo.getCta());
        }
        if (restaurantInfo.getDisabled_info() != null) {
            iEncodedSizeWithTag7 += DisabledInfo.ADAPTER.encodedSizeWithTag(81, restaurantInfo.getDisabled_info());
        }
        if (restaurantInfo.getRead_reviews_cta() != null) {
            iEncodedSizeWithTag7 += Cta.ADAPTER.encodedSizeWithTag(82, restaurantInfo.getRead_reviews_cta());
        }
        if (restaurantInfo.getDifferentiated_ui() != null) {
            iEncodedSizeWithTag7 += AdsUI.ADAPTER.encodedSizeWithTag(83, restaurantInfo.getDifferentiated_ui());
        }
        if (restaurantInfo.getReviews_summary() != null) {
            iEncodedSizeWithTag7 += ReviewsSummary.ADAPTER.encodedSizeWithTag(84, restaurantInfo.getReviews_summary());
        }
        if (restaurantInfo.getCart_orderability_nudge_banner() != null) {
            iEncodedSizeWithTag7 += DiscoverCartOrderabilityResponse.ADAPTER.encodedSizeWithTag(85, restaurantInfo.getCart_orderability_nudge_banner());
        }
        if (!Intrinsics.e(restaurantInfo.getDisplay_type(), RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag7 += RestaurantDisplayType.ADAPTER.encodedSizeWithTag(86, restaurantInfo.getDisplay_type());
        }
        int iEncodedSizeWithTag8 = MediaDetails.ADAPTER.asRepeated().encodedSizeWithTag(87, restaurantInfo.getMedia_details()) + iEncodedSizeWithTag7;
        if (restaurantInfo.getShow_all_outlet() != null) {
            iEncodedSizeWithTag8 += ShowAllOutlet.ADAPTER.encodedSizeWithTag(88, restaurantInfo.getShow_all_outlet());
        }
        if (restaurantInfo.getIs_newly_onboarded()) {
            iEncodedSizeWithTag8 += ProtoAdapter.BOOL.encodedSizeWithTag(89, Boolean.valueOf(restaurantInfo.getIs_newly_onboarded()));
        }
        int iEncodedSizeWithTag9 = CreatorContent.ADAPTER.asRepeated().encodedSizeWithTag(90, restaurantInfo.getCreator_contents()) + iEncodedSizeWithTag8;
        if (restaurantInfo.getAggregated_discount_info_v4() != null) {
            iEncodedSizeWithTag9 += AggregatedDiscountInfoV4.ADAPTER.encodedSizeWithTag(91, restaurantInfo.getAggregated_discount_info_v4());
        }
        if (!Intrinsics.e(restaurantInfo.getArea_postal_code(), "")) {
            iEncodedSizeWithTag9 += protoAdapter.encodedSizeWithTag(92, restaurantInfo.getArea_postal_code());
        }
        if (!Intrinsics.e(restaurantInfo.getLat_long(), "")) {
            iEncodedSizeWithTag9 += protoAdapter.encodedSizeWithTag(93, restaurantInfo.getLat_long());
        }
        if (restaurantInfo.getRx_personalized_marker() != null) {
            iEncodedSizeWithTag9 += RxPersonalizedMarker.ADAPTER.encodedSizeWithTag(94, restaurantInfo.getRx_personalized_marker());
        }
        if (!Intrinsics.e(restaurantInfo.getRestaurant_description(), "")) {
            iEncodedSizeWithTag9 += protoAdapter.encodedSizeWithTag(95, restaurantInfo.getRestaurant_description());
        }
        if (restaurantInfo.getHelp_card() != null) {
            iEncodedSizeWithTag9 += HelpCard.ADAPTER.encodedSizeWithTag(96, restaurantInfo.getHelp_card());
        }
        if (restaurantInfo.getConstraints() != null) {
            iEncodedSizeWithTag9 += CategoryOrderValueConstraints.ADAPTER.encodedSizeWithTag(97, restaurantInfo.getConstraints());
        }
        if (restaurantInfo.getEnable_menuv2_bulk_edit_quantity()) {
            iEncodedSizeWithTag9 += ProtoAdapter.BOOL.encodedSizeWithTag(98, Boolean.valueOf(restaurantInfo.getEnable_menuv2_bulk_edit_quantity()));
        }
        if (restaurantInfo.getRestaurant_offer_presentation_info() != null) {
            iEncodedSizeWithTag9 += RestaurantOfferPresentationInfo.ADAPTER.encodedSizeWithTag(99, restaurantInfo.getRestaurant_offer_presentation_info());
        }
        if (restaurantInfo.getHas_kidscategory_items()) {
            iEncodedSizeWithTag9 += ProtoAdapter.BOOL.encodedSizeWithTag(100, Boolean.valueOf(restaurantInfo.getHas_kidscategory_items()));
        }
        if (restaurantInfo.getTrain_order_details() != null) {
            iEncodedSizeWithTag9 += TrainOrderDetails.ADAPTER.encodedSizeWithTag(101, restaurantInfo.getTrain_order_details());
        }
        if (restaurantInfo.getExternal_ratings() != null) {
            iEncodedSizeWithTag9 += ExternalRatings.ADAPTER.encodedSizeWithTag(102, restaurantInfo.getExternal_ratings());
        }
        if (!Intrinsics.e(restaurantInfo.getRatings_display_preference(), RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag9 += RatingsDisplayPreference.ADAPTER.encodedSizeWithTag(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, restaurantInfo.getRatings_display_preference());
        }
        if (restaurantInfo.getBackground_image_overlay_info() != null) {
            iEncodedSizeWithTag9 += BackgroundImageOverlayInfo.ADAPTER.encodedSizeWithTag(PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, restaurantInfo.getBackground_image_overlay_info());
        }
        if (restaurantInfo.getPocket_hero_menu_dropdown() != null) {
            iEncodedSizeWithTag9 += PocketHeroMenuHeaderDropDown.ADAPTER.encodedSizeWithTag(PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE, restaurantInfo.getPocket_hero_menu_dropdown());
        }
        if (restaurantInfo.getPocket_hero_tool_tip() != null) {
            iEncodedSizeWithTag9 += PocketHeroToolTip.ADAPTER.encodedSizeWithTag(PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE, restaurantInfo.getPocket_hero_tool_tip());
        }
        int iEncodedSizeWithTag10 = ((ProtoAdapter) this.b.getF87262a()).encodedSizeWithTag(PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, restaurantInfo.getOffer_comms_style()) + iEncodedSizeWithTag9;
        if (!Intrinsics.e(restaurantInfo.getMenu_page_display_type(), MenuPageDisplayType.MENU_PAGE_DISPLAY_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag10 += MenuPageDisplayType.ADAPTER.encodedSizeWithTag(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, restaurantInfo.getMenu_page_display_type());
        }
        if (restaurantInfo.getPocket_hero_menu_popup() != null) {
            iEncodedSizeWithTag10 += PocketHeroMenuHeaderPopUp.ADAPTER.encodedSizeWithTag(109, restaurantInfo.getPocket_hero_menu_popup());
        }
        if (!Intrinsics.e(restaurantInfo.getPocket_hero_cart_type(), "")) {
            iEncodedSizeWithTag10 += protoAdapter.encodedSizeWithTag(110, restaurantInfo.getPocket_hero_cart_type());
        }
        if (restaurantInfo.getMenu_header_lottie() != null) {
            iEncodedSizeWithTag10 += MenuHeaderLottie.ADAPTER.encodedSizeWithTag(111, restaurantInfo.getMenu_header_lottie());
        }
        if (restaurantInfo.getFeatured_section_info() != null) {
            iEncodedSizeWithTag10 += FeaturedSectionInfo.ADAPTER.encodedSizeWithTag(112, restaurantInfo.getFeatured_section_info());
        }
        if (!Intrinsics.e(restaurantInfo.getCampaign_id(), "")) {
            iEncodedSizeWithTag10 += protoAdapter.encodedSizeWithTag(113, restaurantInfo.getCampaign_id());
        }
        if (restaurantInfo.getDisable_search()) {
            iEncodedSizeWithTag10 += ProtoAdapter.BOOL.encodedSizeWithTag(Ed448PrivateKeyParameters.SIGNATURE_SIZE, Boolean.valueOf(restaurantInfo.getDisable_search()));
        }
        if (restaurantInfo.getHide_group_order()) {
            iEncodedSizeWithTag10 += ProtoAdapter.BOOL.encodedSizeWithTag(115, Boolean.valueOf(restaurantInfo.getHide_group_order()));
        }
        if (restaurantInfo.getHide_additional_options()) {
            iEncodedSizeWithTag10 += ProtoAdapter.BOOL.encodedSizeWithTag(116, Boolean.valueOf(restaurantInfo.getHide_additional_options()));
        }
        int iEncodedSizeWithTag11 = protoAdapter.asRepeated().encodedSizeWithTag(117, restaurantInfo.getRequest_contexts()) + iEncodedSizeWithTag10;
        if (restaurantInfo.getHas_bolt_items()) {
            iEncodedSizeWithTag11 += ProtoAdapter.BOOL.encodedSizeWithTag(118, Boolean.valueOf(restaurantInfo.getHas_bolt_items()));
        }
        if (restaurantInfo.getHas_static_info()) {
            iEncodedSizeWithTag11 += ProtoAdapter.BOOL.encodedSizeWithTag(119, Boolean.valueOf(restaurantInfo.getHas_static_info()));
        }
        if (restaurantInfo.getStatic_info() != null) {
            iEncodedSizeWithTag11 += StaticRestaurantInfo.ADAPTER.encodedSizeWithTag(120, restaurantInfo.getStatic_info());
        }
        if (restaurantInfo.getDish_style() != null) {
            iEncodedSizeWithTag11 += DishStyle.ADAPTER.encodedSizeWithTag(121, restaurantInfo.getDish_style());
        }
        if (restaurantInfo.getMenu_scroll_config() != null) {
            iEncodedSizeWithTag11 += MenuScrollConfig.ADAPTER.encodedSizeWithTag(ModuleDescriptor.MODULE_VERSION, restaurantInfo.getMenu_scroll_config());
        }
        if (restaurantInfo.getRatings_presentation_config() != null) {
            iEncodedSizeWithTag11 += RatingsPresentationConfig.ADAPTER.encodedSizeWithTag(BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU, restaurantInfo.getRatings_presentation_config());
        }
        if (restaurantInfo.getShow_eo_offer()) {
            iEncodedSizeWithTag11 += ProtoAdapter.BOOL.encodedSizeWithTag(124, Boolean.valueOf(restaurantInfo.getShow_eo_offer()));
        }
        if (restaurantInfo.getRestaurant_footer_info() != null) {
            iEncodedSizeWithTag11 += RestaurantFooterInfo.ADAPTER.encodedSizeWithTag(125, restaurantInfo.getRestaurant_footer_info());
        }
        if (restaurantInfo.getPrice_comparison_comms() != null) {
            iEncodedSizeWithTag11 += PriceComparisonComms.ADAPTER.encodedSizeWithTag(126, restaurantInfo.getPrice_comparison_comms());
        }
        int iEncodedSizeWithTag12 = PositionedWidgetBadgeList.ADAPTER.asRepeated().encodedSizeWithTag(127, restaurantInfo.getWidget_badges()) + iEncodedSizeWithTag11;
        if (restaurantInfo.getEnable_widget_badges()) {
            iEncodedSizeWithTag12 += ProtoAdapter.BOOL.encodedSizeWithTag(128, Boolean.valueOf(restaurantInfo.getEnable_widget_badges()));
        }
        if (restaurantInfo.getHide_ratings()) {
            iEncodedSizeWithTag12 += ProtoAdapter.BOOL.encodedSizeWithTag(129, Boolean.valueOf(restaurantInfo.getHide_ratings()));
        }
        if (restaurantInfo.getTimings_info() != null) {
            iEncodedSizeWithTag12 += TimingsInfo.ADAPTER.encodedSizeWithTag(130, restaurantInfo.getTimings_info());
        }
        if (!Intrinsics.e(restaurantInfo.getPhone(), "")) {
            iEncodedSizeWithTag12 += protoAdapter.encodedSizeWithTag(131, restaurantInfo.getPhone());
        }
        if (!Intrinsics.e(restaurantInfo.getPostal_code(), "")) {
            iEncodedSizeWithTag12 += protoAdapter.encodedSizeWithTag(132, restaurantInfo.getPostal_code());
        }
        if (!Intrinsics.e(restaurantInfo.getState(), "")) {
            iEncodedSizeWithTag12 += protoAdapter.encodedSizeWithTag(133, restaurantInfo.getState());
        }
        int iEncodedSizeWithTag13 = PreNudgeBanner.ADAPTER.asRepeated().encodedSizeWithTag(134, restaurantInfo.getPre_nudge_banners()) + iEncodedSizeWithTag12;
        if (restaurantInfo.getDynamic_sla() != null) {
            iEncodedSizeWithTag13 += DynamicSla.ADAPTER.encodedSizeWithTag(135, restaurantInfo.getDynamic_sla());
        }
        return restaurantInfo.getHide_cuisines() ? ProtoAdapter.BOOL.encodedSizeWithTag(136, Boolean.valueOf(restaurantInfo.getHide_cuisines())) + iEncodedSizeWithTag13 : iEncodedSizeWithTag13;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantInfo restaurantInfo = (RestaurantInfo) obj;
        RestaurantSlugs slugs = restaurantInfo.getSlugs();
        RestaurantSlugs restaurantSlugsRedact = slugs != null ? RestaurantSlugs.ADAPTER.redact(slugs) : null;
        FeeDetails fee_details = restaurantInfo.getFee_details();
        FeeDetails feeDetailsRedact = fee_details != null ? FeeDetails.ADAPTER.redact(fee_details) : null;
        RestaurantSla sla = restaurantInfo.getSla();
        RestaurantSla restaurantSlaRedact = sla != null ? RestaurantSla.ADAPTER.redact(sla) : null;
        RestaurantAvailability availability = restaurantInfo.getAvailability();
        RestaurantAvailability restaurantAvailabilityRedact = availability != null ? RestaurantAvailability.ADAPTER.redact(availability) : null;
        AggregatedDiscountInfo aggregated_discount_info = restaurantInfo.getAggregated_discount_info();
        AggregatedDiscountInfo aggregatedDiscountInfoRedact = aggregated_discount_info != null ? AggregatedDiscountInfo.ADAPTER.redact(aggregated_discount_info) : null;
        RestaurantBadges badges = restaurantInfo.getBadges();
        RestaurantBadges restaurantBadgesRedact = badges != null ? RestaurantBadges.ADAPTER.redact(badges) : null;
        ToolTip tool_tip = restaurantInfo.getTool_tip();
        ToolTip toolTipRedact = tool_tip != null ? ToolTip.ADAPTER.redact(tool_tip) : null;
        List listM256redactElements = Internal.m256redactElements(restaurantInfo.getRibbon(), Ribbon.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(restaurantInfo.getRating_disposition_list(), RatingDisposition.ADAPTER);
        UserLastRatingDetails user_last_rating_details = restaurantInfo.getUser_last_rating_details();
        UserLastRatingDetails userLastRatingDetailsRedact = user_last_rating_details != null ? UserLastRatingDetails.ADAPTER.redact(user_last_rating_details) : null;
        PreOrderSlot pre_order_slot = restaurantInfo.getPre_order_slot();
        PreOrderSlot preOrderSlotRedact = pre_order_slot != null ? PreOrderSlot.ADAPTER.redact(pre_order_slot) : null;
        RestaurantTakeawayInfo takeaway_info = restaurantInfo.getTakeaway_info();
        RestaurantTakeawayInfo restaurantTakeawayInfoRedact = takeaway_info != null ? RestaurantTakeawayInfo.ADAPTER.redact(takeaway_info) : null;
        List listM256redactElements3 = Internal.m256redactElements(restaurantInfo.getLabels(), RestaurantLabel.ADAPTER);
        AggregatedDiscountInfo aggregated_discount_info_v2 = restaurantInfo.getAggregated_discount_info_v2();
        AggregatedDiscountInfo aggregatedDiscountInfoRedact2 = aggregated_discount_info_v2 != null ? AggregatedDiscountInfo.ADAPTER.redact(aggregated_discount_info_v2) : null;
        RestaurantSlugs restaurantSlugs = restaurantSlugsRedact;
        List listM256redactElements4 = Internal.m256redactElements(restaurantInfo.getNudge_banners(), NudgeBanner.ADAPTER);
        HeaderBanner header_banner = restaurantInfo.getHeader_banner();
        HeaderBanner headerBannerRedact = header_banner != null ? HeaderBanner.ADAPTER.redact(header_banner) : null;
        List listM256redactElements5 = Internal.m256redactElements(restaurantInfo.getGeneral_purpose_info_list(), GeneralPurposeInfo.ADAPTER);
        List listM256redactElements6 = Internal.m256redactElements(restaurantInfo.getExpectation_notifiers(), ExpectationNotifier.ADAPTER);
        List listM256redactElements7 = Internal.m256redactElements(restaurantInfo.getTrade_campaign_headers_v2(), TradeCampaignHeader.ADAPTER);
        List listM256redactElements8 = Internal.m256redactElements(restaurantInfo.getGeneral_purpose_info_list_v2(), GeneralPurposeOuterInfo.ADAPTER);
        Map mapM257redactElements = Internal.m257redactElements(restaurantInfo.getItem_nudges(), ItemNudge.ADAPTER);
        BadgesEntityResponse badges_v2 = restaurantInfo.getBadges_v2();
        BadgesEntityResponse badgesEntityResponseRedact = badges_v2 != null ? BadgesEntityResponse.ADAPTER.redact(badges_v2) : null;
        RestaurantInfo.Accessibility accessibility = restaurantInfo.getAccessibility();
        RestaurantInfo.Accessibility accessibilityRedact = accessibility != null ? RestaurantInfo.Accessibility.ADAPTER.redact(accessibility) : null;
        AggregatedDiscountInfoV3 aggregated_discount_info_v3 = restaurantInfo.getAggregated_discount_info_v3();
        AggregatedDiscountInfoV3 aggregatedDiscountInfoV3Redact = aggregated_discount_info_v3 != null ? AggregatedDiscountInfoV3.ADAPTER.redact(aggregated_discount_info_v3) : null;
        LoyaltyDiscoverPresentationInfo loyalty_discover_presentation_info = restaurantInfo.getLoyalty_discover_presentation_info();
        LoyaltyDiscoverPresentationInfo loyaltyDiscoverPresentationInfoRedact = loyalty_discover_presentation_info != null ? LoyaltyDiscoverPresentationInfo.ADAPTER.redact(loyalty_discover_presentation_info) : null;
        List listM256redactElements9 = Internal.m256redactElements(restaurantInfo.getAttributes(), RestAttributes.ADAPTER);
        OrderabilityCommunication orderability_communication = restaurantInfo.getOrderability_communication();
        OrderabilityCommunication orderabilityCommunicationRedact = orderability_communication != null ? OrderabilityCommunication.ADAPTER.redact(orderability_communication) : null;
        BrandPages brand_pages = restaurantInfo.getBrand_pages();
        BrandPages brandPagesRedact = brand_pages != null ? BrandPages.ADAPTER.redact(brand_pages) : null;
        NearestOutletNudge nearest_outlet_nudge = restaurantInfo.getNearest_outlet_nudge();
        NearestOutletNudge nearestOutletNudgeRedact = nearest_outlet_nudge != null ? NearestOutletNudge.ADAPTER.redact(nearest_outlet_nudge) : null;
        Cta cta = restaurantInfo.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        DisabledInfo disabled_info = restaurantInfo.getDisabled_info();
        DisabledInfo disabledInfoRedact = disabled_info != null ? DisabledInfo.ADAPTER.redact(disabled_info) : null;
        Cta read_reviews_cta = restaurantInfo.getRead_reviews_cta();
        Cta ctaRedact2 = read_reviews_cta != null ? Cta.ADAPTER.redact(read_reviews_cta) : null;
        AdsUI differentiated_ui = restaurantInfo.getDifferentiated_ui();
        AdsUI adsUIRedact = differentiated_ui != null ? AdsUI.ADAPTER.redact(differentiated_ui) : null;
        ReviewsSummary reviews_summary = restaurantInfo.getReviews_summary();
        ReviewsSummary reviewsSummaryRedact = reviews_summary != null ? ReviewsSummary.ADAPTER.redact(reviews_summary) : null;
        DiscoverCartOrderabilityResponse cart_orderability_nudge_banner = restaurantInfo.getCart_orderability_nudge_banner();
        DiscoverCartOrderabilityResponse discoverCartOrderabilityResponseRedact = cart_orderability_nudge_banner != null ? DiscoverCartOrderabilityResponse.ADAPTER.redact(cart_orderability_nudge_banner) : null;
        List listM256redactElements10 = Internal.m256redactElements(restaurantInfo.getMedia_details(), MediaDetails.ADAPTER);
        ShowAllOutlet show_all_outlet = restaurantInfo.getShow_all_outlet();
        ShowAllOutlet showAllOutletRedact = show_all_outlet != null ? ShowAllOutlet.ADAPTER.redact(show_all_outlet) : null;
        List listM256redactElements11 = Internal.m256redactElements(restaurantInfo.getCreator_contents(), CreatorContent.ADAPTER);
        AggregatedDiscountInfoV4 aggregated_discount_info_v4 = restaurantInfo.getAggregated_discount_info_v4();
        AggregatedDiscountInfoV4 aggregatedDiscountInfoV4Redact = aggregated_discount_info_v4 != null ? AggregatedDiscountInfoV4.ADAPTER.redact(aggregated_discount_info_v4) : null;
        RxPersonalizedMarker rx_personalized_marker = restaurantInfo.getRx_personalized_marker();
        RxPersonalizedMarker rxPersonalizedMarkerRedact = rx_personalized_marker != null ? RxPersonalizedMarker.ADAPTER.redact(rx_personalized_marker) : null;
        HelpCard help_card = restaurantInfo.getHelp_card();
        HelpCard helpCardRedact = help_card != null ? HelpCard.ADAPTER.redact(help_card) : null;
        CategoryOrderValueConstraints constraints = restaurantInfo.getConstraints();
        CategoryOrderValueConstraints categoryOrderValueConstraintsRedact = constraints != null ? CategoryOrderValueConstraints.ADAPTER.redact(constraints) : null;
        RestaurantOfferPresentationInfo restaurant_offer_presentation_info = restaurantInfo.getRestaurant_offer_presentation_info();
        RestaurantOfferPresentationInfo restaurantOfferPresentationInfoRedact = restaurant_offer_presentation_info != null ? RestaurantOfferPresentationInfo.ADAPTER.redact(restaurant_offer_presentation_info) : null;
        TrainOrderDetails train_order_details = restaurantInfo.getTrain_order_details();
        TrainOrderDetails trainOrderDetailsRedact = train_order_details != null ? TrainOrderDetails.ADAPTER.redact(train_order_details) : null;
        ExternalRatings external_ratings = restaurantInfo.getExternal_ratings();
        ExternalRatings externalRatingsRedact = external_ratings != null ? ExternalRatings.ADAPTER.redact(external_ratings) : null;
        BackgroundImageOverlayInfo background_image_overlay_info = restaurantInfo.getBackground_image_overlay_info();
        BackgroundImageOverlayInfo backgroundImageOverlayInfoRedact = background_image_overlay_info != null ? BackgroundImageOverlayInfo.ADAPTER.redact(background_image_overlay_info) : null;
        PocketHeroMenuHeaderDropDown pocket_hero_menu_dropdown = restaurantInfo.getPocket_hero_menu_dropdown();
        PocketHeroMenuHeaderDropDown pocketHeroMenuHeaderDropDownRedact = pocket_hero_menu_dropdown != null ? PocketHeroMenuHeaderDropDown.ADAPTER.redact(pocket_hero_menu_dropdown) : null;
        PocketHeroToolTip pocket_hero_tool_tip = restaurantInfo.getPocket_hero_tool_tip();
        PocketHeroToolTip pocketHeroToolTipRedact = pocket_hero_tool_tip != null ? PocketHeroToolTip.ADAPTER.redact(pocket_hero_tool_tip) : null;
        Map mapM257redactElements2 = Internal.m257redactElements(restaurantInfo.getOffer_comms_style(), OfferCommsStyle.ADAPTER);
        PocketHeroMenuHeaderPopUp pocket_hero_menu_popup = restaurantInfo.getPocket_hero_menu_popup();
        PocketHeroMenuHeaderPopUp pocketHeroMenuHeaderPopUpRedact = pocket_hero_menu_popup != null ? PocketHeroMenuHeaderPopUp.ADAPTER.redact(pocket_hero_menu_popup) : null;
        MenuHeaderLottie menu_header_lottie = restaurantInfo.getMenu_header_lottie();
        MenuHeaderLottie menuHeaderLottieRedact = menu_header_lottie != null ? MenuHeaderLottie.ADAPTER.redact(menu_header_lottie) : null;
        FeaturedSectionInfo featured_section_info = restaurantInfo.getFeatured_section_info();
        FeaturedSectionInfo featuredSectionInfoRedact = featured_section_info != null ? FeaturedSectionInfo.ADAPTER.redact(featured_section_info) : null;
        StaticRestaurantInfo static_info = restaurantInfo.getStatic_info();
        StaticRestaurantInfo staticRestaurantInfoRedact = static_info != null ? StaticRestaurantInfo.ADAPTER.redact(static_info) : null;
        DishStyle dish_style = restaurantInfo.getDish_style();
        DishStyle dishStyleRedact = dish_style != null ? DishStyle.ADAPTER.redact(dish_style) : null;
        MenuScrollConfig menu_scroll_config = restaurantInfo.getMenu_scroll_config();
        MenuScrollConfig menuScrollConfigRedact = menu_scroll_config != null ? MenuScrollConfig.ADAPTER.redact(menu_scroll_config) : null;
        RatingsPresentationConfig ratings_presentation_config = restaurantInfo.getRatings_presentation_config();
        RatingsPresentationConfig ratingsPresentationConfigRedact = ratings_presentation_config != null ? RatingsPresentationConfig.ADAPTER.redact(ratings_presentation_config) : null;
        RestaurantFooterInfo restaurant_footer_info = restaurantInfo.getRestaurant_footer_info();
        RestaurantFooterInfo restaurantFooterInfoRedact = restaurant_footer_info != null ? RestaurantFooterInfo.ADAPTER.redact(restaurant_footer_info) : null;
        PriceComparisonComms price_comparison_comms = restaurantInfo.getPrice_comparison_comms();
        PriceComparisonComms priceComparisonCommsRedact = price_comparison_comms != null ? PriceComparisonComms.ADAPTER.redact(price_comparison_comms) : null;
        List listM256redactElements12 = Internal.m256redactElements(restaurantInfo.getWidget_badges(), PositionedWidgetBadgeList.ADAPTER);
        TimingsInfo timings_info = restaurantInfo.getTimings_info();
        TimingsInfo timingsInfoRedact = timings_info != null ? TimingsInfo.ADAPTER.redact(timings_info) : null;
        List listM256redactElements13 = Internal.m256redactElements(restaurantInfo.getPre_nudge_banners(), PreNudgeBanner.ADAPTER);
        DynamicSla dynamic_sla = restaurantInfo.getDynamic_sla();
        return RestaurantInfo.a(restaurantInfo, restaurantSlugs, feeDetailsRedact, restaurantSlaRedact, restaurantAvailabilityRedact, aggregatedDiscountInfoRedact, restaurantBadgesRedact, toolTipRedact, listM256redactElements, listM256redactElements2, userLastRatingDetailsRedact, preOrderSlotRedact, restaurantTakeawayInfoRedact, listM256redactElements3, aggregatedDiscountInfoRedact2, listM256redactElements4, headerBannerRedact, listM256redactElements5, listM256redactElements6, listM256redactElements7, listM256redactElements8, mapM257redactElements, badgesEntityResponseRedact, accessibilityRedact, aggregatedDiscountInfoV3Redact, loyaltyDiscoverPresentationInfoRedact, listM256redactElements9, orderabilityCommunicationRedact, brandPagesRedact, nearestOutletNudgeRedact, ctaRedact, disabledInfoRedact, ctaRedact2, adsUIRedact, reviewsSummaryRedact, discoverCartOrderabilityResponseRedact, listM256redactElements10, showAllOutletRedact, listM256redactElements11, aggregatedDiscountInfoV4Redact, rxPersonalizedMarkerRedact, helpCardRedact, categoryOrderValueConstraintsRedact, restaurantOfferPresentationInfoRedact, trainOrderDetailsRedact, externalRatingsRedact, backgroundImageOverlayInfoRedact, pocketHeroMenuHeaderDropDownRedact, pocketHeroToolTipRedact, mapM257redactElements2, pocketHeroMenuHeaderPopUpRedact, menuHeaderLottieRedact, featuredSectionInfoRedact, staticRestaurantInfoRedact, dishStyleRedact, menuScrollConfigRedact, ratingsPresentationConfigRedact, restaurantFooterInfoRedact, priceComparisonCommsRedact, listM256redactElements12, timingsInfoRedact, listM256redactElements13, dynamic_sla != null ? DynamicSla.ADAPTER.redact(dynamic_sla) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantInfo restaurantInfo = (RestaurantInfo) obj;
        reverseProtoWriter.writeBytes(restaurantInfo.unknownFields());
        if (restaurantInfo.getHide_cuisines()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 136, Boolean.valueOf(restaurantInfo.getHide_cuisines()));
        }
        if (restaurantInfo.getDynamic_sla() != null) {
            DynamicSla.ADAPTER.encodeWithTag(reverseProtoWriter, 135, restaurantInfo.getDynamic_sla());
        }
        PreNudgeBanner.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 134, restaurantInfo.getPre_nudge_banners());
        if (!Intrinsics.e(restaurantInfo.getState(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 133, restaurantInfo.getState());
        }
        if (!Intrinsics.e(restaurantInfo.getPostal_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 132, restaurantInfo.getPostal_code());
        }
        if (!Intrinsics.e(restaurantInfo.getPhone(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 131, restaurantInfo.getPhone());
        }
        if (restaurantInfo.getTimings_info() != null) {
            TimingsInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 130, restaurantInfo.getTimings_info());
        }
        if (restaurantInfo.getHide_ratings()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 129, Boolean.valueOf(restaurantInfo.getHide_ratings()));
        }
        if (restaurantInfo.getEnable_widget_badges()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 128, Boolean.valueOf(restaurantInfo.getEnable_widget_badges()));
        }
        PositionedWidgetBadgeList.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 127, restaurantInfo.getWidget_badges());
        if (restaurantInfo.getPrice_comparison_comms() != null) {
            PriceComparisonComms.ADAPTER.encodeWithTag(reverseProtoWriter, 126, restaurantInfo.getPrice_comparison_comms());
        }
        if (restaurantInfo.getRestaurant_footer_info() != null) {
            RestaurantFooterInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 125, restaurantInfo.getRestaurant_footer_info());
        }
        if (restaurantInfo.getShow_eo_offer()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 124, Boolean.valueOf(restaurantInfo.getShow_eo_offer()));
        }
        if (restaurantInfo.getRatings_presentation_config() != null) {
            RatingsPresentationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU, restaurantInfo.getRatings_presentation_config());
        }
        if (restaurantInfo.getMenu_scroll_config() != null) {
            MenuScrollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, ModuleDescriptor.MODULE_VERSION, restaurantInfo.getMenu_scroll_config());
        }
        if (restaurantInfo.getDish_style() != null) {
            DishStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 121, restaurantInfo.getDish_style());
        }
        if (restaurantInfo.getStatic_info() != null) {
            StaticRestaurantInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 120, restaurantInfo.getStatic_info());
        }
        if (restaurantInfo.getHas_static_info()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 119, Boolean.valueOf(restaurantInfo.getHas_static_info()));
        }
        if (restaurantInfo.getHas_bolt_items()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 118, Boolean.valueOf(restaurantInfo.getHas_bolt_items()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 117, restaurantInfo.getRequest_contexts());
        if (restaurantInfo.getHide_additional_options()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 116, Boolean.valueOf(restaurantInfo.getHide_additional_options()));
        }
        if (restaurantInfo.getHide_group_order()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 115, Boolean.valueOf(restaurantInfo.getHide_group_order()));
        }
        if (restaurantInfo.getDisable_search()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, Ed448PrivateKeyParameters.SIGNATURE_SIZE, Boolean.valueOf(restaurantInfo.getDisable_search()));
        }
        if (!Intrinsics.e(restaurantInfo.getCampaign_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 113, restaurantInfo.getCampaign_id());
        }
        if (restaurantInfo.getFeatured_section_info() != null) {
            FeaturedSectionInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 112, restaurantInfo.getFeatured_section_info());
        }
        if (restaurantInfo.getMenu_header_lottie() != null) {
            MenuHeaderLottie.ADAPTER.encodeWithTag(reverseProtoWriter, 111, restaurantInfo.getMenu_header_lottie());
        }
        if (!Intrinsics.e(restaurantInfo.getPocket_hero_cart_type(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 110, restaurantInfo.getPocket_hero_cart_type());
        }
        if (restaurantInfo.getPocket_hero_menu_popup() != null) {
            PocketHeroMenuHeaderPopUp.ADAPTER.encodeWithTag(reverseProtoWriter, 109, restaurantInfo.getPocket_hero_menu_popup());
        }
        if (!Intrinsics.e(restaurantInfo.getMenu_page_display_type(), MenuPageDisplayType.MENU_PAGE_DISPLAY_TYPE_INVALID.INSTANCE)) {
            MenuPageDisplayType.ADAPTER.encodeWithTag(reverseProtoWriter, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, restaurantInfo.getMenu_page_display_type());
        }
        ((ProtoAdapter) this.b.getF87262a()).encodeWithTag(reverseProtoWriter, PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE, restaurantInfo.getOffer_comms_style());
        if (restaurantInfo.getPocket_hero_tool_tip() != null) {
            PocketHeroToolTip.ADAPTER.encodeWithTag(reverseProtoWriter, PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE, restaurantInfo.getPocket_hero_tool_tip());
        }
        if (restaurantInfo.getPocket_hero_menu_dropdown() != null) {
            PocketHeroMenuHeaderDropDown.ADAPTER.encodeWithTag(reverseProtoWriter, PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE, restaurantInfo.getPocket_hero_menu_dropdown());
        }
        if (restaurantInfo.getBackground_image_overlay_info() != null) {
            BackgroundImageOverlayInfo.ADAPTER.encodeWithTag(reverseProtoWriter, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE, restaurantInfo.getBackground_image_overlay_info());
        }
        if (!Intrinsics.e(restaurantInfo.getRatings_display_preference(), RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_INVALID.INSTANCE)) {
            RatingsDisplayPreference.ADAPTER.encodeWithTag(reverseProtoWriter, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, restaurantInfo.getRatings_display_preference());
        }
        if (restaurantInfo.getExternal_ratings() != null) {
            ExternalRatings.ADAPTER.encodeWithTag(reverseProtoWriter, 102, restaurantInfo.getExternal_ratings());
        }
        if (restaurantInfo.getTrain_order_details() != null) {
            TrainOrderDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 101, restaurantInfo.getTrain_order_details());
        }
        if (restaurantInfo.getHas_kidscategory_items()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 100, Boolean.valueOf(restaurantInfo.getHas_kidscategory_items()));
        }
        if (restaurantInfo.getRestaurant_offer_presentation_info() != null) {
            RestaurantOfferPresentationInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 99, restaurantInfo.getRestaurant_offer_presentation_info());
        }
        if (restaurantInfo.getEnable_menuv2_bulk_edit_quantity()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 98, Boolean.valueOf(restaurantInfo.getEnable_menuv2_bulk_edit_quantity()));
        }
        if (restaurantInfo.getConstraints() != null) {
            CategoryOrderValueConstraints.ADAPTER.encodeWithTag(reverseProtoWriter, 97, restaurantInfo.getConstraints());
        }
        if (restaurantInfo.getHelp_card() != null) {
            HelpCard.ADAPTER.encodeWithTag(reverseProtoWriter, 96, restaurantInfo.getHelp_card());
        }
        if (!Intrinsics.e(restaurantInfo.getRestaurant_description(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 95, restaurantInfo.getRestaurant_description());
        }
        if (restaurantInfo.getRx_personalized_marker() != null) {
            RxPersonalizedMarker.ADAPTER.encodeWithTag(reverseProtoWriter, 94, restaurantInfo.getRx_personalized_marker());
        }
        if (!Intrinsics.e(restaurantInfo.getLat_long(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 93, restaurantInfo.getLat_long());
        }
        if (!Intrinsics.e(restaurantInfo.getArea_postal_code(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 92, restaurantInfo.getArea_postal_code());
        }
        if (restaurantInfo.getAggregated_discount_info_v4() != null) {
            AggregatedDiscountInfoV4.ADAPTER.encodeWithTag(reverseProtoWriter, 91, restaurantInfo.getAggregated_discount_info_v4());
        }
        CreatorContent.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 90, restaurantInfo.getCreator_contents());
        if (restaurantInfo.getIs_newly_onboarded()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 89, Boolean.valueOf(restaurantInfo.getIs_newly_onboarded()));
        }
        if (restaurantInfo.getShow_all_outlet() != null) {
            ShowAllOutlet.ADAPTER.encodeWithTag(reverseProtoWriter, 88, restaurantInfo.getShow_all_outlet());
        }
        MediaDetails.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 87, restaurantInfo.getMedia_details());
        if (!Intrinsics.e(restaurantInfo.getDisplay_type(), RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE)) {
            RestaurantDisplayType.ADAPTER.encodeWithTag(reverseProtoWriter, 86, restaurantInfo.getDisplay_type());
        }
        if (restaurantInfo.getCart_orderability_nudge_banner() != null) {
            DiscoverCartOrderabilityResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 85, restaurantInfo.getCart_orderability_nudge_banner());
        }
        if (restaurantInfo.getReviews_summary() != null) {
            ReviewsSummary.ADAPTER.encodeWithTag(reverseProtoWriter, 84, restaurantInfo.getReviews_summary());
        }
        if (restaurantInfo.getDifferentiated_ui() != null) {
            AdsUI.ADAPTER.encodeWithTag(reverseProtoWriter, 83, restaurantInfo.getDifferentiated_ui());
        }
        if (restaurantInfo.getRead_reviews_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 82, restaurantInfo.getRead_reviews_cta());
        }
        if (restaurantInfo.getDisabled_info() != null) {
            DisabledInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 81, restaurantInfo.getDisabled_info());
        }
        if (restaurantInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 80, restaurantInfo.getCta());
        }
        if (restaurantInfo.getNearest_outlet_nudge() != null) {
            NearestOutletNudge.ADAPTER.encodeWithTag(reverseProtoWriter, 79, restaurantInfo.getNearest_outlet_nudge());
        }
        if (restaurantInfo.getBrand_pages() != null) {
            BrandPages.ADAPTER.encodeWithTag(reverseProtoWriter, 78, restaurantInfo.getBrand_pages());
        }
        if (!Intrinsics.e(restaurantInfo.getBrand_header_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 77, restaurantInfo.getBrand_header_text());
        }
        if (restaurantInfo.getIs_guiltfree_brand()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 76, Boolean.valueOf(restaurantInfo.getIs_guiltfree_brand()));
        }
        if (restaurantInfo.getHas_guiltfree_items()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 75, Boolean.valueOf(restaurantInfo.getHas_guiltfree_items()));
        }
        if (restaurantInfo.getHas_bestseller_items()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 74, Boolean.valueOf(restaurantInfo.getHas_bestseller_items()));
        }
        if (restaurantInfo.getOrderability_communication() != null) {
            OrderabilityCommunication.ADAPTER.encodeWithTag(reverseProtoWriter, 73, restaurantInfo.getOrderability_communication());
        }
        if (!Intrinsics.e(restaurantInfo.getBackground_image(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 72, restaurantInfo.getBackground_image());
        }
        if (!Intrinsics.e(restaurantInfo.getRestaurant_category(), RestaurantCategory.RESTAURANT_CATEGORY_INVALID.INSTANCE)) {
            RestaurantCategory.ADAPTER.encodeWithTag(reverseProtoWriter, 71, restaurantInfo.getRestaurant_category());
        }
        if (restaurantInfo.getHas_healthy_items()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 70, Boolean.valueOf(restaurantInfo.getHas_healthy_items()));
        }
        RestAttributes.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 69, restaurantInfo.getAttributes());
        if (!Intrinsics.e(restaurantInfo.getAvailability_serviceability_message(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 68, restaurantInfo.getAvailability_serviceability_message());
        }
        if (!Intrinsics.e(restaurantInfo.getRating_slab(), RatingSlab.RATING_SLAB_INVALID.INSTANCE)) {
            RatingSlab.ADAPTER.encodeWithTag(reverseProtoWriter, 67, restaurantInfo.getRating_slab());
        }
        if (restaurantInfo.getLoyalty_discover_presentation_info() != null) {
            LoyaltyDiscoverPresentationInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 66, restaurantInfo.getLoyalty_discover_presentation_info());
        }
        if (restaurantInfo.getAggregated_discount_info_v3() != null) {
            AggregatedDiscountInfoV3.ADAPTER.encodeWithTag(reverseProtoWriter, 65, restaurantInfo.getAggregated_discount_info_v3());
        }
        if (restaurantInfo.getAccessibility() != null) {
            RestaurantInfo.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 64, restaurantInfo.getAccessibility());
        }
        if (!Intrinsics.e(restaurantInfo.getAlt_text(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 63, restaurantInfo.getAlt_text());
        }
        if (restaurantInfo.getBadges_v2() != null) {
            BadgesEntityResponse.ADAPTER.encodeWithTag(reverseProtoWriter, 62, restaurantInfo.getBadges_v2());
        }
        ((ProtoAdapter) this.f27138a.getF87262a()).encodeWithTag(reverseProtoWriter, 61, restaurantInfo.getItem_nudges());
        GeneralPurposeOuterInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 60, restaurantInfo.getGeneral_purpose_info_list_v2());
        TradeCampaignHeader.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 59, restaurantInfo.getTrade_campaign_headers_v2());
        ExpectationNotifier.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 58, restaurantInfo.getExpectation_notifiers());
        GeneralPurposeInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 57, restaurantInfo.getGeneral_purpose_info_list());
        if (restaurantInfo.getHeader_banner() != null) {
            HeaderBanner.ADAPTER.encodeWithTag(reverseProtoWriter, 56, restaurantInfo.getHeader_banner());
        }
        if (restaurantInfo.getIs_slot_invalid()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 55, Boolean.valueOf(restaurantInfo.getIs_slot_invalid()));
        }
        NudgeBanner.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 54, restaurantInfo.getNudge_banners());
        if (!Intrinsics.e(restaurantInfo.getTrade_campaign_headers(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 53, restaurantInfo.getTrade_campaign_headers());
        }
        if (!Intrinsics.e(restaurantInfo.getSimilar_restaurant_available(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 52, restaurantInfo.getSimilar_restaurant_available());
        }
        if (!Intrinsics.e(restaurantInfo.getFavorite(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 51, restaurantInfo.getFavorite());
        }
        if (!Intrinsics.e(restaurantInfo.getType(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 50, restaurantInfo.getType());
        }
        if (restaurantInfo.getHas_surge()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 49, Boolean.valueOf(restaurantInfo.getHas_surge()));
        }
        if (restaurantInfo.getAggregated_discount_info_v2() != null) {
            AggregatedDiscountInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 48, restaurantInfo.getAggregated_discount_info_v2());
        }
        if (restaurantInfo.getTotal_ratings() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 47, Integer.valueOf(restaurantInfo.getTotal_ratings()));
        }
        if (!Intrinsics.e(restaurantInfo.getLogo(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 46, restaurantInfo.getLogo());
        }
        RestaurantLabel.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 45, restaurantInfo.getLabels());
        if (restaurantInfo.getIs_open()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 44, Boolean.valueOf(restaurantInfo.getIs_open()));
        }
        if (!Intrinsics.e(restaurantInfo.getFull_address(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 43, restaurantInfo.getFull_address());
        }
        if (!Intrinsics.e(restaurantInfo.getUnorderable_message(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 42, restaurantInfo.getUnorderable_message());
        }
        if (restaurantInfo.getTakeaway_info() != null) {
            RestaurantTakeawayInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 41, restaurantInfo.getTakeaway_info());
        }
        if (restaurantInfo.getIs_cafe()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 40, Boolean.valueOf(restaurantInfo.getIs_cafe()));
        }
        if (restaurantInfo.getIs_festive_preorder()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 39, Boolean.valueOf(restaurantInfo.getIs_festive_preorder()));
        }
        if (restaurantInfo.getPre_order_slot() != null) {
            PreOrderSlot.ADAPTER.encodeWithTag(reverseProtoWriter, 38, restaurantInfo.getPre_order_slot());
        }
        if (restaurantInfo.getIs_preorderable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 37, Boolean.valueOf(restaurantInfo.getIs_preorderable()));
        }
        if (restaurantInfo.getUser_last_rating_details() != null) {
            UserLastRatingDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 36, restaurantInfo.getUser_last_rating_details());
        }
        RatingDisposition.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 35, restaurantInfo.getRating_disposition_list());
        if (!Intrinsics.e(restaurantInfo.getNew_user_default_string(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 34, restaurantInfo.getNew_user_default_string());
        }
        if (!Intrinsics.e(restaurantInfo.getThird_party_vendor(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 33, restaurantInfo.getThird_party_vendor());
        }
        if (restaurantInfo.getThird_party_address()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 32, Boolean.valueOf(restaurantInfo.getThird_party_address()));
        }
        if (restaurantInfo.getMulti_outlet()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 31, Boolean.valueOf(restaurantInfo.getMulti_outlet()));
        }
        if (!Intrinsics.e(restaurantInfo.getSlug_string(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 30, restaurantInfo.getSlug_string());
        }
        Ribbon.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 29, restaurantInfo.getRibbon());
        if (restaurantInfo.getTool_tip() != null) {
            ToolTip.ADAPTER.encodeWithTag(reverseProtoWriter, 28, restaurantInfo.getTool_tip());
        }
        if (restaurantInfo.getSld()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 27, Boolean.valueOf(restaurantInfo.getSld()));
        }
        if (restaurantInfo.getSelect()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 26, Boolean.valueOf(restaurantInfo.getSelect()));
        }
        if (restaurantInfo.getBadges() != null) {
            RestaurantBadges.ADAPTER.encodeWithTag(reverseProtoWriter, 25, restaurantInfo.getBadges());
        }
        if (restaurantInfo.getAggregated_discount_info() != null) {
            AggregatedDiscountInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 24, restaurantInfo.getAggregated_discount_info());
        }
        if (restaurantInfo.getAvailability() != null) {
            RestaurantAvailability.ADAPTER.encodeWithTag(reverseProtoWriter, 23, restaurantInfo.getAvailability());
        }
        if (restaurantInfo.getSla() != null) {
            RestaurantSla.ADAPTER.encodeWithTag(reverseProtoWriter, 22, restaurantInfo.getSla());
        }
        if (!Intrinsics.e(restaurantInfo.getAd_tracking_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 21, restaurantInfo.getAd_tracking_id());
        }
        if (restaurantInfo.getPromoted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 20, Boolean.valueOf(restaurantInfo.getPromoted()));
        }
        if (!Intrinsics.e(restaurantInfo.getTotal_ratings_string(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 19, restaurantInfo.getTotal_ratings_string());
        }
        if (!Intrinsics.e(restaurantInfo.getAvg_rating_string(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 18, restaurantInfo.getAvg_rating_string());
        }
        if (restaurantInfo.getParent_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 17, Long.valueOf(restaurantInfo.getParent_id()));
        }
        if (restaurantInfo.getFee_details() != null) {
            FeeDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 16, restaurantInfo.getFee_details());
        }
        if (restaurantInfo.getFavourite()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 15, Boolean.valueOf(restaurantInfo.getFavourite()));
        }
        if (restaurantInfo.getVeg()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 14, Boolean.valueOf(restaurantInfo.getVeg()));
        }
        if (!Float.valueOf(restaurantInfo.getAvg_rating()).equals(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO))) {
            ProtoAdapter.FLOAT.encodeWithTag(reverseProtoWriter, 13, Float.valueOf(restaurantInfo.getAvg_rating()));
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 12, restaurantInfo.getCuisines());
        if (!Intrinsics.e(restaurantInfo.getCost_for_two_message(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 11, restaurantInfo.getCost_for_two_message());
        }
        if (!Intrinsics.e(restaurantInfo.getCost_for_two(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 10, restaurantInfo.getCost_for_two());
        }
        if (!Intrinsics.e(restaurantInfo.getArea_name(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 9, restaurantInfo.getArea_name());
        }
        if (!Intrinsics.e(restaurantInfo.getLocality(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 8, restaurantInfo.getLocality());
        }
        if (!Intrinsics.e(restaurantInfo.getAddress(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 7, restaurantInfo.getAddress());
        }
        if (!Intrinsics.e(restaurantInfo.getCloudinary_image_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, restaurantInfo.getCloudinary_image_id());
        }
        if (!Intrinsics.e(restaurantInfo.getUnique_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, restaurantInfo.getUnique_id());
        }
        if (restaurantInfo.getSlugs() != null) {
            RestaurantSlugs.ADAPTER.encodeWithTag(reverseProtoWriter, 4, restaurantInfo.getSlugs());
        }
        if (!Intrinsics.e(restaurantInfo.getCity(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, restaurantInfo.getCity());
        }
        if (!Intrinsics.e(restaurantInfo.getName(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, restaurantInfo.getName());
        }
        if (Intrinsics.e(restaurantInfo.getId(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, restaurantInfo.getId());
    }
}
