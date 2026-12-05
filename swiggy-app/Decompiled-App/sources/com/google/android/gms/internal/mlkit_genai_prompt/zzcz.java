package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzcz {
    public static zzcz zzg(zzp zzpVar) {
        String strZzg = zzpVar.zzg();
        if (strZzg == null) {
            strZzg = "";
        }
        return new zzde(zzpVar.zzi(), zzpVar.zzh(), zzpVar.zzc(), zzpVar.zzd(), zzpVar.zzb(), zzpVar.zze(), zzpVar.zza(), strZzg);
    }

    public abstract int zza();

    public abstract int zzb();

    public abstract int zzc();

    public abstract int zzd();

    public abstract int zze();

    public final zzp zzf() {
        return zzp.zzf(zzj(), zzi(), zzc(), zzd(), zzb(), zze(), zza(), zzh());
    }

    @NonNull
    public abstract String zzh();

    public abstract String zzi();

    public abstract String zzj();
}
