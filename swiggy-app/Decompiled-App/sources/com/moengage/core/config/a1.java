package com.moengage.core.config;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class a1 {

    @NotNull
    public static final z0 Companion = new z0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23923a;

    public /* synthetic */ a1(int i2, boolean z) {
        if (1 == (i2 & 1)) {
            this.f23923a = z;
        } else {
            a2.b(i2, 1, y0.f23982a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a1) && this.f23923a == ((a1) obj).f23923a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23923a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.x(new StringBuilder("StorageEncryptionConfig(isEncryptionEnabled="), this.f23923a, ')');
    }

    public a1(boolean z) {
        this.f23923a = z;
    }
}
