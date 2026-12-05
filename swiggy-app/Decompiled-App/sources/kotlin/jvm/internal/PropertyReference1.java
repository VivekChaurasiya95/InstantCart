package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PropertyReference1 extends PropertyReference implements kotlin.reflect.j {
    @Override // kotlin.jvm.internal.CallableReference
    public kotlin.reflect.b computeReflected() {
        q.f87457a.getClass();
        return this;
    }

    @Override // kotlin.reflect.j
    public Object getDelegate(Object obj) {
        return ((kotlin.reflect.j) getReflected()).getDelegate(obj);
    }

    @Override // kotlin.reflect.j
    /* JADX INFO: renamed from: getGetter, reason: collision with other method in class */
    public kotlin.reflect.i mo486getGetter() {
        ((kotlin.reflect.j) getReflected()).mo486getGetter();
        return null;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return get(obj);
    }

    public /* bridge */ /* synthetic */ kotlin.reflect.g getGetter() {
        mo486getGetter();
        return null;
    }
}
