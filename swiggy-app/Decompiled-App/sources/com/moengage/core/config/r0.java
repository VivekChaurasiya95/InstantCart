package com.moengage.core.config;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class r0 {

    @NotNull
    public static final q0 Companion = new q0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23970a;

    public /* synthetic */ r0(int i2, boolean z) {
        if (1 == (i2 & 1)) {
            this.f23970a = z;
        } else {
            a2.b(i2, 1, p0.f23968a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r0) && this.f23970a == ((r0) obj).f23970a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23970a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.x(new StringBuilder("PushKitConfig(isRegistrationEnabled="), this.f23970a, ')');
    }

    public r0(boolean z) {
        this.f23970a = z;
    }
}
