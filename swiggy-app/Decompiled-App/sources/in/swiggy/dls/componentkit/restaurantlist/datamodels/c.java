package in.swiggy.dls.componentkit.restaurantlist.datamodels;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends com.payu.otpparser.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81854d;

    public c(String str) {
        this.f81854d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f81854d.equals(((c) obj).f81854d);
    }

    public final int hashCode() {
        return this.f81854d.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("TextWithoutBadge(text=", this.f81854d, ")");
    }
}
