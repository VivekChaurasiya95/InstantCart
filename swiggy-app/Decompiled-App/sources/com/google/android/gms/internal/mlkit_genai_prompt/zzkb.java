package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class zzkb extends zzkc {
    Object[] zza;
    int zzb;
    boolean zzc;

    public zzkb(int i2) {
        zzjq.zza(i2, "initialCapacity");
        this.zza = new Object[i2];
        this.zzb = 0;
    }

    private final void zzd(int i2) {
        int length = this.zza.length;
        int iZzc = zzkc.zzc(length, this.zzb + i2);
        if (iZzc > length || this.zzc) {
            this.zza = Arrays.copyOf(this.zza, iZzc);
            this.zzc = false;
        }
    }

    public final zzkb zza(Object obj) {
        obj.getClass();
        zzd(1);
        Object[] objArr = this.zza;
        int i2 = this.zzb;
        this.zzb = i2 + 1;
        objArr[i2] = obj;
        return this;
    }

    public final void zzb(Object[] objArr, int i2) {
        zzkx.zzb(objArr, i2);
        zzd(i2);
        System.arraycopy(objArr, 0, this.zza, this.zzb, i2);
        this.zzb += i2;
    }
}
