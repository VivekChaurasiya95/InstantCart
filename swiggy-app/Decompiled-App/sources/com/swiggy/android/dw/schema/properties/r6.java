package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class r6 {

    @NotNull
    public static final q6 Companion = new q6();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26249a;

    public /* synthetic */ r6(int i2) {
        this.f26249a = i2;
    }

    public static String a(int i2) {
        return androidx.camera.camera2.internal.l.j(i2, "VerticalAlignment(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r6) {
            return this.f26249a == ((r6) obj).f26249a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26249a);
    }

    public final String toString() {
        return a(this.f26249a);
    }
}
