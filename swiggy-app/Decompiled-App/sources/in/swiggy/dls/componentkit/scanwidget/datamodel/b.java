package in.swiggy.dls.componentkit.scanwidget.datamodel;

import in.swiggy.dls.common_component_kit.model.CornerRadius;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CornerRadius f81931a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f81932c;

    public b(CornerRadius cornerRadius, a aVar, a aVar2) {
        this.f81931a = cornerRadius;
        this.b = aVar;
        this.f81932c = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f81931a, bVar.f81931a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f81932c, bVar.f81932c);
    }

    public final int hashCode() {
        CornerRadius cornerRadius = this.f81931a;
        int iHashCode = (cornerRadius == null ? 0 : cornerRadius.hashCode()) * 31;
        a aVar = this.b;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        a aVar2 = this.f81932c;
        return iHashCode2 + (aVar2 != null ? aVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ScanBoxData(containerStyle=" + this.f81931a + ", cameraAccess=" + this.b + ", cameraAccessV2=" + this.f81932c + ")";
    }
}
