package com.moengage.core.config;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class l {

    @NotNull
    public static final k Companion = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23958a;

    public /* synthetic */ l(int i2, boolean z) {
        if (1 == (i2 & 1)) {
            this.f23958a = z;
        } else {
            a2.b(i2, 1, j.f23955a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.f23958a == ((l) obj).f23958a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23958a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.x(new StringBuilder("FcmConfig(isRegistrationEnabled="), this.f23958a, ')');
    }

    public l(boolean z) {
        this.f23958a = z;
    }
}
