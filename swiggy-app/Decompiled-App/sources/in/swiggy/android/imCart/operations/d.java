package in.swiggy.android.imCart.operations;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f52416a;

    public d(boolean z) {
        this.f52416a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f52416a == ((d) obj).f52416a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f52416a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("ClearCart(isFromWebView=", ")", this.f52416a);
    }

    public /* synthetic */ d() {
        this(false);
    }
}
