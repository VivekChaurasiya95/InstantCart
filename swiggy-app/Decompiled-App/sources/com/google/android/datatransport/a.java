package com.google.android.datatransport;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16607a;
    public final Priority b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f16608c;

    public a(Object obj, Priority priority, b bVar) {
        if (obj == null) {
            com.google.gson.internal.c.s("Null payload");
            throw null;
        }
        this.f16607a = obj;
        if (priority == null) {
            com.google.gson.internal.c.s("Null priority");
            throw null;
        }
        this.b = priority;
        this.f16608c = bVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof d) {
            a aVar = (a) ((d) obj);
            if (this.f16607a.equals(aVar.f16607a) && this.b.equals(aVar.b)) {
                b bVar = aVar.f16608c;
                b bVar2 = this.f16608c;
                if (bVar2 != null ? bVar2.equals(bVar) : bVar == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((1000003 * 1000003) ^ this.f16607a.hashCode()) * 1000003) ^ this.b.hashCode()) * 1000003;
        b bVar = this.f16608c;
        return ((bVar == null ? 0 : bVar.hashCode()) ^ iHashCode) * 1000003;
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.f16607a + ", priority=" + this.b + ", productData=" + this.f16608c + ", eventContext=null}";
    }
}
