package com.moengage.core.config;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class c0 {

    @NotNull
    public static final b0 Companion = new b0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23928a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23929c;

    public /* synthetic */ c0(int i2, String str, String str2, boolean z) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, a0.f23922a.getDescriptor());
            throw null;
        }
        this.f23928a = z;
        this.b = str;
        this.f23929c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f23928a == c0Var.f23928a && Intrinsics.e(this.b, c0Var.b) && Intrinsics.e(this.f23929c, c0Var.f23929c);
    }

    public final int hashCode() {
        return this.f23929c.hashCode() + defpackage.w.b(Boolean.hashCode(this.f23928a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkDataSecurityConfig(isEncryptionEnabled=");
        sb.append(this.f23928a);
        sb.append(", encryptionEncodedDebugKey=");
        sb.append(this.b);
        sb.append(", encryptionEncodedReleaseKey=");
        return androidx.camera.camera2.internal.l.t(sb, this.f23929c, ')');
    }

    public c0(boolean z, String str, String str2) {
        this.f23928a = z;
        this.b = str;
        this.f23929c = str2;
    }
}
