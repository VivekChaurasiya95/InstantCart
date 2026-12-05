package com.swiggy.app.core.deviceid.lib.info;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class m0 {

    @NotNull
    public static final l0 Companion = new l0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final KSerializer[] f26451d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26452a;
    public final Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f26453c;

    static {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        f26451d = new KSerializer[]{null, null, new kotlinx.serialization.internal.r0(z1Var, z1Var)};
    }

    public /* synthetic */ m0(int i2, String str, Boolean bool, Map map) {
        if (4 != (i2 & 4)) {
            kotlinx.serialization.internal.a2.b(i2, 4, k0.f26436a.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.f26452a = null;
        } else {
            this.f26452a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
        this.f26453c = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Intrinsics.e(this.f26452a, m0Var.f26452a) && Intrinsics.e(this.b, m0Var.b) && Intrinsics.e(this.f26453c, m0Var.f26453c);
    }

    public final int hashCode() {
        String str = this.f26452a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.b;
        return this.f26453c.hashCode() + ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceSecurityInfo(encryptionStatus=");
        sb.append(this.f26452a);
        sb.append(", isPinEnabled=");
        sb.append(this.b);
        sb.append(", securityProviders=");
        return androidx.appcompat.widget.a1.n(sb, this.f26453c, ")");
    }

    public m0(String str, Boolean bool, Map map) {
        this.f26452a = str;
        this.b = bool;
        this.f26453c = map;
    }
}
