package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0029. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        boolean zBooleanValue = false;
        long jLongValue = 0;
        long jLongValue2 = 0;
        String strDecode8 = strDecode7;
        String strDecode9 = strDecode8;
        String strDecode10 = strDecode9;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode8;
            if (iNextTag == -1) {
                return new FeedbackOrder(str, zBooleanValue, str2, strDecode9, strDecode10, jLongValue, jLongValue2, strDecode2, strDecode3, arrayList, strDecode4, strDecode5, strDecode6, strDecode7, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    break;
                case 2:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 3:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 4:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 5:
                    strDecode10 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 6:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 7:
                    jLongValue2 = ProtoAdapter.INT64.decode(protoReader).longValue();
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 8:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 9:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 10:
                    arrayList.add(OrderItem.ADAPTER.decode(protoReader));
                    strDecode = str;
                    strDecode8 = str2;
                    break;
                case 11:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 12:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 13:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 14:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode8 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        FeedbackOrder feedbackOrder = (FeedbackOrder) obj;
        if (!Intrinsics.e(feedbackOrder.getOrder_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, feedbackOrder.getOrder_id());
        }
        if (feedbackOrder.getCollect()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(feedbackOrder.getCollect()));
        }
        if (!Intrinsics.e(feedbackOrder.getRestaurant_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, feedbackOrder.getRestaurant_id());
        }
        if (!Intrinsics.e(feedbackOrder.getRestaurant_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, feedbackOrder.getRestaurant_name());
        }
        if (!Intrinsics.e(feedbackOrder.getOrder_delivery_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, feedbackOrder.getOrder_delivery_status());
        }
        if (feedbackOrder.getOrdered_time_in_seconds() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, Long.valueOf(feedbackOrder.getOrdered_time_in_seconds()));
        }
        if (feedbackOrder.getOrder_total() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 7, Long.valueOf(feedbackOrder.getOrder_total()));
        }
        if (!Intrinsics.e(feedbackOrder.getDe_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, feedbackOrder.getDe_name());
        }
        if (!Intrinsics.e(feedbackOrder.getOrder_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, feedbackOrder.getOrder_type());
        }
        OrderItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 10, feedbackOrder.getOrder_items());
        if (!Intrinsics.e(feedbackOrder.getCrouton_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, feedbackOrder.getCrouton_type());
        }
        if (!Intrinsics.e(feedbackOrder.getIcon_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, feedbackOrder.getIcon_type());
        }
        if (!Intrinsics.e(feedbackOrder.getMessage_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 13, feedbackOrder.getMessage_title());
        }
        if (!Intrinsics.e(feedbackOrder.getMessage_body(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, feedbackOrder.getMessage_body());
        }
        protoWriter.writeBytes(feedbackOrder.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FeedbackOrder feedbackOrder = (FeedbackOrder) obj;
        int iE = feedbackOrder.unknownFields().e();
        if (!Intrinsics.e(feedbackOrder.getOrder_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, feedbackOrder.getOrder_id());
        }
        if (feedbackOrder.getCollect()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(feedbackOrder.getCollect()));
        }
        if (!Intrinsics.e(feedbackOrder.getRestaurant_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, feedbackOrder.getRestaurant_id());
        }
        if (!Intrinsics.e(feedbackOrder.getRestaurant_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, feedbackOrder.getRestaurant_name());
        }
        if (!Intrinsics.e(feedbackOrder.getOrder_delivery_status(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, feedbackOrder.getOrder_delivery_status());
        }
        if (feedbackOrder.getOrdered_time_in_seconds() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(feedbackOrder.getOrdered_time_in_seconds()));
        }
        if (feedbackOrder.getOrder_total() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(7, Long.valueOf(feedbackOrder.getOrder_total()));
        }
        if (!Intrinsics.e(feedbackOrder.getDe_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, feedbackOrder.getDe_name());
        }
        if (!Intrinsics.e(feedbackOrder.getOrder_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, feedbackOrder.getOrder_type());
        }
        int iEncodedSizeWithTag = OrderItem.ADAPTER.asRepeated().encodedSizeWithTag(10, feedbackOrder.getOrder_items()) + iE;
        if (!Intrinsics.e(feedbackOrder.getCrouton_type(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(11, feedbackOrder.getCrouton_type());
        }
        if (!Intrinsics.e(feedbackOrder.getIcon_type(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(12, feedbackOrder.getIcon_type());
        }
        if (!Intrinsics.e(feedbackOrder.getMessage_title(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(13, feedbackOrder.getMessage_title());
        }
        return !Intrinsics.e(feedbackOrder.getMessage_body(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(14, feedbackOrder.getMessage_body()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FeedbackOrder feedbackOrder = (FeedbackOrder) obj;
        return FeedbackOrder.a(feedbackOrder, Internal.m256redactElements(feedbackOrder.getOrder_items(), OrderItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FeedbackOrder feedbackOrder = (FeedbackOrder) obj;
        reverseProtoWriter.writeBytes(feedbackOrder.unknownFields());
        if (!Intrinsics.e(feedbackOrder.getMessage_body(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, feedbackOrder.getMessage_body());
        }
        if (!Intrinsics.e(feedbackOrder.getMessage_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 13, feedbackOrder.getMessage_title());
        }
        if (!Intrinsics.e(feedbackOrder.getIcon_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 12, feedbackOrder.getIcon_type());
        }
        if (!Intrinsics.e(feedbackOrder.getCrouton_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 11, feedbackOrder.getCrouton_type());
        }
        OrderItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 10, feedbackOrder.getOrder_items());
        if (!Intrinsics.e(feedbackOrder.getOrder_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, feedbackOrder.getOrder_type());
        }
        if (!Intrinsics.e(feedbackOrder.getDe_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, feedbackOrder.getDe_name());
        }
        if (feedbackOrder.getOrder_total() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 7, Long.valueOf(feedbackOrder.getOrder_total()));
        }
        if (feedbackOrder.getOrdered_time_in_seconds() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 6, Long.valueOf(feedbackOrder.getOrdered_time_in_seconds()));
        }
        if (!Intrinsics.e(feedbackOrder.getOrder_delivery_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, feedbackOrder.getOrder_delivery_status());
        }
        if (!Intrinsics.e(feedbackOrder.getRestaurant_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, feedbackOrder.getRestaurant_name());
        }
        if (!Intrinsics.e(feedbackOrder.getRestaurant_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, feedbackOrder.getRestaurant_id());
        }
        if (feedbackOrder.getCollect()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(feedbackOrder.getCollect()));
        }
        if (Intrinsics.e(feedbackOrder.getOrder_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, feedbackOrder.getOrder_id());
    }
}
