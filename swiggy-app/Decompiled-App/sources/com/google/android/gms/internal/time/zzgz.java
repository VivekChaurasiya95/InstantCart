package com.google.android.gms.internal.time;

import com.newrelic.agent.android.util.SafeJsonPrimitive;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgz extends zzhd {
    private static final zzhd zza = new zzgz();

    private zzgz() {
    }

    public static zzhd zzb() {
        return zza;
    }

    @Override // com.google.android.gms.internal.time.zzhd
    public final int zza(zzha zzhaVar, int i2, String str, int i3, int i4, int i5) throws zzhc {
        zzgv zzgvVarZza;
        char cCharAt = str.charAt(i5);
        zzek zzekVarZzg = zzek.zzg(str, i4, i5, (cCharAt & SafeJsonPrimitive.NULL_CHAR) == 0);
        zzej zzejVarZzc = zzej.zzc(cCharAt);
        int i6 = i5 + 1;
        if (zzejVarZzc != null) {
            if (!zzekVarZzg.zzi(zzejVarZzc)) {
                throw zzhc.zzc("invalid format specifier", str, i3, i6);
            }
            zzgvVarZza = zzgx.zza(i2, zzejVarZzc, zzekVarZzg);
        } else if (cCharAt == 't' || cCharAt == 'T') {
            if (!zzekVarZzg.zzl(160, false)) {
                throw zzhc.zzc("invalid format specification", str, i3, i6);
            }
            int i7 = i5 + 2;
            if (i7 > str.length()) {
                throw zzhc.zza("truncated format specifier", str, i3);
            }
            zzgt zzgtVarZzb = zzgt.zzb(str.charAt(i6));
            if (zzgtVarZzb == null) {
                throw zzhc.zza("illegal date/time conversion", str, i6);
            }
            zzgvVarZza = zzgu.zza(zzgtVarZzb, zzekVarZzg, i2);
            i6 = i7;
        } else {
            if (cCharAt != 'h' && cCharAt != 'H') {
                throw zzhc.zzc("invalid format specification", str, i3, i6);
            }
            if (!zzekVarZzg.zzl(160, false)) {
                throw zzhc.zzc("invalid format specification", str, i3, i6);
            }
            zzgvVarZza = new zzgy(zzekVarZzg, i2, zzekVarZzg);
        }
        zzhaVar.zzl(i3, i6, zzgvVarZza);
        return i6;
    }
}
