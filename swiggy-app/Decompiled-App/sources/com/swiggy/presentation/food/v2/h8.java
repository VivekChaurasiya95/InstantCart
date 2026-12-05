package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class h8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextMessage textMessageDecode = null;
        TextMessage textMessageDecode2 = null;
        CustomIcon customIconDecode = null;
        CommsStyling commsStylingDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        TextMessage textMessageDecode3 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OrderabilityCommunication(textMessageDecode, textMessageDecode3, textMessageDecode2, customIconDecode, zBooleanValue, zBooleanValue2, commsStylingDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    textMessageDecode = TextMessage.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    textMessageDecode3 = TextMessage.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    textMessageDecode2 = TextMessage.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    customIconDecode = CustomIcon.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 6:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    commsStylingDecode = CommsStyling.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OrderabilityCommunication orderabilityCommunication = (OrderabilityCommunication) obj;
        if (orderabilityCommunication.getTitle() != null) {
            TextMessage.ADAPTER.encodeWithTag(protoWriter, 1, orderabilityCommunication.getTitle());
        }
        if (orderabilityCommunication.getSub_title() != null) {
            TextMessage.ADAPTER.encodeWithTag(protoWriter, 2, orderabilityCommunication.getSub_title());
        }
        if (orderabilityCommunication.getMessage() != null) {
            TextMessage.ADAPTER.encodeWithTag(protoWriter, 3, orderabilityCommunication.getMessage());
        }
        if (orderabilityCommunication.getCustom_icon() != null) {
            CustomIcon.ADAPTER.encodeWithTag(protoWriter, 4, orderabilityCommunication.getCustom_icon());
        }
        if (orderabilityCommunication.getShow_raining_nudge()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 5, Boolean.valueOf(orderabilityCommunication.getShow_raining_nudge()));
        }
        if (orderabilityCommunication.getDisable_interaction()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(orderabilityCommunication.getDisable_interaction()));
        }
        if (orderabilityCommunication.getComms_styling() != null) {
            CommsStyling.ADAPTER.encodeWithTag(protoWriter, 7, orderabilityCommunication.getComms_styling());
        }
        protoWriter.writeBytes(orderabilityCommunication.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OrderabilityCommunication orderabilityCommunication = (OrderabilityCommunication) obj;
        int iE = orderabilityCommunication.unknownFields().e();
        if (orderabilityCommunication.getTitle() != null) {
            iE += TextMessage.ADAPTER.encodedSizeWithTag(1, orderabilityCommunication.getTitle());
        }
        if (orderabilityCommunication.getSub_title() != null) {
            iE += TextMessage.ADAPTER.encodedSizeWithTag(2, orderabilityCommunication.getSub_title());
        }
        if (orderabilityCommunication.getMessage() != null) {
            iE += TextMessage.ADAPTER.encodedSizeWithTag(3, orderabilityCommunication.getMessage());
        }
        if (orderabilityCommunication.getCustom_icon() != null) {
            iE += CustomIcon.ADAPTER.encodedSizeWithTag(4, orderabilityCommunication.getCustom_icon());
        }
        if (orderabilityCommunication.getShow_raining_nudge()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(5, Boolean.valueOf(orderabilityCommunication.getShow_raining_nudge()));
        }
        if (orderabilityCommunication.getDisable_interaction()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(orderabilityCommunication.getDisable_interaction()));
        }
        return orderabilityCommunication.getComms_styling() != null ? CommsStyling.ADAPTER.encodedSizeWithTag(7, orderabilityCommunication.getComms_styling()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OrderabilityCommunication orderabilityCommunication = (OrderabilityCommunication) obj;
        TextMessage title = orderabilityCommunication.getTitle();
        TextMessage textMessageRedact = title != null ? TextMessage.ADAPTER.redact(title) : null;
        TextMessage sub_title = orderabilityCommunication.getSub_title();
        TextMessage textMessageRedact2 = sub_title != null ? TextMessage.ADAPTER.redact(sub_title) : null;
        TextMessage message = orderabilityCommunication.getMessage();
        TextMessage textMessageRedact3 = message != null ? TextMessage.ADAPTER.redact(message) : null;
        CustomIcon custom_icon = orderabilityCommunication.getCustom_icon();
        CustomIcon customIconRedact = custom_icon != null ? CustomIcon.ADAPTER.redact(custom_icon) : null;
        CommsStyling comms_styling = orderabilityCommunication.getComms_styling();
        return OrderabilityCommunication.a(orderabilityCommunication, textMessageRedact, textMessageRedact2, textMessageRedact3, customIconRedact, comms_styling != null ? CommsStyling.ADAPTER.redact(comms_styling) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OrderabilityCommunication orderabilityCommunication = (OrderabilityCommunication) obj;
        reverseProtoWriter.writeBytes(orderabilityCommunication.unknownFields());
        if (orderabilityCommunication.getComms_styling() != null) {
            CommsStyling.ADAPTER.encodeWithTag(reverseProtoWriter, 7, orderabilityCommunication.getComms_styling());
        }
        if (orderabilityCommunication.getDisable_interaction()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(orderabilityCommunication.getDisable_interaction()));
        }
        if (orderabilityCommunication.getShow_raining_nudge()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 5, Boolean.valueOf(orderabilityCommunication.getShow_raining_nudge()));
        }
        if (orderabilityCommunication.getCustom_icon() != null) {
            CustomIcon.ADAPTER.encodeWithTag(reverseProtoWriter, 4, orderabilityCommunication.getCustom_icon());
        }
        if (orderabilityCommunication.getMessage() != null) {
            TextMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 3, orderabilityCommunication.getMessage());
        }
        if (orderabilityCommunication.getSub_title() != null) {
            TextMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 2, orderabilityCommunication.getSub_title());
        }
        if (orderabilityCommunication.getTitle() != null) {
            TextMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 1, orderabilityCommunication.getTitle());
        }
    }
}
