package in.swiggy.dls.im.componentkit.croutons.cart;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends in.swiggy.android.swiggylynx.utils.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83484a;

    public c(String str) {
        this.f83484a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f83484a.equals(((c) obj).f83484a);
    }

    public final int hashCode() {
        return this.f83484a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Increment(imageId=", this.f83484a, ")");
    }
}
