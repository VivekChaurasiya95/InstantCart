package com.newrelic.mobile.fbs;

import androidx.compose.ui.unit.a;
import com.newrelic.com.google.flatbuffers.FlatBufferBuilder;
import com.newrelic.com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class RequestInformation extends Table {
    public static void addRequestAddress(FlatBufferBuilder flatBufferBuilder, long j2) {
        flatBufferBuilder.addInt(1, (int) j2, 0);
    }

    public static void addRequestTimestampMs(FlatBufferBuilder flatBufferBuilder, long j2) {
        flatBufferBuilder.addLong(0, j2, 0L);
    }

    public static int createRequestInformation(FlatBufferBuilder flatBufferBuilder, long j2, long j3) {
        flatBufferBuilder.startObject(2);
        addRequestTimestampMs(flatBufferBuilder, j2);
        addRequestAddress(flatBufferBuilder, j3);
        return endRequestInformation(flatBufferBuilder);
    }

    public static int endRequestInformation(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endObject();
    }

    public static RequestInformation getRootAsRequestInformation(ByteBuffer byteBuffer, RequestInformation requestInformation) {
        return requestInformation.__assign(byteBuffer.position() + a.b(byteBuffer, ByteOrder.LITTLE_ENDIAN), byteBuffer);
    }

    public static void startRequestInformation(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startObject(2);
    }

    public RequestInformation __assign(int i2, ByteBuffer byteBuffer) {
        __init(i2, byteBuffer);
        return this;
    }

    public void __init(int i2, ByteBuffer byteBuffer) {
        this.bb_pos = i2;
        this.bb = byteBuffer;
        int i3 = i2 - byteBuffer.getInt(i2);
        this.vtable_start = i3;
        this.vtable_size = this.bb.getShort(i3);
    }

    public boolean mutateRequestAddress(long j2) {
        int i__offset = __offset(6);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putInt(i__offset + this.bb_pos, (int) j2);
        return true;
    }

    public boolean mutateRequestTimestampMs(long j2) {
        int i__offset = __offset(4);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putLong(i__offset + this.bb_pos, j2);
        return true;
    }

    public long requestAddress() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return ((long) this.bb.getInt(i__offset + this.bb_pos)) & 4294967295L;
        }
        return 0L;
    }

    public long requestTimestampMs() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public static RequestInformation getRootAsRequestInformation(ByteBuffer byteBuffer) {
        return getRootAsRequestInformation(byteBuffer, new RequestInformation());
    }
}
