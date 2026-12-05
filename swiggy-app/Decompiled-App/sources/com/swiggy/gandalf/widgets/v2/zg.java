package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class zg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StylizedText stylizedTextDecode = null;
        StylizedText stylizedTextDecode2 = null;
        boolean zBooleanValue = false;
        StylizedText stylizedTextDecode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderItemsSummary(stylizedTextDecode, stylizedTextDecode3, stylizedTextDecode2, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                stylizedTextDecode3 = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                stylizedTextDecode2 = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderItemsSummary orderItemsSummary = (OrderItemsSummary) obj;
        if (orderItemsSummary.getLabel() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 1, orderItemsSummary.getLabel());
        }
        if (orderItemsSummary.getValue_() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 2, orderItemsSummary.getValue_());
        }
        if (orderItemsSummary.getDescription() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 3, orderItemsSummary.getDescription());
        }
        if (orderItemsSummary.getShow_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, Boolean.valueOf(orderItemsSummary.getShow_divider()));
        }
        protoWriter.writeBytes(orderItemsSummary.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderItemsSummary orderItemsSummary = (OrderItemsSummary) obj;
        int iE = orderItemsSummary.unknownFields().e();
        if (orderItemsSummary.getLabel() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(1, orderItemsSummary.getLabel());
        }
        if (orderItemsSummary.getValue_() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(2, orderItemsSummary.getValue_());
        }
        if (orderItemsSummary.getDescription() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(3, orderItemsSummary.getDescription());
        }
        return orderItemsSummary.getShow_divider() ? ProtoAdapter.BOOL.encodedSizeWithTag(4, Boolean.valueOf(orderItemsSummary.getShow_divider())) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OrderItemsSummary orderItemsSummary = (OrderItemsSummary) obj;
        StylizedText label = orderItemsSummary.getLabel();
        StylizedText stylizedTextRedact = label != null ? StylizedText.ADAPTER.redact(label) : null;
        StylizedText value_ = orderItemsSummary.getValue_();
        StylizedText stylizedTextRedact2 = value_ != null ? StylizedText.ADAPTER.redact(value_) : null;
        StylizedText description = orderItemsSummary.getDescription();
        return OrderItemsSummary.a(orderItemsSummary, stylizedTextRedact, stylizedTextRedact2, description != null ? StylizedText.ADAPTER.redact(description) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderItemsSummary orderItemsSummary = (OrderItemsSummary) obj;
        reverseProtoWriter.writeBytes(orderItemsSummary.unknownFields());
        if (orderItemsSummary.getShow_divider()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 4, Boolean.valueOf(orderItemsSummary.getShow_divider()));
        }
        if (orderItemsSummary.getDescription() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 3, orderItemsSummary.getDescription());
        }
        if (orderItemsSummary.getValue_() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 2, orderItemsSummary.getValue_());
        }
        if (orderItemsSummary.getLabel() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 1, orderItemsSummary.getLabel());
        }
    }
}
