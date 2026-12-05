package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69980a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69981c;

    public w0(String str, String str2, String str3) {
        str.getClass();
        this.f69980a = str;
        this.b = str2;
        this.f69981c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return Intrinsics.e(this.f69980a, w0Var.f69980a) && Intrinsics.e(this.b, w0Var.b) && Intrinsics.e(this.f69981c, w0Var.f69981c);
    }

    public final int hashCode() {
        int iHashCode = this.f69980a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f69981c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("StackedGridAnalyticsContext(widgetId=", this.f69980a, ", tabId=", this.b, ", tabName="), this.f69981c, ")");
    }
}
