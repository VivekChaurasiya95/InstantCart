package com.mixpanel.android.sessionreplay.models;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23678a;
    public final c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f23679c;

    public /* synthetic */ i(int i2, int i3, c0 c0Var, long j2) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, g.f23666a.getDescriptor());
            throw null;
        }
        this.f23678a = i3;
        this.b = c0Var;
        this.f23679c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f23678a == iVar.f23678a && Intrinsics.e(this.b, iVar.b) && this.f23679c == iVar.f23679c;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f23678a) * 31;
        c0 c0Var = this.b;
        return Long.hashCode(this.f23679c) + ((iHashCode + (c0Var == null ? 0 : c0Var.hashCode())) * 31);
    }

    public final String toString() {
        long j2 = this.f23679c;
        StringBuilder sb = new StringBuilder("SessionEvent(type=");
        sb.append(this.f23678a);
        sb.append(", data=");
        sb.append(this.b);
        sb.append(", timestamp=");
        return defpackage.w.i(j2, ")", sb);
    }

    public i(int i2, c0 c0Var, long j2) {
        this.f23678a = i2;
        this.b = c0Var;
        this.f23679c = j2;
    }
}
