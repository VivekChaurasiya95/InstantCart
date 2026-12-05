package in.swiggy.android.widget.deal.and.offer.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70101a;
    public final String b;

    public j(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f70101a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f70101a, jVar.f70101a) && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f70101a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("TabOfferTap(tabId=", this.f70101a, ", offerId=", this.b, ")");
    }
}
