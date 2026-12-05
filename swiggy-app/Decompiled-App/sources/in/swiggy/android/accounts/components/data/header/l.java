package in.swiggy.android.accounts.components.data.header;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends in.swiggy.android.accounts.dataModel.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CTA f29354a;
    public final Function0 b;

    public l(CTA cta, Function0 function0) {
        cta.getClass();
        function0.getClass();
        this.f29354a = cta;
        this.b = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f29354a, lVar.f29354a) && Intrinsics.e(this.b, lVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f29354a.hashCode() * 31);
    }

    public final String toString() {
        return "OneBlackNudgeUIState(cta=" + this.f29354a + ", onClick=" + this.b + ")";
    }
}
