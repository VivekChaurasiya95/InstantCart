package com.google.android.play.core.appupdate.internal;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f22633c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile c f22634a;
    public volatile Object b;

    public static c a(c cVar) {
        if (cVar instanceof b) {
            return cVar;
        }
        b bVar = new b();
        bVar.b = f22633c;
        bVar.f22634a = cVar;
        return bVar;
    }

    @Override // com.google.android.play.core.appupdate.internal.c
    public final Object zza() {
        Object objZza;
        Object obj = this.b;
        Object obj2 = f22633c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.b;
                if (objZza == obj2) {
                    objZza = this.f22634a.zza();
                    Object obj3 = this.b;
                    if (obj3 != obj2 && obj3 != objZza) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZza + ". This is likely due to a circular dependency.");
                    }
                    this.b = objZza;
                    this.f22634a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objZza;
    }
}
