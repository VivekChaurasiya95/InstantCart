package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class h5 {

    @NotNull
    public static final g5 Companion = new g5();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26177a;

    public /* synthetic */ h5(int i2) {
        this.f26177a = i2;
    }

    public static String a(int i2) {
        return androidx.camera.camera2.internal.l.j(i2, "StackOrientation(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h5) {
            return this.f26177a == ((h5) obj).f26177a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26177a);
    }

    public final String toString() {
        return a(this.f26177a);
    }
}
