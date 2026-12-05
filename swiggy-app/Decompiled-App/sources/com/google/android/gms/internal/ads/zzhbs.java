package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.d;

/* JADX INFO: loaded from: classes4.dex */
final class zzhbs extends zzhbr {
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0080, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    @Override // com.google.android.gms.internal.ads.zzhbr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zza(int i2, byte[] bArr, int i3, int i4) {
        int i5;
        int i6;
        if (i2 != 0) {
            if (i3 >= i4) {
                return i2;
            }
            byte b = (byte) i2;
            if (b < -32) {
                if (b >= -62) {
                    i6 = i3 + 1;
                }
                return -1;
            }
            int i7 = ~(i2 >> 8);
            if (b < -16) {
                byte b2 = (byte) i7;
                if (b2 == 0) {
                    int i8 = i3 + 1;
                    byte b3 = bArr[i3];
                    if (i8 >= i4) {
                        return zzhbu.zzj(b, b3);
                    }
                    i3 = i8;
                    b2 = b3;
                }
                if (b2 <= -65 && ((b != -32 || b2 >= -96) && (b != -19 || b2 < -96))) {
                    i6 = i3 + 1;
                }
                return -1;
            }
            byte b4 = (byte) i7;
            if (b4 == 0) {
                int i9 = i3 + 1;
                b4 = bArr[i3];
                if (i9 >= i4) {
                    return zzhbu.zzj(b, b4);
                }
                i3 = i9;
                i5 = 0;
            } else {
                i5 = i2 >> 16;
            }
            if (i5 == 0) {
                int i10 = i3 + 1;
                byte b5 = bArr[i3];
                if (i10 >= i4) {
                    return zzhbu.zzk(b, b4, b5);
                }
                i3 = i10;
                i5 = b5;
            }
            if (b4 <= -65) {
                if ((((b4 + 112) + (b << 28)) >> 30) == 0 && i5 <= -65) {
                    i6 = i3 + 1;
                }
            }
            return -1;
            i3 = i6;
        }
        while (i3 < i4 && bArr[i3] >= 0) {
            i3++;
        }
        if (i3 >= i4) {
            return 0;
        }
        while (i3 < i4) {
            int i11 = i3 + 1;
            byte b6 = bArr[i3];
            if (b6 >= 0) {
                i3 = i11;
            } else {
                if (b6 < -32) {
                    if (i11 >= i4) {
                        return b6;
                    }
                    if (b6 >= -62) {
                        i3 += 2;
                        if (bArr[i11] > -65) {
                        }
                    }
                    return -1;
                }
                if (b6 >= -16) {
                    if (i11 >= i4 - 2) {
                        return zzhbu.zzc(bArr, i11, i4);
                    }
                    int i12 = i3 + 2;
                    byte b7 = bArr[i11];
                    if (b7 <= -65) {
                        if ((((b7 + 112) + (b6 << 28)) >> 30) == 0) {
                            int i13 = i3 + 3;
                            if (bArr[i12] <= -65) {
                                i3 += 4;
                                if (bArr[i13] > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
                if (i11 >= i4 - 1) {
                    return zzhbu.zzc(bArr, i11, i4);
                }
                int i14 = i3 + 2;
                byte b8 = bArr[i11];
                if (b8 > -65 || (b6 == -32 && b8 < -96)) {
                    return -1;
                }
                if (b6 == -19 && b8 >= -96) {
                    return -1;
                }
                i3 += 3;
                if (bArr[i14] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzhbr
    public final String zzb(byte[] bArr, int i2, int i3) throws zzgzh {
        int i4;
        int length = bArr.length;
        if ((((length - i2) - i3) | i2 | i3) < 0) {
            kotlinx.io.a.u("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(length), Integer.valueOf(i2), Integer.valueOf(i3)});
            return null;
        }
        int i5 = i2 + i3;
        char[] cArr = new char[i3];
        int i6 = 0;
        while (i2 < i5) {
            byte b = bArr[i2];
            if (!zzhbq.zzd(b)) {
                break;
            }
            i2++;
            cArr[i6] = (char) b;
            i6++;
        }
        int i7 = i6;
        while (i2 < i5) {
            int i8 = i2 + 1;
            byte b2 = bArr[i2];
            if (zzhbq.zzd(b2)) {
                cArr[i7] = (char) b2;
                i7++;
                i2 = i8;
                while (i2 < i5) {
                    byte b3 = bArr[i2];
                    if (!zzhbq.zzd(b3)) {
                        break;
                    }
                    i2++;
                    cArr[i7] = (char) b3;
                    i7++;
                }
            } else {
                if (zzhbq.zzf(b2)) {
                    if (i8 >= i5) {
                        d.g("Protocol message had invalid UTF-8.");
                        return null;
                    }
                    i4 = i7 + 1;
                    i2 += 2;
                    zzhbq.zzc(b2, bArr[i8], cArr, i7);
                } else if (zzhbq.zze(b2)) {
                    if (i8 >= i5 - 1) {
                        d.g("Protocol message had invalid UTF-8.");
                        return null;
                    }
                    i4 = i7 + 1;
                    int i9 = i2 + 2;
                    i2 += 3;
                    zzhbq.zzb(b2, bArr[i8], bArr[i9], cArr, i7);
                } else {
                    if (i8 >= i5 - 2) {
                        d.g("Protocol message had invalid UTF-8.");
                        return null;
                    }
                    byte b4 = bArr[i8];
                    int i10 = i2 + 3;
                    byte b5 = bArr[i2 + 2];
                    i2 += 4;
                    zzhbq.zza(b2, b4, b5, bArr[i10], cArr, i7);
                    i7 += 2;
                }
                i7 = i4;
            }
        }
        return new String(cArr, 0, i7);
    }
}
