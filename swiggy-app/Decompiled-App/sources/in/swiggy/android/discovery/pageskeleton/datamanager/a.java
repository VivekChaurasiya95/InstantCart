package in.swiggy.android.discovery.pageskeleton.datamanager;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f42026a;
    public final boolean b;

    public a(boolean z, boolean z2) {
        this.f42026a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f42026a == aVar.f42026a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f42026a) * 31);
    }

    public final String toString() {
        return "BottomBarInfo(instamartAvailable=" + this.f42026a + ", genieAvailable=" + this.b + ")";
    }
}
