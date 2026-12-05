package kotlin.text;

import in.swiggy.android.dagger.j4;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c0 {
    public static final String a(int i2) {
        return com.facebook.appevents.internal.e.Y(CharsKt__CharJVMKt.checkRadix(16), ((long) i2) & 4294967295L);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public static final byte b(String str) {
        kotlin.o oVar;
        str.getClass();
        kotlin.s sVarE = e(10, str);
        if (sVarE != null) {
            int i2 = sVarE.f87504a;
            if (Integer.compare(i2 ^ Integer.MIN_VALUE, -2147483393) > 0) {
                oVar = null;
            } else {
                oVar = new kotlin.o((byte) i2);
            }
        } else {
            oVar = null;
        }
        if (oVar != null) {
            return oVar.f87467a;
        }
        StringsKt__StringNumberConversionsKt.h(str);
        throw null;
    }

    public static final int c(String str) {
        str.getClass();
        kotlin.s sVarE = e(10, str);
        if (sVarE != null) {
            return sVarE.f87504a;
        }
        StringsKt__StringNumberConversionsKt.h(str);
        throw null;
    }

    public static final int d(String str) {
        kotlin.s sVarE = e(16, str);
        if (sVarE != null) {
            return sVarE.f87504a;
        }
        StringsKt__StringNumberConversionsKt.h(str);
        throw null;
    }

    public static final kotlin.s e(int i2, String str) {
        int i3;
        str.getClass();
        CharsKt__CharJVMKt.checkRadix(i2);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i4 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i3 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i3 = 0;
        }
        kotlin.r rVar = kotlin.s.b;
        int iD = 119304647;
        while (i3 < length) {
            int iDigit = Character.digit((int) str.charAt(i3), i2);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compare(i4 ^ Integer.MIN_VALUE, iD ^ Integer.MIN_VALUE) > 0) {
                if (iD != 119304647) {
                    return null;
                }
                iD = j4.D(i2);
                if (Integer.compare(i4 ^ Integer.MIN_VALUE, iD ^ Integer.MIN_VALUE) > 0) {
                    return null;
                }
            }
            int i5 = i4 * i2;
            int i6 = iDigit + i5;
            if (Integer.compare(i6 ^ Integer.MIN_VALUE, i5 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i3++;
            i4 = i6;
        }
        return new kotlin.s(i4);
    }

    public static final long f(String str) {
        str.getClass();
        kotlin.v vVarG = g(str);
        if (vVarG != null) {
            return vVarG.f87598a;
        }
        StringsKt__StringNumberConversionsKt.h(str);
        throw null;
    }

    public static final kotlin.v g(String str) {
        str.getClass();
        str.getClass();
        int i2 = 10;
        CharsKt__CharJVMKt.checkRadix(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i3 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt < '0') {
            i3 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        kotlin.u uVar = kotlin.v.b;
        long j2 = 0;
        long j3 = 512409557603043100L;
        while (i3 < length) {
            int iDigit = Character.digit((int) str.charAt(i3), i2);
            if (iDigit < 0) {
                return null;
            }
            long j4 = j2 ^ Long.MIN_VALUE;
            int i4 = length;
            if (Long.compare(j4, j3 ^ Long.MIN_VALUE) > 0) {
                if (j3 != 512409557603043100L || Long.compare(j4, -7378697629483820647L) > 0) {
                    return null;
                }
                j3 = 1844674407370955161L;
            }
            long j5 = j2 * 10;
            kotlin.r rVar = kotlin.s.b;
            long j6 = (((long) iDigit) & 4294967295L) + j5;
            if (Long.compare(j6 ^ Long.MIN_VALUE, j5 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i3++;
            j2 = j6;
            length = i4;
            i2 = 10;
        }
        return new kotlin.v(j2);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public static final short h(String str) {
        kotlin.z zVar;
        str.getClass();
        kotlin.s sVarE = e(10, str);
        if (sVarE != null) {
            int i2 = sVarE.f87504a;
            if (Integer.compare(i2 ^ Integer.MIN_VALUE, -2147418113) > 0) {
                zVar = null;
            } else {
                zVar = new kotlin.z((short) i2);
            }
        } else {
            zVar = null;
        }
        if (zVar != null) {
            return zVar.f87601a;
        }
        StringsKt__StringNumberConversionsKt.h(str);
        throw null;
    }
}
