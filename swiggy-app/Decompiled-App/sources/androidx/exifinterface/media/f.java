package androidx.exifinterface.media;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends b {
    public f(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f10622a.mark(Integer.MAX_VALUE);
        } else {
            com.google.gson.internal.c.t("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    public final void seek(long j2) throws IOException {
        int i2 = this.b;
        if (i2 > j2) {
            this.b = 0;
            this.f10622a.reset();
        } else {
            j2 -= (long) i2;
        }
        a((int) j2);
    }

    public f(byte[] bArr) {
        super(bArr);
        this.f10622a.mark(Integer.MAX_VALUE);
    }
}
