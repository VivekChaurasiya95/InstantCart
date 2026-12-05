package com.google.android.gms.internal.mlkit_vision_text_common;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzay extends zzam {
    final /* synthetic */ zzba zza;
    private final Object zzb;
    private int zzc;

    public zzay(zzba zzbaVar, int i2) {
        this.zza = zzbaVar;
        this.zzb = zzba.zzg(zzbaVar, i2);
        this.zzc = i2;
    }

    private final void zza() {
        int i2 = this.zzc;
        if (i2 == -1 || i2 >= this.zza.size() || !zzw.zza(this.zzb, zzba.zzg(this.zza, this.zzc))) {
            this.zzc = this.zza.zzw(this.zzb);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzam, java.util.Map.Entry
    public final Object getKey() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzam, java.util.Map.Entry
    public final Object getValue() {
        Map mapZzl = this.zza.zzl();
        if (mapZzl != null) {
            return mapZzl.get(this.zzb);
        }
        zza();
        int i2 = this.zzc;
        if (i2 == -1) {
            return null;
        }
        return zzba.zzj(this.zza, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzam, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Map mapZzl = this.zza.zzl();
        if (mapZzl != null) {
            return mapZzl.put(this.zzb, obj);
        }
        zza();
        int i2 = this.zzc;
        zzba zzbaVar = this.zza;
        if (i2 == -1) {
            zzbaVar.put(this.zzb, obj);
            return null;
        }
        Object objZzj = zzba.zzj(zzbaVar, i2);
        zzba.zzn(zzbaVar, this.zzc, obj);
        return objZzj;
    }
}
