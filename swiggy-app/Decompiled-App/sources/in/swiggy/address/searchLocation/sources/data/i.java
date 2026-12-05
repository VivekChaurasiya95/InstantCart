package in.swiggy.address.searchLocation.sources.data;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f28591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f28592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f28593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f28594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.address.searchLocation.sources.searchAddress.state.e f28595h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, String str2, String str3, String str4, b bVar, in.swiggy.address.searchLocation.sources.searchAddress.state.e eVar, int i2) {
        super("SearchLocationErrorItem");
        bVar = (i2 & 16) != 0 ? null : bVar;
        eVar = (i2 & 32) != 0 ? null : eVar;
        androidx.compose.ui.unit.a.u(str, str3, str4);
        this.f28590c = str;
        this.f28591d = str2;
        this.f28592e = str3;
        this.f28593f = str4;
        this.f28594g = bVar;
        this.f28595h = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f28590c, iVar.f28590c) && Intrinsics.e(this.f28591d, iVar.f28591d) && Intrinsics.e(this.f28592e, iVar.f28592e) && Intrinsics.e(this.f28593f, iVar.f28593f) && Intrinsics.e(this.f28594g, iVar.f28594g) && Intrinsics.e(this.f28595h, iVar.f28595h);
    }

    public final int hashCode() {
        int iB = (w.b(w.b(w.b(this.f28590c.hashCode() * 31, 31, this.f28591d), 31, this.f28592e), 31, this.f28593f) + (this.f28594g == null ? 0 : -1457391550)) * 31;
        in.swiggy.address.searchLocation.sources.searchAddress.state.e eVar = this.f28595h;
        return iB + (eVar != null ? eVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SearchLocationErrorItem(imageUrl=", this.f28590c, ", contentDescription=", this.f28591d, ", title=");
        androidx.compose.ui.unit.a.z(sbW, this.f28592e, ", subTitle=", this.f28593f, ", errorItemCta=");
        sbW.append(this.f28594g);
        sbW.append(", state=");
        sbW.append(this.f28595h);
        sbW.append(")");
        return sbW.toString();
    }
}
