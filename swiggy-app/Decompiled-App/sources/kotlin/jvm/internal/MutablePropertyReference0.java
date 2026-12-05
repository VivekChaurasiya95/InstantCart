package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MutablePropertyReference0 extends MutablePropertyReference implements kotlin.reflect.h {
    @Override // kotlin.jvm.internal.CallableReference
    public final kotlin.reflect.b computeReflected() {
        q.f87457a.getClass();
        return this;
    }

    @Override // kotlin.reflect.h
    public final void getGetter() {
        ((MutablePropertyReference0) getReflected()).getGetter();
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((MutablePropertyReference0Impl) this).getGetter();
        throw null;
    }
}
