package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

import in.swiggy.android.referral.y;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81317a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f81318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f81319d;

    public g(String str, int i2, int i3, y yVar) {
        this.f81317a = str;
        this.b = i2;
        this.f81318c = i3;
        this.f81319d = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return this.f81317a.equals(gVar.f81317a) && this.b == gVar.b && this.f81318c == gVar.f81318c && this.f81319d == gVar.f81319d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f81319d.hashCode() + androidx.camera.camera2.internal.l.b(this.f81318c, androidx.camera.camera2.internal.l.b(this.b, this.f81317a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "ModifyOrderConfig(text=", this.f81317a, ", activeBarCount=", ", inActiveBarCount=");
        sbR.append(this.f81318c);
        sbR.append(", onClick=");
        sbR.append(this.f81319d);
        sbR.append(")");
        return sbR.toString();
    }
}
