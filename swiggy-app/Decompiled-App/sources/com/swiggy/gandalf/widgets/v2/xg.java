package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StylizedText stylizedTextDecode = null;
        SuperButton superButtonDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderItemsFooter(stylizedTextDecode, superButtonDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stylizedTextDecode = StylizedText.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                superButtonDecode = SuperButton.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderItemsFooter orderItemsFooter = (OrderItemsFooter) obj;
        if (orderItemsFooter.getMessage() != null) {
            StylizedText.ADAPTER.encodeWithTag(protoWriter, 1, orderItemsFooter.getMessage());
        }
        if (orderItemsFooter.getButton() != null) {
            SuperButton.ADAPTER.encodeWithTag(protoWriter, 2, orderItemsFooter.getButton());
        }
        if (orderItemsFooter.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, orderItemsFooter.getAnalytics());
        }
        protoWriter.writeBytes(orderItemsFooter.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderItemsFooter orderItemsFooter = (OrderItemsFooter) obj;
        int iE = orderItemsFooter.unknownFields().e();
        if (orderItemsFooter.getMessage() != null) {
            iE += StylizedText.ADAPTER.encodedSizeWithTag(1, orderItemsFooter.getMessage());
        }
        if (orderItemsFooter.getButton() != null) {
            iE += SuperButton.ADAPTER.encodedSizeWithTag(2, orderItemsFooter.getButton());
        }
        return orderItemsFooter.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(3, orderItemsFooter.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OrderItemsFooter orderItemsFooter = (OrderItemsFooter) obj;
        StylizedText message = orderItemsFooter.getMessage();
        StylizedText stylizedTextRedact = message != null ? StylizedText.ADAPTER.redact(message) : null;
        SuperButton button = orderItemsFooter.getButton();
        SuperButton superButtonRedact = button != null ? SuperButton.ADAPTER.redact(button) : null;
        Analytics analytics = orderItemsFooter.getAnalytics();
        return new OrderItemsFooter(stylizedTextRedact, superButtonRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderItemsFooter orderItemsFooter = (OrderItemsFooter) obj;
        reverseProtoWriter.writeBytes(orderItemsFooter.unknownFields());
        if (orderItemsFooter.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, orderItemsFooter.getAnalytics());
        }
        if (orderItemsFooter.getButton() != null) {
            SuperButton.ADAPTER.encodeWithTag(reverseProtoWriter, 2, orderItemsFooter.getButton());
        }
        if (orderItemsFooter.getMessage() != null) {
            StylizedText.ADAPTER.encodeWithTag(reverseProtoWriter, 1, orderItemsFooter.getMessage());
        }
    }
}
