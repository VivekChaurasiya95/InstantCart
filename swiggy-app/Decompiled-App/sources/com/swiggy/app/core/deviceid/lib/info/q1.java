package com.swiggy.app.core.deviceid.lib.info;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class q1 {

    @NotNull
    public static final p1 Companion = new p1();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final KSerializer[] f26469h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f26470a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f26471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f26472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f26473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r2 f26474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final u f26475g;

    static {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        f26469h = new KSerializer[]{new kotlinx.serialization.internal.e(z1Var, 0), new kotlinx.serialization.internal.e(z1Var, 0), null, null, null, null, null};
    }

    public /* synthetic */ q1(int i2, List list, List list2, Boolean bool, Boolean bool2, String str, r2 r2Var, u uVar) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, o1.f26462a.getDescriptor());
            throw null;
        }
        this.f26470a = list;
        this.b = list2;
        if ((i2 & 4) == 0) {
            this.f26471c = null;
        } else {
            this.f26471c = bool;
        }
        if ((i2 & 8) == 0) {
            this.f26472d = null;
        } else {
            this.f26472d = bool2;
        }
        if ((i2 & 16) == 0) {
            this.f26473e = null;
        } else {
            this.f26473e = str;
        }
        if ((i2 & 32) == 0) {
            this.f26474f = null;
        } else {
            this.f26474f = r2Var;
        }
        if ((i2 & 64) == 0) {
            this.f26475g = null;
        } else {
            this.f26475g = uVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return Intrinsics.e(this.f26470a, q1Var.f26470a) && Intrinsics.e(this.b, q1Var.b) && Intrinsics.e(this.f26471c, q1Var.f26471c) && Intrinsics.e(this.f26472d, q1Var.f26472d) && Intrinsics.e(this.f26473e, q1Var.f26473e) && Intrinsics.e(this.f26474f, q1Var.f26474f) && Intrinsics.e(this.f26475g, q1Var.f26475g);
    }

    public final int hashCode() {
        int iD = androidx.camera.camera2.internal.l.d(this.f26470a.hashCode() * 31, 31, this.b);
        Boolean bool = this.f26471c;
        int iHashCode = (iD + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.f26472d;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.f26473e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        r2 r2Var = this.f26474f;
        int iHashCode4 = (iHashCode3 + (r2Var == null ? 0 : r2Var.hashCode())) * 31;
        u uVar = this.f26475g;
        return iHashCode4 + (uVar != null ? uVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbN = com.appsflyer.internal.k.n(this.f26470a, this.b, "NetworkInfo(iPV4=", ", iPV6=", ", isVpnConnected=");
        androidx.appcompat.widget.a1.z(sbN, this.f26471c, ", isPrivateDnsActive=", this.f26472d, ", privateDnsServerName=");
        sbN.append(this.f26473e);
        sbN.append(", wifiInfo=");
        sbN.append(this.f26474f);
        sbN.append(", carrierInfo=");
        sbN.append(this.f26475g);
        sbN.append(")");
        return sbN.toString();
    }

    public q1(List list, List list2, Boolean bool, Boolean bool2, String str, r2 r2Var, u uVar) {
        list.getClass();
        list2.getClass();
        this.f26470a = list;
        this.b = list2;
        this.f26471c = bool;
        this.f26472d = bool2;
        this.f26473e = str;
        this.f26474f = r2Var;
        this.f26475g = uVar;
    }
}
