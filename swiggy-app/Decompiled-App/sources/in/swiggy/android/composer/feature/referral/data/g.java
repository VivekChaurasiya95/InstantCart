package in.swiggy.android.composer.feature.referral.data;

/* JADX INFO: loaded from: classes5.dex */
public final class g extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f38214a;

    public g(l lVar) {
        this.f38214a = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f38214a.equals(((g) obj).f38214a);
    }

    public final int hashCode() {
        return this.f38214a.hashCode();
    }

    public final String toString() {
        return "SomethingWentWrongError(errorModel=" + this.f38214a + ")";
    }
}
