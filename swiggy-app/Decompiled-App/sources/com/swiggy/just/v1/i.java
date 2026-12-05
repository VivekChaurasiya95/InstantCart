package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.LinearGradient;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002e. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        Analytics analyticsDecode = null;
        ListingVariantInfo listingVariantInfoDecode = null;
        LinearGradient linearGradientDecode = null;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode6;
            if (iNextTag == -1) {
                return new Item(str, str2, zBooleanValue, zBooleanValue2, arrayList, arrayList2, strDecode7, analyticsDecode, strDecode2, zBooleanValue3, strDecode3, strDecode4, listingVariantInfoDecode, strDecode5, linearGradientDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode6 = str2;
                    break;
                case 2:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 3:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 4:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 5:
                    arrayList.add(Variation.ADAPTER.decode(protoReader));
                    strDecode = str;
                    strDecode6 = str2;
                    break;
                case 6:
                    arrayList2.add(Badge.ADAPTER.decode(protoReader));
                    strDecode = str;
                    strDecode6 = str2;
                    break;
                case 7:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 8:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 9:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 10:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 11:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 12:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 13:
                    listingVariantInfoDecode = ListingVariantInfo.ADAPTER.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 14:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                case 15:
                    linearGradientDecode = LinearGradient.ADAPTER.decode(protoReader);
                    strDecode6 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode6 = str2;
                    break;
            }
            str = strDecode;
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
        if (!Intrinsics.e(item.getVernacular_product_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, item.getVernacular_product_name());
        }
        if (item.getImage_background() != null) {
            LinearGradient.ADAPTER.encodeWithTag(protoWriter, 15, item.getImage_background());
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
        if (!Intrinsics.e(item.getVernacular_product_name(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(14, item.getVernacular_product_name());
        }
        return item.getImage_background() != null ? LinearGradient.ADAPTER.encodedSizeWithTag(15, item.getImage_background()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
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
        return Item.a(item, listM256redactElements, listM256redactElements2, analyticsRedact, listingVariantInfoRedact, image_background != null ? LinearGradient.ADAPTER.redact(image_background) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Item item = (Item) obj;
        reverseProtoWriter.writeBytes(item.unknownFields());
        if (item.getImage_background() != null) {
            LinearGradient.ADAPTER.encodeWithTag(reverseProtoWriter, 15, item.getImage_background());
        }
        if (!Intrinsics.e(item.getVernacular_product_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, item.getVernacular_product_name());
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
