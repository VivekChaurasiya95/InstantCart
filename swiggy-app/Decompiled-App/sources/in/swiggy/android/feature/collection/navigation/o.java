package in.swiggy.android.feature.collection.navigation;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f48114a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48115c;

    public o(String str, int i2, List list) {
        list.getClass();
        str.getClass();
        this.f48114a = list;
        this.b = str;
        this.f48115c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f48114a, oVar.f48114a) && Intrinsics.e(this.b, oVar.b) && this.f48115c == oVar.f48115c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f48115c) + defpackage.w.b(this.f48114a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(com.google.android.gms.internal.ads.a.k("LaunchWarningPopup(items=", ", sourceScreen=", this.b, this.f48114a, ", position="), this.f48115c, ")");
    }
}
