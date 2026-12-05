package in.swiggy.dls.componentkit.basecrouton.ui;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f80206a;

    public a(boolean z) {
        this.f80206a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f80206a == ((a) obj).f80206a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f80206a);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("Hide(animate=", ")", this.f80206a);
    }
}
