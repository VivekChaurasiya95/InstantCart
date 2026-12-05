package in.swiggy.android.imCart.models.discount;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BxGyOfferStatus f52396a;
    public final List b;

    public a(BxGyOfferStatus bxGyOfferStatus, List list) {
        bxGyOfferStatus.getClass();
        list.getClass();
        this.f52396a = bxGyOfferStatus;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f52396a == aVar.f52396a && Intrinsics.e(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f52396a.hashCode() * 31);
    }

    public final String toString() {
        return "BxGyOfferState(status=" + this.f52396a + ", items=" + this.b + ")";
    }
}
