package in.swiggy.dls.componentkit.restaurantlist.datamodels;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f81878a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f81879c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f81880d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RestaurantFreeDelCommsViewType f81881e;

    public i(int i2, int i3, int i4, boolean z, RestaurantFreeDelCommsViewType restaurantFreeDelCommsViewType) {
        restaurantFreeDelCommsViewType.getClass();
        this.f81878a = i2;
        this.b = i3;
        this.f81879c = i4;
        this.f81880d = z;
        this.f81881e = restaurantFreeDelCommsViewType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f81878a == iVar.f81878a && this.b == iVar.b && this.f81879c == iVar.f81879c && this.f81880d == iVar.f81880d && this.f81881e == iVar.f81881e;
    }

    public final int hashCode() {
        return this.f81881e.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f81879c, androidx.camera.camera2.internal.l.b(this.b, Integer.hashCode(this.f81878a) * 31, 31), 31), 31, this.f81880d);
    }

    public final String toString() {
        StringBuilder sbU = defpackage.w.u("RestaurantBrandingDetails(imageCardHeightWithLogo=", ", disabledImageCardHeight=", this.f81878a, this.b, ", imageCardHeightDefault=");
        com.swiggy.gandalf.widgets.v2.h.B(sbU, this.f81879c, ", forceHideAreaAndDistance=", this.f81880d, ", restaurantFreeDelCommsViewType=");
        sbU.append(this.f81881e);
        sbU.append(")");
        return sbU.toString();
    }
}
