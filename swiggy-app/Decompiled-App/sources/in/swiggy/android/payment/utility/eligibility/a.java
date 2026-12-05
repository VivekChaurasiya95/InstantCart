package in.swiggy.android.payment.utility.eligibility;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f61775a;

    public a(boolean z) {
        this.f61775a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f61775a == ((a) obj).f61775a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f61775a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("Launch(isRelogin=", ")", this.f61775a);
    }
}
