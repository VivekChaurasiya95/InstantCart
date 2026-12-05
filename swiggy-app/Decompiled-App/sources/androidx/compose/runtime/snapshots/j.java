package androidx.compose.runtime.snapshots;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Iterable, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f6736e = new j(0, 0, 0, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6737a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f6739d;

    public j(long j2, long j3, long j4, long[] jArr) {
        this.f6737a = j2;
        this.b = j3;
        this.f6738c = j4;
        this.f6739d = jArr;
    }

    public final j a(j jVar) {
        long[] jArr;
        j jVarB = this;
        j jVar2 = f6736e;
        if (jVar == jVar2) {
            return jVarB;
        }
        if (jVarB == jVar2) {
            return jVar2;
        }
        long j2 = jVar.f6738c;
        long j3 = jVar.f6738c;
        long[] jArr2 = jVar.f6739d;
        long j4 = jVar.b;
        long j5 = jVar.f6737a;
        long j6 = jVarB.f6738c;
        if (j2 == j6 && jArr2 == (jArr = jVarB.f6739d)) {
            return new j(jVarB.f6737a & (~j5), jVarB.b & (~j4), j6, jArr);
        }
        if (jArr2 != null) {
            for (long j7 : jArr2) {
                jVarB = jVarB.b(j7);
            }
        }
        if (j4 != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j4) != 0) {
                    jVarB = jVarB.b(((long) i2) + j3);
                }
            }
        }
        if (j5 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j5) != 0) {
                    jVarB = jVarB.b(((long) i3) + j3 + 64);
                }
            }
        }
        return jVarB;
    }

    public final j b(long j2) {
        long[] jArr;
        int iC;
        long[] jArr2;
        long j3 = j2 - this.f6738c;
        if (Intrinsics.g(j3, 0L) >= 0 && Intrinsics.g(j3, 64L) < 0) {
            long j4 = 1 << ((int) j3);
            long j5 = this.b;
            if ((j5 & j4) != 0) {
                return new j(this.f6737a, j5 & (~j4), this.f6738c, this.f6739d);
            }
        } else if (Intrinsics.g(j3, 64L) >= 0 && Intrinsics.g(j3, 128L) < 0) {
            long j6 = 1 << (((int) j3) - 64);
            long j7 = this.f6737a;
            if ((j7 & j6) != 0) {
                return new j(j7 & (~j6), this.b, this.f6738c, this.f6739d);
            }
        } else if (Intrinsics.g(j3, 0L) < 0 && (jArr = this.f6739d) != null && (iC = q.c(jArr, j2)) >= 0) {
            int length = jArr.length;
            int i2 = length - 1;
            if (i2 == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i2];
                if (iC > 0) {
                    kotlin.collections.u.d(0, 0, iC, jArr, jArr3);
                }
                if (iC < i2) {
                    kotlin.collections.u.d(iC, iC + 1, length, jArr, jArr3);
                }
                jArr2 = jArr3;
            }
            return new j(this.f6737a, this.b, this.f6738c, jArr2);
        }
        return this;
    }

    public final boolean c(long j2) {
        long[] jArr;
        long j3 = j2 - this.f6738c;
        if (Intrinsics.g(j3, 0L) >= 0 && Intrinsics.g(j3, 64L) < 0) {
            return ((1 << ((int) j3)) & this.b) != 0;
        }
        if (Intrinsics.g(j3, 64L) < 0 || Intrinsics.g(j3, 128L) >= 0) {
            return Intrinsics.g(j3, 0L) <= 0 && (jArr = this.f6739d) != null && q.c(jArr, j2) >= 0;
        }
        return ((1 << (((int) j3) + (-64))) & this.f6737a) != 0;
    }

    public final j d(j jVar) {
        j jVarF;
        long[] jArr;
        j jVarF2 = this;
        j jVar2 = f6736e;
        if (jVar == jVar2) {
            return jVarF2;
        }
        if (jVarF2 == jVar2) {
            return jVar;
        }
        long j2 = jVar.f6738c;
        long j3 = jVar.f6738c;
        long[] jArr2 = jVar.f6739d;
        long j4 = jVar.b;
        long j5 = jVar.f6737a;
        long j6 = jVarF2.f6738c;
        long j7 = jVarF2.b;
        long j8 = jVarF2.f6737a;
        if (j2 == j6 && jArr2 == (jArr = jVarF2.f6739d)) {
            return new j(j8 | j5, j7 | j4, j6, jArr);
        }
        int i2 = 0;
        long[] jArr3 = jVarF2.f6739d;
        if (jArr3 != null) {
            if (jArr2 != null) {
                for (long j9 : jArr2) {
                    jVarF2 = jVarF2.f(j9);
                }
            }
            if (j4 != 0) {
                for (int i3 = 0; i3 < 64; i3++) {
                    if (((1 << i3) & j4) != 0) {
                        jVarF2 = jVarF2.f(((long) i3) + j3);
                    }
                }
            }
            if (j5 != 0) {
                while (i2 < 64) {
                    if (((1 << i2) & j5) != 0) {
                        jVarF2 = jVarF2.f(((long) i2) + j3 + 64);
                    }
                    i2++;
                }
            }
            return jVarF2;
        }
        if (jArr3 != null) {
            jVarF = jVar;
            for (long j10 : jArr3) {
                jVarF = jVarF.f(j10);
            }
        } else {
            jVarF = jVar;
        }
        long j11 = jVarF2.f6738c;
        if (j7 != 0) {
            for (int i4 = 0; i4 < 64; i4++) {
                if (((1 << i4) & j7) != 0) {
                    jVarF = jVarF.f(((long) i4) + j11);
                }
            }
        }
        if (j8 != 0) {
            while (i2 < 64) {
                if (((1 << i2) & j8) != 0) {
                    jVarF = jVarF.f(((long) i2) + j11 + 64);
                }
                i2++;
            }
        }
        return jVarF;
    }

    public final j f(long j2) {
        long j3;
        long j4;
        long[] jArrM0;
        int i2;
        long j5 = this.f6738c;
        long j6 = j2 - j5;
        long j7 = 0;
        int iG = Intrinsics.g(j6, 0L);
        long j8 = this.b;
        if (iG < 0 || Intrinsics.g(j6, 64L) >= 0) {
            int iG2 = Intrinsics.g(j6, 64L);
            long j9 = this.f6737a;
            int i3 = 64;
            if (iG2 < 0 || Intrinsics.g(j6, 128L) >= 0) {
                int iG3 = Intrinsics.g(j6, 128L);
                long[] jArr = this.f6739d;
                if (iG3 >= 0) {
                    if (!c(j2)) {
                        long j10 = ((j2 + 1) / 64) * 64;
                        if (Intrinsics.g(j10, 0L) < 0) {
                            j10 = 9223372036854775680L;
                        }
                        com.google.android.gms.auth.api.signin.internal.h hVar = null;
                        long j11 = j9;
                        while (true) {
                            if (Intrinsics.g(j5, j10) >= 0) {
                                j3 = j5;
                                j4 = j8;
                                break;
                            }
                            if (j8 != j7) {
                                if (hVar == null) {
                                    hVar = new com.google.android.gms.auth.api.signin.internal.h(jArr);
                                }
                                int i4 = 0;
                                i2 = i3;
                                while (i4 < i2) {
                                    long j12 = j7;
                                    if ((j8 & (1 << i4)) != j7) {
                                        hVar.A(((long) i4) + j5);
                                    }
                                    i4++;
                                    j7 = j12;
                                }
                            } else {
                                i2 = i3;
                            }
                            long j13 = j7;
                            if (j11 == j13) {
                                j3 = j10;
                                j4 = j13;
                                break;
                            }
                            j5 += 64;
                            j7 = j13;
                            j8 = j11;
                            i3 = i2;
                            j11 = j7;
                        }
                        return new j(j11, j4, j3, (hVar == null || (jArrM0 = hVar.m0()) == null) ? jArr : jArrM0).f(j2);
                    }
                } else {
                    if (jArr == null) {
                        return new j(this.f6737a, this.b, this.f6738c, new long[]{j2});
                    }
                    int iC = q.c(jArr, j2);
                    if (iC < 0) {
                        int i5 = -(iC + 1);
                        int length = jArr.length;
                        long[] jArr2 = new long[length + 1];
                        kotlin.collections.u.d(0, 0, i5, jArr, jArr2);
                        kotlin.collections.u.d(i5 + 1, i5, length, jArr, jArr2);
                        jArr2[i5] = j2;
                        return new j(this.f6737a, this.b, this.f6738c, jArr2);
                    }
                }
            } else {
                long j14 = 1 << (((int) j6) - 64);
                if ((j9 & j14) == 0) {
                    return new j(j9 | j14, this.b, this.f6738c, this.f6739d);
                }
            }
        } else {
            long j15 = 1 << ((int) j6);
            if ((j8 & j15) == 0) {
                return new j(this.f6737a, j8 | j15, this.f6738c, this.f6739d);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return kotlin.sequences.o.a(new SnapshotIdSet$iterator$1(this, null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(this, 10));
        Iterator it = iterator();
        while (true) {
            kotlin.sequences.m mVar = (kotlin.sequences.m) it;
            if (!mVar.hasNext()) {
                sb.append(t.b(arrayList));
                sb.append(']');
                return sb.toString();
            }
            arrayList.add(String.valueOf(((Number) mVar.next()).longValue()));
        }
    }
}
