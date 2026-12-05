package androidx.loader.app;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends MutableLiveData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.c f10884a;
    public LifecycleOwner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f10885c;

    public b(com.google.android.gms.auth.api.signin.internal.c cVar) {
        this.f10884a = cVar;
        if (cVar.f20509a == null) {
            cVar.f20509a = this;
        } else {
            defpackage.e.f("There is already a listener registered");
            throw null;
        }
    }

    public final void a() {
        LifecycleOwner lifecycleOwner = this.b;
        c cVar = this.f10885c;
        if (lifecycleOwner == null || cVar == null) {
            return;
        }
        super.removeObserver(cVar);
        observe(lifecycleOwner, cVar);
    }

    @Override // androidx.lifecycle.LiveData
    public final void onActive() {
        com.google.android.gms.auth.api.signin.internal.c cVar = this.f10884a;
        cVar.b = true;
        cVar.f20511d = false;
        cVar.f20510c = false;
        cVar.f20516i.drainPermits();
        cVar.c();
    }

    @Override // androidx.lifecycle.LiveData
    public final void onInactive() {
        this.f10884a.b = false;
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(Observer observer) {
        super.removeObserver(observer);
        this.b = null;
        this.f10885c = null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.f10884a.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
