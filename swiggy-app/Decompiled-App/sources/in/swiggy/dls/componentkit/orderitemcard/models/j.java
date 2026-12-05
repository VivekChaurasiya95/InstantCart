package in.swiggy.dls.componentkit.orderitemcard.models;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81382a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f81385e;

    public j(String str, String str2, String str3, boolean z, boolean z2) {
        this.f81382a = str;
        this.b = z;
        this.f81383c = str2;
        this.f81384d = str3;
        this.f81385e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f81382a, jVar.f81382a) && this.b == jVar.b && this.f81383c.equals(jVar.f81383c) && this.f81384d.equals(jVar.f81384d) && this.f81385e == jVar.f81385e;
    }

    public final int hashCode() {
        String str = this.f81382a;
        return Boolean.hashCode(this.f81385e) + w.b(w.b(w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31, this.f81383c), 31, this.f81384d);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("OrderItemCardHeaderModel(imageId=", this.f81382a, ", showPlaceHolderImageIfNoImage=", this.b, ", title=");
        androidx.compose.ui.unit.a.z(sbR, this.f81383c, ", subTitle=", this.f81384d, ", showDeliveryStatus=");
        return w.q(sbR, this.f81385e, ")");
    }
}
