package com.google.android.gms.internal.location;

/* JADX INFO: loaded from: classes4.dex */
final class zzdq extends zzdo {
    private final zzds zza;

    public zzdq(zzds zzdsVar, int i2) {
        super(zzdsVar.size(), i2);
        this.zza = zzdsVar;
    }

    @Override // com.google.android.gms.internal.location.zzdo
    public final Object zza(int i2) {
        return this.zza.get(i2);
    }
}
