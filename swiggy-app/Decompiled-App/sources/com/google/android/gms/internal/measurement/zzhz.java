package com.google.android.gms.internal.measurement;

import android.content.Context;
import androidx.camera.camera2.internal.l;
import com.google.common.base.q;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
final class zzhz extends zziy {
    private final Context zza;
    private final q zzb;

    public zzhz(Context context, q qVar) {
        if (context == null) {
            c.s("Null context");
            throw null;
        }
        this.zza = context;
        this.zzb = qVar;
    }

    public final boolean equals(Object obj) {
        q qVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zziy) {
            zziy zziyVar = (zziy) obj;
            if (this.zza.equals(zziyVar.zza()) && ((qVar = this.zzb) != null ? qVar.equals(zziyVar.zzb()) : zziyVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        q qVar = this.zzb;
        return (qVar == null ? 0 : qVar.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return l.q("FlagsContext{context=", String.valueOf(this.zza), ", hermeticFileOverrides=", String.valueOf(this.zzb), "}");
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zziy
    public final q zzb() {
        return this.zzb;
    }
}
