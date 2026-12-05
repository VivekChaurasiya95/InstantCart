package androidx.exifinterface.media;

import android.util.Log;
import androidx.camera.camera2.internal.l;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes.dex */
public class b extends InputStream implements DataInput {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DataInputStream f10622a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ByteOrder f10623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f10624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10625e;

    public b(InputStream inputStream, ByteOrder byteOrder) {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f10622a = dataInputStream;
        dataInputStream.mark(0);
        this.b = 0;
        this.f10623c = byteOrder;
        this.f10625e = inputStream instanceof b ? ((b) inputStream).f10625e : -1;
    }

    public final void a(int i2) throws IOException {
        int i3 = 0;
        while (i3 < i2) {
            int i4 = i2 - i3;
            DataInputStream dataInputStream = this.f10622a;
            int iSkip = (int) dataInputStream.skip(i4);
            if (iSkip <= 0) {
                if (this.f10624d == null) {
                    this.f10624d = new byte[8192];
                }
                iSkip = dataInputStream.read(this.f10624d, 0, Math.min(8192, i4));
                if (iSkip == -1) {
                    com.google.gson.internal.c.v(l.j(i2, "Reached EOF while skipping ", " bytes."));
                    return;
                }
            }
            i3 += iSkip;
        }
        this.b += i3;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.f10622a.available();
    }

    @Override // java.io.InputStream
    public final void mark(int i2) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public final int read() {
        this.b++;
        return this.f10622a.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.b++;
        return this.f10622a.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        this.b++;
        int i2 = this.f10622a.read();
        if (i2 >= 0) {
            return (byte) i2;
        }
        kotlinx.io.a.o();
        return (byte) 0;
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.b += 2;
        return this.f10622a.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        this.b += bArr.length;
        this.f10622a.readFully(bArr);
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        this.b += 4;
        DataInputStream dataInputStream = this.f10622a;
        int i2 = dataInputStream.read();
        int i3 = dataInputStream.read();
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        if ((i2 | i3 | i4 | i5) < 0) {
            kotlinx.io.a.o();
            return 0;
        }
        ByteOrder byteOrder = this.f10623c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (i5 << 24) + (i4 << 16) + (i3 << 8) + i2;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
        }
        kotlinx.io.a.r(this.f10623c, "Invalid byte order: ");
        return 0;
    }

    @Override // java.io.DataInput
    public final String readLine() {
        Log.d("ExifInterface", "Currently unsupported");
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        this.b += 8;
        DataInputStream dataInputStream = this.f10622a;
        int i2 = dataInputStream.read();
        int i3 = dataInputStream.read();
        int i4 = dataInputStream.read();
        int i5 = dataInputStream.read();
        int i6 = dataInputStream.read();
        int i7 = dataInputStream.read();
        int i8 = dataInputStream.read();
        int i9 = dataInputStream.read();
        if ((i2 | i3 | i4 | i5 | i6 | i7 | i8 | i9) < 0) {
            kotlinx.io.a.o();
            return 0L;
        }
        ByteOrder byteOrder = this.f10623c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (((long) i9) << 56) + (((long) i8) << 48) + (((long) i7) << 40) + (((long) i6) << 32) + (((long) i5) << 24) + (((long) i4) << 16) + (((long) i3) << 8) + ((long) i2);
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (((long) i2) << 56) + (((long) i3) << 48) + (((long) i4) << 40) + (((long) i5) << 32) + (((long) i6) << 24) + (((long) i7) << 16) + (((long) i8) << 8) + ((long) i9);
        }
        kotlinx.io.a.r(this.f10623c, "Invalid byte order: ");
        return 0L;
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        this.b += 2;
        DataInputStream dataInputStream = this.f10622a;
        int i2 = dataInputStream.read();
        int i3 = dataInputStream.read();
        if ((i2 | i3) < 0) {
            kotlinx.io.a.o();
            return (short) 0;
        }
        ByteOrder byteOrder = this.f10623c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (short) ((i3 << 8) + i2);
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (short) ((i2 << 8) + i3);
        }
        kotlinx.io.a.r(this.f10623c, "Invalid byte order: ");
        return (short) 0;
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.b += 2;
        return this.f10622a.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.b++;
        return this.f10622a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        this.b += 2;
        DataInputStream dataInputStream = this.f10622a;
        int i2 = dataInputStream.read();
        int i3 = dataInputStream.read();
        if ((i2 | i3) < 0) {
            kotlinx.io.a.o();
            return 0;
        }
        ByteOrder byteOrder = this.f10623c;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            return (i3 << 8) + i2;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            return (i2 << 8) + i3;
        }
        kotlinx.io.a.r(this.f10623c, "Invalid byte order: ");
        return 0;
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i2) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i2, int i3) throws IOException {
        this.b += i3;
        this.f10622a.readFully(bArr, i2, i3);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i2, int i3) throws IOException {
        int i4 = this.f10622a.read(bArr, i2, i3);
        this.b += i4;
        return i4;
    }

    public b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    public b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        this.f10625e = bArr.length;
    }
}
