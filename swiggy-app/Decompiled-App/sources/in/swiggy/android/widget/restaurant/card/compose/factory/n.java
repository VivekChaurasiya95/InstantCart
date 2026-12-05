package in.swiggy.android.widget.restaurant.card.compose.factory;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76894a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f76895c;

    public n(int i2, int i3, HashMap map) {
        this.f76894a = i2;
        this.b = i3;
        this.f76895c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f76894a == nVar.f76894a && this.b == nVar.b && Intrinsics.e(this.f76895c, nVar.f76895c);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f76894a) * 31, 31);
        HashMap map = this.f76895c;
        return iB + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sbU = defpackage.w.u("RestaurantCardPositionContext(adapterIndex=", ", relativePosition=", this.f76894a, this.b, ", parentWidgetData=");
        sbU.append(this.f76895c);
        sbU.append(")");
        return sbU.toString();
    }
}
