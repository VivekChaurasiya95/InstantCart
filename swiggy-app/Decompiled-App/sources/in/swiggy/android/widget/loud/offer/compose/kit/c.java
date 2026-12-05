package in.swiggy.android.widget.loud.offer.compose.kit;

import defpackage.w;
import in.swiggy.android.widget.compose.kit.i;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f74831a;

    public c(String str) {
        this.f74831a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f74831a.equals(((c) obj).f74831a);
    }

    public final int hashCode() {
        return this.f74831a.hashCode();
    }

    public final String toString() {
        return w.D("LoudOfferExpiredHostEvent(restaurantId=", this.f74831a, ")");
    }
}
