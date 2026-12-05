package com.google.mlkit.common.sdkinternal;

import androidx.annotation.NonNull;
import com.google.firebase.inject.Provider;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public class ExecutorSelector {
    private final Provider zza;

    public ExecutorSelector(@NonNull Provider provider) {
        this.zza = provider;
    }

    @NonNull
    public Executor getExecutorToUse(Executor executor) {
        return executor != null ? executor : (Executor) this.zza.get();
    }
}
