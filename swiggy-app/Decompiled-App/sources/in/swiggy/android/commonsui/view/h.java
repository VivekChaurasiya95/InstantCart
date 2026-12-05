package in.swiggy.android.commonsui.view;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f32836a;
    public final Float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f32837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f32838d;

    public h(Float f2, Float f3, Float f4, Float f5) {
        this.f32836a = f2;
        this.b = f3;
        this.f32837c = f4;
        this.f32838d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f32836a, hVar.f32836a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f32837c, hVar.f32837c) && Intrinsics.e(this.f32838d, hVar.f32838d);
    }

    public final int hashCode() {
        Float f2 = this.f32836a;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        Float f3 = this.b;
        int iHashCode2 = (iHashCode + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.f32837c;
        int iHashCode3 = (iHashCode2 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.f32838d;
        return iHashCode3 + (f5 != null ? f5.hashCode() : 0);
    }

    public final String toString() {
        return "SegmentRange(primaryStart=" + this.f32836a + ", primaryEnd=" + this.b + ", wrapStart=" + this.f32837c + ", wrapEnd=" + this.f32838d + ")";
    }
}
