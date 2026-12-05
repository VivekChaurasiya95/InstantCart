package in.swiggy.android.widget.deal.and.offer.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70095a;

    public d(String str) {
        str.getClass();
        this.f70095a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f70095a, ((d) obj).f70095a);
    }

    public final int hashCode() {
        return this.f70095a.hashCode();
    }

    public final String toString() {
        return w.D("AddonOfferImpression(offerId=", this.f70095a, ")");
    }
}
