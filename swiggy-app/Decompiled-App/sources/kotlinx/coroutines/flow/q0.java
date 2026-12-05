package kotlinx.coroutines.flow;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes3.dex */
public final class q0 extends kotlinx.coroutines.flow.internal.a implements c0, g, kotlinx.coroutines.flow.internal.p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88066f = AtomicReferenceFieldUpdater.newUpdater(q0.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f88067e;

    public q0(Object obj) {
        this._state$volatile = obj;
    }

    @Override // kotlinx.coroutines.flow.b0
    public final boolean a(Object obj) {
        k(obj);
        return true;
    }

    @Override // kotlinx.coroutines.flow.internal.p
    public final g c(CoroutineContext coroutineContext, int i2, BufferOverflow bufferOverflow) {
        return (((i2 < 0 || i2 >= 2) && i2 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? k.f(this, coroutineContext, i2, bufferOverflow) : this;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00ea A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:33:0x0082, B:35:0x008a, B:38:0x0091, B:39:0x0095, B:41:0x0098, B:51:0x00b9, B:54:0x00c9, B:55:0x00e3, B:61:0x00f7, B:64:0x0100, B:58:0x00ea, B:60:0x00f0, B:43:0x009e, B:47:0x00a5, B:21:0x0047, B:24:0x0050, B:32:0x0073, B:27:0x005e, B:29:0x0062), top: B:69:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[LOOP:0: B:55:0x00e3->B:74:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00c8 -> B:33:0x0082). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlinx.coroutines.flow.g
    public final java.lang.Object collect(kotlinx.coroutines.flow.h r13, kotlin.coroutines.d r14) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.q0.collect(kotlinx.coroutines.flow.h, kotlin.coroutines.d):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.b0
    public final void e() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // kotlinx.coroutines.flow.b0, kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        k(obj);
        return Unit.f87273a;
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.c f() {
        return new r0();
    }

    @Override // kotlinx.coroutines.flow.internal.a
    public final kotlinx.coroutines.flow.internal.c[] g() {
        return new r0[2];
    }

    @Override // kotlinx.coroutines.flow.p0
    public final Object getValue() {
        com.google.android.play.core.appupdate.internal.l lVar = kotlinx.coroutines.flow.internal.b.b;
        Object obj = f88066f.get(this);
        if (obj == lVar) {
            return null;
        }
        return obj;
    }

    public final boolean j(Object obj, Object obj2) {
        com.google.android.play.core.appupdate.internal.l lVar = kotlinx.coroutines.flow.internal.b.b;
        if (obj == null) {
            obj = lVar;
        }
        if (obj2 == null) {
            obj2 = lVar;
        }
        return l(obj, obj2);
    }

    public final void k(Object obj) {
        if (obj == null) {
            obj = kotlinx.coroutines.flow.internal.b.b;
        }
        l(null, obj);
    }

    public final boolean l(Object obj, Object obj2) {
        int i2;
        kotlinx.coroutines.flow.internal.c[] cVarArr;
        com.google.android.play.core.appupdate.internal.l lVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88066f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !Intrinsics.e(obj3, obj)) {
                return false;
            }
            if (Intrinsics.e(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i3 = this.f88067e;
            if ((i3 & 1) != 0) {
                this.f88067e = i3 + 2;
                return true;
            }
            int i4 = i3 + 1;
            this.f88067e = i4;
            kotlinx.coroutines.flow.internal.c[] cVarArr2 = this.f88019a;
            while (true) {
                r0[] r0VarArr = (r0[]) cVarArr2;
                if (r0VarArr != null) {
                    for (r0 r0Var : r0VarArr) {
                        if (r0Var != null) {
                            AtomicReference atomicReference = r0Var.f88070a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 == null || obj4 == (lVar = i.b)) {
                                    break;
                                }
                                com.google.android.play.core.appupdate.internal.l lVar2 = i.f87966a;
                                if (obj4 != lVar2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, lVar2)) {
                                            Unit unit = Unit.f87273a;
                                            kotlin.k kVar = Result.b;
                                            ((kotlinx.coroutines.m) obj4).resumeWith(unit);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj4, lVar)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj4);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i2 = this.f88067e;
                    if (i2 == i4) {
                        this.f88067e = i4 + 1;
                        return true;
                    }
                    cVarArr = this.f88019a;
                }
                cVarArr2 = cVarArr;
                i4 = i2;
            }
        }
    }
}
