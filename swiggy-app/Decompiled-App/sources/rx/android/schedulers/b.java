package rx.android.schedulers;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rx.h;
import rx.k;
import rx.subscriptions.e;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f90967a;
    public final rx.android.plugins.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f90968c;

    public b(Handler handler) {
        this.f90967a = handler;
        AtomicReference atomicReference = rx.android.plugins.a.b.f90964a;
        if (atomicReference.get() == null) {
            while (!atomicReference.compareAndSet(null, rx.android.plugins.b.f90965a) && atomicReference.get() == null) {
            }
        }
        this.b = (rx.android.plugins.b) atomicReference.get();
    }

    @Override // rx.k
    public final boolean a() {
        return this.f90968c;
    }

    @Override // rx.k
    public final void b() {
        this.f90968c = true;
        this.f90967a.removeCallbacksAndMessages(this);
    }

    @Override // rx.h
    public final k c(rx.functions.a aVar) {
        return d(aVar, 0L, TimeUnit.MILLISECONDS);
    }

    @Override // rx.h
    public final k d(rx.functions.a aVar, long j2, TimeUnit timeUnit) {
        rx.subscriptions.d dVar = e.f91083a;
        if (this.f90968c) {
            return dVar;
        }
        this.b.getClass();
        Handler handler = this.f90967a;
        c cVar = new c(aVar, handler);
        Message messageObtain = Message.obtain(handler, cVar);
        messageObtain.obj = this;
        this.f90967a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j2));
        if (!this.f90968c) {
            return cVar;
        }
        this.f90967a.removeCallbacks(cVar);
        return dVar;
    }
}
