package in.swiggy.dls.im.componentkit.items;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83825a = "";
    public final String b = "";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f83825a.equals(fVar.f83825a) && this.b.equals(fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f83825a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("CreativeAssetIds(lottie=", this.f83825a, ", image=", this.b, ")");
    }
}
