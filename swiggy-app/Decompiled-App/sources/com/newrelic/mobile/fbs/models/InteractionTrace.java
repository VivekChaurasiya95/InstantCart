package com.newrelic.mobile.fbs.models;

import androidx.compose.ui.unit.a;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.com.google.flatbuffers.FlatBufferBuilder;
import com.newrelic.com.google.flatbuffers.Table;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class InteractionTrace extends Table {
    public static void addContent(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(5, i2, 0);
    }

    public static void addDuration(FlatBufferBuilder flatBufferBuilder, float f2) {
        flatBufferBuilder.addFloat(3, f2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    }

    public static void addEnd(FlatBufferBuilder flatBufferBuilder, long j2) {
        flatBufferBuilder.addLong(1, j2, 0L);
    }

    public static void addName(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(2, i2, 0);
    }

    public static void addProtocolVersion(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(4, i2, 0);
    }

    public static void addStart(FlatBufferBuilder flatBufferBuilder, long j2) {
        flatBufferBuilder.addLong(0, j2, 0L);
    }

    public static int createInteractionTrace(FlatBufferBuilder flatBufferBuilder, long j2, long j3, int i2, float f2, int i3, int i4) {
        flatBufferBuilder.startObject(6);
        addEnd(flatBufferBuilder, j3);
        addStart(flatBufferBuilder, j2);
        addContent(flatBufferBuilder, i4);
        addProtocolVersion(flatBufferBuilder, i3);
        addDuration(flatBufferBuilder, f2);
        addName(flatBufferBuilder, i2);
        return endInteractionTrace(flatBufferBuilder);
    }

    public static int endInteractionTrace(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endObject();
    }

    public static InteractionTrace getRootAsInteractionTrace(ByteBuffer byteBuffer, InteractionTrace interactionTrace) {
        return interactionTrace.__assign(byteBuffer.position() + a.b(byteBuffer, ByteOrder.LITTLE_ENDIAN), byteBuffer);
    }

    public static void startInteractionTrace(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startObject(6);
    }

    public InteractionTrace __assign(int i2, ByteBuffer byteBuffer) {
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

    public String content() {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer contentAsByteBuffer() {
        return __vector_as_bytebuffer(14, 1);
    }

    public ByteBuffer contentInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 14, 1);
    }

    public float duration() {
        int i__offset = __offset(10);
        return i__offset != 0 ? this.bb.getFloat(i__offset + this.bb_pos) : b.DEFAULT_ASPECT_RATIO;
    }

    public long end() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public boolean mutateDuration(float f2) {
        int i__offset = __offset(10);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putFloat(i__offset + this.bb_pos, f2);
        return true;
    }

    public boolean mutateEnd(long j2) {
        int i__offset = __offset(6);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putLong(i__offset + this.bb_pos, j2);
        return true;
    }

    public boolean mutateStart(long j2) {
        int i__offset = __offset(4);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putLong(i__offset + this.bb_pos, j2);
        return true;
    }

    public String name() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer nameAsByteBuffer() {
        return __vector_as_bytebuffer(8, 1);
    }

    public ByteBuffer nameInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 8, 1);
    }

    public String protocolVersion() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer protocolVersionAsByteBuffer() {
        return __vector_as_bytebuffer(12, 1);
    }

    public ByteBuffer protocolVersionInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 12, 1);
    }

    public long start() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public static InteractionTrace getRootAsInteractionTrace(ByteBuffer byteBuffer) {
        return getRootAsInteractionTrace(byteBuffer, new InteractionTrace());
    }
}
