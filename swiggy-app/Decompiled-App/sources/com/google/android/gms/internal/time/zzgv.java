package com.google.android.gms.internal.time;

import androidx.camera.camera2.internal.l;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzgv {
    private final int zza;
    private final zzek zzb;

    public zzgv(zzek zzekVar, int i2) {
        if (zzekVar == null) {
            c.t("format options cannot be null");
            throw null;
        }
        if (i2 < 0) {
            c.t(l.i(i2, "invalid index: "));
            throw null;
        }
        this.zza = i2;
        this.zzb = zzekVar;
    }

    public abstract void zzb(zzgw zzgwVar, Object obj);

    public final int zzc() {
        return this.zza;
    }

    public final zzek zzd() {
        return this.zzb;
    }

    public final void zze(zzgw zzgwVar, Object[] objArr) {
        int i2 = this.zza;
        if (i2 >= objArr.length) {
            zzgwVar.zzf();
            return;
        }
        Object obj = objArr[i2];
        if (obj != null) {
            zzb(zzgwVar, obj);
        } else {
            zzgwVar.zzg();
        }
    }
}
