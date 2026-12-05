package in.swiggy.android.widget.explore.full.menu.compose.kit;

import com.swiggy.assure.v1.x0;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71375a;
    public final in.swiggy.android.dls.imageloading.a b;

    public d(String str, in.swiggy.android.dls.imageloading.a aVar) {
        this.f71375a = str;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f71375a.equals(dVar.f71375a) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return x0.b(this.b, this.f71375a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ExploreFullMenuImageUiModel(assetId=" + this.f71375a + ", imageBuilder=" + this.b + ", contentDescription=null)";
    }
}
