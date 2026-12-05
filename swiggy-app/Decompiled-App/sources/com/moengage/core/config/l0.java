package com.moengage.core.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class l0 {

    @NotNull
    public static final k0 Companion = new k0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23959a;

    public /* synthetic */ l0(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.f23959a = str;
        } else {
            a2.b(i2, 1, j0.f23956a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && Intrinsics.e(this.f23959a, ((l0) obj).f23959a);
    }

    public final int hashCode() {
        return this.f23959a.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("ProjectConfig(projectId="), this.f23959a, ')');
    }

    public l0(String str) {
        this.f23959a = str;
    }
}
