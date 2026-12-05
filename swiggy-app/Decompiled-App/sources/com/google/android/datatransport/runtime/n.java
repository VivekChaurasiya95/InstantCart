package com.google.android.datatransport.runtime;

import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class n implements com.google.android.datatransport.runtime.dagger.internal.b {
    @Override // javax.inject.a
    public final Object get() {
        return new androidx.work.impl.utils.taskexecutor.b(Executors.newSingleThreadExecutor(), 1);
    }
}
