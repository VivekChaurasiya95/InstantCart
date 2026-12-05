package in.swiggy.android.mndutils.navigation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class x3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57422a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f57424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f57425e;

    public x3(String str, List list, String str2, ArrayList arrayList, HashMap map) {
        this.f57422a = str;
        this.b = list;
        this.f57423c = str2;
        this.f57424d = arrayList;
        this.f57425e = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x3)) {
            return false;
        }
        x3 x3Var = (x3) obj;
        return this.f57422a.equals(x3Var.f57422a) && this.b.equals(x3Var.b) && this.f57423c.equals(x3Var.f57423c) && Intrinsics.e(this.f57424d, x3Var.f57424d) && Intrinsics.e(this.f57425e, x3Var.f57425e);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.d(this.f57422a.hashCode() * 31, 31, this.b), 31, this.f57423c);
        ArrayList arrayList = this.f57424d;
        int iHashCode = (iB + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        HashMap map = this.f57425e;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbQ = androidx.appcompat.widget.a1.q("ShowOutOfStockFragment(title=", this.f57422a, ", items=", this.b, ", itemType=");
        sbQ.append(this.f57423c);
        sbQ.append(", parentData=");
        sbQ.append(this.f57424d);
        sbQ.append(", parentWidgetData=");
        sbQ.append(this.f57425e);
        sbQ.append(")");
        return sbQ.toString();
    }
}
