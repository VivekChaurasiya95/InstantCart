package in.swiggy.dls.componentkit.util;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PaybillOfferUtil$ListType f82241a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d f82242c;

    public f(PaybillOfferUtil$ListType paybillOfferUtil$ListType, int i2, in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar) {
        paybillOfferUtil$ListType.getClass();
        this.f82241a = paybillOfferUtil$ListType;
        this.b = i2;
        this.f82242c = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f82241a == fVar.f82241a && this.b == fVar.b && this.f82242c.equals(fVar.f82242c);
    }

    public final int hashCode() {
        return this.f82242c.hashCode() + l.b(this.b, this.f82241a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ItemBindingInfo(listType=" + this.f82241a + ", position=" + this.b + ", item=" + this.f82242c + ")";
    }
}
