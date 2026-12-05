package com.google.android.gms.internal.time;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class zze extends zzef {
    public static final zzdq zza = zzf.zza;
    private int zzc;

    public zze(zzep zzepVar, int i2, String str) {
        super(zzepVar);
        this.zzc = -1;
    }

    @Override // com.google.android.gms.internal.time.zzcs
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzec zza(Level level) {
        if (!zze(level)) {
            return zzef.zzb;
        }
        int i2 = this.zzc != -1 ? 0 : 326;
        this.zzc = -1;
        return new zzd(this, level, false).zzb(i2);
    }
}
