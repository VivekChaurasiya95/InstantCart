package in.swiggy.dls.im.componentkit.models;

import in.swiggy.dls.common_component_kit.model.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84222a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f84223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f84224d;

    public g(String str, int i2, d dVar, l lVar) {
        str.getClass();
        lVar.getClass();
        this.f84222a = str;
        this.b = i2;
        this.f84223c = dVar;
        this.f84224d = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f84222a, gVar.f84222a) && this.b == gVar.b && Intrinsics.e(this.f84223c, gVar.f84223c) && Intrinsics.e(this.f84224d, gVar.f84224d);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.b, this.f84222a.hashCode() * 31, 31);
        d dVar = this.f84223c;
        return this.f84224d.hashCode() + ((iB + (dVar == null ? 0 : dVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "Swatch(value=", this.f84222a, ", size=", ", containerStyle=");
        sbR.append(this.f84223c);
        sbR.append(", itemPadding=");
        sbR.append(this.f84224d);
        sbR.append(")");
        return sbR.toString();
    }
}
