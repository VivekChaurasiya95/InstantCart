package com.newrelic.com.google.flatbuffers;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public class Table {
    public static final ThreadLocal<Charset> UTF8_CHARSET = new ThreadLocal<Charset>() { // from class: com.newrelic.com.google.flatbuffers.Table.1
        @Override // java.lang.ThreadLocal
        public Charset initialValue() {
            return Charset.forName("UTF-8");
        }
    };
    protected ByteBuffer bb;
    protected int bb_pos;
    Utf8 utf8 = Utf8.getDefault();
    protected int vtable_size;
    protected int vtable_start;

    public static boolean __has_identifier(ByteBuffer byteBuffer, String str) {
        if (str.length() != 4) {
            kotlinx.io.a.d("FlatBuffers: file identifier must be length 4");
            return false;
        }
        for (int i2 = 0; i2 < 4; i2++) {
            if (str.charAt(i2) != ((char) byteBuffer.get(byteBuffer.position() + 4 + i2))) {
                return false;
            }
        }
        return true;
    }

    public static int __offset(int i2, int i3, ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity() - i3;
        return byteBuffer.getShort((i2 + iCapacity) - byteBuffer.getInt(iCapacity)) + iCapacity;
    }

    public static int compareStrings(int i2, int i3, ByteBuffer byteBuffer) {
        int i4 = byteBuffer.getInt(i2) + i2;
        int i5 = byteBuffer.getInt(i3) + i3;
        int i6 = byteBuffer.getInt(i4);
        int i7 = byteBuffer.getInt(i5);
        int i8 = i4 + 4;
        int i9 = i5 + 4;
        int iMin = Math.min(i6, i7);
        for (int i10 = 0; i10 < iMin; i10++) {
            int i11 = i10 + i8;
            int i12 = i10 + i9;
            if (byteBuffer.get(i11) != byteBuffer.get(i12)) {
                return byteBuffer.get(i11) - byteBuffer.get(i12);
            }
        }
        return i6 - i7;
    }

    public int __indirect(int i2) {
        return this.bb.getInt(i2) + i2;
    }

    public void __reset() {
        this.bb = null;
        this.bb_pos = 0;
        this.vtable_start = 0;
        this.vtable_size = 0;
    }

    public String __string(int i2) {
        int i3 = this.bb.getInt(i2) + i2;
        return this.utf8.decodeUtf8(this.bb, i3 + 4, this.bb.getInt(i3));
    }

    public Table __union(Table table, int i2) {
        int i3 = i2 + this.bb_pos;
        int i4 = this.bb.getInt(i3) + i3;
        table.bb_pos = i4;
        table.bb = this.bb;
        int i5 = i4 - this.bb.getInt(i4);
        table.vtable_start = i5;
        table.vtable_size = this.bb.getShort(i5);
        return table;
    }

    public int __vector(int i2) {
        int i3 = i2 + this.bb_pos;
        return this.bb.getInt(i3) + i3 + 4;
    }

    public ByteBuffer __vector_as_bytebuffer(int i2, int i3) {
        int i__offset = __offset(i2);
        if (i__offset == 0) {
            return null;
        }
        ByteBuffer byteBufferOrder = this.bb.duplicate().order(ByteOrder.LITTLE_ENDIAN);
        int i__vector = __vector(i__offset);
        byteBufferOrder.position(i__vector);
        byteBufferOrder.limit((__vector_len(i__offset) * i3) + i__vector);
        return byteBufferOrder;
    }

    public ByteBuffer __vector_in_bytebuffer(ByteBuffer byteBuffer, int i2, int i3) {
        int i__offset = __offset(i2);
        if (i__offset == 0) {
            return null;
        }
        int i__vector = __vector(i__offset);
        byteBuffer.rewind();
        byteBuffer.limit((__vector_len(i__offset) * i3) + i__vector);
        byteBuffer.position(i__vector);
        return byteBuffer;
    }

    public int __vector_len(int i2) {
        int i3 = i2 + this.bb_pos;
        return this.bb.getInt(this.bb.getInt(i3) + i3);
    }

    public ByteBuffer getByteBuffer() {
        return this.bb;
    }

    public int keysCompare(Integer num, Integer num2, ByteBuffer byteBuffer) {
        return 0;
    }

    public void sortTables(int[] iArr, final ByteBuffer byteBuffer) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            numArr[i2] = Integer.valueOf(iArr[i2]);
        }
        Arrays.sort(numArr, new Comparator<Integer>() { // from class: com.newrelic.com.google.flatbuffers.Table.2
            @Override // java.util.Comparator
            public int compare(Integer num, Integer num2) {
                return Table.this.keysCompare(num, num2, byteBuffer);
            }
        });
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = numArr[i3].intValue();
        }
    }

    public static int __indirect(int i2, ByteBuffer byteBuffer) {
        return byteBuffer.getInt(i2) + i2;
    }

    public int __offset(int i2) {
        if (i2 < this.vtable_size) {
            return this.bb.getShort(this.vtable_start + i2);
        }
        return 0;
    }

    public static int compareStrings(int i2, byte[] bArr, ByteBuffer byteBuffer) {
        int i3 = byteBuffer.getInt(i2) + i2;
        int i4 = byteBuffer.getInt(i3);
        int length = bArr.length;
        int i5 = i3 + 4;
        int iMin = Math.min(i4, length);
        for (int i6 = 0; i6 < iMin; i6++) {
            int i7 = i6 + i5;
            if (byteBuffer.get(i7) != bArr[i6]) {
                return byteBuffer.get(i7) - bArr[i6];
            }
        }
        return i4 - length;
    }
}
