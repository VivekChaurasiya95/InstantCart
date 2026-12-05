package in.swiggy.android.dodineoutwidgets.models.bookingslots;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Float f46624a;
    public final Float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Padding f46626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CornerRadius f46627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f46628f;

    public a(Float f2, Float f3, String str, Padding padding, CornerRadius cornerRadius, float f4) {
        str.getClass();
        this.f46624a = f2;
        this.b = f3;
        this.f46625c = str;
        this.f46626d = padding;
        this.f46627e = cornerRadius;
        this.f46628f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f46624a, aVar.f46624a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f46625c, aVar.f46625c) && Intrinsics.e(this.f46626d, aVar.f46626d) && Intrinsics.e(this.f46627e, aVar.f46627e) && Float.compare(this.f46628f, aVar.f46628f) == 0;
    }

    public final int hashCode() {
        Float f2 = this.f46624a;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        Float f3 = this.b;
        int iB = w.b((iHashCode + (f3 == null ? 0 : f3.hashCode())) * 31, 31, this.f46625c);
        Padding padding = this.f46626d;
        int iHashCode2 = (iB + (padding == null ? 0 : padding.hashCode())) * 31;
        CornerRadius cornerRadius = this.f46627e;
        return Float.hashCode(this.f46628f) + ((iHashCode2 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "DineoutBookingSlotStyleUI(widthDp=" + this.f46624a + ", heightDp=" + this.b + ", backgroundColor=" + this.f46625c + ", padding=" + this.f46626d + ", cornerRadius=" + this.f46627e + ", itemSpacingDp=" + this.f46628f + ")";
    }
}
