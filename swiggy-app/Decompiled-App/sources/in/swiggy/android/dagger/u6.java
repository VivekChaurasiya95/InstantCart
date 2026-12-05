package in.swiggy.android.dagger;

/* JADX INFO: loaded from: classes.dex */
public final class u6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f40391a;

    public u6(dagger.a aVar) {
        this.f40391a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u6) && this.f40391a.equals(((u6) obj).f40391a);
    }

    public final int hashCode() {
        return this.f40391a.hashCode();
    }

    public final String toString() {
        return "FeatureFlagsWrapper(featureFlags=" + this.f40391a + ")";
    }
}
