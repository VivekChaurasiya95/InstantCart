package in.swiggy.android.partialcart;

import in.swiggy.android.tejas.feature.menu.FlowContext;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f61715a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f61716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FlowContext f61717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f61718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f61719f;

    public w(String str, List list, FlowContext flowContext, int i2, int i3) {
        list = (i3 & 4) != 0 ? EmptyList.f87280a : list;
        flowContext = (i3 & 8) != 0 ? null : flowContext;
        i2 = (i3 & 16) != 0 ? 0 : i2;
        str.getClass();
        list.getClass();
        this.f61715a = str;
        this.b = "";
        this.f61716c = list;
        this.f61717d = flowContext;
        this.f61718e = i2;
        this.f61719f = 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.e(this.f61715a, wVar.f61715a) && this.b.equals(wVar.b) && this.f61716c.equals(wVar.f61716c) && Intrinsics.e(this.f61717d, wVar.f61717d) && this.f61718e == wVar.f61718e && this.f61719f == wVar.f61719f;
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(this.f61715a.hashCode() * 31, 31, this.b), 31, this.f61716c);
        FlowContext flowContext = this.f61717d;
        return Integer.hashCode(this.f61719f) + androidx.camera.camera2.internal.l.b(this.f61718e, (iD + (flowContext == null ? 0 : flowContext.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("PartialCartLaunchConfig(cartScope=", this.f61715a, ", cartSource=", this.b, ", selectedRestaurantIds=");
        sbW.append(this.f61716c);
        sbW.append(", flowContext=");
        sbW.append(this.f61717d);
        sbW.append(", statusBarHeightDp=");
        return androidx.compose.ui.unit.a.h(this.f61718e, this.f61719f, ", bottomBarHeightDp=", ")", sbW);
    }
}
