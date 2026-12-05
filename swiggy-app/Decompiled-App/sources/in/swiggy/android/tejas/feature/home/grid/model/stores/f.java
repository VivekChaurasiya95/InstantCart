package in.swiggy.android.tejas.feature.home.grid.model.stores;

import androidx.camera.camera2.internal.l;
import com.swiggy.presentation.stores.v1.StoreServiceabilityInfo;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f {

    @NotNull
    private final String lastMileDistanceString;

    @NotNull
    private final StoreServiceabilityInfo.NonServiceableReason nonServiceableReason;

    @NotNull
    private final String serviceability;

    @NotNull
    private final String slaString;

    public f(String str, StoreServiceabilityInfo.NonServiceableReason nonServiceableReason, String str2, String str3) {
        str.getClass();
        nonServiceableReason.getClass();
        str2.getClass();
        str3.getClass();
        this.serviceability = str;
        this.nonServiceableReason = nonServiceableReason;
        this.lastMileDistanceString = str2;
        this.slaString = str3;
    }

    public final String a() {
        return this.lastMileDistanceString;
    }

    public final String b() {
        return this.slaString;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.serviceability, fVar.serviceability) && Intrinsics.e(this.nonServiceableReason, fVar.nonServiceableReason) && Intrinsics.e(this.lastMileDistanceString, fVar.lastMileDistanceString) && Intrinsics.e(this.slaString, fVar.slaString);
    }

    public final int hashCode() {
        return this.slaString.hashCode() + w.b((this.nonServiceableReason.hashCode() + (this.serviceability.hashCode() * 31)) * 31, 31, this.lastMileDistanceString);
    }

    public final String toString() {
        String str = this.serviceability;
        StoreServiceabilityInfo.NonServiceableReason nonServiceableReason = this.nonServiceableReason;
        String str2 = this.lastMileDistanceString;
        String str3 = this.slaString;
        StringBuilder sb = new StringBuilder("StoreServiceabilityInfo(serviceability=");
        sb.append(str);
        sb.append(", nonServiceableReason=");
        sb.append(nonServiceableReason);
        sb.append(", lastMileDistanceString=");
        return l.w(sb, str2, ", slaString=", str3, ")");
    }
}
