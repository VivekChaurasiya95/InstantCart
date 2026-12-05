package in.swiggy.android.track.v4.usecase.forceRefresh;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f67335a;
    public final boolean b;

    public a(boolean z, boolean z2) {
        this.f67335a = z;
        this.b = z2;
    }

    public static a a(a aVar, boolean z, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            z = aVar.f67335a;
        }
        if ((i2 & 2) != 0) {
            z2 = aVar.b;
        }
        aVar.getClass();
        return new a(z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f67335a == aVar.f67335a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f67335a) * 31);
    }

    public final String toString() {
        return "RefreshAnimationState(isApiCallRunning=" + this.f67335a + ", shouldShowFtueAnimation=" + this.b + ")";
    }
}
