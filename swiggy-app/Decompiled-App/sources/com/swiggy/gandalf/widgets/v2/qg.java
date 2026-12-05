package com.swiggy.gandalf.widgets.v2;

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
public final class qg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        Analytics analyticsDecode = null;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderInfoToolbarWidget(strDecode, strDecode4, strDecode2, strDecode3, arrayList, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    arrayList.add(StatusCard.PillItems.ADAPTER.decode(protoReader));
                    break;
                case 6:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderInfoToolbarWidget orderInfoToolbarWidget = (OrderInfoToolbarWidget) obj;
        if (!Intrinsics.e(orderInfoToolbarWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, orderInfoToolbarWidget.getId());
        }
        if (!Intrinsics.e(orderInfoToolbarWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, orderInfoToolbarWidget.getTitle());
        }
        if (!Intrinsics.e(orderInfoToolbarWidget.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, orderInfoToolbarWidget.getSubtitle());
        }
        if (!Intrinsics.e(orderInfoToolbarWidget.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, orderInfoToolbarWidget.getOrder_id());
        }
        StatusCard.PillItems.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, orderInfoToolbarWidget.getPill_items());
        if (orderInfoToolbarWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 6, orderInfoToolbarWidget.getAnalytics());
        }
        protoWriter.writeBytes(orderInfoToolbarWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderInfoToolbarWidget orderInfoToolbarWidget = (OrderInfoToolbarWidget) obj;
        int iE = orderInfoToolbarWidget.unknownFields().e();
        if (!Intrinsics.e(orderInfoToolbarWidget.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, orderInfoToolbarWidget.getId());
        }
        if (!Intrinsics.e(orderInfoToolbarWidget.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, orderInfoToolbarWidget.getTitle());
        }
        if (!Intrinsics.e(orderInfoToolbarWidget.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, orderInfoToolbarWidget.getSubtitle());
        }
        if (!Intrinsics.e(orderInfoToolbarWidget.getOrder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, orderInfoToolbarWidget.getOrder_id());
        }
        int iEncodedSizeWithTag = StatusCard.PillItems.ADAPTER.asRepeated().encodedSizeWithTag(5, orderInfoToolbarWidget.getPill_items()) + iE;
        return orderInfoToolbarWidget.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(6, orderInfoToolbarWidget.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OrderInfoToolbarWidget orderInfoToolbarWidget = (OrderInfoToolbarWidget) obj;
        List listM256redactElements = Internal.m256redactElements(orderInfoToolbarWidget.getPill_items(), StatusCard.PillItems.ADAPTER);
        Analytics analytics = orderInfoToolbarWidget.getAnalytics();
        return OrderInfoToolbarWidget.a(orderInfoToolbarWidget, listM256redactElements, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderInfoToolbarWidget orderInfoToolbarWidget = (OrderInfoToolbarWidget) obj;
        reverseProtoWriter.writeBytes(orderInfoToolbarWidget.unknownFields());
        if (orderInfoToolbarWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 6, orderInfoToolbarWidget.getAnalytics());
        }
        StatusCard.PillItems.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, orderInfoToolbarWidget.getPill_items());
        if (!Intrinsics.e(orderInfoToolbarWidget.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, orderInfoToolbarWidget.getOrder_id());
        }
        if (!Intrinsics.e(orderInfoToolbarWidget.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, orderInfoToolbarWidget.getSubtitle());
        }
        if (!Intrinsics.e(orderInfoToolbarWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, orderInfoToolbarWidget.getTitle());
        }
        if (Intrinsics.e(orderInfoToolbarWidget.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, orderInfoToolbarWidget.getId());
    }
}
