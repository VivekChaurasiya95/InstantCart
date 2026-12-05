package com.swiggy.app.core.deviceid.lib.info;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class d0 {

    @NotNull
    public static final c0 Companion = new c0();
    public static final KSerializer[] b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f26399a;

    static {
        kotlinx.serialization.internal.z1 z1Var = kotlinx.serialization.internal.z1.f88597a;
        b = new KSerializer[]{new kotlinx.serialization.internal.r0(z1Var, z1Var)};
    }

    public /* synthetic */ d0(int i2, Map map) {
        if (1 == (i2 & 1)) {
            this.f26399a = map;
        } else {
            kotlinx.serialization.internal.a2.b(i2, 1, b0.f26387a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && Intrinsics.e(this.f26399a, ((d0) obj).f26399a);
    }

    public final int hashCode() {
        return this.f26399a.hashCode();
    }

    public final String toString() {
        return "Cpu(info=" + this.f26399a + ")";
    }

    public d0(Map map) {
        map.getClass();
        this.f26399a = map;
    }
}
