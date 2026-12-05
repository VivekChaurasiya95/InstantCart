package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;

/* JADX INFO: loaded from: classes6.dex */
public final class d2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMProductWithAnalytics f57249a;

    public d2(IMProductWithAnalytics iMProductWithAnalytics) {
        this.f57249a = iMProductWithAnalytics;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d2) && this.f57249a.equals(((d2) obj).f57249a);
    }

    public final int hashCode() {
        return this.f57249a.hashCode();
    }

    public final String toString() {
        return "OpenGiftingVariantSelection(imProductWithAnalytics=" + this.f57249a + ")";
    }
}
