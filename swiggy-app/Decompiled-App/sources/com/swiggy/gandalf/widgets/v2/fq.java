package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class fq extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TrackToolbarWidget.OrdersDetail(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(TrackToolbarWidget.Order.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TrackToolbarWidget.OrdersDetail ordersDetail = (TrackToolbarWidget.OrdersDetail) obj;
        TrackToolbarWidget.Order.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, ordersDetail.getOrders());
        protoWriter.writeBytes(ordersDetail.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TrackToolbarWidget.OrdersDetail ordersDetail = (TrackToolbarWidget.OrdersDetail) obj;
        return TrackToolbarWidget.Order.ADAPTER.asRepeated().encodedSizeWithTag(1, ordersDetail.getOrders()) + ordersDetail.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new TrackToolbarWidget.OrdersDetail(Internal.m256redactElements(((TrackToolbarWidget.OrdersDetail) obj).getOrders(), TrackToolbarWidget.Order.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TrackToolbarWidget.OrdersDetail ordersDetail = (TrackToolbarWidget.OrdersDetail) obj;
        reverseProtoWriter.writeBytes(ordersDetail.unknownFields());
        TrackToolbarWidget.Order.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, ordersDetail.getOrders());
    }
}
