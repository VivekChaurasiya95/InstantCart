package androidx.camera.core.impl;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1437a;

    public d(Object obj) {
        this.f1437a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof d) && this.f1437a == ((d) obj).f1437a;
    }

    public final int hashCode() {
        return this.f1437a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return androidx.activity.a.o(new StringBuilder("Identifier{value="), this.f1437a, "}");
    }
}
