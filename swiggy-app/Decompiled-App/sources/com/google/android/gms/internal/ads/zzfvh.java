package com.google.android.gms.internal.ads;

import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
final class zzfvh extends zzfva {
    private final Object zza;

    public zzfvh(Object obj) {
        this.zza = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzfvh) {
            return this.zza.equals(((zzfvh) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() + 1502476572;
    }

    public final String toString() {
        return w.D("Optional.of(", this.zza.toString(), ")");
    }

    @Override // com.google.android.gms.internal.ads.zzfva
    public final zzfva zza(zzfur zzfurVar) {
        Object objApply = zzfurVar.apply(this.zza);
        zzfvc.zzc(objApply, "the Function passed to Optional.transform() must not return null.");
        return new zzfvh(objApply);
    }

    @Override // com.google.android.gms.internal.ads.zzfva
    public final Object zzb(Object obj) {
        return this.zza;
    }
}
