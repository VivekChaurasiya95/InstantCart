package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.mp3.d;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzhbi {
    private static volatile int zza = 100;

    public abstract Object zza(Object obj);

    public abstract Object zzb();

    public abstract Object zzc(Object obj);

    public abstract void zzd(Object obj, int i2, int i3);

    public abstract void zze(Object obj, int i2, long j2);

    public abstract void zzf(Object obj, int i2, Object obj2);

    public abstract void zzg(Object obj, int i2, zzgxk zzgxkVar);

    public abstract void zzh(Object obj, int i2, long j2);

    public abstract void zzi(Object obj);

    public abstract void zzj(Object obj, Object obj2);

    public final boolean zzk(Object obj, zzhaq zzhaqVar, int i2) throws IOException {
        int iZzd = zzhaqVar.zzd();
        int i3 = iZzd >>> 3;
        int i4 = iZzd & 7;
        if (i4 == 0) {
            zzh(obj, i3, zzhaqVar.zzl());
            return true;
        }
        if (i4 == 1) {
            zze(obj, i3, zzhaqVar.zzk());
            return true;
        }
        if (i4 == 2) {
            zzg(obj, i3, zzhaqVar.zzp());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i2 != 0) {
                    return false;
                }
                d.g("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i4 == 5) {
                zzd(obj, i3, zzhaqVar.zzf());
                return true;
            }
            d.c();
            return false;
        }
        Object objZzb = zzb();
        int i5 = i3 << 3;
        int i6 = i2 + 1;
        if (i6 >= zza) {
            d.g("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (zzhaqVar.zzc() != Integer.MAX_VALUE && zzk(objZzb, zzhaqVar, i6)) {
        }
        if ((i5 | 4) == zzhaqVar.zzd()) {
            zzf(obj, i3, zzc(objZzb));
            return true;
        }
        d.g("Protocol message end-group tag did not match expected tag.");
        return false;
    }
}
