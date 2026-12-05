package io.reactivex.android.schedulers;

import android.os.Handler;
import android.os.Message;
import io.reactivex.r;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f86428a;
    public volatile boolean b;

    public c(Handler handler) {
        this.f86428a = handler;
    }

    @Override // io.reactivex.r
    public final io.reactivex.disposables.b b(Runnable runnable, long j2, TimeUnit timeUnit) {
        if (timeUnit == null) {
            com.google.gson.internal.c.s("unit == null");
            return null;
        }
        if (this.b) {
            return io.reactivex.disposables.c.a();
        }
        Handler handler = this.f86428a;
        d dVar = new d(handler, runnable);
        Message messageObtain = Message.obtain(handler, dVar);
        messageObtain.obj = this;
        this.f86428a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j2));
        if (!this.b) {
            return dVar;
        }
        this.f86428a.removeCallbacks(dVar);
        return io.reactivex.disposables.c.a();
    }

    @Override // io.reactivex.disposables.b
    public final void dispose() {
        this.b = true;
        this.f86428a.removeCallbacksAndMessages(this);
    }

    @Override // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.b;
    }
}
