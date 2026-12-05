package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f82559a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f82561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f82562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Float f82563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f82564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f82565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextColor f82566i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f82567j;

    public h(int i2, int i3, String str, Float f2, Float f3, Float f4, String str2, String str3, TextColor textColor, boolean z) {
        this.f82559a = i2;
        this.b = i3;
        this.f82560c = str;
        this.f82561d = f2;
        this.f82562e = f3;
        this.f82563f = f4;
        this.f82564g = str2;
        this.f82565h = str3;
        this.f82566i = textColor;
        this.f82567j = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f82559a == hVar.f82559a && this.b == hVar.b && Intrinsics.e(this.f82560c, hVar.f82560c) && Intrinsics.e(this.f82561d, hVar.f82561d) && Intrinsics.e(this.f82562e, hVar.f82562e) && Intrinsics.e(this.f82563f, hVar.f82563f) && Intrinsics.e(this.f82564g, hVar.f82564g) && Intrinsics.e(this.f82565h, hVar.f82565h) && this.f82566i == hVar.f82566i && this.f82567j == hVar.f82567j;
    }

    public final int hashCode() {
        int iB = l.b(this.b, Integer.hashCode(this.f82559a) * 31, 31);
        String str = this.f82560c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Float f2 = this.f82561d;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f82562e;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.f82563f;
        int iHashCode4 = (iHashCode3 + (f4 == null ? 0 : f4.hashCode())) * 31;
        String str2 = this.f82564g;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f82565h;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TextColor textColor = this.f82566i;
        return Boolean.hashCode(this.f82567j) + ((iHashCode6 + (textColor != null ? textColor.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("TicketIdCtx(slotId=", ", availableInventoryCount=", this.f82559a, this.b, ", title=");
        sbU.append(this.f82560c);
        sbU.append(", bookingPrice=");
        sbU.append(this.f82561d);
        sbU.append(", flashBookingPrice=");
        sbU.append(this.f82562e);
        sbU.append(", discountPercentage=");
        sbU.append(this.f82563f);
        sbU.append(", displayFee=");
        androidx.compose.ui.unit.a.z(sbU, this.f82564g, ", offerSubText=", this.f82565h, ", offerSubTextColor=");
        sbU.append(this.f82566i);
        sbU.append(", showSeat=");
        sbU.append(this.f82567j);
        sbU.append(")");
        return sbU.toString();
    }
}
