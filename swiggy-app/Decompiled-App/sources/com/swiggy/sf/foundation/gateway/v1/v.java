package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class v extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        NudgeInfo nudgeInfoDecode = null;
        String strDecode6 = strDecode5;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new NotificationBody(strDecode, strDecode6, strDecode2, strDecode3, nudgeInfoDecode, strDecode4, strDecode5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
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
                    nudgeInfoDecode = NudgeInfo.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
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
        NotificationBody notificationBody = (NotificationBody) obj;
        if (!Intrinsics.e(notificationBody.getNudge_priority(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, notificationBody.getNudge_priority());
        }
        if (!Intrinsics.e(notificationBody.getNudge_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, notificationBody.getNudge_type());
        }
        if (!Intrinsics.e(notificationBody.getTarget_screen(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, notificationBody.getTarget_screen());
        }
        if (!Intrinsics.e(notificationBody.getTrigger_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, notificationBody.getTrigger_name());
        }
        if (notificationBody.getNudge_info() != null) {
            NudgeInfo.ADAPTER.encodeWithTag(protoWriter, 5, notificationBody.getNudge_info());
        }
        if (!Intrinsics.e(notificationBody.getTarget_address_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, notificationBody.getTarget_address_id());
        }
        if (!Intrinsics.e(notificationBody.getTrigger_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, notificationBody.getTrigger_type());
        }
        protoWriter.writeBytes(notificationBody.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NotificationBody notificationBody = (NotificationBody) obj;
        int iE = notificationBody.unknownFields().e();
        if (!Intrinsics.e(notificationBody.getNudge_priority(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, notificationBody.getNudge_priority());
        }
        if (!Intrinsics.e(notificationBody.getNudge_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, notificationBody.getNudge_type());
        }
        if (!Intrinsics.e(notificationBody.getTarget_screen(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, notificationBody.getTarget_screen());
        }
        if (!Intrinsics.e(notificationBody.getTrigger_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, notificationBody.getTrigger_name());
        }
        if (notificationBody.getNudge_info() != null) {
            iE += NudgeInfo.ADAPTER.encodedSizeWithTag(5, notificationBody.getNudge_info());
        }
        if (!Intrinsics.e(notificationBody.getTarget_address_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, notificationBody.getTarget_address_id());
        }
        return !Intrinsics.e(notificationBody.getTrigger_type(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(7, notificationBody.getTrigger_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NotificationBody notificationBody = (NotificationBody) obj;
        NudgeInfo nudge_info = notificationBody.getNudge_info();
        return NotificationBody.a(notificationBody, nudge_info != null ? NudgeInfo.ADAPTER.redact(nudge_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NotificationBody notificationBody = (NotificationBody) obj;
        reverseProtoWriter.writeBytes(notificationBody.unknownFields());
        if (!Intrinsics.e(notificationBody.getTrigger_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, notificationBody.getTrigger_type());
        }
        if (!Intrinsics.e(notificationBody.getTarget_address_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, notificationBody.getTarget_address_id());
        }
        if (notificationBody.getNudge_info() != null) {
            NudgeInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, notificationBody.getNudge_info());
        }
        if (!Intrinsics.e(notificationBody.getTrigger_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, notificationBody.getTrigger_name());
        }
        if (!Intrinsics.e(notificationBody.getTarget_screen(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, notificationBody.getTarget_screen());
        }
        if (!Intrinsics.e(notificationBody.getNudge_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, notificationBody.getNudge_type());
        }
        if (Intrinsics.e(notificationBody.getNudge_priority(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, notificationBody.getNudge_priority());
    }
}
