package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class r4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextMessage textMessageDecode = null;
        TextMessage textMessageDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GeneralCommunication(textMessageDecode, textMessageDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
        GeneralCommunication generalCommunication = (GeneralCommunication) obj;
        if (generalCommunication.getTitle() != null) {
            TextMessage.ADAPTER.encodeWithTag(protoWriter, 1, generalCommunication.getTitle());
        }
        if (generalCommunication.getSub_title() != null) {
            TextMessage.ADAPTER.encodeWithTag(protoWriter, 2, generalCommunication.getSub_title());
        }
        protoWriter.writeBytes(generalCommunication.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GeneralCommunication generalCommunication = (GeneralCommunication) obj;
        int iE = generalCommunication.unknownFields().e();
        if (generalCommunication.getTitle() != null) {
            iE += TextMessage.ADAPTER.encodedSizeWithTag(1, generalCommunication.getTitle());
        }
        return generalCommunication.getSub_title() != null ? TextMessage.ADAPTER.encodedSizeWithTag(2, generalCommunication.getSub_title()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GeneralCommunication generalCommunication = (GeneralCommunication) obj;
        TextMessage title = generalCommunication.getTitle();
        TextMessage textMessageRedact = title != null ? TextMessage.ADAPTER.redact(title) : null;
        TextMessage sub_title = generalCommunication.getSub_title();
        return new GeneralCommunication(textMessageRedact, sub_title != null ? TextMessage.ADAPTER.redact(sub_title) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GeneralCommunication generalCommunication = (GeneralCommunication) obj;
        reverseProtoWriter.writeBytes(generalCommunication.unknownFields());
        if (generalCommunication.getSub_title() != null) {
            TextMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 2, generalCommunication.getSub_title());
        }
        if (generalCommunication.getTitle() != null) {
            TextMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 1, generalCommunication.getTitle());
        }
    }
}
