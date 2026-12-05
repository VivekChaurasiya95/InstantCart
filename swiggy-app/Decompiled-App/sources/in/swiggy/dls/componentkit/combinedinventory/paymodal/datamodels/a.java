package in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels;

import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DoTextInfoV2 f80265a;
    public final DoTextInfoV2 b;

    public a(DoTextInfoV2 doTextInfoV2, DoTextInfoV2 doTextInfoV3) {
        this.f80265a = doTextInfoV2;
        this.b = doTextInfoV3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f80265a.equals(aVar.f80265a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f80265a.hashCode() * 31);
    }

    public final String toString() {
        return "OfferHeader(default=" + this.f80265a + ", expired=" + this.b + ")";
    }
}
