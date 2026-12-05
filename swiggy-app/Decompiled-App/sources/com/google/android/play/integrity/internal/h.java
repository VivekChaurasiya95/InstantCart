package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: classes.dex */
public final class h implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f22887c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile i f22888a;
    public volatile Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public static h b(i iVar) {
        if (iVar instanceof h) {
            return (h) iVar;
        }
        h hVar = new h();
        hVar.b = f22887c;
        hVar.f22888a = iVar;
        return hVar;
    }

    @Override // com.google.android.play.integrity.internal.k
    public final Object a() {
        Object objA;
        Object obj = this.b;
        Object obj2 = f22887c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objA = this.b;
                if (objA == obj2) {
                    objA = this.f22888a.a();
                    Object obj3 = this.b;
                    if (obj3 != obj2 && obj3 != objA) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
                    }
                    this.b = objA;
                    this.f22888a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objA;
    }
}
