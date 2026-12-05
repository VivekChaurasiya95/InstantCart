package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class k3 {

    @NotNull
    public static final j3 Companion = new j3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26208a;

    public /* synthetic */ k3(int i2) {
        this.f26208a = i2;
    }

    public static String a(int i2) {
        return androidx.camera.camera2.internal.l.j(i2, "LineOrientation(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k3) {
            return this.f26208a == ((k3) obj).f26208a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26208a);
    }

    public final String toString() {
        return a(this.f26208a);
    }
}
