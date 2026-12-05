package in.swiggy.android.instamart_widgets.multivariant.viewmodel;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.e f54694a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.feature.g f54695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f54696d;

    public d(int i2, int i3, in.swiggy.android.tejas.commons.feature.e eVar, in.swiggy.android.tejas.commons.feature.g gVar) {
        this.f54694a = eVar;
        this.b = i2;
        this.f54695c = gVar;
        this.f54696d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f54694a.equals(dVar.f54694a) && this.b == dVar.b && this.f54695c.equals(dVar.f54695c) && this.f54696d == dVar.f54696d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f54696d) + ((this.f54695c.hashCode() + l.b(this.b, this.f54694a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "VariantEventData(attribute=" + this.f54694a + ", attributeRank=" + this.b + ", tile=" + this.f54695c + ", tileRank=" + this.f54696d + ")";
    }
}
