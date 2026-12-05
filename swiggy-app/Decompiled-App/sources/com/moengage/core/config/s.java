package com.moengage.core.config;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class s {

    @NotNull
    public static final r Companion = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23971a;
    public final boolean b;

    public /* synthetic */ s(int i2, int i3, boolean z) {
        this.f23971a = (i2 & 1) == 0 ? 3 : i3;
        if ((i2 & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f23971a == sVar.f23971a && this.b == sVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.f23971a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LogConfig(level=");
        sb.append(this.f23971a);
        sb.append(", isEnabledForReleaseBuild=");
        return androidx.camera.camera2.internal.l.x(sb, this.b, ')');
    }

    public s(int i2, boolean z) {
        this.f23971a = i2;
        this.b = z;
    }
}
