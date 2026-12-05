package com.google.android.gms.internal.mlkit_common;

import com.facebook.appevents.j;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class zznl {
    private final zznh zza;
    private final zznj zzb = null;
    private final zznj zzc = null;
    private final Boolean zzd = null;

    public /* synthetic */ zznl(zzni zzniVar, zznk zznkVar) {
        this.zza = zzniVar.zza;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof zznl) && j.t(this.zza, ((zznl) obj).zza) && j.t(null, null) && j.t(null, null) && j.t(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, null, null, null});
    }

    @zzbc(zza = 1)
    public final zznh zza() {
        return this.zza;
    }
}
