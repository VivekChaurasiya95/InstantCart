package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class v4 {

    @NotNull
    public static final u4 Companion = new u4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26274a;

    public /* synthetic */ v4(int i2) {
        this.f26274a = i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v4) {
            return this.f26274a == ((v4) obj).f26274a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26274a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f26274a, "Platform(value=", ")");
    }
}
