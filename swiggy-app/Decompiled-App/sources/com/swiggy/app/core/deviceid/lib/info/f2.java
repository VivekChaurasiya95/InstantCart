package com.swiggy.app.core.deviceid.lib.info;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f2 {

    @NotNull
    public static final e2 Companion = new e2();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KSerializer[] f26404c = {null, new kotlinx.serialization.internal.e(a2.f26386a, 0)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f26405a;
    public final List b;

    public /* synthetic */ f2(int i2, Boolean bool, List list) {
        if (2 != (i2 & 2)) {
            kotlinx.serialization.internal.a2.b(i2, 2, d2.f26400a.getDescriptor());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.f26405a = null;
        } else {
            this.f26405a = bool;
        }
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        return Intrinsics.e(this.f26405a, f2Var.f26405a) && Intrinsics.e(this.b, f2Var.b);
    }

    public final int hashCode() {
        Boolean bool = this.f26405a;
        return this.b.hashCode() + ((bool == null ? 0 : bool.hashCode()) * 31);
    }

    public final String toString() {
        return "SensorsInfo(hasProximitySensor=" + this.f26405a + ", sensorList=" + this.b + ")";
    }

    public f2(Boolean bool, List list) {
        list.getClass();
        this.f26405a = bool;
        this.b = list;
    }
}
