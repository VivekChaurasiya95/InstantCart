package kotlinx.io;

import com.google.android.gms.ads.y;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f88458a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static final void a(long j2, long j3, long j4) {
        if (j3 < 0 || j4 > j2) {
            StringBuilder sbS = w.s(j3, "startIndex (", ") and endIndex (");
            sbS.append(j4);
            a.i(androidx.compose.ui.unit.a.k(j2, ") are not within the range [0..size(", "))", sbS));
        } else {
            if (j3 <= j4) {
                return;
            }
            com.google.gson.internal.c.t(androidx.activity.a.n(w.s(j3, "startIndex (", ") > endIndex ("), j4, ')'));
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0082 A[EDGE_INSN: B:32:0x0082->B:64:0x010f BREAK  A[LOOP:2: B:33:0x0086->B:43:0x00bb]] */
    public static long b(k kVar, byte b, long j2, int i2) {
        long j3;
        StringBuilder sbS;
        String str;
        i iVar;
        long j4;
        long j5;
        long j6;
        long j7 = (i2 & 4) != 0 ? Long.MAX_VALUE : j2;
        kVar.getClass();
        long j8 = 0;
        if (0 > j7) {
            if (j7 < 0) {
                j3 = 0;
                sbS = w.s(0L, "startIndex (", ") and endIndex (");
                str = ") should be non negative";
            } else {
                j3 = 0;
                sbS = w.s(0L, "startIndex (", ") is not within the range [0..endIndex(");
                str = "))";
            }
            a.q(w.i(j7, str, sbS));
            return j3;
        }
        if (0 == j7) {
            return -1L;
        }
        long j9 = 0;
        while (j9 < j7 && kVar.request(1 + j9)) {
            b bVarC = kVar.c();
            long jMin = Math.min(j7, kVar.c().f88432c);
            bVarC.getClass();
            long jMin2 = Math.min(jMin, bVarC.f88432c);
            a(bVarC.f88432c, j9, jMin2);
            if (j9 == jMin2 || (iVar = bVarC.f88431a) == null) {
                j5 = j8;
                j4 = -1;
                j6 = -1;
            } else {
                j4 = -1;
                long jB = bVarC.f88432c;
                String str2 = "Check failed.";
                j5 = j8;
                if (jB - j9 < j9) {
                    i iVar2 = bVarC.b;
                    while (iVar2 != null && jB > j9) {
                        jB -= (long) (iVar2.f88447c - iVar2.b);
                        if (jB <= j9) {
                            break;
                        }
                        iVar2 = iVar2.f88451g;
                    }
                    if (jB == -1) {
                        j6 = -1;
                        break;
                    }
                    while (true) {
                        if (jMin2 <= jB) {
                            defpackage.e.f(str2);
                            return j5;
                        }
                        iVar2.getClass();
                        String str3 = str2;
                        int iK = y.K(iVar2, b, Math.max((int) (j9 - jB), 0), Math.min(iVar2.b(), (int) (jMin2 - jB)));
                        if (iK != -1) {
                            j6 = jB + ((long) iK);
                            break;
                        }
                        jB += (long) iVar2.b();
                        iVar2 = iVar2.f88450f;
                        if (iVar2 == null || jB >= jMin2) {
                            j6 = -1;
                            break;
                        }
                        str2 = str3;
                    }
                } else {
                    long jB2 = j5;
                    while (iVar != null) {
                        long j10 = ((long) (iVar.f88447c - iVar.b)) + jB2;
                        if (j10 > j9) {
                            break;
                        }
                        iVar = iVar.f88450f;
                        jB2 = j10;
                    }
                    if (jB2 == -1) {
                        j6 = -1;
                        break;
                    }
                    while (true) {
                        if (jMin2 <= jB2) {
                            defpackage.e.f("Check failed.");
                            return j5;
                        }
                        iVar.getClass();
                        int iK2 = y.K(iVar, b, Math.max((int) (j9 - jB2), 0), Math.min(iVar.b(), (int) (jMin2 - jB2)));
                        if (iK2 != -1) {
                            j6 = ((long) iK2) + jB2;
                            break;
                        }
                        jB2 += (long) iVar.b();
                        iVar = iVar.f88450f;
                        if (iVar == null || jB2 >= jMin2) {
                            j6 = -1;
                            break;
                        }
                    }
                }
            }
            if (j6 != j4) {
                return j6;
            }
            j9 = kVar.c().f88432c;
            j8 = j5;
        }
        return -1L;
    }

    public static final byte[] c(k kVar, int i2) {
        kVar.getClass();
        long j2 = i2;
        if (j2 >= 0) {
            return d(kVar, i2);
        }
        a.q(w.h(j2, "byteCount (", ") < 0"));
        return null;
    }

    public static final byte[] d(k kVar, int i2) {
        if (i2 == -1) {
            for (long j2 = 2147483647L; kVar.c().f88432c < 2147483647L && kVar.request(j2); j2 *= 2) {
            }
            if (kVar.c().f88432c >= 2147483647L) {
                throw new IllegalStateException(("Can't create an array of size " + kVar.c().f88432c).toString());
            }
            i2 = (int) kVar.c().f88432c;
        } else {
            kVar.f(i2);
        }
        byte[] bArr = new byte[i2];
        b bVarC = kVar.c();
        bVarC.getClass();
        long j3 = i2;
        a(j3, 0L, j3);
        int i3 = 0;
        while (i3 < i2) {
            int iD = bVarC.d(i3, bArr, i2);
            if (iD == -1) {
                com.google.gson.internal.c.v(w.l("Source exhausted before reading ", " bytes. Only ", i2, iD, " bytes were read."));
                return null;
            }
            i3 += iD;
        }
        return bArr;
    }
}
