package androidx.concurrent.futures;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f8870d = new d(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f8871a;
    public final Executor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f8872c;

    public d(Runnable runnable, Executor executor) {
        this.f8871a = runnable;
        this.b = executor;
    }
}
