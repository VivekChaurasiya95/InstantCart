package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
final class zzcv implements ThreadFactory {
    private final String zza;
    private final AtomicInteger zzb = new AtomicInteger(1);

    public zzcv(String str) {
        this.zza = str.concat("-thread-");
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new Thread(runnable, l.u(new StringBuilder(), this.zza, this.zzb.getAndIncrement()));
    }
}
