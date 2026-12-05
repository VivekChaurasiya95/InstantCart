package in.swiggy.dls.giftstore_component_kit.product_item.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83364a;
    public final in.swiggy.android.dls.imageloading.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f83365c;

    public c(in.swiggy.android.dls.imageloading.e eVar, String str) {
        this.f83364a = str;
        this.b = eVar;
        String str2 = eVar != null ? eVar.f45173a : null;
        this.f83365c = !(str2 == null || str2.length() == 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f83364a.equals(cVar.f83364a) && Intrinsics.e(this.b, cVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f83364a.hashCode() * 31;
        in.swiggy.android.dls.imageloading.e eVar = this.b;
        return iHashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        return "SlaInfo(slaText=" + this.f83364a + ", expressDeliveryIcon=" + this.b + ")";
    }
}
