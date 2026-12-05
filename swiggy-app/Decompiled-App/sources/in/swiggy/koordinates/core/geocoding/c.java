package in.swiggy.koordinates.core.geocoding;

import in.swiggy.koordinates.core.e;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f85066a;
    public final e b;

    public c(e eVar, e eVar2) {
        this.f85066a = eVar;
        this.b = eVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f85066a.equals(cVar.f85066a) && this.b.equals(cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f85066a.hashCode() * 31);
    }

    public final String toString() {
        return "ViewPort(northeast=" + this.f85066a + ", southwest=" + this.b + ')';
    }
}
