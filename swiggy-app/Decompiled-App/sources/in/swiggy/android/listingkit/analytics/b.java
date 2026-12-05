package in.swiggy.android.listingkit.analytics;

import in.swiggy.android.listingkit.interfaces.r;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f55414a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f55415c;

    public b(in.swiggy.android.analytics.interfaces.a aVar, String str, Integer num, String str2) {
        aVar.getClass();
        str.getClass();
        this.f55414a = num;
        this.b = str2;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public String B() {
        return this.b;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public boolean K() {
        return this.f55415c;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final void g0(boolean z) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public Integer getPosition() {
        return this.f55414a;
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public void j0() {
        this.f55415c = true;
    }
}
