package in.swiggy.dls.componentkit.restaurantcard.datamodel;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81772a;
    public final boolean b;

    public e(in.swiggy.android.dls.imageloading.e eVar, boolean z) {
        this.f81772a = eVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f81772a.equals(eVar.f81772a) && this.b == eVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f81772a.hashCode() * 31);
    }

    public final String toString() {
        return "ImageInfo(imageData=" + this.f81772a + ", shouldGreyScale=" + this.b + ")";
    }
}
