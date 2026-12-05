package in.swiggy.android.tejas.feature.user;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k {

    @NotNull
    private final String deviceManufacturer;

    @NotNull
    private final String deviceModelName;

    @NotNull
    private final String isSuper;
    private final boolean silentSession;

    public k(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        this.deviceManufacturer = str;
        this.deviceModelName = str2;
        this.silentSession = z;
        this.isSuper = "IS_SUPER,SUPER_DETAILS,SWIGGY_PAY";
    }

    public final String a() {
        return this.deviceManufacturer;
    }

    public final String b() {
        return this.deviceModelName;
    }

    public final boolean c() {
        return this.silentSession;
    }

    public final String d() {
        return this.isSuper;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.deviceManufacturer, kVar.deviceManufacturer) && Intrinsics.e(this.deviceModelName, kVar.deviceModelName) && this.silentSession == kVar.silentSession && Intrinsics.e(this.isSuper, kVar.isSuper);
    }

    public final int hashCode() {
        return this.isSuper.hashCode() + defpackage.w.c(defpackage.w.b(this.deviceManufacturer.hashCode() * 31, 31, this.deviceModelName), 31, this.silentSession);
    }

    public final String toString() {
        String str = this.deviceManufacturer;
        String str2 = this.deviceModelName;
        boolean z = this.silentSession;
        String str3 = this.isSuper;
        StringBuilder sbW = defpackage.w.w("RefreshProfileParams(deviceManufacturer=", str, ", deviceModelName=", str2, ", silentSession=");
        sbW.append(z);
        sbW.append(", isSuper=");
        sbW.append(str3);
        sbW.append(")");
        return sbW.toString();
    }
}
