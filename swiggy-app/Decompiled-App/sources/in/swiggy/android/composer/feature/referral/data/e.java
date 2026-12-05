package in.swiggy.android.composer.feature.referral.data;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f38192a;

    public e(l lVar) {
        this.f38192a = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f38192a.equals(((e) obj).f38192a);
    }

    public final int hashCode() {
        return this.f38192a.hashCode();
    }

    public final String toString() {
        return "NoContactFoundError(errorModel=" + this.f38192a + ")";
    }
}
