package in.swiggy.dls.componentkit.basecrouton.models;

import com.swiggy.assure.v1.x0;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79992a;
    public final in.swiggy.android.dls.imageloading.a b;

    public b(String str, in.swiggy.android.dls.imageloading.a aVar) {
        this.f79992a = str;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f79992a.equals(bVar.f79992a) && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return x0.b(this.b, this.f79992a.hashCode() * 31, 961);
    }

    public final String toString() {
        return "ButtonIconAssetData(assetId=" + this.f79992a + ", imageBuilder=" + this.b + ", widthPx=null, heightPx=null)";
    }
}
