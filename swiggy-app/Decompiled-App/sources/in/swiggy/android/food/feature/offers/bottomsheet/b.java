package in.swiggy.android.food.feature.offers.bottomsheet;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.listingkit.analytics.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f50797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f50798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f50799f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f50800g;

    public b(in.swiggy.android.analytics.interfaces.a aVar) {
        super(aVar, "food-page", null, null);
        this.f50797d = aVar;
        this.f50798e = "food-page";
        this.f50799f = "impression-pc-halfcard";
        this.f50800g = "pc-filter-halfcard";
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.f50800g;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.f50799f;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.f50798e;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f50797d;
    }
}
