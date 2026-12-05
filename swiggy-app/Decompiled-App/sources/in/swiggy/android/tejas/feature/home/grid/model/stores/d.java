package in.swiggy.android.tejas.feature.home.grid.model.stores;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final String drugLicenseNumber;

    @NotNull
    private final String fssaiLicenseNumber;

    @NotNull
    private final String gstin;

    public d(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.fssaiLicenseNumber = str;
        this.drugLicenseNumber = str2;
        this.gstin = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.fssaiLicenseNumber, dVar.fssaiLicenseNumber) && Intrinsics.e(this.drugLicenseNumber, dVar.drugLicenseNumber) && Intrinsics.e(this.gstin, dVar.gstin);
    }

    public final int hashCode() {
        return this.gstin.hashCode() + w.b(this.fssaiLicenseNumber.hashCode() * 31, 31, this.drugLicenseNumber);
    }

    public final String toString() {
        String str = this.fssaiLicenseNumber;
        String str2 = this.drugLicenseNumber;
        return l.v(w.w("StoreDocument(fssaiLicenseNumber=", str, ", drugLicenseNumber=", str2, ", gstin="), this.gstin, ")");
    }
}
