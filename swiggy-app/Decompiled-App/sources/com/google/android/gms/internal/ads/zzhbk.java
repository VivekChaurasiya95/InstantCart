package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
final class zzhbk extends zzhbi {
    @Override // com.google.android.gms.internal.ads.zzhbi
    public final /* bridge */ /* synthetic */ Object zza(Object obj) {
        zzgys zzgysVar = (zzgys) obj;
        zzhbj zzhbjVar = zzgysVar.zzt;
        if (zzhbjVar != zzhbj.zzc()) {
            return zzhbjVar;
        }
        zzhbj zzhbjVarZzf = zzhbj.zzf();
        zzgysVar.zzt = zzhbjVarZzf;
        return zzhbjVarZzf;
    }

    @Override // com.google.android.gms.internal.ads.zzhbi
    public final /* synthetic */ Object zzb() {
        return zzhbj.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzhbi
    public final /* synthetic */ Object zzc(Object obj) {
        zzhbj zzhbjVar = (zzhbj) obj;
        zzhbjVar.zzh();
        return zzhbjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhbi
    public final /* bridge */ /* synthetic */ void zzd(Object obj, int i2, int i3) {
        ((zzhbj) obj).zzj((i2 << 3) | 5, Integer.valueOf(i3));
    }

    @Override // com.google.android.gms.internal.ads.zzhbi
    public final /* bridge */ /* synthetic */ void zze(Object obj, int i2, long j2) {
        ((zzhbj) obj).zzj((i2 << 3) | 1, Long.valueOf(j2));
    }

    @Override // com.google.android.gms.internal.ads.zzhbi
    public final /* bridge */ /* synthetic */ void zzf(Object obj, int i2, Object obj2) {
        ((zzhbj) obj).zzj((i2 << 3) | 3, (zzhbj) obj2);
    }

    @Override // com.google.android.gms.internal.ads.zzhbi
    public final /* bridge */ /* synthetic */ void zzg(Object obj, int i2, zzgxk zzgxkVar) {
        ((zzhbj) obj).zzj((i2 << 3) | 2, zzgxkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhbi
    public final /* bridge */ /* synthetic */ void zzh(Object obj, int i2, long j2) {
        ((zzhbj) obj).zzj(i2 << 3, Long.valueOf(j2));
    }

    @Override // com.google.android.gms.internal.ads.zzhbi
    public final void zzi(Object obj) {
        ((zzgys) obj).zzt.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzhbi
    public final /* synthetic */ void zzj(Object obj, Object obj2) {
        ((zzgys) obj).zzt = (zzhbj) obj2;
    }
}
