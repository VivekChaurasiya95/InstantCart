package org.apache.commons.io.output;

import androidx.camera.camera2.internal.l;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class ClosedOutputStream extends OutputStream {

    @Deprecated
    public static final ClosedOutputStream CLOSED_OUTPUT_STREAM;
    public static final ClosedOutputStream INSTANCE;

    static {
        ClosedOutputStream closedOutputStream = new ClosedOutputStream();
        INSTANCE = closedOutputStream;
        CLOSED_OUTPUT_STREAM = closedOutputStream;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        throw new IOException("flush() failed: stream is closed");
    }

    @Override // java.io.OutputStream
    public void write(int i2) throws IOException {
        throw new IOException(l.j(i2, "write(", ") failed: stream is closed"));
    }
}
