package com.google.android.gms.internal.time;

import java.util.Set;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
final class zzgd extends zzfs {
    private final String zza;
    private final Level zzb;
    private final Set zzc;
    private final zzfb zzd;
    private final int zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgd(String str, String str2, boolean z, int i2, boolean z2, boolean z3) {
        super(str2);
        Level level = Level.ALL;
        Set set = zzgf.zza;
        zzfb zzfbVar = zzgf.zzb;
        this.zza = "";
        this.zze = 2;
        this.zzb = level;
        this.zzc = set;
        this.zzd = zzfbVar;
    }

    @Override // com.google.android.gms.internal.time.zzep
    public final void zzb(zzen zzenVar) {
        String strZzd = (String) zzenVar.zzg().zzc(zzeg.zza);
        if (strZzd == null) {
            strZzd = zzd();
        }
        if (strZzd == null) {
            zzenVar.zzf();
            strZzd = "<unknown class>";
        }
        String str = this.zza;
        zzgf.zzi(zzenVar, zzfx.zza(str, strZzd, true), 2, this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.time.zzep
    public final boolean zzc(Level level) {
        return true;
    }
}
