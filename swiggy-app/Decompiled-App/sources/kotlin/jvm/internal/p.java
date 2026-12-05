package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f87456a;

    public p(Class cls, String str) {
        cls.getClass();
        this.f87456a = cls;
    }

    @Override // kotlin.jvm.internal.d
    public final Class d() {
        return this.f87456a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            return Intrinsics.e(this.f87456a, ((p) obj).f87456a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f87456a.hashCode();
    }

    public final String toString() {
        return this.f87456a.toString() + " (Kotlin reflection is not available)";
    }
}
