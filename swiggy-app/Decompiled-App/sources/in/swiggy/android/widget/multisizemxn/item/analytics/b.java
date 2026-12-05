package in.swiggy.android.widget.multisizemxn.item.analytics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends in.swiggy.android.listingkit.analytics.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f75905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f75906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f75907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f75908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f75909i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(in.swiggy.android.analytics.interfaces.a aVar, String str, Integer num, String str2, String str3, String str4) {
        super(aVar, str, num, str4);
        aVar.getClass();
        str.getClass();
        this.f75904d = aVar;
        this.f75905e = str;
        this.f75906f = num;
        this.f75907g = str2;
        this.f75908h = str3;
        this.f75909i = str4;
    }

    @Override // in.swiggy.android.listingkit.analytics.b, in.swiggy.android.listingkit.interfaces.r
    public final String B() {
        return this.f75909i;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String L() {
        return this.f75908h;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String S() {
        return this.f75907g;
    }

    @Override // in.swiggy.android.listingkit.analytics.b, in.swiggy.android.listingkit.interfaces.r
    public final Integer getPosition() {
        return this.f75906f;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.f75905e;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f75904d;
    }
}
