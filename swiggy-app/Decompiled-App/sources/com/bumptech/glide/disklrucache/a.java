package com.bumptech.glide.disklrucache;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f14994a;

    public a(d dVar) {
        this.f14994a = dVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        synchronized (this.f14994a) {
            try {
                d dVar = this.f14994a;
                if (dVar.f15008i == null) {
                    return null;
                }
                dVar.M();
                if (this.f14994a.s()) {
                    this.f14994a.H();
                    this.f14994a.f15010k = 0;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
