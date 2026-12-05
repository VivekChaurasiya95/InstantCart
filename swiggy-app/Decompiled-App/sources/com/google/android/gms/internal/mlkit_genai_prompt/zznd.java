package com.google.android.gms.internal.mlkit_genai_prompt;

import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
final class zznd extends zzlv.zzf implements Runnable {
    private final Runnable zza;

    public zznd(Runnable runnable) {
        runnable.getClass();
        this.zza = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.run();
        } catch (Throwable th) {
            zzl(th);
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzlv
    public final String zzc() {
        return w.D("task=[", this.zza.toString(), "]");
    }
}
