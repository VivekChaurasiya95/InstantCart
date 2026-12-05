package kotlinx.io;

import defpackage.w;
import java.io.EOFException;
import java.io.Flushable;
import kotlin.collections.u;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements k, AutoCloseable, Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f88431a;
    public i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f88432c;

    @Override // kotlinx.io.f
    public final long A0(b bVar, long j2) {
        if (j2 < 0) {
            a.q(w.h(j2, "byteCount (", ") < 0"));
            return 0L;
        }
        long j3 = this.f88432c;
        if (j3 == 0) {
            return -1L;
        }
        if (j2 > j3) {
            j2 = j3;
        }
        bVar.E(this, j2);
        return j2;
    }

    public final void E(b bVar, long j2) {
        i iVarB;
        if (bVar == this) {
            com.google.gson.internal.c.t("source == this");
            return;
        }
        long j3 = bVar.f88432c;
        if (0 > j3 || j3 < j2 || j2 < 0) {
            com.google.gson.internal.c.t(w.i(j3, "))", w.s(j2, "offset (0) and byteCount (", ") are not within the range [0..size(")));
        }
        while (j2 > 0) {
            i iVar = bVar.f88431a;
            iVar.getClass();
            int i2 = 0;
            if (j2 < iVar.b()) {
                i iVar2 = this.b;
                if (iVar2 != null && iVar2.f88449e) {
                    long j4 = ((long) iVar2.f88447c) + j2;
                    h hVar = iVar2.f88448d;
                    if (j4 - ((long) ((hVar == null || hVar.f88445a <= 0) ? iVar2.b : 0)) <= 8192) {
                        i iVar3 = bVar.f88431a;
                        iVar3.getClass();
                        iVar3.g(iVar2, (int) j2);
                        bVar.f88432c -= j2;
                        this.f88432c += j2;
                        return;
                    }
                }
                i iVar4 = bVar.f88431a;
                iVar4.getClass();
                int i3 = (int) j2;
                if (i3 <= 0 || i3 > iVar4.f88447c - iVar4.b) {
                    com.google.gson.internal.c.t("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    iVarB = iVar4.f();
                } else {
                    iVarB = j.b();
                    byte[] bArr = iVar4.f88446a;
                    byte[] bArr2 = iVarB.f88446a;
                    int i4 = iVar4.b;
                    u.f(bArr, 0, i4, i4 + i3, bArr2);
                }
                iVarB.f88447c = iVarB.b + i3;
                iVar4.b += i3;
                i iVar5 = iVar4.f88451g;
                if (iVar5 != null) {
                    iVar5.e(iVarB);
                } else {
                    iVarB.f88450f = iVar4;
                    iVar4.f88451g = iVarB;
                }
                bVar.f88431a = iVarB;
            }
            i iVar6 = bVar.f88431a;
            iVar6.getClass();
            long jB = iVar6.b();
            i iVarD = iVar6.d();
            bVar.f88431a = iVarD;
            if (iVarD == null) {
                bVar.b = null;
            }
            if (this.f88431a == null) {
                this.f88431a = iVar6;
                this.b = iVar6;
            } else {
                i iVar7 = this.b;
                iVar7.getClass();
                iVar7.e(iVar6);
                i iVar8 = iVar6.f88451g;
                if (iVar8 == null) {
                    defpackage.e.f("cannot compact");
                    return;
                }
                if (iVar8.f88449e) {
                    int i5 = iVar6.f88447c - iVar6.b;
                    int i6 = 8192 - iVar8.f88447c;
                    iVar8.getClass();
                    h hVar2 = iVar8.f88448d;
                    if (hVar2 == null || hVar2.f88445a <= 0) {
                        i iVar9 = iVar6.f88451g;
                        iVar9.getClass();
                        i2 = iVar9.b;
                    }
                    if (i5 <= i6 + i2) {
                        i iVar10 = iVar6.f88451g;
                        iVar10.getClass();
                        iVar6.g(iVar10, i5);
                        if (iVar6.d() != null) {
                            defpackage.e.f("Check failed.");
                            return;
                        } else {
                            j.a(iVar6);
                            iVar6 = iVar10;
                        }
                    }
                }
                this.b = iVar6;
                if (iVar6.f88451g == null) {
                    this.f88431a = iVar6;
                }
            }
            bVar.f88432c -= jB;
            this.f88432c += jB;
            j2 -= jB;
        }
    }

    public final void G(byte b) {
        i iVarU = u(1);
        byte[] bArr = iVarU.f88446a;
        int i2 = iVarU.f88447c;
        iVarU.f88447c = i2 + 1;
        bArr[i2] = b;
        this.f88432c++;
    }

    public final byte a(long j2) {
        long j3 = 0;
        if (j2 < 0 || j2 >= this.f88432c) {
            a.i(w.i(this.f88432c, "))", w.s(j2, "position (", ") is not within the range [0..size(")));
            return (byte) 0;
        }
        i iVar = this.f88431a;
        if (j2 == 0) {
            iVar.getClass();
            return iVar.c(0);
        }
        iVar.getClass();
        long j4 = this.f88432c;
        if (j4 - j2 < j2) {
            i iVar2 = this.b;
            while (iVar2 != null && j4 > j2) {
                j4 -= (long) (iVar2.f88447c - iVar2.b);
                if (j4 <= j2) {
                    break;
                }
                iVar2 = iVar2.f88451g;
            }
            iVar2.getClass();
            return iVar2.c((int) (j2 - j4));
        }
        i iVar3 = this.f88431a;
        while (iVar3 != null) {
            long j5 = ((long) (iVar3.f88447c - iVar3.b)) + j3;
            if (j5 > j2) {
                break;
            }
            iVar3 = iVar3.f88450f;
            j3 = j5;
        }
        iVar3.getClass();
        return iVar3.c((int) (j2 - j3));
    }

    @Override // kotlinx.io.k
    public final b c() {
        return this;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    public final int d(int i2, byte[] bArr, int i3) {
        bArr.getClass();
        l.a(bArr.length, i2, i3);
        i iVar = this.f88431a;
        if (iVar == null) {
            return -1;
        }
        int iMin = Math.min(i3 - i2, iVar.b());
        int i4 = (i2 + iMin) - i2;
        byte[] bArr2 = iVar.f88446a;
        int i5 = iVar.b;
        u.f(bArr2, i2, i5, i5 + i4, bArr);
        iVar.b += i4;
        this.f88432c -= (long) iMin;
        if (iVar.b() == 0) {
            k();
        }
        return iMin;
    }

    public final void e(b bVar, long j2) throws EOFException {
        bVar.getClass();
        if (j2 < 0) {
            a.q(w.h(j2, "byteCount (", ") < 0"));
            return;
        }
        long j3 = this.f88432c;
        if (j3 >= j2) {
            bVar.E(this, j2);
            return;
        }
        bVar.E(this, j3);
        com.google.gson.internal.c.v(w.i(this.f88432c, " bytes were written.", w.s(j2, "Buffer exhausted before writing ", " bytes. Only ")));
    }

    @Override // kotlinx.io.k
    public final void f(long j2) throws EOFException {
        if (j2 < 0) {
            a.q(androidx.camera.camera2.internal.l.k(j2, "byteCount: "));
            return;
        }
        if (this.f88432c >= j2) {
            return;
        }
        throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.f88432c + ", required: " + j2 + ')');
    }

    @Override // java.io.Flushable
    public final void flush() {
    }

    @Override // kotlinx.io.k
    public final boolean g() {
        return this.f88432c == 0;
    }

    public final void k() {
        i iVar = this.f88431a;
        iVar.getClass();
        i iVar2 = iVar.f88450f;
        this.f88431a = iVar2;
        if (iVar2 == null) {
            this.b = null;
        } else {
            iVar2.f88451g = null;
        }
        iVar.f88450f = null;
        j.a(iVar);
    }

    public final /* synthetic */ void q() {
        i iVar = this.b;
        iVar.getClass();
        i iVar2 = iVar.f88451g;
        this.b = iVar2;
        if (iVar2 == null) {
            this.f88431a = null;
        } else {
            iVar2.f88450f = null;
        }
        iVar.f88451g = null;
        j.a(iVar);
    }

    public final long r(f fVar) {
        fVar.getClass();
        long j2 = 0;
        while (true) {
            long jA0 = fVar.A0(this, 8192L);
            if (jA0 == -1) {
                return j2;
            }
            j2 += jA0;
        }
    }

    @Override // kotlinx.io.k
    public final byte readByte() throws EOFException {
        i iVar = this.f88431a;
        if (iVar == null) {
            throw new EOFException("Buffer doesn't contain required number of bytes (size: " + this.f88432c + ", required: 1)");
        }
        int iB = iVar.b();
        if (iB == 0) {
            k();
            return readByte();
        }
        byte[] bArr = iVar.f88446a;
        int i2 = iVar.b;
        iVar.b = i2 + 1;
        byte b = bArr[i2];
        this.f88432c--;
        if (iB == 1) {
            k();
        }
        return b;
    }

    @Override // kotlinx.io.k
    public final boolean request(long j2) {
        if (j2 >= 0) {
            return this.f88432c >= j2;
        }
        a.q(w.h(j2, "byteCount: ", " < 0"));
        return false;
    }

    public final long s(b bVar) {
        bVar.getClass();
        long j2 = this.f88432c;
        if (j2 > 0) {
            bVar.E(this, j2);
        }
        return j2;
    }

    public final void skip(long j2) {
        if (j2 < 0) {
            a.q(w.h(j2, "byteCount (", ") < 0"));
            return;
        }
        long j3 = j2;
        while (j3 > 0) {
            i iVar = this.f88431a;
            if (iVar == null) {
                com.google.gson.internal.c.v(w.h(j2, "Buffer exhausted before skipping ", " bytes."));
                return;
            }
            int iMin = (int) Math.min(j3, iVar.f88447c - iVar.b);
            long j4 = iMin;
            this.f88432c -= j4;
            j3 -= j4;
            int i2 = iVar.b + iMin;
            iVar.b = i2;
            if (i2 == iVar.f88447c) {
                k();
            }
        }
    }

    public final String toString() {
        long j2 = this.f88432c;
        if (j2 == 0) {
            return "Buffer(size=0)";
        }
        int iMin = (int) Math.min(64L, j2);
        StringBuilder sb = new StringBuilder((iMin * 2) + (this.f88432c > 64 ? 1 : 0));
        int i2 = 0;
        for (i iVar = this.f88431a; iVar != null; iVar = iVar.f88450f) {
            int i3 = 0;
            while (i2 < iMin && i3 < iVar.b()) {
                int i4 = i3 + 1;
                byte bC = iVar.c(i3);
                i2++;
                char[] cArr = l.f88458a;
                sb.append(cArr[(bC >> 4) & 15]);
                sb.append(cArr[bC & 15]);
                i3 = i4;
            }
        }
        if (this.f88432c > 64) {
            sb.append((char) 8230);
        }
        return "Buffer(size=" + this.f88432c + " hex=" + ((Object) sb) + ')';
    }

    public final /* synthetic */ i u(int i2) {
        if (i2 < 1 || i2 > 8192) {
            a.q(androidx.camera.camera2.internal.l.j(i2, "unexpected capacity (", "), should be in range [1, 8192]"));
            return null;
        }
        i iVar = this.b;
        if (iVar == null) {
            i iVarB = j.b();
            this.f88431a = iVarB;
            this.b = iVarB;
            return iVarB;
        }
        if (iVar.f88447c + i2 <= 8192 && iVar.f88449e) {
            return iVar;
        }
        i iVarB2 = j.b();
        iVar.e(iVarB2);
        this.b = iVarB2;
        return iVarB2;
    }

    public final void v(int i2, byte[] bArr) {
        bArr.getClass();
        l.a(bArr.length, 0L, i2);
        int i3 = 0;
        while (i3 < i2) {
            i iVarU = u(1);
            int iMin = Math.min(i2 - i3, iVarU.a()) + i3;
            u.f(bArr, iVarU.f88447c, i3, iMin, iVarU.f88446a);
            iVarU.f88447c = (iMin - i3) + iVarU.f88447c;
            i3 = iMin;
        }
        this.f88432c += (long) i2;
    }
}
