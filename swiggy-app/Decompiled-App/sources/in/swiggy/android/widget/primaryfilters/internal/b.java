package in.swiggy.android.widget.primaryfilters.internal;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends in.swiggy.android.listingkit.analytics.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f76420d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f76421e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f76422f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f76423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f76424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f76425i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(in.swiggy.android.analytics.interfaces.a aVar, String str, Integer num, String str2, String str3, String str4) {
        super(aVar, str, num, str4);
        aVar.getClass();
        str.getClass();
        this.f76420d = aVar;
        this.f76421e = str;
        this.f76422f = num;
        this.f76423g = str2;
        this.f76424h = str3;
        this.f76425i = str4;
    }

    @Override // in.swiggy.android.listingkit.analytics.b, in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.f76425i;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.f76424h;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.f76423g;
    }

    @Override // in.swiggy.android.listingkit.analytics.b, in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return this.f76422f;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.f76421e;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f76420d;
    }
}
