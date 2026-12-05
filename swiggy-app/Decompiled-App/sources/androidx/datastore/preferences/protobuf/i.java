package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InputStream f10423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f10424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10426f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10427g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10428h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10429i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10430j = Integer.MAX_VALUE;

    public i(InputStream inputStream) {
        c0.a(inputStream, "input");
        this.f10423c = inputStream;
        this.f10424d = new byte[4096];
        this.f10425e = 0;
        this.f10427g = 0;
        this.f10429i = 0;
    }

    public final byte[] A(int i2) throws IOException {
        if (i2 == 0) {
            return c0.b;
        }
        if (i2 < 0) {
            throw InvalidProtocolBufferException.d();
        }
        int i3 = this.f10429i;
        int i4 = this.f10427g;
        int i5 = i3 + i4 + i2;
        if (i5 - Integer.MAX_VALUE > 0) {
            throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i6 = this.f10430j;
        if (i5 > i6) {
            J((i6 - i3) - i4);
            throw InvalidProtocolBufferException.e();
        }
        int i7 = this.f10425e - i4;
        int i8 = i2 - i7;
        InputStream inputStream = this.f10423c;
        if (i8 >= 4096) {
            try {
                if (i8 > inputStream.available()) {
                    return null;
                }
            } catch (InvalidProtocolBufferException e2) {
                e2.f10391a = true;
                throw e2;
            }
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.f10424d, this.f10427g, bArr, 0, i7);
        this.f10429i += this.f10425e;
        this.f10427g = 0;
        this.f10425e = 0;
        while (i7 < i2) {
            try {
                int i9 = inputStream.read(bArr, i7, i2 - i7);
                if (i9 == -1) {
                    throw InvalidProtocolBufferException.e();
                }
                this.f10429i += i9;
                i7 += i9;
            } catch (InvalidProtocolBufferException e3) {
                e3.f10391a = true;
                throw e3;
            }
        }
        return bArr;
    }

    public final ArrayList B(int i2) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i2 > 0) {
            int iMin = Math.min(i2, 4096);
            byte[] bArr = new byte[iMin];
            int i3 = 0;
            while (i3 < iMin) {
                int i4 = this.f10423c.read(bArr, i3, iMin - i3);
                if (i4 == -1) {
                    throw InvalidProtocolBufferException.e();
                }
                this.f10429i += i4;
                i3 += i4;
            }
            i2 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int C() throws InvalidProtocolBufferException {
        int i2 = this.f10427g;
        if (this.f10425e - i2 < 4) {
            I(4);
            i2 = this.f10427g;
        }
        this.f10427g = i2 + 4;
        byte[] bArr = this.f10424d;
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public final long D() throws InvalidProtocolBufferException {
        int i2 = this.f10427g;
        if (this.f10425e - i2 < 8) {
            I(8);
            i2 = this.f10427g;
        }
        this.f10427g = i2 + 8;
        byte[] bArr = this.f10424d;
        return ((((long) bArr[i2 + 1]) & 255) << 8) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    public final int E() {
        int i2;
        int i3 = this.f10427g;
        int i4 = this.f10425e;
        if (i4 != i3) {
            int i5 = i3 + 1;
            byte[] bArr = this.f10424d;
            byte b = bArr[i3];
            if (b >= 0) {
                this.f10427g = i5;
                return b;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                int i7 = (bArr[i5] << 7) ^ b;
                if (i7 < 0) {
                    i2 = i7 ^ (-128);
                } else {
                    int i8 = i3 + 3;
                    int i9 = (bArr[i6] << 14) ^ i7;
                    if (i9 >= 0) {
                        i2 = i9 ^ 16256;
                    } else {
                        int i10 = i3 + 4;
                        int i11 = i9 ^ (bArr[i8] << 21);
                        if (i11 < 0) {
                            i2 = (-2080896) ^ i11;
                        } else {
                            i8 = i3 + 5;
                            byte b2 = bArr[i10];
                            int i12 = (i11 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i10 = i3 + 6;
                                if (bArr[i8] < 0) {
                                    i8 = i3 + 7;
                                    if (bArr[i10] < 0) {
                                        i10 = i3 + 8;
                                        if (bArr[i8] < 0) {
                                            i8 = i3 + 9;
                                            if (bArr[i10] < 0) {
                                                int i13 = i3 + 10;
                                                if (bArr[i8] >= 0) {
                                                    i6 = i13;
                                                    i2 = i12;
                                                }
                                            }
                                        }
                                    }
                                }
                                i2 = i12;
                            }
                            i2 = i12;
                        }
                        i6 = i10;
                    }
                    i6 = i8;
                }
                this.f10427g = i6;
                return i2;
            }
        }
        return (int) G();
    }

    public final long F() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2 = this.f10427g;
        int i3 = this.f10425e;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.f10424d;
            byte b = bArr[i2];
            if (b >= 0) {
                this.f10427g = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    j2 = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        j2 = i8 ^ 16256;
                        i5 = i7;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            j5 = (-2080896) ^ i10;
                        } else {
                            long j6 = i10;
                            i5 = i2 + 5;
                            long j7 = j6 ^ (((long) bArr[i9]) << 28);
                            if (j7 >= 0) {
                                j4 = 266354560;
                            } else {
                                i9 = i2 + 6;
                                long j8 = j7 ^ (((long) bArr[i5]) << 35);
                                if (j8 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i5 = i2 + 7;
                                    j7 = j8 ^ (((long) bArr[i9]) << 42);
                                    if (j7 >= 0) {
                                        j4 = 4363953127296L;
                                    } else {
                                        i9 = i2 + 8;
                                        j8 = j7 ^ (((long) bArr[i5]) << 49);
                                        if (j8 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i5 = i2 + 9;
                                            long j9 = (j8 ^ (((long) bArr[i9]) << 56)) ^ 71499008037633920L;
                                            if (j9 < 0) {
                                                int i11 = i2 + 10;
                                                if (bArr[i5] >= 0) {
                                                    i5 = i11;
                                                }
                                            }
                                            j2 = j9;
                                        }
                                    }
                                }
                                j5 = j3 ^ j8;
                            }
                            j2 = j4 ^ j7;
                        }
                        i5 = i9;
                        j2 = j5;
                    }
                }
                this.f10427g = i5;
                return j2;
            }
        }
        return G();
    }

    public final long G() throws InvalidProtocolBufferException {
        long j2 = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            if (this.f10427g == this.f10425e) {
                I(1);
            }
            int i3 = this.f10427g;
            this.f10427g = i3 + 1;
            byte b = this.f10424d[i3];
            j2 |= ((long) (b & 127)) << i2;
            if ((b & 128) == 0) {
                return j2;
            }
        }
        throw InvalidProtocolBufferException.c();
    }

    public final void H() {
        int i2 = this.f10425e + this.f10426f;
        this.f10425e = i2;
        int i3 = this.f10429i + i2;
        int i4 = this.f10430j;
        if (i3 <= i4) {
            this.f10426f = 0;
            return;
        }
        int i5 = i3 - i4;
        this.f10426f = i5;
        this.f10425e = i2 - i5;
    }

    public final void I(int i2) throws InvalidProtocolBufferException {
        if (K(i2)) {
            return;
        }
        if (i2 <= (Integer.MAX_VALUE - this.f10429i) - this.f10427g) {
            throw InvalidProtocolBufferException.e();
        }
        throw new InvalidProtocolBufferException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void J(int i2) throws InvalidProtocolBufferException {
        int i3 = this.f10425e;
        int i4 = this.f10427g;
        if (i2 <= i3 - i4 && i2 >= 0) {
            this.f10427g = i4 + i2;
            return;
        }
        InputStream inputStream = this.f10423c;
        if (i2 < 0) {
            throw InvalidProtocolBufferException.d();
        }
        int i5 = this.f10429i;
        int i6 = i5 + i4;
        int i7 = i6 + i2;
        int i8 = this.f10430j;
        if (i7 > i8) {
            J((i8 - i5) - i4);
            throw InvalidProtocolBufferException.e();
        }
        this.f10429i = i6;
        int i9 = i3 - i4;
        this.f10425e = 0;
        this.f10427g = 0;
        while (i9 < i2) {
            long j2 = i2 - i9;
            try {
                try {
                    long jSkip = inputStream.skip(j2);
                    if (jSkip < 0 || jSkip > j2) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i9 += (int) jSkip;
                    }
                } catch (InvalidProtocolBufferException e2) {
                    e2.f10391a = true;
                    throw e2;
                }
            } catch (Throwable th) {
                this.f10429i += i9;
                H();
                throw th;
            }
        }
        this.f10429i += i9;
        H();
        if (i9 >= i2) {
            return;
        }
        int i10 = this.f10425e;
        int i11 = i10 - this.f10427g;
        this.f10427g = i10;
        I(1);
        while (true) {
            int i12 = i2 - i11;
            int i13 = this.f10425e;
            if (i12 <= i13) {
                this.f10427g = i12;
                return;
            } else {
                i11 += i13;
                this.f10427g = i13;
                I(1);
            }
        }
    }

    public final boolean K(int i2) throws IOException {
        InputStream inputStream = this.f10423c;
        int i3 = this.f10427g;
        int i4 = i3 + i2;
        int i5 = this.f10425e;
        if (i4 <= i5) {
            defpackage.e.f(androidx.camera.camera2.internal.l.j(i2, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i6 = this.f10429i;
        if (i2 <= (Integer.MAX_VALUE - i6) - i3 && i6 + i3 + i2 <= this.f10430j) {
            byte[] bArr = this.f10424d;
            if (i3 > 0) {
                if (i5 > i3) {
                    System.arraycopy(bArr, i3, bArr, 0, i5 - i3);
                }
                this.f10429i += i3;
                this.f10425e -= i3;
                this.f10427g = 0;
            }
            int i7 = this.f10425e;
            try {
                int i8 = inputStream.read(bArr, i7, Math.min(bArr.length - i7, (Integer.MAX_VALUE - this.f10429i) - i7));
                if (i8 == 0 || i8 < -1 || i8 > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + i8 + "\nThe InputStream implementation is buggy.");
                }
                if (i8 > 0) {
                    this.f10425e += i8;
                    H();
                    if (this.f10425e >= i2) {
                        return true;
                    }
                    return K(i2);
                }
            } catch (InvalidProtocolBufferException e2) {
                e2.f10391a = true;
                throw e2;
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final void a(int i2) throws InvalidProtocolBufferException {
        if (this.f10428h != i2) {
            throw new InvalidProtocolBufferException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int b() {
        return this.f10429i + this.f10427g;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final boolean c() {
        return this.f10427g == this.f10425e && !K(1);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final void d(int i2) {
        this.f10430j = i2;
        H();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int e(int i2) throws InvalidProtocolBufferException {
        if (i2 < 0) {
            throw InvalidProtocolBufferException.d();
        }
        int i3 = this.f10429i + this.f10427g + i2;
        if (i3 < 0) {
            throw new InvalidProtocolBufferException("Failed to parse the message.");
        }
        int i4 = this.f10430j;
        if (i3 > i4) {
            throw InvalidProtocolBufferException.e();
        }
        this.f10430j = i3;
        H();
        return i4;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final boolean f() {
        return F() != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final ByteString g() throws IOException {
        int iE = E();
        int i2 = this.f10425e;
        int i3 = this.f10427g;
        int i4 = i2 - i3;
        byte[] bArr = this.f10424d;
        if (iE <= i4 && iE > 0) {
            ByteString byteStringC = ByteString.c(i3, bArr, iE);
            this.f10427g += iE;
            return byteStringC;
        }
        if (iE == 0) {
            return ByteString.b;
        }
        if (iE < 0) {
            throw InvalidProtocolBufferException.d();
        }
        byte[] bArrA = A(iE);
        if (bArrA != null) {
            return ByteString.c(0, bArrA, bArrA.length);
        }
        int i5 = this.f10427g;
        int i6 = this.f10425e;
        int length = i6 - i5;
        this.f10429i += i6;
        this.f10427g = 0;
        this.f10425e = 0;
        ArrayList<byte[]> arrayListB = B(iE - length);
        byte[] bArr2 = new byte[iE];
        System.arraycopy(bArr, i5, bArr2, 0, length);
        for (byte[] bArr3 : arrayListB) {
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr3.length;
        }
        ByteString byteString = ByteString.b;
        return new ByteString.LiteralByteString(bArr2);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final double h() {
        return Double.longBitsToDouble(D());
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int i() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int j() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long k() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final float l() {
        return Float.intBitsToFloat(C());
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int m() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long n() {
        return F();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int o() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long p() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int q() {
        int iE = E();
        return (-(iE & 1)) ^ (iE >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long r() {
        long jF = F();
        return (-(jF & 1)) ^ (jF >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final String s() throws InvalidProtocolBufferException {
        int iE = E();
        byte[] bArr = this.f10424d;
        if (iE > 0) {
            int i2 = this.f10425e;
            int i3 = this.f10427g;
            if (iE <= i2 - i3) {
                String str = new String(bArr, i3, iE, c0.f10402a);
                this.f10427g += iE;
                return str;
            }
        }
        if (iE == 0) {
            return "";
        }
        if (iE < 0) {
            throw InvalidProtocolBufferException.d();
        }
        if (iE > this.f10425e) {
            return new String(z(iE), c0.f10402a);
        }
        I(iE);
        String str2 = new String(bArr, this.f10427g, iE, c0.f10402a);
        this.f10427g += iE;
        return str2;
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final String t() throws IOException {
        int iE = E();
        int i2 = this.f10427g;
        int i3 = this.f10425e;
        int i4 = i3 - i2;
        byte[] bArrZ = this.f10424d;
        if (iE <= i4 && iE > 0) {
            this.f10427g = i2 + iE;
        } else {
            if (iE == 0) {
                return "";
            }
            if (iE < 0) {
                throw InvalidProtocolBufferException.d();
            }
            i2 = 0;
            if (iE <= i3) {
                I(iE);
                this.f10427g = iE;
            } else {
                bArrZ = z(iE);
            }
        }
        return o1.f10456a.o(i2, bArrZ, iE);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int u() throws InvalidProtocolBufferException {
        if (c()) {
            this.f10428h = 0;
            return 0;
        }
        int iE = E();
        this.f10428h = iE;
        if ((iE >>> 3) != 0) {
            return iE;
        }
        throw new InvalidProtocolBufferException("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final int v() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final long w() {
        return F();
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final boolean x(int i2) throws InvalidProtocolBufferException {
        int i3 = i2 & 7;
        int i4 = 0;
        if (i3 != 0) {
            if (i3 == 1) {
                J(8);
                return true;
            }
            if (i3 == 2) {
                J(E());
                return true;
            }
            if (i3 == 3) {
                y();
                a(((i2 >>> 3) << 3) | 4);
                return true;
            }
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw InvalidProtocolBufferException.b();
            }
            J(4);
            return true;
        }
        int i5 = this.f10425e - this.f10427g;
        byte[] bArr = this.f10424d;
        if (i5 >= 10) {
            while (i4 < 10) {
                int i6 = this.f10427g;
                this.f10427g = i6 + 1;
                if (bArr[i6] < 0) {
                    i4++;
                }
            }
            throw InvalidProtocolBufferException.c();
        }
        while (i4 < 10) {
            if (this.f10427g == this.f10425e) {
                I(1);
            }
            int i7 = this.f10427g;
            this.f10427g = i7 + 1;
            if (bArr[i7] < 0) {
                i4++;
            }
        }
        throw InvalidProtocolBufferException.c();
        return true;
    }

    public final byte[] z(int i2) throws IOException {
        byte[] bArrA = A(i2);
        if (bArrA != null) {
            return bArrA;
        }
        int i3 = this.f10427g;
        int i4 = this.f10425e;
        int length = i4 - i3;
        this.f10429i += i4;
        this.f10427g = 0;
        this.f10425e = 0;
        ArrayList<byte[]> arrayListB = B(i2 - length);
        byte[] bArr = new byte[i2];
        System.arraycopy(this.f10424d, i3, bArr, 0, length);
        for (byte[] bArr2 : arrayListB) {
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return bArr;
    }
}
