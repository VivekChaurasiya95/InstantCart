package in.swiggy.android.widget.deal.and.offer.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70098a;

    public g(String str) {
        str.getClass();
        this.f70098a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f70098a, ((g) obj).f70098a);
    }

    public final int hashCode() {
        return this.f70098a.hashCode();
    }

    public final String toString() {
        return w.D("NudgeInfoTap(offerId=", this.f70098a, ")");
    }
}
