package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.saveable.c f4034a;
    public final h0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.collection.p0 f4035c;

    public n0(androidx.compose.runtime.saveable.c cVar, h0 h0Var) {
        this.f4034a = cVar;
        this.b = h0Var;
        long[] jArr = androidx.collection.w0.f2204a;
        this.f4035c = new androidx.collection.p0();
    }

    public final Function2 a(int i2, Object obj, Object obj2) {
        androidx.collection.p0 p0Var = this.f4035c;
        m0 m0Var = (m0) p0Var.g(obj);
        int i3 = 4;
        if (m0Var != null && m0Var.f4027c == i2 && Intrinsics.e(m0Var.b, obj2)) {
            androidx.compose.runtime.internal.f fVar = m0Var.f4028d;
            if (fVar != null) {
                return fVar;
            }
            androidx.compose.runtime.internal.f fVar2 = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.f(i3, m0Var.f4029e, m0Var), true, 818252804);
            m0Var.f4028d = fVar2;
            return fVar2;
        }
        m0 m0Var2 = new m0(this, i2, obj, obj2);
        p0Var.m(obj, m0Var2);
        androidx.compose.runtime.internal.f fVar3 = m0Var2.f4028d;
        if (fVar3 != null) {
            return fVar3;
        }
        androidx.compose.runtime.internal.f fVar4 = new androidx.compose.runtime.internal.f(new androidx.compose.foundation.contextmenu.f(i3, this, m0Var2), true, 818252804);
        m0Var2.f4028d = fVar4;
        return fVar4;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        m0 m0Var = (m0) this.f4035c.g(obj);
        if (m0Var != null) {
            return m0Var.b;
        }
        o0 o0Var = (o0) this.b.invoke();
        int iC = o0Var.c(obj);
        if (iC != -1) {
            return o0Var.a(iC);
        }
        return null;
    }
}
