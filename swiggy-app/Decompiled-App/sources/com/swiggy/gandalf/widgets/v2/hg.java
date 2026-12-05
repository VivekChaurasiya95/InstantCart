package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.Syntax;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class hg extends ProtoAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f26827a;

    public hg(FieldEncoding fieldEncoding, kotlin.jvm.internal.f fVar, Syntax syntax) {
        super(fieldEncoding, fVar, "type.googleapis.com/swiggy.gandalf.widgets.v2.OfferInfo", syntax, (Object) null, "swiggy/gandalf/widgets/v2/ticket_listing.proto");
        this.f26827a = LazyKt.lazy(new com.swiggy.android.dw.schema.properties.a8(18));
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        OfferTermsAndConditions offerTermsAndConditionsDecode = null;
        OfferDetails offerDetailsDecode = null;
        InventoryDetails inventoryDetailsDecode = null;
        OfferCoupon offerCouponDecode = null;
        Cta ctaDecode = null;
        IncludedItems includedItemsDecode = null;
        Analytics analyticsDecode = null;
        boolean zBooleanValue = false;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str = strDecode6;
            if (iNextTag == -1) {
                return new OfferInfo(strDecode5, str, strDecode7, offerTermsAndConditionsDecode, offerDetailsDecode, inventoryDetailsDecode, offerCouponDecode, ctaDecode, zBooleanValue, strDecode, arrayList, strDecode2, strDecode3, strDecode4, includedItemsDecode, linkedHashMap, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    continue;
                case 3:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    offerTermsAndConditionsDecode = OfferTermsAndConditions.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    offerDetailsDecode = OfferDetails.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    inventoryDetailsDecode = InventoryDetails.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    offerCouponDecode = OfferCoupon.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    ctaDecode = Cta.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 10:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 11:
                    arrayList.add(Tags.ADAPTER.decode(protoReader));
                    break;
                case 12:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 13:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 14:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 15:
                    includedItemsDecode = IncludedItems.ADAPTER.decode(protoReader);
                    break;
                case 16:
                    linkedHashMap.putAll((Map) ((ProtoAdapter) this.f26827a.getF87262a()).decode(protoReader));
                    break;
                case 17:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    strDecode6 = str;
                    continue;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
            strDecode6 = str;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferInfo offerInfo = (OfferInfo) obj;
        if (!Intrinsics.e(offerInfo.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerInfo.getType());
        }
        if (!Intrinsics.e(offerInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerInfo.getTitle());
        }
        if (!Intrinsics.e(offerInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerInfo.getSubtitle());
        }
        if (offerInfo.getTnc() != null) {
            OfferTermsAndConditions.ADAPTER.encodeWithTag(protoWriter, 4, offerInfo.getTnc());
        }
        if (offerInfo.getOffer_details() != null) {
            OfferDetails.ADAPTER.encodeWithTag(protoWriter, 5, offerInfo.getOffer_details());
        }
        if (offerInfo.getInventory_details() != null) {
            InventoryDetails.ADAPTER.encodeWithTag(protoWriter, 6, offerInfo.getInventory_details());
        }
        if (offerInfo.getCoupon() != null) {
            OfferCoupon.ADAPTER.encodeWithTag(protoWriter, 7, offerInfo.getCoupon());
        }
        if (offerInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 8, offerInfo.getCta());
        }
        if (offerInfo.getIs_super()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(offerInfo.getIs_super()));
        }
        if (!Intrinsics.e(offerInfo.getOffer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 10, offerInfo.getOffer_id());
        }
        Tags.ADAPTER.asRepeated().encodeWithTag(protoWriter, 11, offerInfo.getTags());
        if (!Intrinsics.e(offerInfo.getExpiry_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, offerInfo.getExpiry_text());
        }
        if (!Intrinsics.e(offerInfo.getExpiry_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, offerInfo.getExpiry_text_color());
        }
        if (!Intrinsics.e(offerInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, offerInfo.getDescription());
        }
        if (offerInfo.getInclusions() != null) {
            IncludedItems.ADAPTER.encodeWithTag(protoWriter, 15, offerInfo.getInclusions());
        }
        ((ProtoAdapter) this.f26827a.getF87262a()).encodeWithTag(protoWriter, 16, offerInfo.getAvailability());
        if (offerInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 17, offerInfo.getAnalytics());
        }
        protoWriter.writeBytes(offerInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferInfo offerInfo = (OfferInfo) obj;
        int iE = offerInfo.unknownFields().e();
        if (!Intrinsics.e(offerInfo.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerInfo.getType());
        }
        if (!Intrinsics.e(offerInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerInfo.getTitle());
        }
        if (!Intrinsics.e(offerInfo.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, offerInfo.getSubtitle());
        }
        if (offerInfo.getTnc() != null) {
            iE += OfferTermsAndConditions.ADAPTER.encodedSizeWithTag(4, offerInfo.getTnc());
        }
        if (offerInfo.getOffer_details() != null) {
            iE += OfferDetails.ADAPTER.encodedSizeWithTag(5, offerInfo.getOffer_details());
        }
        if (offerInfo.getInventory_details() != null) {
            iE += InventoryDetails.ADAPTER.encodedSizeWithTag(6, offerInfo.getInventory_details());
        }
        if (offerInfo.getCoupon() != null) {
            iE += OfferCoupon.ADAPTER.encodedSizeWithTag(7, offerInfo.getCoupon());
        }
        if (offerInfo.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(8, offerInfo.getCta());
        }
        if (offerInfo.getIs_super()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(offerInfo.getIs_super()));
        }
        if (!Intrinsics.e(offerInfo.getOffer_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(10, offerInfo.getOffer_id());
        }
        int iEncodedSizeWithTag = Tags.ADAPTER.asRepeated().encodedSizeWithTag(11, offerInfo.getTags()) + iE;
        if (!Intrinsics.e(offerInfo.getExpiry_text(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(12, offerInfo.getExpiry_text());
        }
        if (!Intrinsics.e(offerInfo.getExpiry_text_color(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(13, offerInfo.getExpiry_text_color());
        }
        if (!Intrinsics.e(offerInfo.getDescription(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(14, offerInfo.getDescription());
        }
        if (offerInfo.getInclusions() != null) {
            iEncodedSizeWithTag += IncludedItems.ADAPTER.encodedSizeWithTag(15, offerInfo.getInclusions());
        }
        int iEncodedSizeWithTag2 = ((ProtoAdapter) this.f26827a.getF87262a()).encodedSizeWithTag(16, offerInfo.getAvailability()) + iEncodedSizeWithTag;
        return offerInfo.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(17, offerInfo.getAnalytics()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferInfo offerInfo = (OfferInfo) obj;
        OfferTermsAndConditions tnc = offerInfo.getTnc();
        OfferTermsAndConditions offerTermsAndConditionsRedact = tnc != null ? OfferTermsAndConditions.ADAPTER.redact(tnc) : null;
        OfferDetails offer_details = offerInfo.getOffer_details();
        OfferDetails offerDetailsRedact = offer_details != null ? OfferDetails.ADAPTER.redact(offer_details) : null;
        InventoryDetails inventory_details = offerInfo.getInventory_details();
        InventoryDetails inventoryDetailsRedact = inventory_details != null ? InventoryDetails.ADAPTER.redact(inventory_details) : null;
        OfferCoupon coupon = offerInfo.getCoupon();
        OfferCoupon offerCouponRedact = coupon != null ? OfferCoupon.ADAPTER.redact(coupon) : null;
        Cta cta = offerInfo.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        List listM256redactElements = Internal.m256redactElements(offerInfo.getTags(), Tags.ADAPTER);
        IncludedItems inclusions = offerInfo.getInclusions();
        IncludedItems includedItemsRedact = inclusions != null ? IncludedItems.ADAPTER.redact(inclusions) : null;
        Analytics analytics = offerInfo.getAnalytics();
        return OfferInfo.a(offerInfo, offerTermsAndConditionsRedact, offerDetailsRedact, inventoryDetailsRedact, offerCouponRedact, ctaRedact, listM256redactElements, includedItemsRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferInfo offerInfo = (OfferInfo) obj;
        reverseProtoWriter.writeBytes(offerInfo.unknownFields());
        if (offerInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 17, offerInfo.getAnalytics());
        }
        ((ProtoAdapter) this.f26827a.getF87262a()).encodeWithTag(reverseProtoWriter, 16, offerInfo.getAvailability());
        if (offerInfo.getInclusions() != null) {
            IncludedItems.ADAPTER.encodeWithTag(reverseProtoWriter, 15, offerInfo.getInclusions());
        }
        if (!Intrinsics.e(offerInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, offerInfo.getDescription());
        }
        if (!Intrinsics.e(offerInfo.getExpiry_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, offerInfo.getExpiry_text_color());
        }
        if (!Intrinsics.e(offerInfo.getExpiry_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, offerInfo.getExpiry_text());
        }
        Tags.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 11, offerInfo.getTags());
        if (!Intrinsics.e(offerInfo.getOffer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, offerInfo.getOffer_id());
        }
        if (offerInfo.getIs_super()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 9, Boolean.valueOf(offerInfo.getIs_super()));
        }
        if (offerInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 8, offerInfo.getCta());
        }
        if (offerInfo.getCoupon() != null) {
            OfferCoupon.ADAPTER.encodeWithTag(reverseProtoWriter, 7, offerInfo.getCoupon());
        }
        if (offerInfo.getInventory_details() != null) {
            InventoryDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 6, offerInfo.getInventory_details());
        }
        if (offerInfo.getOffer_details() != null) {
            OfferDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 5, offerInfo.getOffer_details());
        }
        if (offerInfo.getTnc() != null) {
            OfferTermsAndConditions.ADAPTER.encodeWithTag(reverseProtoWriter, 4, offerInfo.getTnc());
        }
        if (!Intrinsics.e(offerInfo.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, offerInfo.getSubtitle());
        }
        if (!Intrinsics.e(offerInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offerInfo.getTitle());
        }
        if (Intrinsics.e(offerInfo.getType(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerInfo.getType());
    }
}
