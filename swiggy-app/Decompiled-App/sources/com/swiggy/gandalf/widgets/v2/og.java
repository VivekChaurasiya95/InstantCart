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
public final class og extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        HeaderDetails headerDetailsDecode = null;
        BillingDetails billingDetailsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderDetailsBillingWidget(headerDetailsDecode, arrayList, billingDetailsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                headerDetailsDecode = HeaderDetails.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(BillingOrderItem.ADAPTER.decode(protoReader));
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                billingDetailsDecode = BillingDetails.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderDetailsBillingWidget orderDetailsBillingWidget = (OrderDetailsBillingWidget) obj;
        if (orderDetailsBillingWidget.getHeader_details() != null) {
            HeaderDetails.ADAPTER.encodeWithTag(protoWriter, 1, orderDetailsBillingWidget.getHeader_details());
        }
        BillingOrderItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, orderDetailsBillingWidget.getOrder_items());
        if (orderDetailsBillingWidget.getBilling_details() != null) {
            BillingDetails.ADAPTER.encodeWithTag(protoWriter, 3, orderDetailsBillingWidget.getBilling_details());
        }
        protoWriter.writeBytes(orderDetailsBillingWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderDetailsBillingWidget orderDetailsBillingWidget = (OrderDetailsBillingWidget) obj;
        int iE = orderDetailsBillingWidget.unknownFields().e();
        if (orderDetailsBillingWidget.getHeader_details() != null) {
            iE += HeaderDetails.ADAPTER.encodedSizeWithTag(1, orderDetailsBillingWidget.getHeader_details());
        }
        int iEncodedSizeWithTag = BillingOrderItem.ADAPTER.asRepeated().encodedSizeWithTag(2, orderDetailsBillingWidget.getOrder_items()) + iE;
        return orderDetailsBillingWidget.getBilling_details() != null ? BillingDetails.ADAPTER.encodedSizeWithTag(3, orderDetailsBillingWidget.getBilling_details()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OrderDetailsBillingWidget orderDetailsBillingWidget = (OrderDetailsBillingWidget) obj;
        HeaderDetails header_details = orderDetailsBillingWidget.getHeader_details();
        HeaderDetails headerDetailsRedact = header_details != null ? HeaderDetails.ADAPTER.redact(header_details) : null;
        List listM256redactElements = Internal.m256redactElements(orderDetailsBillingWidget.getOrder_items(), BillingOrderItem.ADAPTER);
        BillingDetails billing_details = orderDetailsBillingWidget.getBilling_details();
        return new OrderDetailsBillingWidget(headerDetailsRedact, listM256redactElements, billing_details != null ? BillingDetails.ADAPTER.redact(billing_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderDetailsBillingWidget orderDetailsBillingWidget = (OrderDetailsBillingWidget) obj;
        reverseProtoWriter.writeBytes(orderDetailsBillingWidget.unknownFields());
        if (orderDetailsBillingWidget.getBilling_details() != null) {
            BillingDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 3, orderDetailsBillingWidget.getBilling_details());
        }
        BillingOrderItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, orderDetailsBillingWidget.getOrder_items());
        if (orderDetailsBillingWidget.getHeader_details() != null) {
            HeaderDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 1, orderDetailsBillingWidget.getHeader_details());
        }
    }
}
