package in.swiggy.android.dishkit;

/* JADX INFO: loaded from: classes6.dex */
public final class a0 extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.menu.cartreject.model.b f43863a;

    public a0(in.swiggy.android.tejas.feature.menu.cartreject.model.b bVar) {
        this.f43863a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0) && this.f43863a == ((a0) obj).f43863a;
    }

    public final int hashCode() {
        return this.f43863a.hashCode();
    }

    public final String toString() {
        return "ShowCartRejectFlow(popUpCroutonEntity=" + this.f43863a + ")";
    }
}
