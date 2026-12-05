package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class n1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ProductType productTypeDecode = ProductType.PRODUCT_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        Analytics analyticsDecode = null;
        ListingVariantInfo listingVariantInfoDecode = null;
        LinearGradient linearGradientDecode = null;
        Cta ctaDecode = null;
        ItemCustomization itemCustomizationDecode = null;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        while (true) {
            ProductType productType = productTypeDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Item(strDecode6, strDecode7, zBooleanValue, zBooleanValue2, arrayList, arrayList2, strDecode, analyticsDecode, strDecode2, zBooleanValue3, strDecode3, strDecode4, listingVariantInfoDecode, linearGradientDecode, ctaDecode, arrayList3, strDecode5, productType, itemCustomizationDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    productTypeDecode = productType;
                    break;
                case 2:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    productTypeDecode = productType;
                    break;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    productTypeDecode = productType;
                    break;
                case 4:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    productTypeDecode = productType;
                    break;
                case 5:
                    arrayList.add(Variation.ADAPTER.decode(protoReader));
                    productTypeDecode = productType;
                    strDecode6 = strDecode6;
                    strDecode7 = strDecode7;
                    strDecode = strDecode;
                    break;
                case 6:
                    arrayList2.add(Badge.ADAPTER.decode(protoReader));
                    productTypeDecode = productType;
                    strDecode6 = strDecode6;
                    strDecode7 = strDecode7;
                    strDecode = strDecode;
                    break;
                case 7:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    productTypeDecode = productType;
                    break;
                case 8:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    productTypeDecode = productType;
                    break;
                case 9:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    productTypeDecode = productType;
                    break;
                case 10:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    productTypeDecode = productType;
                    break;
                case 11:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    productTypeDecode = productType;
                    break;
                case 12:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    productTypeDecode = productType;
                    break;
                case 13:
                    listingVariantInfoDecode = ListingVariantInfo.ADAPTER.decode(protoReader);
                    productTypeDecode = productType;
                    break;
                case 14:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    productTypeDecode = productType;
                    break;
                case 15:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    productTypeDecode = productType;
                    break;
                case 16:
                    arrayList3.add(Item.CalloutInfo.ADAPTER.decode(protoReader));
                    productTypeDecode = productType;
                    strDecode6 = strDecode6;
                    strDecode7 = strDecode7;
                    strDecode = strDecode;
                    break;
                case 17:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    productTypeDecode = productType;
                    break;
                case 18:
                    try {
                        productTypeDecode = ProductType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        productTypeDecode = productType;
                        strDecode6 = strDecode6;
                        strDecode7 = strDecode7;
                        strDecode = strDecode;
                    }
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    itemCustomizationDecode = ItemCustomization.ADAPTER.decode(protoReader);
                    productTypeDecode = productType;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    productTypeDecode = productType;
                    strDecode6 = strDecode6;
                    strDecode7 = strDecode7;
                    strDecode = strDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Item item = (Item) obj;
        if (!Intrinsics.e(item.getDisplay_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, item.getDisplay_name());
        }
        if (!Intrinsics.e(item.getBrand(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, item.getBrand());
        }
        if (item.getIn_stock()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(item.getIn_stock()));
        }
        if (item.getIs_avail()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(item.getIs_avail()));
        }
        Variation.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, item.getVariations());
        Badge.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, item.getBadges());
        if (!Intrinsics.e(item.getSource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, item.getSource());
        }
        if (item.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 8, item.getAnalytics());
        }
        if (!Intrinsics.e(item.getProduct_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, item.getProduct_id());
        }
        if (item.getShow_quantity()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(item.getShow_quantity()));
        }
        if (!Intrinsics.e(item.getAd_tracking_context(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, item.getAd_tracking_context());
        }
        if (!Intrinsics.e(item.getParent_product_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, item.getParent_product_id());
        }
        if (item.getListing_variant_info() != null) {
            ListingVariantInfo.ADAPTER.encodeWithTag(protoWriter, 13, item.getListing_variant_info());
        }
        if (item.getImage_background() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 14, item.getImage_background());
        }
        if (item.getView_similar_cta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 15, item.getView_similar_cta());
        }
        Item.CalloutInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 16, item.getCallouts());
        if (!Intrinsics.e(item.getOverlay_image_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 17, item.getOverlay_image_text());
        }
        if (!Intrinsics.e(item.getType(), ProductType.PRODUCT_TYPE_INVALID.INSTANCE)) {
            ProductType.ADAPTER.encodeWithTag(protoWriter, 18, item.getType());
        }
        if (item.getItem_customization() != null) {
            ItemCustomization.ADAPTER.encodeWithTag(protoWriter, 19, item.getItem_customization());
        }
        protoWriter.writeBytes(item.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Item item = (Item) obj;
        int iE = item.unknownFields().e();
        if (!Intrinsics.e(item.getDisplay_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, item.getDisplay_name());
        }
        if (!Intrinsics.e(item.getBrand(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, item.getBrand());
        }
        if (item.getIn_stock()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(item.getIn_stock()));
        }
        if (item.getIs_avail()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(item.getIs_avail()));
        }
        int iEncodedSizeWithTag = Badge.ADAPTER.asRepeated().encodedSizeWithTag(6, item.getBadges()) + Variation.ADAPTER.asRepeated().encodedSizeWithTag(5, item.getVariations()) + iE;
        if (!Intrinsics.e(item.getSource(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, item.getSource());
        }
        if (item.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(8, item.getAnalytics());
        }
        if (!Intrinsics.e(item.getProduct_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, item.getProduct_id());
        }
        if (item.getShow_quantity()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(item.getShow_quantity()));
        }
        if (!Intrinsics.e(item.getAd_tracking_context(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(11, item.getAd_tracking_context());
        }
        if (!Intrinsics.e(item.getParent_product_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(12, item.getParent_product_id());
        }
        if (item.getListing_variant_info() != null) {
            iEncodedSizeWithTag += ListingVariantInfo.ADAPTER.encodedSizeWithTag(13, item.getListing_variant_info());
        }
        if (item.getImage_background() != null) {
            iEncodedSizeWithTag += LinearGradient.ADAPTER.encodedSizeWithTag(14, item.getImage_background());
        }
        if (item.getView_similar_cta() != null) {
            iEncodedSizeWithTag += Cta.ADAPTER.encodedSizeWithTag(15, item.getView_similar_cta());
        }
        int iEncodedSizeWithTag2 = Item.CalloutInfo.ADAPTER.asRepeated().encodedSizeWithTag(16, item.getCallouts()) + iEncodedSizeWithTag;
        if (!Intrinsics.e(item.getOverlay_image_text(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(17, item.getOverlay_image_text());
        }
        if (!Intrinsics.e(item.getType(), ProductType.PRODUCT_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += ProductType.ADAPTER.encodedSizeWithTag(18, item.getType());
        }
        return item.getItem_customization() != null ? ItemCustomization.ADAPTER.encodedSizeWithTag(19, item.getItem_customization()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Item item = (Item) obj;
        List listM256redactElements = Internal.m256redactElements(item.getVariations(), Variation.ADAPTER);
        List listM256redactElements2 = Internal.m256redactElements(item.getBadges(), Badge.ADAPTER);
        Analytics analytics = item.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        ListingVariantInfo listing_variant_info = item.getListing_variant_info();
        ListingVariantInfo listingVariantInfoRedact = listing_variant_info != null ? ListingVariantInfo.ADAPTER.redact(listing_variant_info) : null;
        LinearGradient image_background = item.getImage_background();
        LinearGradient linearGradientRedact = image_background != null ? LinearGradient.ADAPTER.redact(image_background) : null;
        Cta view_similar_cta = item.getView_similar_cta();
        Cta ctaRedact = view_similar_cta != null ? Cta.ADAPTER.redact(view_similar_cta) : null;
        List listM256redactElements3 = Internal.m256redactElements(item.getCallouts(), Item.CalloutInfo.ADAPTER);
        ItemCustomization item_customization = item.getItem_customization();
        return Item.a(item, listM256redactElements, listM256redactElements2, analyticsRedact, listingVariantInfoRedact, linearGradientRedact, ctaRedact, listM256redactElements3, item_customization != null ? ItemCustomization.ADAPTER.redact(item_customization) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Item item = (Item) obj;
        reverseProtoWriter.writeBytes(item.unknownFields());
        if (item.getItem_customization() != null) {
            ItemCustomization.ADAPTER.encodeWithTag(reverseProtoWriter, 19, item.getItem_customization());
        }
        if (!Intrinsics.e(item.getType(), ProductType.PRODUCT_TYPE_INVALID.INSTANCE)) {
            ProductType.ADAPTER.encodeWithTag(reverseProtoWriter, 18, item.getType());
        }
        if (!Intrinsics.e(item.getOverlay_image_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, item.getOverlay_image_text());
        }
        Item.CalloutInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 16, item.getCallouts());
        if (item.getView_similar_cta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 15, item.getView_similar_cta());
        }
        if (item.getImage_background() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 14, item.getImage_background());
        }
        if (item.getListing_variant_info() != null) {
            ListingVariantInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 13, item.getListing_variant_info());
        }
        if (!Intrinsics.e(item.getParent_product_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, item.getParent_product_id());
        }
        if (!Intrinsics.e(item.getAd_tracking_context(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, item.getAd_tracking_context());
        }
        if (item.getShow_quantity()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(item.getShow_quantity()));
        }
        if (!Intrinsics.e(item.getProduct_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, item.getProduct_id());
        }
        if (item.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 8, item.getAnalytics());
        }
        if (!Intrinsics.e(item.getSource(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, item.getSource());
        }
        Badge.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 6, item.getBadges());
        Variation.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, item.getVariations());
        if (item.getIs_avail()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(item.getIs_avail()));
        }
        if (item.getIn_stock()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(item.getIn_stock()));
        }
        if (!Intrinsics.e(item.getBrand(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, item.getBrand());
        }
        if (Intrinsics.e(item.getDisplay_name(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, item.getDisplay_name());
    }
}
