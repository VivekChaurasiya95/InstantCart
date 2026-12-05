package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class fg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OfferCoupon(textInfoDecode, strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OfferCoupon offerCoupon = (OfferCoupon) obj;
        if (offerCoupon.getCode() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, offerCoupon.getCode());
        }
        if (!Intrinsics.e(offerCoupon.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offerCoupon.getBackground_color());
        }
        if (!Intrinsics.e(offerCoupon.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, offerCoupon.getLogo());
        }
        if (!Intrinsics.e(offerCoupon.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, offerCoupon.getDescription());
        }
        protoWriter.writeBytes(offerCoupon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OfferCoupon offerCoupon = (OfferCoupon) obj;
        int iE = offerCoupon.unknownFields().e();
        if (offerCoupon.getCode() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, offerCoupon.getCode());
        }
        if (!Intrinsics.e(offerCoupon.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offerCoupon.getBackground_color());
        }
        if (!Intrinsics.e(offerCoupon.getLogo(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, offerCoupon.getLogo());
        }
        return !Intrinsics.e(offerCoupon.getDescription(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, offerCoupon.getDescription()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OfferCoupon offerCoupon = (OfferCoupon) obj;
        TextInfo code = offerCoupon.getCode();
        return OfferCoupon.a(offerCoupon, code != null ? TextInfo.ADAPTER.redact(code) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OfferCoupon offerCoupon = (OfferCoupon) obj;
        reverseProtoWriter.writeBytes(offerCoupon.unknownFields());
        if (!Intrinsics.e(offerCoupon.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, offerCoupon.getDescription());
        }
        if (!Intrinsics.e(offerCoupon.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, offerCoupon.getLogo());
        }
        if (!Intrinsics.e(offerCoupon.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offerCoupon.getBackground_color());
        }
        if (offerCoupon.getCode() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offerCoupon.getCode());
        }
    }
}
