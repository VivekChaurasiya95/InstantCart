package org.apache.commons.io.input.buffer;

import androidx.camera.camera2.internal.l;
import androidx.compose.runtime.f;
import com.google.gson.internal.c;
import defpackage.e;
import java.util.Objects;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes8.dex */
public class CircularByteBuffer {
    private final byte[] buffer;
    private int currentNumberOfBytes;
    private int endOffset;
    private int startOffset;

    public CircularByteBuffer(int i2) {
        this.buffer = IOUtils.byteArray(i2);
        this.startOffset = 0;
        this.endOffset = 0;
        this.currentNumberOfBytes = 0;
    }

    public void add(byte[] bArr, int i2, int i3) {
        Objects.requireNonNull(bArr, "Buffer");
        if (i2 < 0 || i2 >= bArr.length) {
            c.t(l.i(i2, "Illegal offset: "));
            return;
        }
        if (i3 < 0) {
            c.t(l.i(i3, "Illegal length: "));
            return;
        }
        if (this.currentNumberOfBytes + i3 > this.buffer.length) {
            e.f("No space available");
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            byte[] bArr2 = this.buffer;
            int i5 = this.endOffset;
            bArr2[i5] = bArr[i2 + i4];
            int i6 = i5 + 1;
            this.endOffset = i6;
            if (i6 == bArr2.length) {
                this.endOffset = 0;
            }
        }
        this.currentNumberOfBytes += i3;
    }

    public void clear() {
        this.startOffset = 0;
        this.endOffset = 0;
        this.currentNumberOfBytes = 0;
    }

    public int getCurrentNumberOfBytes() {
        return this.currentNumberOfBytes;
    }

    public int getSpace() {
        return this.buffer.length - this.currentNumberOfBytes;
    }

    public boolean hasBytes() {
        return this.currentNumberOfBytes > 0;
    }

    public boolean hasSpace(int i2) {
        return this.currentNumberOfBytes + i2 <= this.buffer.length;
    }

    public boolean peek(byte[] bArr, int i2, int i3) {
        Objects.requireNonNull(bArr, "Buffer");
        if (i2 < 0 || i2 >= bArr.length) {
            c.t(l.i(i2, "Illegal offset: "));
            return false;
        }
        if (i3 < 0 || i3 > this.buffer.length) {
            c.t(l.i(i3, "Illegal length: "));
            return false;
        }
        if (i3 < this.currentNumberOfBytes) {
            return false;
        }
        int i4 = this.startOffset;
        for (int i5 = 0; i5 < i3; i5++) {
            byte[] bArr2 = this.buffer;
            if (bArr2[i4] != bArr[i5 + i2]) {
                return false;
            }
            i4++;
            if (i4 == bArr2.length) {
                i4 = 0;
            }
        }
        return true;
    }

    public void read(byte[] bArr, int i2, int i3) {
        Objects.requireNonNull(bArr, "targetBuffer");
        if (i2 < 0 || i2 >= bArr.length) {
            c.t(l.i(i2, "Illegal offset: "));
            return;
        }
        if (i3 < 0 || i3 > this.buffer.length) {
            c.t(l.i(i3, "Illegal length: "));
            return;
        }
        int i4 = i2 + i3;
        if (i4 > bArr.length) {
            int length = bArr.length;
            StringBuilder sb = new StringBuilder("The supplied byte array contains only ");
            sb.append(length);
            sb.append(" bytes, but offset, and length would require ");
            sb.append(i4 - 1);
            throw new IllegalArgumentException(sb.toString());
        }
        if (this.currentNumberOfBytes < i3) {
            f.h("Currently, there are only ", this.currentNumberOfBytes, i3, "in the buffer, not ");
            return;
        }
        int i5 = 0;
        while (i5 < i3) {
            int i6 = i2 + 1;
            byte[] bArr2 = this.buffer;
            int i7 = this.startOffset;
            bArr[i2] = bArr2[i7];
            this.currentNumberOfBytes--;
            int i8 = i7 + 1;
            this.startOffset = i8;
            if (i8 == bArr2.length) {
                this.startOffset = 0;
            }
            i5++;
            i2 = i6;
        }
    }

    public boolean hasSpace() {
        return this.currentNumberOfBytes < this.buffer.length;
    }

    public CircularByteBuffer() {
        this(8192);
    }

    public void add(byte b) {
        int i2 = this.currentNumberOfBytes;
        byte[] bArr = this.buffer;
        if (i2 < bArr.length) {
            int i3 = this.endOffset;
            bArr[i3] = b;
            this.currentNumberOfBytes = i2 + 1;
            int i4 = i3 + 1;
            this.endOffset = i4;
            if (i4 == bArr.length) {
                this.endOffset = 0;
                return;
            }
            return;
        }
        e.f("No space available");
    }

    public byte read() {
        int i2 = this.currentNumberOfBytes;
        if (i2 > 0) {
            byte[] bArr = this.buffer;
            int i3 = this.startOffset;
            byte b = bArr[i3];
            this.currentNumberOfBytes = i2 - 1;
            int i4 = i3 + 1;
            this.startOffset = i4;
            if (i4 == bArr.length) {
                this.startOffset = 0;
            }
            return b;
        }
        e.f("No bytes available.");
        return (byte) 0;
    }
}
