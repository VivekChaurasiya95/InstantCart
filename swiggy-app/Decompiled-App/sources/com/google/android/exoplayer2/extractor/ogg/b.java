package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.k;
import com.google.android.exoplayer2.extractor.s;
import com.google.android.exoplayer2.util.x;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f17486a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f17488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17489e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17490f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f17493i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f17494j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f17495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f17496l;

    public b(i iVar, long j2, long j3, long j4, long j5, boolean z) {
        com.google.android.exoplayer2.util.c.e(j2 >= 0 && j3 > j2);
        this.f17488d = iVar;
        this.b = j2;
        this.f17487c = j3;
        if (j4 == j3 - j2 || z) {
            this.f17490f = j5;
            this.f17489e = 4;
        } else {
            this.f17489e = 0;
        }
        this.f17486a = new f();
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    public final void B(long j2) {
        this.f17492h = x.j(j2, 0L, this.f17490f - 1);
        this.f17489e = 2;
        this.f17493i = this.b;
        this.f17494j = this.f17487c;
        this.f17495k = 0L;
        this.f17496l = this.f17490f;
    }

    @Override // com.google.android.exoplayer2.extractor.ogg.g
    public final s u() {
        if (this.f17490f != 0) {
            return new a(this);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c2  */
    @Override // com.google.android.exoplayer2.extractor.ogg.g
    public final long y(k kVar) throws IOException {
        long j2;
        long j3;
        int i2 = this.f17489e;
        long j4 = this.f17487c;
        f fVar = this.f17486a;
        if (i2 == 0) {
            long position = kVar.getPosition();
            this.f17491g = position;
            this.f17489e = 1;
            long j5 = j4 - 65307;
            if (j5 > position) {
                return j5;
            }
        } else if (i2 != 1) {
            if (i2 == 2) {
                if (this.f17493i == this.f17494j) {
                    j3 = -1;
                } else {
                    long position2 = kVar.getPosition();
                    if (fVar.b(kVar, this.f17494j)) {
                        fVar.a(kVar, false);
                        kVar.l();
                        long j6 = this.f17492h;
                        long j7 = fVar.b;
                        long j8 = j6 - j7;
                        j2 = 2;
                        int i3 = fVar.f17505d + fVar.f17506e;
                        if (0 > j8 || j8 >= 72000) {
                            if (j8 < 0) {
                                this.f17494j = position2;
                                this.f17496l = j7;
                            } else {
                                this.f17493i = kVar.getPosition() + ((long) i3);
                                this.f17495k = fVar.b;
                            }
                            long j9 = this.f17494j;
                            long j10 = this.f17493i;
                            if (j9 - j10 < 100000) {
                                this.f17494j = j10;
                                j3 = j10;
                            } else {
                                long position3 = kVar.getPosition() - (((long) i3) * (j8 <= 0 ? 2L : 1L));
                                long j11 = this.f17494j;
                                long j12 = this.f17493i;
                                j3 = x.j((((j11 - j12) * j8) / (this.f17496l - this.f17495k)) + position3, j12, j11 - 1);
                            }
                        } else {
                            j3 = -1;
                        }
                    } else {
                        j3 = this.f17493i;
                        if (j3 == position2) {
                            kotlinx.io.a.B("No ogg page can be found.");
                            return 0L;
                        }
                    }
                    if (j3 != -1) {
                        return j3;
                    }
                    this.f17489e = 3;
                }
                j2 = 2;
                if (j3 != -1) {
                    return j3;
                }
                this.f17489e = 3;
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        return -1L;
                    }
                    kotlinx.io.a.z();
                    return 0L;
                }
                j2 = 2;
            }
            while (true) {
                fVar.b(kVar, -1L);
                fVar.a(kVar, false);
                if (fVar.b > this.f17492h) {
                    kVar.l();
                    this.f17489e = 4;
                    return -(this.f17495k + j2);
                }
                kVar.w(fVar.f17505d + fVar.f17506e);
                this.f17493i = kVar.getPosition();
                this.f17495k = fVar.b;
            }
        }
        fVar.f17503a = 0;
        fVar.b = 0L;
        fVar.f17504c = 0;
        fVar.f17505d = 0;
        fVar.f17506e = 0;
        if (!fVar.b(kVar, -1L)) {
            kotlinx.io.a.o();
            return 0L;
        }
        fVar.a(kVar, false);
        kVar.w(fVar.f17505d + fVar.f17506e);
        long j13 = fVar.b;
        while ((fVar.f17503a & 4) != 4 && fVar.b(kVar, -1L) && kVar.getPosition() < j4 && fVar.a(kVar, true)) {
            try {
                kVar.w(fVar.f17505d + fVar.f17506e);
                j13 = fVar.b;
            } catch (EOFException unused) {
            }
        }
        this.f17490f = j13;
        this.f17489e = 4;
        return this.f17491g;
    }
}
