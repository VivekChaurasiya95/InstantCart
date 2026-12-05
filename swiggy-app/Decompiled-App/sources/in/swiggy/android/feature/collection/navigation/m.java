package in.swiggy.android.feature.collection.navigation;

import in.swiggy.android.tejas.feature.menu.FlowContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f48110a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f48111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FlowContext f48112d;

    public m(String str, String str2, long j2, FlowContext flowContext) {
        str2.getClass();
        this.f48110a = str;
        this.b = str2;
        this.f48111c = j2;
        this.f48112d = flowContext;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f48110a, mVar.f48110a) && Intrinsics.e(this.b, mVar.b) && this.f48111c == mVar.f48111c && Intrinsics.e(this.f48112d, mVar.f48112d);
    }

    public final int hashCode() {
        String str = this.f48110a;
        int iC = androidx.camera.camera2.internal.l.c(defpackage.w.b(defpackage.w.c((str == null ? 0 : str.hashCode()) * 961, 31, false), 31, this.b), 31, this.f48111c);
        FlowContext flowContext = this.f48112d;
        return iC + (flowContext != null ? flowContext.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("LaunchRestaurantMenu(rId=", this.f48110a, ", uuId=null, isSld=false, referrer=", this.b, ", deliveryDate=");
        sbW.append(this.f48111c);
        sbW.append(", flowContext=");
        sbW.append(this.f48112d);
        sbW.append(")");
        return sbW.toString();
    }
}
