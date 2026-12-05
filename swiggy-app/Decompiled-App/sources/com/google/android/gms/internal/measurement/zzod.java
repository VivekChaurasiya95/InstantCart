package com.google.android.gms.internal.measurement;

import com.facebook.appevents.h;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes4.dex */
final class zzod extends zzoe {
    @Override // com.google.android.gms.internal.measurement.zzoe
    public final int zza(String str, byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        char cCharAt;
        int length = str.length();
        int i6 = i3 + i2;
        int i7 = 0;
        while (i7 < length && (i5 = i7 + i2) < i6 && (cCharAt = str.charAt(i7)) < 128) {
            bArr[i5] = (byte) cCharAt;
            i7++;
        }
        if (i7 == length) {
            return i2 + length;
        }
        int i8 = i2 + i7;
        while (i7 < length) {
            char cCharAt2 = str.charAt(i7);
            if (cCharAt2 < 128 && i8 < i6) {
                bArr[i8] = (byte) cCharAt2;
                i8++;
            } else if (cCharAt2 < 2048 && i8 <= i6 - 2) {
                int i9 = i8 + 1;
                bArr[i8] = (byte) ((cCharAt2 >>> 6) | 960);
                i8 += 2;
                bArr[i9] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i8 > i6 - 3) {
                    if (i8 > i6 - 4) {
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i4 = i7 + 1) == str.length() || !Character.isSurrogatePair(cCharAt2, str.charAt(i4)))) {
                            throw new zzog(i7, length);
                        }
                        h.d(cCharAt2, i8);
                        return 0;
                    }
                    int i10 = i7 + 1;
                    if (i10 != str.length()) {
                        char cCharAt3 = str.charAt(i10);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i8] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i8 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i11 = i8 + 3;
                            bArr[i8 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i8 += 4;
                            bArr[i11] = (byte) ((codePoint & 63) | 128);
                            i7 = i10;
                        } else {
                            i7 = i10;
                        }
                    }
                    throw new zzog(i7 - 1, length);
                }
                bArr[i8] = (byte) ((cCharAt2 >>> '\f') | 480);
                int i12 = i8 + 2;
                bArr[i8 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i8 += 3;
                bArr[i12] = (byte) ((cCharAt2 & '?') | 128);
            }
            i7++;
        }
        return i8;
    }

    @Override // com.google.android.gms.internal.measurement.zzoe
    public final int zza(int i2, byte[] bArr, int i3, int i4) {
        while (i3 < i4 && bArr[i3] >= 0) {
            i3++;
        }
        if (i3 >= i4) {
            return 0;
        }
        while (i3 < i4) {
            int i5 = i3 + 1;
            byte b = bArr[i3];
            if (b < 0) {
                if (b < -32) {
                    if (i5 >= i4) {
                        return b;
                    }
                    if (b >= -62) {
                        i3 += 2;
                        if (bArr[i5] > -65) {
                        }
                    }
                    return -1;
                }
                if (b < -16) {
                    if (i5 >= i4 - 1) {
                        return zzoc.zza(bArr, i5, i4);
                    }
                    int i6 = i3 + 2;
                    byte b2 = bArr[i5];
                    if (b2 <= -65 && ((b != -32 || b2 >= -96) && (b != -19 || b2 < -96))) {
                        i3 += 3;
                        if (bArr[i6] > -65) {
                        }
                    }
                    return -1;
                }
                if (i5 >= i4 - 2) {
                    return zzoc.zza(bArr, i5, i4);
                }
                int i7 = i3 + 2;
                byte b3 = bArr[i5];
                if (b3 <= -65) {
                    if ((((b3 + 112) + (b << 28)) >> 30) == 0) {
                        int i8 = i3 + 3;
                        if (bArr[i7] <= -65) {
                            i3 += 4;
                            if (bArr[i8] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i3 = i5;
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzoe
    public final String zza(byte[] bArr, int i2, int i3) throws zzlk {
        if ((i2 | i3 | ((bArr.length - i2) - i3)) >= 0) {
            int i4 = i2 + i3;
            char[] cArr = new char[i3];
            int i5 = 0;
            while (i2 < i4) {
                byte b = bArr[i2];
                if (b < 0) {
                    break;
                }
                i2++;
                zzob.zza(b, cArr, i5);
                i5++;
            }
            int i6 = i5;
            while (i2 < i4) {
                int i7 = i2 + 1;
                byte b2 = bArr[i2];
                if (b2 >= 0) {
                    int i8 = i6 + 1;
                    zzob.zza(b2, cArr, i6);
                    int i9 = i7;
                    while (i9 < i4) {
                        byte b3 = bArr[i9];
                        if (b3 < 0) {
                            break;
                        }
                        i9++;
                        zzob.zza(b3, cArr, i8);
                        i8++;
                    }
                    i6 = i8;
                    i2 = i9;
                } else if (b2 < -32) {
                    if (i7 < i4) {
                        i2 += 2;
                        zzob.zza(b2, bArr[i7], cArr, i6);
                        i6++;
                    } else {
                        throw zzlk.zzd();
                    }
                } else if (b2 < -16) {
                    if (i7 < i4 - 1) {
                        int i10 = i2 + 2;
                        i2 += 3;
                        zzob.zza(b2, bArr[i7], bArr[i10], cArr, i6);
                        i6++;
                    } else {
                        throw zzlk.zzd();
                    }
                } else if (i7 < i4 - 2) {
                    byte b4 = bArr[i7];
                    int i11 = i2 + 3;
                    byte b5 = bArr[i2 + 2];
                    i2 += 4;
                    zzob.zza(b2, b4, b5, bArr[i11], cArr, i6);
                    i6 += 2;
                } else {
                    throw zzlk.zzd();
                }
            }
            return new String(cArr, 0, i6);
        }
        a.u("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)});
        return null;
    }
}
