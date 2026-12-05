package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class b7 {

    @NotNull
    public static final a7 Companion = new a7();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26138a;

    public /* synthetic */ b7(int i2) {
        this.f26138a = i2;
    }

    public static String a(int i2) {
        return androidx.camera.camera2.internal.l.j(i2, "VideoScaleType(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b7) {
            return this.f26138a == ((b7) obj).f26138a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26138a);
    }

    public final String toString() {
        return a(this.f26138a);
    }
}
