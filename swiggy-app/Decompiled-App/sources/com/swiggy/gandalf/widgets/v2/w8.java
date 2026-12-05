package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w8 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        long jLongValue = 0;
        String strDecode = "";
        boolean zBooleanValue = false;
        while (true) {
            long j2 = jLongValue;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new GiftRevealWidget.Timer(zBooleanValue, j2, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag == 1) {
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                } else if (iNextTag != 2) {
                    if (iNextTag != 4) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                    }
                }
            }
            jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GiftRevealWidget.Timer timer = (GiftRevealWidget.Timer) obj;
        if (timer.getIs_timer_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(timer.getIs_timer_enabled()));
        }
        if (timer.getExpires_in_seconds() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(timer.getExpires_in_seconds()));
        }
        if (!Intrinsics.e(timer.getPrefix_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, timer.getPrefix_text());
        }
        protoWriter.writeBytes(timer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GiftRevealWidget.Timer timer = (GiftRevealWidget.Timer) obj;
        int iE = timer.unknownFields().e();
        if (timer.getIs_timer_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(timer.getIs_timer_enabled()));
        }
        if (timer.getExpires_in_seconds() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(timer.getExpires_in_seconds()));
        }
        return !Intrinsics.e(timer.getPrefix_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, timer.getPrefix_text()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return GiftRevealWidget.Timer.a((GiftRevealWidget.Timer) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GiftRevealWidget.Timer timer = (GiftRevealWidget.Timer) obj;
        reverseProtoWriter.writeBytes(timer.unknownFields());
        if (!Intrinsics.e(timer.getPrefix_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, timer.getPrefix_text());
        }
        if (timer.getExpires_in_seconds() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(timer.getExpires_in_seconds()));
        }
        if (timer.getIs_timer_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(timer.getIs_timer_enabled()));
        }
    }
}
