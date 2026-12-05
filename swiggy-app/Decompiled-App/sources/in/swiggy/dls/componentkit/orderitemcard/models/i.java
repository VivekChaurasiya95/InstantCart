package in.swiggy.dls.componentkit.orderitemcard.models;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81381a;
    public final String b;

    public i(String str, String str2) {
        this.f81381a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f81381a, iVar.f81381a) && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        String str = this.f81381a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("ItemComms(text=", this.f81381a, ", imageId=", this.b, ")");
    }
}
