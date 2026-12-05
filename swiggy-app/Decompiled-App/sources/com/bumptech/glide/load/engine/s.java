package com.bumptech.glide.load.engine;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.request.h f15287a;
    public final /* synthetic */ v b;

    public s(v vVar, com.bumptech.glide.request.h hVar) {
        this.b = vVar;
        this.f15287a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.request.h hVar = this.f15287a;
        hVar.b.a();
        synchronized (hVar.f15564c) {
            synchronized (this.b) {
                try {
                    if (this.b.f15290a.f15289a.contains(new t(this.f15287a, com.bumptech.glide.util.f.b))) {
                        this.b.t.b();
                        v vVar = this.b;
                        com.bumptech.glide.request.h hVar2 = this.f15287a;
                        vVar.getClass();
                        try {
                            hVar2.j(vVar.t, vVar.p);
                            this.b.g(this.f15287a);
                        } catch (Throwable th) {
                            throw new CallbackException(th);
                        }
                    }
                    this.b.c();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
