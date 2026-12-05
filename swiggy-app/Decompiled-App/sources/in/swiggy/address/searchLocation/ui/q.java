package in.swiggy.address.searchLocation.ui;

/* JADX INFO: loaded from: classes5.dex */
public final class q implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.address.searchLocation.sources.data.e f28859a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28860c;

    public q(in.swiggy.address.searchLocation.sources.data.e eVar) {
        this.f28859a = eVar;
        this.b = "single:".concat(eVar.f28564c);
        this.f28860c = eVar.b.f28596a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && this.f28859a.equals(((q) obj).f28859a);
    }

    @Override // in.swiggy.address.searchLocation.ui.p
    public final String getContentType() {
        return this.f28860c;
    }

    @Override // in.swiggy.address.searchLocation.ui.p
    public final String getKey() {
        return this.b;
    }

    public final int hashCode() {
        return this.f28859a.hashCode();
    }

    public final String toString() {
        return "WideSingleRow(item=" + this.f28859a + ")";
    }
}
