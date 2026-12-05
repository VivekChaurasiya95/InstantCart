package in.swiggy.android.composer.feature.referral.data;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f38160a;

    public c(l lVar) {
        this.f38160a = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f38160a.equals(((c) obj).f38160a);
    }

    public final int hashCode() {
        return this.f38160a.hashCode();
    }

    public final String toString() {
        return "AllSwiggyContactsError(errorModel=" + this.f38160a + ")";
    }
}
