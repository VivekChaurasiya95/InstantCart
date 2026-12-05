package kotlinx.coroutines.sync;

import com.google.android.play.core.appupdate.internal.l;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.f0;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends e implements a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f88262h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public c(boolean z) {
        super(1, z ? 1 : 0);
        this.owner$volatile = z ? null : d.f88263a;
    }

    @Override // kotlinx.coroutines.sync.a
    public final Object a(kotlin.coroutines.d dVar) {
        if (g()) {
            return Unit.f87273a;
        }
        m mVarB = f0.b(kotlin.coroutines.intrinsics.a.c(dVar));
        try {
            b bVar = new b(this, mVarB);
            while (true) {
                int andDecrement = e.f88268g.getAndDecrement(this);
                if (andDecrement <= this.f88269a) {
                    if (andDecrement > 0) {
                        bVar.m(Unit.f87273a, this.b);
                        break;
                    }
                    if (c(bVar)) {
                        break;
                    }
                }
            }
            Object objS = mVarB.s();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objS != coroutineSingletons) {
                objS = Unit.f87273a;
            }
            return objS == coroutineSingletons ? objS : Unit.f87273a;
        } catch (Throwable th) {
            mVarB.C();
            throw th;
        }
    }

    @Override // kotlinx.coroutines.sync.a
    public final boolean d() {
        return Math.max(e.f88268g.get(this), 0) == 0;
    }

    @Override // kotlinx.coroutines.sync.a
    public final void e(Object obj) {
        while (d()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f88262h;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            l lVar = d.f88263a;
            if (obj2 != lVar) {
                if (obj2 != obj && obj != null) {
                    com.google.gson.internal.c.n("This mutex is locked by ", obj2, ", but ", obj, " is expected");
                    return;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, lVar)) {
                        f();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        defpackage.e.f("This mutex is not locked");
    }

    public final boolean g() {
        int i2;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = e.f88268g;
            int i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = this.f88269a;
            if (i3 > i4) {
                do {
                    i2 = atomicIntegerFieldUpdater.get(this);
                    if (i2 <= i4) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, i4));
            } else {
                if (i3 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i3, i3 - 1)) {
                    f88262h.set(this, null);
                    return true;
                }
            }
        }
    }

    public final String toString() {
        return "Mutex@" + f0.a(this) + "[isLocked=" + d() + ",owner=" + f88262h.get(this) + ']';
    }
}
