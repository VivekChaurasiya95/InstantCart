package org.apache.commons.io.input;

import java.io.FilterReader;
import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ProxyReader extends FilterReader {
    public ProxyReader(Reader reader) {
        super(reader);
    }

    public void afterRead(int i2) throws IOException {
    }

    public void beforeRead(int i2) throws IOException {
    }

    @Override // java.io.FilterReader, java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            ((FilterReader) this).in.close();
        } catch (IOException e2) {
            handleIOException(e2);
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public synchronized void mark(int i2) throws IOException {
        try {
            ((FilterReader) this).in.mark(i2);
        } catch (IOException e2) {
            handleIOException(e2);
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public boolean markSupported() {
        return ((FilterReader) this).in.markSupported();
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read() throws IOException {
        int i2 = 1;
        try {
            beforeRead(1);
            int i3 = ((FilterReader) this).in.read();
            if (i3 == -1) {
                i2 = -1;
            }
            afterRead(i2);
            return i3;
        } catch (IOException e2) {
            handleIOException(e2);
            return -1;
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public boolean ready() throws IOException {
        try {
            return ((FilterReader) this).in.ready();
        } catch (IOException e2) {
            handleIOException(e2);
            return false;
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public synchronized void reset() throws IOException {
        try {
            ((FilterReader) this).in.reset();
        } catch (IOException e2) {
            handleIOException(e2);
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public long skip(long j2) throws IOException {
        try {
            return ((FilterReader) this).in.skip(j2);
        } catch (IOException e2) {
            handleIOException(e2);
            return 0L;
        }
    }

    @Override // java.io.Reader
    public int read(char[] cArr) throws IOException {
        try {
            beforeRead(IOUtils.length(cArr));
            int i2 = ((FilterReader) this).in.read(cArr);
            afterRead(i2);
            return i2;
        } catch (IOException e2) {
            handleIOException(e2);
            return -1;
        }
    }

    @Override // java.io.FilterReader, java.io.Reader
    public int read(char[] cArr, int i2, int i3) throws IOException {
        try {
            beforeRead(i3);
            int i4 = ((FilterReader) this).in.read(cArr, i2, i3);
            afterRead(i4);
            return i4;
        } catch (IOException e2) {
            handleIOException(e2);
            return -1;
        }
    }

    @Override // java.io.Reader, java.lang.Readable
    public int read(CharBuffer charBuffer) throws IOException {
        try {
            beforeRead(IOUtils.length(charBuffer));
            int i2 = ((FilterReader) this).in.read(charBuffer);
            afterRead(i2);
            return i2;
        } catch (IOException e2) {
            handleIOException(e2);
            return -1;
        }
    }

    public void handleIOException(IOException iOException) throws IOException {
        throw iOException;
    }
}
