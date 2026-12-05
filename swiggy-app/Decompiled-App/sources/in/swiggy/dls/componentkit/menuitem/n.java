package in.swiggy.dls.componentkit.menuitem;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81102a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f81103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.dls.common_component_kit.model.l f81104d;

    public n(String str, float f2, float f3, in.swiggy.dls.common_component_kit.model.l lVar) {
        str.getClass();
        this.f81102a = str;
        this.b = f2;
        this.f81103c = f3;
        this.f81104d = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f81102a, nVar.f81102a) && Float.compare(this.b, nVar.b) == 0 && Float.compare(this.f81103c, nVar.f81103c) == 0 && Intrinsics.e(this.f81104d, nVar.f81104d);
    }

    public final int hashCode() {
        int iC = a1.c(this.f81103c, a1.c(this.b, this.f81102a.hashCode() * 31, 31), 31);
        in.swiggy.dls.common_component_kit.model.l lVar = this.f81104d;
        return iC + (lVar == null ? 0 : lVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("ImageBadge(assetId=", this.f81102a, ", width=", this.b, ", height=");
        sbJ.append(this.f81103c);
        sbJ.append(", padding=");
        sbJ.append(this.f81104d);
        sbJ.append(")");
        return sbJ.toString();
    }
}
