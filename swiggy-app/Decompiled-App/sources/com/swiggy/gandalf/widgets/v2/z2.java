package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Card cardDecode = null;
        GroupedCard groupedCardDecode = null;
        CardList cardListDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new CardInfo(cardDecode, groupedCardDecode, cardListDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                cardDecode = Card.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                groupedCardDecode = GroupedCard.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                cardListDecode = CardList.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CardInfo cardInfo = (CardInfo) obj;
        Card.ADAPTER.encodeWithTag(protoWriter, 1, cardInfo.getCard());
        GroupedCard.ADAPTER.encodeWithTag(protoWriter, 2, cardInfo.getGrouped_card());
        CardList.ADAPTER.encodeWithTag(protoWriter, 3, cardInfo.getCard_list());
        protoWriter.writeBytes(cardInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CardInfo cardInfo = (CardInfo) obj;
        return CardList.ADAPTER.encodedSizeWithTag(3, cardInfo.getCard_list()) + GroupedCard.ADAPTER.encodedSizeWithTag(2, cardInfo.getGrouped_card()) + Card.ADAPTER.encodedSizeWithTag(1, cardInfo.getCard()) + cardInfo.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CardInfo cardInfo = (CardInfo) obj;
        Card card = cardInfo.getCard();
        Card cardRedact = card != null ? Card.ADAPTER.redact(card) : null;
        GroupedCard grouped_card = cardInfo.getGrouped_card();
        GroupedCard groupedCardRedact = grouped_card != null ? GroupedCard.ADAPTER.redact(grouped_card) : null;
        CardList card_list = cardInfo.getCard_list();
        return new CardInfo(cardRedact, groupedCardRedact, card_list != null ? CardList.ADAPTER.redact(card_list) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CardInfo cardInfo = (CardInfo) obj;
        reverseProtoWriter.writeBytes(cardInfo.unknownFields());
        CardList.ADAPTER.encodeWithTag(reverseProtoWriter, 3, cardInfo.getCard_list());
        GroupedCard.ADAPTER.encodeWithTag(reverseProtoWriter, 2, cardInfo.getGrouped_card());
        Card.ADAPTER.encodeWithTag(reverseProtoWriter, 1, cardInfo.getCard());
    }
}
