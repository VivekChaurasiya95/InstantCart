package com.swiggy.presentation.food.v2;

import com.appsflyer.attribution.RequestError;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.HelpCard;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import com.swiggy.ordercategoryservice.v1.RestaurantCategory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
public final class sc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList;
        RestaurantCategory restaurantCategoryDecode;
        ArrayList arrayList2;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        RatingSlab.RATING_SLAB_INVALID rating_slab_invalid = RatingSlab.RATING_SLAB_INVALID.INSTANCE;
        ArrayList arrayList10 = new ArrayList();
        RestaurantCategory.RESTAURANT_CATEGORY_INVALID restaurant_category_invalid = RestaurantCategory.RESTAURANT_CATEGORY_INVALID.INSTANCE;
        RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID restaurant_display_type_invalid = RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE;
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_INVALID ratings_display_preference_invalid = RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_INVALID.INSTANCE;
        MenuPageDisplayType.MENU_PAGE_DISPLAY_TYPE_INVALID menu_page_display_type_invalid = MenuPageDisplayType.MENU_PAGE_DISPLAY_TYPE_INVALID.INSTANCE;
        RestaurantDisplayType restaurantDisplayTypeDecode = restaurant_display_type_invalid;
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
        RestaurantSlugs restaurantSlugsDecode = null;
        ToolTip toolTipDecode = null;
        UserLastRatingDetails userLastRatingDetailsDecode = null;
        PreOrderSlot preOrderSlotDecode = null;
        RestaurantTakeawayInfo restaurantTakeawayInfoDecode = null;
        HeaderBanner headerBannerDecode = null;
        StaticRestaurantInfo.Accessibility accessibilityDecode = null;
        NearestOutletNudge nearestOutletNudgeDecode = null;
        Cta ctaDecode = null;
        DisabledInfo disabledInfoDecode = null;
        Cta ctaDecode2 = null;
        AdsUI adsUIDecode = null;
        ReviewsSummary reviewsSummaryDecode = null;
        ShowAllOutlet showAllOutletDecode = null;
        HelpCard helpCardDecode = null;
        CategoryOrderValueConstraints categoryOrderValueConstraintsDecode = null;
        ExternalRatings externalRatingsDecode = null;
        BackgroundImageOverlayInfo backgroundImageOverlayInfoDecode = null;
        FeaturedSectionInfo featuredSectionInfoDecode = null;
        double dDoubleValue = 0.0d;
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
        long jLongValue = 0;
        RatingsDisplayPreference ratingsDisplayPreferenceDecode = ratings_display_preference_invalid;
        MenuPageDisplayType menuPageDisplayTypeDecode = menu_page_display_type_invalid;
        String strDecode24 = strDecode23;
        String strDecode25 = strDecode24;
        String strDecode26 = strDecode25;
        String strDecode27 = strDecode26;
        String strDecode28 = strDecode27;
        RestaurantCategory restaurantCategory = restaurant_category_invalid;
        RatingSlab ratingSlabDecode = rating_slab_invalid;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                RestaurantCategory restaurantCategory2 = restaurantCategory;
                ArrayList arrayList13 = arrayList5;
                ByteString byteStringEndMessageAndGetUnknownFields = protoReader.endMessageAndGetUnknownFields(jBeginMessage);
                return new StaticRestaurantInfo(strDecode24, strDecode25, strDecode26, restaurantSlugsDecode, strDecode27, strDecode28, strDecode, strDecode2, strDecode3, strDecode4, strDecode5, arrayList3, dDoubleValue, zBooleanValue, zBooleanValue2, jLongValue, strDecode6, strDecode7, zBooleanValue3, zBooleanValue4, zBooleanValue5, toolTipDecode, arrayList4, strDecode8, zBooleanValue6, zBooleanValue7, strDecode9, strDecode10, arrayList13, userLastRatingDetailsDecode, zBooleanValue8, preOrderSlotDecode, zBooleanValue9, zBooleanValue10, restaurantTakeawayInfoDecode, strDecode11, strDecode12, zBooleanValue11, arrayList6, strDecode13, iIntValue, strDecode14, strDecode15, zBooleanValue12, headerBannerDecode, arrayList7, arrayList8, arrayList9, strDecode16, accessibilityDecode, ratingSlabDecode, strDecode17, arrayList10, zBooleanValue13, restaurantCategory2, strDecode18, zBooleanValue14, zBooleanValue15, zBooleanValue16, strDecode19, nearestOutletNudgeDecode, ctaDecode, disabledInfoDecode, ctaDecode2, adsUIDecode, reviewsSummaryDecode, restaurantDisplayTypeDecode, arrayList11, showAllOutletDecode, zBooleanValue17, arrayList12, strDecode20, strDecode21, strDecode22, helpCardDecode, categoryOrderValueConstraintsDecode, zBooleanValue18, zBooleanValue19, externalRatingsDecode, ratingsDisplayPreferenceDecode, backgroundImageOverlayInfoDecode, menuPageDisplayTypeDecode, featuredSectionInfoDecode, strDecode23, zBooleanValue20, zBooleanValue21, byteStringEndMessageAndGetUnknownFields);
            }
            switch (iNextTag) {
                case 1:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode24 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode25 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode26 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    restaurantSlugsDecode = RestaurantSlugs.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode27 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode28 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 12:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    arrayList3.add(ProtoAdapter.STRING.decode(protoReader));
                    ratingSlabDecode = ratingSlabDecode;
                    break;
                case 13:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    dDoubleValue = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
                    break;
                case 14:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 15:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 16:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                default:
                    protoReader.readUnknownField(iNextTag);
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    break;
                case 17:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 18:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 20:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 26:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue5 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 28:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    toolTipDecode = ToolTip.ADAPTER.decode(protoReader);
                    break;
                case 29:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    arrayList.add(Ribbon.ADAPTER.decode(protoReader));
                    ratingSlabDecode = ratingSlabDecode;
                    break;
                case 30:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 31:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue6 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 32:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue7 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 33:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 34:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    arrayList5.add(RatingDisposition.ADAPTER.decode(protoReader));
                    ratingSlabDecode = ratingSlabDecode;
                    break;
                case 36:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    userLastRatingDetailsDecode = UserLastRatingDetails.ADAPTER.decode(protoReader);
                    break;
                case 37:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue8 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 38:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    preOrderSlotDecode = PreOrderSlot.ADAPTER.decode(protoReader);
                    break;
                case 39:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue9 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 40:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue10 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    restaurantTakeawayInfoDecode = RestaurantTakeawayInfo.ADAPTER.decode(protoReader);
                    break;
                case 42:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 43:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 44:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue11 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 45:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    arrayList6.add(RestaurantLabel.ADAPTER.decode(protoReader));
                    ratingSlabDecode = ratingSlabDecode;
                    break;
                case 46:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode13 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 47:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode14 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 49:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode15 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 50:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue12 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 51:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    headerBannerDecode = HeaderBanner.ADAPTER.decode(protoReader);
                    break;
                case 52:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    arrayList7.add(ExpectationNotifier.ADAPTER.decode(protoReader));
                    ratingSlabDecode = ratingSlabDecode;
                    break;
                case 53:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    arrayList8.add(TradeCampaignHeader.ADAPTER.decode(protoReader));
                    ratingSlabDecode = ratingSlabDecode;
                    break;
                case 54:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    arrayList9.add(GeneralPurposeOuterInfo.ADAPTER.decode(protoReader));
                    ratingSlabDecode = ratingSlabDecode;
                    break;
                case 55:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode16 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 56:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    accessibilityDecode = StaticRestaurantInfo.Accessibility.ADAPTER.decode(protoReader);
                    break;
                case 57:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    try {
                        ratingSlabDecode = RatingSlab.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        ratingSlabDecode = ratingSlabDecode;
                    }
                    break;
                case 58:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode17 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 59:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    arrayList10.add(RestAttributes.ADAPTER.decode(protoReader));
                    ratingSlabDecode = ratingSlabDecode;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue13 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 61:
                    jBeginMessage = jBeginMessage;
                    RestaurantCategory restaurantCategory3 = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    try {
                        restaurantCategoryDecode = RestaurantCategory.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        restaurantCategoryDecode = restaurantCategory3;
                    }
                    ratingSlabDecode = ratingSlabDecode;
                    restaurantCategory = restaurantCategoryDecode;
                    break;
                case 62:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode18 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue14 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 64:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue15 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 65:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    zBooleanValue16 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 66:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    strDecode19 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 67:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    nearestOutletNudgeDecode = NearestOutletNudge.ADAPTER.decode(protoReader);
                    break;
                case 68:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 69:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    disabledInfoDecode = DisabledInfo.ADAPTER.decode(protoReader);
                    break;
                case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    ctaDecode2 = Cta.ADAPTER.decode(protoReader);
                    break;
                case 71:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    adsUIDecode = AdsUI.ADAPTER.decode(protoReader);
                    break;
                case 72:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    ratingSlabDecode = ratingSlabDecode;
                    reviewsSummaryDecode = ReviewsSummary.ADAPTER.decode(protoReader);
                    break;
                case 73:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList2 = arrayList4;
                    arrayList5 = arrayList5;
                    try {
                        restaurantDisplayTypeDecode = RestaurantDisplayType.ADAPTER.decode(protoReader);
                        arrayList = arrayList2;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        arrayList = arrayList2;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                    }
                    ratingSlabDecode = ratingSlabDecode;
                    break;
                case 74:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList2 = arrayList4;
                    arrayList5 = arrayList5;
                    arrayList11.add(MediaDetails.ADAPTER.decode(protoReader));
                    arrayList = arrayList2;
                    ratingSlabDecode = ratingSlabDecode;
                    break;
                case 75:
                    arrayList4 = arrayList4;
                    arrayList5 = arrayList5;
                    showAllOutletDecode = ShowAllOutlet.ADAPTER.decode(protoReader);
                    arrayList = arrayList4;
                    break;
                case 76:
                    arrayList4 = arrayList4;
                    arrayList5 = arrayList5;
                    zBooleanValue17 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList4;
                    break;
                case 77:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList2 = arrayList4;
                    arrayList5 = arrayList5;
                    arrayList12.add(CreatorContent.ADAPTER.decode(protoReader));
                    arrayList = arrayList2;
                    ratingSlabDecode = ratingSlabDecode;
                    break;
                case 78:
                    arrayList4 = arrayList4;
                    arrayList5 = arrayList5;
                    strDecode20 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList4;
                    break;
                case 79:
                    arrayList4 = arrayList4;
                    arrayList5 = arrayList5;
                    strDecode21 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList4;
                    break;
                case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                    arrayList4 = arrayList4;
                    arrayList5 = arrayList5;
                    strDecode22 = ProtoAdapter.STRING.decode(protoReader);
                    arrayList = arrayList4;
                    break;
                case 81:
                    arrayList4 = arrayList4;
                    arrayList5 = arrayList5;
                    helpCardDecode = HelpCard.ADAPTER.decode(protoReader);
                    arrayList = arrayList4;
                    break;
                case 82:
                    arrayList4 = arrayList4;
                    arrayList5 = arrayList5;
                    categoryOrderValueConstraintsDecode = CategoryOrderValueConstraints.ADAPTER.decode(protoReader);
                    arrayList = arrayList4;
                    break;
                case 83:
                    arrayList4 = arrayList4;
                    arrayList5 = arrayList5;
                    zBooleanValue18 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList4;
                    break;
                case 84:
                    arrayList4 = arrayList4;
                    arrayList5 = arrayList5;
                    zBooleanValue19 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    arrayList = arrayList4;
                    break;
                case 85:
                    arrayList4 = arrayList4;
                    arrayList5 = arrayList5;
                    externalRatingsDecode = ExternalRatings.ADAPTER.decode(protoReader);
                    arrayList = arrayList4;
                    break;
                case 86:
                    try {
                        ratingsDisplayPreferenceDecode = RatingsDisplayPreference.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e5) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e5.value));
                    }
                    arrayList = arrayList4;
                    break;
                case 87:
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    ratingSlabDecode = ratingSlabDecode;
                    backgroundImageOverlayInfoDecode = BackgroundImageOverlayInfo.ADAPTER.decode(protoReader);
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    break;
                case 88:
                    try {
                        menuPageDisplayTypeDecode = MenuPageDisplayType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e6) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e6.value));
                    }
                    ratingSlabDecode = ratingSlabDecode;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    break;
                case 89:
                    featuredSectionInfoDecode = FeaturedSectionInfo.ADAPTER.decode(protoReader);
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    break;
                case 90:
                    strDecode23 = ProtoAdapter.STRING.decode(protoReader);
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    break;
                case 91:
                    zBooleanValue20 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    break;
                case 92:
                    zBooleanValue21 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    jBeginMessage = jBeginMessage;
                    restaurantCategory = restaurantCategory;
                    arrayList5 = arrayList5;
                    arrayList = arrayList4;
                    break;
            }
            arrayList4 = arrayList;
            ratingSlabDecode = ratingSlabDecode;
            arrayList5 = arrayList5;
            restaurantCategory = restaurantCategory;
            jBeginMessage = jBeginMessage;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StaticRestaurantInfo staticRestaurantInfo = (StaticRestaurantInfo) obj;
        reverseProtoWriter.writeBytes(staticRestaurantInfo.unknownFields());
        if (staticRestaurantInfo.getHas_bolt_items()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 92, Boolean.valueOf(staticRestaurantInfo.getHas_bolt_items()));
        }
        if (staticRestaurantInfo.getDisable_search()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 91, Boolean.valueOf(staticRestaurantInfo.getDisable_search()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getCampaign_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 90, staticRestaurantInfo.getCampaign_id());
        }
        if (staticRestaurantInfo.getFeatured_section_info() != null) {
            FeaturedSectionInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 89, staticRestaurantInfo.getFeatured_section_info());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getMenu_page_display_type(), MenuPageDisplayType.MENU_PAGE_DISPLAY_TYPE_INVALID.INSTANCE)) {
            MenuPageDisplayType.ADAPTER.encodeWithTag(reverseProtoWriter, 88, staticRestaurantInfo.getMenu_page_display_type());
        }
        if (staticRestaurantInfo.getBackground_image_overlay_info() != null) {
            BackgroundImageOverlayInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 87, staticRestaurantInfo.getBackground_image_overlay_info());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getRatings_display_preference(), RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_INVALID.INSTANCE)) {
            RatingsDisplayPreference.ADAPTER.encodeWithTag(reverseProtoWriter, 86, staticRestaurantInfo.getRatings_display_preference());
        }
        if (staticRestaurantInfo.getExternal_ratings() != null) {
            ExternalRatings.ADAPTER.encodeWithTag(reverseProtoWriter, 85, staticRestaurantInfo.getExternal_ratings());
        }
        if (staticRestaurantInfo.getHas_kidscategory_items()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 84, Boolean.valueOf(staticRestaurantInfo.getHas_kidscategory_items()));
        }
        if (staticRestaurantInfo.getEnable_menuv2_bulk_edit_quantity()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 83, Boolean.valueOf(staticRestaurantInfo.getEnable_menuv2_bulk_edit_quantity()));
        }
        if (staticRestaurantInfo.getConstraints() != null) {
            CategoryOrderValueConstraints.ADAPTER.encodeWithTag(reverseProtoWriter, 82, staticRestaurantInfo.getConstraints());
        }
        if (staticRestaurantInfo.getHelp_card() != null) {
            HelpCard.ADAPTER.encodeWithTag(reverseProtoWriter, 81, staticRestaurantInfo.getHelp_card());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getRestaurant_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 80, staticRestaurantInfo.getRestaurant_description());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getLat_long(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 79, staticRestaurantInfo.getLat_long());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getArea_postal_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 78, staticRestaurantInfo.getArea_postal_code());
        }
        CreatorContent.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 77, staticRestaurantInfo.getCreator_contents());
        if (staticRestaurantInfo.getIs_newly_onboarded()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 76, Boolean.valueOf(staticRestaurantInfo.getIs_newly_onboarded()));
        }
        if (staticRestaurantInfo.getShow_all_outlet() != null) {
            ShowAllOutlet.ADAPTER.encodeWithTag(reverseProtoWriter, 75, staticRestaurantInfo.getShow_all_outlet());
        }
        MediaDetails.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 74, staticRestaurantInfo.getMedia_details());
        if (!Intrinsics.e(staticRestaurantInfo.getDisplay_type(), RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE)) {
            RestaurantDisplayType.ADAPTER.encodeWithTag(reverseProtoWriter, 73, staticRestaurantInfo.getDisplay_type());
        }
        if (staticRestaurantInfo.getReviews_summary() != null) {
            ReviewsSummary.ADAPTER.encodeWithTag(reverseProtoWriter, 72, staticRestaurantInfo.getReviews_summary());
        }
        if (staticRestaurantInfo.getDifferentiated_ui() != null) {
            AdsUI.ADAPTER.encodeWithTag(reverseProtoWriter, 71, staticRestaurantInfo.getDifferentiated_ui());
        }
        if (staticRestaurantInfo.getRead_reviews_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 70, staticRestaurantInfo.getRead_reviews_cta());
        }
        if (staticRestaurantInfo.getDisabled_info() != null) {
            DisabledInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 69, staticRestaurantInfo.getDisabled_info());
        }
        if (staticRestaurantInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 68, staticRestaurantInfo.getCta());
        }
        if (staticRestaurantInfo.getNearest_outlet_nudge() != null) {
            NearestOutletNudge.ADAPTER.encodeWithTag(reverseProtoWriter, 67, staticRestaurantInfo.getNearest_outlet_nudge());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getBrand_header_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 66, staticRestaurantInfo.getBrand_header_text());
        }
        if (staticRestaurantInfo.getIs_guiltfree_brand()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 65, Boolean.valueOf(staticRestaurantInfo.getIs_guiltfree_brand()));
        }
        if (staticRestaurantInfo.getHas_guiltfree_items()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 64, Boolean.valueOf(staticRestaurantInfo.getHas_guiltfree_items()));
        }
        if (staticRestaurantInfo.getHas_bestseller_items()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 63, Boolean.valueOf(staticRestaurantInfo.getHas_bestseller_items()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getBackground_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 62, staticRestaurantInfo.getBackground_image());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getRestaurant_category(), RestaurantCategory.RESTAURANT_CATEGORY_INVALID.INSTANCE)) {
            RestaurantCategory.ADAPTER.encodeWithTag(reverseProtoWriter, 61, staticRestaurantInfo.getRestaurant_category());
        }
        if (staticRestaurantInfo.getHas_healthy_items()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 60, Boolean.valueOf(staticRestaurantInfo.getHas_healthy_items()));
        }
        RestAttributes.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 59, staticRestaurantInfo.getAttributes());
        if (!Intrinsics.e(staticRestaurantInfo.getAvailability_serviceability_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 58, staticRestaurantInfo.getAvailability_serviceability_message());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getRating_slab(), RatingSlab.RATING_SLAB_INVALID.INSTANCE)) {
            RatingSlab.ADAPTER.encodeWithTag(reverseProtoWriter, 57, staticRestaurantInfo.getRating_slab());
        }
        if (staticRestaurantInfo.getAccessibility() != null) {
            StaticRestaurantInfo.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 56, staticRestaurantInfo.getAccessibility());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getAlt_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 55, staticRestaurantInfo.getAlt_text());
        }
        GeneralPurposeOuterInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 54, staticRestaurantInfo.getGeneral_purpose_info_list_v2());
        TradeCampaignHeader.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 53, staticRestaurantInfo.getTrade_campaign_headers_v2());
        ExpectationNotifier.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 52, staticRestaurantInfo.getExpectation_notifiers());
        if (staticRestaurantInfo.getHeader_banner() != null) {
            HeaderBanner.ADAPTER.encodeWithTag(reverseProtoWriter, 51, staticRestaurantInfo.getHeader_banner());
        }
        if (staticRestaurantInfo.getIs_slot_invalid()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 50, Boolean.valueOf(staticRestaurantInfo.getIs_slot_invalid()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getSimilar_restaurant_available(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 49, staticRestaurantInfo.getSimilar_restaurant_available());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 48, staticRestaurantInfo.getType());
        }
        if (staticRestaurantInfo.getTotal_ratings() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 47, Integer.valueOf(staticRestaurantInfo.getTotal_ratings()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 46, staticRestaurantInfo.getLogo());
        }
        RestaurantLabel.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 45, staticRestaurantInfo.getLabels());
        if (staticRestaurantInfo.getIs_open()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 44, Boolean.valueOf(staticRestaurantInfo.getIs_open()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getFull_address(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 43, staticRestaurantInfo.getFull_address());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getUnorderable_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 42, staticRestaurantInfo.getUnorderable_message());
        }
        if (staticRestaurantInfo.getTakeaway_info() != null) {
            RestaurantTakeawayInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 41, staticRestaurantInfo.getTakeaway_info());
        }
        if (staticRestaurantInfo.getIs_cafe()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 40, Boolean.valueOf(staticRestaurantInfo.getIs_cafe()));
        }
        if (staticRestaurantInfo.getIs_festive_preorder()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 39, Boolean.valueOf(staticRestaurantInfo.getIs_festive_preorder()));
        }
        if (staticRestaurantInfo.getPre_order_slot() != null) {
            PreOrderSlot.ADAPTER.encodeWithTag(reverseProtoWriter, 38, staticRestaurantInfo.getPre_order_slot());
        }
        if (staticRestaurantInfo.getIs_preorderable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 37, Boolean.valueOf(staticRestaurantInfo.getIs_preorderable()));
        }
        if (staticRestaurantInfo.getUser_last_rating_details() != null) {
            UserLastRatingDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 36, staticRestaurantInfo.getUser_last_rating_details());
        }
        RatingDisposition.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 35, staticRestaurantInfo.getRating_disposition_list());
        if (!Intrinsics.e(staticRestaurantInfo.getNew_user_default_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 34, staticRestaurantInfo.getNew_user_default_string());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getThird_party_vendor(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 33, staticRestaurantInfo.getThird_party_vendor());
        }
        if (staticRestaurantInfo.getThird_party_address()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 32, Boolean.valueOf(staticRestaurantInfo.getThird_party_address()));
        }
        if (staticRestaurantInfo.getMulti_outlet()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 31, Boolean.valueOf(staticRestaurantInfo.getMulti_outlet()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getSlug_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 30, staticRestaurantInfo.getSlug_string());
        }
        Ribbon.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 29, staticRestaurantInfo.getRibbon());
        if (staticRestaurantInfo.getTool_tip() != null) {
            ToolTip.ADAPTER.encodeWithTag(reverseProtoWriter, 28, staticRestaurantInfo.getTool_tip());
        }
        if (staticRestaurantInfo.getSld()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 27, Boolean.valueOf(staticRestaurantInfo.getSld()));
        }
        if (staticRestaurantInfo.getSelect()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 26, Boolean.valueOf(staticRestaurantInfo.getSelect()));
        }
        if (staticRestaurantInfo.getPromoted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 20, Boolean.valueOf(staticRestaurantInfo.getPromoted()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getTotal_ratings_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 19, staticRestaurantInfo.getTotal_ratings_string());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getAvg_rating_string(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, staticRestaurantInfo.getAvg_rating_string());
        }
        if (staticRestaurantInfo.getParent_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 17, Long.valueOf(staticRestaurantInfo.getParent_id()));
        }
        if (staticRestaurantInfo.getFavourite()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 15, Boolean.valueOf(staticRestaurantInfo.getFavourite()));
        }
        if (staticRestaurantInfo.getVeg()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 14, Boolean.valueOf(staticRestaurantInfo.getVeg()));
        }
        if (!Double.valueOf(staticRestaurantInfo.getAvg_rating()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 13, Double.valueOf(staticRestaurantInfo.getAvg_rating()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 12, staticRestaurantInfo.getCuisines());
        if (!Intrinsics.e(staticRestaurantInfo.getCost_for_two_message(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 11, staticRestaurantInfo.getCost_for_two_message());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getCost_for_two(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 10, staticRestaurantInfo.getCost_for_two());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getArea_name(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 9, staticRestaurantInfo.getArea_name());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getLocality(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 8, staticRestaurantInfo.getLocality());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getAddress(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 7, staticRestaurantInfo.getAddress());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getCloudinary_image_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, staticRestaurantInfo.getCloudinary_image_id());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getUnique_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, staticRestaurantInfo.getUnique_id());
        }
        if (staticRestaurantInfo.getSlugs() != null) {
            RestaurantSlugs.ADAPTER.encodeWithTag(reverseProtoWriter, 4, staticRestaurantInfo.getSlugs());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getCity(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, staticRestaurantInfo.getCity());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getName(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, staticRestaurantInfo.getName());
        }
        if (Intrinsics.e(staticRestaurantInfo.getId(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, staticRestaurantInfo.getId());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StaticRestaurantInfo staticRestaurantInfo = (StaticRestaurantInfo) obj;
        int iE = staticRestaurantInfo.unknownFields().e();
        if (!Intrinsics.e(staticRestaurantInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, staticRestaurantInfo.getId());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, staticRestaurantInfo.getName());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getCity(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, staticRestaurantInfo.getCity());
        }
        if (staticRestaurantInfo.getSlugs() != null) {
            iE += RestaurantSlugs.ADAPTER.encodedSizeWithTag(4, staticRestaurantInfo.getSlugs());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getUnique_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, staticRestaurantInfo.getUnique_id());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getCloudinary_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, staticRestaurantInfo.getCloudinary_image_id());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getAddress(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, staticRestaurantInfo.getAddress());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getLocality(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, staticRestaurantInfo.getLocality());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getArea_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, staticRestaurantInfo.getArea_name());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getCost_for_two(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, staticRestaurantInfo.getCost_for_two());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getCost_for_two_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(11, staticRestaurantInfo.getCost_for_two_message());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(12, staticRestaurantInfo.getCuisines()) + iE;
        if (!Double.valueOf(staticRestaurantInfo.getAvg_rating()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            iEncodedSizeWithTag += ProtoAdapter.DOUBLE.encodedSizeWithTag(13, Double.valueOf(staticRestaurantInfo.getAvg_rating()));
        }
        if (staticRestaurantInfo.getVeg()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(14, Boolean.valueOf(staticRestaurantInfo.getVeg()));
        }
        if (staticRestaurantInfo.getFavourite()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(15, Boolean.valueOf(staticRestaurantInfo.getFavourite()));
        }
        if (staticRestaurantInfo.getParent_id() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT64.encodedSizeWithTag(17, Long.valueOf(staticRestaurantInfo.getParent_id()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getAvg_rating_string(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(18, staticRestaurantInfo.getAvg_rating_string());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getTotal_ratings_string(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(19, staticRestaurantInfo.getTotal_ratings_string());
        }
        if (staticRestaurantInfo.getPromoted()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(20, Boolean.valueOf(staticRestaurantInfo.getPromoted()));
        }
        if (staticRestaurantInfo.getSelect()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(26, Boolean.valueOf(staticRestaurantInfo.getSelect()));
        }
        if (staticRestaurantInfo.getSld()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(27, Boolean.valueOf(staticRestaurantInfo.getSld()));
        }
        if (staticRestaurantInfo.getTool_tip() != null) {
            iEncodedSizeWithTag += ToolTip.ADAPTER.encodedSizeWithTag(28, staticRestaurantInfo.getTool_tip());
        }
        int iEncodedSizeWithTag2 = Ribbon.ADAPTER.asRepeated().encodedSizeWithTag(29, staticRestaurantInfo.getRibbon()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(staticRestaurantInfo.getSlug_string(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(30, staticRestaurantInfo.getSlug_string());
        }
        if (staticRestaurantInfo.getMulti_outlet()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(31, Boolean.valueOf(staticRestaurantInfo.getMulti_outlet()));
        }
        if (staticRestaurantInfo.getThird_party_address()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(32, Boolean.valueOf(staticRestaurantInfo.getThird_party_address()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getThird_party_vendor(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(33, staticRestaurantInfo.getThird_party_vendor());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getNew_user_default_string(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(34, staticRestaurantInfo.getNew_user_default_string());
        }
        int iEncodedSizeWithTag3 = RatingDisposition.ADAPTER.asRepeated().encodedSizeWithTag(35, staticRestaurantInfo.getRating_disposition_list()) + iEncodedSizeWithTag2;
        if (staticRestaurantInfo.getUser_last_rating_details() != null) {
            iEncodedSizeWithTag3 += UserLastRatingDetails.ADAPTER.encodedSizeWithTag(36, staticRestaurantInfo.getUser_last_rating_details());
        }
        if (staticRestaurantInfo.getIs_preorderable()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(37, Boolean.valueOf(staticRestaurantInfo.getIs_preorderable()));
        }
        if (staticRestaurantInfo.getPre_order_slot() != null) {
            iEncodedSizeWithTag3 += PreOrderSlot.ADAPTER.encodedSizeWithTag(38, staticRestaurantInfo.getPre_order_slot());
        }
        if (staticRestaurantInfo.getIs_festive_preorder()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(39, Boolean.valueOf(staticRestaurantInfo.getIs_festive_preorder()));
        }
        if (staticRestaurantInfo.getIs_cafe()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(40, Boolean.valueOf(staticRestaurantInfo.getIs_cafe()));
        }
        if (staticRestaurantInfo.getTakeaway_info() != null) {
            iEncodedSizeWithTag3 += RestaurantTakeawayInfo.ADAPTER.encodedSizeWithTag(41, staticRestaurantInfo.getTakeaway_info());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getUnorderable_message(), "")) {
            iEncodedSizeWithTag3 += protoAdapter.encodedSizeWithTag(42, staticRestaurantInfo.getUnorderable_message());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getFull_address(), "")) {
            iEncodedSizeWithTag3 += protoAdapter.encodedSizeWithTag(43, staticRestaurantInfo.getFull_address());
        }
        if (staticRestaurantInfo.getIs_open()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(44, Boolean.valueOf(staticRestaurantInfo.getIs_open()));
        }
        int iEncodedSizeWithTag4 = RestaurantLabel.ADAPTER.asRepeated().encodedSizeWithTag(45, staticRestaurantInfo.getLabels()) + iEncodedSizeWithTag3;
        if (!Intrinsics.e(staticRestaurantInfo.getLogo(), "")) {
            iEncodedSizeWithTag4 += protoAdapter.encodedSizeWithTag(46, staticRestaurantInfo.getLogo());
        }
        if (staticRestaurantInfo.getTotal_ratings() != 0) {
            iEncodedSizeWithTag4 += ProtoAdapter.INT32.encodedSizeWithTag(47, Integer.valueOf(staticRestaurantInfo.getTotal_ratings()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getType(), "")) {
            iEncodedSizeWithTag4 += protoAdapter.encodedSizeWithTag(48, staticRestaurantInfo.getType());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getSimilar_restaurant_available(), "")) {
            iEncodedSizeWithTag4 += protoAdapter.encodedSizeWithTag(49, staticRestaurantInfo.getSimilar_restaurant_available());
        }
        if (staticRestaurantInfo.getIs_slot_invalid()) {
            iEncodedSizeWithTag4 += ProtoAdapter.BOOL.encodedSizeWithTag(50, Boolean.valueOf(staticRestaurantInfo.getIs_slot_invalid()));
        }
        if (staticRestaurantInfo.getHeader_banner() != null) {
            iEncodedSizeWithTag4 += HeaderBanner.ADAPTER.encodedSizeWithTag(51, staticRestaurantInfo.getHeader_banner());
        }
        int iEncodedSizeWithTag5 = GeneralPurposeOuterInfo.ADAPTER.asRepeated().encodedSizeWithTag(54, staticRestaurantInfo.getGeneral_purpose_info_list_v2()) + TradeCampaignHeader.ADAPTER.asRepeated().encodedSizeWithTag(53, staticRestaurantInfo.getTrade_campaign_headers_v2()) + ExpectationNotifier.ADAPTER.asRepeated().encodedSizeWithTag(52, staticRestaurantInfo.getExpectation_notifiers()) + iEncodedSizeWithTag4;
        if (!Intrinsics.e(staticRestaurantInfo.getAlt_text(), "")) {
            iEncodedSizeWithTag5 += protoAdapter.encodedSizeWithTag(55, staticRestaurantInfo.getAlt_text());
        }
        if (staticRestaurantInfo.getAccessibility() != null) {
            iEncodedSizeWithTag5 += StaticRestaurantInfo.Accessibility.ADAPTER.encodedSizeWithTag(56, staticRestaurantInfo.getAccessibility());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getRating_slab(), RatingSlab.RATING_SLAB_INVALID.INSTANCE)) {
            iEncodedSizeWithTag5 += RatingSlab.ADAPTER.encodedSizeWithTag(57, staticRestaurantInfo.getRating_slab());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getAvailability_serviceability_message(), "")) {
            iEncodedSizeWithTag5 += protoAdapter.encodedSizeWithTag(58, staticRestaurantInfo.getAvailability_serviceability_message());
        }
        int iEncodedSizeWithTag6 = RestAttributes.ADAPTER.asRepeated().encodedSizeWithTag(59, staticRestaurantInfo.getAttributes()) + iEncodedSizeWithTag5;
        if (staticRestaurantInfo.getHas_healthy_items()) {
            iEncodedSizeWithTag6 += ProtoAdapter.BOOL.encodedSizeWithTag(60, Boolean.valueOf(staticRestaurantInfo.getHas_healthy_items()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getRestaurant_category(), RestaurantCategory.RESTAURANT_CATEGORY_INVALID.INSTANCE)) {
            iEncodedSizeWithTag6 += RestaurantCategory.ADAPTER.encodedSizeWithTag(61, staticRestaurantInfo.getRestaurant_category());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getBackground_image(), "")) {
            iEncodedSizeWithTag6 += protoAdapter.encodedSizeWithTag(62, staticRestaurantInfo.getBackground_image());
        }
        if (staticRestaurantInfo.getHas_bestseller_items()) {
            iEncodedSizeWithTag6 += ProtoAdapter.BOOL.encodedSizeWithTag(63, Boolean.valueOf(staticRestaurantInfo.getHas_bestseller_items()));
        }
        if (staticRestaurantInfo.getHas_guiltfree_items()) {
            iEncodedSizeWithTag6 += ProtoAdapter.BOOL.encodedSizeWithTag(64, Boolean.valueOf(staticRestaurantInfo.getHas_guiltfree_items()));
        }
        if (staticRestaurantInfo.getIs_guiltfree_brand()) {
            iEncodedSizeWithTag6 += ProtoAdapter.BOOL.encodedSizeWithTag(65, Boolean.valueOf(staticRestaurantInfo.getIs_guiltfree_brand()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getBrand_header_text(), "")) {
            iEncodedSizeWithTag6 += protoAdapter.encodedSizeWithTag(66, staticRestaurantInfo.getBrand_header_text());
        }
        if (staticRestaurantInfo.getNearest_outlet_nudge() != null) {
            iEncodedSizeWithTag6 += NearestOutletNudge.ADAPTER.encodedSizeWithTag(67, staticRestaurantInfo.getNearest_outlet_nudge());
        }
        if (staticRestaurantInfo.getCta() != null) {
            iEncodedSizeWithTag6 += Cta.ADAPTER.encodedSizeWithTag(68, staticRestaurantInfo.getCta());
        }
        if (staticRestaurantInfo.getDisabled_info() != null) {
            iEncodedSizeWithTag6 += DisabledInfo.ADAPTER.encodedSizeWithTag(69, staticRestaurantInfo.getDisabled_info());
        }
        if (staticRestaurantInfo.getRead_reviews_cta() != null) {
            iEncodedSizeWithTag6 += Cta.ADAPTER.encodedSizeWithTag(70, staticRestaurantInfo.getRead_reviews_cta());
        }
        if (staticRestaurantInfo.getDifferentiated_ui() != null) {
            iEncodedSizeWithTag6 += AdsUI.ADAPTER.encodedSizeWithTag(71, staticRestaurantInfo.getDifferentiated_ui());
        }
        if (staticRestaurantInfo.getReviews_summary() != null) {
            iEncodedSizeWithTag6 += ReviewsSummary.ADAPTER.encodedSizeWithTag(72, staticRestaurantInfo.getReviews_summary());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getDisplay_type(), RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag6 += RestaurantDisplayType.ADAPTER.encodedSizeWithTag(73, staticRestaurantInfo.getDisplay_type());
        }
        int iEncodedSizeWithTag7 = MediaDetails.ADAPTER.asRepeated().encodedSizeWithTag(74, staticRestaurantInfo.getMedia_details()) + iEncodedSizeWithTag6;
        if (staticRestaurantInfo.getShow_all_outlet() != null) {
            iEncodedSizeWithTag7 += ShowAllOutlet.ADAPTER.encodedSizeWithTag(75, staticRestaurantInfo.getShow_all_outlet());
        }
        if (staticRestaurantInfo.getIs_newly_onboarded()) {
            iEncodedSizeWithTag7 += ProtoAdapter.BOOL.encodedSizeWithTag(76, Boolean.valueOf(staticRestaurantInfo.getIs_newly_onboarded()));
        }
        int iEncodedSizeWithTag8 = CreatorContent.ADAPTER.asRepeated().encodedSizeWithTag(77, staticRestaurantInfo.getCreator_contents()) + iEncodedSizeWithTag7;
        if (!Intrinsics.e(staticRestaurantInfo.getArea_postal_code(), "")) {
            iEncodedSizeWithTag8 += protoAdapter.encodedSizeWithTag(78, staticRestaurantInfo.getArea_postal_code());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getLat_long(), "")) {
            iEncodedSizeWithTag8 += protoAdapter.encodedSizeWithTag(79, staticRestaurantInfo.getLat_long());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getRestaurant_description(), "")) {
            iEncodedSizeWithTag8 += protoAdapter.encodedSizeWithTag(80, staticRestaurantInfo.getRestaurant_description());
        }
        if (staticRestaurantInfo.getHelp_card() != null) {
            iEncodedSizeWithTag8 += HelpCard.ADAPTER.encodedSizeWithTag(81, staticRestaurantInfo.getHelp_card());
        }
        if (staticRestaurantInfo.getConstraints() != null) {
            iEncodedSizeWithTag8 += CategoryOrderValueConstraints.ADAPTER.encodedSizeWithTag(82, staticRestaurantInfo.getConstraints());
        }
        if (staticRestaurantInfo.getEnable_menuv2_bulk_edit_quantity()) {
            iEncodedSizeWithTag8 += ProtoAdapter.BOOL.encodedSizeWithTag(83, Boolean.valueOf(staticRestaurantInfo.getEnable_menuv2_bulk_edit_quantity()));
        }
        if (staticRestaurantInfo.getHas_kidscategory_items()) {
            iEncodedSizeWithTag8 += ProtoAdapter.BOOL.encodedSizeWithTag(84, Boolean.valueOf(staticRestaurantInfo.getHas_kidscategory_items()));
        }
        if (staticRestaurantInfo.getExternal_ratings() != null) {
            iEncodedSizeWithTag8 += ExternalRatings.ADAPTER.encodedSizeWithTag(85, staticRestaurantInfo.getExternal_ratings());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getRatings_display_preference(), RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag8 += RatingsDisplayPreference.ADAPTER.encodedSizeWithTag(86, staticRestaurantInfo.getRatings_display_preference());
        }
        if (staticRestaurantInfo.getBackground_image_overlay_info() != null) {
            iEncodedSizeWithTag8 += BackgroundImageOverlayInfo.ADAPTER.encodedSizeWithTag(87, staticRestaurantInfo.getBackground_image_overlay_info());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getMenu_page_display_type(), MenuPageDisplayType.MENU_PAGE_DISPLAY_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag8 += MenuPageDisplayType.ADAPTER.encodedSizeWithTag(88, staticRestaurantInfo.getMenu_page_display_type());
        }
        if (staticRestaurantInfo.getFeatured_section_info() != null) {
            iEncodedSizeWithTag8 += FeaturedSectionInfo.ADAPTER.encodedSizeWithTag(89, staticRestaurantInfo.getFeatured_section_info());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getCampaign_id(), "")) {
            iEncodedSizeWithTag8 += protoAdapter.encodedSizeWithTag(90, staticRestaurantInfo.getCampaign_id());
        }
        if (staticRestaurantInfo.getDisable_search()) {
            iEncodedSizeWithTag8 += ProtoAdapter.BOOL.encodedSizeWithTag(91, Boolean.valueOf(staticRestaurantInfo.getDisable_search()));
        }
        return staticRestaurantInfo.getHas_bolt_items() ? ProtoAdapter.BOOL.encodedSizeWithTag(92, Boolean.valueOf(staticRestaurantInfo.getHas_bolt_items())) + iEncodedSizeWithTag8 : iEncodedSizeWithTag8;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StaticRestaurantInfo staticRestaurantInfo = (StaticRestaurantInfo) obj;
        RestaurantSlugs slugs = staticRestaurantInfo.getSlugs();
        RestaurantSlugs restaurantSlugsRedact = slugs != null ? RestaurantSlugs.ADAPTER.redact(slugs) : null;
        ToolTip tool_tip = staticRestaurantInfo.getTool_tip();
        ToolTip toolTipRedact = tool_tip != null ? ToolTip.ADAPTER.redact(tool_tip) : null;
        List listM256redactElements = Internal.m256redactElements(staticRestaurantInfo.getRibbon(), Ribbon.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(staticRestaurantInfo.getRating_disposition_list(), RatingDisposition.ADAPTER);
        UserLastRatingDetails user_last_rating_details = staticRestaurantInfo.getUser_last_rating_details();
        UserLastRatingDetails userLastRatingDetailsRedact = user_last_rating_details != null ? UserLastRatingDetails.ADAPTER.redact(user_last_rating_details) : null;
        PreOrderSlot pre_order_slot = staticRestaurantInfo.getPre_order_slot();
        PreOrderSlot preOrderSlotRedact = pre_order_slot != null ? PreOrderSlot.ADAPTER.redact(pre_order_slot) : null;
        RestaurantTakeawayInfo takeaway_info = staticRestaurantInfo.getTakeaway_info();
        RestaurantTakeawayInfo restaurantTakeawayInfoRedact = takeaway_info != null ? RestaurantTakeawayInfo.ADAPTER.redact(takeaway_info) : null;
        List listM256redactElements3 = Internal.m256redactElements(staticRestaurantInfo.getLabels(), RestaurantLabel.ADAPTER);
        HeaderBanner header_banner = staticRestaurantInfo.getHeader_banner();
        HeaderBanner headerBannerRedact = header_banner != null ? HeaderBanner.ADAPTER.redact(header_banner) : null;
        List listM256redactElements4 = Internal.m256redactElements(staticRestaurantInfo.getExpectation_notifiers(), ExpectationNotifier.ADAPTER);
        List listM256redactElements5 = Internal.m256redactElements(staticRestaurantInfo.getTrade_campaign_headers_v2(), TradeCampaignHeader.ADAPTER);
        List listM256redactElements6 = Internal.m256redactElements(staticRestaurantInfo.getGeneral_purpose_info_list_v2(), GeneralPurposeOuterInfo.ADAPTER);
        StaticRestaurantInfo.Accessibility accessibility = staticRestaurantInfo.getAccessibility();
        StaticRestaurantInfo.Accessibility accessibilityRedact = accessibility != null ? StaticRestaurantInfo.Accessibility.ADAPTER.redact(accessibility) : null;
        List listM256redactElements7 = Internal.m256redactElements(staticRestaurantInfo.getAttributes(), RestAttributes.ADAPTER);
        NearestOutletNudge nearest_outlet_nudge = staticRestaurantInfo.getNearest_outlet_nudge();
        RestaurantSlugs restaurantSlugs = restaurantSlugsRedact;
        NearestOutletNudge nearestOutletNudgeRedact = nearest_outlet_nudge != null ? NearestOutletNudge.ADAPTER.redact(nearest_outlet_nudge) : null;
        Cta cta = staticRestaurantInfo.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        DisabledInfo disabled_info = staticRestaurantInfo.getDisabled_info();
        DisabledInfo disabledInfoRedact = disabled_info != null ? DisabledInfo.ADAPTER.redact(disabled_info) : null;
        Cta read_reviews_cta = staticRestaurantInfo.getRead_reviews_cta();
        Cta ctaRedact2 = read_reviews_cta != null ? Cta.ADAPTER.redact(read_reviews_cta) : null;
        AdsUI differentiated_ui = staticRestaurantInfo.getDifferentiated_ui();
        AdsUI adsUIRedact = differentiated_ui != null ? AdsUI.ADAPTER.redact(differentiated_ui) : null;
        ReviewsSummary reviews_summary = staticRestaurantInfo.getReviews_summary();
        ReviewsSummary reviewsSummaryRedact = reviews_summary != null ? ReviewsSummary.ADAPTER.redact(reviews_summary) : null;
        List listM256redactElements8 = Internal.m256redactElements(staticRestaurantInfo.getMedia_details(), MediaDetails.ADAPTER);
        ShowAllOutlet show_all_outlet = staticRestaurantInfo.getShow_all_outlet();
        ShowAllOutlet showAllOutletRedact = show_all_outlet != null ? ShowAllOutlet.ADAPTER.redact(show_all_outlet) : null;
        List listM256redactElements9 = Internal.m256redactElements(staticRestaurantInfo.getCreator_contents(), CreatorContent.ADAPTER);
        HelpCard help_card = staticRestaurantInfo.getHelp_card();
        HelpCard helpCardRedact = help_card != null ? HelpCard.ADAPTER.redact(help_card) : null;
        CategoryOrderValueConstraints constraints = staticRestaurantInfo.getConstraints();
        CategoryOrderValueConstraints categoryOrderValueConstraintsRedact = constraints != null ? CategoryOrderValueConstraints.ADAPTER.redact(constraints) : null;
        ExternalRatings external_ratings = staticRestaurantInfo.getExternal_ratings();
        ExternalRatings externalRatingsRedact = external_ratings != null ? ExternalRatings.ADAPTER.redact(external_ratings) : null;
        BackgroundImageOverlayInfo background_image_overlay_info = staticRestaurantInfo.getBackground_image_overlay_info();
        BackgroundImageOverlayInfo backgroundImageOverlayInfoRedact = background_image_overlay_info != null ? BackgroundImageOverlayInfo.ADAPTER.redact(background_image_overlay_info) : null;
        FeaturedSectionInfo featured_section_info = staticRestaurantInfo.getFeatured_section_info();
        return StaticRestaurantInfo.a(staticRestaurantInfo, restaurantSlugs, toolTipRedact, listM256redactElements, listM256redactElements2, userLastRatingDetailsRedact, preOrderSlotRedact, restaurantTakeawayInfoRedact, listM256redactElements3, headerBannerRedact, listM256redactElements4, listM256redactElements5, listM256redactElements6, accessibilityRedact, listM256redactElements7, nearestOutletNudgeRedact, ctaRedact, disabledInfoRedact, ctaRedact2, adsUIRedact, reviewsSummaryRedact, listM256redactElements8, showAllOutletRedact, listM256redactElements9, helpCardRedact, categoryOrderValueConstraintsRedact, externalRatingsRedact, backgroundImageOverlayInfoRedact, featured_section_info != null ? FeaturedSectionInfo.ADAPTER.redact(featured_section_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StaticRestaurantInfo staticRestaurantInfo = (StaticRestaurantInfo) obj;
        if (!Intrinsics.e(staticRestaurantInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, staticRestaurantInfo.getId());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, staticRestaurantInfo.getName());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getCity(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, staticRestaurantInfo.getCity());
        }
        if (staticRestaurantInfo.getSlugs() != null) {
            RestaurantSlugs.ADAPTER.encodeWithTag(protoWriter, 4, staticRestaurantInfo.getSlugs());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getUnique_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, staticRestaurantInfo.getUnique_id());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getCloudinary_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, staticRestaurantInfo.getCloudinary_image_id());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getAddress(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, staticRestaurantInfo.getAddress());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getLocality(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, staticRestaurantInfo.getLocality());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getArea_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, staticRestaurantInfo.getArea_name());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getCost_for_two(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, staticRestaurantInfo.getCost_for_two());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getCost_for_two_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, staticRestaurantInfo.getCost_for_two_message());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 12, staticRestaurantInfo.getCuisines());
        if (!Double.valueOf(staticRestaurantInfo.getAvg_rating()).equals(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE))) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 13, Double.valueOf(staticRestaurantInfo.getAvg_rating()));
        }
        if (staticRestaurantInfo.getVeg()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 14, Boolean.valueOf(staticRestaurantInfo.getVeg()));
        }
        if (staticRestaurantInfo.getFavourite()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 15, Boolean.valueOf(staticRestaurantInfo.getFavourite()));
        }
        if (staticRestaurantInfo.getParent_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 17, Long.valueOf(staticRestaurantInfo.getParent_id()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getAvg_rating_string(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 18, staticRestaurantInfo.getAvg_rating_string());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getTotal_ratings_string(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 19, staticRestaurantInfo.getTotal_ratings_string());
        }
        if (staticRestaurantInfo.getPromoted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 20, Boolean.valueOf(staticRestaurantInfo.getPromoted()));
        }
        if (staticRestaurantInfo.getSelect()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 26, Boolean.valueOf(staticRestaurantInfo.getSelect()));
        }
        if (staticRestaurantInfo.getSld()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 27, Boolean.valueOf(staticRestaurantInfo.getSld()));
        }
        if (staticRestaurantInfo.getTool_tip() != null) {
            ToolTip.ADAPTER.encodeWithTag(protoWriter, 28, staticRestaurantInfo.getTool_tip());
        }
        Ribbon.ADAPTER.asRepeated().encodeWithTag(protoWriter, 29, staticRestaurantInfo.getRibbon());
        if (!Intrinsics.e(staticRestaurantInfo.getSlug_string(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 30, staticRestaurantInfo.getSlug_string());
        }
        if (staticRestaurantInfo.getMulti_outlet()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 31, Boolean.valueOf(staticRestaurantInfo.getMulti_outlet()));
        }
        if (staticRestaurantInfo.getThird_party_address()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 32, Boolean.valueOf(staticRestaurantInfo.getThird_party_address()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getThird_party_vendor(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 33, staticRestaurantInfo.getThird_party_vendor());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getNew_user_default_string(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 34, staticRestaurantInfo.getNew_user_default_string());
        }
        RatingDisposition.ADAPTER.asRepeated().encodeWithTag(protoWriter, 35, staticRestaurantInfo.getRating_disposition_list());
        if (staticRestaurantInfo.getUser_last_rating_details() != null) {
            UserLastRatingDetails.ADAPTER.encodeWithTag(protoWriter, 36, staticRestaurantInfo.getUser_last_rating_details());
        }
        if (staticRestaurantInfo.getIs_preorderable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 37, Boolean.valueOf(staticRestaurantInfo.getIs_preorderable()));
        }
        if (staticRestaurantInfo.getPre_order_slot() != null) {
            PreOrderSlot.ADAPTER.encodeWithTag(protoWriter, 38, staticRestaurantInfo.getPre_order_slot());
        }
        if (staticRestaurantInfo.getIs_festive_preorder()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 39, Boolean.valueOf(staticRestaurantInfo.getIs_festive_preorder()));
        }
        if (staticRestaurantInfo.getIs_cafe()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 40, Boolean.valueOf(staticRestaurantInfo.getIs_cafe()));
        }
        if (staticRestaurantInfo.getTakeaway_info() != null) {
            RestaurantTakeawayInfo.ADAPTER.encodeWithTag(protoWriter, 41, staticRestaurantInfo.getTakeaway_info());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getUnorderable_message(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 42, staticRestaurantInfo.getUnorderable_message());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getFull_address(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 43, staticRestaurantInfo.getFull_address());
        }
        if (staticRestaurantInfo.getIs_open()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 44, Boolean.valueOf(staticRestaurantInfo.getIs_open()));
        }
        RestaurantLabel.ADAPTER.asRepeated().encodeWithTag(protoWriter, 45, staticRestaurantInfo.getLabels());
        if (!Intrinsics.e(staticRestaurantInfo.getLogo(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 46, staticRestaurantInfo.getLogo());
        }
        if (staticRestaurantInfo.getTotal_ratings() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 47, Integer.valueOf(staticRestaurantInfo.getTotal_ratings()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getType(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 48, staticRestaurantInfo.getType());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getSimilar_restaurant_available(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 49, staticRestaurantInfo.getSimilar_restaurant_available());
        }
        if (staticRestaurantInfo.getIs_slot_invalid()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 50, Boolean.valueOf(staticRestaurantInfo.getIs_slot_invalid()));
        }
        if (staticRestaurantInfo.getHeader_banner() != null) {
            HeaderBanner.ADAPTER.encodeWithTag(protoWriter, 51, staticRestaurantInfo.getHeader_banner());
        }
        ExpectationNotifier.ADAPTER.asRepeated().encodeWithTag(protoWriter, 52, staticRestaurantInfo.getExpectation_notifiers());
        TradeCampaignHeader.ADAPTER.asRepeated().encodeWithTag(protoWriter, 53, staticRestaurantInfo.getTrade_campaign_headers_v2());
        GeneralPurposeOuterInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 54, staticRestaurantInfo.getGeneral_purpose_info_list_v2());
        if (!Intrinsics.e(staticRestaurantInfo.getAlt_text(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 55, staticRestaurantInfo.getAlt_text());
        }
        if (staticRestaurantInfo.getAccessibility() != null) {
            StaticRestaurantInfo.Accessibility.ADAPTER.encodeWithTag(protoWriter, 56, staticRestaurantInfo.getAccessibility());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getRating_slab(), RatingSlab.RATING_SLAB_INVALID.INSTANCE)) {
            RatingSlab.ADAPTER.encodeWithTag(protoWriter, 57, staticRestaurantInfo.getRating_slab());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getAvailability_serviceability_message(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 58, staticRestaurantInfo.getAvailability_serviceability_message());
        }
        RestAttributes.ADAPTER.asRepeated().encodeWithTag(protoWriter, 59, staticRestaurantInfo.getAttributes());
        if (staticRestaurantInfo.getHas_healthy_items()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 60, Boolean.valueOf(staticRestaurantInfo.getHas_healthy_items()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getRestaurant_category(), RestaurantCategory.RESTAURANT_CATEGORY_INVALID.INSTANCE)) {
            RestaurantCategory.ADAPTER.encodeWithTag(protoWriter, 61, staticRestaurantInfo.getRestaurant_category());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getBackground_image(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 62, staticRestaurantInfo.getBackground_image());
        }
        if (staticRestaurantInfo.getHas_bestseller_items()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 63, Boolean.valueOf(staticRestaurantInfo.getHas_bestseller_items()));
        }
        if (staticRestaurantInfo.getHas_guiltfree_items()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 64, Boolean.valueOf(staticRestaurantInfo.getHas_guiltfree_items()));
        }
        if (staticRestaurantInfo.getIs_guiltfree_brand()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 65, Boolean.valueOf(staticRestaurantInfo.getIs_guiltfree_brand()));
        }
        if (!Intrinsics.e(staticRestaurantInfo.getBrand_header_text(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 66, staticRestaurantInfo.getBrand_header_text());
        }
        if (staticRestaurantInfo.getNearest_outlet_nudge() != null) {
            NearestOutletNudge.ADAPTER.encodeWithTag(protoWriter, 67, staticRestaurantInfo.getNearest_outlet_nudge());
        }
        if (staticRestaurantInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 68, staticRestaurantInfo.getCta());
        }
        if (staticRestaurantInfo.getDisabled_info() != null) {
            DisabledInfo.ADAPTER.encodeWithTag(protoWriter, 69, staticRestaurantInfo.getDisabled_info());
        }
        if (staticRestaurantInfo.getRead_reviews_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 70, staticRestaurantInfo.getRead_reviews_cta());
        }
        if (staticRestaurantInfo.getDifferentiated_ui() != null) {
            AdsUI.ADAPTER.encodeWithTag(protoWriter, 71, staticRestaurantInfo.getDifferentiated_ui());
        }
        if (staticRestaurantInfo.getReviews_summary() != null) {
            ReviewsSummary.ADAPTER.encodeWithTag(protoWriter, 72, staticRestaurantInfo.getReviews_summary());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getDisplay_type(), RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE)) {
            RestaurantDisplayType.ADAPTER.encodeWithTag(protoWriter, 73, staticRestaurantInfo.getDisplay_type());
        }
        MediaDetails.ADAPTER.asRepeated().encodeWithTag(protoWriter, 74, staticRestaurantInfo.getMedia_details());
        if (staticRestaurantInfo.getShow_all_outlet() != null) {
            ShowAllOutlet.ADAPTER.encodeWithTag(protoWriter, 75, staticRestaurantInfo.getShow_all_outlet());
        }
        if (staticRestaurantInfo.getIs_newly_onboarded()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 76, Boolean.valueOf(staticRestaurantInfo.getIs_newly_onboarded()));
        }
        CreatorContent.ADAPTER.asRepeated().encodeWithTag(protoWriter, 77, staticRestaurantInfo.getCreator_contents());
        if (!Intrinsics.e(staticRestaurantInfo.getArea_postal_code(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 78, staticRestaurantInfo.getArea_postal_code());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getLat_long(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 79, staticRestaurantInfo.getLat_long());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getRestaurant_description(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 80, staticRestaurantInfo.getRestaurant_description());
        }
        if (staticRestaurantInfo.getHelp_card() != null) {
            HelpCard.ADAPTER.encodeWithTag(protoWriter, 81, staticRestaurantInfo.getHelp_card());
        }
        if (staticRestaurantInfo.getConstraints() != null) {
            CategoryOrderValueConstraints.ADAPTER.encodeWithTag(protoWriter, 82, staticRestaurantInfo.getConstraints());
        }
        if (staticRestaurantInfo.getEnable_menuv2_bulk_edit_quantity()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 83, Boolean.valueOf(staticRestaurantInfo.getEnable_menuv2_bulk_edit_quantity()));
        }
        if (staticRestaurantInfo.getHas_kidscategory_items()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 84, Boolean.valueOf(staticRestaurantInfo.getHas_kidscategory_items()));
        }
        if (staticRestaurantInfo.getExternal_ratings() != null) {
            ExternalRatings.ADAPTER.encodeWithTag(protoWriter, 85, staticRestaurantInfo.getExternal_ratings());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getRatings_display_preference(), RatingsDisplayPreference.RATINGS_DISPLAY_PREFERENCE_INVALID.INSTANCE)) {
            RatingsDisplayPreference.ADAPTER.encodeWithTag(protoWriter, 86, staticRestaurantInfo.getRatings_display_preference());
        }
        if (staticRestaurantInfo.getBackground_image_overlay_info() != null) {
            BackgroundImageOverlayInfo.ADAPTER.encodeWithTag(protoWriter, 87, staticRestaurantInfo.getBackground_image_overlay_info());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getMenu_page_display_type(), MenuPageDisplayType.MENU_PAGE_DISPLAY_TYPE_INVALID.INSTANCE)) {
            MenuPageDisplayType.ADAPTER.encodeWithTag(protoWriter, 88, staticRestaurantInfo.getMenu_page_display_type());
        }
        if (staticRestaurantInfo.getFeatured_section_info() != null) {
            FeaturedSectionInfo.ADAPTER.encodeWithTag(protoWriter, 89, staticRestaurantInfo.getFeatured_section_info());
        }
        if (!Intrinsics.e(staticRestaurantInfo.getCampaign_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 90, staticRestaurantInfo.getCampaign_id());
        }
        if (staticRestaurantInfo.getDisable_search()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 91, Boolean.valueOf(staticRestaurantInfo.getDisable_search()));
        }
        if (staticRestaurantInfo.getHas_bolt_items()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 92, Boolean.valueOf(staticRestaurantInfo.getHas_bolt_items()));
        }
        protoWriter.writeBytes(staticRestaurantInfo.unknownFields());
    }
}
