package com.moengage.core.config;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class u0 {

    @NotNull
    public static final t0 Companion = new t0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23976a;

    public /* synthetic */ u0(int i2, boolean z) {
        if (1 == (i2 & 1)) {
            this.f23976a = z;
        } else {
            a2.b(i2, 1, s0.f23972a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u0) && this.f23976a == ((u0) obj).f23976a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23976a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.x(new StringBuilder("RttConfig(isBackgroundSyncEnabled="), this.f23976a, ')');
    }

    public u0(boolean z) {
        this.f23976a = z;
    }
}
