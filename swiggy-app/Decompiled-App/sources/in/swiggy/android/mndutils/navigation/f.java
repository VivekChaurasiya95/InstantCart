package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57262a;

    public f(String str) {
        this.f57262a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && this.f57262a.equals(((f) obj).f57262a);
    }

    public final int hashCode() {
        return this.f57262a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("AppRatingLaunch(rateValue=", this.f57262a, ")");
    }
}
