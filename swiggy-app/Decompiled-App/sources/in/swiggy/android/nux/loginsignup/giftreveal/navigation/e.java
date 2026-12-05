package in.swiggy.android.nux.loginsignup.giftreveal.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.composer.feature.onboarding.data.c f60677a;

    public e(in.swiggy.android.composer.feature.onboarding.data.c cVar) {
        this.f60677a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f60677a.equals(((e) obj).f60677a);
    }

    public final int hashCode() {
        return this.f60677a.hashCode();
    }

    public final String toString() {
        return "ShowGiftRevealView(giftRevealDataModel=" + this.f60677a + ")";
    }
}
