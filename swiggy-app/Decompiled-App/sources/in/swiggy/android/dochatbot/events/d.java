package in.swiggy.android.dochatbot.events;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f45520a;

    public d(boolean z) {
        this.f45520a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f45520a == ((d) obj).f45520a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f45520a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("SetGreetingVisibility(visibility=", ")", this.f45520a);
    }
}
