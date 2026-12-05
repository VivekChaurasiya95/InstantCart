package com.google.android.datatransport.runtime.scheduling.persistence;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16812a;
    public final com.google.android.datatransport.runtime.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.datatransport.runtime.i f16813c;

    public b(long j2, com.google.android.datatransport.runtime.j jVar, com.google.android.datatransport.runtime.i iVar) {
        this.f16812a = j2;
        this.b = jVar;
        this.f16813c = iVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f16812a == bVar.f16812a && this.b.equals(bVar.b) && this.f16813c.equals(bVar.f16813c);
    }

    public final int hashCode() {
        long j2 = this.f16812a;
        return this.f16813c.hashCode() ^ ((((((int) ((j2 >>> 32) ^ j2)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "PersistedEvent{id=" + this.f16812a + ", transportContext=" + this.b + ", event=" + this.f16813c + "}";
    }
}
