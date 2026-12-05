package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 implements BufferedSource {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f88881a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f88882c;

    public k0(p0 p0Var) {
        p0Var.getClass();
        this.f88881a = p0Var;
        this.b = new f();
    }

    @Override // okio.BufferedSource
    public final String L0(Charset charset) {
        charset.getClass();
        p0 p0Var = this.f88881a;
        f fVar = this.b;
        fVar.T(p0Var);
        return fVar.H(fVar.b, charset);
    }

    @Override // okio.BufferedSource
    public final boolean O(long j2, ByteString byteString) {
        byteString.getClass();
        int iE = byteString.e();
        if (!this.f88882c) {
            return iE >= 0 && j2 >= 0 && iE <= byteString.e() && (iE == 0 || okio.internal.l.b(this, byteString, iE, j2, j2 + 1) != -1);
        }
        defpackage.e.f("closed");
        return false;
    }

    @Override // okio.BufferedSource
    public final ByteString S0() {
        p0 p0Var = this.f88881a;
        f fVar = this.b;
        fVar.T(p0Var);
        return fVar.m0(fVar.b);
    }

    @Override // okio.BufferedSource
    public final String Z() {
        return z(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    public final int Z0() throws EOFException {
        f(4L);
        return this.b.Z0();
    }

    public final long a(ByteString byteString) {
        byteString.getClass();
        long jMax = 0;
        if (this.f88882c) {
            defpackage.e.f("closed");
            return 0L;
        }
        while (true) {
            f fVar = this.b;
            long jR = fVar.r(jMax, byteString);
            if (jR != -1) {
                return jR;
            }
            long j2 = fVar.b;
            if (this.f88881a.read(fVar, 8192L) == -1) {
                return -1L;
            }
            jMax = Math.max(jMax, j2);
        }
    }

    @Override // okio.BufferedSource, okio.g
    public final f c() {
        return this.b;
    }

    @Override // okio.BufferedSource
    public final long c0() throws EOFException {
        f(8L);
        return this.b.c0();
    }

    @Override // okio.BufferedSource
    public final long c1(long j2, ByteString byteString) {
        byteString.getClass();
        return okio.internal.l.c(this, byteString, j2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.f88882c) {
            return;
        }
        this.f88882c = true;
        this.f88881a.close();
        this.b.a();
    }

    public final short d() throws EOFException {
        f(2L);
        return this.b.G();
    }

    @Override // okio.BufferedSource
    public final void f(long j2) throws EOFException {
        if (request(j2)) {
            return;
        }
        kotlinx.io.a.o();
    }

    @Override // okio.BufferedSource
    public final boolean g() {
        if (this.f88882c) {
            defpackage.e.f("closed");
            return false;
        }
        f fVar = this.b;
        return fVar.g() && this.f88881a.read(fVar, 8192L) == -1;
    }

    @Override // okio.BufferedSource
    public final String i0(long j2) throws EOFException {
        f(j2);
        return this.b.H(j2, Charsets.UTF_8);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f88882c;
    }

    @Override // okio.BufferedSource
    public final f l() {
        return this.b;
    }

    @Override // okio.BufferedSource
    public final ByteString m0(long j2) throws EOFException {
        f(j2);
        return this.b.m0(j2);
    }

    @Override // okio.BufferedSource
    public final long p1(g gVar) {
        f fVar;
        long j2 = 0;
        while (true) {
            p0 p0Var = this.f88881a;
            fVar = this.b;
            if (p0Var.read(fVar, 8192L) == -1) {
                break;
            }
            long jE = fVar.e();
            if (jE > 0) {
                j2 += jE;
                gVar.write(fVar, jE);
            }
        }
        long j3 = fVar.b;
        if (j3 <= 0) {
            return j2;
        }
        long j4 = j2 + j3;
        gVar.write(fVar, j3);
        return j4;
    }

    @Override // okio.BufferedSource
    public final k0 peek() {
        return new k0(new f0(this));
    }

    @Override // okio.p0
    public final long read(f fVar, long j2) {
        fVar.getClass();
        if (j2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount < 0: "));
            return 0L;
        }
        if (this.f88882c) {
            defpackage.e.f("closed");
            return 0L;
        }
        f fVar2 = this.b;
        if (fVar2.b == 0) {
            if (j2 == 0) {
                return 0L;
            }
            if (this.f88881a.read(fVar2, 8192L) == -1) {
                return -1L;
            }
        }
        return fVar2.read(fVar, Math.min(j2, fVar2.b));
    }

    @Override // okio.BufferedSource
    public final byte readByte() throws EOFException {
        f(1L);
        return this.b.readByte();
    }

    @Override // okio.BufferedSource
    public final void readFully(byte[] bArr) throws EOFException {
        f fVar = this.b;
        bArr.getClass();
        try {
            f(bArr.length);
            fVar.readFully(bArr);
        } catch (EOFException e2) {
            int i2 = 0;
            while (true) {
                long j2 = fVar.b;
                if (j2 <= 0) {
                    throw e2;
                }
                int i3 = fVar.read(bArr, i2, (int) j2);
                if (i3 == -1) {
                    kotlinx.io.a.a();
                    return;
                }
                i2 += i3;
            }
        }
    }

    @Override // okio.BufferedSource
    public final int readInt() throws EOFException {
        f(4L);
        return this.b.readInt();
    }

    @Override // okio.BufferedSource
    public final long readLong() throws EOFException {
        f(8L);
        return this.b.readLong();
    }

    @Override // okio.BufferedSource
    public final short readShort() throws EOFException {
        f(2L);
        return this.b.readShort();
    }

    @Override // okio.BufferedSource
    public final boolean request(long j2) {
        f fVar;
        if (j2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount < 0: "));
            return false;
        }
        if (this.f88882c) {
            defpackage.e.f("closed");
            return false;
        }
        do {
            fVar = this.b;
            if (fVar.b >= j2) {
                return true;
            }
        } while (this.f88881a.read(fVar, 8192L) != -1);
        return false;
    }

    @Override // okio.BufferedSource
    public final void skip(long j2) throws EOFException {
        if (this.f88882c) {
            defpackage.e.f("closed");
            return;
        }
        while (j2 > 0) {
            f fVar = this.b;
            if (fVar.b == 0 && this.f88881a.read(fVar, 8192L) == -1) {
                kotlinx.io.a.o();
                return;
            } else {
                long jMin = Math.min(j2, fVar.b);
                fVar.skip(jMin);
                j2 -= jMin;
            }
        }
    }

    @Override // okio.BufferedSource
    public final void t(f fVar, long j2) throws EOFException {
        f fVar2 = this.b;
        fVar.getClass();
        try {
            f(j2);
            fVar2.t(fVar, j2);
        } catch (EOFException e2) {
            fVar.T(fVar2);
            throw e2;
        }
    }

    @Override // okio.BufferedSource
    public final long t1() throws EOFException {
        f fVar;
        f(1L);
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            boolean zRequest = request(i3);
            fVar = this.b;
            if (!zRequest) {
                break;
            }
            byte bQ = fVar.q(i2);
            if ((bQ < 48 || bQ > 57) && ((bQ < 97 || bQ > 102) && (bQ < 65 || bQ > 70))) {
                if (i2 != 0) {
                    break;
                }
                String string = Integer.toString(bQ, CharsKt.checkRadix(16));
                string.getClass();
                throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
            }
            i2 = i3;
        }
        return fVar.t1();
    }

    @Override // okio.p0
    public final s0 timeout() {
        return this.f88881a.timeout();
    }

    public final String toString() {
        return "buffer(" + this.f88881a + ')';
    }

    @Override // okio.BufferedSource
    public final byte[] v0() {
        p0 p0Var = this.f88881a;
        f fVar = this.b;
        fVar.T(p0Var);
        return fVar.E(fVar.b);
    }

    @Override // okio.BufferedSource
    public final InputStream v1() {
        return new j0(this);
    }

    @Override // okio.BufferedSource
    public final long w(byte b, long j2, long j3) {
        if (this.f88882c) {
            defpackage.e.f("closed");
            return 0L;
        }
        if (0 > j2 || j2 > j3) {
            StringBuilder sbS = defpackage.w.s(j2, "fromIndex=", " toIndex=");
            sbS.append(j3);
            throw new IllegalArgumentException(sbS.toString().toString());
        }
        long jMax = j2;
        while (jMax < j3) {
            f fVar = this.b;
            byte b2 = b;
            long j4 = j3;
            long jW = fVar.w(b2, jMax, j4);
            if (jW != -1) {
                return jW;
            }
            long j5 = fVar.b;
            if (j5 >= j4 || this.f88881a.read(fVar, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j5);
            b = b2;
            j3 = j4;
        }
        return -1L;
    }

    @Override // okio.BufferedSource
    public final int w1(c0 c0Var) throws EOFException {
        f fVar;
        c0Var.getClass();
        if (this.f88882c) {
            defpackage.e.f("closed");
            return 0;
        }
        do {
            fVar = this.b;
            int iD = okio.internal.a.d(fVar, c0Var, true);
            if (iD != -2) {
                if (iD == -1) {
                    break;
                }
                fVar.skip(c0Var.f88818a[iD].e());
                return iD;
            }
        } while (this.f88881a.read(fVar, 8192L) != -1);
        return -1;
    }

    @Override // okio.BufferedSource
    public final String z(long j2) {
        if (j2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "limit < 0: "));
            return null;
        }
        long j3 = j2 == Long.MAX_VALUE ? Long.MAX_VALUE : j2 + 1;
        long jW = w((byte) 10, 0L, j3);
        f fVar = this.b;
        if (jW != -1) {
            return okio.internal.a.c(fVar, jW);
        }
        if (j3 < Long.MAX_VALUE && request(j3) && fVar.q(j3 - 1) == 13 && request(j3 + 1) && fVar.q(j3) == 10) {
            return okio.internal.a.c(fVar, j3);
        }
        f fVar2 = new f();
        fVar.k(fVar2, 0L, Math.min(32L, fVar.b));
        throw new EOFException("\\n not found: limit=" + Math.min(fVar.b, j2) + " content=" + fVar2.m0(fVar2.b).f() + (char) 8230);
    }

    @Override // okio.BufferedSource
    public final long z0() throws EOFException {
        f fVar;
        f(1L);
        long j2 = 0;
        while (true) {
            long j3 = j2 + 1;
            boolean zRequest = request(j3);
            fVar = this.b;
            if (!zRequest) {
                break;
            }
            byte bQ = fVar.q(j2);
            if ((bQ < 48 || bQ > 57) && !(j2 == 0 && bQ == 45)) {
                if (j2 != 0) {
                    break;
                }
                String string = Integer.toString(bQ, CharsKt.checkRadix(16));
                string.getClass();
                throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(string));
            }
            j2 = j3;
        }
        return fVar.z0();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        f fVar = this.b;
        if (fVar.b == 0 && this.f88881a.read(fVar, 8192L) == -1) {
            return -1;
        }
        return fVar.read(byteBuffer);
    }
}
