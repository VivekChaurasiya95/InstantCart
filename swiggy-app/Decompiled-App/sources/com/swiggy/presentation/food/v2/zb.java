package com.swiggy.presentation.food.v2;

import com.google.mlkit.genai.common.GenAiException;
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
import com.swiggy.gandalf.widgets.v2.cp;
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
public final class zb extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f27144a;

    public zb(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.presentation.food.v2.StackedWidgetDinersoneRestaurantInfo", syntax, (Object) null, "swiggy/presentation/food/v2/stacked_widget_dinersone.proto");
        this.f27144a = LazyKt.lazy(new cp(28));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        com.swiggy.gandalf.widgets.v2.VegClassifier.VEG_CLASSIFIER_INVALID veg_classifier_invalid = com.swiggy.gandalf.widgets.v2.VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE;
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList10 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        com.swiggy.gandalf.widgets.v2.VegClassifier vegClassifierDecode = veg_classifier_invalid;
        String strDecode = "";
        String strDecode2 = strDecode;
        Rating ratingDecode = null;
        StackedWidgetOfferInfo stackedWidgetOfferInfoDecode = null;
        StackedWidgetServiceability stackedWidgetServiceabilityDecode = null;
        StackedWidgetLocationInfo stackedWidgetLocationInfoDecode = null;
        StackedWidgetOfferInfoV2 stackedWidgetOfferInfoV2Decode = null;
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2Decode = null;
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2Decode2 = null;
        StackedWidgetOfferInfoV3 stackedWidgetOfferInfoV3Decode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        MediaStyle mediaStyleDecode = null;
        RestaurantBadges restaurantBadgesDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        boolean zBooleanValue5 = false;
        boolean zBooleanValue6 = false;
        long jLongValue = 0;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidgetDinersoneRestaurantInfo(strDecode3, strDecode4, ratingDecode, strDecode5, arrayList, strDecode6, stackedWidgetOfferInfoDecode, stackedWidgetServiceabilityDecode, arrayList2, arrayList3, stackedWidgetLocationInfoDecode, arrayList4, arrayList5, stackedWidgetOfferInfoV2Decode, dineoutOfferPresentationInfoV2Decode, dineoutOfferPresentationInfoV2Decode2, strDecode, zBooleanValue, zBooleanValue2, zBooleanValue3, strDecode2, arrayList6, zBooleanValue4, arrayList7, stackedWidgetOfferInfoV3Decode, vegClassifierDecode, accessibilityDecode, mediaStyleDecode, arrayList8, restaurantBadgesDecode, arrayList9, zBooleanValue5, linkedHashMap, jLongValue, zBooleanValue6, arrayList10, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 42) {
                zBooleanValue6 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 43) {
                switch (iNextTag) {
                    case 1:
                        strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                        continue;
                    case 2:
                        strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                        continue;
                    case 3:
                        ratingDecode = Rating.ADAPTER.decode(protoReader);
                        continue;
                    case 4:
                        strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                        continue;
                    case 5:
                        arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                        continue;
                    case 6:
                        strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                        continue;
                    case 7:
                        stackedWidgetOfferInfoDecode = StackedWidgetOfferInfo.ADAPTER.decode(protoReader);
                        continue;
                    case 8:
                        stackedWidgetServiceabilityDecode = StackedWidgetServiceability.ADAPTER.decode(protoReader);
                        continue;
                    case 9:
                        arrayList2.add(Media.ADAPTER.decode(protoReader));
                        continue;
                    case 10:
                        arrayList3.add(ProtoAdapter.STRING.decode(protoReader));
                        continue;
                    case 11:
                        stackedWidgetLocationInfoDecode = StackedWidgetLocationInfo.ADAPTER.decode(protoReader);
                        continue;
                    case 12:
                        arrayList4.add(StackedWidgetSlotDetail.ADAPTER.decode(protoReader));
                        continue;
                    case 13:
                        arrayList5.add(DineoutAggregatedOfferInfo.ADAPTER.decode(protoReader));
                        continue;
                    case 14:
                        stackedWidgetOfferInfoV2Decode = StackedWidgetOfferInfoV2.ADAPTER.decode(protoReader);
                        continue;
                    case 15:
                        dineoutOfferPresentationInfoV2Decode = DineoutOfferPresentationInfoV2.ADAPTER.decode(protoReader);
                        continue;
                    case 16:
                        dineoutOfferPresentationInfoV2Decode2 = DineoutOfferPresentationInfoV2.ADAPTER.decode(protoReader);
                        continue;
                    case 17:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        continue;
                    case 18:
                        zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                        continue;
                    case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                        continue;
                    case 20:
                        zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                        continue;
                    case 21:
                        strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                        continue;
                    case 22:
                        arrayList6.add(CreatorContent.ADAPTER.decode(protoReader));
                        continue;
                    case 23:
                        zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                        continue;
                    case 24:
                        arrayList7.add(ProtoAdapter.STRING.decode(protoReader));
                        continue;
                    case 25:
                        stackedWidgetOfferInfoV3Decode = StackedWidgetOfferInfoV3.ADAPTER.decode(protoReader);
                        continue;
                    case 26:
                        try {
                            vegClassifierDecode = com.swiggy.gandalf.widgets.v2.VegClassifier.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                        break;
                    case 28:
                        mediaStyleDecode = MediaStyle.ADAPTER.decode(protoReader);
                        break;
                    case 29:
                        arrayList8.add(Ribbon.ADAPTER.decode(protoReader));
                        break;
                    case 30:
                        restaurantBadgesDecode = RestaurantBadges.ADAPTER.decode(protoReader);
                        break;
                    case 31:
                        arrayList9.add(StackedWidgetRestaurantHighlightsV2.ADAPTER.decode(protoReader));
                        break;
                    case 32:
                        zBooleanValue5 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                        break;
                    case 33:
                        linkedHashMap.putAll((Map) ((ProtoAdapter) this.f27144a.getF87262a()).decode(protoReader));
                        break;
                    case 34:
                        jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            } else {
                arrayList10.add(Ribbon.ADAPTER.decode(protoReader));
            }
            arrayList8 = arrayList8;
            arrayList9 = arrayList9;
            linkedHashMap = linkedHashMap;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidgetDinersoneRestaurantInfo stackedWidgetDinersoneRestaurantInfo = (StackedWidgetDinersoneRestaurantInfo) obj;
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stackedWidgetDinersoneRestaurantInfo.getId());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stackedWidgetDinersoneRestaurantInfo.getName());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getRating() != null) {
            Rating.ADAPTER.encodeWithTag(protoWriter, 3, stackedWidgetDinersoneRestaurantInfo.getRating());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getCost_for_two(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, stackedWidgetDinersoneRestaurantInfo.getCost_for_two());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 5, stackedWidgetDinersoneRestaurantInfo.getCuisines());
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getLocality(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 6, stackedWidgetDinersoneRestaurantInfo.getLocality());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getOffer_info() != null) {
            StackedWidgetOfferInfo.ADAPTER.encodeWithTag(protoWriter, 7, stackedWidgetDinersoneRestaurantInfo.getOffer_info());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getServiceability() != null) {
            StackedWidgetServiceability.ADAPTER.encodeWithTag(protoWriter, 8, stackedWidgetDinersoneRestaurantInfo.getServiceability());
        }
        Media.ADAPTER.asRepeated().encodeWithTag(protoWriter, 9, stackedWidgetDinersoneRestaurantInfo.getMedia_files());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 10, stackedWidgetDinersoneRestaurantInfo.getHighlights());
        if (stackedWidgetDinersoneRestaurantInfo.getLocation_info() != null) {
            StackedWidgetLocationInfo.ADAPTER.encodeWithTag(protoWriter, 11, stackedWidgetDinersoneRestaurantInfo.getLocation_info());
        }
        StackedWidgetSlotDetail.ADAPTER.asRepeated().encodeWithTag(protoWriter, 12, stackedWidgetDinersoneRestaurantInfo.getSlot_detail());
        DineoutAggregatedOfferInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 13, stackedWidgetDinersoneRestaurantInfo.getAggregated_offer_infos());
        if (stackedWidgetDinersoneRestaurantInfo.getOffer_info_v2() != null) {
            StackedWidgetOfferInfoV2.ADAPTER.encodeWithTag(protoWriter, 14, stackedWidgetDinersoneRestaurantInfo.getOffer_info_v2());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getVendor_offer() != null) {
            DineoutOfferPresentationInfoV2.ADAPTER.encodeWithTag(protoWriter, 15, stackedWidgetDinersoneRestaurantInfo.getVendor_offer());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getCustomer_offer() != null) {
            DineoutOfferPresentationInfoV2.ADAPTER.encodeWithTag(protoWriter, 16, stackedWidgetDinersoneRestaurantInfo.getCustomer_offer());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getPhone_number(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 17, stackedWidgetDinersoneRestaurantInfo.getPhone_number());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getIs_reservation_accepted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 18, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_reservation_accepted()));
        }
        if (stackedWidgetDinersoneRestaurantInfo.getIs_payment_accepted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 19, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_payment_accepted()));
        }
        if (stackedWidgetDinersoneRestaurantInfo.getPromoted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 20, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getPromoted()));
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getAd_tracking_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 21, stackedWidgetDinersoneRestaurantInfo.getAd_tracking_id());
        }
        CreatorContent.ADAPTER.asRepeated().encodeWithTag(protoWriter, 22, stackedWidgetDinersoneRestaurantInfo.getCreator_contents());
        if (stackedWidgetDinersoneRestaurantInfo.getIs_favourite()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 23, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_favourite()));
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 24, stackedWidgetDinersoneRestaurantInfo.getRestaurant_tags());
        if (stackedWidgetDinersoneRestaurantInfo.getOffer_info_v3() != null) {
            StackedWidgetOfferInfoV3.ADAPTER.encodeWithTag(protoWriter, 25, stackedWidgetDinersoneRestaurantInfo.getOffer_info_v3());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getVeg_classifier(), com.swiggy.gandalf.widgets.v2.VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            com.swiggy.gandalf.widgets.v2.VegClassifier.ADAPTER.encodeWithTag(protoWriter, 26, stackedWidgetDinersoneRestaurantInfo.getVeg_classifier());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 27, stackedWidgetDinersoneRestaurantInfo.getAccessibility());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getMedia_style() != null) {
            MediaStyle.ADAPTER.encodeWithTag(protoWriter, 28, stackedWidgetDinersoneRestaurantInfo.getMedia_style());
        }
        ProtoAdapter<Ribbon> protoAdapter2 = Ribbon.ADAPTER;
        protoAdapter2.asRepeated().encodeWithTag(protoWriter, 29, stackedWidgetDinersoneRestaurantInfo.getRibbon());
        if (stackedWidgetDinersoneRestaurantInfo.getBadges() != null) {
            RestaurantBadges.ADAPTER.encodeWithTag(protoWriter, 30, stackedWidgetDinersoneRestaurantInfo.getBadges());
        }
        StackedWidgetRestaurantHighlightsV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 31, stackedWidgetDinersoneRestaurantInfo.getVendor_highlights());
        if (stackedWidgetDinersoneRestaurantInfo.getIs_non_participating_restaurant()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 32, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_non_participating_restaurant()));
        }
        ((ProtoAdapter) this.f27144a.getF87262a()).encodeWithTag(protoWriter, 33, stackedWidgetDinersoneRestaurantInfo.getText_container_map());
        if (stackedWidgetDinersoneRestaurantInfo.getParent_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 34, Long.valueOf(stackedWidgetDinersoneRestaurantInfo.getParent_id()));
        }
        if (stackedWidgetDinersoneRestaurantInfo.getIs_scan_to_pay_accepted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 42, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_scan_to_pay_accepted()));
        }
        protoAdapter2.asRepeated().encodeWithTag(protoWriter, 43, stackedWidgetDinersoneRestaurantInfo.getRibbon_v2());
        protoWriter.writeBytes(stackedWidgetDinersoneRestaurantInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetDinersoneRestaurantInfo stackedWidgetDinersoneRestaurantInfo = (StackedWidgetDinersoneRestaurantInfo) obj;
        int iE = stackedWidgetDinersoneRestaurantInfo.unknownFields().e();
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stackedWidgetDinersoneRestaurantInfo.getId());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, stackedWidgetDinersoneRestaurantInfo.getName());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getRating() != null) {
            iE += Rating.ADAPTER.encodedSizeWithTag(3, stackedWidgetDinersoneRestaurantInfo.getRating());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getCost_for_two(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, stackedWidgetDinersoneRestaurantInfo.getCost_for_two());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(5, stackedWidgetDinersoneRestaurantInfo.getCuisines()) + iE;
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getLocality(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(6, stackedWidgetDinersoneRestaurantInfo.getLocality());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getOffer_info() != null) {
            iEncodedSizeWithTag += StackedWidgetOfferInfo.ADAPTER.encodedSizeWithTag(7, stackedWidgetDinersoneRestaurantInfo.getOffer_info());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getServiceability() != null) {
            iEncodedSizeWithTag += StackedWidgetServiceability.ADAPTER.encodedSizeWithTag(8, stackedWidgetDinersoneRestaurantInfo.getServiceability());
        }
        int iEncodedSizeWithTag2 = protoAdapter.asRepeated().encodedSizeWithTag(10, stackedWidgetDinersoneRestaurantInfo.getHighlights()) + Media.ADAPTER.asRepeated().encodedSizeWithTag(9, stackedWidgetDinersoneRestaurantInfo.getMedia_files()) + iEncodedSizeWithTag;
        if (stackedWidgetDinersoneRestaurantInfo.getLocation_info() != null) {
            iEncodedSizeWithTag2 += StackedWidgetLocationInfo.ADAPTER.encodedSizeWithTag(11, stackedWidgetDinersoneRestaurantInfo.getLocation_info());
        }
        int iEncodedSizeWithTag3 = DineoutAggregatedOfferInfo.ADAPTER.asRepeated().encodedSizeWithTag(13, stackedWidgetDinersoneRestaurantInfo.getAggregated_offer_infos()) + StackedWidgetSlotDetail.ADAPTER.asRepeated().encodedSizeWithTag(12, stackedWidgetDinersoneRestaurantInfo.getSlot_detail()) + iEncodedSizeWithTag2;
        if (stackedWidgetDinersoneRestaurantInfo.getOffer_info_v2() != null) {
            iEncodedSizeWithTag3 += StackedWidgetOfferInfoV2.ADAPTER.encodedSizeWithTag(14, stackedWidgetDinersoneRestaurantInfo.getOffer_info_v2());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getVendor_offer() != null) {
            iEncodedSizeWithTag3 += DineoutOfferPresentationInfoV2.ADAPTER.encodedSizeWithTag(15, stackedWidgetDinersoneRestaurantInfo.getVendor_offer());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getCustomer_offer() != null) {
            iEncodedSizeWithTag3 += DineoutOfferPresentationInfoV2.ADAPTER.encodedSizeWithTag(16, stackedWidgetDinersoneRestaurantInfo.getCustomer_offer());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getPhone_number(), "")) {
            iEncodedSizeWithTag3 += protoAdapter.encodedSizeWithTag(17, stackedWidgetDinersoneRestaurantInfo.getPhone_number());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getIs_reservation_accepted()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(18, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_reservation_accepted()));
        }
        if (stackedWidgetDinersoneRestaurantInfo.getIs_payment_accepted()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(19, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_payment_accepted()));
        }
        if (stackedWidgetDinersoneRestaurantInfo.getPromoted()) {
            iEncodedSizeWithTag3 += ProtoAdapter.BOOL.encodedSizeWithTag(20, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getPromoted()));
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getAd_tracking_id(), "")) {
            iEncodedSizeWithTag3 += protoAdapter.encodedSizeWithTag(21, stackedWidgetDinersoneRestaurantInfo.getAd_tracking_id());
        }
        int iEncodedSizeWithTag4 = CreatorContent.ADAPTER.asRepeated().encodedSizeWithTag(22, stackedWidgetDinersoneRestaurantInfo.getCreator_contents()) + iEncodedSizeWithTag3;
        if (stackedWidgetDinersoneRestaurantInfo.getIs_favourite()) {
            iEncodedSizeWithTag4 += ProtoAdapter.BOOL.encodedSizeWithTag(23, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_favourite()));
        }
        int iEncodedSizeWithTag5 = protoAdapter.asRepeated().encodedSizeWithTag(24, stackedWidgetDinersoneRestaurantInfo.getRestaurant_tags()) + iEncodedSizeWithTag4;
        if (stackedWidgetDinersoneRestaurantInfo.getOffer_info_v3() != null) {
            iEncodedSizeWithTag5 += StackedWidgetOfferInfoV3.ADAPTER.encodedSizeWithTag(25, stackedWidgetDinersoneRestaurantInfo.getOffer_info_v3());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getVeg_classifier(), com.swiggy.gandalf.widgets.v2.VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            iEncodedSizeWithTag5 += com.swiggy.gandalf.widgets.v2.VegClassifier.ADAPTER.encodedSizeWithTag(26, stackedWidgetDinersoneRestaurantInfo.getVeg_classifier());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getAccessibility() != null) {
            iEncodedSizeWithTag5 += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(27, stackedWidgetDinersoneRestaurantInfo.getAccessibility());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getMedia_style() != null) {
            iEncodedSizeWithTag5 += MediaStyle.ADAPTER.encodedSizeWithTag(28, stackedWidgetDinersoneRestaurantInfo.getMedia_style());
        }
        ProtoAdapter<Ribbon> protoAdapter2 = Ribbon.ADAPTER;
        int iEncodedSizeWithTag6 = protoAdapter2.asRepeated().encodedSizeWithTag(29, stackedWidgetDinersoneRestaurantInfo.getRibbon()) + iEncodedSizeWithTag5;
        if (stackedWidgetDinersoneRestaurantInfo.getBadges() != null) {
            iEncodedSizeWithTag6 += RestaurantBadges.ADAPTER.encodedSizeWithTag(30, stackedWidgetDinersoneRestaurantInfo.getBadges());
        }
        int iEncodedSizeWithTag7 = StackedWidgetRestaurantHighlightsV2.ADAPTER.asRepeated().encodedSizeWithTag(31, stackedWidgetDinersoneRestaurantInfo.getVendor_highlights()) + iEncodedSizeWithTag6;
        if (stackedWidgetDinersoneRestaurantInfo.getIs_non_participating_restaurant()) {
            iEncodedSizeWithTag7 += ProtoAdapter.BOOL.encodedSizeWithTag(32, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_non_participating_restaurant()));
        }
        int iEncodedSizeWithTag8 = ((ProtoAdapter) this.f27144a.getF87262a()).encodedSizeWithTag(33, stackedWidgetDinersoneRestaurantInfo.getText_container_map()) + iEncodedSizeWithTag7;
        if (stackedWidgetDinersoneRestaurantInfo.getParent_id() != 0) {
            iEncodedSizeWithTag8 += ProtoAdapter.INT64.encodedSizeWithTag(34, Long.valueOf(stackedWidgetDinersoneRestaurantInfo.getParent_id()));
        }
        if (stackedWidgetDinersoneRestaurantInfo.getIs_scan_to_pay_accepted()) {
            iEncodedSizeWithTag8 += ProtoAdapter.BOOL.encodedSizeWithTag(42, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_scan_to_pay_accepted()));
        }
        return protoAdapter2.asRepeated().encodedSizeWithTag(43, stackedWidgetDinersoneRestaurantInfo.getRibbon_v2()) + iEncodedSizeWithTag8;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidgetDinersoneRestaurantInfo stackedWidgetDinersoneRestaurantInfo = (StackedWidgetDinersoneRestaurantInfo) obj;
        Rating rating = stackedWidgetDinersoneRestaurantInfo.getRating();
        Rating ratingRedact = rating != null ? Rating.ADAPTER.redact(rating) : null;
        StackedWidgetOfferInfo offer_info = stackedWidgetDinersoneRestaurantInfo.getOffer_info();
        StackedWidgetOfferInfo stackedWidgetOfferInfoRedact = offer_info != null ? StackedWidgetOfferInfo.ADAPTER.redact(offer_info) : null;
        StackedWidgetServiceability serviceability = stackedWidgetDinersoneRestaurantInfo.getServiceability();
        StackedWidgetServiceability stackedWidgetServiceabilityRedact = serviceability != null ? StackedWidgetServiceability.ADAPTER.redact(serviceability) : null;
        List listM256redactElements = Internal.m256redactElements(stackedWidgetDinersoneRestaurantInfo.getMedia_files(), Media.ADAPTER);
        StackedWidgetLocationInfo location_info = stackedWidgetDinersoneRestaurantInfo.getLocation_info();
        StackedWidgetLocationInfo stackedWidgetLocationInfoRedact = location_info != null ? StackedWidgetLocationInfo.ADAPTER.redact(location_info) : null;
        List listM256redactElements2 = Internal.m256redactElements(stackedWidgetDinersoneRestaurantInfo.getSlot_detail(), StackedWidgetSlotDetail.ADAPTER);
        List listM256redactElements3 = Internal.m256redactElements(stackedWidgetDinersoneRestaurantInfo.getAggregated_offer_infos(), DineoutAggregatedOfferInfo.ADAPTER);
        StackedWidgetOfferInfoV2 offer_info_v2 = stackedWidgetDinersoneRestaurantInfo.getOffer_info_v2();
        StackedWidgetOfferInfoV2 stackedWidgetOfferInfoV2Redact = offer_info_v2 != null ? StackedWidgetOfferInfoV2.ADAPTER.redact(offer_info_v2) : null;
        DineoutOfferPresentationInfoV2 vendor_offer = stackedWidgetDinersoneRestaurantInfo.getVendor_offer();
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2Redact = vendor_offer != null ? DineoutOfferPresentationInfoV2.ADAPTER.redact(vendor_offer) : null;
        DineoutOfferPresentationInfoV2 customer_offer = stackedWidgetDinersoneRestaurantInfo.getCustomer_offer();
        DineoutOfferPresentationInfoV2 dineoutOfferPresentationInfoV2Redact2 = customer_offer != null ? DineoutOfferPresentationInfoV2.ADAPTER.redact(customer_offer) : null;
        List listM256redactElements4 = Internal.m256redactElements(stackedWidgetDinersoneRestaurantInfo.getCreator_contents(), CreatorContent.ADAPTER);
        StackedWidgetOfferInfoV3 offer_info_v3 = stackedWidgetDinersoneRestaurantInfo.getOffer_info_v3();
        StackedWidgetOfferInfoV3 stackedWidgetOfferInfoV3Redact = offer_info_v3 != null ? StackedWidgetOfferInfoV3.ADAPTER.redact(offer_info_v3) : null;
        ImageInfoLayoutCard.Accessibility accessibility = stackedWidgetDinersoneRestaurantInfo.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        MediaStyle media_style = stackedWidgetDinersoneRestaurantInfo.getMedia_style();
        MediaStyle mediaStyleRedact = media_style != null ? MediaStyle.ADAPTER.redact(media_style) : null;
        List<Ribbon> ribbon = stackedWidgetDinersoneRestaurantInfo.getRibbon();
        Rating rating2 = ratingRedact;
        ProtoAdapter<Ribbon> protoAdapter = Ribbon.ADAPTER;
        List listM256redactElements5 = Internal.m256redactElements(ribbon, protoAdapter);
        RestaurantBadges badges = stackedWidgetDinersoneRestaurantInfo.getBadges();
        return StackedWidgetDinersoneRestaurantInfo.a(stackedWidgetDinersoneRestaurantInfo, rating2, stackedWidgetOfferInfoRedact, stackedWidgetServiceabilityRedact, listM256redactElements, stackedWidgetLocationInfoRedact, listM256redactElements2, listM256redactElements3, stackedWidgetOfferInfoV2Redact, dineoutOfferPresentationInfoV2Redact, dineoutOfferPresentationInfoV2Redact2, listM256redactElements4, stackedWidgetOfferInfoV3Redact, accessibilityRedact, mediaStyleRedact, listM256redactElements5, badges != null ? RestaurantBadges.ADAPTER.redact(badges) : null, Internal.m256redactElements(stackedWidgetDinersoneRestaurantInfo.getVendor_highlights(), StackedWidgetRestaurantHighlightsV2.ADAPTER), Internal.m257redactElements(stackedWidgetDinersoneRestaurantInfo.getText_container_map(), TextContainer.ADAPTER), Internal.m256redactElements(stackedWidgetDinersoneRestaurantInfo.getRibbon_v2(), protoAdapter), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetDinersoneRestaurantInfo stackedWidgetDinersoneRestaurantInfo = (StackedWidgetDinersoneRestaurantInfo) obj;
        reverseProtoWriter.writeBytes(stackedWidgetDinersoneRestaurantInfo.unknownFields());
        ProtoAdapter<Ribbon> protoAdapter = Ribbon.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 43, stackedWidgetDinersoneRestaurantInfo.getRibbon_v2());
        if (stackedWidgetDinersoneRestaurantInfo.getIs_scan_to_pay_accepted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 42, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_scan_to_pay_accepted()));
        }
        if (stackedWidgetDinersoneRestaurantInfo.getParent_id() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 34, Long.valueOf(stackedWidgetDinersoneRestaurantInfo.getParent_id()));
        }
        ((ProtoAdapter) this.f27144a.getF87262a()).encodeWithTag(reverseProtoWriter, 33, stackedWidgetDinersoneRestaurantInfo.getText_container_map());
        if (stackedWidgetDinersoneRestaurantInfo.getIs_non_participating_restaurant()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 32, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_non_participating_restaurant()));
        }
        StackedWidgetRestaurantHighlightsV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 31, stackedWidgetDinersoneRestaurantInfo.getVendor_highlights());
        if (stackedWidgetDinersoneRestaurantInfo.getBadges() != null) {
            RestaurantBadges.ADAPTER.encodeWithTag(reverseProtoWriter, 30, stackedWidgetDinersoneRestaurantInfo.getBadges());
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 29, stackedWidgetDinersoneRestaurantInfo.getRibbon());
        if (stackedWidgetDinersoneRestaurantInfo.getMedia_style() != null) {
            MediaStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 28, stackedWidgetDinersoneRestaurantInfo.getMedia_style());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 27, stackedWidgetDinersoneRestaurantInfo.getAccessibility());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getVeg_classifier(), com.swiggy.gandalf.widgets.v2.VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            com.swiggy.gandalf.widgets.v2.VegClassifier.ADAPTER.encodeWithTag(reverseProtoWriter, 26, stackedWidgetDinersoneRestaurantInfo.getVeg_classifier());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getOffer_info_v3() != null) {
            StackedWidgetOfferInfoV3.ADAPTER.encodeWithTag(reverseProtoWriter, 25, stackedWidgetDinersoneRestaurantInfo.getOffer_info_v3());
        }
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 24, stackedWidgetDinersoneRestaurantInfo.getRestaurant_tags());
        if (stackedWidgetDinersoneRestaurantInfo.getIs_favourite()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 23, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_favourite()));
        }
        CreatorContent.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 22, stackedWidgetDinersoneRestaurantInfo.getCreator_contents());
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getAd_tracking_id(), "")) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 21, stackedWidgetDinersoneRestaurantInfo.getAd_tracking_id());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getPromoted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 20, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getPromoted()));
        }
        if (stackedWidgetDinersoneRestaurantInfo.getIs_payment_accepted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 19, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_payment_accepted()));
        }
        if (stackedWidgetDinersoneRestaurantInfo.getIs_reservation_accepted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 18, Boolean.valueOf(stackedWidgetDinersoneRestaurantInfo.getIs_reservation_accepted()));
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getPhone_number(), "")) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 17, stackedWidgetDinersoneRestaurantInfo.getPhone_number());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getCustomer_offer() != null) {
            DineoutOfferPresentationInfoV2.ADAPTER.encodeWithTag(reverseProtoWriter, 16, stackedWidgetDinersoneRestaurantInfo.getCustomer_offer());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getVendor_offer() != null) {
            DineoutOfferPresentationInfoV2.ADAPTER.encodeWithTag(reverseProtoWriter, 15, stackedWidgetDinersoneRestaurantInfo.getVendor_offer());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getOffer_info_v2() != null) {
            StackedWidgetOfferInfoV2.ADAPTER.encodeWithTag(reverseProtoWriter, 14, stackedWidgetDinersoneRestaurantInfo.getOffer_info_v2());
        }
        DineoutAggregatedOfferInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 13, stackedWidgetDinersoneRestaurantInfo.getAggregated_offer_infos());
        StackedWidgetSlotDetail.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 12, stackedWidgetDinersoneRestaurantInfo.getSlot_detail());
        if (stackedWidgetDinersoneRestaurantInfo.getLocation_info() != null) {
            StackedWidgetLocationInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 11, stackedWidgetDinersoneRestaurantInfo.getLocation_info());
        }
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 10, stackedWidgetDinersoneRestaurantInfo.getHighlights());
        Media.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 9, stackedWidgetDinersoneRestaurantInfo.getMedia_files());
        if (stackedWidgetDinersoneRestaurantInfo.getServiceability() != null) {
            StackedWidgetServiceability.ADAPTER.encodeWithTag(reverseProtoWriter, 8, stackedWidgetDinersoneRestaurantInfo.getServiceability());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getOffer_info() != null) {
            StackedWidgetOfferInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 7, stackedWidgetDinersoneRestaurantInfo.getOffer_info());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getLocality(), "")) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 6, stackedWidgetDinersoneRestaurantInfo.getLocality());
        }
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 5, stackedWidgetDinersoneRestaurantInfo.getCuisines());
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getCost_for_two(), "")) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 4, stackedWidgetDinersoneRestaurantInfo.getCost_for_two());
        }
        if (stackedWidgetDinersoneRestaurantInfo.getRating() != null) {
            Rating.ADAPTER.encodeWithTag(reverseProtoWriter, 3, stackedWidgetDinersoneRestaurantInfo.getRating());
        }
        if (!Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getName(), "")) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 2, stackedWidgetDinersoneRestaurantInfo.getName());
        }
        if (Intrinsics.e(stackedWidgetDinersoneRestaurantInfo.getId(), "")) {
            return;
        }
        protoAdapter2.encodeWithTag(reverseProtoWriter, 1, stackedWidgetDinersoneRestaurantInfo.getId());
    }
}
