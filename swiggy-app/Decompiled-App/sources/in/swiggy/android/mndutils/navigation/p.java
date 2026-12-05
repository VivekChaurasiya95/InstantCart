package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57351a;

    public p(boolean z) {
        this.f57351a = z;
    }

    public final boolean a() {
        return this.f57351a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && this.f57351a == ((p) obj).f57351a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (Boolean.hashCode(this.f57351a) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("DineoutLoyaltyStripVisibility(showLoyaltyStrip=", ", withAnimation=true)", this.f57351a);
    }
}
