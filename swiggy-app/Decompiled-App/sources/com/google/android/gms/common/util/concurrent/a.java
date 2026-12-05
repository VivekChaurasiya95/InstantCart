package com.google.android.gms.common.util.concurrent;

import com.google.android.gms.common.internal.c0;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20893a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f20894c;

    public a(String str, int i2) {
        this.f20893a = i2;
        switch (i2) {
            case 1:
                this.b = str;
                this.f20894c = new AtomicInteger(1);
                break;
            default:
                this.f20894c = Executors.defaultThreadFactory();
                c0.j(str, "Name must not be null");
                this.b = str;
                break;
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        int i2 = this.f20893a;
        Object obj = this.f20894c;
        String str = this.b;
        switch (i2) {
            case 0:
                Thread threadNewThread = ((ThreadFactory) obj).newThread(new com.bumptech.glide.load.engine.a(runnable, 2));
                threadNewThread.setName(str);
                return threadNewThread;
            default:
                runnable.getClass();
                return new Thread(runnable, str + '-' + ((AtomicInteger) obj).getAndIncrement());
        }
    }
}
