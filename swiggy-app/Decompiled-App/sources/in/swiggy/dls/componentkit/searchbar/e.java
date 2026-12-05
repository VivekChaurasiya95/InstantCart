package in.swiggy.dls.componentkit.searchbar;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends in.swiggy.android.feature.fingerprint.e {
    public final in.swiggy.android.dls.imageloading.e b;

    public e(in.swiggy.android.dls.imageloading.e eVar) {
        this.b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.b.equals(((e) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "Enable(imageData=" + this.b + ")";
    }

    public final in.swiggy.android.dls.imageloading.e z0() {
        return this.b;
    }
}
