package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends AbstractFuture.g implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Runnable f23147e;

    public m(Runnable runnable) {
        runnable.getClass();
        this.f23147e = runnable;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    public final String p() {
        return "task=[" + this.f23147e + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f23147e.run();
        } catch (Error | RuntimeException e2) {
            s(e2);
            throw e2;
        }
    }
}
