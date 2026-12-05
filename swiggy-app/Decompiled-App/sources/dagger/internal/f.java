package dagger.internal;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f27365c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile e f27366a;
    public volatile Object b;

    public static e a(e eVar) {
        if ((eVar instanceof f) || (eVar instanceof b)) {
            return eVar;
        }
        eVar.getClass();
        f fVar = new f();
        fVar.b = f27365c;
        fVar.f27366a = eVar;
        return fVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        Object obj = this.b;
        if (obj != f27365c) {
            return obj;
        }
        e eVar = this.f27366a;
        if (eVar == null) {
            return this.b;
        }
        Object obj2 = eVar.get();
        this.b = obj2;
        this.f27366a = null;
        return obj2;
    }
}
