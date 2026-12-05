package org.apache.commons.io.output;

import androidx.camera.camera2.internal.l;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes8.dex */
public class ClosedWriter extends Writer {

    @Deprecated
    public static final ClosedWriter CLOSED_WRITER;
    public static final ClosedWriter INSTANCE;

    static {
        ClosedWriter closedWriter = new ClosedWriter();
        INSTANCE = closedWriter;
        CLOSED_WRITER = closedWriter;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        throw new IOException("flush() failed: stream is closed");
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i2, int i3) throws IOException {
        StringBuilder sb = new StringBuilder("write(");
        sb.append(new String(cArr));
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        throw new IOException(l.r(sb, i3, ") failed: stream is closed"));
    }
}
