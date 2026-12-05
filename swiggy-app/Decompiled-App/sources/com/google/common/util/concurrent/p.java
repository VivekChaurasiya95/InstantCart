package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends e implements RunnableFuture {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile TrustedListenableFutureTask$TrustedFutureInterruptibleTask f23148e;

    public p(Callable callable) {
        this.f23148e = new TrustedListenableFutureTask$TrustedFutureInterruptibleTask(this, callable);
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final void j() {
        TrustedListenableFutureTask$TrustedFutureInterruptibleTask trustedListenableFutureTask$TrustedFutureInterruptibleTask;
        if (t() && (trustedListenableFutureTask$TrustedFutureInterruptibleTask = this.f23148e) != null) {
            androidx.emoji2.text.m mVar = InterruptibleTask.b;
            androidx.emoji2.text.m mVar2 = InterruptibleTask.f23133a;
            Runnable runnable = trustedListenableFutureTask$TrustedFutureInterruptibleTask.get();
            if (runnable instanceof Thread) {
                InterruptibleTask.Blocker blocker = new InterruptibleTask.Blocker(trustedListenableFutureTask$TrustedFutureInterruptibleTask);
                InterruptibleTask.Blocker.a(blocker, Thread.currentThread());
                if (trustedListenableFutureTask$TrustedFutureInterruptibleTask.compareAndSet(runnable, blocker)) {
                    try {
                        ((Thread) runnable).interrupt();
                        if (trustedListenableFutureTask$TrustedFutureInterruptibleTask.getAndSet(mVar2) == mVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                    } catch (Throwable th) {
                        if (trustedListenableFutureTask$TrustedFutureInterruptibleTask.getAndSet(mVar2) == mVar) {
                            LockSupport.unpark((Thread) runnable);
                        }
                        throw th;
                    }
                }
            }
        }
        this.f23148e = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String p() {
        TrustedListenableFutureTask$TrustedFutureInterruptibleTask trustedListenableFutureTask$TrustedFutureInterruptibleTask = this.f23148e;
        if (trustedListenableFutureTask$TrustedFutureInterruptibleTask == null) {
            return super.p();
        }
        return "task=[" + trustedListenableFutureTask$TrustedFutureInterruptibleTask + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        TrustedListenableFutureTask$TrustedFutureInterruptibleTask trustedListenableFutureTask$TrustedFutureInterruptibleTask = this.f23148e;
        if (trustedListenableFutureTask$TrustedFutureInterruptibleTask != null) {
            trustedListenableFutureTask$TrustedFutureInterruptibleTask.run();
        }
        this.f23148e = null;
    }
}
