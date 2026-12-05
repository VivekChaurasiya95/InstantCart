package in.swiggy.android.widget.deal.and.offer.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70097a;

    public f(String str) {
        str.getClass();
        this.f70097a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Intrinsics.e(this.f70097a, ((f) obj).f70097a);
    }

    public final int hashCode() {
        return this.f70097a.hashCode();
    }

    public final String toString() {
        return w.D("DineCashImpression(offerId=", this.f70097a, ")");
    }
}
