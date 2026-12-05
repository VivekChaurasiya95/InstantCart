package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class zb extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        IplFloatyWidget.FloatyType.FLOATY_TYPE_INVALID floaty_type_invalid = IplFloatyWidget.FloatyType.FLOATY_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        PopupConfig popupConfigDecode = null;
        PollConfig pollConfigDecode = null;
        long jLongValue = 0;
        IplFloatyWidget.FloatyType floatyTypeDecode = floaty_type_invalid;
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new IplMenuFloatyWidget(strDecode2, strDecode3, strDecode4, strDecode, popupConfigDecode, pollConfigDecode, jLongValue, floatyTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    popupConfigDecode = PopupConfig.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    pollConfigDecode = PollConfig.ADAPTER.decode(protoReader);
                    break;
                case 7:
                    jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
                    break;
                case 8:
                    try {
                        floatyTypeDecode = IplFloatyWidget.FloatyType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        IplMenuFloatyWidget iplMenuFloatyWidget = (IplMenuFloatyWidget) obj;
        if (!Intrinsics.e(iplMenuFloatyWidget.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, iplMenuFloatyWidget.getWidget_id());
        }
        if (!Intrinsics.e(iplMenuFloatyWidget.getAnchor_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, iplMenuFloatyWidget.getAnchor_icon());
        }
        if (!Intrinsics.e(iplMenuFloatyWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, iplMenuFloatyWidget.getBackground_color());
        }
        if (!Intrinsics.e(iplMenuFloatyWidget.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, iplMenuFloatyWidget.getText_color());
        }
        if (iplMenuFloatyWidget.getPopup_config() != null) {
            PopupConfig.ADAPTER.encodeWithTag(protoWriter, 5, iplMenuFloatyWidget.getPopup_config());
        }
        if (iplMenuFloatyWidget.getPoll_config() != null) {
            PollConfig.ADAPTER.encodeWithTag(protoWriter, 6, iplMenuFloatyWidget.getPoll_config());
        }
        if (iplMenuFloatyWidget.getOffer_end_timestamp() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 7, Long.valueOf(iplMenuFloatyWidget.getOffer_end_timestamp()));
        }
        if (!Intrinsics.e(iplMenuFloatyWidget.getFloaty_type(), IplFloatyWidget.FloatyType.FLOATY_TYPE_INVALID.INSTANCE)) {
            IplFloatyWidget.FloatyType.ADAPTER.encodeWithTag(protoWriter, 8, iplMenuFloatyWidget.getFloaty_type());
        }
        protoWriter.writeBytes(iplMenuFloatyWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        IplMenuFloatyWidget iplMenuFloatyWidget = (IplMenuFloatyWidget) obj;
        int iE = iplMenuFloatyWidget.unknownFields().e();
        if (!Intrinsics.e(iplMenuFloatyWidget.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, iplMenuFloatyWidget.getWidget_id());
        }
        if (!Intrinsics.e(iplMenuFloatyWidget.getAnchor_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, iplMenuFloatyWidget.getAnchor_icon());
        }
        if (!Intrinsics.e(iplMenuFloatyWidget.getBackground_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, iplMenuFloatyWidget.getBackground_color());
        }
        if (!Intrinsics.e(iplMenuFloatyWidget.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, iplMenuFloatyWidget.getText_color());
        }
        if (iplMenuFloatyWidget.getPopup_config() != null) {
            iE += PopupConfig.ADAPTER.encodedSizeWithTag(5, iplMenuFloatyWidget.getPopup_config());
        }
        if (iplMenuFloatyWidget.getPoll_config() != null) {
            iE += PollConfig.ADAPTER.encodedSizeWithTag(6, iplMenuFloatyWidget.getPoll_config());
        }
        if (iplMenuFloatyWidget.getOffer_end_timestamp() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(7, Long.valueOf(iplMenuFloatyWidget.getOffer_end_timestamp()));
        }
        return !Intrinsics.e(iplMenuFloatyWidget.getFloaty_type(), IplFloatyWidget.FloatyType.FLOATY_TYPE_INVALID.INSTANCE) ? IplFloatyWidget.FloatyType.ADAPTER.encodedSizeWithTag(8, iplMenuFloatyWidget.getFloaty_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        IplMenuFloatyWidget iplMenuFloatyWidget = (IplMenuFloatyWidget) obj;
        PopupConfig popup_config = iplMenuFloatyWidget.getPopup_config();
        PopupConfig popupConfigRedact = popup_config != null ? PopupConfig.ADAPTER.redact(popup_config) : null;
        PollConfig poll_config = iplMenuFloatyWidget.getPoll_config();
        return IplMenuFloatyWidget.a(iplMenuFloatyWidget, popupConfigRedact, poll_config != null ? PollConfig.ADAPTER.redact(poll_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        IplMenuFloatyWidget iplMenuFloatyWidget = (IplMenuFloatyWidget) obj;
        reverseProtoWriter.writeBytes(iplMenuFloatyWidget.unknownFields());
        if (!Intrinsics.e(iplMenuFloatyWidget.getFloaty_type(), IplFloatyWidget.FloatyType.FLOATY_TYPE_INVALID.INSTANCE)) {
            IplFloatyWidget.FloatyType.ADAPTER.encodeWithTag(reverseProtoWriter, 8, iplMenuFloatyWidget.getFloaty_type());
        }
        if (iplMenuFloatyWidget.getOffer_end_timestamp() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 7, Long.valueOf(iplMenuFloatyWidget.getOffer_end_timestamp()));
        }
        if (iplMenuFloatyWidget.getPoll_config() != null) {
            PollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 6, iplMenuFloatyWidget.getPoll_config());
        }
        if (iplMenuFloatyWidget.getPopup_config() != null) {
            PopupConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 5, iplMenuFloatyWidget.getPopup_config());
        }
        if (!Intrinsics.e(iplMenuFloatyWidget.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, iplMenuFloatyWidget.getText_color());
        }
        if (!Intrinsics.e(iplMenuFloatyWidget.getBackground_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, iplMenuFloatyWidget.getBackground_color());
        }
        if (!Intrinsics.e(iplMenuFloatyWidget.getAnchor_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, iplMenuFloatyWidget.getAnchor_icon());
        }
        if (Intrinsics.e(iplMenuFloatyWidget.getWidget_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, iplMenuFloatyWidget.getWidget_id());
    }
}
