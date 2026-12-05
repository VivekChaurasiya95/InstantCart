package okio;

import java.io.Closeable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f88820a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l0 f88821c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f88823e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f88822d = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f88824f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f88825g = -1;

    public final void a(long j2) {
        f fVar = this.f88820a;
        if (fVar == null) {
            defpackage.e.f("not attached to a buffer");
            return;
        }
        if (!this.b) {
            defpackage.e.f("resizeBuffer() only permitted for read/write buffers");
            return;
        }
        long j3 = fVar.b;
        if (j2 <= j3) {
            if (j2 < 0) {
                kotlinx.io.a.q(androidx.camera.camera2.internal.l.k(j2, "newSize < 0: "));
                return;
            }
            long j4 = j3 - j2;
            while (j4 > 0) {
                l0 l0Var = fVar.f88827a;
                l0Var.getClass();
                l0 l0Var2 = l0Var.f88895g;
                l0Var2.getClass();
                int i2 = l0Var2.f88891c;
                long j5 = i2 - l0Var2.b;
                if (j5 > j4) {
                    l0Var2.f88891c = i2 - ((int) j4);
                    break;
                } else {
                    fVar.f88827a = l0Var2.a();
                    m0.a(l0Var2);
                    j4 -= j5;
                }
            }
            this.f88821c = null;
            this.f88822d = j2;
            this.f88823e = null;
            this.f88824f = -1;
            this.f88825g = -1;
        } else if (j2 > j3) {
            long j6 = j2 - j3;
            int i3 = 1;
            boolean z = true;
            for (long j7 = 0; j6 > j7; j7 = 0) {
                l0 l0VarS = fVar.S(i3);
                int iMin = (int) Math.min(j6, 8192 - l0VarS.f88891c);
                int i4 = l0VarS.f88891c + iMin;
                l0VarS.f88891c = i4;
                j6 -= (long) iMin;
                if (z) {
                    this.f88821c = l0VarS;
                    this.f88822d = j3;
                    this.f88823e = l0VarS.f88890a;
                    this.f88824f = i4 - iMin;
                    this.f88825g = i4;
                    z = false;
                }
                i3 = 1;
            }
        }
        fVar.b = j2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f88820a == null) {
            defpackage.e.f("not attached to a buffer");
            return;
        }
        this.f88820a = null;
        this.f88821c = null;
        this.f88822d = -1L;
        this.f88823e = null;
        this.f88824f = -1;
        this.f88825g = -1;
    }

    public final int d(long j2) {
        f fVar = this.f88820a;
        if (fVar == null) {
            defpackage.e.f("not attached to a buffer");
            return 0;
        }
        if (j2 >= -1) {
            long j3 = fVar.b;
            if (j2 <= j3) {
                if (j2 == -1 || j2 == j3) {
                    this.f88821c = null;
                    this.f88822d = j2;
                    this.f88823e = null;
                    this.f88824f = -1;
                    this.f88825g = -1;
                    return -1;
                }
                l0 l0Var = fVar.f88827a;
                l0 l0Var2 = this.f88821c;
                long j4 = 0;
                if (l0Var2 != null) {
                    long j5 = this.f88822d - ((long) (this.f88824f - l0Var2.b));
                    if (j5 > j2) {
                        l0Var2 = l0Var;
                        l0Var = l0Var2;
                        j3 = j5;
                    } else {
                        j4 = j5;
                    }
                } else {
                    l0Var2 = l0Var;
                }
                if (j3 - j2 > j2 - j4) {
                    while (true) {
                        l0Var2.getClass();
                        long j6 = ((long) (l0Var2.f88891c - l0Var2.b)) + j4;
                        if (j2 < j6) {
                            break;
                        }
                        l0Var2 = l0Var2.f88894f;
                        j4 = j6;
                    }
                } else {
                    while (j3 > j2) {
                        l0Var.getClass();
                        l0Var = l0Var.f88895g;
                        l0Var.getClass();
                        j3 -= (long) (l0Var.f88891c - l0Var.b);
                    }
                    l0Var2 = l0Var;
                    j4 = j3;
                }
                if (this.b) {
                    l0Var2.getClass();
                    if (l0Var2.f88892d) {
                        byte[] bArr = l0Var2.f88890a;
                        l0 l0Var3 = new l0(Arrays.copyOf(bArr, bArr.length), l0Var2.b, l0Var2.f88891c, false, true);
                        if (fVar.f88827a == l0Var2) {
                            fVar.f88827a = l0Var3;
                        }
                        l0Var2.b(l0Var3);
                        l0 l0Var4 = l0Var3.f88895g;
                        l0Var4.getClass();
                        l0Var4.a();
                        l0Var2 = l0Var3;
                    }
                }
                this.f88821c = l0Var2;
                this.f88822d = j2;
                l0Var2.getClass();
                this.f88823e = l0Var2.f88890a;
                int i2 = l0Var2.b + ((int) (j2 - j4));
                this.f88824f = i2;
                int i3 = l0Var2.f88891c;
                this.f88825g = i3;
                return i3 - i2;
            }
        }
        StringBuilder sbS = defpackage.w.s(j2, "offset=", " > size=");
        sbS.append(fVar.b);
        throw new ArrayIndexOutOfBoundsException(sbS.toString());
    }
}
