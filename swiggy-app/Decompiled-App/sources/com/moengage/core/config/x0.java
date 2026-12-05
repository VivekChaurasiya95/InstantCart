package com.moengage.core.config;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class x0 {

    @NotNull
    public static final w0 Companion = new w0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final KSerializer[] f23980c = {null, new kotlinx.serialization.internal.e(z1.f88597a, 1)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23981a;
    public final Set b;

    public /* synthetic */ x0(int i2, boolean z, Set set) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, v0.f23977a.getDescriptor());
            throw null;
        }
        this.f23981a = z;
        this.b = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.f23981a == x0Var.f23981a && Intrinsics.e(this.b, x0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f23981a) * 31);
    }

    public final String toString() {
        return "ScreenNameTrackingConfig(isPackageFilteringEnabled=" + this.f23981a + ", whitelistedPackages=" + this.b + ')';
    }

    public x0(Set set, boolean z) {
        set.getClass();
        this.f23981a = z;
        this.b = set;
    }
}
