package com.google.android.gms.internal.time;

/* JADX INFO: loaded from: classes4.dex */
final class zzcm extends zzck {
    private final zzco zza;

    public zzcm(zzco zzcoVar, int i2) {
        super(zzcoVar.size(), i2);
        this.zza = zzcoVar;
    }

    @Override // com.google.android.gms.internal.time.zzck
    public final Object zza(int i2) {
        return this.zza.get(i2);
    }
}
