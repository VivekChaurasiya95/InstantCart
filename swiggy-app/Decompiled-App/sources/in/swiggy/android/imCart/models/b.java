package in.swiggy.android.imCart.models;

import in.swiggy.android.instamart_base.store.m;
import in.swiggy.koordinates.compass.core.dataModels.j;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f52395a;
    public j b;

    public b(m mVar, j jVar) {
        mVar.getClass();
        jVar.getClass();
        this.f52395a = mVar;
        this.b = jVar;
    }

    public final j a() {
        return this.b;
    }

    public final m b() {
        return this.f52395a;
    }

    public final void c(j jVar) {
        jVar.getClass();
        this.b = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f52395a, bVar.f52395a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f52395a.f54253c.hashCode() * 31);
    }

    public final String toString() {
        return "StoreInfo(storeConfigWrapper=" + this.f52395a + ", location=" + this.b + ")";
    }
}
