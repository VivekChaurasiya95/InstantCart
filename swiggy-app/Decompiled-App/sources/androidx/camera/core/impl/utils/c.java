package androidx.camera.core.impl.utils;

import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends FilterOutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1550a = 0;
    public ByteOrder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OutputStream f1551c;

    public c(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f1551c = new DataOutputStream(outputStream);
        this.b = byteOrder;
    }

    public void a(ByteOrder byteOrder) {
        this.b = byteOrder;
    }

    public void d(int i2) throws IOException {
        ((DataOutputStream) this.f1551c).write(i2);
    }

    public final void e(int i2) throws IOException {
        int i3 = this.f1550a;
        OutputStream outputStream = this.f1551c;
        switch (i3) {
            case 0:
                ByteOrder byteOrder = this.b;
                if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                    outputStream.write(i2 & 255);
                    outputStream.write((i2 >>> 8) & 255);
                    outputStream.write((i2 >>> 16) & 255);
                    outputStream.write((i2 >>> 24) & 255);
                } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                    outputStream.write((i2 >>> 24) & 255);
                    outputStream.write((i2 >>> 16) & 255);
                    outputStream.write((i2 >>> 8) & 255);
                    outputStream.write(i2 & 255);
                }
                break;
            default:
                DataOutputStream dataOutputStream = (DataOutputStream) outputStream;
                ByteOrder byteOrder2 = this.b;
                if (byteOrder2 == ByteOrder.LITTLE_ENDIAN) {
                    dataOutputStream.write(i2 & 255);
                    dataOutputStream.write((i2 >>> 8) & 255);
                    dataOutputStream.write((i2 >>> 16) & 255);
                    dataOutputStream.write((i2 >>> 24) & 255);
                } else if (byteOrder2 == ByteOrder.BIG_ENDIAN) {
                    dataOutputStream.write((i2 >>> 24) & 255);
                    dataOutputStream.write((i2 >>> 16) & 255);
                    dataOutputStream.write((i2 >>> 8) & 255);
                    dataOutputStream.write(i2 & 255);
                }
                break;
        }
    }

    public final void k(short s) throws IOException {
        int i2 = this.f1550a;
        OutputStream outputStream = this.f1551c;
        switch (i2) {
            case 0:
                ByteOrder byteOrder = this.b;
                if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                    outputStream.write(s & 255);
                    outputStream.write((s >>> 8) & 255);
                } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                    outputStream.write((s >>> 8) & 255);
                    outputStream.write(s & 255);
                }
                break;
            default:
                DataOutputStream dataOutputStream = (DataOutputStream) outputStream;
                ByteOrder byteOrder2 = this.b;
                if (byteOrder2 == ByteOrder.LITTLE_ENDIAN) {
                    dataOutputStream.write(s & 255);
                    dataOutputStream.write((s >>> 8) & 255);
                } else if (byteOrder2 == ByteOrder.BIG_ENDIAN) {
                    dataOutputStream.write((s >>> 8) & 255);
                    dataOutputStream.write(s & 255);
                }
                break;
        }
    }

    public void q(long j2) throws IOException {
        if (j2 <= 4294967295L) {
            e((int) j2);
        } else {
            com.google.gson.internal.c.t("val is larger than the maximum value of a 32-bit unsigned integer");
        }
    }

    public void r(int i2) throws IOException {
        if (i2 <= 65535) {
            k((short) i2);
        } else {
            com.google.gson.internal.c.t("val is larger than the maximum value of a 16-bit unsigned integer");
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        switch (this.f1550a) {
            case 0:
                this.f1551c.write(bArr);
                break;
            default:
                ((DataOutputStream) this.f1551c).write(bArr);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(OutputStream outputStream) {
        super(outputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        this.f1551c = outputStream;
        this.b = byteOrder;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) throws IOException {
        switch (this.f1550a) {
            case 0:
                this.f1551c.write(bArr, i2, i3);
                break;
            default:
                ((DataOutputStream) this.f1551c).write(bArr, i2, i3);
                break;
        }
    }
}
