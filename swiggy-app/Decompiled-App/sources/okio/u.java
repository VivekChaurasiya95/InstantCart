package okio;

import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f88906a;
    public final k0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Inflater f88907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w f88908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CRC32 f88909e;

    public u(BufferedSource bufferedSource) {
        bufferedSource.getClass();
        k0 k0Var = new k0(bufferedSource);
        this.b = k0Var;
        Inflater inflater = new Inflater(true);
        this.f88907c = inflater;
        this.f88908d = new w(k0Var, inflater);
        this.f88909e = new CRC32();
    }

    public static void a(int i2, int i3, String str) throws IOException {
        if (i3 == i2) {
            return;
        }
        StringBuilder sbZ = androidx.camera.camera2.internal.l.z(str, ": actual 0x");
        sbZ.append(StringsKt.W(8, com.facebook.appevents.j.X(i3)));
        sbZ.append(" != expected 0x");
        sbZ.append(StringsKt.W(8, com.facebook.appevents.j.X(i2)));
        throw new IOException(sbZ.toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f88908d.close();
    }

    public final void d(f fVar, long j2, long j3) {
        l0 l0Var = fVar.f88827a;
        l0Var.getClass();
        while (true) {
            int i2 = l0Var.f88891c;
            int i3 = l0Var.b;
            if (j2 < i2 - i3) {
                break;
            }
            j2 -= (long) (i2 - i3);
            l0Var = l0Var.f88894f;
            l0Var.getClass();
        }
        while (j3 > 0) {
            int i4 = (int) (((long) l0Var.b) + j2);
            int iMin = (int) Math.min(l0Var.f88891c - i4, j3);
            this.f88909e.update(l0Var.f88890a, i4, iMin);
            j3 -= (long) iMin;
            l0Var = l0Var.f88894f;
            l0Var.getClass();
            j2 = 0;
        }
    }

    @Override // okio.p0
    public final long read(f fVar, long j2) throws IOException {
        u uVar = this;
        fVar.getClass();
        if (j2 < 0) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount < 0: "));
            return 0L;
        }
        if (j2 == 0) {
            return 0L;
        }
        byte b = uVar.f88906a;
        CRC32 crc32 = uVar.f88909e;
        k0 k0Var = uVar.b;
        if (b == 0) {
            k0Var.f(10L);
            f fVar2 = k0Var.b;
            byte bQ = fVar2.q(3L);
            boolean z = ((bQ >> 1) & 1) == 1;
            if (z) {
                uVar.d(fVar2, 0L, 10L);
            }
            a(8075, k0Var.readShort(), "ID1ID2");
            k0Var.skip(8L);
            if (((bQ >> 2) & 1) == 1) {
                k0Var.f(2L);
                if (z) {
                    d(fVar2, 0L, 2L);
                }
                long jG = fVar2.G() & 65535;
                k0Var.f(jG);
                if (z) {
                    d(fVar2, 0L, jG);
                }
                k0Var.skip(jG);
            }
            if (((bQ >> 3) & 1) == 1) {
                long jW = k0Var.w((byte) 0, 0L, Long.MAX_VALUE);
                if (jW == -1) {
                    kotlinx.io.a.o();
                    return 0L;
                }
                if (z) {
                    d(fVar2, 0L, jW + 1);
                }
                k0Var.skip(jW + 1);
            }
            if (((bQ >> 4) & 1) == 1) {
                long jW2 = k0Var.w((byte) 0, 0L, Long.MAX_VALUE);
                if (jW2 == -1) {
                    kotlinx.io.a.o();
                    return 0L;
                }
                if (z) {
                    uVar = this;
                    uVar.d(fVar2, 0L, jW2 + 1);
                } else {
                    uVar = this;
                }
                k0Var.skip(jW2 + 1);
            } else {
                uVar = this;
            }
            if (z) {
                a(k0Var.d(), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            uVar.f88906a = (byte) 1;
        }
        if (uVar.f88906a == 1) {
            long j3 = fVar.b;
            long j4 = uVar.f88908d.read(fVar, j2);
            if (j4 != -1) {
                uVar.d(fVar, j3, j4);
                return j4;
            }
            uVar.f88906a = (byte) 2;
        }
        if (uVar.f88906a == 2) {
            a(k0Var.Z0(), (int) crc32.getValue(), "CRC");
            a(k0Var.Z0(), (int) uVar.f88907c.getBytesWritten(), "ISIZE");
            uVar.f88906a = (byte) 3;
            if (!k0Var.g()) {
                kotlinx.io.a.B("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }

    @Override // okio.p0
    public final s0 timeout() {
        return this.b.f88881a.timeout();
    }
}
