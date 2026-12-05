package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.FontName;
import com.swiggy.gandalf.widgets.v2.TermsAndConditions;
import j$.time.Instant;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class z7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        FontName fontNameDecode = FontName.FONT_NAME_INVALID.INSTANCE;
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
        Instant instantDecode = null;
        TermsAndConditions termsAndConditionsDecode = null;
        Analytics analyticsDecode = null;
        boolean zBooleanValue = false;
        String strDecode16 = strDecode15;
        String strDecode17 = strDecode16;
        while (true) {
            FontName fontName = fontNameDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferInfo(strDecode16, strDecode17, strDecode, strDecode2, strDecode3, arrayList, instantDecode, strDecode4, strDecode5, strDecode6, strDecode7, strDecode8, strDecode9, strDecode10, strDecode11, strDecode12, strDecode13, zBooleanValue, termsAndConditionsDecode, analyticsDecode, strDecode14, strDecode15, fontName, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode16 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 2:
                    strDecode17 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 6:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    fontNameDecode = fontName;
                    strDecode16 = strDecode16;
                    strDecode17 = strDecode17;
                    strDecode = strDecode;
                    break;
                case 7:
                    instantDecode = ProtoAdapter.INSTANT.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 9:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 10:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 11:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 12:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 13:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 14:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 15:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 16:
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 17:
                    strDecode13 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 18:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    fontNameDecode = fontName;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    termsAndConditionsDecode = TermsAndConditions.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 20:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 21:
                    strDecode14 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 22:
                    strDecode15 = ProtoAdapter.STRING.decode(protoReader);
                    fontNameDecode = fontName;
                    break;
                case 23:
                    try {
                        fontNameDecode = FontName.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        fontNameDecode = fontName;
                        strDecode16 = strDecode16;
                        strDecode17 = strDecode17;
                        strDecode = strDecode;
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    fontNameDecode = fontName;
                    strDecode16 = strDecode16;
                    strDecode17 = strDecode17;
                    strDecode = strDecode;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferInfo offerInfo = (OfferInfo) obj;
        reverseProtoWriter.writeBytes(offerInfo.unknownFields());
        if (!Intrinsics.e(offerInfo.getHeader_font(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(reverseProtoWriter, 23, offerInfo.getHeader_font());
        }
        if (!Intrinsics.e(offerInfo.getHeader_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 22, offerInfo.getHeader_color());
        }
        if (!Intrinsics.e(offerInfo.getPrimary_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 21, offerInfo.getPrimary_description());
        }
        if (offerInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 20, offerInfo.getAnalytics());
        }
        if (offerInfo.getTnc() != null) {
            TermsAndConditions.ADAPTER.encodeWithTag(reverseProtoWriter, 19, offerInfo.getTnc());
        }
        if (offerInfo.getShow_expiry_timer()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 18, Boolean.valueOf(offerInfo.getShow_expiry_timer()));
        }
        if (!Intrinsics.e(offerInfo.getDescription_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, offerInfo.getDescription_text_color());
        }
        if (!Intrinsics.e(offerInfo.getSecondary_discount_callout(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, offerInfo.getSecondary_discount_callout());
        }
        if (!Intrinsics.e(offerInfo.getOffer_logo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 15, offerInfo.getOffer_logo());
        }
        if (!Intrinsics.e(offerInfo.getExpiry_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, offerInfo.getExpiry_color());
        }
        if (!Intrinsics.e(offerInfo.getExpiry_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, offerInfo.getExpiry_text());
        }
        if (!Intrinsics.e(offerInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, offerInfo.getImage_id());
        }
        if (!Intrinsics.e(offerInfo.getRest_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, offerInfo.getRest_id());
        }
        if (!Intrinsics.e(offerInfo.getOffer_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 10, offerInfo.getOffer_type());
        }
        if (!Intrinsics.e(offerInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, offerInfo.getDescription());
        }
        if (!Intrinsics.e(offerInfo.getCoupon_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, offerInfo.getCoupon_code());
        }
        if (offerInfo.getExpiry_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(reverseProtoWriter, 7, offerInfo.getExpiry_time());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 6, offerInfo.getOffer_ids());
        if (!Intrinsics.e(offerInfo.getLogo_bottom(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, offerInfo.getLogo_bottom());
        }
        if (!Intrinsics.e(offerInfo.getLogo_top(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, offerInfo.getLogo_top());
        }
        if (!Intrinsics.e(offerInfo.getOffer_tag_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, offerInfo.getOffer_tag_color());
        }
        if (!Intrinsics.e(offerInfo.getOffer_tag(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, offerInfo.getOffer_tag());
        }
        if (Intrinsics.e(offerInfo.getHeader_(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, offerInfo.getHeader_());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferInfo offerInfo = (OfferInfo) obj;
        int iE = offerInfo.unknownFields().e();
        if (!Intrinsics.e(offerInfo.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerInfo.getHeader_());
        }
        if (!Intrinsics.e(offerInfo.getOffer_tag(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerInfo.getOffer_tag());
        }
        if (!Intrinsics.e(offerInfo.getOffer_tag_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, offerInfo.getOffer_tag_color());
        }
        if (!Intrinsics.e(offerInfo.getLogo_top(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, offerInfo.getLogo_top());
        }
        if (!Intrinsics.e(offerInfo.getLogo_bottom(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, offerInfo.getLogo_bottom());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(6, offerInfo.getOffer_ids()) + iE;
        if (offerInfo.getExpiry_time() != null) {
            iEncodedSizeWithTag += ProtoAdapter.INSTANT.encodedSizeWithTag(7, offerInfo.getExpiry_time());
        }
        if (!Intrinsics.e(offerInfo.getCoupon_code(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(8, offerInfo.getCoupon_code());
        }
        if (!Intrinsics.e(offerInfo.getDescription(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(9, offerInfo.getDescription());
        }
        if (!Intrinsics.e(offerInfo.getOffer_type(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(10, offerInfo.getOffer_type());
        }
        if (!Intrinsics.e(offerInfo.getRest_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(11, offerInfo.getRest_id());
        }
        if (!Intrinsics.e(offerInfo.getImage_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(12, offerInfo.getImage_id());
        }
        if (!Intrinsics.e(offerInfo.getExpiry_text(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(13, offerInfo.getExpiry_text());
        }
        if (!Intrinsics.e(offerInfo.getExpiry_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(14, offerInfo.getExpiry_color());
        }
        if (!Intrinsics.e(offerInfo.getOffer_logo(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(15, offerInfo.getOffer_logo());
        }
        if (!Intrinsics.e(offerInfo.getSecondary_discount_callout(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(16, offerInfo.getSecondary_discount_callout());
        }
        if (!Intrinsics.e(offerInfo.getDescription_text_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(17, offerInfo.getDescription_text_color());
        }
        if (offerInfo.getShow_expiry_timer()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(18, Boolean.valueOf(offerInfo.getShow_expiry_timer()));
        }
        if (offerInfo.getTnc() != null) {
            iEncodedSizeWithTag += TermsAndConditions.ADAPTER.encodedSizeWithTag(19, offerInfo.getTnc());
        }
        if (offerInfo.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(20, offerInfo.getAnalytics());
        }
        if (!Intrinsics.e(offerInfo.getPrimary_description(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(21, offerInfo.getPrimary_description());
        }
        if (!Intrinsics.e(offerInfo.getHeader_color(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(22, offerInfo.getHeader_color());
        }
        return !Intrinsics.e(offerInfo.getHeader_font(), FontName.FONT_NAME_INVALID.INSTANCE) ? FontName.ADAPTER.encodedSizeWithTag(23, offerInfo.getHeader_font()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferInfo offerInfo = (OfferInfo) obj;
        Instant expiry_time = offerInfo.getExpiry_time();
        Instant instantRedact = expiry_time != null ? ProtoAdapter.INSTANT.redact(expiry_time) : null;
        TermsAndConditions tnc = offerInfo.getTnc();
        TermsAndConditions termsAndConditionsRedact = tnc != null ? TermsAndConditions.ADAPTER.redact(tnc) : null;
        Analytics analytics = offerInfo.getAnalytics();
        return OfferInfo.a(offerInfo, instantRedact, termsAndConditionsRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferInfo offerInfo = (OfferInfo) obj;
        if (!Intrinsics.e(offerInfo.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerInfo.getHeader_());
        }
        if (!Intrinsics.e(offerInfo.getOffer_tag(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerInfo.getOffer_tag());
        }
        if (!Intrinsics.e(offerInfo.getOffer_tag_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerInfo.getOffer_tag_color());
        }
        if (!Intrinsics.e(offerInfo.getLogo_top(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offerInfo.getLogo_top());
        }
        if (!Intrinsics.e(offerInfo.getLogo_bottom(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, offerInfo.getLogo_bottom());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, offerInfo.getOffer_ids());
        if (offerInfo.getExpiry_time() != null) {
            ProtoAdapter.INSTANT.encodeWithTag(protoWriter, 7, offerInfo.getExpiry_time());
        }
        if (!Intrinsics.e(offerInfo.getCoupon_code(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 8, offerInfo.getCoupon_code());
        }
        if (!Intrinsics.e(offerInfo.getDescription(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 9, offerInfo.getDescription());
        }
        if (!Intrinsics.e(offerInfo.getOffer_type(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 10, offerInfo.getOffer_type());
        }
        if (!Intrinsics.e(offerInfo.getRest_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 11, offerInfo.getRest_id());
        }
        if (!Intrinsics.e(offerInfo.getImage_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 12, offerInfo.getImage_id());
        }
        if (!Intrinsics.e(offerInfo.getExpiry_text(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 13, offerInfo.getExpiry_text());
        }
        if (!Intrinsics.e(offerInfo.getExpiry_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 14, offerInfo.getExpiry_color());
        }
        if (!Intrinsics.e(offerInfo.getOffer_logo(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 15, offerInfo.getOffer_logo());
        }
        if (!Intrinsics.e(offerInfo.getSecondary_discount_callout(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 16, offerInfo.getSecondary_discount_callout());
        }
        if (!Intrinsics.e(offerInfo.getDescription_text_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 17, offerInfo.getDescription_text_color());
        }
        if (offerInfo.getShow_expiry_timer()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 18, Boolean.valueOf(offerInfo.getShow_expiry_timer()));
        }
        if (offerInfo.getTnc() != null) {
            TermsAndConditions.ADAPTER.encodeWithTag(protoWriter, 19, offerInfo.getTnc());
        }
        if (offerInfo.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 20, offerInfo.getAnalytics());
        }
        if (!Intrinsics.e(offerInfo.getPrimary_description(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 21, offerInfo.getPrimary_description());
        }
        if (!Intrinsics.e(offerInfo.getHeader_color(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 22, offerInfo.getHeader_color());
        }
        if (!Intrinsics.e(offerInfo.getHeader_font(), FontName.FONT_NAME_INVALID.INSTANCE)) {
            FontName.ADAPTER.encodeWithTag(protoWriter, 23, offerInfo.getHeader_font());
        }
        protoWriter.writeBytes(offerInfo.unknownFields());
    }
}
