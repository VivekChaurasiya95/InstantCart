package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.o;
import com.google.android.gms.tasks.i;

/* JADX INFO: loaded from: classes4.dex */
final class zzck implements zzcs {
    final /* synthetic */ o zza;
    final /* synthetic */ i zzb;

    public zzck(zzda zzdaVar, o oVar, i iVar) {
        this.zza = oVar;
        this.zzb = iVar;
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final o zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final void zzb() {
        this.zzb.d(null);
    }

    @Override // com.google.android.gms.internal.location.zzcs
    public final void zzc(o oVar) {
        throw new IllegalStateException();
    }
}
