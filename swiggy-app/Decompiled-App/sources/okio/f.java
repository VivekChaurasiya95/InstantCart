package okio;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements BufferedSource, g, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l0 f88827a;
    public long b;

    public final byte[] E(long j2) throws EOFException {
        if (j2 < 0 || j2 > 2147483647L) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount: "));
            return null;
        }
        if (this.b < j2) {
            kotlinx.io.a.o();
            return null;
        }
        byte[] bArr = new byte[(int) j2];
        readFully(bArr);
        return bArr;
    }

    public final short G() throws EOFException {
        short s = readShort();
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    public final String H(long j2, Charset charset) throws EOFException {
        charset.getClass();
        if (j2 < 0 || j2 > 2147483647L) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount: "));
            return null;
        }
        if (this.b < j2) {
            kotlinx.io.a.o();
            return null;
        }
        if (j2 == 0) {
            return "";
        }
        l0 l0Var = this.f88827a;
        l0Var.getClass();
        int i2 = l0Var.b;
        if (((long) i2) + j2 > l0Var.f88891c) {
            return new String(E(j2), charset);
        }
        int i3 = (int) j2;
        String str = new String(l0Var.f88890a, i2, i3, charset);
        int i4 = l0Var.b + i3;
        l0Var.b = i4;
        this.b -= j2;
        if (i4 == l0Var.f88891c) {
            this.f88827a = l0Var.a();
            m0.a(l0Var);
        }
        return str;
    }

    public final String I() {
        return H(this.b, Charsets.UTF_8);
    }

    @Override // okio.g
    public final /* bridge */ /* synthetic */ g L(String str) {
        l0(str);
        return this;
    }

    @Override // okio.BufferedSource
    public final String L0(Charset charset) {
        charset.getClass();
        return H(this.b, charset);
    }

    public final int M() throws EOFException {
        int i2;
        int i3;
        int i4;
        if (this.b == 0) {
            kotlinx.io.a.o();
            return 0;
        }
        byte bQ = q(0L);
        if ((bQ & 128) == 0) {
            i2 = bQ & 127;
            i4 = 0;
            i3 = 1;
        } else if ((bQ & 224) == 192) {
            i2 = bQ & 31;
            i3 = 2;
            i4 = 128;
        } else if ((bQ & 240) == 224) {
            i2 = bQ & 15;
            i3 = 3;
            i4 = Barcode.FORMAT_PDF417;
        } else {
            if ((bQ & 248) != 240) {
                skip(1L);
                return 65533;
            }
            i2 = bQ & 7;
            i3 = 4;
            i4 = Streams.DEFAULT_BUFFER_SIZE;
        }
        long j2 = i3;
        if (this.b < j2) {
            StringBuilder sbR = defpackage.w.r(i3, "size < ", ComposeSessionReplayConstants.Formats.COLON_SPACE);
            sbR.append(this.b);
            sbR.append(" (to read code point prefixed 0x");
            sbR.append(com.facebook.appevents.j.W(bQ));
            sbR.append(')');
            throw new EOFException(sbR.toString());
        }
        for (int i5 = 1; i5 < i3; i5++) {
            long j3 = i5;
            byte bQ2 = q(j3);
            if ((bQ2 & 192) != 128) {
                skip(j3);
                return 65533;
            }
            i2 = (i2 << 6) | (bQ2 & 63);
        }
        skip(j2);
        if (i2 > 1114111) {
            return 65533;
        }
        if ((55296 > i2 || i2 >= 57344) && i2 >= i4) {
            return i2;
        }
        return 65533;
    }

    @Override // okio.BufferedSource
    public final boolean O(long j2, ByteString byteString) {
        byteString.getClass();
        return u(byteString.e(), byteString, j2);
    }

    public final ByteString P() {
        long j2 = this.b;
        if (j2 <= 2147483647L) {
            return Q((int) j2);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.b).toString());
    }

    public final ByteString Q(int i2) {
        if (i2 == 0) {
            return ByteString.f88811d;
        }
        com.facebook.appevents.j.n(this.b, 0L, i2);
        l0 l0Var = this.f88827a;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            l0Var.getClass();
            int i6 = l0Var.f88891c;
            int i7 = l0Var.b;
            if (i6 == i7) {
                kotlinx.io.a.d("s.limit == s.pos");
                return null;
            }
            i4 += i6 - i7;
            i5++;
            l0Var = l0Var.f88894f;
        }
        byte[][] bArr = new byte[i5][];
        int[] iArr = new int[i5 * 2];
        l0 l0Var2 = this.f88827a;
        int i8 = 0;
        while (i3 < i2) {
            l0Var2.getClass();
            bArr[i8] = l0Var2.f88890a;
            i3 += l0Var2.f88891c - l0Var2.b;
            iArr[i8] = Math.min(i3, i2);
            iArr[i8 + i5] = l0Var2.b;
            l0Var2.f88892d = true;
            i8++;
            l0Var2 = l0Var2.f88894f;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    @Override // okio.g
    public final /* bridge */ /* synthetic */ g Q0(long j2) {
        X(j2);
        return this;
    }

    public final l0 S(int i2) {
        if (i2 < 1 || i2 > 8192) {
            com.google.gson.internal.c.t("unexpected capacity");
            return null;
        }
        l0 l0Var = this.f88827a;
        if (l0Var == null) {
            l0 l0VarB = m0.b();
            this.f88827a = l0VarB;
            l0VarB.f88895g = l0VarB;
            l0VarB.f88894f = l0VarB;
            return l0VarB;
        }
        l0 l0Var2 = l0Var.f88895g;
        l0Var2.getClass();
        if (l0Var2.f88891c + i2 <= 8192 && l0Var2.f88893e) {
            return l0Var2;
        }
        l0 l0VarB2 = m0.b();
        l0Var2.b(l0VarB2);
        return l0VarB2;
    }

    @Override // okio.BufferedSource
    public final ByteString S0() {
        return m0(this.b);
    }

    @Override // okio.g
    public final long T(p0 p0Var) {
        p0Var.getClass();
        long j2 = 0;
        while (true) {
            long j3 = p0Var.read(this, 8192L);
            if (j3 == -1) {
                return j2;
            }
            j2 += j3;
        }
    }

    public final void U(ByteString byteString) {
        byteString.getClass();
        byteString.v(this, byteString.e());
    }

    @Override // okio.g
    public final /* bridge */ /* synthetic */ g U0(int i2, int i3, String str) {
        k0(i2, i3, str);
        return this;
    }

    public final void V(int i2) {
        l0 l0VarS = S(1);
        byte[] bArr = l0VarS.f88890a;
        int i3 = l0VarS.f88891c;
        l0VarS.f88891c = i3 + 1;
        bArr[i3] = (byte) i2;
        this.b++;
    }

    public final void W(long j2) {
        boolean z;
        if (j2 == 0) {
            V(48);
            return;
        }
        if (j2 < 0) {
            j2 = -j2;
            if (j2 < 0) {
                l0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        byte[] bArr = okio.internal.a.f88841a;
        int iNumberOfLeadingZeros = ((64 - Long.numberOfLeadingZeros(j2)) * 10) >>> 5;
        int i2 = iNumberOfLeadingZeros + (j2 > okio.internal.a.b[iNumberOfLeadingZeros] ? 1 : 0);
        if (z) {
            i2++;
        }
        l0 l0VarS = S(i2);
        byte[] bArr2 = l0VarS.f88890a;
        int i3 = l0VarS.f88891c + i2;
        while (j2 != 0) {
            i3--;
            bArr2[i3] = okio.internal.a.f88841a[(int) (j2 % 10)];
            j2 /= 10;
        }
        if (z) {
            bArr2[i3 - 1] = 45;
        }
        l0VarS.f88891c += i2;
        this.b += (long) i2;
    }

    public final void X(long j2) {
        if (j2 == 0) {
            V(48);
            return;
        }
        long j3 = (j2 >>> 1) | j2;
        long j4 = j3 | (j3 >>> 2);
        long j5 = j4 | (j4 >>> 4);
        long j6 = j5 | (j5 >>> 8);
        long j7 = j6 | (j6 >>> 16);
        long j8 = j7 | (j7 >>> 32);
        long j9 = j8 - ((j8 >>> 1) & 6148914691236517205L);
        long j10 = ((j9 >>> 2) & 3689348814741910323L) + (j9 & 3689348814741910323L);
        long j11 = ((j10 >>> 4) + j10) & 1085102592571150095L;
        long j12 = j11 + (j11 >>> 8);
        long j13 = j12 + (j12 >>> 16);
        int i2 = (int) ((((j13 & 63) + ((j13 >>> 32) & 63)) + 3) / 4);
        l0 l0VarS = S(i2);
        byte[] bArr = l0VarS.f88890a;
        int i3 = l0VarS.f88891c;
        for (int i4 = (i3 + i2) - 1; i4 >= i3; i4--) {
            bArr[i4] = okio.internal.a.f88841a[(int) (15 & j2)];
            j2 >>>= 4;
        }
        l0VarS.f88891c += i2;
        this.b += (long) i2;
    }

    @Override // okio.BufferedSource
    public final String Z() {
        return z(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public final int Z0() {
        return com.facebook.appevents.j.I(readInt());
    }

    public final void a() throws EOFException {
        skip(this.b);
    }

    @Override // okio.g
    public final /* bridge */ /* synthetic */ g a0(int i2, byte[] bArr, int i3) {
        write(bArr, i2, i3);
        return this;
    }

    public final void b0(int i2) {
        l0 l0VarS = S(4);
        byte[] bArr = l0VarS.f88890a;
        int i3 = l0VarS.f88891c;
        bArr[i3] = (byte) ((i2 >>> 24) & 255);
        bArr[i3 + 1] = (byte) ((i2 >>> 16) & 255);
        bArr[i3 + 2] = (byte) ((i2 >>> 8) & 255);
        bArr[i3 + 3] = (byte) (i2 & 255);
        l0VarS.f88891c = i3 + 4;
        this.b += 4;
    }

    @Override // okio.BufferedSource, okio.g
    public final f c() {
        return this;
    }

    @Override // okio.BufferedSource
    public final long c0() {
        return com.facebook.appevents.j.J(readLong());
    }

    @Override // okio.BufferedSource
    public final long c1(long j2, ByteString byteString) {
        byteString.getClass();
        byte[] bArr = okio.internal.a.f88841a;
        return okio.internal.a.a(this, byteString, 0L, j2, byteString.e());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, okio.n0
    public final void close() {
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final f clone() {
        f fVar = new f();
        if (this.b == 0) {
            return fVar;
        }
        l0 l0Var = this.f88827a;
        l0Var.getClass();
        l0 l0VarC = l0Var.c();
        fVar.f88827a = l0VarC;
        l0VarC.f88895g = l0VarC;
        l0VarC.f88894f = l0VarC;
        for (l0 l0Var2 = l0Var.f88894f; l0Var2 != l0Var; l0Var2 = l0Var2.f88894f) {
            l0 l0Var3 = l0VarC.f88895g;
            l0Var3.getClass();
            l0Var2.getClass();
            l0Var3.b(l0Var2.c());
        }
        fVar.b = this.b;
        return fVar;
    }

    public final long e() {
        long j2 = this.b;
        if (j2 == 0) {
            return 0L;
        }
        l0 l0Var = this.f88827a;
        l0Var.getClass();
        l0 l0Var2 = l0Var.f88895g;
        l0Var2.getClass();
        int i2 = l0Var2.f88891c;
        return (i2 >= 8192 || !l0Var2.f88893e) ? j2 : j2 - ((long) (i2 - l0Var2.b));
    }

    @Override // okio.g
    public final /* bridge */ /* synthetic */ g e0(long j2) {
        W(j2);
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        long j2 = this.b;
        f fVar = (f) obj;
        if (j2 != fVar.b) {
            return false;
        }
        if (j2 == 0) {
            return true;
        }
        l0 l0Var = this.f88827a;
        l0Var.getClass();
        l0 l0Var2 = fVar.f88827a;
        l0Var2.getClass();
        int i2 = l0Var.b;
        int i3 = l0Var2.b;
        long j3 = 0;
        while (j3 < this.b) {
            long jMin = Math.min(l0Var.f88891c - i2, l0Var2.f88891c - i3);
            long j4 = 0;
            while (j4 < jMin) {
                int i4 = i2 + 1;
                int i5 = i3 + 1;
                if (l0Var.f88890a[i2] != l0Var2.f88890a[i3]) {
                    return false;
                }
                j4++;
                i2 = i4;
                i3 = i5;
            }
            if (i2 == l0Var.f88891c) {
                l0Var = l0Var.f88894f;
                l0Var.getClass();
                i2 = l0Var.b;
            }
            if (i3 == l0Var2.f88891c) {
                l0Var2 = l0Var2.f88894f;
                l0Var2.getClass();
                i3 = l0Var2.b;
            }
            j3 += jMin;
        }
        return true;
    }

    @Override // okio.BufferedSource
    public final void f(long j2) throws EOFException {
        if (this.b >= j2) {
            return;
        }
        kotlinx.io.a.o();
    }

    public final void f0(long j2) {
        l0 l0VarS = S(8);
        byte[] bArr = l0VarS.f88890a;
        int i2 = l0VarS.f88891c;
        bArr[i2] = (byte) ((j2 >>> 56) & 255);
        bArr[i2 + 1] = (byte) ((j2 >>> 48) & 255);
        bArr[i2 + 2] = (byte) ((j2 >>> 40) & 255);
        bArr[i2 + 3] = (byte) ((j2 >>> 32) & 255);
        bArr[i2 + 4] = (byte) ((j2 >>> 24) & 255);
        bArr[i2 + 5] = (byte) ((j2 >>> 16) & 255);
        bArr[i2 + 6] = (byte) ((j2 >>> 8) & 255);
        bArr[i2 + 7] = (byte) (j2 & 255);
        l0VarS.f88891c = i2 + 8;
        this.b += 8;
    }

    @Override // okio.g, okio.n0, java.io.Flushable
    public final void flush() {
    }

    @Override // okio.BufferedSource
    public final boolean g() {
        return this.b == 0;
    }

    public final void g0(int i2) {
        l0 l0VarS = S(2);
        byte[] bArr = l0VarS.f88890a;
        int i3 = l0VarS.f88891c;
        bArr[i3] = (byte) ((i2 >>> 8) & 255);
        bArr[i3 + 1] = (byte) (i2 & 255);
        l0VarS.f88891c = i3 + 2;
        this.b += 2;
    }

    public final void h0(String str, int i2, int i3, Charset charset) {
        charset.getClass();
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(i2, "beginIndex < 0: "));
            return;
        }
        if (i3 < i2) {
            kotlinx.io.a.q(defpackage.w.g(i3, i2, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i3 > str.length()) {
            kotlinx.io.a.c(str.length(), defpackage.w.r(i3, "endIndex > string.length: ", " > "));
        } else {
            if (charset.equals(Charsets.UTF_8)) {
                k0(i2, i3, str);
                return;
            }
            byte[] bytes = str.substring(i2, i3).getBytes(charset);
            bytes.getClass();
            write(bytes, 0, bytes.length);
        }
    }

    @Override // okio.g
    public final /* bridge */ /* synthetic */ g h1(ByteString byteString) {
        U(byteString);
        return this;
    }

    public final int hashCode() {
        l0 l0Var = this.f88827a;
        if (l0Var == null) {
            return 0;
        }
        int i2 = 1;
        do {
            int i3 = l0Var.f88891c;
            for (int i4 = l0Var.b; i4 < i3; i4++) {
                i2 = (i2 * 31) + l0Var.f88890a[i4];
            }
            l0Var = l0Var.f88894f;
            l0Var.getClass();
        } while (l0Var != this.f88827a);
        return i2;
    }

    @Override // okio.BufferedSource
    public final String i0(long j2) {
        return H(j2, Charsets.UTF_8);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final void k(f fVar, long j2, long j3) {
        fVar.getClass();
        long j4 = j2;
        com.facebook.appevents.j.n(this.b, j4, j3);
        if (j3 == 0) {
            return;
        }
        fVar.b += j3;
        l0 l0Var = this.f88827a;
        while (true) {
            l0Var.getClass();
            long j5 = l0Var.f88891c - l0Var.b;
            if (j4 < j5) {
                break;
            }
            j4 -= j5;
            l0Var = l0Var.f88894f;
        }
        long j6 = j3;
        while (j6 > 0) {
            l0Var.getClass();
            l0 l0VarC = l0Var.c();
            int i2 = l0VarC.b + ((int) j4);
            l0VarC.b = i2;
            l0VarC.f88891c = Math.min(i2 + ((int) j6), l0VarC.f88891c);
            l0 l0Var2 = fVar.f88827a;
            if (l0Var2 == null) {
                l0VarC.f88895g = l0VarC;
                l0VarC.f88894f = l0VarC;
                fVar.f88827a = l0VarC;
            } else {
                l0 l0Var3 = l0Var2.f88895g;
                l0Var3.getClass();
                l0Var3.b(l0VarC);
            }
            j6 -= (long) (l0VarC.f88891c - l0VarC.b);
            l0Var = l0Var.f88894f;
            j4 = 0;
        }
    }

    public final void k0(int i2, int i3, String str) {
        char cCharAt;
        str.getClass();
        if (i2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(i2, "beginIndex < 0: "));
            return;
        }
        if (i3 < i2) {
            kotlinx.io.a.q(defpackage.w.g(i3, i2, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i3 > str.length()) {
            kotlinx.io.a.c(str.length(), defpackage.w.r(i3, "endIndex > string.length: ", " > "));
            return;
        }
        while (i2 < i3) {
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < 128) {
                l0 l0VarS = S(1);
                byte[] bArr = l0VarS.f88890a;
                int i4 = l0VarS.f88891c - i2;
                int iMin = Math.min(i3, 8192 - i4);
                int i5 = i2 + 1;
                bArr[i2 + i4] = (byte) cCharAt2;
                while (true) {
                    i2 = i5;
                    if (i2 >= iMin || (cCharAt = str.charAt(i2)) >= 128) {
                        break;
                    }
                    i5 = i2 + 1;
                    bArr[i2 + i4] = (byte) cCharAt;
                }
                int i6 = l0VarS.f88891c;
                int i7 = (i4 + i2) - i6;
                l0VarS.f88891c = i6 + i7;
                this.b += (long) i7;
            } else {
                if (cCharAt2 < 2048) {
                    l0 l0VarS2 = S(2);
                    byte[] bArr2 = l0VarS2.f88890a;
                    int i8 = l0VarS2.f88891c;
                    bArr2[i8] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i8 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    l0VarS2.f88891c = i8 + 2;
                    this.b += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    l0 l0VarS3 = S(3);
                    byte[] bArr3 = l0VarS3.f88890a;
                    int i9 = l0VarS3.f88891c;
                    bArr3[i9] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i9 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i9 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    l0VarS3.f88891c = i9 + 3;
                    this.b += 3;
                } else {
                    int i10 = i2 + 1;
                    char cCharAt3 = i10 < i3 ? str.charAt(i10) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        V(63);
                        i2 = i10;
                    } else {
                        int i11 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + Streams.DEFAULT_BUFFER_SIZE;
                        l0 l0VarS4 = S(4);
                        byte[] bArr4 = l0VarS4.f88890a;
                        int i12 = l0VarS4.f88891c;
                        bArr4[i12] = (byte) ((i11 >> 18) | 240);
                        bArr4[i12 + 1] = (byte) (((i11 >> 12) & 63) | 128);
                        bArr4[i12 + 2] = (byte) (((i11 >> 6) & 63) | 128);
                        bArr4[i12 + 3] = (byte) ((i11 & 63) | 128);
                        l0VarS4.f88891c = i12 + 4;
                        this.b += 4;
                        i2 += 2;
                    }
                }
                i2++;
            }
        }
    }

    @Override // okio.BufferedSource
    public final f l() {
        return this;
    }

    public final void l0(String str) {
        str.getClass();
        k0(0, str.length(), str);
    }

    @Override // okio.g
    public final /* bridge */ /* synthetic */ g m(int i2) {
        o0(i2);
        return this;
    }

    @Override // okio.BufferedSource
    public final ByteString m0(long j2) throws EOFException {
        if (j2 < 0 || j2 > 2147483647L) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount: "));
            return null;
        }
        if (this.b < j2) {
            kotlinx.io.a.o();
            return null;
        }
        if (j2 < 4096) {
            return new ByteString(E(j2));
        }
        ByteString byteStringQ = Q((int) j2);
        skip(j2);
        return byteStringQ;
    }

    @Override // okio.g
    public final g n(long j2) {
        f0(com.facebook.appevents.j.J(j2));
        return this;
    }

    public final void o0(int i2) {
        if (i2 < 128) {
            V(i2);
            return;
        }
        if (i2 < 2048) {
            l0 l0VarS = S(2);
            byte[] bArr = l0VarS.f88890a;
            int i3 = l0VarS.f88891c;
            bArr[i3] = (byte) ((i2 >> 6) | 192);
            bArr[i3 + 1] = (byte) ((i2 & 63) | 128);
            l0VarS.f88891c = i3 + 2;
            this.b += 2;
            return;
        }
        if (55296 <= i2 && i2 < 57344) {
            V(63);
            return;
        }
        if (i2 < 65536) {
            l0 l0VarS2 = S(3);
            byte[] bArr2 = l0VarS2.f88890a;
            int i4 = l0VarS2.f88891c;
            bArr2[i4] = (byte) ((i2 >> 12) | 224);
            bArr2[i4 + 1] = (byte) (((i2 >> 6) & 63) | 128);
            bArr2[i4 + 2] = (byte) ((i2 & 63) | 128);
            l0VarS2.f88891c = i4 + 3;
            this.b += 3;
            return;
        }
        if (i2 > 1114111) {
            com.google.gson.internal.c.t("Unexpected code point: 0x".concat(com.facebook.appevents.j.X(i2)));
            return;
        }
        l0 l0VarS3 = S(4);
        byte[] bArr3 = l0VarS3.f88890a;
        int i5 = l0VarS3.f88891c;
        bArr3[i5] = (byte) ((i2 >> 18) | 240);
        bArr3[i5 + 1] = (byte) (((i2 >> 12) & 63) | 128);
        bArr3[i5 + 2] = (byte) (((i2 >> 6) & 63) | 128);
        bArr3[i5 + 3] = (byte) ((i2 & 63) | 128);
        l0VarS3.f88891c = i5 + 4;
        this.b += 4;
    }

    @Override // okio.BufferedSource
    public final long p1(g gVar) {
        long j2 = this.b;
        if (j2 > 0) {
            gVar.write(this, j2);
        }
        return j2;
    }

    @Override // okio.BufferedSource
    public final k0 peek() {
        return new k0(new f0(this));
    }

    public final byte q(long j2) {
        com.facebook.appevents.j.n(this.b, j2, 1L);
        l0 l0Var = this.f88827a;
        l0Var.getClass();
        long j3 = this.b;
        if (j3 - j2 < j2) {
            while (j3 > j2) {
                l0Var = l0Var.f88895g;
                l0Var.getClass();
                j3 -= (long) (l0Var.f88891c - l0Var.b);
            }
            return l0Var.f88890a[(int) ((((long) l0Var.b) + j2) - j3)];
        }
        long j4 = 0;
        while (true) {
            int i2 = l0Var.f88891c;
            int i3 = l0Var.b;
            long j5 = ((long) (i2 - i3)) + j4;
            if (j5 > j2) {
                return l0Var.f88890a[(int) ((((long) i3) + j2) - j4)];
            }
            l0Var = l0Var.f88894f;
            l0Var.getClass();
            j4 = j5;
        }
    }

    public final long r(long j2, ByteString byteString) {
        byteString.getClass();
        long j3 = 0;
        if (j2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "fromIndex < 0: "));
            return 0L;
        }
        l0 l0Var = this.f88827a;
        if (l0Var == null) {
            return -1L;
        }
        long j4 = this.b;
        if (j4 - j2 < j2) {
            while (j4 > j2) {
                l0Var = l0Var.f88895g;
                l0Var.getClass();
                j4 -= (long) (l0Var.f88891c - l0Var.b);
            }
            if (byteString.e() == 2) {
                byte bJ = byteString.j(0);
                byte bJ2 = byteString.j(1);
                while (j4 < this.b) {
                    byte[] bArr = l0Var.f88890a;
                    int i2 = l0Var.f88891c;
                    for (int i3 = (int) ((((long) l0Var.b) + j2) - j4); i3 < i2; i3++) {
                        byte b = bArr[i3];
                        if (b == bJ || b == bJ2) {
                            return ((long) (i3 - l0Var.b)) + j4;
                        }
                    }
                    j4 += (long) (l0Var.f88891c - l0Var.b);
                    l0Var = l0Var.f88894f;
                    l0Var.getClass();
                    j2 = j4;
                }
            } else {
                byte[] bArrI = byteString.getData();
                while (j4 < this.b) {
                    byte[] bArr2 = l0Var.f88890a;
                    int i4 = l0Var.f88891c;
                    for (int i5 = (int) ((((long) l0Var.b) + j2) - j4); i5 < i4; i5++) {
                        byte b2 = bArr2[i5];
                        for (byte b3 : bArrI) {
                            if (b2 == b3) {
                                return ((long) (i5 - l0Var.b)) + j4;
                            }
                        }
                    }
                    j4 += (long) (l0Var.f88891c - l0Var.b);
                    l0Var = l0Var.f88894f;
                    l0Var.getClass();
                    j2 = j4;
                }
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (l0Var.f88891c - l0Var.b)) + j3;
            if (j5 > j2) {
                break;
            }
            l0Var = l0Var.f88894f;
            l0Var.getClass();
            j3 = j5;
        }
        if (byteString.e() == 2) {
            byte bJ3 = byteString.j(0);
            byte bJ4 = byteString.j(1);
            while (j3 < this.b) {
                byte[] bArr3 = l0Var.f88890a;
                int i6 = l0Var.f88891c;
                for (int i7 = (int) ((((long) l0Var.b) + j2) - j3); i7 < i6; i7++) {
                    byte b4 = bArr3[i7];
                    if (b4 == bJ3 || b4 == bJ4) {
                        return ((long) (i7 - l0Var.b)) + j3;
                    }
                }
                j3 += (long) (l0Var.f88891c - l0Var.b);
                l0Var = l0Var.f88894f;
                l0Var.getClass();
                j2 = j3;
            }
        } else {
            byte[] bArrI2 = byteString.getData();
            while (j3 < this.b) {
                byte[] bArr4 = l0Var.f88890a;
                int i8 = l0Var.f88891c;
                for (int i9 = (int) ((((long) l0Var.b) + j2) - j3); i9 < i8; i9++) {
                    byte b5 = bArr4[i9];
                    for (byte b6 : bArrI2) {
                        if (b5 == b6) {
                            return ((long) (i9 - l0Var.b)) + j3;
                        }
                    }
                }
                j3 += (long) (l0Var.f88891c - l0Var.b);
                l0Var = l0Var.f88894f;
                l0Var.getClass();
                j2 = j3;
            }
        }
        return -1L;
    }

    public final int read(byte[] bArr, int i2, int i3) {
        bArr.getClass();
        com.facebook.appevents.j.n(bArr.length, i2, i3);
        l0 l0Var = this.f88827a;
        if (l0Var == null) {
            return -1;
        }
        int iMin = Math.min(i3, l0Var.f88891c - l0Var.b);
        byte[] bArr2 = l0Var.f88890a;
        int i4 = l0Var.b;
        kotlin.collections.u.f(bArr2, i2, i4, i4 + iMin, bArr);
        int i5 = l0Var.b + iMin;
        l0Var.b = i5;
        this.b -= (long) iMin;
        if (i5 == l0Var.f88891c) {
            this.f88827a = l0Var.a();
            m0.a(l0Var);
        }
        return iMin;
    }

    @Override // okio.BufferedSource
    public final byte readByte() throws EOFException {
        if (this.b == 0) {
            kotlinx.io.a.o();
            return (byte) 0;
        }
        l0 l0Var = this.f88827a;
        l0Var.getClass();
        int i2 = l0Var.b;
        int i3 = l0Var.f88891c;
        int i4 = i2 + 1;
        byte b = l0Var.f88890a[i2];
        this.b--;
        if (i4 != i3) {
            l0Var.b = i4;
            return b;
        }
        this.f88827a = l0Var.a();
        m0.a(l0Var);
        return b;
    }

    @Override // okio.BufferedSource
    public final void readFully(byte[] bArr) throws EOFException {
        bArr.getClass();
        int i2 = 0;
        while (i2 < bArr.length) {
            int i3 = read(bArr, i2, bArr.length - i2);
            if (i3 == -1) {
                kotlinx.io.a.o();
                return;
            }
            i2 += i3;
        }
    }

    @Override // okio.BufferedSource
    public final int readInt() throws EOFException {
        if (this.b < 4) {
            kotlinx.io.a.o();
            return 0;
        }
        l0 l0Var = this.f88827a;
        l0Var.getClass();
        int i2 = l0Var.b;
        int i3 = l0Var.f88891c;
        if (i3 - i2 < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = l0Var.f88890a;
        int i4 = i2 + 3;
        int i5 = ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 2] & 255) << 8);
        int i6 = i2 + 4;
        int i7 = (bArr[i4] & 255) | i5;
        this.b -= 4;
        if (i6 != i3) {
            l0Var.b = i6;
            return i7;
        }
        this.f88827a = l0Var.a();
        m0.a(l0Var);
        return i7;
    }

    @Override // okio.BufferedSource
    public final long readLong() throws EOFException {
        if (this.b < 8) {
            kotlinx.io.a.o();
            return 0L;
        }
        l0 l0Var = this.f88827a;
        l0Var.getClass();
        int i2 = l0Var.b;
        int i3 = l0Var.f88891c;
        if (i3 - i2 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = l0Var.f88890a;
        int i4 = i2 + 7;
        long j2 = ((((long) bArr[i2]) & 255) << 56) | ((((long) bArr[i2 + 1]) & 255) << 48) | ((((long) bArr[i2 + 2]) & 255) << 40) | ((((long) bArr[i2 + 3]) & 255) << 32) | ((((long) bArr[i2 + 4]) & 255) << 24) | ((((long) bArr[i2 + 5]) & 255) << 16) | ((((long) bArr[i2 + 6]) & 255) << 8);
        int i5 = i2 + 8;
        long j3 = j2 | (((long) bArr[i4]) & 255);
        this.b -= 8;
        if (i5 != i3) {
            l0Var.b = i5;
            return j3;
        }
        this.f88827a = l0Var.a();
        m0.a(l0Var);
        return j3;
    }

    @Override // okio.BufferedSource
    public final short readShort() throws EOFException {
        if (this.b < 2) {
            kotlinx.io.a.o();
            return (short) 0;
        }
        l0 l0Var = this.f88827a;
        l0Var.getClass();
        int i2 = l0Var.b;
        int i3 = l0Var.f88891c;
        if (i3 - i2 < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = l0Var.f88890a;
        int i4 = i2 + 1;
        int i5 = (bArr[i2] & 255) << 8;
        int i6 = i2 + 2;
        int i7 = (bArr[i4] & 255) | i5;
        this.b -= 2;
        if (i6 == i3) {
            this.f88827a = l0Var.a();
            m0.a(l0Var);
        } else {
            l0Var.b = i6;
        }
        return (short) i7;
    }

    @Override // okio.BufferedSource
    public final boolean request(long j2) {
        return this.b >= j2;
    }

    public final long s(ByteString byteString) {
        byteString.getClass();
        return r(0L, byteString);
    }

    @Override // okio.BufferedSource
    public final void skip(long j2) throws EOFException {
        while (j2 > 0) {
            l0 l0Var = this.f88827a;
            if (l0Var == null) {
                kotlinx.io.a.o();
                return;
            }
            int iMin = (int) Math.min(j2, l0Var.f88891c - l0Var.b);
            long j3 = iMin;
            this.b -= j3;
            j2 -= j3;
            int i2 = l0Var.b + iMin;
            l0Var.b = i2;
            if (i2 == l0Var.f88891c) {
                this.f88827a = l0Var.a();
                m0.a(l0Var);
            }
        }
    }

    @Override // okio.BufferedSource
    public final void t(f fVar, long j2) throws EOFException {
        fVar.getClass();
        long j3 = this.b;
        if (j3 >= j2) {
            fVar.write(this, j2);
        } else {
            fVar.write(this, j3);
            kotlinx.io.a.o();
        }
    }

    @Override // okio.BufferedSource
    public final long t1() throws EOFException {
        int i2;
        if (this.b == 0) {
            kotlinx.io.a.o();
            return 0L;
        }
        int i3 = 0;
        boolean z = false;
        long j2 = 0;
        do {
            l0 l0Var = this.f88827a;
            l0Var.getClass();
            byte[] bArr = l0Var.f88890a;
            int i4 = l0Var.b;
            int i5 = l0Var.f88891c;
            while (i4 < i5) {
                byte b = bArr[i4];
                if (b >= 48 && b <= 57) {
                    i2 = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i2 = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        if (i3 == 0) {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(com.facebook.appevents.j.W(b)));
                        }
                        z = true;
                        break;
                    }
                    i2 = b - 55;
                }
                if (((-1152921504606846976L) & j2) != 0) {
                    f fVar = new f();
                    fVar.X(j2);
                    fVar.V(b);
                    throw new NumberFormatException("Number too large: ".concat(fVar.I()));
                }
                j2 = (j2 << 4) | ((long) i2);
                i4++;
                i3++;
            }
            if (i4 == i5) {
                this.f88827a = l0Var.a();
                m0.a(l0Var);
            } else {
                l0Var.b = i4;
            }
            if (z) {
                break;
            }
        } while (this.f88827a != null);
        this.b -= (long) i3;
        return j2;
    }

    @Override // okio.p0
    public final s0 timeout() {
        return s0.NONE;
    }

    public final String toString() {
        return P().toString();
    }

    public final boolean u(int i2, ByteString byteString, long j2) {
        byteString.getClass();
        if (i2 >= 0 && j2 >= 0 && ((long) i2) + j2 <= this.b && i2 <= byteString.e()) {
            return i2 == 0 || okio.internal.a.a(this, byteString, j2, j2 + 1, i2) != -1;
        }
        return false;
    }

    public final void v(e eVar) {
        eVar.getClass();
        byte[] bArr = okio.internal.a.f88841a;
        if (eVar.f88820a != null) {
            defpackage.e.f("already attached to a buffer");
        } else {
            eVar.f88820a = this;
            eVar.b = true;
        }
    }

    @Override // okio.BufferedSource
    public final byte[] v0() {
        return E(this.b);
    }

    @Override // okio.BufferedSource
    public final InputStream v1() {
        return new io.ktor.client.plugins.g(this, 1);
    }

    @Override // okio.BufferedSource
    public final long w(byte b, long j2, long j3) {
        l0 l0Var;
        long j4 = j2;
        long j5 = j3;
        long j6 = 0;
        if (0 > j4 || j4 > j5) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.b);
            androidx.camera.camera2.internal.l.C(j4, " fromIndex=", " toIndex=", sb);
            sb.append(j5);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j7 = this.b;
        if (j5 > j7) {
            j5 = j7;
        }
        long j8 = -1;
        if (j4 == j5 || (l0Var = this.f88827a) == null) {
            return -1L;
        }
        if (j7 - j4 < j4) {
            while (j7 > j4) {
                l0Var = l0Var.f88895g;
                l0Var.getClass();
                j7 -= (long) (l0Var.f88891c - l0Var.b);
            }
            while (j7 < j5) {
                byte[] bArr = l0Var.f88890a;
                long j9 = j8;
                int iMin = (int) Math.min(l0Var.f88891c, (((long) l0Var.b) + j5) - j7);
                for (int i2 = (int) ((((long) l0Var.b) + j4) - j7); i2 < iMin; i2++) {
                    if (bArr[i2] == b) {
                        return ((long) (i2 - l0Var.b)) + j7;
                    }
                }
                j7 += (long) (l0Var.f88891c - l0Var.b);
                l0Var = l0Var.f88894f;
                l0Var.getClass();
                j8 = j9;
                j4 = j7;
            }
            return j8;
        }
        while (true) {
            long j10 = ((long) (l0Var.f88891c - l0Var.b)) + j6;
            if (j10 > j4) {
                break;
            }
            l0Var = l0Var.f88894f;
            l0Var.getClass();
            j6 = j10;
        }
        while (j6 < j5) {
            byte[] bArr2 = l0Var.f88890a;
            int iMin2 = (int) Math.min(l0Var.f88891c, (((long) l0Var.b) + j5) - j6);
            for (int i3 = (int) ((((long) l0Var.b) + j4) - j6); i3 < iMin2; i3++) {
                if (bArr2[i3] == b) {
                    return ((long) (i3 - l0Var.b)) + j6;
                }
            }
            j6 += (long) (l0Var.f88891c - l0Var.b);
            l0Var = l0Var.f88894f;
            l0Var.getClass();
            j4 = j6;
        }
        return -1L;
    }

    @Override // okio.g
    public final g w0(int i2) {
        b0(com.facebook.appevents.j.I(i2));
        return this;
    }

    @Override // okio.BufferedSource
    public final int w1(c0 c0Var) throws EOFException {
        c0Var.getClass();
        int iD = okio.internal.a.d(this, c0Var, false);
        if (iD == -1) {
            return -1;
        }
        skip(c0Var.f88818a[iD].e());
        return iD;
    }

    @Override // okio.n0
    public final void write(f fVar, long j2) {
        l0 l0VarB;
        fVar.getClass();
        if (fVar == this) {
            com.google.gson.internal.c.t("source == this");
            return;
        }
        com.facebook.appevents.j.n(fVar.b, 0L, j2);
        while (j2 > 0) {
            l0 l0Var = fVar.f88827a;
            l0Var.getClass();
            int i2 = l0Var.f88891c;
            l0 l0Var2 = fVar.f88827a;
            l0Var2.getClass();
            long j3 = i2 - l0Var2.b;
            int i3 = 0;
            if (j2 < j3) {
                l0 l0Var3 = this.f88827a;
                l0 l0Var4 = l0Var3 != null ? l0Var3.f88895g : null;
                if (l0Var4 != null && l0Var4.f88893e) {
                    if ((((long) l0Var4.f88891c) + j2) - ((long) (l0Var4.f88892d ? 0 : l0Var4.b)) <= 8192) {
                        l0 l0Var5 = fVar.f88827a;
                        l0Var5.getClass();
                        l0Var5.d(l0Var4, (int) j2);
                        fVar.b -= j2;
                        this.b += j2;
                        return;
                    }
                }
                l0 l0Var6 = fVar.f88827a;
                l0Var6.getClass();
                int i4 = (int) j2;
                if (i4 <= 0 || i4 > l0Var6.f88891c - l0Var6.b) {
                    com.google.gson.internal.c.t("byteCount out of range");
                    return;
                }
                if (i4 >= 1024) {
                    l0VarB = l0Var6.c();
                } else {
                    l0VarB = m0.b();
                    byte[] bArr = l0Var6.f88890a;
                    byte[] bArr2 = l0VarB.f88890a;
                    int i5 = l0Var6.b;
                    kotlin.collections.u.f(bArr, 0, i5, i5 + i4, bArr2);
                }
                l0VarB.f88891c = l0VarB.b + i4;
                l0Var6.b += i4;
                l0 l0Var7 = l0Var6.f88895g;
                l0Var7.getClass();
                l0Var7.b(l0VarB);
                fVar.f88827a = l0VarB;
            }
            l0 l0Var8 = fVar.f88827a;
            l0Var8.getClass();
            long j4 = l0Var8.f88891c - l0Var8.b;
            fVar.f88827a = l0Var8.a();
            l0 l0Var9 = this.f88827a;
            if (l0Var9 == null) {
                this.f88827a = l0Var8;
                l0Var8.f88895g = l0Var8;
                l0Var8.f88894f = l0Var8;
            } else {
                l0 l0Var10 = l0Var9.f88895g;
                l0Var10.getClass();
                l0Var10.b(l0Var8);
                l0 l0Var11 = l0Var8.f88895g;
                if (l0Var11 == l0Var8) {
                    defpackage.e.f("cannot compact");
                    return;
                }
                l0Var11.getClass();
                if (l0Var11.f88893e) {
                    int i6 = l0Var8.f88891c - l0Var8.b;
                    l0 l0Var12 = l0Var8.f88895g;
                    l0Var12.getClass();
                    int i7 = 8192 - l0Var12.f88891c;
                    l0 l0Var13 = l0Var8.f88895g;
                    l0Var13.getClass();
                    if (!l0Var13.f88892d) {
                        l0 l0Var14 = l0Var8.f88895g;
                        l0Var14.getClass();
                        i3 = l0Var14.b;
                    }
                    if (i6 <= i7 + i3) {
                        l0 l0Var15 = l0Var8.f88895g;
                        l0Var15.getClass();
                        l0Var8.d(l0Var15, i6);
                        l0Var8.a();
                        m0.a(l0Var8);
                    }
                }
            }
            fVar.b -= j4;
            this.b += j4;
            j2 -= j4;
        }
    }

    @Override // okio.g
    public final /* bridge */ /* synthetic */ g writeByte(int i2) {
        V(i2);
        return this;
    }

    @Override // okio.g
    public final /* bridge */ /* synthetic */ g writeInt(int i2) {
        b0(i2);
        return this;
    }

    @Override // okio.g
    public final /* bridge */ /* synthetic */ g writeShort(int i2) {
        g0(i2);
        return this;
    }

    @Override // okio.g
    public final g x() {
        return this;
    }

    @Override // okio.BufferedSource
    public final String z(long j2) throws EOFException {
        if (j2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "limit < 0: "));
            return null;
        }
        long j3 = j2 != Long.MAX_VALUE ? j2 + 1 : Long.MAX_VALUE;
        long jW = w((byte) 10, 0L, j3);
        if (jW != -1) {
            return okio.internal.a.c(this, jW);
        }
        if (j3 < this.b && q(j3 - 1) == 13 && q(j3) == 10) {
            return okio.internal.a.c(this, j3);
        }
        f fVar = new f();
        k(fVar, 0L, Math.min(32L, this.b));
        throw new EOFException("\\n not found: limit=" + Math.min(this.b, j2) + " content=" + fVar.m0(fVar.b).f() + (char) 8230);
    }

    @Override // okio.BufferedSource
    public final long z0() throws EOFException {
        long j2;
        byte b;
        long j3 = 0;
        if (this.b == 0) {
            kotlinx.io.a.o();
            return 0L;
        }
        int i2 = 0;
        boolean z = false;
        long j4 = 0;
        long j5 = -7;
        boolean z2 = false;
        loop0: while (true) {
            l0 l0Var = this.f88827a;
            l0Var.getClass();
            byte[] bArr = l0Var.f88890a;
            int i3 = l0Var.b;
            int i4 = l0Var.f88891c;
            while (true) {
                if (i3 >= i4) {
                    j2 = j3;
                    break;
                }
                b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    int i5 = 48 - b;
                    if (j4 < -922337203685477580L) {
                        break loop0;
                    }
                    j2 = j3;
                    if (j4 == -922337203685477580L && i5 < j5) {
                        break loop0;
                    }
                    j4 = (j4 * 10) + ((long) i5);
                } else {
                    j2 = j3;
                    if (b != 45 || i2 != 0) {
                        z2 = true;
                        break;
                    }
                    j5--;
                    z = true;
                }
                i3++;
                i2++;
                j3 = j2;
            }
            if (i3 == i4) {
                this.f88827a = l0Var.a();
                m0.a(l0Var);
            } else {
                l0Var.b = i3;
            }
            if (z2 || this.f88827a == null) {
                long j6 = this.b - ((long) i2);
                this.b = j6;
                if (i2 >= (z ? 2 : 1)) {
                    return z ? j4 : -j4;
                }
                if (j6 != j2) {
                    StringBuilder sbZ = androidx.camera.camera2.internal.l.z(z ? "Expected a digit" : "Expected a digit or '-'", " but was 0x");
                    sbZ.append(com.facebook.appevents.j.W(q(j2)));
                    throw new NumberFormatException(sbZ.toString());
                }
                long j7 = j2;
                kotlinx.io.a.o();
                return j7;
            }
            j3 = j2;
        }
        f fVar = new f();
        fVar.W(j4);
        fVar.V(b);
        if (!z) {
            fVar.readByte();
        }
        throw new NumberFormatException("Number too large: ".concat(fVar.I()));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        l0 l0Var = this.f88827a;
        if (l0Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), l0Var.f88891c - l0Var.b);
        byteBuffer.put(l0Var.f88890a, l0Var.b, iMin);
        int i2 = l0Var.b + iMin;
        l0Var.b = i2;
        this.b -= (long) iMin;
        if (i2 == l0Var.f88891c) {
            this.f88827a = l0Var.a();
            m0.a(l0Var);
        }
        return iMin;
    }

    @Override // okio.p0
    public final long read(f fVar, long j2) {
        fVar.getClass();
        if (j2 >= 0) {
            long j3 = this.b;
            if (j3 == 0) {
                return -1L;
            }
            if (j2 > j3) {
                j2 = j3;
            }
            fVar.write(this, j2);
            return j2;
        }
        kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount < 0: "));
        return 0L;
    }

    @Override // okio.g
    public final /* bridge */ /* synthetic */ g write(byte[] bArr) {
        m495write(bArr);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i2 = iRemaining;
        while (i2 > 0) {
            l0 l0VarS = S(1);
            int iMin = Math.min(i2, 8192 - l0VarS.f88891c);
            byteBuffer.get(l0VarS.f88890a, l0VarS.f88891c, iMin);
            i2 -= iMin;
            l0VarS.f88891c += iMin;
        }
        this.b += (long) iRemaining;
        return iRemaining;
    }

    /* JADX INFO: renamed from: write, reason: collision with other method in class */
    public final void m495write(byte[] bArr) {
        bArr.getClass();
        write(bArr, 0, bArr.length);
    }

    public final void write(byte[] bArr, int i2, int i3) {
        bArr.getClass();
        long j2 = i3;
        com.facebook.appevents.j.n(bArr.length, i2, j2);
        int i4 = i3 + i2;
        while (i2 < i4) {
            l0 l0VarS = S(1);
            int iMin = Math.min(i4 - i2, 8192 - l0VarS.f88891c);
            int i5 = i2 + iMin;
            kotlin.collections.u.f(bArr, l0VarS.f88891c, i2, i5, l0VarS.f88890a);
            l0VarS.f88891c += iMin;
            i2 = i5;
        }
        this.b += j2;
    }
}
