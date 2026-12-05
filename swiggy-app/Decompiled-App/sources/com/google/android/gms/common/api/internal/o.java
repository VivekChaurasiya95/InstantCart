package com.google.android.gms.common.api.internal;

import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f20650d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f20651a;
    public volatile Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile m f20652c;

    public o(Looper looper, Object obj, String str) {
        this.f20651a = new androidx.core.os.g(looper);
        com.google.android.gms.common.internal.c0.j(obj, "Listener must not be null");
        this.b = obj;
        com.google.android.gms.common.internal.c0.f(str);
        this.f20652c = new m(obj, str);
    }

    public final void a() {
        synchronized (f20650d) {
            this.b = null;
            this.f20652c = null;
        }
    }

    public final m b() {
        m mVar;
        synchronized (f20650d) {
            mVar = this.f20652c;
        }
        return mVar;
    }

    public final void c(n nVar) {
        this.f20651a.execute(new androidx.camera.core.impl.utils.futures.j(9, this, nVar));
    }

    public o(Object obj, String str, Executor executor) {
        com.google.android.gms.common.internal.c0.j(executor, "Executor must not be null");
        this.f20651a = executor;
        com.google.android.gms.common.internal.c0.j(obj, "Listener must not be null");
        this.b = obj;
        com.google.android.gms.common.internal.c0.f(str);
        this.f20652c = new m(obj, str);
    }
}
