package com.newrelic.mobile.fbs.jserror;

import androidx.compose.ui.unit.a;
import com.newrelic.com.google.flatbuffers.FlatBufferBuilder;
import com.newrelic.com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class Frame extends Table {
    public static void addColumn(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addInt(3, i2, 0);
    }

    public static void addFileName(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(1, i2, 0);
    }

    public static void addLineNumber(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addInt(2, i2, 0);
    }

    public static void addMethod(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(0, i2, 0);
    }

    public static int createFrame(FlatBufferBuilder flatBufferBuilder, int i2, int i3, int i4, int i5) {
        flatBufferBuilder.startObject(4);
        addColumn(flatBufferBuilder, i5);
        addLineNumber(flatBufferBuilder, i4);
        addFileName(flatBufferBuilder, i3);
        addMethod(flatBufferBuilder, i2);
        return endFrame(flatBufferBuilder);
    }

    public static int endFrame(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endObject();
    }

    public static Frame getRootAsFrame(ByteBuffer byteBuffer, Frame frame) {
        return frame.__assign(byteBuffer.position() + a.b(byteBuffer, ByteOrder.LITTLE_ENDIAN), byteBuffer);
    }

    public static void startFrame(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startObject(4);
    }

    public Frame __assign(int i2, ByteBuffer byteBuffer) {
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

    public int column() {
        int i__offset = __offset(10);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public String fileName() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer fileNameAsByteBuffer() {
        return __vector_as_bytebuffer(6, 1);
    }

    public ByteBuffer fileNameInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 1);
    }

    public int lineNumber() {
        int i__offset = __offset(8);
        if (i__offset != 0) {
            return this.bb.getInt(i__offset + this.bb_pos);
        }
        return 0;
    }

    public String method() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer methodAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer methodInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public boolean mutateColumn(int i2) {
        int i__offset = __offset(10);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putInt(i__offset + this.bb_pos, i2);
        return true;
    }

    public boolean mutateLineNumber(int i2) {
        int i__offset = __offset(8);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putInt(i__offset + this.bb_pos, i2);
        return true;
    }

    public static Frame getRootAsFrame(ByteBuffer byteBuffer) {
        return getRootAsFrame(byteBuffer, new Frame());
    }
}
