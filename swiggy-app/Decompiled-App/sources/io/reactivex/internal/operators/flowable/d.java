package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureStrategy;
import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends io.reactivex.d {
    public final in.swiggy.android.commonsui.extensions.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BackpressureStrategy f86589c;

    public d(in.swiggy.android.commonsui.extensions.b bVar, BackpressureStrategy backpressureStrategy) {
        this.b = bVar;
        this.f86589c = backpressureStrategy;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // io.reactivex.d
    public final void o(final io.reactivex.f fVar) {
        FlowableCreate$BaseEmitter flowableCreate$BaseEmitter;
        int i2 = c.f86586a[this.f86589c.ordinal()];
        if (i2 == 1) {
            flowableCreate$BaseEmitter = new FlowableCreate$BaseEmitter<T>(fVar) { // from class: io.reactivex.internal.operators.flowable.FlowableCreate$MissingEmitter
                private static final long serialVersionUID = 3776720187248809713L;

                @Override // io.reactivex.c
                public final void onNext(Object obj) {
                    long j2;
                    if (this.b.isDisposed()) {
                        return;
                    }
                    if (obj == null) {
                        onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                        return;
                    }
                    this.f86462a.onNext(obj);
                    do {
                        j2 = get();
                        if (j2 == 0) {
                            return;
                        }
                    } while (!compareAndSet(j2, j2 - 1));
                }
            };
        } else if (i2 == 2) {
            flowableCreate$BaseEmitter = new FlowableCreate$NoOverflowBaseAsyncEmitter<T>(fVar) { // from class: io.reactivex.internal.operators.flowable.FlowableCreate$ErrorAsyncEmitter
                private static final long serialVersionUID = 338953216916120960L;

                @Override // io.reactivex.internal.operators.flowable.FlowableCreate$NoOverflowBaseAsyncEmitter
                public final void h() {
                    onError(new MissingBackpressureException("create: could not emit value due to lack of requests"));
                }
            };
        } else if (i2 == 3) {
            flowableCreate$BaseEmitter = new FlowableCreate$NoOverflowBaseAsyncEmitter<T>(fVar) { // from class: io.reactivex.internal.operators.flowable.FlowableCreate$DropAsyncEmitter
                private static final long serialVersionUID = 8360058422307496563L;

                @Override // io.reactivex.internal.operators.flowable.FlowableCreate$NoOverflowBaseAsyncEmitter
                public final void h() {
                }
            };
        } else if (i2 != 4) {
            final int i3 = io.reactivex.d.f86431a;
            flowableCreate$BaseEmitter = new FlowableCreate$BaseEmitter<T>(fVar, i3) { // from class: io.reactivex.internal.operators.flowable.FlowableCreate$BufferAsyncEmitter
                private static final long serialVersionUID = 2427151001689639875L;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final io.reactivex.internal.queue.b f86463c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public Throwable f86464d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public volatile boolean f86465e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final AtomicInteger f86466f = new AtomicInteger();

                {
                    this.f86463c = new io.reactivex.internal.queue.b(i3);
                }

                @Override // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
                public final void e() {
                    h();
                }

                @Override // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
                public final void f() {
                    if (this.f86466f.getAndIncrement() == 0) {
                        this.f86463c.clear();
                    }
                }

                @Override // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
                public final boolean g(Throwable th) {
                    if (this.f86465e || this.b.isDisposed()) {
                        return false;
                    }
                    this.f86464d = th;
                    this.f86465e = true;
                    h();
                    return true;
                }

                public final void h() {
                    if (this.f86466f.getAndIncrement() != 0) {
                        return;
                    }
                    org.reactivestreams.b bVar = this.f86462a;
                    io.reactivex.internal.queue.b bVar2 = this.f86463c;
                    int iAddAndGet = 1;
                    do {
                        long j2 = get();
                        long j3 = 0;
                        while (j3 != j2) {
                            if (this.b.isDisposed()) {
                                bVar2.clear();
                                return;
                            }
                            boolean z = this.f86465e;
                            Object objPoll = bVar2.poll();
                            boolean z2 = objPoll == null;
                            if (z && z2) {
                                Throwable th = this.f86464d;
                                if (th != null) {
                                    d(th);
                                    return;
                                } else {
                                    c();
                                    return;
                                }
                            }
                            if (z2) {
                                break;
                            }
                            bVar.onNext(objPoll);
                            j3++;
                        }
                        if (j3 == j2) {
                            if (this.b.isDisposed()) {
                                bVar2.clear();
                                return;
                            }
                            boolean z3 = this.f86465e;
                            boolean zIsEmpty = bVar2.isEmpty();
                            if (z3 && zIsEmpty) {
                                Throwable th2 = this.f86464d;
                                if (th2 != null) {
                                    d(th2);
                                    return;
                                } else {
                                    c();
                                    return;
                                }
                            }
                        }
                        if (j3 != 0) {
                            com.facebook.appevents.f.N(this, j3);
                        }
                        iAddAndGet = this.f86466f.addAndGet(-iAddAndGet);
                    } while (iAddAndGet != 0);
                }

                @Override // io.reactivex.c
                public final void onNext(Object obj) {
                    if (this.f86465e || this.b.isDisposed()) {
                        return;
                    }
                    if (obj == null) {
                        onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    } else {
                        this.f86463c.offer(obj);
                        h();
                    }
                }
            };
        } else {
            flowableCreate$BaseEmitter = new FlowableCreate$BaseEmitter<T>(fVar) { // from class: io.reactivex.internal.operators.flowable.FlowableCreate$LatestAsyncEmitter
                private static final long serialVersionUID = 4023437720691792495L;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public Throwable f86468d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public volatile boolean f86469e;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final AtomicReference f86467c = new AtomicReference();

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final AtomicInteger f86470f = new AtomicInteger();

                @Override // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
                public final void e() {
                    h();
                }

                @Override // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
                public final void f() {
                    if (this.f86470f.getAndIncrement() == 0) {
                        this.f86467c.lazySet(null);
                    }
                }

                @Override // io.reactivex.internal.operators.flowable.FlowableCreate$BaseEmitter
                public final boolean g(Throwable th) {
                    if (this.f86469e || this.b.isDisposed()) {
                        return false;
                    }
                    this.f86468d = th;
                    this.f86469e = true;
                    h();
                    return true;
                }

                public final void h() {
                    if (this.f86470f.getAndIncrement() != 0) {
                        return;
                    }
                    org.reactivestreams.b bVar = this.f86462a;
                    AtomicReference atomicReference = this.f86467c;
                    int iAddAndGet = 1;
                    do {
                        long j2 = get();
                        long j3 = 0;
                        while (true) {
                            if (j3 == j2) {
                                break;
                            }
                            if (this.b.isDisposed()) {
                                atomicReference.lazySet(null);
                                return;
                            }
                            boolean z = this.f86469e;
                            Object andSet = atomicReference.getAndSet(null);
                            boolean z2 = andSet == null;
                            if (z && z2) {
                                Throwable th = this.f86468d;
                                if (th != null) {
                                    d(th);
                                    return;
                                } else {
                                    c();
                                    return;
                                }
                            }
                            if (z2) {
                                break;
                            }
                            bVar.onNext(andSet);
                            j3++;
                        }
                        if (j3 == j2) {
                            if (this.b.isDisposed()) {
                                atomicReference.lazySet(null);
                                return;
                            }
                            boolean z3 = this.f86469e;
                            boolean z4 = atomicReference.get() == null;
                            if (z3 && z4) {
                                Throwable th2 = this.f86468d;
                                if (th2 != null) {
                                    d(th2);
                                    return;
                                } else {
                                    c();
                                    return;
                                }
                            }
                        }
                        if (j3 != 0) {
                            com.facebook.appevents.f.N(this, j3);
                        }
                        iAddAndGet = this.f86470f.addAndGet(-iAddAndGet);
                    } while (iAddAndGet != 0);
                }

                @Override // io.reactivex.c
                public final void onNext(Object obj) {
                    if (this.f86469e || this.b.isDisposed()) {
                        return;
                    }
                    if (obj == null) {
                        onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                    } else {
                        this.f86467c.set(obj);
                        h();
                    }
                }
            };
        }
        fVar.onSubscribe(flowableCreate$BaseEmitter);
        try {
            this.b.a(flowableCreate$BaseEmitter);
        } catch (Throwable th) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.o0(th);
            flowableCreate$BaseEmitter.onError(th);
        }
    }
}
