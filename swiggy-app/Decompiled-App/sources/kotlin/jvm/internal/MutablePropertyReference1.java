package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MutablePropertyReference1 extends MutablePropertyReference implements kotlin.reflect.j {
    @Override // kotlin.jvm.internal.CallableReference
    public final kotlin.reflect.b computeReflected() {
        q.f87457a.getClass();
        return this;
    }

    public final void e() {
        ((MutablePropertyReference1) getReflected()).e();
    }

    @Override // kotlin.reflect.j
    public final Object getDelegate(Object obj) {
        return ((MutablePropertyReference1) getReflected()).getDelegate(obj);
    }

    @Override // kotlin.reflect.j
    /* JADX INFO: renamed from: getGetter */
    public final kotlin.reflect.i mo486getGetter() {
        ((MutablePropertyReference1) getReflected()).mo486getGetter();
        return null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return get(obj);
    }
}
