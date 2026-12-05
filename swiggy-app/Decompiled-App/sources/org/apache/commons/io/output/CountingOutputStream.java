package org.apache.commons.io.output;

import defpackage.w;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class CountingOutputStream extends ProxyOutputStream {
    private long count;

    public CountingOutputStream(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // org.apache.commons.io.output.ProxyOutputStream
    public synchronized void beforeWrite(int i2) {
        this.count += (long) i2;
    }

    public synchronized long getByteCount() {
        return this.count;
    }

    public int getCount() {
        long byteCount = getByteCount();
        if (byteCount <= 2147483647L) {
            return (int) byteCount;
        }
        kotlinx.io.a.C(w.h(byteCount, "The byte count ", " is too large to be converted to an int"));
        return 0;
    }

    public synchronized long resetByteCount() {
        long j2;
        j2 = this.count;
        this.count = 0L;
        return j2;
    }

    public int resetCount() {
        long jResetByteCount = resetByteCount();
        if (jResetByteCount <= 2147483647L) {
            return (int) jResetByteCount;
        }
        kotlinx.io.a.C(w.h(jResetByteCount, "The byte count ", " is too large to be converted to an int"));
        return 0;
    }
}
