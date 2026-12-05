package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutOfferCoupon(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode5 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutOfferCoupon dineoutOfferCoupon = (DineoutOfferCoupon) obj;
        if (!Intrinsics.e(dineoutOfferCoupon.getCode(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, dineoutOfferCoupon.getCode());
        }
        if (!Intrinsics.e(dineoutOfferCoupon.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, dineoutOfferCoupon.getText_color());
        }
        if (!Intrinsics.e(dineoutOfferCoupon.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, dineoutOfferCoupon.getBackground_color());
        }
        if (!Intrinsics.e(dineoutOfferCoupon.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, dineoutOfferCoupon.getLogo());
        }
        if (!Intrinsics.e(dineoutOfferCoupon.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, dineoutOfferCoupon.getDescription());
        }
        protoWriter.writeBytes(dineoutOfferCoupon.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutOfferCoupon dineoutOfferCoupon = (DineoutOfferCoupon) obj;
        int iE = dineoutOfferCoupon.unknownFields().e();
        if (!Intrinsics.e(dineoutOfferCoupon.getCode(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, dineoutOfferCoupon.getCode());
        }
        if (!Intrinsics.e(dineoutOfferCoupon.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, dineoutOfferCoupon.getText_color());
        }
        if (!Intrinsics.e(dineoutOfferCoupon.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, dineoutOfferCoupon.getBackground_color());
        }
        if (!Intrinsics.e(dineoutOfferCoupon.getLogo(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, dineoutOfferCoupon.getLogo());
        }
        return !Intrinsics.e(dineoutOfferCoupon.getDescription(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(5, dineoutOfferCoupon.getDescription()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return DineoutOfferCoupon.a((DineoutOfferCoupon) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutOfferCoupon dineoutOfferCoupon = (DineoutOfferCoupon) obj;
        reverseProtoWriter.writeBytes(dineoutOfferCoupon.unknownFields());
        if (!Intrinsics.e(dineoutOfferCoupon.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, dineoutOfferCoupon.getDescription());
        }
        if (!Intrinsics.e(dineoutOfferCoupon.getLogo(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, dineoutOfferCoupon.getLogo());
        }
        if (!Intrinsics.e(dineoutOfferCoupon.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, dineoutOfferCoupon.getBackground_color());
        }
        if (!Intrinsics.e(dineoutOfferCoupon.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, dineoutOfferCoupon.getText_color());
        }
        if (Intrinsics.e(dineoutOfferCoupon.getCode(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, dineoutOfferCoupon.getCode());
    }
}
