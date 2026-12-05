package in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.kit;

import com.swiggy.assure.v1.x0;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73425a;
    public final in.swiggy.android.dls.imageloading.a b;

    public f(String str, in.swiggy.android.dls.imageloading.a aVar) {
        this.f73425a = str;
        this.b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f73425a.equals(fVar.f73425a) && this.b.equals(fVar.b);
    }

    public final int hashCode() {
        return x0.b(this.b, this.f73425a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "HorizontalRxDishRevampedToingItemImageUiModel(assetId=" + this.f73425a + ", imageBuilder=" + this.b + ", contentDescription=null)";
    }
}
