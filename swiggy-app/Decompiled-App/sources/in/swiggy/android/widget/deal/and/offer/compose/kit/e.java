package in.swiggy.android.widget.deal.and.offer.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70096a;

    public e(String str) {
        str.getClass();
        this.f70096a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Intrinsics.e(this.f70096a, ((e) obj).f70096a);
    }

    public final int hashCode() {
        return this.f70096a.hashCode();
    }

    public final String toString() {
        return w.D("AddonOfferTap(offerId=", this.f70096a, ")");
    }
}
