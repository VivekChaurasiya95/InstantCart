package org.apache.commons.io.input;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import org.apache.commons.io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes8.dex */
public class UnsynchronizedByteArrayInputStream extends InputStream {
    public static final int END_OF_STREAM = -1;
    private final byte[] data;
    private final int eod;
    private int markedOffset;
    private int offset;

    public static class Builder extends AbstractStreamBuilder<UnsynchronizedByteArrayInputStream, Builder> {
        private int length;
        private int offset;

        @Override // org.apache.commons.io.function.IOSupplier
        public UnsynchronizedByteArrayInputStream get() throws IOException {
            return new UnsynchronizedByteArrayInputStream(checkOrigin().getByteArray(), this.offset, this.length);
        }

        @Override // org.apache.commons.io.build.AbstractOriginSupplier
        public Builder setByteArray(byte[] bArr) {
            Objects.requireNonNull(bArr, FirebaseAnalytics.Param.ORIGIN);
            this.length = bArr.length;
            return (Builder) super.setByteArray(bArr);
        }

        public Builder setLength(int i2) {
            if (i2 >= 0) {
                this.length = i2;
                return this;
            }
            com.google.gson.internal.c.t("length cannot be negative");
            return null;
        }

        public Builder setOffset(int i2) {
            if (i2 >= 0) {
                this.offset = i2;
                return this;
            }
            com.google.gson.internal.c.t("offset cannot be negative");
            return null;
        }
    }

    @Deprecated
    public UnsynchronizedByteArrayInputStream(byte[] bArr, int i2, int i3) {
        requireNonNegative(i2, "offset");
        requireNonNegative(i3, "length");
        Objects.requireNonNull(bArr, "data");
        this.data = bArr;
        this.eod = Math.min(minPosLen(bArr, i2) + i3, bArr.length);
        this.offset = minPosLen(bArr, i2);
        this.markedOffset = minPosLen(bArr, i2);
    }

    public static Builder builder() {
        return new Builder();
    }

    private static int minPosLen(byte[] bArr, int i2) {
        requireNonNegative(i2, "defaultValue");
        return Math.min(i2, bArr.length > 0 ? bArr.length : i2);
    }

    private static int requireNonNegative(int i2, String str) {
        if (i2 >= 0) {
            return i2;
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.o(str, " cannot be negative"));
        return 0;
    }

    @Override // java.io.InputStream
    public int available() {
        int i2 = this.offset;
        int i3 = this.eod;
        if (i2 < i3) {
            return i3 - i2;
        }
        return 0;
    }

    @Override // java.io.InputStream
    public void mark(int i2) {
        this.markedOffset = this.offset;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i2, int i3) {
        Objects.requireNonNull(bArr, "dest");
        if (i2 < 0 || i3 < 0 || i2 + i3 > bArr.length) {
            throw new IndexOutOfBoundsException();
        }
        int i4 = this.offset;
        int i5 = this.eod;
        if (i4 >= i5) {
            return -1;
        }
        int i6 = i5 - i4;
        if (i3 >= i6) {
            i3 = i6;
        }
        if (i3 <= 0) {
            return 0;
        }
        System.arraycopy(this.data, i4, bArr, i2, i3);
        this.offset += i3;
        return i3;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.offset = this.markedOffset;
    }

    @Override // java.io.InputStream
    public long skip(long j2) {
        if (j2 < 0) {
            com.google.gson.internal.c.t("Skipping backward is not supported");
            return 0L;
        }
        int i2 = this.eod;
        int i3 = this.offset;
        long j3 = i2 - i3;
        if (j2 < j3) {
            j3 = j2;
        }
        this.offset = Math.addExact(i3, Math.toIntExact(j2));
        return j3;
    }

    @Deprecated
    public UnsynchronizedByteArrayInputStream(byte[] bArr, int i2) {
        this(bArr, bArr.length, Math.min(requireNonNegative(i2, "offset"), minPosLen(bArr, i2)), minPosLen(bArr, i2));
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        Objects.requireNonNull(bArr, "dest");
        return read(bArr, 0, bArr.length);
    }

    @Deprecated
    public UnsynchronizedByteArrayInputStream(byte[] bArr) {
        this(bArr, bArr.length, 0, 0);
    }

    private UnsynchronizedByteArrayInputStream(byte[] bArr, int i2, int i3, int i4) {
        Objects.requireNonNull(bArr, "data");
        this.data = bArr;
        this.eod = i2;
        this.offset = i3;
        this.markedOffset = i4;
    }

    @Override // java.io.InputStream
    public int read() {
        int i2 = this.offset;
        if (i2 >= this.eod) {
            return -1;
        }
        byte[] bArr = this.data;
        this.offset = i2 + 1;
        return bArr[i2] & 255;
    }
}
