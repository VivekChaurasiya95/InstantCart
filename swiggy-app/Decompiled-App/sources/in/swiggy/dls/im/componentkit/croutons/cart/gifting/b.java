package in.swiggy.dls.im.componentkit.croutons.cart.gifting;

import in.swiggy.android.commonsui.utils.dls.g;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f83539a;
    public final in.swiggy.android.commonsui.utils.dls.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f83540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.a f83541d;

    public b(a aVar, in.swiggy.android.commonsui.utils.dls.a aVar2, g gVar, in.swiggy.android.dls.a aVar3) {
        this.f83539a = aVar;
        this.b = aVar2;
        this.f83540c = gVar;
        this.f83541d = aVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f83539a.equals(bVar.f83539a) && this.b == bVar.b && this.f83540c == bVar.f83540c && this.f83541d.equals(bVar.f83541d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f83541d.hashCode() + ((this.f83540c.hashCode() + ((this.b.hashCode() + (this.f83539a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "GiftingCartCroutonData(baseCroutonData=" + this.f83539a + ", imageUrlBuilder=" + this.b + ", imageLoader=" + this.f83540c + ", componentAccessibilityInfo=" + this.f83541d + ")";
    }
}
