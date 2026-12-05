package in.swiggy.android.mxn.feature.dineout.featureAds.viewModel;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.listingkit.analytics.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f58621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f58622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f58623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f58624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f58625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f58626i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(in.swiggy.android.analytics.interfaces.a aVar, String str, Integer num, String str2, String str3, String str4) {
        super(aVar, str, num, str4);
        aVar.getClass();
        str.getClass();
        this.f58621d = aVar;
        this.f58622e = str;
        this.f58623f = num;
        this.f58624g = str2;
        this.f58625h = str3;
        this.f58626i = str4;
    }

    @Override // in.swiggy.android.listingkit.analytics.b, in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.f58626i;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.f58625h;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.f58624g;
    }

    @Override // in.swiggy.android.listingkit.analytics.b, in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return this.f58623f;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.f58622e;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f58621d;
    }
}
