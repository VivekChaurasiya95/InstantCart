package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.addressDefaulting.models.i f57232a;
    public final BusinessLine b;

    public b1(in.swiggy.koordinates.addressDefaulting.models.i iVar, BusinessLine businessLine) {
        iVar.getClass();
        businessLine.getClass();
        this.f57232a = iVar;
        this.b = businessLine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return Intrinsics.e(this.f57232a, b1Var.f57232a) && this.b == b1Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f57232a.hashCode() * 31);
    }

    public final String toString() {
        return "LaunchLocationHalfCard(defaultingResult=" + this.f57232a + ", businessLine=" + this.b + ")";
    }

    public /* synthetic */ b1(in.swiggy.koordinates.addressDefaulting.models.i iVar) {
        this(iVar, BusinessLine.Food);
    }
}
