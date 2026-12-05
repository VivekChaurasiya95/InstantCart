package com.moengage.core.config;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23934a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23935c;

    public /* synthetic */ f(int i2, boolean z, long j2, boolean z2) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, d.f23930a.getDescriptor());
            throw null;
        }
        this.f23934a = z;
        this.b = j2;
        this.f23935c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f23934a == fVar.f23934a && this.b == fVar.b && this.f23935c == fVar.f23935c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23935c) + androidx.camera.camera2.internal.l.c(Boolean.hashCode(this.f23934a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataSyncConfig(isPeriodicSyncEnabled=");
        sb.append(this.f23934a);
        sb.append(", periodicSyncInterval=");
        sb.append(this.b);
        sb.append(", isBackgroundSyncEnabled=");
        return androidx.camera.camera2.internal.l.x(sb, this.f23935c, ')');
    }

    public f(long j2, boolean z, boolean z2) {
        this.f23934a = z;
        this.b = j2;
        this.f23935c = z2;
    }
}
