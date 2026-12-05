package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import com.google.common.util.concurrent.j;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public interface zzcr extends AutoCloseable {
    @Override // java.lang.AutoCloseable
    void close();

    Context zza();

    j zzb(int i2, int i3);

    j zzc(zzcz zzczVar);

    j zzd();

    j zze(zzcz zzczVar, zzdj zzdjVar);

    zzmz zzf();

    Executor zzg();

    boolean zzh();
}
