package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class z extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81922a;

    public z(String str) {
        str.getClass();
        this.f81922a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z) && Intrinsics.e(this.f81922a, ((z) obj).f81922a);
    }

    public final int hashCode() {
        return this.f81922a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("Disabled(description=", this.f81922a, ")");
    }
}
