package kotlin.uuid;

import kotlin.text.d;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static final String a(String str) {
        return str.length() <= 64 ? str : str.substring(0, 64).concat("...");
    }

    public static final void b(long j2, byte[] bArr, int i2, int i3, int i4) {
        int i5 = 7 - i3;
        int i6 = 8 - i4;
        if (i6 > i5) {
            return;
        }
        while (true) {
            int i7 = d.f87550a[(int) ((j2 >> (i5 << 3)) & 255)];
            int i8 = i2 + 1;
            bArr[i2] = (byte) (i7 >> 8);
            i2 += 2;
            bArr[i8] = (byte) i7;
            if (i5 == i6) {
                return;
            } else {
                i5--;
            }
        }
    }

    public static final Object c(Uuid uuid) {
        long j2 = uuid.f87596a;
        long j3 = uuid.b;
        UuidSerialized uuidSerialized = new UuidSerialized();
        uuidSerialized.f87597a = j2;
        uuidSerialized.b = j3;
        return uuidSerialized;
    }

    public static final Uuid d(String str) {
        int i2 = 0;
        long j2 = 0;
        while (true) {
            if (i2 < 16) {
                long j3 = j2 << 4;
                char cCharAt = str.charAt(i2);
                if ((cCharAt >>> '\b') == 0) {
                    long j4 = d.b[cCharAt];
                    if (j4 >= 0) {
                        j2 = j3 | j4;
                        i2++;
                    }
                }
                f(i2, str, "a hexadecimal digit");
                throw null;
            }
            long j5 = 0;
            for (int i3 = 16; i3 < 32; i3++) {
                long j6 = j5 << 4;
                char cCharAt2 = str.charAt(i3);
                if ((cCharAt2 >>> '\b') == 0) {
                    long j7 = d.b[cCharAt2];
                    if (j7 >= 0) {
                        j5 = j6 | j7;
                    }
                }
                f(i3, str, "a hexadecimal digit");
                throw null;
            }
            return (j2 == 0 && j5 == 0) ? Uuid.f87595c : new Uuid(j2, j5);
        }
    }

    public static final Uuid e(String str) {
        long j2 = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            long j3 = j2 << 4;
            char cCharAt = str.charAt(i2);
            if ((cCharAt >>> '\b') == 0) {
                long j4 = d.b[cCharAt];
                if (j4 >= 0) {
                    j2 = j3 | j4;
                }
            }
            f(i2, str, "a hexadecimal digit");
            throw null;
        }
        if (str.charAt(8) != '-') {
            f(8, str, "'-' (hyphen)");
            throw null;
        }
        long j5 = 0;
        for (int i3 = 9; i3 < 13; i3++) {
            long j6 = j5 << 4;
            char cCharAt2 = str.charAt(i3);
            if ((cCharAt2 >>> '\b') == 0) {
                long j7 = d.b[cCharAt2];
                if (j7 >= 0) {
                    j5 = j6 | j7;
                }
            }
            f(i3, str, "a hexadecimal digit");
            throw null;
        }
        if (str.charAt(13) != '-') {
            f(13, str, "'-' (hyphen)");
            throw null;
        }
        long j8 = 0;
        for (int i4 = 14; i4 < 18; i4++) {
            long j9 = j8 << 4;
            char cCharAt3 = str.charAt(i4);
            if ((cCharAt3 >>> '\b') == 0) {
                long j10 = d.b[cCharAt3];
                if (j10 >= 0) {
                    j8 = j9 | j10;
                }
            }
            f(i4, str, "a hexadecimal digit");
            throw null;
        }
        if (str.charAt(18) != '-') {
            f(18, str, "'-' (hyphen)");
            throw null;
        }
        long j11 = 0;
        for (int i5 = 19; i5 < 23; i5++) {
            long j12 = j11 << 4;
            char cCharAt4 = str.charAt(i5);
            if ((cCharAt4 >>> '\b') == 0) {
                long j13 = d.b[cCharAt4];
                if (j13 >= 0) {
                    j11 = j12 | j13;
                }
            }
            f(i5, str, "a hexadecimal digit");
            throw null;
        }
        if (str.charAt(23) != '-') {
            f(23, str, "'-' (hyphen)");
            throw null;
        }
        long j14 = 0;
        for (int i6 = 24; i6 < 36; i6++) {
            long j15 = j14 << 4;
            char cCharAt5 = str.charAt(i6);
            if ((cCharAt5 >>> '\b') == 0) {
                long j16 = d.b[cCharAt5];
                if (j16 >= 0) {
                    j14 = j15 | j16;
                }
            }
            f(i6, str, "a hexadecimal digit");
            throw null;
        }
        long j17 = (j2 << 32) | (j5 << 16) | j8;
        long j18 = (j11 << 48) | j14;
        return (j17 == 0 && j18 == 0) ? Uuid.f87595c : new Uuid(j17, j18);
    }

    public static final void f(int i2, String str, String str2) {
        StringBuilder sbR = androidx.activity.a.r(i2, "Expected ", str2, " at index ", ", but was '");
        sbR.append(str.charAt(i2));
        sbR.append('\'');
        throw new IllegalArgumentException(sbR.toString());
    }
}
