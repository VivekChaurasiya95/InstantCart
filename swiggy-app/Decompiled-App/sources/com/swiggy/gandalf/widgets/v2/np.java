package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class np extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        int iIntValue = 0;
        Dimension dimensionDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TickerLayoutCard.ItemStyle(iIntValue, dimensionDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                dimensionDecode = Dimension.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TickerLayoutCard.ItemStyle itemStyle = (TickerLayoutCard.ItemStyle) obj;
        if (itemStyle.getNum_of_lines() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(itemStyle.getNum_of_lines()));
        }
        if (itemStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(protoWriter, 2, itemStyle.getWidth());
        }
        protoWriter.writeBytes(itemStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TickerLayoutCard.ItemStyle itemStyle = (TickerLayoutCard.ItemStyle) obj;
        int iE = itemStyle.unknownFields().e();
        if (itemStyle.getNum_of_lines() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(itemStyle.getNum_of_lines()));
        }
        return itemStyle.getWidth() != null ? Dimension.ADAPTER.encodedSizeWithTag(2, itemStyle.getWidth()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TickerLayoutCard.ItemStyle itemStyle = (TickerLayoutCard.ItemStyle) obj;
        Dimension width = itemStyle.getWidth();
        return TickerLayoutCard.ItemStyle.a(itemStyle, width != null ? Dimension.ADAPTER.redact(width) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TickerLayoutCard.ItemStyle itemStyle = (TickerLayoutCard.ItemStyle) obj;
        reverseProtoWriter.writeBytes(itemStyle.unknownFields());
        if (itemStyle.getWidth() != null) {
            Dimension.ADAPTER.encodeWithTag(reverseProtoWriter, 2, itemStyle.getWidth());
        }
        if (itemStyle.getNum_of_lines() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 1, Integer.valueOf(itemStyle.getNum_of_lines()));
        }
    }
}
