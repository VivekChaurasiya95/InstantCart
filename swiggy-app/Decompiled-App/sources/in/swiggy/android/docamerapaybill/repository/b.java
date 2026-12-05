package in.swiggy.android.docamerapaybill.repository;

import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill.GenerateBillWidgetState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GenerateBillWidgetState f45396a;
    public final String b;

    public b(GenerateBillWidgetState generateBillWidgetState, String str) {
        generateBillWidgetState.getClass();
        this.f45396a = generateBillWidgetState;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f45396a == bVar.f45396a && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f45396a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Success(state=" + this.f45396a + ", parentOrderId=" + this.b + ")";
    }
}
