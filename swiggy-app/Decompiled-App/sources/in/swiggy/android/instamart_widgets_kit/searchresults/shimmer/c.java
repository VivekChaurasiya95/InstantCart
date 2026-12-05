package in.swiggy.android.instamart_widgets_kit.searchresults.shimmer;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f55050a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f55050a == ((c) obj).f55050a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f55050a) + (Boolean.hashCode(true) * 31);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("IMSRPShimmerData(triggerIMSRPShimmerAnimation=true, endAnimation=", ")", this.f55050a);
    }
}
