package com.swiggy.app.core.deviceid.lib.info;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class c2 {

    @NotNull
    public static final b2 Companion = new b2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26397a;
    public final String b;

    public /* synthetic */ c2(int i2, String str, String str2) {
        if (3 != (i2 & 3)) {
            kotlinx.serialization.internal.a2.b(i2, 3, a2.f26386a.getDescriptor());
            throw null;
        }
        this.f26397a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c2)) {
            return false;
        }
        c2 c2Var = (c2) obj;
        return Intrinsics.e(this.f26397a, c2Var.f26397a) && Intrinsics.e(this.b, c2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f26397a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("Sensor(name=", this.f26397a, ", vendor=", this.b, ")");
    }

    public c2(String str, String str2) {
        this.f26397a = str;
        this.b = str2;
    }
}
