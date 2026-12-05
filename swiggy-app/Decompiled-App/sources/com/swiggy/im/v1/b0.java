package com.swiggy.im.v1;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0034. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        String strDecode8 = strDecode7;
        boolean zBooleanValue = false;
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = 0.0d;
        double dDoubleValue3 = 0.0d;
        Discount.Nudge nudgeDecode = null;
        Discount.InclusiveOfferTag inclusiveOfferTagDecode = null;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        String strDecode11 = strDecode10;
        String strDecode12 = strDecode11;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode9;
            if (iNextTag == -1) {
                return new Discount(str, str2, strDecode10, strDecode11, strDecode12, strDecode2, arrayList, strDecode3, zBooleanValue, dDoubleValue, strDecode4, strDecode5, dDoubleValue2, dDoubleValue3, nudgeDecode, strDecode6, strDecode7, strDecode8, inclusiveOfferTagDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    break;
                case 2:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 3:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 4:
                    strDecode11 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 5:
                    strDecode12 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 7:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    strDecode = str;
                    strDecode9 = str2;
                    break;
                case 8:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 9:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 10:
                    dDoubleValue = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 11:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 12:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 13:
                    dDoubleValue2 = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 14:
                    dDoubleValue3 = ProtoAdapter.DOUBLE.decode(protoReader).doubleValue();
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 15:
                    nudgeDecode = Discount.Nudge.ADAPTER.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 16:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 17:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case 18:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    inclusiveOfferTagDecode = Discount.InclusiveOfferTag.ADAPTER.decode(protoReader);
                    strDecode9 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode9 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Discount discount = (Discount) obj;
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (!Intrinsics.e(discount.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, discount.getDescription());
        }
        if (!Intrinsics.e(discount.getShort_description(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, discount.getShort_description());
        }
        if (!Intrinsics.e(discount.getDiscount_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, discount.getDiscount_type());
        }
        if (!Intrinsics.e(discount.getLogo_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, discount.getLogo_id());
        }
        if (!Intrinsics.e(discount.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, discount.getTitle());
        }
        if (!Intrinsics.e(discount.getSub_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, discount.getSub_title());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 7, discount.getTnc());
        if (!Intrinsics.e(discount.getCoupon_code(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 8, discount.getCoupon_code());
        }
        if (discount.getSuper_offer()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(discount.getSuper_offer()));
        }
        if (!Double.valueOf(discount.getDiscount_cap()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 10, Double.valueOf(discount.getDiscount_cap()));
        }
        if (!Intrinsics.e(discount.getValid_till(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 11, discount.getValid_till());
        }
        if (!Intrinsics.e(discount.getOffer_id(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 12, discount.getOffer_id());
        }
        if (!Double.valueOf(discount.getMinimum_order_value()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 13, Double.valueOf(discount.getMinimum_order_value()));
        }
        if (!Double.valueOf(discount.getDiscount_value()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 14, Double.valueOf(discount.getDiscount_value()));
        }
        if (discount.getNudge() != null) {
            Discount.Nudge.ADAPTER.encodeWithTag(protoWriter, 15, discount.getNudge());
        }
        if (!Intrinsics.e(discount.getPrev_mov_text(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 16, discount.getPrev_mov_text());
        }
        if (!Intrinsics.e(discount.getPost_mov_text(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 17, discount.getPost_mov_text());
        }
        if (!Intrinsics.e(discount.getDiscount_on_type(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 18, discount.getDiscount_on_type());
        }
        if (discount.getInclusive_offer_tag() != null) {
            Discount.InclusiveOfferTag.ADAPTER.encodeWithTag(protoWriter, 19, discount.getInclusive_offer_tag());
        }
        protoWriter.writeBytes(discount.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Discount discount = (Discount) obj;
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        int iE = discount.unknownFields().e();
        if (!Intrinsics.e(discount.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, discount.getDescription());
        }
        if (!Intrinsics.e(discount.getShort_description(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, discount.getShort_description());
        }
        if (!Intrinsics.e(discount.getDiscount_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, discount.getDiscount_type());
        }
        if (!Intrinsics.e(discount.getLogo_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, discount.getLogo_id());
        }
        if (!Intrinsics.e(discount.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, discount.getTitle());
        }
        if (!Intrinsics.e(discount.getSub_title(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, discount.getSub_title());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(7, discount.getTnc()) + iE;
        if (!Intrinsics.e(discount.getCoupon_code(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(8, discount.getCoupon_code());
        }
        if (discount.getSuper_offer()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(discount.getSuper_offer()));
        }
        if (!Double.valueOf(discount.getDiscount_cap()).equals(dValueOf)) {
            iEncodedSizeWithTag += ProtoAdapter.DOUBLE.encodedSizeWithTag(10, Double.valueOf(discount.getDiscount_cap()));
        }
        if (!Intrinsics.e(discount.getValid_till(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(11, discount.getValid_till());
        }
        if (!Intrinsics.e(discount.getOffer_id(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(12, discount.getOffer_id());
        }
        if (!Double.valueOf(discount.getMinimum_order_value()).equals(dValueOf)) {
            iEncodedSizeWithTag += ProtoAdapter.DOUBLE.encodedSizeWithTag(13, Double.valueOf(discount.getMinimum_order_value()));
        }
        if (!Double.valueOf(discount.getDiscount_value()).equals(dValueOf)) {
            iEncodedSizeWithTag += ProtoAdapter.DOUBLE.encodedSizeWithTag(14, Double.valueOf(discount.getDiscount_value()));
        }
        if (discount.getNudge() != null) {
            iEncodedSizeWithTag += Discount.Nudge.ADAPTER.encodedSizeWithTag(15, discount.getNudge());
        }
        if (!Intrinsics.e(discount.getPrev_mov_text(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(16, discount.getPrev_mov_text());
        }
        if (!Intrinsics.e(discount.getPost_mov_text(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(17, discount.getPost_mov_text());
        }
        if (!Intrinsics.e(discount.getDiscount_on_type(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(18, discount.getDiscount_on_type());
        }
        return discount.getInclusive_offer_tag() != null ? Discount.InclusiveOfferTag.ADAPTER.encodedSizeWithTag(19, discount.getInclusive_offer_tag()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Discount discount = (Discount) obj;
        Discount.Nudge nudge = discount.getNudge();
        Discount.Nudge nudgeRedact = nudge != null ? Discount.Nudge.ADAPTER.redact(nudge) : null;
        Discount.InclusiveOfferTag inclusive_offer_tag = discount.getInclusive_offer_tag();
        return Discount.a(discount, nudgeRedact, inclusive_offer_tag != null ? Discount.InclusiveOfferTag.ADAPTER.redact(inclusive_offer_tag) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Discount discount = (Discount) obj;
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        reverseProtoWriter.writeBytes(discount.unknownFields());
        if (discount.getInclusive_offer_tag() != null) {
            Discount.InclusiveOfferTag.ADAPTER.encodeWithTag(reverseProtoWriter, 19, discount.getInclusive_offer_tag());
        }
        if (!Intrinsics.e(discount.getDiscount_on_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 18, discount.getDiscount_on_type());
        }
        if (!Intrinsics.e(discount.getPost_mov_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 17, discount.getPost_mov_text());
        }
        if (!Intrinsics.e(discount.getPrev_mov_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, discount.getPrev_mov_text());
        }
        if (discount.getNudge() != null) {
            Discount.Nudge.ADAPTER.encodeWithTag(reverseProtoWriter, 15, discount.getNudge());
        }
        if (!Double.valueOf(discount.getDiscount_value()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 14, Double.valueOf(discount.getDiscount_value()));
        }
        if (!Double.valueOf(discount.getMinimum_order_value()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 13, Double.valueOf(discount.getMinimum_order_value()));
        }
        if (!Intrinsics.e(discount.getOffer_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, discount.getOffer_id());
        }
        if (!Intrinsics.e(discount.getValid_till(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, discount.getValid_till());
        }
        if (!Double.valueOf(discount.getDiscount_cap()).equals(dValueOf)) {
            ProtoAdapter.DOUBLE.encodeWithTag(reverseProtoWriter, 10, Double.valueOf(discount.getDiscount_cap()));
        }
        if (discount.getSuper_offer()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 9, Boolean.valueOf(discount.getSuper_offer()));
        }
        if (!Intrinsics.e(discount.getCoupon_code(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, discount.getCoupon_code());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 7, discount.getTnc());
        if (!Intrinsics.e(discount.getSub_title(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, discount.getSub_title());
        }
        if (!Intrinsics.e(discount.getTitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, discount.getTitle());
        }
        if (!Intrinsics.e(discount.getLogo_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, discount.getLogo_id());
        }
        if (!Intrinsics.e(discount.getDiscount_type(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, discount.getDiscount_type());
        }
        if (!Intrinsics.e(discount.getShort_description(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, discount.getShort_description());
        }
        if (Intrinsics.e(discount.getDescription(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, discount.getDescription());
    }
}
