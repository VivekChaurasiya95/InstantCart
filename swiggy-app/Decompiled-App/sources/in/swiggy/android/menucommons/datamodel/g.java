package in.swiggy.android.menucommons.datamodel;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.menupage.provider.a f56060a;

    public g(in.swiggy.android.menupage.provider.a aVar) {
        this.f56060a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f56060a == ((g) obj).f56060a;
    }

    public final int hashCode() {
        return this.f56060a.hashCode();
    }

    public final String toString() {
        return "GetWindowFocus(getWindowFocusAction=" + this.f56060a + ")";
    }
}
