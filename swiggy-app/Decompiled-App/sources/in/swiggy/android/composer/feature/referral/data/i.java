package in.swiggy.android.composer.feature.referral.data;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f38236a;

    public i(l lVar) {
        this.f38236a = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f38236a.equals(((i) obj).f38236a);
    }

    public final int hashCode() {
        return this.f38236a.hashCode();
    }

    public final String toString() {
        return "UserNotEligibleError(errorModel=" + this.f38236a + ")";
    }
}
