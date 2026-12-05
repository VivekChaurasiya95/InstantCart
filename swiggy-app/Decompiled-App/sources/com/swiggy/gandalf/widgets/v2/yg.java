package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class yg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StylizedText stylizedTextDecode = null;
        StylizedText stylizedTextDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderItemsHeader(stylizedTextDecode, stylizedTextDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                stylizedTextDecode2 = StylizedText.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderItemsHeader orderItemsHeader = (OrderItemsHeader) obj;
        if (orderItemsHeader.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 1, orderItemsHeader.getTitle());
        }
        if (orderItemsHeader.getSubtitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 2, orderItemsHeader.getSubtitle());
        }
        protoWriter.writeBytes(orderItemsHeader.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderItemsHeader orderItemsHeader = (OrderItemsHeader) obj;
        int iE = orderItemsHeader.unknownFields().e();
        if (orderItemsHeader.getTitle() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(1, orderItemsHeader.getTitle());
        }
        return orderItemsHeader.getSubtitle() != null ? StylizedText.ADAPTER.encodedSizeWithTag(2, orderItemsHeader.getSubtitle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OrderItemsHeader orderItemsHeader = (OrderItemsHeader) obj;
        StylizedText title = orderItemsHeader.getTitle();
        StylizedText stylizedTextRedact = title != null ? StylizedText.ADAPTER.redact(title) : null;
        StylizedText subtitle = orderItemsHeader.getSubtitle();
        return new OrderItemsHeader(stylizedTextRedact, subtitle != null ? StylizedText.ADAPTER.redact(subtitle) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderItemsHeader orderItemsHeader = (OrderItemsHeader) obj;
        reverseProtoWriter.writeBytes(orderItemsHeader.unknownFields());
        if (orderItemsHeader.getSubtitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 2, orderItemsHeader.getSubtitle());
        }
        if (orderItemsHeader.getTitle() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 1, orderItemsHeader.getTitle());
        }
    }
}
