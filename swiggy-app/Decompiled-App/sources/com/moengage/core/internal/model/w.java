package com.moengage.core.internal.model;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class w {

    @NotNull
    public static final v Companion = new v();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24468a;

    public /* synthetic */ w(int i2, boolean z) {
        if (1 == (i2 & 1)) {
            this.f24468a = z;
        } else {
            a2.b(i2, 1, u.f24467a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && this.f24468a == ((w) obj).f24468a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24468a);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.x(new StringBuilder("SdkStatus(isEnabled="), this.f24468a, ')');
    }

    public w(boolean z) {
        this.f24468a = z;
    }
}
