package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class s1 {

    @NotNull
    public static final r1 Companion = new r1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26253a;

    public /* synthetic */ s1(int i2) {
        this.f26253a = i2;
    }

    public static String a(int i2) {
        return androidx.camera.camera2.internal.l.j(i2, "Elevation(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s1) {
            return this.f26253a == ((s1) obj).f26253a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26253a);
    }

    public final String toString() {
        return a(this.f26253a);
    }
}
