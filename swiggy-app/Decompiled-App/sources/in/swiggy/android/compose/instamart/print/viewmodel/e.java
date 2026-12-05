package in.swiggy.android.compose.instamart.print.viewmodel;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f33675a;

    public e(boolean z) {
        this.f33675a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.f33675a == ((e) obj).f33675a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f33675a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("Toggle(isChecked=", ")", this.f33675a);
    }
}
