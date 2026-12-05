package com.moengage.core.config;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class f0 {

    @NotNull
    public static final e0 Companion = new e0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c0 f23936a;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f23937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f23938d;

    public f0(int i2, c0 c0Var, z zVar, boolean z, i iVar) {
        if ((i2 & 1) == 0) {
            c0.Companion.getClass();
            c0Var = new c0(false, "", "");
        }
        this.f23936a = c0Var;
        if ((i2 & 2) == 0) {
            z.Companion.getClass();
            this.b = new z(false, false);
        } else {
            this.b = zVar;
        }
        if ((i2 & 4) == 0) {
            this.f23937c = true;
        } else {
            this.f23937c = z;
        }
        if ((i2 & 8) != 0) {
            this.f23938d = iVar;
        } else {
            i.Companion.getClass();
            this.f23938d = new i("");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Intrinsics.e(this.f23936a, f0Var.f23936a) && Intrinsics.e(this.b, f0Var.b) && this.f23937c == f0Var.f23937c && Intrinsics.e(this.f23938d, f0Var.f23938d);
    }

    public final int hashCode() {
        return this.f23938d.f23947a.hashCode() + defpackage.w.c((this.b.hashCode() + (this.f23936a.hashCode() * 31)) * 31, 31, this.f23937c);
    }

    public final String toString() {
        return "NetworkRequestConfig(networkDataSecurityConfig=" + this.f23936a + ", networkAuthorizationConfig=" + this.b + ", shouldCacheConnection=" + this.f23937c + ", domainConfig=" + this.f23938d + ')';
    }

    public f0(c0 c0Var, z zVar, boolean z, i iVar) {
        this.f23936a = c0Var;
        this.b = zVar;
        this.f23937c = z;
        this.f23938d = iVar;
    }
}
