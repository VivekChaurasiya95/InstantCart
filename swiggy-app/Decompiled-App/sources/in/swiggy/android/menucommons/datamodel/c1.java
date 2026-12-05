package in.swiggy.android.menucommons.datamodel;

/* JADX INFO: loaded from: classes6.dex */
public final class c1 extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56048a;

    public c1(String str) {
        this.f56048a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c1) && this.f56048a.equals(((c1) obj).f56048a);
    }

    public final int hashCode() {
        return this.f56048a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("UpdateCartCategoryType(categoryType=", this.f56048a, ")");
    }
}
