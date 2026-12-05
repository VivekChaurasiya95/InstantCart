package com.moengage.core.config;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class k1 {

    @NotNull
    public static final j1 Companion = new j1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23957a;

    public /* synthetic */ k1(int i2, boolean z) {
        if (1 == (i2 & 1)) {
            this.f23957a = z;
        } else {
            a2.b(i2, 1, i1.f23954a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k1) && this.f23957a == ((k1) obj).f23957a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23957a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.x(new StringBuilder("UserRegistrationConfig(isRegistrationEnabled="), this.f23957a, ')');
    }

    public k1(boolean z) {
        this.f23957a = z;
    }
}
