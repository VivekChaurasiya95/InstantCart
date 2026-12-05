package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Timer.Content contentDecode = null;
        boolean zBooleanValue = false;
        long jLongValue = 0;
        Timer.Content contentDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Timer(zBooleanValue, jLongValue, strDecode, contentDecode, contentDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                jLongValue = ProtoAdapter.INT64.decode(protoReader).longValue();
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                contentDecode = Timer.Content.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                contentDecode2 = Timer.Content.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Timer timer = (Timer) obj;
        if (timer.getIs_timer_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(timer.getIs_timer_enabled()));
        }
        if (timer.getEnd_timestamp() != 0) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(timer.getEnd_timestamp()));
        }
        if (!Intrinsics.e(timer.getFormat(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, timer.getFormat());
        }
        if (timer.getDefault() != null) {
            Timer.Content.ADAPTER.encodeWithTag(protoWriter, 4, timer.getDefault());
        }
        if (timer.getExpired() != null) {
            Timer.Content.ADAPTER.encodeWithTag(protoWriter, 5, timer.getExpired());
        }
        protoWriter.writeBytes(timer.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Timer timer = (Timer) obj;
        int iE = timer.unknownFields().e();
        if (timer.getIs_timer_enabled()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(timer.getIs_timer_enabled()));
        }
        if (timer.getEnd_timestamp() != 0) {
            iE += ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(timer.getEnd_timestamp()));
        }
        if (!Intrinsics.e(timer.getFormat(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, timer.getFormat());
        }
        if (timer.getDefault() != null) {
            iE += Timer.Content.ADAPTER.encodedSizeWithTag(4, timer.getDefault());
        }
        return timer.getExpired() != null ? Timer.Content.ADAPTER.encodedSizeWithTag(5, timer.getExpired()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Timer timer = (Timer) obj;
        Timer.Content content = timer.getDefault();
        Timer.Content contentRedact = content != null ? Timer.Content.ADAPTER.redact(content) : null;
        Timer.Content expired = timer.getExpired();
        return Timer.a(timer, contentRedact, expired != null ? Timer.Content.ADAPTER.redact(expired) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Timer timer = (Timer) obj;
        reverseProtoWriter.writeBytes(timer.unknownFields());
        if (timer.getExpired() != null) {
            Timer.Content.ADAPTER.encodeWithTag(reverseProtoWriter, 5, timer.getExpired());
        }
        if (timer.getDefault() != null) {
            Timer.Content.ADAPTER.encodeWithTag(reverseProtoWriter, 4, timer.getDefault());
        }
        if (!Intrinsics.e(timer.getFormat(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, timer.getFormat());
        }
        if (timer.getEnd_timestamp() != 0) {
            ProtoAdapter.INT64.encodeWithTag(reverseProtoWriter, 2, Long.valueOf(timer.getEnd_timestamp()));
        }
        if (timer.getIs_timer_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(timer.getIs_timer_enabled()));
        }
    }
}
