package dagger.internal;

/* JADX INFO: loaded from: classes.dex */
public final class b implements e, dagger.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f27362c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile e f27363a;
    public volatile Object b = f27362c;

    public b(e eVar) {
        this.f27363a = eVar;
    }

    public static dagger.a a(e eVar) {
        if (eVar instanceof dagger.a) {
            return (dagger.a) eVar;
        }
        eVar.getClass();
        return new b(eVar);
    }

    public static e b(e eVar) {
        eVar.getClass();
        return eVar instanceof b ? eVar : new b(eVar);
    }

    @Override // javax.inject.a
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = f27362c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.b;
            if (obj == obj3) {
                obj = this.f27363a.get();
                Object obj4 = this.b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.b = obj;
                this.f27363a = null;
            }
        }
        return obj;
    }
}
