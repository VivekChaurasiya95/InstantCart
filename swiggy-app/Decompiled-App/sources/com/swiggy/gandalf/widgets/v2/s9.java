package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class s9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Card cardDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GroupingInfo(cardDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                cardDecode = Card.ADAPTER.decode(protoReader);
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GroupingInfo groupingInfo = (GroupingInfo) obj;
        if (groupingInfo.getCard() != null) {
            Card.ADAPTER.encodeWithTag(protoWriter, 1, groupingInfo.getCard());
        }
        protoWriter.writeBytes(groupingInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GroupingInfo groupingInfo = (GroupingInfo) obj;
        int iE = groupingInfo.unknownFields().e();
        return groupingInfo.getCard() != null ? Card.ADAPTER.encodedSizeWithTag(1, groupingInfo.getCard()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Card card = ((GroupingInfo) obj).getCard();
        return new GroupingInfo(card != null ? Card.ADAPTER.redact(card) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GroupingInfo groupingInfo = (GroupingInfo) obj;
        reverseProtoWriter.writeBytes(groupingInfo.unknownFields());
        if (groupingInfo.getCard() != null) {
            Card.ADAPTER.encodeWithTag(reverseProtoWriter, 1, groupingInfo.getCard());
        }
    }
}
