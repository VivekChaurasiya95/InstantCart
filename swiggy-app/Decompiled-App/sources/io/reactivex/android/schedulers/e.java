package io.reactivex.android.schedulers;

import android.os.Handler;
import android.os.Message;
import io.reactivex.r;
import io.reactivex.s;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends s {
    public final Handler b;

    public e(Handler handler) {
        this.b = handler;
    }

    @Override // io.reactivex.s
    public final r a() {
        return new c(this.b);
    }

    @Override // io.reactivex.s
    public final io.reactivex.disposables.b c(Runnable runnable, long j2, TimeUnit timeUnit) {
        if (timeUnit == null) {
            com.google.gson.internal.c.s("unit == null");
            return null;
        }
        Handler handler = this.b;
        d dVar = new d(handler, runnable);
        handler.sendMessageDelayed(Message.obtain(handler, dVar), timeUnit.toMillis(j2));
        return dVar;
    }
}
