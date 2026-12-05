package in.swiggy.dls.componentkit.eatapp.datamodel;

import in.swiggy.dls.common_component_kit.model.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f80901a;
    public final Float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f80902c;

    public b(Float f2, Float f3, l lVar) {
        this.f80901a = f2;
        this.b = f3;
        this.f80902c = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f80901a, bVar.f80901a) && Intrinsics.e(this.b, bVar.b) && this.f80902c.equals(bVar.f80902c);
    }

    public final int hashCode() {
        Float f2 = this.f80901a;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        Float f3 = this.b;
        return this.f80902c.hashCode() + ((iHashCode + (f3 != null ? f3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "DynamicBannerLogoStyle(height=" + this.f80901a + ", width=" + this.b + ", margin=" + this.f80902c + ")";
    }
}
