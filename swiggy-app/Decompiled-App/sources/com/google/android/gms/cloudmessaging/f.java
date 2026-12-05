package com.google.android.gms.cloudmessaging;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Executor {
    public static final /* synthetic */ f b = new f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f f20539c = new f(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20540a;

    public /* synthetic */ f(int i2) {
        this.f20540a = i2;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f20540a) {
            case 0:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
