package com.google.android.gms.internal.mlkit_genai_prompt;

import android.graphics.Bitmap;
import android.net.Uri;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzhl {
    public static zzhl zzh(int i2, Bitmap bitmap) {
        return new zzgw(0, null, bitmap, null, null, null, 1);
    }

    public static zzhl zzi(int i2, String str) {
        return new zzgw(0, str, null, null, null, null, 0);
    }

    public abstract int zza();

    public abstract int zzb();

    public abstract Bitmap zzc();

    public abstract Uri zzd();

    public abstract Uri zze();

    public abstract zzhk zzf();

    public abstract String zzg();
}
