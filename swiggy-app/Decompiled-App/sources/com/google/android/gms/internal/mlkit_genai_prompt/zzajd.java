package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
public final class zzajd {
    private Integer zza;
    private zzaew zzb;
    private Boolean zzc;
    private Integer zzd;
    private Integer zze;
    private Long zzf;
    private Long zzg;

    public final zzajd zzb(zzaew zzaewVar) {
        this.zzb = zzaewVar;
        return this;
    }

    public final zzajd zzc(Integer num) {
        this.zza = num;
        return this;
    }

    public final zzajd zzd(Long l2) {
        this.zzg = Long.valueOf(l2.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzajd zze(Integer num) {
        this.zzd = num;
        return this;
    }

    public final zzajd zzf(Boolean bool) {
        this.zzc = bool;
        return this;
    }

    public final zzajd zzg(Long l2) {
        this.zzf = Long.valueOf(l2.longValue() & Long.MAX_VALUE);
        return this;
    }

    public final zzajd zzh(Integer num) {
        this.zze = num;
        return this;
    }

    public final zzajf zzi() {
        return new zzajf(this, null);
    }
}
