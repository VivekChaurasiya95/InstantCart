package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Address f57289a;
    public final OperationType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.c f57290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BusinessLine f57291d;

    public h1(Address address, OperationType operationType, kotlin.jvm.functions.c cVar, BusinessLine businessLine) {
        address.getClass();
        operationType.getClass();
        businessLine.getClass();
        this.f57289a = address;
        this.b = operationType;
        this.f57290c = cVar;
        this.f57291d = businessLine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return Intrinsics.e(this.f57289a, h1Var.f57289a) && this.b == h1Var.b && Intrinsics.e(this.f57290c, h1Var.f57290c) && this.f57291d == h1Var.f57291d;
    }

    public final int hashCode() {
        int iHashCode = (((this.b.hashCode() + (this.f57289a.hashCode() * 31)) * 31) + 3208415) * 31;
        kotlin.jvm.functions.c cVar = this.f57290c;
        return this.f57291d.hashCode() + ((iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31);
    }

    public final String toString() {
        return "LaunchOFOEntryPointBottomDialogFragment(address=" + this.f57289a + ", operationType=" + this.b + ", source=home, halfCardCallback=" + this.f57290c + ", businessLine=" + this.f57291d + ")";
    }
}
