package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f46918a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CornerRadius f46920d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f46921e;

    public h(int i2, int i3, String str, CornerRadius cornerRadius, g gVar) {
        str.getClass();
        this.f46918a = i2;
        this.b = i3;
        this.f46919c = str;
        this.f46920d = cornerRadius;
        this.f46921e = gVar;
    }

    public static h a(h hVar, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i2 = hVar.f46918a;
        }
        String str = hVar.f46919c;
        CornerRadius cornerRadius = hVar.f46920d;
        g gVar = hVar.f46921e;
        str.getClass();
        return new h(i2, i3, str, cornerRadius, gVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f46918a == hVar.f46918a && this.b == hVar.b && Intrinsics.e(this.f46919c, hVar.f46919c) && Intrinsics.e(this.f46920d, hVar.f46920d) && Intrinsics.e(this.f46921e, hVar.f46921e);
    }

    public final int hashCode() {
        int iB = w.b(androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f46918a) * 31, 31), 31, this.f46919c);
        CornerRadius cornerRadius = this.f46920d;
        int iHashCode = (iB + (cornerRadius == null ? 0 : cornerRadius.hashCode())) * 31;
        g gVar = this.f46921e;
        return iHashCode + (gVar != null ? gVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = w.u("DineoutRestaurantCollectionResolvedStyle(widthPx=", ", heightPx=", this.f46918a, this.b, ", backgroundColor=");
        sbU.append(this.f46919c);
        sbU.append(", cornerRadius=");
        sbU.append(this.f46920d);
        sbU.append(", padding=");
        sbU.append(this.f46921e);
        sbU.append(")");
        return sbU.toString();
    }
}
