package com.newrelic.mobile.fbs;

import androidx.compose.ui.unit.a;
import com.newrelic.com.google.flatbuffers.FlatBufferBuilder;
import com.newrelic.com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class LongSessionAttribute extends Table {
    public static LongSessionAttribute __lookup_by_key(LongSessionAttribute longSessionAttribute, int i2, String str, ByteBuffer byteBuffer) {
        byte[] bytes = str.getBytes(Table.UTF8_CHARSET.get());
        int i3 = byteBuffer.getInt(i2 - 4);
        int i4 = 0;
        while (i3 != 0) {
            int i5 = i3 / 2;
            int i__indirect = Table.__indirect(((i4 + i5) * 4) + i2, byteBuffer);
            int iCompareStrings = Table.compareStrings(Table.__offset(4, byteBuffer.capacity() - i__indirect, byteBuffer), bytes, byteBuffer);
            if (iCompareStrings > 0) {
                i3 = i5;
            } else {
                if (iCompareStrings >= 0) {
                    if (longSessionAttribute == null) {
                        longSessionAttribute = new LongSessionAttribute();
                    }
                    return longSessionAttribute.__assign(i__indirect, byteBuffer);
                }
                int i6 = i5 + 1;
                i4 += i6;
                i3 -= i6;
            }
        }
        return null;
    }

    public static void addName(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(0, i2, 0);
    }

    public static void addValue(FlatBufferBuilder flatBufferBuilder, long j2) {
        flatBufferBuilder.addLong(1, j2, 0L);
    }

    public static int createLongSessionAttribute(FlatBufferBuilder flatBufferBuilder, int i2, long j2) {
        flatBufferBuilder.startObject(2);
        addValue(flatBufferBuilder, j2);
        addName(flatBufferBuilder, i2);
        return endLongSessionAttribute(flatBufferBuilder);
    }

    public static int endLongSessionAttribute(FlatBufferBuilder flatBufferBuilder) {
        int iEndObject = flatBufferBuilder.endObject();
        flatBufferBuilder.required(iEndObject, 4);
        return iEndObject;
    }

    public static LongSessionAttribute getRootAsLongSessionAttribute(ByteBuffer byteBuffer, LongSessionAttribute longSessionAttribute) {
        return longSessionAttribute.__assign(byteBuffer.position() + a.b(byteBuffer, ByteOrder.LITTLE_ENDIAN), byteBuffer);
    }

    public static void startLongSessionAttribute(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startObject(2);
    }

    public LongSessionAttribute __assign(int i2, ByteBuffer byteBuffer) {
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

    @Override // com.newrelic.com.google.flatbuffers.Table
    public int keysCompare(Integer num, Integer num2, ByteBuffer byteBuffer) {
        return Table.compareStrings(Table.__offset(4, num.intValue(), byteBuffer), Table.__offset(4, num2.intValue(), byteBuffer), byteBuffer);
    }

    public boolean mutateValue(long j2) {
        int i__offset = __offset(6);
        if (i__offset == 0) {
            return false;
        }
        this.bb.putLong(i__offset + this.bb_pos, j2);
        return true;
    }

    public String name() {
        int i__offset = __offset(4);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer nameAsByteBuffer() {
        return __vector_as_bytebuffer(4, 1);
    }

    public ByteBuffer nameInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 4, 1);
    }

    public long value() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return this.bb.getLong(i__offset + this.bb_pos);
        }
        return 0L;
    }

    public static LongSessionAttribute getRootAsLongSessionAttribute(ByteBuffer byteBuffer) {
        return getRootAsLongSessionAttribute(byteBuffer, new LongSessionAttribute());
    }
}
