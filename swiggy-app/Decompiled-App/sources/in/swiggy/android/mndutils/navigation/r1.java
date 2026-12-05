package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes6.dex */
public final class r1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57368a;
    public final BusinessLine b;

    public r1(BusinessLine businessLine, String str) {
        businessLine.getClass();
        this.f57368a = str;
        this.b = businessLine;
    }

    public final BusinessLine a() {
        return this.b;
    }

    public final String b() {
        return this.f57368a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        return this.f57368a.equals(r1Var.f57368a) && this.b == r1Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f57368a.hashCode() * 31);
    }

    public final String toString() {
        return "LaunchShoppingListHalfCard(source=" + this.f57368a + ", businessLine=" + this.b + ")";
    }
}
