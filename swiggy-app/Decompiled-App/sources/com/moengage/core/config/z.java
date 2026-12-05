package com.moengage.core.config;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class z {

    @NotNull
    public static final y Companion = new y();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23983a;
    public final boolean b;

    public /* synthetic */ z(int i2, boolean z, boolean z2) {
        if (1 != (i2 & 1)) {
            a2.b(i2, 1, x.f23979a.getDescriptor());
            throw null;
        }
        this.f23983a = z;
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f23983a == zVar.f23983a && this.b == zVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f23983a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkAuthorizationConfig(isJwtEnabled=");
        sb.append(this.f23983a);
        sb.append(", shouldEnableForAllUsers=");
        return androidx.camera.camera2.internal.l.x(sb, this.b, ')');
    }

    public z(boolean z, boolean z2) {
        this.f23983a = z;
        this.b = z2;
    }
}
