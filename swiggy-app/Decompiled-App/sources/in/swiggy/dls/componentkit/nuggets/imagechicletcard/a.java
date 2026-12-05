package in.swiggy.dls.componentkit.nuggets.imagechicletcard;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends in.swiggy.android.widget.grid.meals.view.di.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f81210e;

    public a(boolean z) {
        this.f81210e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f81210e == ((a) obj).f81210e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f81210e);
    }

    public final String toString() {
        return com.airbnb.lottie.compose.a.o("Medium(isChiclet=", ")", this.f81210e);
    }
}
