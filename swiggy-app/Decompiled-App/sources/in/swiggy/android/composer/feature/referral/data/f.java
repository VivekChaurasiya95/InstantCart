package in.swiggy.android.composer.feature.referral.data;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f38211a;

    public f(l lVar) {
        this.f38211a = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f38211a.equals(((f) obj).f38211a);
    }

    public final int hashCode() {
        return this.f38211a.hashCode();
    }

    public final String toString() {
        return "SearchScreenSomethingWentWrongError(errorModel=" + this.f38211a + ")";
    }
}
