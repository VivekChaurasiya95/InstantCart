package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.o;

/* JADX INFO: loaded from: classes4.dex */
final class zzas implements zzcs {
    private o zza;

    public zzas(o oVar) {
        this.zza = oVar;
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final synchronized o zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final synchronized void zzc(o oVar) {
        o oVar2 = this.zza;
        if (oVar2 != oVar) {
            oVar2.a();
            this.zza = oVar;
        }
    }
}
