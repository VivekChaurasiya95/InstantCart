package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.common.util.concurrent.j;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzmm extends zzmk implements j {
    @Override // com.google.common.util.concurrent.j
    public final void addListener(Runnable runnable, Executor executor) {
        zzc().addListener(runnable, executor);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmk
    public /* bridge */ /* synthetic */ Future zzb() {
        throw null;
    }

    public abstract j zzc();
}
