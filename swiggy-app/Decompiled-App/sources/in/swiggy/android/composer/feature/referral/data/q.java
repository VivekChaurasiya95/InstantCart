package in.swiggy.android.composer.feature.referral.data;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f38276a;

    public q(d1 d1Var) {
        this.f38276a = d1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && this.f38276a.equals(((q) obj).f38276a);
    }

    public final int hashCode() {
        return this.f38276a.hashCode();
    }

    public final String toString() {
        return "Error(errorData=" + this.f38276a + ")";
    }
}
