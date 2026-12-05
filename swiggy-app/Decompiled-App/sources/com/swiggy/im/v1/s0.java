package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GiftCardMessage(iIntValue, zBooleanValue, zBooleanValue2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag == 2) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GiftCardMessage giftCardMessage = (GiftCardMessage) obj;
        if (giftCardMessage.getMax_length() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(giftCardMessage.getMax_length()));
        }
        if (giftCardMessage.getShow_shuffle()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(giftCardMessage.getShow_shuffle()));
        }
        if (giftCardMessage.getIs_optional()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(giftCardMessage.getIs_optional()));
        }
        protoWriter.writeBytes(giftCardMessage.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GiftCardMessage giftCardMessage = (GiftCardMessage) obj;
        int iE = giftCardMessage.unknownFields().e();
        if (giftCardMessage.getMax_length() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(giftCardMessage.getMax_length()));
        }
        if (giftCardMessage.getShow_shuffle()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(giftCardMessage.getShow_shuffle()));
        }
        return giftCardMessage.getIs_optional() ? ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(giftCardMessage.getIs_optional())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return GiftCardMessage.a((GiftCardMessage) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GiftCardMessage giftCardMessage = (GiftCardMessage) obj;
        reverseProtoWriter.writeBytes(giftCardMessage.unknownFields());
        if (giftCardMessage.getIs_optional()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 3, Boolean.valueOf(giftCardMessage.getIs_optional()));
        }
        if (giftCardMessage.getShow_shuffle()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(giftCardMessage.getShow_shuffle()));
        }
        if (giftCardMessage.getMax_length() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(giftCardMessage.getMax_length()));
        }
    }
}
