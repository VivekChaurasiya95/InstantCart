package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes4.dex */
final class zzsr extends zzsn {
    private final zzst zza;

    public zzsr(zzst zzstVar, int i2) {
        super(zzstVar.size(), i2);
        this.zza = zzstVar;
    }

    @Override // com.google.android.gms.internal.gtm.zzsn
    public final Object zza(int i2) {
        return this.zza.get(i2);
    }
}
