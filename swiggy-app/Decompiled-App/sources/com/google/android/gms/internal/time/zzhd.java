package com.google.android.gms.internal.time;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzhd extends zzhb {
    private static final String zza;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
            if (!property.matches("\\n|\\r(?:\\n)?")) {
                property = "\n";
            }
        } catch (SecurityException unused) {
        }
        zza = property;
    }

    public static int zze(String str, int i2) throws zzhc {
        while (i2 < str.length()) {
            int i3 = i2 + 1;
            if (str.charAt(i2) != '%') {
                i2 = i3;
            } else {
                if (i3 >= str.length()) {
                    throw zzhc.zzd("trailing unquoted '%' character", str, i2);
                }
                char cCharAt = str.charAt(i3);
                if (cCharAt != '%' && cCharAt != 'n') {
                    return i2;
                }
                i2 += 2;
            }
        }
        return -1;
    }

    public abstract int zza(zzha zzhaVar, int i2, String str, int i3, int i4, int i5) throws zzhc;

    @Override // com.google.android.gms.internal.time.zzhb
    public final void zzc(zzha zzhaVar) throws zzhc {
        int i2;
        char cCharAt;
        int i3;
        int i4;
        int i5;
        int i6;
        String strZzk = zzhaVar.zzk();
        int iZze = zze(strZzk, 0);
        int i7 = 0;
        int i8 = -1;
        while (iZze >= 0) {
            int i9 = iZze + 1;
            int i10 = i9;
            int i11 = 0;
            while (true) {
                if (i10 >= strZzk.length()) {
                    throw zzhc.zzd("unterminated parameter", strZzk, iZze);
                }
                i2 = i10 + 1;
                cCharAt = strZzk.charAt(i10);
                char c2 = (char) (cCharAt - '0');
                if (c2 < '\n') {
                    i11 = (i11 * 10) + c2;
                    if (i11 >= 1000000) {
                        throw zzhc.zzc("index too large", strZzk, iZze, i2);
                    }
                    i10 = i2;
                }
            }
            if (cCharAt == '$') {
                if (i10 - i9 == 0) {
                    throw zzhc.zzc("missing index", strZzk, iZze, i2);
                }
                if (strZzk.charAt(i9) == '0') {
                    throw zzhc.zzc("index has leading zero", strZzk, iZze, i2);
                }
                int i12 = i11 - 1;
                if (i2 == strZzk.length()) {
                    throw zzhc.zzd("unterminated parameter", strZzk, iZze);
                }
                strZzk.charAt(i2);
                i6 = i7;
                i5 = i10 + 2;
                i3 = i2;
                i4 = i12;
            } else if (cCharAt != '<') {
                int i13 = i7 + 1;
                i3 = i9;
                i4 = i7;
                i5 = i2;
                i6 = i13;
            } else {
                if (i8 == -1) {
                    throw zzhc.zzc("invalid relative parameter", strZzk, iZze, i2);
                }
                if (i2 == strZzk.length()) {
                    throw zzhc.zzd("unterminated parameter", strZzk, iZze);
                }
                strZzk.charAt(i2);
                i6 = i7;
                i5 = i10 + 2;
                i3 = i2;
                i4 = i8;
            }
            int i14 = i5 - 1;
            while (true) {
                if (i14 >= strZzk.length()) {
                    throw zzhc.zzd("unterminated parameter", strZzk, iZze);
                }
                if (((char) ((strZzk.charAt(i14) & (-33)) - 65)) < 26) {
                    break;
                } else {
                    i14++;
                }
            }
            zzhd zzhdVar = this;
            iZze = zze(strZzk, zzhdVar.zza(zzhaVar, i4, strZzk, iZze, i3, i14));
            this = zzhdVar;
            i8 = i4;
            i7 = i6;
        }
    }

    @Override // com.google.android.gms.internal.time.zzhb
    public final void zzd(StringBuilder sb, String str, int i2, int i3) {
        int i4 = i2;
        while (i2 < i3) {
            int i5 = i2 + 1;
            if (str.charAt(i2) == '%') {
                if (i5 == i3) {
                    break;
                }
                char cCharAt = str.charAt(i5);
                if (cCharAt == '%') {
                    sb.append((CharSequence) str, i4, i5);
                } else if (cCharAt == 'n') {
                    sb.append((CharSequence) str, i4, i2);
                    sb.append(zza);
                }
                i4 = i2 + 2;
                i2 = i4;
            }
            i2 = i5;
        }
        if (i4 < i3) {
            sb.append((CharSequence) str, i4, i3);
        }
    }
}
