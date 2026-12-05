package com.google.android.gms.internal.mlkit_genai_prompt;

/* JADX INFO: loaded from: classes4.dex */
public final class zzij {
    private final zzke zza;
    private final zzke zzb;
    private Boolean zzc;

    private zzij() {
        int i2 = zzki.zzd;
        this.zza = new zzke();
        this.zzb = new zzke();
    }

    public final zzij zza(zzio zzioVar) {
        zziw.zzc(this.zzc, "Must call internal() or external() before appending rules.");
        this.zza.zzd(zzioVar);
        return this;
    }

    public final zzij zzb() {
        zziw.zzh(this.zzc == null, "A SourcePolicy can only set internal() or external() once.");
        this.zzc = Boolean.FALSE;
        return this;
    }

    public final zzij zzc() {
        zziw.zzh(this.zzc == null, "A SourcePolicy can only set internal() or external() once.");
        this.zzc = Boolean.TRUE;
        return this;
    }

    public final zzik zzd() {
        zziw.zzc(this.zzc, "Must call internal() or external() when building a SourcePolicy.");
        return new zzik(this.zzc.booleanValue(), false, this.zza.zze(), this.zzb.zze(), null);
    }

    public /* synthetic */ zzij(zzil zzilVar) {
        int i2 = zzki.zzd;
        this.zza = new zzke();
        this.zzb = new zzke();
    }
}
