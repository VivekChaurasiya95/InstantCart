package com.swiggy.im.v1;

import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.VegClassifier;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class k6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        VegClassifier vegClassifierDecode = VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE;
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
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
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        int iIntValue = 0;
        int iIntValue2 = 0;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        boolean zBooleanValue5 = false;
        boolean zBooleanValue6 = false;
        boolean zBooleanValue7 = false;
        Variation.Price priceDecode = null;
        Variation.Dimensions dimensionsDecode = null;
        Variation.SlotInfo slotInfoDecode = null;
        Variation.CartAllowedQuantity cartAllowedQuantityDecode = null;
        Variation.Inventory inventoryDecode = null;
        Variation.Rating ratingDecode = null;
        Sla slaDecode = null;
        Variation.EMIInfo eMIInfoDecode = null;
        StealDealInfo stealDealInfoDecode = null;
        Variation.LoudCallout loudCalloutDecode = null;
        Variation.PreBookInfo preBookInfoDecode = null;
        Variation.StyleAttributes styleAttributesDecode = null;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        while (true) {
            VegClassifier vegClassifier = vegClassifierDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Variation(strDecode10, strDecode11, strDecode, strDecode2, strDecode3, arrayList, zBooleanValue, zBooleanValue2, priceDecode, strDecode4, dimensionsDecode, slotInfoDecode, cartAllowedQuantityDecode, inventoryDecode, iIntValue, iIntValue2, strDecode5, strDecode6, strDecode7, arrayList2, strDecode8, zBooleanValue3, zBooleanValue4, arrayList3, arrayList4, arrayList5, ratingDecode, slaDecode, vegClassifier, eMIInfoDecode, arrayList6, zBooleanValue5, arrayList7, stealDealInfoDecode, arrayList8, strDecode9, loudCalloutDecode, preBookInfoDecode, zBooleanValue6, styleAttributesDecode, zBooleanValue7, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 2:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 6:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    vegClassifierDecode = vegClassifier;
                    break;
                case 7:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    vegClassifierDecode = vegClassifier;
                    break;
                case 8:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    vegClassifierDecode = vegClassifier;
                    break;
                case 9:
                    priceDecode = Variation.Price.ADAPTER.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 10:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 11:
                    dimensionsDecode = Variation.Dimensions.ADAPTER.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 12:
                    slotInfoDecode = Variation.SlotInfo.ADAPTER.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 13:
                    cartAllowedQuantityDecode = Variation.CartAllowedQuantity.ADAPTER.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 14:
                    inventoryDecode = Variation.Inventory.ADAPTER.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 15:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    vegClassifierDecode = vegClassifier;
                    break;
                case 16:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    vegClassifierDecode = vegClassifier;
                    break;
                case 17:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 18:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 20:
                    arrayList2.add(ProtoAdapter.STRING.decode(protoReader));
                    vegClassifierDecode = vegClassifier;
                    break;
                case 21:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 22:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    vegClassifierDecode = vegClassifier;
                    break;
                case 23:
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    vegClassifierDecode = vegClassifier;
                    break;
                case 24:
                    arrayList3.add(Variation.VariationTag.ADAPTER.decode(protoReader));
                    vegClassifierDecode = vegClassifier;
                    break;
                case 25:
                    arrayList4.add(Variation.Media.ADAPTER.decode(protoReader));
                    vegClassifierDecode = vegClassifier;
                    break;
                case 26:
                    arrayList5.add(ProtoAdapter.STRING.decode(protoReader));
                    vegClassifierDecode = vegClassifier;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    ratingDecode = Variation.Rating.ADAPTER.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 28:
                    slaDecode = Sla.ADAPTER.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 29:
                    try {
                        vegClassifierDecode = VegClassifier.ADAPTER.decode(protoReader);
                        arrayList6 = arrayList6;
                        arrayList7 = arrayList7;
                        arrayList8 = arrayList8;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        vegClassifierDecode = vegClassifier;
                    }
                    break;
                case 30:
                    eMIInfoDecode = Variation.EMIInfo.ADAPTER.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 31:
                    arrayList6.add(ProtoAdapter.STRING.decode(protoReader));
                    vegClassifierDecode = vegClassifier;
                    break;
                case 32:
                    zBooleanValue5 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    vegClassifierDecode = vegClassifier;
                    break;
                case 33:
                    arrayList7.add(Variation.OfferCallout.ADAPTER.decode(protoReader));
                    vegClassifierDecode = vegClassifier;
                    break;
                case 34:
                    stealDealInfoDecode = StealDealInfo.ADAPTER.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    arrayList8.add(Variation.OfferPanel.ADAPTER.decode(protoReader));
                    vegClassifierDecode = vegClassifier;
                    break;
                case 36:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 37:
                    loudCalloutDecode = Variation.LoudCallout.ADAPTER.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 38:
                    preBookInfoDecode = Variation.PreBookInfo.ADAPTER.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case 39:
                    zBooleanValue6 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    vegClassifierDecode = vegClassifier;
                    break;
                case 40:
                    styleAttributesDecode = Variation.StyleAttributes.ADAPTER.decode(protoReader);
                    vegClassifierDecode = vegClassifier;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    zBooleanValue7 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    vegClassifierDecode = vegClassifier;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    vegClassifierDecode = vegClassifier;
                    break;
            }
            arrayList6 = arrayList6;
            arrayList7 = arrayList7;
            arrayList8 = arrayList8;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Variation variation = (Variation) obj;
        if (!Intrinsics.e(variation.getSku_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, variation.getSku_id());
        }
        if (!Intrinsics.e(variation.getSpin_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, variation.getSpin_id());
        }
        if (!Intrinsics.e(variation.getQuantity_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, variation.getQuantity_description());
        }
        if (!Intrinsics.e(variation.getDisplay_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, variation.getDisplay_name());
        }
        if (!Intrinsics.e(variation.getBrand_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, variation.getBrand_name());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, variation.getImage_ids());
        if (variation.getListing_variant()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(variation.getListing_variant()));
        }
        if (variation.getSuper_saver()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(variation.getSuper_saver()));
        }
        if (variation.getPrice() != null) {
            Variation.Price.ADAPTER.encodeWithTag(protoWriter, 9, variation.getPrice());
        }
        if (!Intrinsics.e(variation.getCategory(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 10, variation.getCategory());
        }
        if (variation.getDimensions() != null) {
            Variation.Dimensions.ADAPTER.encodeWithTag(protoWriter, 11, variation.getDimensions());
        }
        if (variation.getSlot_info() != null) {
            Variation.SlotInfo.ADAPTER.encodeWithTag(protoWriter, 12, variation.getSlot_info());
        }
        if (variation.getCart_allowed_quantity() != null) {
            Variation.CartAllowedQuantity.ADAPTER.encodeWithTag(protoWriter, 13, variation.getCart_allowed_quantity());
        }
        if (variation.getInventory() != null) {
            Variation.Inventory.ADAPTER.encodeWithTag(protoWriter, 14, variation.getInventory());
        }
        if (variation.getWeight_in_grams() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 15, Integer.valueOf(variation.getWeight_in_grams()));
        }
        if (variation.getVolumetric_weight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 16, Integer.valueOf(variation.getVolumetric_weight()));
        }
        if (!Intrinsics.e(variation.getSub_category_type(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 17, variation.getSub_category_type());
        }
        if (!Intrinsics.e(variation.getSecondary_quantity_description(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 18, variation.getSecondary_quantity_description());
        }
        if (!Intrinsics.e(variation.getPod_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 19, variation.getPod_id());
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 20, variation.getCoupon_less_offers());
        if (!Intrinsics.e(variation.getShort_description(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 21, variation.getShort_description());
        }
        if (variation.getExternal_pharmacy_item()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 22, Boolean.valueOf(variation.getExternal_pharmacy_item()));
        }
        if (variation.getRx_required()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 23, Boolean.valueOf(variation.getRx_required()));
        }
        Variation.VariationTag.ADAPTER.asRepeated().encodeWithTag(protoWriter, 24, variation.getVariation_tags());
        Variation.Media.ADAPTER.asRepeated().encodeWithTag(protoWriter, 25, variation.getMedias());
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 26, variation.getAttribute_tags());
        if (variation.getRating() != null) {
            Variation.Rating.ADAPTER.encodeWithTag(protoWriter, 27, variation.getRating());
        }
        if (variation.getSla() != null) {
            Sla.ADAPTER.encodeWithTag(protoWriter, 28, variation.getSla());
        }
        if (!Intrinsics.e(variation.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            VegClassifier.ADAPTER.encodeWithTag(protoWriter, 29, variation.getVeg_classifier());
        }
        if (variation.getEmi_info() != null) {
            Variation.EMIInfo.ADAPTER.encodeWithTag(protoWriter, 30, variation.getEmi_info());
        }
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 31, variation.getAi_attribute_tags());
        if (variation.getIs_wishlisted()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 32, Boolean.valueOf(variation.getIs_wishlisted()));
        }
        Variation.OfferCallout.ADAPTER.asRepeated().encodeWithTag(protoWriter, 33, variation.getOffer_callouts());
        if (variation.getSteal_deal_info() != null) {
            StealDealInfo.ADAPTER.encodeWithTag(protoWriter, 34, variation.getSteal_deal_info());
        }
        Variation.OfferPanel.ADAPTER.asRepeated().encodeWithTag(protoWriter, 35, variation.getOffer_panels());
        if (!Intrinsics.e(variation.getSuper_category(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 36, variation.getSuper_category());
        }
        if (variation.getLoud_callout() != null) {
            Variation.LoudCallout.ADAPTER.encodeWithTag(protoWriter, 37, variation.getLoud_callout());
        }
        if (variation.getPrebook_info() != null) {
            Variation.PreBookInfo.ADAPTER.encodeWithTag(protoWriter, 38, variation.getPrebook_info());
        }
        if (variation.getIs_switch_item()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 39, Boolean.valueOf(variation.getIs_switch_item()));
        }
        if (variation.getStyle_attributes() != null) {
            Variation.StyleAttributes.ADAPTER.encodeWithTag(protoWriter, 40, variation.getStyle_attributes());
        }
        if (variation.getKyc_required()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 41, Boolean.valueOf(variation.getKyc_required()));
        }
        protoWriter.writeBytes(variation.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Variation variation = (Variation) obj;
        int iE = variation.unknownFields().e();
        if (!Intrinsics.e(variation.getSku_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, variation.getSku_id());
        }
        if (!Intrinsics.e(variation.getSpin_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, variation.getSpin_id());
        }
        if (!Intrinsics.e(variation.getQuantity_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, variation.getQuantity_description());
        }
        if (!Intrinsics.e(variation.getDisplay_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, variation.getDisplay_name());
        }
        if (!Intrinsics.e(variation.getBrand_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, variation.getBrand_name());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(6, variation.getImage_ids()) + iE;
        if (variation.getListing_variant()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(variation.getListing_variant()));
        }
        if (variation.getSuper_saver()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(variation.getSuper_saver()));
        }
        if (variation.getPrice() != null) {
            iEncodedSizeWithTag += Variation.Price.ADAPTER.encodedSizeWithTag(9, variation.getPrice());
        }
        if (!Intrinsics.e(variation.getCategory(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(10, variation.getCategory());
        }
        if (variation.getDimensions() != null) {
            iEncodedSizeWithTag += Variation.Dimensions.ADAPTER.encodedSizeWithTag(11, variation.getDimensions());
        }
        if (variation.getSlot_info() != null) {
            iEncodedSizeWithTag += Variation.SlotInfo.ADAPTER.encodedSizeWithTag(12, variation.getSlot_info());
        }
        if (variation.getCart_allowed_quantity() != null) {
            iEncodedSizeWithTag += Variation.CartAllowedQuantity.ADAPTER.encodedSizeWithTag(13, variation.getCart_allowed_quantity());
        }
        if (variation.getInventory() != null) {
            iEncodedSizeWithTag += Variation.Inventory.ADAPTER.encodedSizeWithTag(14, variation.getInventory());
        }
        if (variation.getWeight_in_grams() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(15, Integer.valueOf(variation.getWeight_in_grams()));
        }
        if (variation.getVolumetric_weight() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(16, Integer.valueOf(variation.getVolumetric_weight()));
        }
        if (!Intrinsics.e(variation.getSub_category_type(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(17, variation.getSub_category_type());
        }
        if (!Intrinsics.e(variation.getSecondary_quantity_description(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(18, variation.getSecondary_quantity_description());
        }
        if (!Intrinsics.e(variation.getPod_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(19, variation.getPod_id());
        }
        int iEncodedSizeWithTag2 = protoAdapter.asRepeated().encodedSizeWithTag(20, variation.getCoupon_less_offers()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(variation.getShort_description(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(21, variation.getShort_description());
        }
        if (variation.getExternal_pharmacy_item()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(22, Boolean.valueOf(variation.getExternal_pharmacy_item()));
        }
        if (variation.getRx_required()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(23, Boolean.valueOf(variation.getRx_required()));
        }
        int iEncodedSizeWithTag3 = protoAdapter.asRepeated().encodedSizeWithTag(26, variation.getAttribute_tags()) + Variation.Media.ADAPTER.asRepeated().encodedSizeWithTag(25, variation.getMedias()) + Variation.VariationTag.ADAPTER.asRepeated().encodedSizeWithTag(24, variation.getVariation_tags()) + iEncodedSizeWithTag2;
        if (variation.getRating() != null) {
            iEncodedSizeWithTag3 += Variation.Rating.ADAPTER.encodedSizeWithTag(27, variation.getRating());
        }
        if (variation.getSla() != null) {
            iEncodedSizeWithTag3 += Sla.ADAPTER.encodedSizeWithTag(28, variation.getSla());
        }
        if (!Intrinsics.e(variation.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            iEncodedSizeWithTag3 += VegClassifier.ADAPTER.encodedSizeWithTag(29, variation.getVeg_classifier());
        }
        if (variation.getEmi_info() != null) {
            iEncodedSizeWithTag3 += Variation.EMIInfo.ADAPTER.encodedSizeWithTag(30, variation.getEmi_info());
        }
        int iEncodedSizeWithTag4 = protoAdapter.asRepeated().encodedSizeWithTag(31, variation.getAi_attribute_tags()) + iEncodedSizeWithTag3;
        if (variation.getIs_wishlisted()) {
            iEncodedSizeWithTag4 += ProtoAdapter.BOOL.encodedSizeWithTag(32, Boolean.valueOf(variation.getIs_wishlisted()));
        }
        int iEncodedSizeWithTag5 = Variation.OfferCallout.ADAPTER.asRepeated().encodedSizeWithTag(33, variation.getOffer_callouts()) + iEncodedSizeWithTag4;
        if (variation.getSteal_deal_info() != null) {
            iEncodedSizeWithTag5 += StealDealInfo.ADAPTER.encodedSizeWithTag(34, variation.getSteal_deal_info());
        }
        int iEncodedSizeWithTag6 = Variation.OfferPanel.ADAPTER.asRepeated().encodedSizeWithTag(35, variation.getOffer_panels()) + iEncodedSizeWithTag5;
        if (!Intrinsics.e(variation.getSuper_category(), "")) {
            iEncodedSizeWithTag6 += protoAdapter.encodedSizeWithTag(36, variation.getSuper_category());
        }
        if (variation.getLoud_callout() != null) {
            iEncodedSizeWithTag6 += Variation.LoudCallout.ADAPTER.encodedSizeWithTag(37, variation.getLoud_callout());
        }
        if (variation.getPrebook_info() != null) {
            iEncodedSizeWithTag6 += Variation.PreBookInfo.ADAPTER.encodedSizeWithTag(38, variation.getPrebook_info());
        }
        if (variation.getIs_switch_item()) {
            iEncodedSizeWithTag6 += ProtoAdapter.BOOL.encodedSizeWithTag(39, Boolean.valueOf(variation.getIs_switch_item()));
        }
        if (variation.getStyle_attributes() != null) {
            iEncodedSizeWithTag6 += Variation.StyleAttributes.ADAPTER.encodedSizeWithTag(40, variation.getStyle_attributes());
        }
        return variation.getKyc_required() ? ProtoAdapter.BOOL.encodedSizeWithTag(41, Boolean.valueOf(variation.getKyc_required())) + iEncodedSizeWithTag6 : iEncodedSizeWithTag6;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Variation variation = (Variation) obj;
        Variation.Price price = variation.getPrice();
        Variation.Price priceRedact = price != null ? Variation.Price.ADAPTER.redact(price) : null;
        Variation.Dimensions dimensions = variation.getDimensions();
        Variation.Dimensions dimensionsRedact = dimensions != null ? Variation.Dimensions.ADAPTER.redact(dimensions) : null;
        Variation.SlotInfo slot_info = variation.getSlot_info();
        Variation.SlotInfo slotInfoRedact = slot_info != null ? Variation.SlotInfo.ADAPTER.redact(slot_info) : null;
        Variation.CartAllowedQuantity cart_allowed_quantity = variation.getCart_allowed_quantity();
        Variation.CartAllowedQuantity cartAllowedQuantityRedact = cart_allowed_quantity != null ? Variation.CartAllowedQuantity.ADAPTER.redact(cart_allowed_quantity) : null;
        Variation.Inventory inventory = variation.getInventory();
        Variation.Inventory inventoryRedact = inventory != null ? Variation.Inventory.ADAPTER.redact(inventory) : null;
        List listM256redactElements = Internal.m256redactElements(variation.getVariation_tags(), Variation.VariationTag.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(variation.getMedias(), Variation.Media.ADAPTER);
        Variation.Rating rating = variation.getRating();
        Variation.Rating ratingRedact = rating != null ? Variation.Rating.ADAPTER.redact(rating) : null;
        Sla sla = variation.getSla();
        Sla slaRedact = sla != null ? Sla.ADAPTER.redact(sla) : null;
        Variation.EMIInfo emi_info = variation.getEmi_info();
        Variation.EMIInfo eMIInfoRedact = emi_info != null ? Variation.EMIInfo.ADAPTER.redact(emi_info) : null;
        List listM256redactElements3 = Internal.m256redactElements(variation.getOffer_callouts(), Variation.OfferCallout.ADAPTER);
        StealDealInfo steal_deal_info = variation.getSteal_deal_info();
        StealDealInfo stealDealInfoRedact = steal_deal_info != null ? StealDealInfo.ADAPTER.redact(steal_deal_info) : null;
        List listM256redactElements4 = Internal.m256redactElements(variation.getOffer_panels(), Variation.OfferPanel.ADAPTER);
        Variation.LoudCallout loud_callout = variation.getLoud_callout();
        Variation.LoudCallout loudCalloutRedact = loud_callout != null ? Variation.LoudCallout.ADAPTER.redact(loud_callout) : null;
        Variation.PreBookInfo prebook_info = variation.getPrebook_info();
        Variation.Price price2 = priceRedact;
        Variation.PreBookInfo preBookInfoRedact = prebook_info != null ? Variation.PreBookInfo.ADAPTER.redact(prebook_info) : null;
        Variation.StyleAttributes style_attributes = variation.getStyle_attributes();
        return Variation.a(variation, price2, dimensionsRedact, slotInfoRedact, cartAllowedQuantityRedact, inventoryRedact, listM256redactElements, listM256redactElements2, ratingRedact, slaRedact, eMIInfoRedact, listM256redactElements3, stealDealInfoRedact, listM256redactElements4, loudCalloutRedact, preBookInfoRedact, style_attributes != null ? Variation.StyleAttributes.ADAPTER.redact(style_attributes) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Variation variation = (Variation) obj;
        reverseProtoWriter.writeBytes(variation.unknownFields());
        if (variation.getKyc_required()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 41, Boolean.valueOf(variation.getKyc_required()));
        }
        if (variation.getStyle_attributes() != null) {
            Variation.StyleAttributes.ADAPTER.encodeWithTag(reverseProtoWriter, 40, variation.getStyle_attributes());
        }
        if (variation.getIs_switch_item()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 39, Boolean.valueOf(variation.getIs_switch_item()));
        }
        if (variation.getPrebook_info() != null) {
            Variation.PreBookInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 38, variation.getPrebook_info());
        }
        if (variation.getLoud_callout() != null) {
            Variation.LoudCallout.ADAPTER.encodeWithTag(reverseProtoWriter, 37, variation.getLoud_callout());
        }
        if (!Intrinsics.e(variation.getSuper_category(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 36, variation.getSuper_category());
        }
        Variation.OfferPanel.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 35, variation.getOffer_panels());
        if (variation.getSteal_deal_info() != null) {
            StealDealInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 34, variation.getSteal_deal_info());
        }
        Variation.OfferCallout.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 33, variation.getOffer_callouts());
        if (variation.getIs_wishlisted()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 32, Boolean.valueOf(variation.getIs_wishlisted()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 31, variation.getAi_attribute_tags());
        if (variation.getEmi_info() != null) {
            Variation.EMIInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 30, variation.getEmi_info());
        }
        if (!Intrinsics.e(variation.getVeg_classifier(), VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE)) {
            VegClassifier.ADAPTER.encodeWithTag(reverseProtoWriter, 29, variation.getVeg_classifier());
        }
        if (variation.getSla() != null) {
            Sla.ADAPTER.encodeWithTag(reverseProtoWriter, 28, variation.getSla());
        }
        if (variation.getRating() != null) {
            Variation.Rating.ADAPTER.encodeWithTag(reverseProtoWriter, 27, variation.getRating());
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 26, variation.getAttribute_tags());
        Variation.Media.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 25, variation.getMedias());
        Variation.VariationTag.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 24, variation.getVariation_tags());
        if (variation.getRx_required()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 23, Boolean.valueOf(variation.getRx_required()));
        }
        if (variation.getExternal_pharmacy_item()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 22, Boolean.valueOf(variation.getExternal_pharmacy_item()));
        }
        if (!Intrinsics.e(variation.getShort_description(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 21, variation.getShort_description());
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 20, variation.getCoupon_less_offers());
        if (!Intrinsics.e(variation.getPod_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 19, variation.getPod_id());
        }
        if (!Intrinsics.e(variation.getSecondary_quantity_description(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 18, variation.getSecondary_quantity_description());
        }
        if (!Intrinsics.e(variation.getSub_category_type(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 17, variation.getSub_category_type());
        }
        if (variation.getVolumetric_weight() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 16, Integer.valueOf(variation.getVolumetric_weight()));
        }
        if (variation.getWeight_in_grams() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 15, Integer.valueOf(variation.getWeight_in_grams()));
        }
        if (variation.getInventory() != null) {
            Variation.Inventory.ADAPTER.encodeWithTag(reverseProtoWriter, 14, variation.getInventory());
        }
        if (variation.getCart_allowed_quantity() != null) {
            Variation.CartAllowedQuantity.ADAPTER.encodeWithTag(reverseProtoWriter, 13, variation.getCart_allowed_quantity());
        }
        if (variation.getSlot_info() != null) {
            Variation.SlotInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 12, variation.getSlot_info());
        }
        if (variation.getDimensions() != null) {
            Variation.Dimensions.ADAPTER.encodeWithTag(reverseProtoWriter, 11, variation.getDimensions());
        }
        if (!Intrinsics.e(variation.getCategory(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 10, variation.getCategory());
        }
        if (variation.getPrice() != null) {
            Variation.Price.ADAPTER.encodeWithTag(reverseProtoWriter, 9, variation.getPrice());
        }
        if (variation.getSuper_saver()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(variation.getSuper_saver()));
        }
        if (variation.getListing_variant()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(variation.getListing_variant()));
        }
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 6, variation.getImage_ids());
        if (!Intrinsics.e(variation.getBrand_name(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, variation.getBrand_name());
        }
        if (!Intrinsics.e(variation.getDisplay_name(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, variation.getDisplay_name());
        }
        if (!Intrinsics.e(variation.getQuantity_description(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, variation.getQuantity_description());
        }
        if (!Intrinsics.e(variation.getSpin_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, variation.getSpin_id());
        }
        if (Intrinsics.e(variation.getSku_id(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, variation.getSku_id());
    }
}
