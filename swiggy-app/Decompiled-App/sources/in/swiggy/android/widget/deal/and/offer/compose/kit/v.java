package in.swiggy.android.widget.deal.and.offer.compose.kit;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f70170a;
    public final s b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f70171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f70172d;

    public v(ArrayList arrayList, s sVar, int i2, float f2) {
        this.f70170a = arrayList;
        this.b = sVar;
        this.f70171c = i2;
        this.f70172d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f70170a.equals(vVar.f70170a) && this.b.equals(vVar.b) && this.f70171c == vVar.f70171c && Float.compare(this.f70172d, vVar.f70172d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f70172d) + androidx.camera.camera2.internal.l.b(this.f70171c, (this.b.hashCode() + (this.f70170a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "TabbedOfferContentUi(tabs=" + this.f70170a + ", tabStyle=" + this.b + ", selectedTabIndex=" + this.f70171c + ", tabCornerRadiusDp=" + this.f70172d + ")";
    }
}
