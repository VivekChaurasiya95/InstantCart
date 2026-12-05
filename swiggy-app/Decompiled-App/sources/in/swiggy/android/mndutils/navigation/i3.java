package in.swiggy.android.mndutils.navigation;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class i3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f57300a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f57301c;

    public i3(ArrayList arrayList, HashMap map, HashMap map2) {
        map.getClass();
        this.f57300a = map;
        this.b = arrayList;
        this.f57301c = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i3)) {
            return false;
        }
        i3 i3Var = (i3) obj;
        return Intrinsics.e(this.f57300a, i3Var.f57300a) && Intrinsics.e(this.b, i3Var.b) && Intrinsics.e(this.f57301c, i3Var.f57301c);
    }

    public final int hashCode() {
        int iHashCode = this.f57300a.hashCode() * 31;
        ArrayList arrayList = this.b;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        HashMap map = this.f57301c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "ShowGridMarker(markerDataMap=" + this.f57300a + ", parentData=" + this.b + ", parentWidgetData=" + this.f57301c + ")";
    }
}
