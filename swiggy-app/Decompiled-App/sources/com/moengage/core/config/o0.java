package com.moengage.core.config;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class o0 {

    @NotNull
    public static final n0 Companion = new n0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f23964a;
    public i0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f23965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r0 f23966d;

    public o0(long j2, i0 i0Var, l lVar, r0 r0Var) {
        this.f23964a = j2;
        this.b = i0Var;
        this.f23965c = lVar;
        this.f23966d = r0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        return this.f23964a == o0Var.f23964a && Intrinsics.e(this.b, o0Var.b) && Intrinsics.e(this.f23965c, o0Var.f23965c) && Intrinsics.e(this.f23966d, o0Var.f23966d);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f23966d.f23970a) + defpackage.w.c((this.b.hashCode() + (Long.hashCode(this.f23964a) * 31)) * 31, 31, this.f23965c.f23958a);
    }

    public final String toString() {
        return "PushConfig(tokenRetryInterval=" + this.f23964a + ", meta=" + this.b + ", fcm=" + this.f23965c + ", pushKit=" + this.f23966d + ')';
    }
}
