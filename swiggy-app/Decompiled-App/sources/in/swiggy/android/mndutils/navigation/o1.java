package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class o1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Address f57345a;
    public final OperationType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.c f57346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BusinessLine f57347d;

    public o1(Address address, OperationType operationType, kotlin.jvm.functions.c cVar, BusinessLine businessLine) {
        address.getClass();
        operationType.getClass();
        businessLine.getClass();
        this.f57345a = address;
        this.b = operationType;
        this.f57346c = cVar;
        this.f57347d = businessLine;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return false;
        }
        o1 o1Var = (o1) obj;
        return Intrinsics.e(this.f57345a, o1Var.f57345a) && this.b == o1Var.b && Intrinsics.e(this.f57346c, o1Var.f57346c) && this.f57347d == o1Var.f57347d;
    }

    public final int hashCode() {
        int iHashCode = (((this.b.hashCode() + (this.f57345a.hashCode() * 31)) * 31) + 3208415) * 31;
        kotlin.jvm.functions.c cVar = this.f57346c;
        return this.f57347d.hashCode() + ((iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31);
    }

    public final String toString() {
        return "LaunchSaveRecipientDetailsBottomDialogFragment(address=" + this.f57345a + ", operationType=" + this.b + ", source=home, receiverHalfCardCallback=" + this.f57346c + ", businessLine=" + this.f57347d + ")";
    }
}
