package in.swiggy.android.widget.deal.and.offer.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70100a;
    public final String b;

    public i(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f70100a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f70100a, iVar.f70100a) && Intrinsics.e(this.b, iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f70100a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("TabOfferImpression(tabId=", this.f70100a, ", offerId=", this.b, ")");
    }
}
