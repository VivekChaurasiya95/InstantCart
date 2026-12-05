package com.swiggy.app.core.deviceid.lib.info;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class l2 {

    @NotNull
    public static final k2 Companion = new k2();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final KSerializer[] f26445f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f26446a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f26447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f26448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f26449e;

    static {
        kotlinx.serialization.internal.e eVar = new kotlinx.serialization.internal.e(m2.f26454a, 0);
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        f26445f = new KSerializer[]{null, eVar, null, null, new kotlinx.serialization.internal.r0(z1Var, z1Var)};
    }

    public /* synthetic */ l2(int i2, Boolean bool, List list, Boolean bool2, Boolean bool3, Map map) {
        if (18 != (i2 & 18)) {
            kotlinx.serialization.internal.a2.b(i2, 18, j2.f26435a.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.f26446a = null;
        } else {
            this.f26446a = bool;
        }
        this.b = list;
        if ((i2 & 4) == 0) {
            this.f26447c = null;
        } else {
            this.f26447c = bool2;
        }
        if ((i2 & 8) == 0) {
            this.f26448d = null;
        } else {
            this.f26448d = bool3;
        }
        this.f26449e = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        return Intrinsics.e(this.f26446a, l2Var.f26446a) && Intrinsics.e(this.b, l2Var.b) && Intrinsics.e(this.f26447c, l2Var.f26447c) && Intrinsics.e(this.f26448d, l2Var.f26448d) && Intrinsics.e(this.f26449e, l2Var.f26449e);
    }

    public final int hashCode() {
        Boolean bool = this.f26446a;
        int iD = androidx.camera.camera2.internal.l.d((bool == null ? 0 : bool.hashCode()) * 31, 31, this.b);
        Boolean bool2 = this.f26447c;
        int iHashCode = (iD + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f26448d;
        return this.f26449e.hashCode() + ((iHashCode + (bool3 != null ? bool3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SystemInfo(isMuted=");
        sb.append(this.f26446a);
        sb.append(", volumeLevels=");
        sb.append(this.b);
        sb.append(", isEmulator=");
        androidx.appcompat.widget.a1.z(sb, this.f26447c, ", isRooted=", this.f26448d, ", systemProperties=");
        return androidx.appcompat.widget.a1.n(sb, this.f26449e, ")");
    }

    public l2(Boolean bool, ArrayList arrayList, Boolean bool2, Boolean bool3, Map map) {
        this.f26446a = bool;
        this.b = arrayList;
        this.f26447c = bool2;
        this.f26448d = bool3;
        this.f26449e = map;
    }
}
