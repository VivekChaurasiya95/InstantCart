package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        AnyMessage anyMessageDecode = null;
        Relevance relevanceDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Card(anyMessageDecode, relevanceDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                anyMessageDecode = AnyMessage.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                relevanceDecode = Relevance.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Card card = (Card) obj;
        if (card.getCard() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 1, card.getCard());
        }
        if (card.getRelevance() != null) {
            Relevance.ADAPTER.encodeWithTag(protoWriter, 2, card.getRelevance());
        }
        protoWriter.writeBytes(card.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Card card = (Card) obj;
        int iE = card.unknownFields().e();
        if (card.getCard() != null) {
            iE += AnyMessage.ADAPTER.encodedSizeWithTag(1, card.getCard());
        }
        return card.getRelevance() != null ? Relevance.ADAPTER.encodedSizeWithTag(2, card.getRelevance()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Card card = (Card) obj;
        AnyMessage card2 = card.getCard();
        AnyMessage anyMessageRedact = card2 != null ? AnyMessage.ADAPTER.redact(card2) : null;
        Relevance relevance = card.getRelevance();
        return new Card(anyMessageRedact, relevance != null ? Relevance.ADAPTER.redact(relevance) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Card card = (Card) obj;
        reverseProtoWriter.writeBytes(card.unknownFields());
        if (card.getRelevance() != null) {
            Relevance.ADAPTER.encodeWithTag(reverseProtoWriter, 2, card.getRelevance());
        }
        if (card.getCard() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 1, card.getCard());
        }
    }
}
