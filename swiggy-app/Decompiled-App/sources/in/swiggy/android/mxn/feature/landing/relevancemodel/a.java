package in.swiggy.android.mxn.feature.landing.relevancemodel;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.base.a f59102a;
    public final String b;

    public a(in.swiggy.android.mvvm.base.a aVar, String str) {
        this.f59102a = aVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f59102a.equals(aVar.f59102a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f59102a.hashCode() * 31);
    }

    public final String toString() {
        return "RelevanceData(viewModel=" + this.f59102a + ", anchoredRestaurantId=" + this.b + ")";
    }
}
