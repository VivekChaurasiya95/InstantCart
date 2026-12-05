package com.bumptech.glide.request;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements d, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f15551a;
    public final d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile c f15552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile c f15553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RequestCoordinator$RequestState f15554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RequestCoordinator$RequestState f15555f;

    public b(Object obj, d dVar) {
        RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
        this.f15554e = requestCoordinator$RequestState;
        this.f15555f = requestCoordinator$RequestState;
        this.f15551a = obj;
        this.b = dVar;
    }

    @Override // com.bumptech.glide.request.d, com.bumptech.glide.request.c
    public final boolean a() {
        boolean z;
        synchronized (this.f15551a) {
            try {
                z = this.f15552c.a() || this.f15553d.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.c
    public final boolean b() {
        boolean z;
        synchronized (this.f15551a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.f15554e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.SUCCESS;
                z = requestCoordinator$RequestState == requestCoordinator$RequestState2 || this.f15555f == requestCoordinator$RequestState2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.c
    public final boolean c() {
        boolean z;
        synchronized (this.f15551a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.f15554e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.CLEARED;
                z = requestCoordinator$RequestState == requestCoordinator$RequestState2 && this.f15555f == requestCoordinator$RequestState2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.c
    public final void clear() {
        synchronized (this.f15551a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
                this.f15554e = requestCoordinator$RequestState;
                this.f15552c.clear();
                if (this.f15555f != requestCoordinator$RequestState) {
                    this.f15555f = requestCoordinator$RequestState;
                    this.f15553d.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public final boolean d(c cVar) {
        boolean z;
        boolean zEquals;
        RequestCoordinator$RequestState requestCoordinator$RequestState;
        synchronized (this.f15551a) {
            d dVar = this.b;
            z = false;
            if (dVar == null || dVar.d(this)) {
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = this.f15554e;
                RequestCoordinator$RequestState requestCoordinator$RequestState3 = RequestCoordinator$RequestState.FAILED;
                if (requestCoordinator$RequestState2 != requestCoordinator$RequestState3) {
                    zEquals = cVar.equals(this.f15552c);
                } else {
                    zEquals = cVar.equals(this.f15553d) && ((requestCoordinator$RequestState = this.f15555f) == RequestCoordinator$RequestState.SUCCESS || requestCoordinator$RequestState == requestCoordinator$RequestState3);
                }
                if (zEquals) {
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.d
    public final boolean e(c cVar) {
        boolean z;
        synchronized (this.f15551a) {
            d dVar = this.b;
            z = dVar == null || dVar.e(this);
        }
        return z;
    }

    @Override // com.bumptech.glide.request.d
    public final void f(c cVar) {
        synchronized (this.f15551a) {
            try {
                if (cVar.equals(this.f15553d)) {
                    this.f15555f = RequestCoordinator$RequestState.FAILED;
                    d dVar = this.b;
                    if (dVar != null) {
                        dVar.f(this);
                    }
                    return;
                }
                this.f15554e = RequestCoordinator$RequestState.FAILED;
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.f15555f;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                if (requestCoordinator$RequestState != requestCoordinator$RequestState2) {
                    this.f15555f = requestCoordinator$RequestState2;
                    this.f15553d.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.c
    public final boolean g(c cVar) {
        if (cVar instanceof b) {
            b bVar = (b) cVar;
            if (this.f15552c.g(bVar.f15552c) && this.f15553d.g(bVar.f15553d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.bumptech.glide.request.d] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // com.bumptech.glide.request.d
    public final d getRoot() {
        ?? root;
        synchronized (this.f15551a) {
            try {
                d dVar = this.b;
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
        synchronized (this.f15551a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.f15554e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                if (requestCoordinator$RequestState != requestCoordinator$RequestState2) {
                    this.f15554e = requestCoordinator$RequestState2;
                    this.f15552c.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public final void i(c cVar) {
        synchronized (this.f15551a) {
            try {
                if (cVar.equals(this.f15552c)) {
                    this.f15554e = RequestCoordinator$RequestState.SUCCESS;
                } else if (cVar.equals(this.f15553d)) {
                    this.f15555f = RequestCoordinator$RequestState.SUCCESS;
                }
                d dVar = this.b;
                if (dVar != null) {
                    dVar.i(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.c
    public final boolean isRunning() {
        boolean z;
        synchronized (this.f15551a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.f15554e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                z = requestCoordinator$RequestState == requestCoordinator$RequestState2 || this.f15555f == requestCoordinator$RequestState2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // com.bumptech.glide.request.d
    public final boolean j(c cVar) {
        boolean z;
        synchronized (this.f15551a) {
            d dVar = this.b;
            z = (dVar == null || dVar.j(this)) && cVar.equals(this.f15552c);
        }
        return z;
    }

    public final void k(c cVar, c cVar2) {
        this.f15552c = cVar;
        this.f15553d = cVar2;
    }

    @Override // com.bumptech.glide.request.c
    public final void pause() {
        synchronized (this.f15551a) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.f15554e;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                if (requestCoordinator$RequestState == requestCoordinator$RequestState2) {
                    this.f15554e = RequestCoordinator$RequestState.PAUSED;
                    this.f15552c.pause();
                }
                if (this.f15555f == requestCoordinator$RequestState2) {
                    this.f15555f = RequestCoordinator$RequestState.PAUSED;
                    this.f15553d.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
