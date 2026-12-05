package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.o;
import com.google.android.gms.location.l;

/* JADX INFO: loaded from: classes4.dex */
final class zzcz extends l {
    private final zzcs zza;

    public zzcz(zzcs zzcsVar) {
        super("com.google.android.gms.location.ILocationListener");
        this.zza = zzcsVar;
    }

    @Override // com.google.android.gms.location.m
    public final void zzd(Location location) {
        this.zza.zza().c(new zzcx(this, location));
    }

    @Override // com.google.android.gms.location.m
    public final void zze() {
        this.zza.zza().c(new zzcy(this));
    }

    public final zzcz zzf(o oVar) {
        this.zza.zzc(oVar);
        return this;
    }

    public final void zzg() {
        this.zza.zza().a();
    }
}
