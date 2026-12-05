package io.ktor.utils.io;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements m, o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f86385f = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "suspensionSlot");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f86386g = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_closedCause");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f86387h = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "closeHandler");
    private volatile int flushBufferSize;
    public final kotlinx.io.b b = new kotlinx.io.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f86388c = new Object();

    @NotNull
    volatile /* synthetic */ Object suspensionSlot = c.b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.io.b f86389d = new kotlinx.io.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlinx.io.b f86390e = new kotlinx.io.b();

    @NotNull
    volatile /* synthetic */ Object _closedCause = null;

    @NotNull
    private volatile /* synthetic */ Object closeHandler = null;

    /* JADX WARN: Code duplicated, block: B:37:0x008c  */
    /* JADX WARN: Code duplicated, block: B:38:0x009d  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // io.ktor.utils.io.o
    public final Object a(ContinuationImpl continuationImpl) throws Throwable {
        ByteChannel$flush$1 byteChannel$flush$1;
        h hVar;
        int i2;
        g gVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        c cVar = c.b;
        if (continuationImpl instanceof ByteChannel$flush$1) {
            byteChannel$flush$1 = (ByteChannel$flush$1) continuationImpl;
            int i3 = byteChannel$flush$1.f86312e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                byteChannel$flush$1.f86312e = i3 - Integer.MIN_VALUE;
            } else {
                byteChannel$flush$1 = new ByteChannel$flush$1(this, continuationImpl);
            }
        } else {
            byteChannel$flush$1 = new ByteChannel$flush$1(this, continuationImpl);
        }
        Object obj = byteChannel$flush$1.f86310c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = byteChannel$flush$1.f86312e;
        if (i4 == 0) {
            kotlin.l.b(obj);
            Throwable thC = c();
            if (thC != null) {
                throw thC;
            }
            k();
            if (this.flushBufferSize < 1048576) {
                return Unit.f87273a;
            }
            hVar = this;
            i2 = 0;
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = byteChannel$flush$1.b;
            hVar = byteChannel$flush$1.f86309a;
            kotlin.l.b(obj);
        }
        while (this.flushBufferSize >= 1048576 && this._closedCause == null) {
            byteChannel$flush$1.f86309a = hVar;
            byteChannel$flush$1.b = i2;
            byteChannel$flush$1.f86312e = 1;
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(byteChannel$flush$1));
            mVar.t();
            f fVar = new f(mVar);
            g gVar2 = (g) hVar.suspensionSlot;
            boolean z = gVar2 instanceof a;
            if (z) {
                if (gVar2 instanceof f) {
                    e eVar = (e) gVar2;
                    eVar.a(new ConcurrentIOException("write", eVar.b()));
                } else if (gVar2 instanceof e) {
                    ((e) gVar2).resume();
                } else if (z) {
                    fVar.a(((a) gVar2).b);
                } else if (!Intrinsics.e(gVar2, cVar)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                if (this.flushBufferSize >= 1048576) {
                    gVar = (g) hVar.suspensionSlot;
                    if (gVar instanceof f) {
                        atomicReferenceFieldUpdater = f86385f;
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(hVar, gVar, cVar)) {
                                ((e) gVar).resume();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(hVar) == gVar);
                    }
                } else {
                    gVar = (g) hVar.suspensionSlot;
                    if (gVar instanceof f) {
                        atomicReferenceFieldUpdater = f86385f;
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(hVar, gVar, cVar)) {
                                ((e) gVar).resume();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(hVar) == gVar);
                    }
                }
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f86385f;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(hVar, gVar2, fVar)) {
                        if (gVar2 instanceof f) {
                            e eVar2 = (e) gVar2;
                            eVar2.a(new ConcurrentIOException("write", eVar2.b()));
                        } else if (gVar2 instanceof e) {
                            ((e) gVar2).resume();
                        } else if (z) {
                            fVar.a(((a) gVar2).b);
                        } else if (!Intrinsics.e(gVar2, cVar)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        if (this.flushBufferSize >= 1048576 || this._closedCause != null) {
                            gVar = (g) hVar.suspensionSlot;
                            if (gVar instanceof f) {
                                atomicReferenceFieldUpdater = f86385f;
                                do {
                                    if (atomicReferenceFieldUpdater.compareAndSet(hVar, gVar, cVar)) {
                                        ((e) gVar).resume();
                                        break;
                                    }
                                } while (atomicReferenceFieldUpdater.get(hVar) == gVar);
                            }
                        }
                    } else if (atomicReferenceFieldUpdater2.get(hVar) != gVar2) {
                        fVar.resume();
                    }
                }
            }
            Object objS = mVar.s();
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objS == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.utils.io.m, io.ktor.utils.io.o
    public final void b(Throwable th) {
        Throwable thA;
        if (this._closedCause != null) {
            return;
        }
        s sVar = new s(th);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f86386g;
        do {
            thA = null;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, sVar)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        Throwable th2 = sVar.f86420a;
        if (th2 != 0) {
            if (th2 instanceof kotlinx.coroutines.w) {
                thA = ((kotlinx.coroutines.w) th2).a();
            } else {
                thA = th2 instanceof CancellationException ? kotlinx.coroutines.f.a(((CancellationException) th2).getMessage(), sVar.f86420a) : new ClosedByteChannelException(th2);
            }
        }
        j(thA);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.utils.io.m, io.ktor.utils.io.o
    public final Throwable c() {
        Throwable th;
        s sVar = (s) this._closedCause;
        if (sVar == null || (th = sVar.f86420a) == 0) {
            return null;
        }
        if (th instanceof kotlinx.coroutines.w) {
            return ((kotlinx.coroutines.w) th).a();
        }
        return th instanceof CancellationException ? kotlinx.coroutines.f.a(((CancellationException) th).getMessage(), sVar.f86420a) : new ClosedByteChannelException(th);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.utils.io.o
    public final Object d(kotlin.coroutines.d dVar) {
        ByteChannel$flushAndClose$1 byteChannel$flushAndClose$1;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (dVar instanceof ByteChannel$flushAndClose$1) {
            byteChannel$flushAndClose$1 = (ByteChannel$flushAndClose$1) dVar;
            int i2 = byteChannel$flushAndClose$1.f86314c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                byteChannel$flushAndClose$1.f86314c = i2 - Integer.MIN_VALUE;
            } else {
                byteChannel$flushAndClose$1 = new ByteChannel$flushAndClose$1(this, dVar);
            }
        } else {
            byteChannel$flushAndClose$1 = new ByteChannel$flushAndClose$1(this, dVar);
        }
        Object obj = byteChannel$flushAndClose$1.f86313a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = byteChannel$flushAndClose$1.f86314c;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                kotlin.k kVar = Result.b;
                byteChannel$flushAndClose$1.f86314c = 1;
                if (a(byteChannel$flushAndClose$1) == obj2) {
                    return obj2;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            kotlin.k kVar2 = Result.b;
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            new Result.Failure(th);
        }
        do {
            atomicReferenceFieldUpdater = f86386g;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, j.f86399a)) {
                j(null);
                return Unit.f87273a;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return Unit.f87273a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.utils.io.o
    public final kotlinx.io.b e() throws Throwable {
        Throwable thA;
        if (this._closedCause == null) {
            return this.f86390e;
        }
        s sVar = (s) this._closedCause;
        if (sVar != null) {
            Throwable th = sVar.f86420a;
            if (th == 0) {
                thA = null;
            } else if (th instanceof kotlinx.coroutines.w) {
                thA = ((kotlinx.coroutines.w) th).a();
            } else {
                thA = th instanceof CancellationException ? kotlinx.coroutines.f.a(((CancellationException) th).getMessage(), sVar.f86420a) : new ClosedWriteChannelException(th);
            }
            if (thA != null) {
                throw thA;
            }
        }
        throw new ClosedWriteChannelException(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.ktor.utils.io.m
    public final kotlinx.io.b f() throws Throwable {
        Throwable thA;
        s sVar = (s) this._closedCause;
        if (sVar != null) {
            Throwable th = sVar.f86420a;
            if (th == 0) {
                thA = null;
            } else if (th instanceof kotlinx.coroutines.w) {
                thA = ((kotlinx.coroutines.w) th).a();
            } else {
                thA = th instanceof CancellationException ? kotlinx.coroutines.f.a(((CancellationException) th).getMessage(), sVar.f86420a) : new ClosedReadChannelException(th);
            }
            if (thA != null) {
                throw thA;
            }
        }
        if (this.f86389d.g()) {
            l();
        }
        return this.f86389d;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bf A[EDGE_INSN: B:41:0x00bf->B:57:0x00fa BREAK  A[LOOP:1: B:52:0x00e8->B:78:?]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00de  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX WARN: Code duplicated, block: B:73:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:? A[LOOP:0: B:28:0x008d->B:75:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0100 -> B:60:0x0103). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:28:0x008d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // io.ktor.utils.io.m
    public final java.lang.Object g(int r18, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.h.g(int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // io.ktor.utils.io.m
    public final boolean h() {
        if (c() == null) {
            return this._closedCause != null && this.flushBufferSize == 0 && this.f86389d.g();
        }
        return true;
    }

    @Override // io.ktor.utils.io.o
    public final boolean i() {
        return false;
    }

    public final void j(Throwable th) {
        a aVar;
        if (th != null) {
            aVar = new a(th);
        } else {
            g.f86384a.getClass();
            aVar = b.b;
        }
        g gVar = (g) f86385f.getAndSet(this, aVar);
        if (gVar instanceof e) {
            ((e) gVar).a(th);
        }
        Function1 function1 = (Function1) f86387h.getAndSet(this, null);
        if (function1 != null) {
            function1.invoke(th);
        }
    }

    public final void k() {
        if (this.f86390e.g()) {
            return;
        }
        synchronized (this.f86388c) {
            kotlinx.io.b bVar = this.f86390e;
            int i2 = (int) bVar.f88432c;
            this.b.r(bVar);
            this.flushBufferSize += i2;
        }
        g gVar = (g) this.suspensionSlot;
        if (gVar instanceof d) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f86385f;
            c cVar = c.b;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, gVar, cVar)) {
                if (atomicReferenceFieldUpdater.get(this) != gVar) {
                    return;
                }
            }
            ((e) gVar).resume();
        }
    }

    public final void l() {
        synchronized (this.f86388c) {
            this.b.s(this.f86389d);
            this.flushBufferSize = 0;
        }
        g gVar = (g) this.suspensionSlot;
        if (gVar instanceof f) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f86385f;
            c cVar = c.b;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, gVar, cVar)) {
                if (atomicReferenceFieldUpdater.get(this) != gVar) {
                    return;
                }
            }
            ((e) gVar).resume();
        }
    }

    public final String toString() {
        return "ByteChannel[" + hashCode() + ']';
    }
}
