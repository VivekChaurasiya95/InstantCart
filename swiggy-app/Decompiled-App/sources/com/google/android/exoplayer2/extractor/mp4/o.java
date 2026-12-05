package com.google.android.exoplayer2.extractor.mp4;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f17438a = {1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};

    public static boolean a(com.google.android.exoplayer2.extractor.k kVar, boolean z, boolean z2) {
        boolean z3;
        int i2;
        long length = kVar.getLength();
        long j2 = -1;
        int i3 = (length > (-1L) ? 1 : (length == (-1L) ? 0 : -1));
        long j3 = 4096;
        if (i3 != 0 && length <= 4096) {
            j3 = length;
        }
        int i4 = (int) j3;
        com.bumptech.glide.util.a aVar = new com.bumptech.glide.util.a(64);
        int i5 = 0;
        int i6 = 0;
        boolean z4 = false;
        while (true) {
            if (i6 < i4) {
                aVar.x(8);
                if (kVar.i(aVar.f15602a, i5, 8, true)) {
                    long jR = aVar.r();
                    int iD = aVar.d();
                    if (jR == 1) {
                        kVar.n(8, aVar.f15602a, 8);
                        aVar.z(16);
                        i2 = 16;
                        jR = aVar.k();
                    } else {
                        if (jR == 0) {
                            long length2 = kVar.getLength();
                            if (length2 != j2) {
                                jR = (length2 - kVar.p()) + 8;
                            }
                        }
                        i2 = 8;
                    }
                    long j4 = i2;
                    if (jR < j4) {
                        return false;
                    }
                    int i7 = i6 + i2;
                    if (iD == 1836019574) {
                        i4 += (int) jR;
                        if (i3 != 0 && i4 > length) {
                            i4 = (int) length;
                        }
                        i6 = i7;
                    } else {
                        if (iD == 1836019558 || iD == 1836475768) {
                            z3 = true;
                            return z4 && z == z3;
                        }
                        int i8 = i3;
                        if ((((long) i7) + jR) - j4 < i4) {
                            int i9 = (int) (jR - j4);
                            i6 = i7 + i9;
                            if (iD == 1718909296) {
                                if (i9 < 8) {
                                    return false;
                                }
                                aVar.x(i9);
                                kVar.n(0, aVar.f15602a, i9);
                                int i10 = i9 / 4;
                                for (int i11 = 0; i11 < i10; i11++) {
                                    if (i11 != 1) {
                                        int iD2 = aVar.d();
                                        if ((iD2 >>> 8) != 3368816 && (iD2 != 1751476579 || !z2)) {
                                            int i12 = 0;
                                            while (true) {
                                                if (i12 >= 29) {
                                                    continue;
                                                } else if (f17438a[i12] != iD2) {
                                                    i12++;
                                                }
                                            }
                                        }
                                        z4 = true;
                                        break;
                                    }
                                    aVar.B(4);
                                }
                                if (!z4) {
                                    return false;
                                }
                            } else if (i9 != 0) {
                                kVar.r(i9);
                            }
                            i3 = i8;
                        }
                    }
                    j2 = -1;
                    i5 = 0;
                }
            }
            z3 = false;
            if (z4) {
                return false;
            }
        }
    }
}
