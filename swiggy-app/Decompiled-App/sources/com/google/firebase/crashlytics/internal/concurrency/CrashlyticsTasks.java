package com.google.firebase.crashlytics.internal.concurrency;

import com.bumptech.glide.d;
import com.google.android.datatransport.runtime.scheduling.persistence.f;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.i;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class CrashlyticsTasks {
    private static final Executor DIRECT = new androidx.arch.core.executor.a(1);

    private CrashlyticsTasks() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$race$0(i iVar, AtomicBoolean atomicBoolean, com.google.android.gms.tasks.b bVar, Task task) throws Exception {
        if (task.r()) {
            iVar.d(task.n());
        } else if (task.m() != null) {
            iVar.c(task.m());
        } else if (atomicBoolean.getAndSet(true)) {
            bVar.a();
        }
        return d.J(null);
    }

    public static <T> Task<T> race(Task<T> task, Task<T> task2) {
        com.google.android.gms.tasks.b bVar = new com.google.android.gms.tasks.b();
        i iVar = new i(bVar.f21801a);
        f fVar = new f(2, iVar, new AtomicBoolean(false), bVar);
        Executor executor = DIRECT;
        task.l(executor, fVar);
        task2.l(executor, fVar);
        return iVar.f21802a;
    }
}
