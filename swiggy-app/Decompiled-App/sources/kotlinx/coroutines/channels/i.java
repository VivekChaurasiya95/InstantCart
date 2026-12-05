package kotlinx.coroutines.channels;

import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.e2;
import kotlinx.coroutines.internal.r;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f87763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f87764f;

    public i(long j2, i iVar, b bVar, int i2) {
        super(j2, iVar, i2);
        this.f87763e = bVar;
        this.f87764f = new AtomicReferenceArray(c.b * 2);
    }

    @Override // kotlinx.coroutines.internal.r
    public final int g() {
        return c.b;
    }

    @Override // kotlinx.coroutines.internal.r
    public final void h(int i2, CoroutineContext coroutineContext) {
        b bVar;
        int i3 = c.b;
        boolean z = i2 >= i3;
        if (z) {
            i2 -= i3;
        }
        Object obj = this.f87764f.get(i2 * 2);
        while (true) {
            Object objL = l(i2);
            boolean z2 = objL instanceof e2;
            bVar = this.f87763e;
            if (z2 || (objL instanceof q)) {
                if (k(i2, objL, z ? c.f87756j : c.f87757k)) {
                    n(i2, null);
                    m(i2, !z);
                    if (z) {
                        bVar.getClass();
                        Function1 function1 = bVar.b;
                        if (function1 != null) {
                            coil3.svg.internal.a.n(function1, obj, coroutineContext);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else {
                if (objL == c.f87756j || objL == c.f87757k) {
                    break;
                }
                if (objL != c.f87753g && objL != c.f87752f) {
                    if (objL == c.f87755i || objL == c.f87750d || objL == c.f87758l) {
                        return;
                    }
                    com.google.gson.internal.c.j(objL, "unexpected state: ");
                    return;
                }
            }
        }
        n(i2, null);
        if (z) {
            bVar.getClass();
            Function1 function2 = bVar.b;
            if (function2 != null) {
                coil3.svg.internal.a.n(function2, obj, coroutineContext);
            }
        }
    }

    public final boolean k(int i2, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray;
        int i3 = (i2 * 2) + 1;
        do {
            atomicReferenceArray = this.f87764f;
            if (atomicReferenceArray.compareAndSet(i3, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceArray.get(i3) == obj);
        return false;
    }

    public final Object l(int i2) {
        return this.f87764f.get((i2 * 2) + 1);
    }

    public final void m(int i2, boolean z) {
        if (z) {
            b bVar = this.f87763e;
            bVar.getClass();
            bVar.K((this.f88133c * ((long) c.b)) + ((long) i2));
        }
        i();
    }

    public final void n(int i2, Object obj) {
        this.f87764f.set(i2 * 2, obj);
    }

    public final void o(int i2, Object obj) {
        this.f87764f.set((i2 * 2) + 1, obj);
    }
}
