package in.swiggy.android.compose.screen.host.usecase;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.restaurant.model.a f35735a;
    public final boolean b;

    public a(in.swiggy.android.tejas.feature.restaurant.model.a aVar, boolean z) {
        this.f35735a = aVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f35735a.equals(aVar.f35735a) && this.b == aVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f35735a.hashCode() * 31);
    }

    public final String toString() {
        return "ActionFloatingCtaState(data=" + this.f35735a + ", isVisible=" + this.b + ")";
    }
}
