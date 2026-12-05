package org.apache.commons.io.input;

import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public class CircularInputStream extends InputStream {
    private long byteCount;
    private int position = -1;
    private final byte[] repeatedContent;
    private final long targetByteCount;

    public CircularInputStream(byte[] bArr, long j2) {
        this.repeatedContent = validate(bArr);
        if (bArr.length != 0) {
            this.targetByteCount = j2;
        } else {
            com.google.gson.internal.c.t("repeatContent is empty.");
            throw null;
        }
    }

    private static byte[] validate(byte[] bArr) {
        Objects.requireNonNull(bArr, "repeatContent");
        for (byte b : bArr) {
            if (b == -1) {
                com.google.gson.internal.c.t("repeatContent contains the end-of-stream marker -1");
                return null;
            }
        }
        return bArr;
    }

    @Override // java.io.InputStream
    public int read() {
        long j2 = this.targetByteCount;
        if (j2 >= 0) {
            long j3 = this.byteCount;
            if (j3 == j2) {
                return -1;
            }
            this.byteCount = j3 + 1;
        }
        int i2 = this.position + 1;
        byte[] bArr = this.repeatedContent;
        int length = i2 % bArr.length;
        this.position = length;
        return bArr[length] & 255;
    }
}
