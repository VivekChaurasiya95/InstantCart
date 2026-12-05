package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82509a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82511d;

    public d(String str, String str2, String str3, String str4) {
        this.f82509a = str;
        this.b = str2;
        this.f82510c = str3;
        this.f82511d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f82509a, dVar.f82509a) && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f82510c, dVar.f82510c) && Intrinsics.e(this.f82511d, dVar.f82511d);
    }

    public final int hashCode() {
        String str = this.f82509a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f82510c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f82511d;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return l.w(w.w("PopUpHeaderStyling(titleColor=", this.f82509a, ", subtitleColor=", this.b, ", titleStyle="), this.f82510c, ", subtitleStyle=", this.f82511d, ")");
    }
}
