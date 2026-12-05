package com.google.android.gms.internal.measurement;

import com.google.gson.internal.c;
import defpackage.e;

/* JADX INFO: loaded from: classes4.dex */
final class zzcd extends zzcl {
    private String zza;
    private boolean zzb;
    private zzco zzc;
    private byte zzd;

    @Override // com.google.android.gms.internal.measurement.zzcl
    public final zzcm zza() {
        if (this.zzd == 3 && this.zza != null && this.zzc != null) {
            return new zzce(this.zza, this.zzb, this.zzc);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" fileOwner");
        }
        if ((this.zzd & 1) == 0) {
            sb.append(" hasDifferentDmaOwner");
        }
        if ((this.zzd & 2) == 0) {
            sb.append(" skipChecks");
        }
        if (this.zzc == null) {
            sb.append(" filePurpose");
        }
        e.f("Missing required properties:".concat(String.valueOf(sb)));
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcl
    public final zzcl zzb(boolean z) {
        this.zzb = z;
        this.zzd = (byte) (this.zzd | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzcl
    public final zzcl zza(zzco zzcoVar) {
        if (zzcoVar != null) {
            this.zzc = zzcoVar;
            return this;
        }
        c.s("Null filePurpose");
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.zzcl
    public final zzcl zza(boolean z) {
        this.zzd = (byte) (this.zzd | 1);
        return this;
    }

    public final zzcl zza(String str) {
        this.zza = str;
        return this;
    }
}
