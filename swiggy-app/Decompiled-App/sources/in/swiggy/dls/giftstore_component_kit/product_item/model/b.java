package in.swiggy.dls.giftstore_component_kit.product_item.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83362a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f83363c;

    public b(String str, String str2, String str3) {
        this.f83362a = str;
        this.b = str2;
        this.f83363c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f83362a.equals(bVar.f83362a) && this.b.equals(bVar.b) && this.f83363c.equals(bVar.f83363c);
    }

    public final int hashCode() {
        return this.f83363c.hashCode() + w.b(this.f83362a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return l.v(w.w("PricingInfo(offerText=", this.f83362a, ", finalPrice=", this.b, ", initialPrice="), this.f83363c, ")");
    }
}
