package com.google.mlkit.common.sdkinternal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.mlkit_common.zzrr;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.a;
import com.google.android.gms.tasks.b;
import com.google.android.gms.tasks.i;
import com.google.android.gms.tasks.l;
import com.google.android.gms.tasks.q;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ModelResource {

    @NonNull
    protected final TaskQueue taskQueue;
    private final AtomicInteger zza;
    private final AtomicBoolean zzb;

    public ModelResource() {
        this.zza = new AtomicInteger(0);
        this.zzb = new AtomicBoolean(false);
        this.taskQueue = new TaskQueue();
    }

    @NonNull
    public <T> Task<T> callAfterLoad(@NonNull final Executor executor, @NonNull final Callable<T> callable, @NonNull final a aVar) {
        c0.k(this.zza.get() > 0);
        if (((l) aVar).f21811a.q()) {
            q qVar = new q();
            qVar.x();
            return qVar;
        }
        final b bVar = new b();
        final i iVar = new i(bVar.f21801a);
        this.taskQueue.submit(new Executor() { // from class: com.google.mlkit.common.sdkinternal.zzm
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e2) {
                    if (((l) aVar).f21811a.q()) {
                        bVar.a();
                    } else {
                        iVar.a(e2);
                    }
                    throw e2;
                }
            }
        }, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzn
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(aVar, bVar, callable, iVar);
            }
        });
        return iVar.f21802a;
    }

    public boolean isLoaded() {
        return this.zzb.get();
    }

    public abstract void load() throws MlKitException;

    public void pin() {
        this.zza.incrementAndGet();
    }

    public abstract void release();

    public void unpin(@NonNull Executor executor) {
        unpinWithTask(executor);
    }

    @NonNull
    public Task<Void> unpinWithTask(@NonNull Executor executor) {
        c0.k(this.zza.get() > 0);
        final i iVar = new i();
        this.taskQueue.submit(executor, new Runnable() { // from class: com.google.mlkit.common.sdkinternal.zzl
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(iVar);
            }
        });
        return iVar.f21802a;
    }

    public final void zza(a aVar, b bVar, Callable callable, i iVar) {
        try {
            if (((l) aVar).f21811a.q()) {
                bVar.a();
                return;
            }
            try {
                if (!this.zzb.get()) {
                    load();
                    this.zzb.set(true);
                }
                if (((l) aVar).f21811a.q()) {
                    bVar.a();
                    return;
                }
                Object objCall = callable.call();
                if (((l) aVar).f21811a.q()) {
                    bVar.a();
                } else {
                    iVar.b(objCall);
                }
            } catch (RuntimeException e2) {
                throw new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e2);
            }
        } catch (Exception e3) {
            if (((l) aVar).f21811a.q()) {
                bVar.a();
            } else {
                iVar.a(e3);
            }
        }
    }

    public final /* synthetic */ void zzb(i iVar) {
        int iDecrementAndGet = this.zza.decrementAndGet();
        c0.k(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            release();
            this.zzb.set(false);
        }
        zzrr.zza();
        iVar.b(null);
    }

    public ModelResource(@NonNull TaskQueue taskQueue) {
        this.zza = new AtomicInteger(0);
        this.zzb = new AtomicBoolean(false);
        this.taskQueue = taskQueue;
    }
}
