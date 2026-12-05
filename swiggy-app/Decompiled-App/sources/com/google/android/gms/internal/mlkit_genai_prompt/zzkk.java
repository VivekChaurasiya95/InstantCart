package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class zzkk {
    Object[] zza = new Object[8];
    int zzb = 0;
    zzkj zzc;

    public final zzkk zza(Object obj, Object obj2) {
        int i2 = this.zzb + 1;
        Object[] objArr = this.zza;
        int length = objArr.length;
        int i3 = i2 + i2;
        if (i3 > length) {
            this.zza = Arrays.copyOf(objArr, zzkc.zzc(length, i3));
        }
        zzjq.zzb(obj, obj2);
        Object[] objArr2 = this.zza;
        int i4 = this.zzb;
        int i5 = i4 + i4;
        objArr2[i5] = obj;
        objArr2[i5 + 1] = obj2;
        this.zzb = i4 + 1;
        return this;
    }

    public final zzkl zzb() {
        zzkj zzkjVar = this.zzc;
        if (zzkjVar != null) {
            throw zzkjVar.zza();
        }
        zzli zzliVarZzg = zzli.zzg(this.zzb, this.zza, this);
        zzkj zzkjVar2 = this.zzc;
        if (zzkjVar2 == null) {
            return zzliVarZzg;
        }
        throw zzkjVar2.zza();
    }
}
