package in.swiggy.android.feature.landing.navigation;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49269a;

    public d(String str) {
        this.f49269a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f49269a.equals(((d) obj).f49269a);
    }

    public final int hashCode() {
        return this.f49269a.hashCode();
    }

    public final String toString() {
        return w.D("AppRatingLaunch(rateValue=", this.f49269a, ")");
    }
}
