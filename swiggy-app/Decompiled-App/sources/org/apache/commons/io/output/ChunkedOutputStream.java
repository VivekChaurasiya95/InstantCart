package org.apache.commons.io.output;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes8.dex */
public class ChunkedOutputStream extends FilterOutputStream {
    private final int chunkSize;

    public static class Builder extends AbstractStreamBuilder<ChunkedOutputStream, Builder> {
        @Override // org.apache.commons.io.function.IOSupplier
        public ChunkedOutputStream get() throws IOException {
            return new ChunkedOutputStream(getOutputStream(), getBufferSize());
        }
    }

    @Deprecated
    public ChunkedOutputStream(OutputStream outputStream, int i2) {
        super(outputStream);
        if (i2 > 0) {
            this.chunkSize = i2;
        } else {
            com.google.gson.internal.c.t("chunkSize <= 0");
            throw null;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public int getChunkSize() {
        return this.chunkSize;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i2, int i3) throws IOException {
        while (i3 > 0) {
            int iMin = Math.min(i3, this.chunkSize);
            ((FilterOutputStream) this).out.write(bArr, i2, iMin);
            i3 -= iMin;
            i2 += iMin;
        }
    }

    @Deprecated
    public ChunkedOutputStream(OutputStream outputStream) {
        this(outputStream, 8192);
    }
}
