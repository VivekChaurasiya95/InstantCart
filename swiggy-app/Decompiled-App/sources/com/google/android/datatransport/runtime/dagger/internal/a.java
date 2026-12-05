package com.google.android.datatransport.runtime.dagger.internal;

/* JADX INFO: loaded from: classes.dex */
public final class a implements javax.inject.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f16723c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile b f16724a;
    public volatile Object b;

    public static javax.inject.a a(b bVar) {
        if (bVar instanceof a) {
            return bVar;
        }
        a aVar = new a();
        aVar.b = f16723c;
        aVar.f16724a = bVar;
        return aVar;
    }

    @Override // javax.inject.a
    public final Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = f16723c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.f16724a.get();
                    Object obj4 = this.b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.b = obj;
                    this.f16724a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
