package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class n1 extends com.facebook.appevents.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10453d;

    public /* synthetic */ n1(int i2) {
        this.f10453d = i2;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[LOOP:2: B:23:0x0055->B:26:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:80:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x012d A[SYNTHETIC] */
    @Override // com.facebook.appevents.c
    public final String o(int i2, byte[] bArr, int i3) throws InvalidProtocolBufferException {
        int i4;
        byte b;
        int i5;
        byte b2;
        byte b3;
        byte b4;
        switch (this.f10453d) {
            case 0:
                if ((i2 | i3 | ((bArr.length - i2) - i3)) < 0) {
                    kotlinx.io.a.u("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)});
                    return null;
                }
                int i6 = i2 + i3;
                char[] cArr = new char[i3];
                int i7 = 0;
                while (i2 < i6) {
                    byte b5 = bArr[i2];
                    if (b5 < 0) {
                        while (i2 < i6) {
                            i4 = i2 + 1;
                            b = bArr[i2];
                            if (b < 0) {
                                i5 = i7 + 1;
                                cArr[i7] = (char) b;
                                while (i4 < i6) {
                                    b2 = bArr[i4];
                                    if (b2 >= 0) {
                                        i4++;
                                        cArr[i5] = (char) b2;
                                        i5++;
                                    } else {
                                        i7 = i5;
                                        i2 = i4;
                                    }
                                }
                                i7 = i5;
                                i2 = i4;
                            } else if (b < -32) {
                                if (i4 < i6) {
                                    throw InvalidProtocolBufferException.a();
                                }
                                i2 += 2;
                                byte b6 = bArr[i4];
                                int i8 = i7 + 1;
                                if (b >= -62 || kotlin.jvm.internal.u.M(b6)) {
                                    throw InvalidProtocolBufferException.a();
                                }
                                cArr[i7] = (char) ((b6 & 63) | ((b & 31) << 6));
                                i7 = i8;
                            } else {
                                if (b >= -16) {
                                    if (i4 < i6 - 2) {
                                        throw InvalidProtocolBufferException.a();
                                    }
                                    b4 = bArr[i4];
                                    int i9 = i2 + 3;
                                    byte b7 = bArr[i2 + 2];
                                    i2 += 4;
                                    byte b8 = bArr[i9];
                                    int i10 = i7 + 1;
                                    if (!kotlin.jvm.internal.u.M(b4)) {
                                        if ((((b4 + 112) + (b << 28)) >> 30) != 0 && !kotlin.jvm.internal.u.M(b7) && !kotlin.jvm.internal.u.M(b8)) {
                                            int i11 = ((b4 & 63) << 12) | ((b & 7) << 18) | ((b7 & 63) << 6) | (b8 & 63);
                                            cArr[i7] = (char) ((i11 >>> 10) + 55232);
                                            cArr[i10] = (char) ((i11 & 1023) + 56320);
                                            i7 += 2;
                                        }
                                    }
                                    throw InvalidProtocolBufferException.a();
                                }
                                if (i4 < i6 - 1) {
                                    throw InvalidProtocolBufferException.a();
                                }
                                int i12 = i2 + 2;
                                b3 = bArr[i4];
                                i2 += 3;
                                byte b9 = bArr[i12];
                                int i13 = i7 + 1;
                                if (!kotlin.jvm.internal.u.M(b3) || ((b == -32 && b3 < -96) || ((b == -19 && b3 >= -96) || kotlin.jvm.internal.u.M(b9)))) {
                                    throw InvalidProtocolBufferException.a();
                                }
                                cArr[i7] = (char) (((b3 & 63) << 6) | ((b & 15) << 12) | (b9 & 63));
                                i7 = i13;
                            }
                        }
                        return new String(cArr, 0, i7);
                    }
                    i2++;
                    cArr[i7] = (char) b5;
                    i7++;
                }
                while (i2 < i6) {
                    i4 = i2 + 1;
                    b = bArr[i2];
                    if (b < 0) {
                        if (b < -32) {
                            if (i4 < i6) {
                                throw InvalidProtocolBufferException.a();
                            }
                            i2 += 2;
                            byte b10 = bArr[i4];
                            int i14 = i7 + 1;
                            if (b >= -62) {
                            }
                            throw InvalidProtocolBufferException.a();
                        }
                        if (b >= -16) {
                            if (i4 < i6 - 1) {
                                throw InvalidProtocolBufferException.a();
                            }
                            int i15 = i2 + 2;
                            b3 = bArr[i4];
                            i2 += 3;
                            byte b11 = bArr[i15];
                            int i16 = i7 + 1;
                            if (kotlin.jvm.internal.u.M(b3)) {
                            }
                            throw InvalidProtocolBufferException.a();
                        }
                        if (i4 < i6 - 2) {
                            throw InvalidProtocolBufferException.a();
                        }
                        b4 = bArr[i4];
                        int i17 = i2 + 3;
                        byte b12 = bArr[i2 + 2];
                        i2 += 4;
                        byte b13 = bArr[i17];
                        int i18 = i7 + 1;
                        if (!kotlin.jvm.internal.u.M(b4)) {
                            if ((((b4 + 112) + (b << 28)) >> 30) != 0) {
                            }
                        }
                        throw InvalidProtocolBufferException.a();
                    }
                    i5 = i7 + 1;
                    cArr[i7] = (char) b;
                    while (i4 < i6) {
                        b2 = bArr[i4];
                        if (b2 >= 0) {
                            i4++;
                            cArr[i5] = (char) b2;
                            i5++;
                        } else {
                            i7 = i5;
                            i2 = i4;
                        }
                    }
                    i7 = i5;
                    i2 = i4;
                }
                return new String(cArr, 0, i7);
            default:
                Charset charset = c0.f10402a;
                String str = new String(bArr, i2, i3, charset);
                if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i2, i3 + i2))) {
                    throw InvalidProtocolBufferException.a();
                }
                return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x023c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x022f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x022e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0183  */
    /* JADX WARN: Code duplicated, block: B:72:0x0187  */
    /* JADX WARN: Code duplicated, block: B:74:0x018a  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:84:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:97:0x01fe  */
    @Override // com.facebook.appevents.c
    public final int q(String str, byte[] bArr, int i2, int i3) {
        int i4;
        char cCharAt;
        int i5;
        int i6;
        char cCharAt2;
        char cCharAt3;
        int i7;
        int i8;
        char cCharAt4;
        char c2 = 2048;
        char c3 = 128;
        char c4 = 55296;
        switch (this.f10453d) {
            case 0:
                int length = str.length();
                int i9 = i3 + i2;
                int i10 = 0;
                while (i10 < length) {
                    int i11 = i10 + i2;
                    if (i11 >= i9 || (cCharAt3 = str.charAt(i10)) >= 128) {
                        if (i10 == length) {
                            return i2 + length;
                        }
                        i4 = i2 + i10;
                        while (i10 < length) {
                            cCharAt = str.charAt(i10);
                            if (cCharAt >= 128 && i4 < i9) {
                                bArr[i4] = (byte) cCharAt;
                                i4++;
                            } else if (cCharAt < 2048 || i4 > i9 - 2) {
                                if ((cCharAt < 55296 && 57343 >= cCharAt) || i4 > i9 - 3) {
                                    if (i4 > i9 - 4) {
                                        if (55296 > cCharAt && cCharAt <= 57343 && ((i5 = i10 + 1) == str.length() || !Character.isSurrogatePair(cCharAt, str.charAt(i5)))) {
                                            throw new Utf8$UnpairedSurrogateException(i10, length);
                                        }
                                        com.facebook.appevents.h.d(cCharAt, i4);
                                        return 0;
                                    }
                                    i6 = i10 + 1;
                                    if (i6 != str.length()) {
                                        cCharAt2 = str.charAt(i6);
                                        if (Character.isSurrogatePair(cCharAt, cCharAt2)) {
                                            int codePoint = Character.toCodePoint(cCharAt, cCharAt2);
                                            bArr[i4] = (byte) ((codePoint >>> 18) | 240);
                                            bArr[i4 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                            int i12 = i4 + 3;
                                            bArr[i4 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                            i4 += 4;
                                            bArr[i12] = (byte) ((codePoint & 63) | 128);
                                            i10 = i6;
                                        } else {
                                            i10 = i6;
                                        }
                                    }
                                    throw new Utf8$UnpairedSurrogateException(i10 - 1, length);
                                }
                                bArr[i4] = (byte) ((cCharAt >>> '\f') | 480);
                                int i13 = i4 + 2;
                                bArr[i4 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                                i4 += 3;
                                bArr[i13] = (byte) ((cCharAt & '?') | 128);
                                i10++;
                            } else {
                                int i14 = i4 + 1;
                                bArr[i4] = (byte) ((cCharAt >>> 6) | 960);
                                i4 += 2;
                                bArr[i14] = (byte) ((cCharAt & '?') | 128);
                            }
                            i10++;
                        }
                        return i4;
                    }
                    bArr[i11] = (byte) cCharAt3;
                    i10++;
                }
                if (i10 == length) {
                    return i2 + length;
                }
                i4 = i2 + i10;
                while (i10 < length) {
                    cCharAt = str.charAt(i10);
                    if (cCharAt >= 128) {
                        if (cCharAt < 2048) {
                            if (cCharAt < 55296) {
                                bArr[i4] = (byte) ((cCharAt >>> '\f') | 480);
                                int i15 = i4 + 2;
                                bArr[i4 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                                i4 += 3;
                                bArr[i15] = (byte) ((cCharAt & '?') | 128);
                            } else {
                                bArr[i4] = (byte) ((cCharAt >>> '\f') | 480);
                                int i16 = i4 + 2;
                                bArr[i4 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                                i4 += 3;
                                bArr[i16] = (byte) ((cCharAt & '?') | 128);
                            }
                            if (i4 > i9 - 4) {
                                if (55296 > cCharAt) {
                                }
                                com.facebook.appevents.h.d(cCharAt, i4);
                                return 0;
                            }
                            i6 = i10 + 1;
                            if (i6 != str.length()) {
                                cCharAt2 = str.charAt(i6);
                                if (Character.isSurrogatePair(cCharAt, cCharAt2)) {
                                    int codePoint2 = Character.toCodePoint(cCharAt, cCharAt2);
                                    bArr[i4] = (byte) ((codePoint2 >>> 18) | 240);
                                    bArr[i4 + 1] = (byte) (((codePoint2 >>> 12) & 63) | 128);
                                    int i17 = i4 + 3;
                                    bArr[i4 + 2] = (byte) (((codePoint2 >>> 6) & 63) | 128);
                                    i4 += 4;
                                    bArr[i17] = (byte) ((codePoint2 & 63) | 128);
                                    i10 = i6;
                                } else {
                                    i10 = i6;
                                }
                            }
                            throw new Utf8$UnpairedSurrogateException(i10 - 1, length);
                        }
                        if (cCharAt < 55296) {
                            bArr[i4] = (byte) ((cCharAt >>> '\f') | 480);
                            int i18 = i4 + 2;
                            bArr[i4 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i4 += 3;
                            bArr[i18] = (byte) ((cCharAt & '?') | 128);
                        } else {
                            bArr[i4] = (byte) ((cCharAt >>> '\f') | 480);
                            int i19 = i4 + 2;
                            bArr[i4 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i4 += 3;
                            bArr[i19] = (byte) ((cCharAt & '?') | 128);
                        }
                        if (i4 > i9 - 4) {
                            if (55296 > cCharAt) {
                            }
                            com.facebook.appevents.h.d(cCharAt, i4);
                            return 0;
                        }
                        i6 = i10 + 1;
                        if (i6 != str.length()) {
                            cCharAt2 = str.charAt(i6);
                            if (Character.isSurrogatePair(cCharAt, cCharAt2)) {
                                int codePoint3 = Character.toCodePoint(cCharAt, cCharAt2);
                                bArr[i4] = (byte) ((codePoint3 >>> 18) | 240);
                                bArr[i4 + 1] = (byte) (((codePoint3 >>> 12) & 63) | 128);
                                int i110 = i4 + 3;
                                bArr[i4 + 2] = (byte) (((codePoint3 >>> 6) & 63) | 128);
                                i4 += 4;
                                bArr[i110] = (byte) ((codePoint3 & 63) | 128);
                                i10 = i6;
                            } else {
                                i10 = i6;
                            }
                        }
                        throw new Utf8$UnpairedSurrogateException(i10 - 1, length);
                    }
                    if (cCharAt < 2048) {
                        if (cCharAt < 55296) {
                            bArr[i4] = (byte) ((cCharAt >>> '\f') | 480);
                            int i111 = i4 + 2;
                            bArr[i4 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i4 += 3;
                            bArr[i111] = (byte) ((cCharAt & '?') | 128);
                        } else {
                            bArr[i4] = (byte) ((cCharAt >>> '\f') | 480);
                            int i112 = i4 + 2;
                            bArr[i4 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i4 += 3;
                            bArr[i112] = (byte) ((cCharAt & '?') | 128);
                        }
                        if (i4 > i9 - 4) {
                            if (55296 > cCharAt) {
                            }
                            com.facebook.appevents.h.d(cCharAt, i4);
                            return 0;
                        }
                        i6 = i10 + 1;
                        if (i6 != str.length()) {
                            cCharAt2 = str.charAt(i6);
                            if (Character.isSurrogatePair(cCharAt, cCharAt2)) {
                                int codePoint4 = Character.toCodePoint(cCharAt, cCharAt2);
                                bArr[i4] = (byte) ((codePoint4 >>> 18) | 240);
                                bArr[i4 + 1] = (byte) (((codePoint4 >>> 12) & 63) | 128);
                                int i113 = i4 + 3;
                                bArr[i4 + 2] = (byte) (((codePoint4 >>> 6) & 63) | 128);
                                i4 += 4;
                                bArr[i113] = (byte) ((codePoint4 & 63) | 128);
                                i10 = i6;
                            } else {
                                i10 = i6;
                            }
                        }
                        throw new Utf8$UnpairedSurrogateException(i10 - 1, length);
                    }
                    if (cCharAt < 55296) {
                        bArr[i4] = (byte) ((cCharAt >>> '\f') | 480);
                        int i114 = i4 + 2;
                        bArr[i4 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                        i4 += 3;
                        bArr[i114] = (byte) ((cCharAt & '?') | 128);
                    } else {
                        bArr[i4] = (byte) ((cCharAt >>> '\f') | 480);
                        int i115 = i4 + 2;
                        bArr[i4 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                        i4 += 3;
                        bArr[i115] = (byte) ((cCharAt & '?') | 128);
                    }
                    if (i4 > i9 - 4) {
                        if (55296 > cCharAt) {
                        }
                        com.facebook.appevents.h.d(cCharAt, i4);
                        return 0;
                    }
                    i6 = i10 + 1;
                    if (i6 != str.length()) {
                        cCharAt2 = str.charAt(i6);
                        if (Character.isSurrogatePair(cCharAt, cCharAt2)) {
                            int codePoint5 = Character.toCodePoint(cCharAt, cCharAt2);
                            bArr[i4] = (byte) ((codePoint5 >>> 18) | 240);
                            bArr[i4 + 1] = (byte) (((codePoint5 >>> 12) & 63) | 128);
                            int i116 = i4 + 3;
                            bArr[i4 + 2] = (byte) (((codePoint5 >>> 6) & 63) | 128);
                            i4 += 4;
                            bArr[i116] = (byte) ((codePoint5 & 63) | 128);
                            i10 = i6;
                        } else {
                            i10 = i6;
                        }
                    }
                    throw new Utf8$UnpairedSurrogateException(i10 - 1, length);
                    i10++;
                }
                return i4;
            default:
                long j2 = i2;
                long j3 = ((long) i3) + j2;
                int length2 = str.length();
                if (length2 > i3 || bArr.length - i3 < i2) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i2 + i3));
                }
                int i20 = 0;
                while (i20 < length2 && (cCharAt4 = str.charAt(i20)) < 128) {
                    m1.j(bArr, j2, (byte) cCharAt4);
                    i20++;
                    j2++;
                }
                if (i20 != length2) {
                    while (i20 < length2) {
                        char cCharAt5 = str.charAt(i20);
                        if (cCharAt5 >= c3 || j2 >= j3) {
                            if (cCharAt5 >= c2 || j2 > j3 - 2) {
                                i7 = i20;
                                if ((cCharAt5 >= c4 && 57343 >= cCharAt5) || j2 > j3 - 3) {
                                    if (j2 > j3 - 4) {
                                        if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i8 = i7 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i8)))) {
                                            throw new Utf8$UnpairedSurrogateException(i7, length2);
                                        }
                                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt5 + " at index " + j2);
                                    }
                                    i20 = i7 + 1;
                                    if (i20 != length2) {
                                        char cCharAt6 = str.charAt(i20);
                                        if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                            int codePoint6 = Character.toCodePoint(cCharAt5, cCharAt6);
                                            m1.j(bArr, j2, (byte) ((codePoint6 >>> 18) | 240));
                                            m1.j(bArr, j2 + 1, (byte) (((codePoint6 >>> 12) & 63) | 128));
                                            long j4 = j2 + 3;
                                            m1.j(bArr, j2 + 2, (byte) (((codePoint6 >>> 6) & 63) | 128));
                                            j2 += 4;
                                            m1.j(bArr, j4, (byte) ((codePoint6 & 63) | 128));
                                        }
                                    } else {
                                        i20 = i7;
                                    }
                                    throw new Utf8$UnpairedSurrogateException(i20 - 1, length2);
                                }
                                m1.j(bArr, j2, (byte) ((cCharAt5 >>> '\f') | 480));
                                long j5 = j2 + 2;
                                m1.j(bArr, j2 + 1, (byte) (((cCharAt5 >>> 6) & 63) | c3));
                                j2 += 3;
                                m1.j(bArr, j5, (byte) ((cCharAt5 & '?') | 128));
                            } else {
                                i7 = i20;
                                long j6 = j2 + 1;
                                m1.j(bArr, j2, (byte) ((cCharAt5 >>> 6) | 960));
                                j2 += 2;
                                m1.j(bArr, j6, (byte) ((cCharAt5 & '?') | c3));
                            }
                            i20 = i7;
                        } else {
                            m1.j(bArr, j2, (byte) cCharAt5);
                            j2++;
                        }
                        i20++;
                        c2 = 2048;
                        c3 = 128;
                        c4 = 55296;
                    }
                }
                return (int) j2;
        }
    }
}
