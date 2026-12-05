package in.swiggy.android.dodineoutwidgets.models.bookingslots;

import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f46636a;
    public final Float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f46637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f46638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Float f46639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f46640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f46641g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Padding f46642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CornerRadius f46643i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f46644j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f46645k;

    public d(boolean z, Float f2, Float f3, Float f4, Float f5, String str, String str2, Padding padding, CornerRadius cornerRadius, j jVar, j jVar2) {
        this.f46636a = z;
        this.b = f2;
        this.f46637c = f3;
        this.f46638d = f4;
        this.f46639e = f5;
        this.f46640f = str;
        this.f46641g = str2;
        this.f46642h = padding;
        this.f46643i = cornerRadius;
        this.f46644j = jVar;
        this.f46645k = jVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f46636a == dVar.f46636a && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f46637c, dVar.f46637c) && Intrinsics.e(this.f46638d, dVar.f46638d) && Intrinsics.e(this.f46639e, dVar.f46639e) && this.f46640f.equals(dVar.f46640f) && this.f46641g.equals(dVar.f46641g) && Intrinsics.e(this.f46642h, dVar.f46642h) && Intrinsics.e(this.f46643i, dVar.f46643i) && Intrinsics.e(this.f46644j, dVar.f46644j) && Intrinsics.e(this.f46645k, dVar.f46645k);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f46636a) * 31;
        Float f2 = this.b;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f46637c;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.f46638d;
        int iHashCode4 = (iHashCode3 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.f46639e;
        int iB = w.b(w.b((iHashCode4 + (f5 == null ? 0 : f5.hashCode())) * 31, 31, this.f46640f), 31, this.f46641g);
        Padding padding = this.f46642h;
        int iHashCode5 = (iB + (padding == null ? 0 : padding.hashCode())) * 31;
        CornerRadius cornerRadius = this.f46643i;
        int iHashCode6 = (iHashCode5 + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        Function0 function0 = this.f46644j;
        int iHashCode7 = (iHashCode6 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0 function1 = this.f46645k;
        return iHashCode7 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DineoutBookingSlotsCTAUI(showIcon=");
        sb.append(this.f46636a);
        sb.append(", widthDp=");
        sb.append(this.b);
        sb.append(", heightDp=");
        sb.append(this.f46637c);
        sb.append(", iconWidthDp=");
        sb.append(this.f46638d);
        sb.append(", iconHeightDp=");
        sb.append(this.f46639e);
        sb.append(", iconColor=");
        sb.append(this.f46640f);
        sb.append(", backgroundColor=");
        sb.append(this.f46641g);
        sb.append(", padding=");
        sb.append(this.f46642h);
        sb.append(", cornerRadius=");
        sb.append(this.f46643i);
        sb.append(", onClick=");
        sb.append(this.f46644j);
        sb.append(", onImpression=");
        return x0.o(sb, this.f46645k, ")");
    }
}
