package com.newrelic.mobile.fbs.models;

import androidx.compose.ui.unit.a;
import com.newrelic.com.google.flatbuffers.FlatBufferBuilder;
import com.newrelic.com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class InteractionTraceBundle extends Table {
    public static void addAccountId(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addInt(0, i2, 0);
    }

    public static void addAppId(FlatBufferBuilder flatBufferBuilder, long j2) {
        flatBufferBuilder.addLong(1, j2, 0L);
    }

    public static void addAppVersionId(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addInt(2, i2, 0);
    }

    public static void addCountryCode(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(3, i2, 0);
    }

    public static void addDevice(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(4, i2, 0);
    }

    public static void addDispatcher(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(7, i2, 0);
    }

    public static void addEntityGuid(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(6, i2, 0);
    }

    public static void addInteractionTraces(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(8, i2, 0);
    }

    public static void addOs(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(5, i2, 0);
    }

    public static int createInteractionTraceBundle(FlatBufferBuilder flatBufferBuilder, int i2, long j2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        flatBufferBuilder.startObject(9);
        addAppId(flatBufferBuilder, j2);
        addInteractionTraces(flatBufferBuilder, i9);
        addDispatcher(flatBufferBuilder, i8);
        addEntityGuid(flatBufferBuilder, i7);
        addOs(flatBufferBuilder, i6);
        addDevice(flatBufferBuilder, i5);
        addCountryCode(flatBufferBuilder, i4);
        addAppVersionId(flatBufferBuilder, i3);
        addAccountId(flatBufferBuilder, i2);
        return endInteractionTraceBundle(flatBufferBuilder);
    }

    public static int createInteractionTracesVector(FlatBufferBuilder flatBufferBuilder, int[] iArr) {
        flatBufferBuilder.startVector(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            flatBufferBuilder.addOffset(iArr[length]);
        }
        return flatBufferBuilder.endVector();
    }

    public static int endInteractionTraceBundle(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endObject();
    }

    public static void finishInteractionTraceBundleBuffer(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.finish(i2);
    }

    public static void finishSizePrefixedInteractionTraceBundleBuffer(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.finishSizePrefixed(i2);
    }

    public static InteractionTraceBundle getRootAsInteractionTraceBundle(ByteBuffer byteBuffer, InteractionTraceBundle interactionTraceBundle) {
        return interactionTraceBundle.__assign(byteBuffer.position() + a.b(byteBuffer, ByteOrder.LITTLE_ENDIAN), byteBuffer);
    }

    public static void startInteractionTraceBundle(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startObject(9);
    }

    public static void startInteractionTracesVector(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.startVector(4, i2, 4);
    }

    public InteractionTraceBundle __assign(int i2, ByteBuffer byteBuffer) {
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

    public int accountId() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public long appId() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public int appVersionId() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public String countryCode() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer countryCodeAsByteBuffer() {
        return __vector_as_bytebuffer(10, 1);
    }

    public ByteBuffer countryCodeInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 10, 1);
    }

    public String device() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer deviceAsByteBuffer() {
        return __vector_as_bytebuffer(12, 1);
    }

    public ByteBuffer deviceInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 12, 1);
    }

    public String dispatcher() {
        int i__offset = __offset(18);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer dispatcherAsByteBuffer() {
        return __vector_as_bytebuffer(18, 1);
    }

    public ByteBuffer dispatcherInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 18, 1);
    }

    public String entityGuid() {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer entityGuidAsByteBuffer() {
        return __vector_as_bytebuffer(16, 1);
    }

    public ByteBuffer entityGuidInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 16, 1);
    }

    public InteractionTrace interactionTraces(InteractionTrace interactionTrace, int i2) {
        int i__offset = __offset(20);
        if (i__offset == 0) {
            return null;
        }
        return interactionTrace.__assign(__indirect((i2 * 4) + __vector(i__offset)), this.bb);
    }

    public int interactionTracesLength() {
        int i__offset = __offset(20);
        if (i__offset != 0) {
            return __vector_len(i__offset);
        }
        return 0;
    }

    public boolean mutateAccountId(int i2) {
        int i__offset = __offset(4);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putInt(i__offset + this.bb_pos, i2);
        return true;
    }

    public boolean mutateAppId(long j2) {
        int i__offset = __offset(6);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putLong(i__offset + this.bb_pos, j2);
        return true;
    }

    public boolean mutateAppVersionId(int i2) {
        int i__offset = __offset(8);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putInt(i__offset + this.bb_pos, i2);
        return true;
    }

    public String os() {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer osAsByteBuffer() {
        return __vector_as_bytebuffer(14, 1);
    }

    public ByteBuffer osInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 14, 1);
    }

    public static InteractionTraceBundle getRootAsInteractionTraceBundle(ByteBuffer byteBuffer) {
        return getRootAsInteractionTraceBundle(byteBuffer, new InteractionTraceBundle());
    }

    public InteractionTrace interactionTraces(int i2) {
        return interactionTraces(new InteractionTrace(), i2);
    }
}
