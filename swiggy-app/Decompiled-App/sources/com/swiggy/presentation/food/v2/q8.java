package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextMessage textMessageDecode = null;
        TextMessage textMessageDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new PopUpMessage(textMessageDecode, textMessageDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textMessageDecode = TextMessage.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                textMessageDecode2 = TextMessage.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PopUpMessage popUpMessage = (PopUpMessage) obj;
        if (popUpMessage.getPrimary_message() != null) {
            TextMessage.ADAPTER.encodeWithTag(protoWriter, 1, popUpMessage.getPrimary_message());
        }
        if (popUpMessage.getSecondary_message() != null) {
            TextMessage.ADAPTER.encodeWithTag(protoWriter, 2, popUpMessage.getSecondary_message());
        }
        protoWriter.writeBytes(popUpMessage.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PopUpMessage popUpMessage = (PopUpMessage) obj;
        int iE = popUpMessage.unknownFields().e();
        if (popUpMessage.getPrimary_message() != null) {
            iE += TextMessage.ADAPTER.encodedSizeWithTag(1, popUpMessage.getPrimary_message());
        }
        return popUpMessage.getSecondary_message() != null ? TextMessage.ADAPTER.encodedSizeWithTag(2, popUpMessage.getSecondary_message()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PopUpMessage popUpMessage = (PopUpMessage) obj;
        TextMessage primary_message = popUpMessage.getPrimary_message();
        TextMessage textMessageRedact = primary_message != null ? TextMessage.ADAPTER.redact(primary_message) : null;
        TextMessage secondary_message = popUpMessage.getSecondary_message();
        return new PopUpMessage(textMessageRedact, secondary_message != null ? TextMessage.ADAPTER.redact(secondary_message) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PopUpMessage popUpMessage = (PopUpMessage) obj;
        reverseProtoWriter.writeBytes(popUpMessage.unknownFields());
        if (popUpMessage.getSecondary_message() != null) {
            TextMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 2, popUpMessage.getSecondary_message());
        }
        if (popUpMessage.getPrimary_message() != null) {
            TextMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 1, popUpMessage.getPrimary_message());
        }
    }
}
