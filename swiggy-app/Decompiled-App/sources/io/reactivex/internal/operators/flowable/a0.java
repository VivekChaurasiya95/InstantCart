package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final io.reactivex.s f86580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f86581d;

    public a0(io.reactivex.d dVar, io.reactivex.s sVar, int i2) {
        super(dVar);
        this.f86580c = sVar;
        this.f86581d = i2;
    }

    @Override // io.reactivex.d
    public final void o(final io.reactivex.f fVar) {
        final io.reactivex.r rVarA = this.f86580c.a();
        boolean z = fVar instanceof io.reactivex.internal.fuseable.a;
        final int i2 = this.f86581d;
        io.reactivex.d dVar = this.b;
        if (!z) {
            dVar.n(new FlowableObserveOn$BaseObserveOnSubscriber<T>(fVar, rVarA, i2) { // from class: io.reactivex.internal.operators.flowable.FlowableObserveOn$ObserveOnSubscriber
                private static final long serialVersionUID = -4547113800637756442L;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final org.reactivestreams.b f86518m;

                {
                    super(rVarA, i2);
                    this.f86518m = fVar;
                }

                @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
                public final void c() {
                    org.reactivestreams.b bVar = this.f86518m;
                    io.reactivex.internal.fuseable.g gVar = this.f86510f;
                    long j2 = this.f86515k;
                    int iAddAndGet = 1;
                    while (true) {
                        long jAddAndGet = this.f86508d.get();
                        while (j2 != jAddAndGet) {
                            boolean z2 = this.f86512h;
                            try {
                                Object objPoll = gVar.poll();
                                boolean z3 = objPoll == null;
                                if (a(z2, z3, bVar)) {
                                    return;
                                }
                                if (z3) {
                                    break;
                                }
                                bVar.onNext(objPoll);
                                j2++;
                                if (j2 == this.f86507c) {
                                    if (jAddAndGet != Long.MAX_VALUE) {
                                        jAddAndGet = this.f86508d.addAndGet(-j2);
                                    }
                                    this.f86509e.request(j2);
                                    j2 = 0;
                                }
                            } catch (Throwable th) {
                                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                                this.f86511g = true;
                                this.f86509e.cancel();
                                gVar.clear();
                                bVar.onError(th);
                                this.f86506a.dispose();
                                return;
                            }
                        }
                        if (j2 == jAddAndGet && a(this.f86512h, gVar.isEmpty(), bVar)) {
                            return;
                        }
                        int i3 = get();
                        if (iAddAndGet == i3) {
                            this.f86515k = j2;
                            iAddAndGet = addAndGet(-iAddAndGet);
                            if (iAddAndGet == 0) {
                                return;
                            }
                        } else {
                            iAddAndGet = i3;
                        }
                    }
                }

                @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
                public final void d() {
                    int iAddAndGet = 1;
                    while (!this.f86511g) {
                        boolean z2 = this.f86512h;
                        this.f86518m.onNext(null);
                        if (z2) {
                            this.f86511g = true;
                            Throwable th = this.f86513i;
                            org.reactivestreams.b bVar = this.f86518m;
                            if (th != null) {
                                bVar.onError(th);
                            } else {
                                bVar.onComplete();
                            }
                            this.f86506a.dispose();
                            return;
                        }
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                }

                @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
                public final void e() {
                    org.reactivestreams.b bVar = this.f86518m;
                    io.reactivex.internal.fuseable.g gVar = this.f86510f;
                    long j2 = this.f86515k;
                    int iAddAndGet = 1;
                    while (true) {
                        long j3 = this.f86508d.get();
                        while (j2 != j3) {
                            try {
                                Object objPoll = gVar.poll();
                                if (this.f86511g) {
                                    return;
                                }
                                if (objPoll == null) {
                                    this.f86511g = true;
                                    bVar.onComplete();
                                    this.f86506a.dispose();
                                    return;
                                }
                                bVar.onNext(objPoll);
                                j2++;
                            } catch (Throwable th) {
                                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                                this.f86511g = true;
                                this.f86509e.cancel();
                                bVar.onError(th);
                                this.f86506a.dispose();
                                return;
                            }
                        }
                        if (this.f86511g) {
                            return;
                        }
                        if (gVar.isEmpty()) {
                            this.f86511g = true;
                            bVar.onComplete();
                            this.f86506a.dispose();
                            return;
                        } else {
                            int i3 = get();
                            if (iAddAndGet == i3) {
                                this.f86515k = j2;
                                iAddAndGet = addAndGet(-iAddAndGet);
                                if (iAddAndGet == 0) {
                                    return;
                                }
                            } else {
                                iAddAndGet = i3;
                            }
                        }
                    }
                }

                @Override // org.reactivestreams.b
                public final void onSubscribe(org.reactivestreams.c cVar) {
                    if (SubscriptionHelper.validate(this.f86509e, cVar)) {
                        this.f86509e = cVar;
                        if (cVar instanceof io.reactivex.internal.fuseable.d) {
                            io.reactivex.internal.fuseable.d dVar2 = (io.reactivex.internal.fuseable.d) cVar;
                            int iRequestFusion = dVar2.requestFusion(7);
                            if (iRequestFusion == 1) {
                                this.f86514j = 1;
                                this.f86510f = dVar2;
                                this.f86512h = true;
                                this.f86518m.onSubscribe(this);
                                return;
                            }
                            if (iRequestFusion == 2) {
                                this.f86514j = 2;
                                this.f86510f = dVar2;
                                this.f86518m.onSubscribe(this);
                                cVar.request(this.b);
                                return;
                            }
                        }
                        this.f86510f = new SpscArrayQueue(this.b);
                        this.f86518m.onSubscribe(this);
                        cVar.request(this.b);
                    }
                }

                @Override // io.reactivex.internal.fuseable.g
                public final Object poll() {
                    Object objPoll = this.f86510f.poll();
                    if (objPoll != null && this.f86514j != 1) {
                        long j2 = this.f86515k + 1;
                        if (j2 == this.f86507c) {
                            this.f86515k = 0L;
                            this.f86509e.request(j2);
                            return objPoll;
                        }
                        this.f86515k = j2;
                    }
                    return objPoll;
                }
            });
        } else {
            final io.reactivex.internal.fuseable.a aVar = (io.reactivex.internal.fuseable.a) fVar;
            dVar.n(new FlowableObserveOn$BaseObserveOnSubscriber<T>(aVar, rVarA, i2) { // from class: io.reactivex.internal.operators.flowable.FlowableObserveOn$ObserveOnConditionalSubscriber
                private static final long serialVersionUID = 644624475404284533L;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                public final io.reactivex.internal.fuseable.a f86517m;
                public long n;

                {
                    super(rVarA, i2);
                    this.f86517m = aVar;
                }

                @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
                public final void c() {
                    io.reactivex.internal.fuseable.a aVar2 = this.f86517m;
                    io.reactivex.internal.fuseable.g gVar = this.f86510f;
                    long j2 = this.f86515k;
                    long j3 = this.n;
                    int iAddAndGet = 1;
                    while (true) {
                        long j4 = this.f86508d.get();
                        while (j2 != j4) {
                            boolean z2 = this.f86512h;
                            try {
                                Object objPoll = gVar.poll();
                                boolean z3 = objPoll == null;
                                if (a(z2, z3, aVar2)) {
                                    return;
                                }
                                if (z3) {
                                    break;
                                }
                                if (aVar2.b(objPoll)) {
                                    j2++;
                                }
                                j3++;
                                if (j3 == this.f86507c) {
                                    this.f86509e.request(j3);
                                    j3 = 0;
                                }
                            } catch (Throwable th) {
                                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                                this.f86511g = true;
                                this.f86509e.cancel();
                                gVar.clear();
                                aVar2.onError(th);
                                this.f86506a.dispose();
                                return;
                            }
                        }
                        if (j2 == j4 && a(this.f86512h, gVar.isEmpty(), aVar2)) {
                            return;
                        }
                        int i3 = get();
                        if (iAddAndGet == i3) {
                            this.f86515k = j2;
                            this.n = j3;
                            iAddAndGet = addAndGet(-iAddAndGet);
                            if (iAddAndGet == 0) {
                                return;
                            }
                        } else {
                            iAddAndGet = i3;
                        }
                    }
                }

                @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
                public final void d() {
                    int iAddAndGet = 1;
                    while (!this.f86511g) {
                        boolean z2 = this.f86512h;
                        this.f86517m.onNext(null);
                        if (z2) {
                            this.f86511g = true;
                            Throwable th = this.f86513i;
                            io.reactivex.internal.fuseable.a aVar2 = this.f86517m;
                            if (th != null) {
                                aVar2.onError(th);
                            } else {
                                aVar2.onComplete();
                            }
                            this.f86506a.dispose();
                            return;
                        }
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                }

                @Override // io.reactivex.internal.operators.flowable.FlowableObserveOn$BaseObserveOnSubscriber
                public final void e() {
                    io.reactivex.internal.fuseable.a aVar2 = this.f86517m;
                    io.reactivex.internal.fuseable.g gVar = this.f86510f;
                    long j2 = this.f86515k;
                    int iAddAndGet = 1;
                    while (true) {
                        long j3 = this.f86508d.get();
                        while (j2 != j3) {
                            try {
                                Object objPoll = gVar.poll();
                                if (this.f86511g) {
                                    return;
                                }
                                if (objPoll == null) {
                                    this.f86511g = true;
                                    aVar2.onComplete();
                                    this.f86506a.dispose();
                                    return;
                                } else if (aVar2.b(objPoll)) {
                                    j2++;
                                }
                            } catch (Throwable th) {
                                in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
                                this.f86511g = true;
                                this.f86509e.cancel();
                                aVar2.onError(th);
                                this.f86506a.dispose();
                                return;
                            }
                        }
                        if (this.f86511g) {
                            return;
                        }
                        if (gVar.isEmpty()) {
                            this.f86511g = true;
                            aVar2.onComplete();
                            this.f86506a.dispose();
                            return;
                        } else {
                            int i3 = get();
                            if (iAddAndGet == i3) {
                                this.f86515k = j2;
                                iAddAndGet = addAndGet(-iAddAndGet);
                                if (iAddAndGet == 0) {
                                    return;
                                }
                            } else {
                                iAddAndGet = i3;
                            }
                        }
                    }
                }

                @Override // org.reactivestreams.b
                public final void onSubscribe(org.reactivestreams.c cVar) {
                    if (SubscriptionHelper.validate(this.f86509e, cVar)) {
                        this.f86509e = cVar;
                        if (cVar instanceof io.reactivex.internal.fuseable.d) {
                            io.reactivex.internal.fuseable.d dVar2 = (io.reactivex.internal.fuseable.d) cVar;
                            int iRequestFusion = dVar2.requestFusion(7);
                            if (iRequestFusion == 1) {
                                this.f86514j = 1;
                                this.f86510f = dVar2;
                                this.f86512h = true;
                                this.f86517m.onSubscribe(this);
                                return;
                            }
                            if (iRequestFusion == 2) {
                                this.f86514j = 2;
                                this.f86510f = dVar2;
                                this.f86517m.onSubscribe(this);
                                cVar.request(this.b);
                                return;
                            }
                        }
                        this.f86510f = new SpscArrayQueue(this.b);
                        this.f86517m.onSubscribe(this);
                        cVar.request(this.b);
                    }
                }

                @Override // io.reactivex.internal.fuseable.g
                public final Object poll() {
                    Object objPoll = this.f86510f.poll();
                    if (objPoll != null && this.f86514j != 1) {
                        long j2 = this.n + 1;
                        if (j2 == this.f86507c) {
                            this.n = 0L;
                            this.f86509e.request(j2);
                            return objPoll;
                        }
                        this.n = j2;
                    }
                    return objPoll;
                }
            });
        }
    }
}
