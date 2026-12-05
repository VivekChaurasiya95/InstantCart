package in.swiggy.android.composer.feature.referral.data;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.rive.p f38250a;

    public l0(in.swiggy.android.rive.p pVar) {
        this.f38250a = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && this.f38250a.equals(((l0) obj).f38250a);
    }

    public final int hashCode() {
        return this.f38250a.hashCode();
    }

    public final String toString() {
        return "ShowRive(config=" + this.f38250a + ")";
    }
}
