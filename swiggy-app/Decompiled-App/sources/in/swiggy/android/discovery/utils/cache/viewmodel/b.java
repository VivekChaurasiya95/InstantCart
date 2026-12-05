package in.swiggy.android.discovery.utils.cache.viewmodel;

import in.swiggy.android.tejas.h;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f43184a;

    public b(h hVar) {
        this.f43184a = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f43184a.equals(((b) obj).f43184a);
    }

    public final int hashCode() {
        return this.f43184a.hashCode();
    }

    public final String toString() {
        return "ValidResponse(data=" + this.f43184a + ")";
    }
}
