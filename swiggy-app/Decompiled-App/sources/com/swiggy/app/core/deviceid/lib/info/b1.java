package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class b1 {

    @NotNull
    public static final a1 Companion = new a1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26388a;
    public final String b;

    public /* synthetic */ b1(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, z0.f26515a.getDescriptor());
            throw null;
        }
        this.f26388a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return Intrinsics.e(this.f26388a, b1Var.f26388a) && Intrinsics.e(this.b, b1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f26388a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("InputDevice(name=", this.f26388a, ", vendor=", this.b, ")");
    }

    public b1(String str, String str2) {
        str2.getClass();
        this.f26388a = str;
        this.b = str2;
    }
}
