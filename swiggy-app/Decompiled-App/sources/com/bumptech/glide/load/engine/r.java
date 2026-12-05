package com.bumptech.glide.load.engine;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.request.h f15286a;
    public final /* synthetic */ v b;

    public r(v vVar, com.bumptech.glide.request.h hVar) {
        this.b = vVar;
        this.f15286a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.bumptech.glide.request.h hVar = this.f15286a;
        hVar.b.a();
        synchronized (hVar.f15564c) {
            synchronized (this.b) {
                try {
                    if (this.b.f15290a.f15289a.contains(new t(this.f15286a, com.bumptech.glide.util.f.b))) {
                        v vVar = this.b;
                        com.bumptech.glide.request.h hVar2 = this.f15286a;
                        vVar.getClass();
                        try {
                            hVar2.i(vVar.r, 5);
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
