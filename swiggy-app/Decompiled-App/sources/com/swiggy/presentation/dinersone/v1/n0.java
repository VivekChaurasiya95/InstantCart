package com.swiggy.presentation.dinersone.v1;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import com.swiggy.dinersone.deals.v1.DineoutAggregatedOfferInfo;
import com.swiggy.dinersone.deals.v1.DineoutOfferPresentationInfoV2;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.MediaStyle;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.Ribbon;
import com.swiggy.gandalf.widgets.v2.TextContainer;
import com.swiggy.gandalf.widgets.v2.VegClassifier;
import com.swiggy.gandalf.widgets.v2.cp;
import com.swiggy.presentation.food.v2.CreatorContent;
import com.swiggy.presentation.food.v2.RestaurantBadges;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27064a;

    public n0(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.dinersone.v1.DinersoneRestaurantInfo", syntax, (Object) null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        this.f27064a = LazyKt.lazy(new cp(12));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        LinkedHashMap linkedHashMap;
        long j2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID restaurant_display_type_invalid = RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE;
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        VegClassifier.VEG_CLASSIFIER_INVALID veg_classifier_invalid = VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        ArrayList arrayList10 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        RestaurantDisplayType restaurantDisplayTypeDecode = restaurant_display_type_invalid;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        Rating ratingDecode = null;
        OfferInfo offerInfoDecode = null;
        Serviceability serviceabilityDecode = null;
        LocationInfo locationInfoDecode = null;
        OfferInfoV2 offerInfoV2Decode = null;
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2Decode = null;
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2Decode2 = null;
        TicketListingInfo ticketListingInfoDecode = null;
        MediaStyle mediaStyleDecode = null;
        RestaurantBadges restaurantBadgesDecode = null;
        OfferInfoV3 offerInfoV3Decode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        DigitalMenu digitalMenuDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        boolean zBooleanValue5 = false;
        boolean zBooleanValue6 = false;
        long jLongValue = 0;
        VegClassifier vegClassifierDecode = veg_classifier_invalid;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DinersoneRestaurantInfo(strDecode7, strDecode8, ratingDecode, strDecode9, arrayList, strDecode10, offerInfoDecode, serviceabilityDecode, arrayList2, arrayList3, locationInfoDecode, arrayList4, arrayList5, offerInfoV2Decode, dineoutOfferPresentationInfoV2Decode, dineoutOfferPresentationInfoV2Decode2, strDecode, zBooleanValue, zBooleanValue2, zBooleanValue3, strDecode2, arrayList6, zBooleanValue4, arrayList7, ticketListingInfoDecode, restaurantDisplayTypeDecode, strDecode3, mediaStyleDecode, arrayList8, restaurantBadgesDecode, arrayList9, offerInfoV3Decode, vegClassifierDecode, accessibilityDecode, zBooleanValue5, linkedHashMap2, strDecode4, digitalMenuDecode, strDecode5, strDecode6, jLongValue, zBooleanValue6, arrayList10, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 2:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 3:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    ratingDecode = Rating.ADAPTER.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 4:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 5:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 6:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 7:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    offerInfoDecode = OfferInfo.ADAPTER.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 8:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    serviceabilityDecode = Serviceability.ADAPTER.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 9:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    arrayList2.add(Media.ADAPTER.decode(protoReader));
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 10:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    arrayList3.add(ProtoAdapter.STRING.decode(protoReader));
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 11:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    locationInfoDecode = LocationInfo.ADAPTER.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 12:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    arrayList4.add(SlotDetail.ADAPTER.decode(protoReader));
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 13:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    arrayList5.add(DineoutAggregatedOfferInfo.ADAPTER.decode(protoReader));
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 14:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    offerInfoV2Decode = OfferInfoV2.ADAPTER.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 15:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    dineoutOfferPresentationInfoV2Decode = DineoutOfferPresentationInfoV2.ADAPTER.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 16:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    dineoutOfferPresentationInfoV2Decode2 = DineoutOfferPresentationInfoV2.ADAPTER.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 17:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 18:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 20:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 21:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 22:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    arrayList6.add(CreatorContent.ADAPTER.decode(protoReader));
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 23:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 24:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    arrayList7.add(ProtoAdapter.STRING.decode(protoReader));
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 25:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    ticketListingInfoDecode = TicketListingInfo.ADAPTER.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 26:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    try {
                        restaurantDisplayTypeDecode = RestaurantDisplayType.ADAPTER.decode(protoReader);
                        continue;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 28:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    mediaStyleDecode = MediaStyle.ADAPTER.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 29:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    arrayList8.add(Ribbon.ADAPTER.decode(protoReader));
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 30:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    restaurantBadgesDecode = RestaurantBadges.ADAPTER.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 31:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    arrayList9.add(RestaurantHighlightsV2.ADAPTER.decode(protoReader));
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 32:
                    linkedHashMap = linkedHashMap2;
                    j2 = jBeginMessage;
                    offerInfoV3Decode = OfferInfoV3.ADAPTER.decode(protoReader);
                    continue;
                    linkedHashMap2 = linkedHashMap;
                    jBeginMessage = j2;
                    break;
                case 33:
                    try {
                        vegClassifierDecode = VegClassifier.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        linkedHashMap = linkedHashMap2;
                        j2 = jBeginMessage;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                    break;
                case 34:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    zBooleanValue5 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 36:
                    linkedHashMap2.putAll((Map) ((ProtoAdapter) this.f27064a.getF87262a()).decode(protoReader));
                    break;
                case 37:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 38:
                    digitalMenuDecode = DigitalMenu.ADAPTER.decode(protoReader);
                    break;
                case 39:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 40:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 42:
                    zBooleanValue6 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 43:
                    arrayList10.add(Ribbon.ADAPTER.decode(protoReader));
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            linkedHashMap = linkedHashMap2;
            j2 = jBeginMessage;
            linkedHashMap2 = linkedHashMap;
            jBeginMessage = j2;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DinersoneRestaurantInfo dinersoneRestaurantInfo = (DinersoneRestaurantInfo) obj;
        reverseProtoWriter.writeBytes(dinersoneRestaurantInfo.unknownFields());
        ProtoAdapter<Ribbon> protoAdapter = Ribbon.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 43, dinersoneRestaurantInfo.getRibbon_v2());
        if (dinersoneRestaurantInfo.getIs_scan_to_pay_accepted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 42, Boolean.valueOf(dinersoneRestaurantInfo.getIs_scan_to_pay_accepted()));
        }
        if (dinersoneRestaurantInfo.getParent_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 41, Long.valueOf(dinersoneRestaurantInfo.getParent_id()));
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getMarker_comms(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 40, dinersoneRestaurantInfo.getMarker_comms());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getSocial_comms(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 39, dinersoneRestaurantInfo.getSocial_comms());
        }
        if (dinersoneRestaurantInfo.getDigital_menu() != null) {
            DigitalMenu.ADAPTER.encodeWithTag(reverseProtoWriter, 38, dinersoneRestaurantInfo.getDigital_menu());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 37, dinersoneRestaurantInfo.getDescription());
        }
        ((ProtoAdapter) this.f27064a.getF87262a()).encodeWithTag(reverseProtoWriter, 36, dinersoneRestaurantInfo.getText_container_map());
        if (dinersoneRestaurantInfo.getIs_non_participating_restaurant()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 35, Boolean.valueOf(dinersoneRestaurantInfo.getIs_non_participating_restaurant()));
        }
        if (dinersoneRestaurantInfo.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 34, dinersoneRestaurantInfo.getAccessibility());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            VegClassifier.ADAPTER.encodeWithTag(reverseProtoWriter, 33, dinersoneRestaurantInfo.getVeg_classifier());
        }
        if (dinersoneRestaurantInfo.getOffer_info_v3() != null) {
            OfferInfoV3.ADAPTER.encodeWithTag(reverseProtoWriter, 32, dinersoneRestaurantInfo.getOffer_info_v3());
        }
        RestaurantHighlightsV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 31, dinersoneRestaurantInfo.getVendor_highlights());
        if (dinersoneRestaurantInfo.getBadges() != null) {
            RestaurantBadges.ADAPTER.encodeWithTag(reverseProtoWriter, 30, dinersoneRestaurantInfo.getBadges());
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 29, dinersoneRestaurantInfo.getRibbon());
        if (dinersoneRestaurantInfo.getMedia_style() != null) {
            MediaStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 28, dinersoneRestaurantInfo.getMedia_style());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getDisplay_area_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 27, dinersoneRestaurantInfo.getDisplay_area_name());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getDisplay_type(), RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE)) {
            RestaurantDisplayType.ADAPTER.encodeWithTag(reverseProtoWriter, 26, dinersoneRestaurantInfo.getDisplay_type());
        }
        if (dinersoneRestaurantInfo.getTicket_listing_info() != null) {
            TicketListingInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 25, dinersoneRestaurantInfo.getTicket_listing_info());
        }
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 24, dinersoneRestaurantInfo.getRestaurant_tags());
        if (dinersoneRestaurantInfo.getIs_favourite()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 23, Boolean.valueOf(dinersoneRestaurantInfo.getIs_favourite()));
        }
        CreatorContent.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 22, dinersoneRestaurantInfo.getCreator_contents());
        if (!Intrinsics.e(dinersoneRestaurantInfo.getAd_tracking_id(), "")) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 21, dinersoneRestaurantInfo.getAd_tracking_id());
        }
        if (dinersoneRestaurantInfo.getPromoted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 20, Boolean.valueOf(dinersoneRestaurantInfo.getPromoted()));
        }
        if (dinersoneRestaurantInfo.getIs_payment_accepted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 19, Boolean.valueOf(dinersoneRestaurantInfo.getIs_payment_accepted()));
        }
        if (dinersoneRestaurantInfo.getIs_reservation_accepted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 18, Boolean.valueOf(dinersoneRestaurantInfo.getIs_reservation_accepted()));
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getPhone_number(), "")) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 17, dinersoneRestaurantInfo.getPhone_number());
        }
        if (dinersoneRestaurantInfo.getCustomer_offer() != null) {
            DineoutOfferPresentationInfoV2.ADAPTER.encodeWithTag(reverseProtoWriter, 16, dinersoneRestaurantInfo.getCustomer_offer());
        }
        if (dinersoneRestaurantInfo.getVendor_offer() != null) {
            DineoutOfferPresentationInfoV2.ADAPTER.encodeWithTag(reverseProtoWriter, 15, dinersoneRestaurantInfo.getVendor_offer());
        }
        if (dinersoneRestaurantInfo.getOffer_info_v2() != null) {
            OfferInfoV2.ADAPTER.encodeWithTag(reverseProtoWriter, 14, dinersoneRestaurantInfo.getOffer_info_v2());
        }
        DineoutAggregatedOfferInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 13, dinersoneRestaurantInfo.getAggregated_offer_infos());
        SlotDetail.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 12, dinersoneRestaurantInfo.getSlot_detail());
        if (dinersoneRestaurantInfo.getLocation_info() != null) {
            LocationInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 11, dinersoneRestaurantInfo.getLocation_info());
        }
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 10, dinersoneRestaurantInfo.getHighlights());
        Media.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 9, dinersoneRestaurantInfo.getMedia_files());
        if (dinersoneRestaurantInfo.getServiceability() != null) {
            Serviceability.ADAPTER.encodeWithTag(reverseProtoWriter, 8, dinersoneRestaurantInfo.getServiceability());
        }
        if (dinersoneRestaurantInfo.getOffer_info() != null) {
            OfferInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 7, dinersoneRestaurantInfo.getOffer_info());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getLocality(), "")) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 6, dinersoneRestaurantInfo.getLocality());
        }
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 5, dinersoneRestaurantInfo.getCuisines());
        if (!Intrinsics.e(dinersoneRestaurantInfo.getCost_for_two(), "")) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 4, dinersoneRestaurantInfo.getCost_for_two());
        }
        if (dinersoneRestaurantInfo.getRating() != null) {
            Rating.ADAPTER.encodeWithTag(reverseProtoWriter, 3, dinersoneRestaurantInfo.getRating());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getName(), "")) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 2, dinersoneRestaurantInfo.getName());
        }
        if (Intrinsics.e(dinersoneRestaurantInfo.getId(), "")) {
            return;
        }
        protoAdapter2.encodeWithTag(reverseProtoWriter, 1, dinersoneRestaurantInfo.getId());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DinersoneRestaurantInfo dinersoneRestaurantInfo = (DinersoneRestaurantInfo) obj;
        int iE = dinersoneRestaurantInfo.unknownFields().e();
        if (!Intrinsics.e(dinersoneRestaurantInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dinersoneRestaurantInfo.getId());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dinersoneRestaurantInfo.getName());
        }
        if (dinersoneRestaurantInfo.getRating() != null) {
            iE += Rating.ADAPTER.encodedSizeWithTag(3, dinersoneRestaurantInfo.getRating());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getCost_for_two(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, dinersoneRestaurantInfo.getCost_for_two());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(5, dinersoneRestaurantInfo.getCuisines()) + iE;
        if (!Intrinsics.e(dinersoneRestaurantInfo.getLocality(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(6, dinersoneRestaurantInfo.getLocality());
        }
        if (dinersoneRestaurantInfo.getOffer_info() != null) {
            iEncodedSizeWithTag += OfferInfo.ADAPTER.encodedSizeWithTag(7, dinersoneRestaurantInfo.getOffer_info());
        }
        if (dinersoneRestaurantInfo.getServiceability() != null) {
            iEncodedSizeWithTag += Serviceability.ADAPTER.encodedSizeWithTag(8, dinersoneRestaurantInfo.getServiceability());
        }
        int iEncodedSizeWithTag2 = protoAdapter.asRepeated().encodedSizeWithTag(10, dinersoneRestaurantInfo.getHighlights()) + Media.ADAPTER.asRepeated().encodedSizeWithTag(9, dinersoneRestaurantInfo.getMedia_files()) + iEncodedSizeWithTag;
        if (dinersoneRestaurantInfo.getLocation_info() != null) {
            iEncodedSizeWithTag2 += LocationInfo.ADAPTER.encodedSizeWithTag(11, dinersoneRestaurantInfo.getLocation_info());
        }
        int iEncodedSizeWithTag3 = DineoutAggregatedOfferInfo.ADAPTER.asRepeated().encodedSizeWithTag(13, dinersoneRestaurantInfo.getAggregated_offer_infos()) + SlotDetail.ADAPTER.asRepeated().encodedSizeWithTag(12, dinersoneRestaurantInfo.getSlot_detail()) + iEncodedSizeWithTag2;
        if (dinersoneRestaurantInfo.getOffer_info_v2() != null) {
            iEncodedSizeWithTag3 += OfferInfoV2.ADAPTER.encodedSizeWithTag(14, dinersoneRestaurantInfo.getOffer_info_v2());
        }
        if (dinersoneRestaurantInfo.getVendor_offer() != null) {
            iEncodedSizeWithTag3 += DineoutOfferPresentationInfoV2.ADAPTER.encodedSizeWithTag(15, dinersoneRestaurantInfo.getVendor_offer());
        }
        if (dinersoneRestaurantInfo.getCustomer_offer() != null) {
            iEncodedSizeWithTag3 += DineoutOfferPresentationInfoV2.ADAPTER.encodedSizeWithTag(16, dinersoneRestaurantInfo.getCustomer_offer());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getPhone_number(), "")) {
            iEncodedSizeWithTag3 += protoAdapter.encodedSizeWithTag(17, dinersoneRestaurantInfo.getPhone_number());
        }
        if (dinersoneRestaurantInfo.getIs_reservation_accepted()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(18, Boolean.valueOf(dinersoneRestaurantInfo.getIs_reservation_accepted()));
        }
        if (dinersoneRestaurantInfo.getIs_payment_accepted()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(19, Boolean.valueOf(dinersoneRestaurantInfo.getIs_payment_accepted()));
        }
        if (dinersoneRestaurantInfo.getPromoted()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(20, Boolean.valueOf(dinersoneRestaurantInfo.getPromoted()));
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getAd_tracking_id(), "")) {
            iEncodedSizeWithTag3 += protoAdapter.encodedSizeWithTag(21, dinersoneRestaurantInfo.getAd_tracking_id());
        }
        int iEncodedSizeWithTag4 = CreatorContent.ADAPTER.asRepeated().encodedSizeWithTag(22, dinersoneRestaurantInfo.getCreator_contents()) + iEncodedSizeWithTag3;
        if (dinersoneRestaurantInfo.getIs_favourite()) {
            iEncodedSizeWithTag4 += ProtoAdapter.BOOL.encodedSizeWithTag(23, Boolean.valueOf(dinersoneRestaurantInfo.getIs_favourite()));
        }
        int iEncodedSizeWithTag5 = protoAdapter.asRepeated().encodedSizeWithTag(24, dinersoneRestaurantInfo.getRestaurant_tags()) + iEncodedSizeWithTag4;
        if (dinersoneRestaurantInfo.getTicket_listing_info() != null) {
            iEncodedSizeWithTag5 += TicketListingInfo.ADAPTER.encodedSizeWithTag(25, dinersoneRestaurantInfo.getTicket_listing_info());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getDisplay_type(), RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag5 += RestaurantDisplayType.ADAPTER.encodedSizeWithTag(26, dinersoneRestaurantInfo.getDisplay_type());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getDisplay_area_name(), "")) {
            iEncodedSizeWithTag5 += protoAdapter.encodedSizeWithTag(27, dinersoneRestaurantInfo.getDisplay_area_name());
        }
        if (dinersoneRestaurantInfo.getMedia_style() != null) {
            iEncodedSizeWithTag5 += MediaStyle.ADAPTER.encodedSizeWithTag(28, dinersoneRestaurantInfo.getMedia_style());
        }
        ProtoAdapter<Ribbon> protoAdapter2 = Ribbon.ADAPTER;
        int iEncodedSizeWithTag6 = protoAdapter2.asRepeated().encodedSizeWithTag(29, dinersoneRestaurantInfo.getRibbon()) + iEncodedSizeWithTag5;
        if (dinersoneRestaurantInfo.getBadges() != null) {
            iEncodedSizeWithTag6 += RestaurantBadges.ADAPTER.encodedSizeWithTag(30, dinersoneRestaurantInfo.getBadges());
        }
        int iEncodedSizeWithTag7 = RestaurantHighlightsV2.ADAPTER.asRepeated().encodedSizeWithTag(31, dinersoneRestaurantInfo.getVendor_highlights()) + iEncodedSizeWithTag6;
        if (dinersoneRestaurantInfo.getOffer_info_v3() != null) {
            iEncodedSizeWithTag7 += OfferInfoV3.ADAPTER.encodedSizeWithTag(32, dinersoneRestaurantInfo.getOffer_info_v3());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            iEncodedSizeWithTag7 += VegClassifier.ADAPTER.encodedSizeWithTag(33, dinersoneRestaurantInfo.getVeg_classifier());
        }
        if (dinersoneRestaurantInfo.getAccessibility() != null) {
            iEncodedSizeWithTag7 += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(34, dinersoneRestaurantInfo.getAccessibility());
        }
        if (dinersoneRestaurantInfo.getIs_non_participating_restaurant()) {
            iEncodedSizeWithTag7 += ProtoAdapter.BOOL.encodedSizeWithTag(35, Boolean.valueOf(dinersoneRestaurantInfo.getIs_non_participating_restaurant()));
        }
        int iEncodedSizeWithTag8 = ((ProtoAdapter) this.f27064a.getF87262a()).encodedSizeWithTag(36, dinersoneRestaurantInfo.getText_container_map()) + iEncodedSizeWithTag7;
        if (!Intrinsics.e(dinersoneRestaurantInfo.getDescription(), "")) {
            iEncodedSizeWithTag8 += protoAdapter.encodedSizeWithTag(37, dinersoneRestaurantInfo.getDescription());
        }
        if (dinersoneRestaurantInfo.getDigital_menu() != null) {
            iEncodedSizeWithTag8 += DigitalMenu.ADAPTER.encodedSizeWithTag(38, dinersoneRestaurantInfo.getDigital_menu());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getSocial_comms(), "")) {
            iEncodedSizeWithTag8 += protoAdapter.encodedSizeWithTag(39, dinersoneRestaurantInfo.getSocial_comms());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getMarker_comms(), "")) {
            iEncodedSizeWithTag8 += protoAdapter.encodedSizeWithTag(40, dinersoneRestaurantInfo.getMarker_comms());
        }
        if (dinersoneRestaurantInfo.getParent_id() != 0) {
            iEncodedSizeWithTag8 += ProtoAdapter.INT64.encodedSizeWithTag(41, Long.valueOf(dinersoneRestaurantInfo.getParent_id()));
        }
        if (dinersoneRestaurantInfo.getIs_scan_to_pay_accepted()) {
            iEncodedSizeWithTag8 += ProtoAdapter.BOOL.encodedSizeWithTag(42, Boolean.valueOf(dinersoneRestaurantInfo.getIs_scan_to_pay_accepted()));
        }
        return protoAdapter2.asRepeated().encodedSizeWithTag(43, dinersoneRestaurantInfo.getRibbon_v2()) + iEncodedSizeWithTag8;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DinersoneRestaurantInfo dinersoneRestaurantInfo = (DinersoneRestaurantInfo) obj;
        Rating rating = dinersoneRestaurantInfo.getRating();
        Rating ratingRedact = rating != null ? Rating.ADAPTER.redact(rating) : null;
        OfferInfo offer_info = dinersoneRestaurantInfo.getOffer_info();
        OfferInfo offerInfoRedact = offer_info != null ? OfferInfo.ADAPTER.redact(offer_info) : null;
        Serviceability serviceability = dinersoneRestaurantInfo.getServiceability();
        Serviceability serviceabilityRedact = serviceability != null ? Serviceability.ADAPTER.redact(serviceability) : null;
        List listM256redactElements = Internal.m256redactElements(dinersoneRestaurantInfo.getMedia_files(), Media.ADAPTER);
        LocationInfo location_info = dinersoneRestaurantInfo.getLocation_info();
        LocationInfo locationInfoRedact = location_info != null ? LocationInfo.ADAPTER.redact(location_info) : null;
        List listM256redactElements2 = Internal.m256redactElements(dinersoneRestaurantInfo.getSlot_detail(), SlotDetail.ADAPTER);
        List listM256redactElements3 = Internal.m256redactElements(dinersoneRestaurantInfo.getAggregated_offer_infos(), DineoutAggregatedOfferInfo.ADAPTER);
        OfferInfoV2 offer_info_v2 = dinersoneRestaurantInfo.getOffer_info_v2();
        OfferInfoV2 offerInfoV2Redact = offer_info_v2 != null ? OfferInfoV2.ADAPTER.redact(offer_info_v2) : null;
        DineoutOfferPresentationInfoV2 vendor_offer = dinersoneRestaurantInfo.getVendor_offer();
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2Redact = vendor_offer != null ? DineoutOfferPresentationInfoV2.ADAPTER.redact(vendor_offer) : null;
        DineoutOfferPresentationInfoV2 customer_offer = dinersoneRestaurantInfo.getCustomer_offer();
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2Redact2 = customer_offer != null ? DineoutOfferPresentationInfoV2.ADAPTER.redact(customer_offer) : null;
        List listM256redactElements4 = Internal.m256redactElements(dinersoneRestaurantInfo.getCreator_contents(), CreatorContent.ADAPTER);
        TicketListingInfo ticket_listing_info = dinersoneRestaurantInfo.getTicket_listing_info();
        TicketListingInfo ticketListingInfoRedact = ticket_listing_info != null ? TicketListingInfo.ADAPTER.redact(ticket_listing_info) : null;
        MediaStyle media_style = dinersoneRestaurantInfo.getMedia_style();
        MediaStyle mediaStyleRedact = media_style != null ? MediaStyle.ADAPTER.redact(media_style) : null;
        List<Ribbon> ribbon = dinersoneRestaurantInfo.getRibbon();
        ProtoAdapter<Ribbon> protoAdapter = Ribbon.ADAPTER;
        List listM256redactElements5 = Internal.m256redactElements(ribbon, protoAdapter);
        Rating rating2 = ratingRedact;
        RestaurantBadges badges = dinersoneRestaurantInfo.getBadges();
        RestaurantBadges restaurantBadgesRedact = badges != null ? RestaurantBadges.ADAPTER.redact(badges) : null;
        List listM256redactElements6 = Internal.m256redactElements(dinersoneRestaurantInfo.getVendor_highlights(), RestaurantHighlightsV2.ADAPTER);
        OfferInfoV3 offer_info_v3 = dinersoneRestaurantInfo.getOffer_info_v3();
        OfferInfoV3 offerInfoV3Redact = offer_info_v3 != null ? OfferInfoV3.ADAPTER.redact(offer_info_v3) : null;
        ImageInfoLayoutCard.Accessibility accessibility = dinersoneRestaurantInfo.getAccessibility();
        OfferInfoV3 offerInfoV3 = offerInfoV3Redact;
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        Map mapM257redactElements = Internal.m257redactElements(dinersoneRestaurantInfo.getText_container_map(), TextContainer.ADAPTER);
        DigitalMenu digital_menu = dinersoneRestaurantInfo.getDigital_menu();
        return DinersoneRestaurantInfo.a(dinersoneRestaurantInfo, rating2, offerInfoRedact, serviceabilityRedact, listM256redactElements, locationInfoRedact, listM256redactElements2, listM256redactElements3, offerInfoV2Redact, dineoutOfferPresentationInfoV2Redact, dineoutOfferPresentationInfoV2Redact2, listM256redactElements4, ticketListingInfoRedact, mediaStyleRedact, listM256redactElements5, restaurantBadgesRedact, listM256redactElements6, offerInfoV3, accessibilityRedact, mapM257redactElements, digital_menu != null ? DigitalMenu.ADAPTER.redact(digital_menu) : null, Internal.m256redactElements(dinersoneRestaurantInfo.getRibbon_v2(), protoAdapter), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DinersoneRestaurantInfo dinersoneRestaurantInfo = (DinersoneRestaurantInfo) obj;
        if (!Intrinsics.e(dinersoneRestaurantInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dinersoneRestaurantInfo.getId());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dinersoneRestaurantInfo.getName());
        }
        if (dinersoneRestaurantInfo.getRating() != null) {
            Rating.ADAPTER.encodeWithTag(protoWriter, 3, dinersoneRestaurantInfo.getRating());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getCost_for_two(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dinersoneRestaurantInfo.getCost_for_two());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 5, dinersoneRestaurantInfo.getCuisines());
        if (!Intrinsics.e(dinersoneRestaurantInfo.getLocality(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 6, dinersoneRestaurantInfo.getLocality());
        }
        if (dinersoneRestaurantInfo.getOffer_info() != null) {
            OfferInfo.ADAPTER.encodeWithTag(protoWriter, 7, dinersoneRestaurantInfo.getOffer_info());
        }
        if (dinersoneRestaurantInfo.getServiceability() != null) {
            Serviceability.ADAPTER.encodeWithTag(protoWriter, 8, dinersoneRestaurantInfo.getServiceability());
        }
        Media.ADAPTER.asRepeated().encodeWithTag(protoWriter, 9, dinersoneRestaurantInfo.getMedia_files());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 10, dinersoneRestaurantInfo.getHighlights());
        if (dinersoneRestaurantInfo.getLocation_info() != null) {
            LocationInfo.ADAPTER.encodeWithTag(protoWriter, 11, dinersoneRestaurantInfo.getLocation_info());
        }
        SlotDetail.ADAPTER.asRepeated().encodeWithTag(protoWriter, 12, dinersoneRestaurantInfo.getSlot_detail());
        DineoutAggregatedOfferInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 13, dinersoneRestaurantInfo.getAggregated_offer_infos());
        if (dinersoneRestaurantInfo.getOffer_info_v2() != null) {
            OfferInfoV2.ADAPTER.encodeWithTag(protoWriter, 14, dinersoneRestaurantInfo.getOffer_info_v2());
        }
        if (dinersoneRestaurantInfo.getVendor_offer() != null) {
            DineoutOfferPresentationInfoV2.ADAPTER.encodeWithTag(protoWriter, 15, dinersoneRestaurantInfo.getVendor_offer());
        }
        if (dinersoneRestaurantInfo.getCustomer_offer() != null) {
            DineoutOfferPresentationInfoV2.ADAPTER.encodeWithTag(protoWriter, 16, dinersoneRestaurantInfo.getCustomer_offer());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getPhone_number(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 17, dinersoneRestaurantInfo.getPhone_number());
        }
        if (dinersoneRestaurantInfo.getIs_reservation_accepted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 18, Boolean.valueOf(dinersoneRestaurantInfo.getIs_reservation_accepted()));
        }
        if (dinersoneRestaurantInfo.getIs_payment_accepted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 19, Boolean.valueOf(dinersoneRestaurantInfo.getIs_payment_accepted()));
        }
        if (dinersoneRestaurantInfo.getPromoted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 20, Boolean.valueOf(dinersoneRestaurantInfo.getPromoted()));
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getAd_tracking_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 21, dinersoneRestaurantInfo.getAd_tracking_id());
        }
        CreatorContent.ADAPTER.asRepeated().encodeWithTag(protoWriter, 22, dinersoneRestaurantInfo.getCreator_contents());
        if (dinersoneRestaurantInfo.getIs_favourite()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 23, Boolean.valueOf(dinersoneRestaurantInfo.getIs_favourite()));
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 24, dinersoneRestaurantInfo.getRestaurant_tags());
        if (dinersoneRestaurantInfo.getTicket_listing_info() != null) {
            TicketListingInfo.ADAPTER.encodeWithTag(protoWriter, 25, dinersoneRestaurantInfo.getTicket_listing_info());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getDisplay_type(), RestaurantDisplayType.RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE)) {
            RestaurantDisplayType.ADAPTER.encodeWithTag(protoWriter, 26, dinersoneRestaurantInfo.getDisplay_type());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getDisplay_area_name(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 27, dinersoneRestaurantInfo.getDisplay_area_name());
        }
        if (dinersoneRestaurantInfo.getMedia_style() != null) {
            MediaStyle.ADAPTER.encodeWithTag(protoWriter, 28, dinersoneRestaurantInfo.getMedia_style());
        }
        ProtoAdapter<Ribbon> protoAdapter2 = Ribbon.ADAPTER;
        protoAdapter2.asRepeated().encodeWithTag(protoWriter, 29, dinersoneRestaurantInfo.getRibbon());
        if (dinersoneRestaurantInfo.getBadges() != null) {
            RestaurantBadges.ADAPTER.encodeWithTag(protoWriter, 30, dinersoneRestaurantInfo.getBadges());
        }
        RestaurantHighlightsV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 31, dinersoneRestaurantInfo.getVendor_highlights());
        if (dinersoneRestaurantInfo.getOffer_info_v3() != null) {
            OfferInfoV3.ADAPTER.encodeWithTag(protoWriter, 32, dinersoneRestaurantInfo.getOffer_info_v3());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            VegClassifier.ADAPTER.encodeWithTag(protoWriter, 33, dinersoneRestaurantInfo.getVeg_classifier());
        }
        if (dinersoneRestaurantInfo.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 34, dinersoneRestaurantInfo.getAccessibility());
        }
        if (dinersoneRestaurantInfo.getIs_non_participating_restaurant()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 35, Boolean.valueOf(dinersoneRestaurantInfo.getIs_non_participating_restaurant()));
        }
        ((ProtoAdapter) this.f27064a.getF87262a()).encodeWithTag(protoWriter, 36, dinersoneRestaurantInfo.getText_container_map());
        if (!Intrinsics.e(dinersoneRestaurantInfo.getDescription(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 37, dinersoneRestaurantInfo.getDescription());
        }
        if (dinersoneRestaurantInfo.getDigital_menu() != null) {
            DigitalMenu.ADAPTER.encodeWithTag(protoWriter, 38, dinersoneRestaurantInfo.getDigital_menu());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getSocial_comms(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 39, dinersoneRestaurantInfo.getSocial_comms());
        }
        if (!Intrinsics.e(dinersoneRestaurantInfo.getMarker_comms(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 40, dinersoneRestaurantInfo.getMarker_comms());
        }
        if (dinersoneRestaurantInfo.getParent_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 41, Long.valueOf(dinersoneRestaurantInfo.getParent_id()));
        }
        if (dinersoneRestaurantInfo.getIs_scan_to_pay_accepted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 42, Boolean.valueOf(dinersoneRestaurantInfo.getIs_scan_to_pay_accepted()));
        }
        protoAdapter2.asRepeated().encodeWithTag(protoWriter, 43, dinersoneRestaurantInfo.getRibbon_v2());
        protoWriter.writeBytes(dinersoneRestaurantInfo.unknownFields());
    }
}
