package androidx.compose.ui.input.pointer;

import androidx.compose.ui.node.t1;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends androidx.compose.ui.p implements v, androidx.compose.ui.unit.d, t1 {
    public Object o;
    public Object p;
    public PointerInputEventHandler q;
    public u1 r;
    public j s = f0.f7520a;
    public final androidx.compose.runtime.collection.c t;
    public final androidx.compose.runtime.collection.c u;
    public final androidx.compose.runtime.collection.c v;
    public j w;
    public long x;

    public i0(Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler) {
        this.o = obj;
        this.p = obj2;
        this.q = pointerInputEventHandler;
        androidx.compose.runtime.collection.c cVar = new androidx.compose.runtime.collection.c(new g0[16]);
        this.t = cVar;
        this.u = cVar;
        this.v = new androidx.compose.runtime.collection.c(new g0[16]);
        this.x = 0L;
    }

    @Override // androidx.compose.ui.node.t1
    public final void K0() {
        c1();
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        c1();
    }

    public final Object a1(Function2 function2, kotlin.coroutines.d dVar) {
        kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        final g0 g0Var = new g0(this, mVar);
        synchronized (this.u) {
            this.t.b(g0Var);
            kotlin.coroutines.j jVar = new kotlin.coroutines.j(kotlin.coroutines.intrinsics.a.c(kotlin.coroutines.intrinsics.a.b(function2, g0Var, g0Var)), CoroutineSingletons.COROUTINE_SUSPENDED);
            kotlin.k kVar = Result.b;
            jVar.resumeWith(Unit.f87273a);
        }
        mVar.v(new Function1<Throwable, Unit>() { // from class: androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl$awaitPointerEventScope$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Throwable th = (Throwable) obj;
                g0 g0Var2 = g0Var;
                kotlinx.coroutines.m mVar2 = g0Var2.f7531c;
                if (mVar2 != null) {
                    mVar2.b(th);
                }
                g0Var2.f7531c = null;
                return Unit.f87273a;
            }
        });
        return mVar.s();
    }

    public final void b1(j jVar, PointerEventPass pointerEventPass) {
        kotlinx.coroutines.m mVar;
        kotlinx.coroutines.m mVar2;
        synchronized (this.u) {
            androidx.compose.runtime.collection.c cVar = this.v;
            cVar.c(cVar.f6311c, this.t);
        }
        try {
            int i2 = h0.f7543a[pointerEventPass.ordinal()];
            if (i2 == 1 || i2 == 2) {
                androidx.compose.runtime.collection.c cVar2 = this.v;
                Object[] objArr = cVar2.f6310a;
                int i3 = cVar2.f6311c;
                for (int i4 = 0; i4 < i3; i4++) {
                    g0 g0Var = (g0) objArr[i4];
                    if (pointerEventPass == g0Var.f7532d && (mVar = g0Var.f7531c) != null) {
                        g0Var.f7531c = null;
                        kotlin.k kVar = Result.b;
                        mVar.resumeWith(jVar);
                    }
                }
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                androidx.compose.runtime.collection.c cVar3 = this.v;
                int i5 = cVar3.f6311c - 1;
                Object[] objArr2 = cVar3.f6310a;
                if (i5 < objArr2.length) {
                    while (i5 >= 0) {
                        g0 g0Var2 = (g0) objArr2[i5];
                        if (pointerEventPass == g0Var2.f7532d && (mVar2 = g0Var2.f7531c) != null) {
                            g0Var2.f7531c = null;
                            kotlin.k kVar2 = Result.b;
                            mVar2.resumeWith(jVar);
                        }
                        i5--;
                    }
                }
            }
            this.v.g();
        } catch (Throwable th) {
            this.v.g();
            throw th;
        }
    }

    public final void c1() {
        u1 u1Var = this.r;
        if (u1Var != null) {
            u1Var.y(new PointerInputResetException());
            this.r = null;
        }
    }

    @Override // androidx.compose.ui.node.i, androidx.compose.ui.node.t1
    public final void g() {
        c1();
    }

    @Override // androidx.compose.ui.node.t1
    public final void k0() {
        j jVar = this.w;
        if (jVar == null) {
            return;
        }
        List list = jVar.f7545a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((q) list.get(i2)).f()) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    q qVar = (q) list.get(i3);
                    arrayList.add(new q(qVar.d(), qVar.k(), qVar.e(), qVar.g(), qVar.k(), qVar.e(), qVar.f(), qVar.f(), qVar.j()));
                }
                j jVar2 = new j(arrayList, null);
                this.s = jVar2;
                b1(jVar2, PointerEventPass.Initial);
                b1(jVar2, PointerEventPass.Main);
                b1(jVar2, PointerEventPass.Final);
                this.w = null;
                return;
            }
        }
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return androidx.compose.ui.node.k.j(this).z.l0();
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return androidx.compose.ui.node.k.j(this).z.s0();
    }

    @Override // androidx.compose.ui.node.t1
    public final void x(j jVar, PointerEventPass pointerEventPass, long j2) {
        this.x = j2;
        if (pointerEventPass == PointerEventPass.Initial) {
            this.s = jVar;
        }
        if (this.r == null) {
            this.r = kotlinx.coroutines.n.w(O0(), null, CoroutineStart.UNDISPATCHED, new SuspendingPointerInputModifierNodeImpl$onPointerEvent$1(this, null), 1);
        }
        b1(jVar, pointerEventPass);
        List list = jVar.f7545a;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (!y.d((q) list.get(i2))) {
                this.w = jVar;
            }
        }
        jVar = null;
        this.w = jVar;
    }
}
