package com.newrelic.mobile.fbs;

import androidx.compose.ui.unit.a;
import com.newrelic.com.google.flatbuffers.FlatBufferBuilder;
import com.newrelic.com.google.flatbuffers.Table;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public final class StringSessionAttribute extends Table {
    public static StringSessionAttribute __lookup_by_key(StringSessionAttribute stringSessionAttribute, int i2, String str, ByteBuffer byteBuffer) {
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
                    if (stringSessionAttribute == null) {
                        stringSessionAttribute = new StringSessionAttribute();
                    }
                    return stringSessionAttribute.__assign(i__indirect, byteBuffer);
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

    public static void addValue(FlatBufferBuilder flatBufferBuilder, int i2) {
        flatBufferBuilder.addOffset(1, i2, 0);
    }

    public static int createStringSessionAttribute(FlatBufferBuilder flatBufferBuilder, int i2, int i3) {
        flatBufferBuilder.startObject(2);
        addValue(flatBufferBuilder, i3);
        addName(flatBufferBuilder, i2);
        return endStringSessionAttribute(flatBufferBuilder);
    }

    public static int endStringSessionAttribute(FlatBufferBuilder flatBufferBuilder) {
        int iEndObject = flatBufferBuilder.endObject();
        flatBufferBuilder.required(iEndObject, 4);
        return iEndObject;
    }

    public static StringSessionAttribute getRootAsStringSessionAttribute(ByteBuffer byteBuffer, StringSessionAttribute stringSessionAttribute) {
        return stringSessionAttribute.__assign(byteBuffer.position() + a.b(byteBuffer, ByteOrder.LITTLE_ENDIAN), byteBuffer);
    }

    public static void startStringSessionAttribute(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startObject(2);
    }

    public StringSessionAttribute __assign(int i2, ByteBuffer byteBuffer) {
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

    public String value() {
        int i__offset = __offset(6);
        if (i__offset != 0) {
            return __string(i__offset + this.bb_pos);
        }
        return null;
    }

    public ByteBuffer valueAsByteBuffer() {
        return __vector_as_bytebuffer(6, 1);
    }

    public ByteBuffer valueInByteBuffer(ByteBuffer byteBuffer) {
        return __vector_in_bytebuffer(byteBuffer, 6, 1);
    }

    public static StringSessionAttribute getRootAsStringSessionAttribute(ByteBuffer byteBuffer) {
        return getRootAsStringSessionAttribute(byteBuffer, new StringSessionAttribute());
    }
}
