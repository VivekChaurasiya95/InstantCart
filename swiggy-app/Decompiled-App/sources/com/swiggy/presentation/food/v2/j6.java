package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class j6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        long jLongValue = 0;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LootMetaInfo.Offer(strDecode, jLongValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LootMetaInfo.Offer offer = (LootMetaInfo.Offer) obj;
        if (!Intrinsics.e(offer.getCallout(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, offer.getCallout());
        }
        if (offer.getBooking_end_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(offer.getBooking_end_time()));
        }
        protoWriter.writeBytes(offer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LootMetaInfo.Offer offer = (LootMetaInfo.Offer) obj;
        int iE = offer.unknownFields().e();
        if (!Intrinsics.e(offer.getCallout(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, offer.getCallout());
        }
        return offer.getBooking_end_time() != 0 ? ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(offer.getBooking_end_time())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return LootMetaInfo.Offer.a((LootMetaInfo.Offer) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LootMetaInfo.Offer offer = (LootMetaInfo.Offer) obj;
        reverseProtoWriter.writeBytes(offer.unknownFields());
        if (offer.getBooking_end_time() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(offer.getBooking_end_time()));
        }
        if (Intrinsics.e(offer.getCallout(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, offer.getCallout());
    }
}
