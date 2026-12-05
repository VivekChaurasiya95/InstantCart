package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class mp extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        TickerLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TickerLayoutCard(arrayList, itemStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(TickerLayoutCard.TickerCardInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                itemStyleDecode = TickerLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TickerLayoutCard tickerLayoutCard = (TickerLayoutCard) obj;
        TickerLayoutCard.TickerCardInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, tickerLayoutCard.getInfo());
        if (tickerLayoutCard.getStyle() != null) {
            TickerLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 2, tickerLayoutCard.getStyle());
        }
        protoWriter.writeBytes(tickerLayoutCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TickerLayoutCard tickerLayoutCard = (TickerLayoutCard) obj;
        int iEncodedSizeWithTag = TickerLayoutCard.TickerCardInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, tickerLayoutCard.getInfo()) + tickerLayoutCard.unknownFields().e();
        return tickerLayoutCard.getStyle() != null ? TickerLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(2, tickerLayoutCard.getStyle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TickerLayoutCard tickerLayoutCard = (TickerLayoutCard) obj;
        List listM256redactElements = Internal.m256redactElements(tickerLayoutCard.getInfo(), TickerLayoutCard.TickerCardInfo.ADAPTER);
        TickerLayoutCard.ItemStyle style = tickerLayoutCard.getStyle();
        return new TickerLayoutCard(listM256redactElements, style != null ? TickerLayoutCard.ItemStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TickerLayoutCard tickerLayoutCard = (TickerLayoutCard) obj;
        reverseProtoWriter.writeBytes(tickerLayoutCard.unknownFields());
        if (tickerLayoutCard.getStyle() != null) {
            TickerLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, tickerLayoutCard.getStyle());
        }
        TickerLayoutCard.TickerCardInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, tickerLayoutCard.getInfo());
    }
}
