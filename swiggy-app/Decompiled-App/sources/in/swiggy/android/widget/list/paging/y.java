package in.swiggy.android.widget.list.paging;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f74711a;

    public y(boolean z) {
        this.f74711a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y) && this.f74711a == ((y) obj).f74711a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f74711a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("NotLoading(endOfPaginationReached=", ")", this.f74711a);
    }
}
