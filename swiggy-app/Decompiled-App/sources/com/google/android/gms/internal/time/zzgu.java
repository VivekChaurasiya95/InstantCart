package com.google.android.gms.internal.time;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgu extends zzgv {
    private final zzgt zza;

    private zzgu(zzek zzekVar, int i2, zzgt zzgtVar) {
        super(zzekVar, i2);
        this.zza = zzgtVar;
        StringBuilder sb = new StringBuilder("%");
        zzekVar.zzh(sb);
        sb.append(true != zzekVar.zzk() ? 't' : 'T');
        sb.append(zzgtVar.zza());
    }

    public static zzgv zza(zzgt zzgtVar, zzek zzekVar, int i2) {
        return new zzgu(zzekVar, i2, zzgtVar);
    }

    @Override // com.google.android.gms.internal.time.zzgv
    public final void zzb(zzgw zzgwVar, Object obj) {
        zzgwVar.zze(obj, this.zza, zzd());
    }
}
