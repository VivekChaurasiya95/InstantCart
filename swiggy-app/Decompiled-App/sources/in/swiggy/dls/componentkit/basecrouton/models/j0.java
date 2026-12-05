package in.swiggy.dls.componentkit.basecrouton.models;

/* JADX INFO: loaded from: classes8.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80059a;
    public final in.swiggy.android.dls.imageloading.a b;

    public j0(String str, in.swiggy.android.dls.imageloading.a aVar) {
        this.f80059a = str;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return this.f80059a.equals(j0Var.f80059a) && this.b.equals(j0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f80059a.hashCode() * 31);
    }

    public final String toString() {
        return "NudgeIconAssetData(assetId=" + this.f80059a + ", imageBuilder=" + this.b + ")";
    }
}
