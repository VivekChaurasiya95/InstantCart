package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        NotificationBody notificationBodyDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Nudge(strDecode, notificationBodyDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                notificationBodyDecode = NotificationBody.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Nudge nudge = (Nudge) obj;
        if (!Intrinsics.e(nudge.getNudge_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, nudge.getNudge_id());
        }
        if (nudge.getNotification_body() != null) {
            NotificationBody.ADAPTER.encodeWithTag(protoWriter, 2, nudge.getNotification_body());
        }
        protoWriter.writeBytes(nudge.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Nudge nudge = (Nudge) obj;
        int iE = nudge.unknownFields().e();
        if (!Intrinsics.e(nudge.getNudge_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, nudge.getNudge_id());
        }
        return nudge.getNotification_body() != null ? NotificationBody.ADAPTER.encodedSizeWithTag(2, nudge.getNotification_body()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Nudge nudge = (Nudge) obj;
        NotificationBody notification_body = nudge.getNotification_body();
        return Nudge.a(nudge, notification_body != null ? NotificationBody.ADAPTER.redact(notification_body) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Nudge nudge = (Nudge) obj;
        reverseProtoWriter.writeBytes(nudge.unknownFields());
        if (nudge.getNotification_body() != null) {
            NotificationBody.ADAPTER.encodeWithTag(reverseProtoWriter, 2, nudge.getNotification_body());
        }
        if (Intrinsics.e(nudge.getNudge_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, nudge.getNudge_id());
    }
}
