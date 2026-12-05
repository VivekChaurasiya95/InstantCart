package com.google.android.gms.internal.gtm;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
abstract class zzaak {
    public abstract int zza(Object obj);

    public abstract int zzb(Object obj);

    public abstract Object zzc(Object obj);

    public abstract Object zzd(Object obj);

    public abstract Object zze(Object obj, Object obj2);

    public abstract Object zzf();

    public abstract Object zzg(Object obj);

    public abstract void zzh(Object obj, int i2, int i3);

    public abstract void zzi(Object obj, int i2, long j2);

    public abstract void zzj(Object obj, int i2, Object obj2);

    public abstract void zzk(Object obj, int i2, zzud zzudVar);

    public abstract void zzl(Object obj, int i2, long j2);

    public abstract void zzm(Object obj);

    public abstract void zzn(Object obj, Object obj2);

    public abstract void zzo(Object obj, Object obj2);

    public final boolean zzp(Object obj, zzzs zzzsVar) throws IOException {
        int iZzd = zzzsVar.zzd();
        int i2 = iZzd >>> 3;
        int i3 = iZzd & 7;
        if (i3 == 0) {
            zzl(obj, i2, zzzsVar.zzl());
            return true;
        }
        if (i3 == 1) {
            zzi(obj, i2, zzzsVar.zzk());
            return true;
        }
        if (i3 == 2) {
            zzk(obj, i2, zzzsVar.zzp());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                return false;
            }
            if (i3 != 5) {
                throw zzyg.zza();
            }
            zzh(obj, i2, zzzsVar.zzf());
            return true;
        }
        Object objZzf = zzf();
        int i4 = i2 << 3;
        while (zzzsVar.zzc() != Integer.MAX_VALUE && zzp(objZzf, zzzsVar)) {
        }
        if ((4 | i4) != zzzsVar.zzd()) {
            throw zzyg.zzb();
        }
        zzg(objZzf);
        zzj(obj, i2, objZzf);
        return true;
    }

    public abstract boolean zzq(zzzs zzzsVar);

    public abstract void zzr(Object obj, zzur zzurVar) throws IOException;

    public abstract void zzs(Object obj, zzur zzurVar) throws IOException;
}
