package in.swiggy.dls.componentkit.reminderWidgetV2.datamodels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f81731a;
    public final Float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f81732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f81733d;

    public c(Float f2, Float f3, Float f4, Float f5) {
        this.f81731a = f2;
        this.b = f3;
        this.f81732c = f4;
        this.f81733d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f81731a, cVar.f81731a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f81732c, cVar.f81732c) && Intrinsics.e(this.f81733d, cVar.f81733d);
    }

    public final int hashCode() {
        Float f2 = this.f81731a;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        Float f3 = this.b;
        int iHashCode2 = (iHashCode + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.f81732c;
        int iHashCode3 = (iHashCode2 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.f81733d;
        return iHashCode3 + (f5 != null ? f5.hashCode() : 0);
    }

    public final String toString() {
        return "PaddingInfo(top=" + this.f81731a + ", bottom=" + this.b + ", start=" + this.f81732c + ", end=" + this.f81733d + ")";
    }
}
