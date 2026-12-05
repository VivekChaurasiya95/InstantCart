package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ThankYouCard(strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ThankYouCard thankYouCard = (ThankYouCard) obj;
        if (!Intrinsics.e(thankYouCard.getLottie_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, thankYouCard.getLottie_id());
        }
        if (!Intrinsics.e(thankYouCard.getHead_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, thankYouCard.getHead_message());
        }
        if (!Intrinsics.e(thankYouCard.getLong_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, thankYouCard.getLong_message());
        }
        protoWriter.writeBytes(thankYouCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ThankYouCard thankYouCard = (ThankYouCard) obj;
        int iE = thankYouCard.unknownFields().e();
        if (!Intrinsics.e(thankYouCard.getLottie_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, thankYouCard.getLottie_id());
        }
        if (!Intrinsics.e(thankYouCard.getHead_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, thankYouCard.getHead_message());
        }
        return !Intrinsics.e(thankYouCard.getLong_message(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(3, thankYouCard.getLong_message()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ThankYouCard.a((ThankYouCard) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ThankYouCard thankYouCard = (ThankYouCard) obj;
        reverseProtoWriter.writeBytes(thankYouCard.unknownFields());
        if (!Intrinsics.e(thankYouCard.getLong_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, thankYouCard.getLong_message());
        }
        if (!Intrinsics.e(thankYouCard.getHead_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, thankYouCard.getHead_message());
        }
        if (Intrinsics.e(thankYouCard.getLottie_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, thankYouCard.getLottie_id());
    }
}
