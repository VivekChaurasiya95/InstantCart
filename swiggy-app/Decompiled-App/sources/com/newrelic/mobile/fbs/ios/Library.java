package com.newrelic.mobile.fbs.ios;

import androidx.compose.ui.unit.a;
import com.newrelic.com.google.flatbuffers.FlatBufferBuilder;
import com.newrelic.com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class Library extends Table {
    public static void addAddress(FlatBufferBuilder flatBufferBuilder, long j2) {
        flatBufferBuilder.addLong(2, j2, 0L);
    }

    public static void addArch(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addByte(4, (byte) i2, 0);
    }

    public static void addPath(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(6, i2, 0);
    }

    public static void addSize(FlatBufferBuilder flatBufferBuilder, long j2) {
        flatBufferBuilder.addLong(5, j2, 0L);
    }

    public static void addUserLibrary(FlatBufferBuilder flatBufferBuilder, boolean z) {
        flatBufferBuilder.addBoolean(3, z, false);
    }

    public static void addUuidHigh(FlatBufferBuilder flatBufferBuilder, long j2) {
        flatBufferBuilder.addLong(1, j2, 0L);
    }

    public static void addUuidLow(FlatBufferBuilder flatBufferBuilder, long j2) {
        flatBufferBuilder.addLong(0, j2, 0L);
    }

    public static int createLibrary(FlatBufferBuilder flatBufferBuilder, long j2, long j3, long j4, boolean z, int i2, long j5, int i3) {
        flatBufferBuilder.startObject(7);
        addSize(flatBufferBuilder, j5);
        addAddress(flatBufferBuilder, j4);
        addUuidHigh(flatBufferBuilder, j3);
        addUuidLow(flatBufferBuilder, j2);
        addPath(flatBufferBuilder, i3);
        addArch(flatBufferBuilder, i2);
        addUserLibrary(flatBufferBuilder, z);
        return endLibrary(flatBufferBuilder);
    }

    public static int endLibrary(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endObject();
    }

    public static void finishLibraryBuffer(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.finish(i2);
    }

    public static void finishSizePrefixedLibraryBuffer(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.finishSizePrefixed(i2);
    }

    public static Library getRootAsLibrary(ByteBuffer byteBuffer, Library library) {
        return library.__assign(byteBuffer.position() + a.b(byteBuffer, ByteOrder.LITTLE_ENDIAN), byteBuffer);
    }

    public static void startLibrary(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startObject(7);
    }

    public Library __assign(int i2, ByteBuffer byteBuffer) {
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

    public long address() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public int arch() {
        int i__offset = __offset(12);
        if (i__offset != 0) {
            return this.bb.get(i__offset + this.bb_pos) & 255;
        }
        return 0;
    }

    public boolean mutateAddress(long j2) {
        int i__offset = __offset(8);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putLong(i__offset + this.bb_pos, j2);
        return true;
    }

    public boolean mutateArch(int i2) {
        int i__offset = __offset(12);
        if (i__offset == 0) {
            return false;
        }
        this.bb.put(i__offset + this.bb_pos, (byte) i2);
        return true;
    }

    public boolean mutateSize(long j2) {
        int i__offset = __offset(14);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putLong(i__offset + this.bb_pos, j2);
        return true;
    }

    public boolean mutateUserLibrary(boolean z) {
        int i__offset = __offset(10);
        if (i__offset == 0) {
            return false;
        }
        this.bb.put(i__offset + this.bb_pos, z ? (byte) 1 : (byte) 0);
        return true;
    }

    public boolean mutateUuidHigh(long j2) {
        int i__offset = __offset(6);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putLong(i__offset + this.bb_pos, j2);
        return true;
    }

    public boolean mutateUuidLow(long j2) {
        int i__offset = __offset(4);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putLong(i__offset + this.bb_pos, j2);
        return true;
    }

    public String path() {
        int i__offset = __offset(16);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer pathAsByteBuffer() {
        return __vector_as_bytebuffer(16, 1);
    }

    public ByteBuffer pathInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 16, 1);
    }

    public long size() {
        int i__offset = __offset(14);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public boolean userLibrary() {
        int i__offset = __offset(10);
        return (i__offset == 0 || this.bb.get(i__offset + this.bb_pos) == 0) ? false : true;
    }

    public long uuidHigh() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public long uuidLow() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public static Library getRootAsLibrary(ByteBuffer byteBuffer) {
        return getRootAsLibrary(byteBuffer, new Library());
    }
}
