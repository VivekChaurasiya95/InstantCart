package in.swiggy.address.searchLocation.sources.data;

import android.location.Location;
import defpackage.w;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f28566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f28568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Location f28569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dls.icon.compose.b f28570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ItemBackground f28571i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f28572j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f28573k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f28574l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, boolean z, String str2, String str3, Location location, in.swiggy.android.dls.icon.compose.b bVar, ItemBackground itemBackground, boolean z2, a aVar, int i2) {
        super("SavedAddressItem");
        itemBackground.getClass();
        this.f28565c = str;
        this.f28566d = z;
        this.f28567e = str2;
        this.f28568f = str3;
        this.f28569g = location;
        this.f28570h = bVar;
        this.f28571i = itemBackground;
        this.f28572j = z2;
        this.f28573k = aVar;
        this.f28574l = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f28565c, fVar.f28565c) && this.f28566d == fVar.f28566d && Intrinsics.e(this.f28567e, fVar.f28567e) && Intrinsics.e(this.f28568f, fVar.f28568f) && Intrinsics.e(this.f28569g, fVar.f28569g) && Intrinsics.e(this.f28570h, fVar.f28570h) && this.f28571i == fVar.f28571i && this.f28572j == fVar.f28572j && Intrinsics.e(this.f28573k, fVar.f28573k) && this.f28574l == fVar.f28574l;
    }

    public final int hashCode() {
        String str = this.f28565c;
        int iB = w.b(w.b(w.c((str == null ? 0 : str.hashCode()) * 31, 31, this.f28566d), 31, this.f28567e), 31, this.f28568f);
        Location location = this.f28569g;
        return Integer.hashCode(this.f28574l) + ((this.f28573k.hashCode() + w.c((this.f28571i.hashCode() + ((this.f28570h.hashCode() + ((iB + (location != null ? location.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.f28572j)) * 31);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("SavedAddressItem(addressId=", this.f28565c, ", isSelected=", this.f28566d, ", title=");
        androidx.compose.ui.unit.a.z(sbR, this.f28567e, ", description=", this.f28568f, ", latLng=");
        sbR.append(this.f28569g);
        sbR.append(", icon=");
        sbR.append(this.f28570h);
        sbR.append(", itemBackground=");
        sbR.append(this.f28571i);
        sbR.append(", showDivider=");
        sbR.append(this.f28572j);
        sbR.append(", addressActions=");
        sbR.append(this.f28573k);
        sbR.append(", addressTag=");
        sbR.append(this.f28574l);
        sbR.append(")");
        return sbR.toString();
    }
}
