package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class k1 {

    @NotNull
    public static final j1 Companion = new j1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1 f26437a;
    public final h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f26438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f26439d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f26440e;

    public /* synthetic */ k1(int i2, h1 h1Var, h1 h1Var2, Boolean bool, Boolean bool2, Boolean bool3) {
        if ((i2 & 1) == 0) {
            this.f26437a = null;
        } else {
            this.f26437a = h1Var;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = h1Var2;
        }
        if ((i2 & 4) == 0) {
            this.f26438c = null;
        } else {
            this.f26438c = bool;
        }
        if ((i2 & 8) == 0) {
            this.f26439d = null;
        } else {
            this.f26439d = bool2;
        }
        if ((i2 & 16) == 0) {
            this.f26440e = null;
        } else {
            this.f26440e = bool3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return Intrinsics.e(this.f26437a, k1Var.f26437a) && Intrinsics.e(this.b, k1Var.b) && Intrinsics.e(this.f26438c, k1Var.f26438c) && Intrinsics.e(this.f26439d, k1Var.f26439d) && Intrinsics.e(this.f26440e, k1Var.f26440e);
    }

    public final int hashCode() {
        h1 h1Var = this.f26437a;
        int iHashCode = (h1Var == null ? 0 : h1Var.hashCode()) * 31;
        h1 h1Var2 = this.b;
        int iHashCode2 = (iHashCode + (h1Var2 == null ? 0 : h1Var2.hashCode())) * 31;
        Boolean bool = this.f26438c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f26439d;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f26440e;
        return iHashCode4 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LocationInfo(currentLocation=");
        sb.append(this.f26437a);
        sb.append(", lastKnownLocation=");
        sb.append(this.b);
        sb.append(", isLocationEnabled=");
        androidx.appcompat.widget.a1.z(sb, this.f26438c, ", isLocationPermissionEnabled=", this.f26439d, ", isMockGPSEnabled=");
        return com.appsflyer.internal.k.j(sb, this.f26440e, ")");
    }

    public k1(h1 h1Var, h1 h1Var2, Boolean bool, Boolean bool2, Boolean bool3) {
        this.f26437a = h1Var;
        this.b = h1Var2;
        this.f26438c = bool;
        this.f26439d = bool2;
        this.f26440e = bool3;
    }
}
