package org.apache.commons.io.output;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.SequenceInputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.input.ClosedInputStream;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractByteArrayOutputStream extends OutputStream {
    static final int DEFAULT_SIZE = 1024;
    protected int count;
    private byte[] currentBuffer;
    private int currentBufferIndex;
    private int filledBufferSum;
    private final List<byte[]> buffers = new ArrayList();
    private boolean reuseBuffers = true;

    @FunctionalInterface
    public interface InputStreamConstructor<T extends InputStream> {
        T construct(byte[] bArr, int i2, int i3);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    public void needNewBuffer(int i2) {
        if (this.currentBufferIndex < this.buffers.size() - 1) {
            this.filledBufferSum += this.currentBuffer.length;
            int i3 = this.currentBufferIndex + 1;
            this.currentBufferIndex = i3;
            this.currentBuffer = this.buffers.get(i3);
            return;
        }
        byte[] bArr = this.currentBuffer;
        if (bArr == null) {
            this.filledBufferSum = 0;
        } else {
            i2 = Math.max(bArr.length << 1, i2 - this.filledBufferSum);
            this.filledBufferSum += this.currentBuffer.length;
        }
        this.currentBufferIndex++;
        byte[] bArrByteArray = IOUtils.byteArray(i2);
        this.currentBuffer = bArrByteArray;
        this.buffers.add(bArrByteArray);
    }

    public abstract void reset();

    public void resetImpl() {
        this.count = 0;
        this.filledBufferSum = 0;
        this.currentBufferIndex = 0;
        if (this.reuseBuffers) {
            this.currentBuffer = this.buffers.get(0);
            return;
        }
        this.currentBuffer = null;
        int length = this.buffers.get(0).length;
        this.buffers.clear();
        needNewBuffer(length);
        this.reuseBuffers = true;
    }

    public abstract int size();

    public abstract byte[] toByteArray();

    public byte[] toByteArrayImpl() {
        int i2 = this.count;
        if (i2 == 0) {
            return IOUtils.EMPTY_BYTE_ARRAY;
        }
        byte[] bArrByteArray = IOUtils.byteArray(i2);
        int i3 = 0;
        for (byte[] bArr : this.buffers) {
            int iMin = Math.min(bArr.length, i2);
            System.arraycopy(bArr, 0, bArrByteArray, i3, iMin);
            i3 += iMin;
            i2 -= iMin;
            if (i2 == 0) {
                break;
            }
        }
        return bArrByteArray;
    }

    public abstract InputStream toInputStream();

    public <T extends InputStream> InputStream toInputStream(InputStreamConstructor<T> inputStreamConstructor) {
        int i2 = this.count;
        if (i2 == 0) {
            return ClosedInputStream.INSTANCE;
        }
        ArrayList arrayList = new ArrayList(this.buffers.size());
        for (byte[] bArr : this.buffers) {
            int iMin = Math.min(bArr.length, i2);
            arrayList.add(inputStreamConstructor.construct(bArr, 0, iMin));
            i2 -= iMin;
            if (i2 == 0) {
                break;
            }
        }
        this.reuseBuffers = false;
        return new SequenceInputStream(Collections.enumeration(arrayList));
    }

    @Deprecated
    public String toString() {
        return new String(toByteArray(), Charset.defaultCharset());
    }

    public abstract int write(InputStream inputStream) throws IOException;

    @Override // java.io.OutputStream
    public abstract void write(int i2);

    @Override // java.io.OutputStream
    public abstract void write(byte[] bArr, int i2, int i3);

    public int writeImpl(InputStream inputStream) throws IOException {
        int i2 = this.count - this.filledBufferSum;
        byte[] bArr = this.currentBuffer;
        int i3 = inputStream.read(bArr, i2, bArr.length - i2);
        int i4 = 0;
        while (i3 != -1) {
            i4 += i3;
            i2 += i3;
            this.count += i3;
            byte[] bArr2 = this.currentBuffer;
            if (i2 == bArr2.length) {
                needNewBuffer(bArr2.length);
                i2 = 0;
            }
            byte[] bArr3 = this.currentBuffer;
            i3 = inputStream.read(bArr3, i2, bArr3.length - i2);
        }
        return i4;
    }

    public abstract void writeTo(OutputStream outputStream) throws IOException;

    public void writeToImpl(OutputStream outputStream) throws IOException {
        int i2 = this.count;
        for (byte[] bArr : this.buffers) {
            int iMin = Math.min(bArr.length, i2);
            outputStream.write(bArr, 0, iMin);
            i2 -= iMin;
            if (i2 == 0) {
                return;
            }
        }
    }

    public String toString(Charset charset) {
        return new String(toByteArray(), charset);
    }

    public String toString(String str) throws UnsupportedEncodingException {
        return new String(toByteArray(), str);
    }

    public void writeImpl(byte[] bArr, int i2, int i3) {
        int i4 = this.count;
        int i5 = i4 + i3;
        int i6 = i4 - this.filledBufferSum;
        int i7 = i3;
        while (i7 > 0) {
            int iMin = Math.min(i7, this.currentBuffer.length - i6);
            System.arraycopy(bArr, (i2 + i3) - i7, this.currentBuffer, i6, iMin);
            i7 -= iMin;
            if (i7 > 0) {
                needNewBuffer(i5);
                i6 = 0;
            }
        }
        this.count = i5;
    }

    public void writeImpl(int i2) {
        int i3 = this.count;
        int i4 = i3 - this.filledBufferSum;
        if (i4 == this.currentBuffer.length) {
            needNewBuffer(i3 + 1);
            i4 = 0;
        }
        this.currentBuffer[i4] = (byte) i2;
        this.count++;
    }
}
