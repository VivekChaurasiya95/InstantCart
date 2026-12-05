package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        boolean zBooleanValue = false;
        int iIntValue = 0;
        int iIntValue2 = 0;
        com.swiggy.gandalf.widgets.v2.HalfCardInfo halfCardInfoDecode = null;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ActionItem(strDecode, strDecode5, strDecode6, strDecode2, strDecode3, zBooleanValue, iIntValue, iIntValue2, strDecode4, halfCardInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 7:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 8:
                    iIntValue2 = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 9:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    halfCardInfoDecode = com.swiggy.gandalf.widgets.v2.HalfCardInfo.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ActionItem actionItem = (ActionItem) obj;
        if (!Intrinsics.e(actionItem.getIcon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, actionItem.getIcon());
        }
        if (!Intrinsics.e(actionItem.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, actionItem.getText());
        }
        if (!Intrinsics.e(actionItem.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, actionItem.getSub_text());
        }
        if (!Intrinsics.e(actionItem.getCta_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, actionItem.getCta_image_id());
        }
        if (!Intrinsics.e(actionItem.getCta_link(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, actionItem.getCta_link());
        }
        if (actionItem.getShow_loader()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(actionItem.getShow_loader()));
        }
        if (actionItem.getLoader_current_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, Integer.valueOf(actionItem.getLoader_current_value()));
        }
        if (actionItem.getLoader_max_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 8, Integer.valueOf(actionItem.getLoader_max_value()));
        }
        if (!Intrinsics.e(actionItem.getAnalytics_context(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, actionItem.getAnalytics_context());
        }
        if (actionItem.getHalf_card_info() != null) {
            com.swiggy.gandalf.widgets.v2.HalfCardInfo.ADAPTER.encodeWithTag(protoWriter, 10, actionItem.getHalf_card_info());
        }
        protoWriter.writeBytes(actionItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ActionItem actionItem = (ActionItem) obj;
        int iE = actionItem.unknownFields().e();
        if (!Intrinsics.e(actionItem.getIcon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, actionItem.getIcon());
        }
        if (!Intrinsics.e(actionItem.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, actionItem.getText());
        }
        if (!Intrinsics.e(actionItem.getSub_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, actionItem.getSub_text());
        }
        if (!Intrinsics.e(actionItem.getCta_image_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, actionItem.getCta_image_id());
        }
        if (!Intrinsics.e(actionItem.getCta_link(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, actionItem.getCta_link());
        }
        if (actionItem.getShow_loader()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(actionItem.getShow_loader()));
        }
        if (actionItem.getLoader_current_value() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(7, Integer.valueOf(actionItem.getLoader_current_value()));
        }
        if (actionItem.getLoader_max_value() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(8, Integer.valueOf(actionItem.getLoader_max_value()));
        }
        if (!Intrinsics.e(actionItem.getAnalytics_context(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, actionItem.getAnalytics_context());
        }
        return actionItem.getHalf_card_info() != null ? com.swiggy.gandalf.widgets.v2.HalfCardInfo.ADAPTER.encodedSizeWithTag(10, actionItem.getHalf_card_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ActionItem actionItem = (ActionItem) obj;
        com.swiggy.gandalf.widgets.v2.HalfCardInfo half_card_info = actionItem.getHalf_card_info();
        return ActionItem.a(actionItem, half_card_info != null ? com.swiggy.gandalf.widgets.v2.HalfCardInfo.ADAPTER.redact(half_card_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ActionItem actionItem = (ActionItem) obj;
        reverseProtoWriter.writeBytes(actionItem.unknownFields());
        if (actionItem.getHalf_card_info() != null) {
            com.swiggy.gandalf.widgets.v2.HalfCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 10, actionItem.getHalf_card_info());
        }
        if (!Intrinsics.e(actionItem.getAnalytics_context(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, actionItem.getAnalytics_context());
        }
        if (actionItem.getLoader_max_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 8, Integer.valueOf(actionItem.getLoader_max_value()));
        }
        if (actionItem.getLoader_current_value() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 7, Integer.valueOf(actionItem.getLoader_current_value()));
        }
        if (actionItem.getShow_loader()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(actionItem.getShow_loader()));
        }
        if (!Intrinsics.e(actionItem.getCta_link(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, actionItem.getCta_link());
        }
        if (!Intrinsics.e(actionItem.getCta_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, actionItem.getCta_image_id());
        }
        if (!Intrinsics.e(actionItem.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, actionItem.getSub_text());
        }
        if (!Intrinsics.e(actionItem.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, actionItem.getText());
        }
        if (Intrinsics.e(actionItem.getIcon(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, actionItem.getIcon());
    }
}
