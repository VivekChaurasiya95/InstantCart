package in.swiggy.android.composer.feature.referral.data;

/* JADX INFO: loaded from: classes5.dex */
public final class r0 extends s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.rive.p f38279a;

    public r0(in.swiggy.android.rive.p pVar) {
        this.f38279a = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r0) && this.f38279a.equals(((r0) obj).f38279a);
    }

    public final int hashCode() {
        return this.f38279a.hashCode();
    }

    public final String toString() {
        return "Success(config=" + this.f38279a + ")";
    }
}
