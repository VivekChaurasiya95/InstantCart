package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class o2 {

    @NotNull
    public static final n2 Companion = new n2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26463a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f26464c;

    public /* synthetic */ o2(int i2, int i3, int i4, String str) {
        if (7 != (i2 & 7)) {
            kotlinx.serialization.internal.a2.b(i2, 7, m2.f26454a.getDescriptor());
            throw null;
        }
        this.f26463a = str;
        this.b = i3;
        this.f26464c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o2)) {
            return false;
        }
        o2 o2Var = (o2) obj;
        return Intrinsics.e(this.f26463a, o2Var.f26463a) && this.b == o2Var.b && this.f26464c == o2Var.f26464c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26464c) + androidx.camera.camera2.internal.l.b(this.b, this.f26463a.hashCode() * 31, 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(androidx.activity.a.r(this.b, "VolumeLevel(stream=", this.f26463a, ", level=", ", maxLevel="), this.f26464c, ")");
    }

    public o2(String str, int i2, int i3) {
        str.getClass();
        this.f26463a = str;
        this.b = i2;
        this.f26464c = i3;
    }
}
