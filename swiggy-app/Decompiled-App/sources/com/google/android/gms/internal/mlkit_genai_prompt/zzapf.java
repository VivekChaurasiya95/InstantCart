package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
final class zzapf {
    private static final zzapl zza = new zzapd();
    private final zzapl zzb;

    public zzapf() {
        zzaoj zzaojVarZza = zzaoj.zza();
        int i2 = zzand.zza;
        this.zzb = new zzape(zzaojVarZza, zza);
    }

    public final zzapx zza(Class cls) {
        int i2 = zzapy.zza;
        if (!zzaoo.class.isAssignableFrom(cls)) {
            int i3 = zzand.zza;
        }
        zzapk zzapkVarZzb = this.zzb.zzb(cls);
        if (zzapkVarZzb.zzb()) {
            int i4 = zzand.zza;
            return zzapr.zzb(zzapy.zza(), zzaoe.zza(), zzapkVarZzb.zza());
        }
        int i5 = zzand.zza;
        return zzapq.zzj(cls, zzapkVarZzb, zzapt.zza(), zzapb.zza(), zzapy.zza(), zzapkVarZzb.zzc() + (-1) != 1 ? zzaoe.zza() : null, zzapj.zza());
    }
}
