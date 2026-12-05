package kotlin.jvm.internal;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PropertyReference2 extends PropertyReference implements Function2 {
    @Override // kotlin.jvm.internal.CallableReference
    public final kotlin.reflect.b computeReflected() {
        q.f87457a.getClass();
        return this;
    }

    public abstract Object e();

    public final void f() {
        ((PropertyReference2) getReflected()).f();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        e();
        throw null;
    }
}
