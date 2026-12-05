package in.swiggy.dls.componentkit.restaurantcard.datamodel;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends in.swiggy.android.dovoucher.di.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81797c;

    public o(in.swiggy.android.dls.imageloading.e eVar) {
        this.f81797c = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && this.f81797c.equals(((o) obj).f81797c);
    }

    public final int hashCode() {
        return this.f81797c.hashCode();
    }

    public final String toString() {
        return "RemoteAsset(imageData=" + this.f81797c + ")";
    }
}
