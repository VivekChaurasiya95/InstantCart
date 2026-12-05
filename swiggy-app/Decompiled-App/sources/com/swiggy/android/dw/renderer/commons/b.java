package com.swiggy.android.dw.renderer.commons;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f25465a;
    public final c b;

    public b(c cVar, c cVar2) {
        this.f25465a = cVar;
        this.b = cVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f25465a.equals(bVar.f25465a) && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f25465a.hashCode() * 31);
    }

    public final String toString() {
        return "LineEndpoints(start=" + this.f25465a + ", end=" + this.b + ")";
    }
}
