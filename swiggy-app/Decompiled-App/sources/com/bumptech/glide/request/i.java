package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f15575a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile h f15576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile c f15577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RequestCoordinator$RequestState f15578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RequestCoordinator$RequestState f15579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15580g;

    public i(Object obj, d dVar) {
        RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
        this.f15578e = requestCoordinator$RequestState;
        this.f15579f = requestCoordinator$RequestState;
        this.b = obj;
        this.f15575a = dVar;
    }

    @Override // com.bumptech.glide.request.d, com.bumptech.glide.request.c
    public final boolean a() {
        boolean z;
        synchronized (this.b) {
            try {
                z = this.f15577d.a() || this.f15576c.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.c
    public final boolean b() {
        boolean z;
        synchronized (this.b) {
            z = this.f15578e == RequestCoordinator$RequestState.SUCCESS;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.c
    public final boolean c() {
        boolean z;
        synchronized (this.b) {
            z = this.f15578e == RequestCoordinator$RequestState.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.c
    public final void clear() {
        synchronized (this.b) {
            this.f15580g = false;
            RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
            this.f15578e = requestCoordinator$RequestState;
            this.f15579f = requestCoordinator$RequestState;
            this.f15577d.clear();
            this.f15576c.clear();
        }
    }

    @Override // com.bumptech.glide.request.d
    public final boolean d(c cVar) {
        boolean z;
        synchronized (this.b) {
            try {
                d dVar = this.f15575a;
                z = (dVar == null || dVar.d(this)) && cVar.equals(this.f15576c) && !a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.d
    public final boolean e(c cVar) {
        boolean z;
        synchronized (this.b) {
            try {
                d dVar = this.f15575a;
                z = (dVar == null || dVar.e(this)) && (cVar.equals(this.f15576c) || this.f15578e != RequestCoordinator$RequestState.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.d
    public final void f(c cVar) {
        synchronized (this.b) {
            try {
                if (!cVar.equals(this.f15576c)) {
                    this.f15579f = RequestCoordinator$RequestState.FAILED;
                    return;
                }
                this.f15578e = RequestCoordinator$RequestState.FAILED;
                d dVar = this.f15575a;
                if (dVar != null) {
                    dVar.f(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.c
    public final boolean g(c cVar) {
        if (!(cVar instanceof i)) {
            return false;
        }
        i iVar = (i) cVar;
        if (this.f15576c == null) {
            if (iVar.f15576c != null) {
                return false;
            }
        } else if (!this.f15576c.g(iVar.f15576c)) {
            return false;
        }
        if (this.f15577d == null) {
            return iVar.f15577d == null;
        }
        return this.f15577d.g(iVar.f15577d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.bumptech.glide.request.d] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // com.bumptech.glide.request.d
    public final d getRoot() {
        ?? root;
        synchronized (this.b) {
            try {
                d dVar = this.f15575a;
                this = this;
                if (dVar != null) {
                    root = dVar.getRoot();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // com.bumptech.glide.request.c
    public final void h() {
        synchronized (this.b) {
            try {
                this.f15580g = true;
                try {
                    if (this.f15578e != RequestCoordinator$RequestState.SUCCESS) {
                        RequestCoordinator$RequestState requestCoordinator$RequestState = this.f15579f;
                        RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                        if (requestCoordinator$RequestState != requestCoordinator$RequestState2) {
                            this.f15579f = requestCoordinator$RequestState2;
                            this.f15577d.h();
                        }
                    }
                    if (this.f15580g) {
                        RequestCoordinator$RequestState requestCoordinator$RequestState3 = this.f15578e;
                        RequestCoordinator$RequestState requestCoordinator$RequestState4 = RequestCoordinator$RequestState.RUNNING;
                        if (requestCoordinator$RequestState3 != requestCoordinator$RequestState4) {
                            this.f15578e = requestCoordinator$RequestState4;
                            this.f15576c.h();
                        }
                    }
                    this.f15580g = false;
                } catch (Throwable th) {
                    this.f15580g = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public final void i(c cVar) {
        synchronized (this.b) {
            try {
                if (cVar.equals(this.f15577d)) {
                    this.f15579f = RequestCoordinator$RequestState.SUCCESS;
                    return;
                }
                this.f15578e = RequestCoordinator$RequestState.SUCCESS;
                d dVar = this.f15575a;
                if (dVar != null) {
                    dVar.i(this);
                }
                if (!this.f15579f.isComplete()) {
                    this.f15577d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.c
    public final boolean isRunning() {
        boolean z;
        synchronized (this.b) {
            z = this.f15578e == RequestCoordinator$RequestState.RUNNING;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.d
    public final boolean j(c cVar) {
        boolean z;
        synchronized (this.b) {
            try {
                d dVar = this.f15575a;
                z = (dVar == null || dVar.j(this)) && cVar.equals(this.f15576c) && this.f15578e != RequestCoordinator$RequestState.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void k(c cVar, c cVar2) {
        this.f15576c = (h) cVar;
        this.f15577d = cVar2;
    }

    @Override // com.bumptech.glide.request.c
    public final void pause() {
        synchronized (this.b) {
            try {
                if (!this.f15579f.isComplete()) {
                    this.f15579f = RequestCoordinator$RequestState.PAUSED;
                    this.f15577d.pause();
                }
                if (!this.f15578e.isComplete()) {
                    this.f15578e = RequestCoordinator$RequestState.PAUSED;
                    this.f15576c.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
