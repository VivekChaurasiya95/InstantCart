package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        CardListType cardListTypeDecode = CardListType.CARD_LIST_TYPE_INVALID.INSTANCE;
        CardListViewType cardListViewTypeDecode = CardListViewType.CARD_LIST_VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        CardListStyle cardListStyleDecode = null;
        while (true) {
            CardListViewType cardListViewType = cardListViewTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new CardList(arrayList, cardListTypeDecode, cardListViewType, cardListStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    arrayList.add(Card.ADAPTER.decode(protoReader));
                } else if (iNextTag == 2) {
                    try {
                        cardListTypeDecode = CardListType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                } else if (iNextTag == 3) {
                    try {
                        cardListViewTypeDecode = CardListViewType.ADAPTER.decode(protoReader);
                        break;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                    }
                } else if (iNextTag != 4) {
                    protoReader.readUnknownField(iNextTag);
                } else {
                    cardListStyleDecode = CardListStyle.ADAPTER.decode(protoReader);
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        CardList cardList = (CardList) obj;
        Card.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, cardList.getCards());
        if (!Intrinsics.e(cardList.getCard_list_type(), CardListType.CARD_LIST_TYPE_INVALID.INSTANCE)) {
            CardListType.ADAPTER.encodeWithTag(protoWriter, 2, cardList.getCard_list_type());
        }
        if (!Intrinsics.e(cardList.getCard_list_view_type(), CardListViewType.CARD_LIST_VIEW_TYPE_INVALID.INSTANCE)) {
            CardListViewType.ADAPTER.encodeWithTag(protoWriter, 3, cardList.getCard_list_view_type());
        }
        if (cardList.getCard_list_style() != null) {
            CardListStyle.ADAPTER.encodeWithTag(protoWriter, 4, cardList.getCard_list_style());
        }
        protoWriter.writeBytes(cardList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        CardList cardList = (CardList) obj;
        int iEncodedSizeWithTag = Card.ADAPTER.asRepeated().encodedSizeWithTag(1, cardList.getCards()) + cardList.unknownFields().e();
        if (!Intrinsics.e(cardList.getCard_list_type(), CardListType.CARD_LIST_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += CardListType.ADAPTER.encodedSizeWithTag(2, cardList.getCard_list_type());
        }
        if (!Intrinsics.e(cardList.getCard_list_view_type(), CardListViewType.CARD_LIST_VIEW_TYPE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += CardListViewType.ADAPTER.encodedSizeWithTag(3, cardList.getCard_list_view_type());
        }
        return cardList.getCard_list_style() != null ? CardListStyle.ADAPTER.encodedSizeWithTag(4, cardList.getCard_list_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        CardList cardList = (CardList) obj;
        List listM256redactElements = Internal.m256redactElements(cardList.getCards(), Card.ADAPTER);
        CardListStyle card_list_style = cardList.getCard_list_style();
        return CardList.a(cardList, listM256redactElements, card_list_style != null ? CardListStyle.ADAPTER.redact(card_list_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        CardList cardList = (CardList) obj;
        reverseProtoWriter.writeBytes(cardList.unknownFields());
        if (cardList.getCard_list_style() != null) {
            CardListStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, cardList.getCard_list_style());
        }
        if (!Intrinsics.e(cardList.getCard_list_view_type(), CardListViewType.CARD_LIST_VIEW_TYPE_INVALID.INSTANCE)) {
            CardListViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, cardList.getCard_list_view_type());
        }
        if (!Intrinsics.e(cardList.getCard_list_type(), CardListType.CARD_LIST_TYPE_INVALID.INSTANCE)) {
            CardListType.ADAPTER.encodeWithTag(reverseProtoWriter, 2, cardList.getCard_list_type());
        }
        Card.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, cardList.getCards());
    }
}
