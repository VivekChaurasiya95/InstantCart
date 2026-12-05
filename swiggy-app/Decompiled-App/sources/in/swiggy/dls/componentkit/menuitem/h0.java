package in.swiggy.dls.componentkit.menuitem;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f81066a;

    public h0(Object obj) {
        this.f81066a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h0) && Intrinsics.e(this.f81066a, ((h0) obj).f81066a);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(true) * 31;
        Object obj = this.f81066a;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.m(this.f81066a, "ToingPccTooltipViewTag(isEligible=true, analytics=", ")");
    }
}
