package com.google.android.gms.analytics;

import android.content.Context;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.gtm.zzax;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes4.dex */
public final class n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile n f20309f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f20310a;
    public final CopyOnWriteArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f20311c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile zzax f20312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f20313e;

    public n(Context context) {
        Context applicationContext = context.getApplicationContext();
        c0.i(applicationContext);
        this.f20310a = applicationContext;
        this.f20311c = new k(this);
        this.b = new CopyOnWriteArrayList();
        new h();
    }

    public static void b() {
        if (Thread.currentThread() instanceof m) {
            return;
        }
        defpackage.e.f("Call expected from worker thread");
    }

    public final Future a(Callable callable) {
        if (!(Thread.currentThread() instanceof m)) {
            return this.f20311c.submit(callable);
        }
        FutureTask futureTask = new FutureTask(callable);
        futureTask.run();
        return futureTask;
    }
}
