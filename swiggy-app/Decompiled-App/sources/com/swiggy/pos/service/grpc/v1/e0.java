package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RatingInfo(strDecode, strDecode2, strDecode3, strDecode4, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode4 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RatingInfo ratingInfo = (RatingInfo) obj;
        if (!Intrinsics.e(ratingInfo.getCard_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, ratingInfo.getCard_message());
        }
        if (!Intrinsics.e(ratingInfo.getDelivery_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, ratingInfo.getDelivery_time());
        }
        if (!Intrinsics.e(ratingInfo.getOrder_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, ratingInfo.getOrder_status());
        }
        if (!Intrinsics.e(ratingInfo.getRate_delivery(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, ratingInfo.getRate_delivery());
        }
        protoWriter.writeBytes(ratingInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RatingInfo ratingInfo = (RatingInfo) obj;
        int iE = ratingInfo.unknownFields().e();
        if (!Intrinsics.e(ratingInfo.getCard_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, ratingInfo.getCard_message());
        }
        if (!Intrinsics.e(ratingInfo.getDelivery_time(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, ratingInfo.getDelivery_time());
        }
        if (!Intrinsics.e(ratingInfo.getOrder_status(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, ratingInfo.getOrder_status());
        }
        return !Intrinsics.e(ratingInfo.getRate_delivery(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, ratingInfo.getRate_delivery()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RatingInfo.a((RatingInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RatingInfo ratingInfo = (RatingInfo) obj;
        reverseProtoWriter.writeBytes(ratingInfo.unknownFields());
        if (!Intrinsics.e(ratingInfo.getRate_delivery(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, ratingInfo.getRate_delivery());
        }
        if (!Intrinsics.e(ratingInfo.getOrder_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, ratingInfo.getOrder_status());
        }
        if (!Intrinsics.e(ratingInfo.getDelivery_time(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, ratingInfo.getDelivery_time());
        }
        if (Intrinsics.e(ratingInfo.getCard_message(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, ratingInfo.getCard_message());
    }
}
