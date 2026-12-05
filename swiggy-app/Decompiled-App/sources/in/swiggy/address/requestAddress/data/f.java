package in.swiggy.address.requestAddress.data;

import defpackage.w;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.icon.compose.b f28397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ItemBackground f28398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f28399h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, String str2, String str3, in.swiggy.android.dls.icon.compose.b bVar, ItemBackground itemBackground, boolean z) {
        super("RequestSavedAddressItem");
        itemBackground.getClass();
        this.f28394c = str;
        this.f28395d = str2;
        this.f28396e = str3;
        this.f28397f = bVar;
        this.f28398g = itemBackground;
        this.f28399h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f28394c, fVar.f28394c) && Intrinsics.e(this.f28395d, fVar.f28395d) && Intrinsics.e(this.f28396e, fVar.f28396e) && Intrinsics.e(this.f28397f, fVar.f28397f) && this.f28398g == fVar.f28398g && this.f28399h == fVar.f28399h;
    }

    public final int hashCode() {
        String str = this.f28394c;
        return Boolean.hashCode(this.f28399h) + ((this.f28398g.hashCode() + ((this.f28397f.hashCode() + w.b(w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.f28395d), 31, this.f28396e)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("RequestSavedAddressItem(addressId=", this.f28394c, ", title=", this.f28395d, ", description=");
        sbW.append(this.f28396e);
        sbW.append(", icon=");
        sbW.append(this.f28397f);
        sbW.append(", itemBackground=");
        sbW.append(this.f28398g);
        sbW.append(", showDivider=");
        sbW.append(this.f28399h);
        sbW.append(")");
        return sbW.toString();
    }
}
