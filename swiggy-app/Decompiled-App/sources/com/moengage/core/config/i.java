package com.moengage.core.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23947a;

    public /* synthetic */ i(int i2, String str) {
        if (1 == (i2 & 1)) {
            this.f23947a = str;
        } else {
            a2.b(i2, 1, g.f23939a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Intrinsics.e(this.f23947a, ((i) obj).f23947a);
    }

    public final int hashCode() {
        return this.f23947a.hashCode();
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.t(new StringBuilder("DomainConfig(customBaseDomain="), this.f23947a, ')');
    }

    public i(String str) {
        this.f23947a = str;
    }
}
