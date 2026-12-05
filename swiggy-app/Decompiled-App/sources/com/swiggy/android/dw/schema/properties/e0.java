package com.swiggy.android.dw.schema.properties;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class e0 {

    @NotNull
    public static final d0 Companion = new d0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26152a;

    public /* synthetic */ e0(int i2) {
        this.f26152a = i2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e0) {
            return this.f26152a == ((e0) obj).f26152a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f26152a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.j(this.f26152a, "BehaviourFlag(value=", ")");
    }
}
