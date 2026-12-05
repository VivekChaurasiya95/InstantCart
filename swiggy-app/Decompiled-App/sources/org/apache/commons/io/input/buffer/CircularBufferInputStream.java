package org.apache.commons.io.input.buffer;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes8.dex */
public class CircularBufferInputStream extends FilterInputStream {
    protected final CircularByteBuffer buffer;
    protected final int bufferSize;
    private boolean eof;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularBufferInputStream(InputStream inputStream, int i2) {
        super(inputStream);
        Objects.requireNonNull(inputStream, "inputStream");
        if (i2 <= 0) {
            c.t(l.i(i2, "Illegal bufferSize: "));
            throw null;
        }
        this.buffer = new CircularByteBuffer(i2);
        this.bufferSize = i2;
        this.eof = false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        this.eof = true;
        this.buffer.clear();
    }

    public void fillBuffer() throws IOException {
        if (this.eof) {
            return;
        }
        int space = this.buffer.getSpace();
        byte[] bArrByteArray = IOUtils.byteArray(space);
        while (space > 0) {
            int i2 = ((FilterInputStream) this).in.read(bArrByteArray, 0, space);
            if (i2 == -1) {
                this.eof = true;
                return;
            } else if (i2 > 0) {
                this.buffer.add(bArrByteArray, 0, i2);
                space -= i2;
            }
        }
    }

    public boolean haveBytes(int i2) throws IOException {
        if (this.buffer.getCurrentNumberOfBytes() < i2) {
            fillBuffer();
        }
        return this.buffer.hasBytes();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) throws IOException {
        Objects.requireNonNull(bArr, "targetBuffer");
        if (i2 < 0) {
            c.t("Offset must not be negative");
            return 0;
        }
        if (i3 < 0) {
            c.t("Length must not be negative");
            return 0;
        }
        if (!haveBytes(i3)) {
            return -1;
        }
        int iMin = Math.min(i3, this.buffer.getCurrentNumberOfBytes());
        for (int i4 = 0; i4 < iMin; i4++) {
            bArr[i2 + i4] = this.buffer.read();
        }
        return iMin;
    }

    public CircularBufferInputStream(InputStream inputStream) {
        this(inputStream, 8192);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (haveBytes(1)) {
            return this.buffer.read() & 255;
        }
        return -1;
    }
}
