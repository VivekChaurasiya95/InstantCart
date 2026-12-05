package com.google.android.gms.internal.time;

import in.juspay.hyper.constants.LogCategory;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzha {
    private final zzfr zza;
    private int zzb = 0;
    private int zzc = -1;

    public zzha(zzfr zzfrVar) {
        zzhf.zza(zzfrVar, LogCategory.CONTEXT);
        this.zza = zzfrVar;
    }

    public abstract Object zza();

    public abstract void zzc(int i2, int i3, zzgv zzgvVar);

    public final int zzh() {
        return this.zzc + 1;
    }

    public final zzhb zzi() {
        return this.zza.zza();
    }

    public final Object zzj() {
        this.zza.zza().zzc(this);
        int i2 = this.zzb;
        if (((i2 + 1) & i2) != 0 || (this.zzc > 31 && i2 != -1)) {
            throw zzhc.zzb(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i2))), this.zza.zzb());
        }
        return zza();
    }

    public final String zzk() {
        return this.zza.zzb();
    }

    public final void zzl(int i2, int i3, zzgv zzgvVar) {
        if (zzgvVar.zzc() < 32) {
            this.zzb |= 1 << zzgvVar.zzc();
        }
        this.zzc = Math.max(this.zzc, zzgvVar.zzc());
        zzc(i2, i3, zzgvVar);
    }
}
