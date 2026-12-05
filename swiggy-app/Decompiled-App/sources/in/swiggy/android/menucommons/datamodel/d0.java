package in.swiggy.android.menucommons.datamodel;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.menupage.provider.a f56050a;

    public d0(in.swiggy.android.menupage.provider.a aVar) {
        this.f56050a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && this.f56050a == ((d0) obj).f56050a;
    }

    public final int hashCode() {
        return this.f56050a.hashCode();
    }

    public final String toString() {
        return "MenuFabVisibility(getMenuFabVisibilityAction=" + this.f56050a + ")";
    }
}
