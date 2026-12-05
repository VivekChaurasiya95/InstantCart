package com.google.android.gms.internal.maps;

/* JADX INFO: loaded from: classes4.dex */
final class zzbi extends zzbe {
    private final zzbk zza;

    public zzbi(zzbk zzbkVar, int i2) {
        super(zzbkVar.size(), i2);
        this.zza = zzbkVar;
    }

    @Override // com.google.android.gms.internal.maps.zzbe
    public final Object zza(int i2) {
        return this.zza.get(i2);
    }
}
