package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class m2 {

    @NotNull
    public static final l2 Companion = new l2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26221a;

    public /* synthetic */ m2(int i2) {
        this.f26221a = i2;
    }

    public static String a(int i2) {
        return androidx.camera.camera2.internal.l.j(i2, "ImageScaleType(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m2) {
            return this.f26221a == ((m2) obj).f26221a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26221a);
    }

    public final String toString() {
        return a(this.f26221a);
    }
}
