package in.swiggy.android.widget.deal.and.offer.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70102a;

    public k(String str) {
        str.getClass();
        this.f70102a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Intrinsics.e(this.f70102a, ((k) obj).f70102a);
    }

    public final int hashCode() {
        return this.f70102a.hashCode();
    }

    public final String toString() {
        return w.D("TabSelected(tabId=", this.f70102a, ")");
    }
}
