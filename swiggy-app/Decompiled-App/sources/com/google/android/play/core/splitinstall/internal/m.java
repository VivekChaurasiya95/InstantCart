package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f22806c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile n f22807a;
    public volatile Object b = f22806c;

    public m(n nVar) {
        this.f22807a = nVar;
    }

    public static m a(n nVar) {
        return nVar instanceof m ? (m) nVar : new m(nVar);
    }

    public static n b(n nVar) {
        return nVar instanceof m ? nVar : new m(nVar);
    }

    @Override // com.google.android.play.core.splitinstall.internal.n
    /* JADX INFO: renamed from: zza */
    public final Object mo238zza() {
        Object objMo238zza;
        Object obj = this.b;
        Object obj2 = f22806c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objMo238zza = this.b;
                if (objMo238zza == obj2) {
                    objMo238zza = this.f22807a.mo238zza();
                    Object obj3 = this.b;
                    if (obj3 != obj2 && obj3 != objMo238zza) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objMo238zza + ". This is likely due to a circular dependency.");
                    }
                    this.b = objMo238zza;
                    this.f22807a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objMo238zza;
    }
}
