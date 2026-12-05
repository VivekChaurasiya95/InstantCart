package com.google.android.gms.internal.time;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzcy extends zzdf implements zzdn {
    public zzcy(Level level, boolean z) {
        super(level, false, zzfp.zzb());
    }

    @Override // com.google.android.gms.internal.time.zzdf
    public final zzhb zzc() {
        return zzgz.zzb();
    }

    @Override // com.google.android.gms.internal.time.zzdf
    public final boolean zzd(zzdi zzdiVar) {
        zzet zzetVarZzg = zzg();
        int iZza = zzetVarZzg.zza();
        for (int i2 = 0; i2 < iZza; i2++) {
            if (zzetVarZzg.zzb(i2).zzf() == "eye3tag") {
                if (zzetVarZzg.zzc(zzdd.zza) != null) {
                    break;
                }
                zzdq zzdqVar = zzdd.zzi;
                if (zzetVarZzg.zzc(zzdqVar) != null) {
                    break;
                }
                zzk(zzdqVar, zzeb.SMALL);
                break;
            }
        }
        return super.zzd(zzdiVar);
    }
}
