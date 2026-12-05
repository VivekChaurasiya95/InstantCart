package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26159a;

    public /* synthetic */ f(int i2) {
        this.f26159a = i2;
    }

    public static String a(int i2) {
        return androidx.camera.camera2.internal.l.j(i2, "Alignment(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f26159a == ((f) obj).f26159a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26159a);
    }

    public final String toString() {
        return a(this.f26159a);
    }
}
