package in.swiggy.dls.componentkit.deals.datamodels;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80866a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f80867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget_item_booking_card.b f80868d;

    public g(String str, String str2, boolean z, in.swiggy.android.widget_item_booking_card.b bVar) {
        str.getClass();
        this.f80866a = str;
        this.b = str2;
        this.f80867c = z;
        this.f80868d = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            return Intrinsics.e(this.f80866a, gVar.f80866a) && this.b.equals(gVar.b) && this.f80867c == gVar.f80867c && this.f80868d == gVar.f80868d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f80868d.hashCode() + w.c(w.b(this.f80866a.hashCode() * 31, 31, this.b), 31, this.f80867c);
    }

    public final String toString() {
        StringBuilder sbW = w.w("VenueDetails(venue=", this.f80866a, ", address=", this.b, ", hasPhoneNumber=");
        sbW.append(this.f80867c);
        sbW.append(", onCallIconClicked=");
        sbW.append(this.f80868d);
        sbW.append(")");
        return sbW.toString();
    }
}
