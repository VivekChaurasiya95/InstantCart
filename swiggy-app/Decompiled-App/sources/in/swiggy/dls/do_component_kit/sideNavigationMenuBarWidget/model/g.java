package in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83224a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f83225c;

    public g(String str, String str2, Float f2) {
        this.f83224a = str;
        this.b = str2;
        this.f83225c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f83224a, gVar.f83224a) && Intrinsics.e(this.b, gVar.b) && this.f83225c.equals(gVar.f83225c);
    }

    public final int hashCode() {
        String str = this.f83224a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return this.f83225c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("StrokeConfig(strokeDefaultColor=", this.f83224a, ", strokeProgressColor=", this.b, ", strokeWidth=");
        sbW.append(this.f83225c);
        sbW.append(")");
        return sbW.toString();
    }
}
