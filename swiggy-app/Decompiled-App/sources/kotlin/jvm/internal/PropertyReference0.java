package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes8.dex */
public abstract class PropertyReference0 extends PropertyReference implements kotlin.reflect.h {
    @Override // kotlin.jvm.internal.CallableReference
    public final kotlin.reflect.b computeReflected() {
        q.f87457a.getClass();
        return this;
    }

    @Override // kotlin.reflect.h
    public final void getGetter() {
        ((kotlin.reflect.h) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return get();
    }
}
