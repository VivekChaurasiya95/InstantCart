package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        int iIntValue = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        InlineImage inlineImageDecode = null;
        InlineImage inlineImageDecode2 = null;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferNudgePresentationInfo(strDecode, strDecode3, iIntValue, zBooleanValue, zBooleanValue2, inlineImageDecode, inlineImageDecode2, strDecode4, strDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 4:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 5:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    inlineImageDecode = InlineImage.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    inlineImageDecode2 = InlineImage.ADAPTER.decode(protoReader);
                    break;
                case 8:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferNudgePresentationInfo offerNudgePresentationInfo = (OfferNudgePresentationInfo) obj;
        if (!Intrinsics.e(offerNudgePresentationInfo.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offerNudgePresentationInfo.getHeader_());
        }
        if (!Intrinsics.e(offerNudgePresentationInfo.getSubheader(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerNudgePresentationInfo.getSubheader());
        }
        if (offerNudgePresentationInfo.getProgress() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(offerNudgePresentationInfo.getProgress()));
        }
        if (offerNudgePresentationInfo.getShow_unlock_animation()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(offerNudgePresentationInfo.getShow_unlock_animation()));
        }
        if (offerNudgePresentationInfo.getIs_coupon_unlocked()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(offerNudgePresentationInfo.getIs_coupon_unlocked()));
        }
        if (offerNudgePresentationInfo.getHeader_image() != null) {
            InlineImage.ADAPTER.encodeWithTag(protoWriter, 6, offerNudgePresentationInfo.getHeader_image());
        }
        if (offerNudgePresentationInfo.getSubheader_image() != null) {
            InlineImage.ADAPTER.encodeWithTag(protoWriter, 7, offerNudgePresentationInfo.getSubheader_image());
        }
        if (!Intrinsics.e(offerNudgePresentationInfo.getUnlock_lottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, offerNudgePresentationInfo.getUnlock_lottie());
        }
        if (!Intrinsics.e(offerNudgePresentationInfo.getUnlock_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, offerNudgePresentationInfo.getUnlock_image());
        }
        protoWriter.writeBytes(offerNudgePresentationInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferNudgePresentationInfo offerNudgePresentationInfo = (OfferNudgePresentationInfo) obj;
        int iE = offerNudgePresentationInfo.unknownFields().e();
        if (!Intrinsics.e(offerNudgePresentationInfo.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offerNudgePresentationInfo.getHeader_());
        }
        if (!Intrinsics.e(offerNudgePresentationInfo.getSubheader(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerNudgePresentationInfo.getSubheader());
        }
        if (offerNudgePresentationInfo.getProgress() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(offerNudgePresentationInfo.getProgress()));
        }
        if (offerNudgePresentationInfo.getShow_unlock_animation()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(offerNudgePresentationInfo.getShow_unlock_animation()));
        }
        if (offerNudgePresentationInfo.getIs_coupon_unlocked()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(offerNudgePresentationInfo.getIs_coupon_unlocked()));
        }
        if (offerNudgePresentationInfo.getHeader_image() != null) {
            iE += InlineImage.ADAPTER.encodedSizeWithTag(6, offerNudgePresentationInfo.getHeader_image());
        }
        if (offerNudgePresentationInfo.getSubheader_image() != null) {
            iE += InlineImage.ADAPTER.encodedSizeWithTag(7, offerNudgePresentationInfo.getSubheader_image());
        }
        if (!Intrinsics.e(offerNudgePresentationInfo.getUnlock_lottie(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, offerNudgePresentationInfo.getUnlock_lottie());
        }
        return !Intrinsics.e(offerNudgePresentationInfo.getUnlock_image(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(9, offerNudgePresentationInfo.getUnlock_image()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferNudgePresentationInfo offerNudgePresentationInfo = (OfferNudgePresentationInfo) obj;
        InlineImage header_image = offerNudgePresentationInfo.getHeader_image();
        InlineImage inlineImageRedact = header_image != null ? InlineImage.ADAPTER.redact(header_image) : null;
        InlineImage subheader_image = offerNudgePresentationInfo.getSubheader_image();
        return OfferNudgePresentationInfo.a(offerNudgePresentationInfo, inlineImageRedact, subheader_image != null ? InlineImage.ADAPTER.redact(subheader_image) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferNudgePresentationInfo offerNudgePresentationInfo = (OfferNudgePresentationInfo) obj;
        reverseProtoWriter.writeBytes(offerNudgePresentationInfo.unknownFields());
        if (!Intrinsics.e(offerNudgePresentationInfo.getUnlock_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, offerNudgePresentationInfo.getUnlock_image());
        }
        if (!Intrinsics.e(offerNudgePresentationInfo.getUnlock_lottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, offerNudgePresentationInfo.getUnlock_lottie());
        }
        if (offerNudgePresentationInfo.getSubheader_image() != null) {
            InlineImage.ADAPTER.encodeWithTag(reverseProtoWriter, 7, offerNudgePresentationInfo.getSubheader_image());
        }
        if (offerNudgePresentationInfo.getHeader_image() != null) {
            InlineImage.ADAPTER.encodeWithTag(reverseProtoWriter, 6, offerNudgePresentationInfo.getHeader_image());
        }
        if (offerNudgePresentationInfo.getIs_coupon_unlocked()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(offerNudgePresentationInfo.getIs_coupon_unlocked()));
        }
        if (offerNudgePresentationInfo.getShow_unlock_animation()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(offerNudgePresentationInfo.getShow_unlock_animation()));
        }
        if (offerNudgePresentationInfo.getProgress() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(offerNudgePresentationInfo.getProgress()));
        }
        if (!Intrinsics.e(offerNudgePresentationInfo.getSubheader(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offerNudgePresentationInfo.getSubheader());
        }
        if (Intrinsics.e(offerNudgePresentationInfo.getHeader_(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offerNudgePresentationInfo.getHeader_());
    }
}
