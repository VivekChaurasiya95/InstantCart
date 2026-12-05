package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.AnyMessage;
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
public final class pg extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        AnyMessage anyMessageDecode = null;
        Analytics analyticsDecode = null;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderInfoInstructionsWidget(strDecode, strDecode6, strDecode2, strDecode3, arrayList, anyMessageDecode, strDecode4, analyticsDecode, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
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
                    anyMessageDecode = AnyMessage.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    break;
                case 9:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderInfoInstructionsWidget orderInfoInstructionsWidget = (OrderInfoInstructionsWidget) obj;
        if (!Intrinsics.e(orderInfoInstructionsWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, orderInfoInstructionsWidget.getId());
        }
        if (!Intrinsics.e(orderInfoInstructionsWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, orderInfoInstructionsWidget.getTitle());
        }
        if (!Intrinsics.e(orderInfoInstructionsWidget.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, orderInfoInstructionsWidget.getSubtitle());
        }
        if (!Intrinsics.e(orderInfoInstructionsWidget.getStart_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, orderInfoInstructionsWidget.getStart_image_id());
        }
        StatusCard.PillItems.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, orderInfoInstructionsWidget.getPill_items());
        if (orderInfoInstructionsWidget.getDelivery_instructions() != null) {
            AnyMessage.ADAPTER.encodeWithTag(protoWriter, 6, orderInfoInstructionsWidget.getDelivery_instructions());
        }
        if (!Intrinsics.e(orderInfoInstructionsWidget.getFooter_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, orderInfoInstructionsWidget.getFooter_text());
        }
        if (orderInfoInstructionsWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 8, orderInfoInstructionsWidget.getAnalytics());
        }
        if (!Intrinsics.e(orderInfoInstructionsWidget.getCustomer_address_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, orderInfoInstructionsWidget.getCustomer_address_id());
        }
        protoWriter.writeBytes(orderInfoInstructionsWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderInfoInstructionsWidget orderInfoInstructionsWidget = (OrderInfoInstructionsWidget) obj;
        int iE = orderInfoInstructionsWidget.unknownFields().e();
        if (!Intrinsics.e(orderInfoInstructionsWidget.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, orderInfoInstructionsWidget.getId());
        }
        if (!Intrinsics.e(orderInfoInstructionsWidget.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, orderInfoInstructionsWidget.getTitle());
        }
        if (!Intrinsics.e(orderInfoInstructionsWidget.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, orderInfoInstructionsWidget.getSubtitle());
        }
        if (!Intrinsics.e(orderInfoInstructionsWidget.getStart_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, orderInfoInstructionsWidget.getStart_image_id());
        }
        int iEncodedSizeWithTag = StatusCard.PillItems.ADAPTER.asRepeated().encodedSizeWithTag(5, orderInfoInstructionsWidget.getPill_items()) + iE;
        if (orderInfoInstructionsWidget.getDelivery_instructions() != null) {
            iEncodedSizeWithTag += AnyMessage.ADAPTER.encodedSizeWithTag(6, orderInfoInstructionsWidget.getDelivery_instructions());
        }
        if (!Intrinsics.e(orderInfoInstructionsWidget.getFooter_text(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, orderInfoInstructionsWidget.getFooter_text());
        }
        if (orderInfoInstructionsWidget.getAnalytics() != null) {
            iEncodedSizeWithTag += Analytics.ADAPTER.encodedSizeWithTag(8, orderInfoInstructionsWidget.getAnalytics());
        }
        return !Intrinsics.e(orderInfoInstructionsWidget.getCustomer_address_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(9, orderInfoInstructionsWidget.getCustomer_address_id()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OrderInfoInstructionsWidget orderInfoInstructionsWidget = (OrderInfoInstructionsWidget) obj;
        List listM256redactElements = Internal.m256redactElements(orderInfoInstructionsWidget.getPill_items(), StatusCard.PillItems.ADAPTER);
        AnyMessage delivery_instructions = orderInfoInstructionsWidget.getDelivery_instructions();
        AnyMessage anyMessageRedact = delivery_instructions != null ? AnyMessage.ADAPTER.redact(delivery_instructions) : null;
        Analytics analytics = orderInfoInstructionsWidget.getAnalytics();
        return OrderInfoInstructionsWidget.a(orderInfoInstructionsWidget, listM256redactElements, anyMessageRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderInfoInstructionsWidget orderInfoInstructionsWidget = (OrderInfoInstructionsWidget) obj;
        reverseProtoWriter.writeBytes(orderInfoInstructionsWidget.unknownFields());
        if (!Intrinsics.e(orderInfoInstructionsWidget.getCustomer_address_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, orderInfoInstructionsWidget.getCustomer_address_id());
        }
        if (orderInfoInstructionsWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 8, orderInfoInstructionsWidget.getAnalytics());
        }
        if (!Intrinsics.e(orderInfoInstructionsWidget.getFooter_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, orderInfoInstructionsWidget.getFooter_text());
        }
        if (orderInfoInstructionsWidget.getDelivery_instructions() != null) {
            AnyMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 6, orderInfoInstructionsWidget.getDelivery_instructions());
        }
        StatusCard.PillItems.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, orderInfoInstructionsWidget.getPill_items());
        if (!Intrinsics.e(orderInfoInstructionsWidget.getStart_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, orderInfoInstructionsWidget.getStart_image_id());
        }
        if (!Intrinsics.e(orderInfoInstructionsWidget.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, orderInfoInstructionsWidget.getSubtitle());
        }
        if (!Intrinsics.e(orderInfoInstructionsWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, orderInfoInstructionsWidget.getTitle());
        }
        if (Intrinsics.e(orderInfoInstructionsWidget.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, orderInfoInstructionsWidget.getId());
    }
}
