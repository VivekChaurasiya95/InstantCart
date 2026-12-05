package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes4.dex */
final class zzaax extends zzaaw {
    @Override // com.google.android.gms.internal.gtm.zzaaw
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
            if (b >= 0) {
                i3 = i5;
            } else {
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
                if (b >= -16) {
                    if (i5 >= i4 - 2) {
                        return zzaaz.zza(bArr, i5, i4);
                    }
                    int i6 = i3 + 2;
                    byte b2 = bArr[i5];
                    if (b2 <= -65) {
                        if ((((b2 + 112) + (b << 28)) >> 30) == 0) {
                            int i7 = i3 + 3;
                            if (bArr[i6] <= -65) {
                                i3 += 4;
                                if (bArr[i7] > -65) {
                                }
                            }
                        }
                    }
                    return -1;
                }
                if (i5 >= i4 - 1) {
                    return zzaaz.zza(bArr, i5, i4);
                }
                int i8 = i3 + 2;
                byte b3 = bArr[i5];
                if (b3 > -65 || (b == -32 && b3 < -96)) {
                    return -1;
                }
                if (b == -19 && b3 >= -96) {
                    return -1;
                }
                i3 += 3;
                if (bArr[i8] > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }
}
