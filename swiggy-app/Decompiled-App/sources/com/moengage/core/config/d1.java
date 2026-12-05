package com.moengage.core.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class d1 {

    @NotNull
    public static final c1 Companion = new c1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a1 f23932a;

    public /* synthetic */ d1(int i2, a1 a1Var) {
        if (1 == (i2 & 1)) {
            this.f23932a = a1Var;
        } else {
            a2.b(i2, 1, b1.f23924a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d1) && Intrinsics.e(this.f23932a, ((d1) obj).f23932a);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23932a.f23923a);
    }

    public final String toString() {
        return "StorageSecurityConfig(storageEncryptionConfig=" + this.f23932a + ')';
    }

    public d1(a1 a1Var) {
        this.f23932a = a1Var;
    }
}
