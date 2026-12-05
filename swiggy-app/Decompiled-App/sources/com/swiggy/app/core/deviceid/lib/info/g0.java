package com.swiggy.app.core.deviceid.lib.info;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class g0 {

    @NotNull
    public static final f0 Companion = new f0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final KSerializer[] f26406e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26407a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f26408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f26409d;

    static {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        f26406e = new KSerializer[]{null, null, new kotlinx.serialization.internal.r0(z1Var, z1Var), new kotlinx.serialization.internal.e(b0.f26387a, 0)};
    }

    public /* synthetic */ g0(int i2, String str, Integer num, Map map, List list) {
        if (12 != (i2 & 12)) {
            kotlinx.serialization.internal.a2.b(i2, 12, e0.f26401a.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.f26407a = null;
        } else {
            this.f26407a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        this.f26408c = map;
        this.f26409d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.e(this.f26407a, g0Var.f26407a) && Intrinsics.e(this.b, g0Var.b) && Intrinsics.e(this.f26408c, g0Var.f26408c) && Intrinsics.e(this.f26409d, g0Var.f26409d);
    }

    public final int hashCode() {
        String str = this.f26407a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        return this.f26409d.hashCode() + androidx.activity.a.d(this.f26408c, (iHashCode + (num != null ? num.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbM = com.appsflyer.internal.k.m("CpuInfo(abiType=", this.f26407a, ", coreCount=", ", commonInfo=", this.b);
        sbM.append(this.f26408c);
        sbM.append(", cpuList=");
        sbM.append(this.f26409d);
        sbM.append(")");
        return sbM.toString();
    }

    public g0(String str, Integer num, Map map, List list) {
        list.getClass();
        this.f26407a = str;
        this.b = num;
        this.f26408c = map;
        this.f26409d = list;
    }
}
