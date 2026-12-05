package in.swiggy.android.imCart.data;

import androidx.appcompat.widget.a1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f52245a;
    public final in.swiggy.android.imCart.models.discount.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f52246c;

    public b(List list, in.swiggy.android.imCart.models.discount.e eVar, List list2) {
        list.getClass();
        this.f52245a = list;
        this.b = eVar;
        this.f52246c = list2;
    }

    public final List a() {
        return this.f52245a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f52245a, bVar.f52245a) && this.b.equals(bVar.b) && Intrinsics.e(this.f52246c, bVar.f52246c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f52245a.hashCode() * 31)) * 31;
        List list = this.f52246c;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ClearNudge(ops=");
        sb.append(this.f52245a);
        sb.append(", stealDealOfferData=");
        sb.append(this.b);
        sb.append(", preSelectedSpins=");
        return a1.m(sb, this.f52246c, ")");
    }
}
