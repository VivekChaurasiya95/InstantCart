package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.common.util.concurrent.j;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes4.dex */
final class zzmj extends zzmi {
    private final j zza;

    public zzmj(j jVar) {
        jVar.getClass();
        this.zza = jVar;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlv, com.google.android.gms.internal.mlkit_genai_prompt.zzlw, com.google.common.util.concurrent.j
    public final void addListener(Runnable runnable, Executor executor) {
        this.zza.addListener(runnable, executor);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlv, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.zza.cancel(z);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlv, java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        return this.zza.get();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlv, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.zza.isCancelled();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlv, java.util.concurrent.Future
    public final boolean isDone() {
        return this.zza.isDone();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlv
    public final String toString() {
        return this.zza.toString();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlv, java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.zza.get(j2, timeUnit);
    }
}
