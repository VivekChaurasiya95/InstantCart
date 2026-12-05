package com.moengage.core.internal.model.logging;

import defpackage.w;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24347a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24348c;

    public /* synthetic */ c(boolean z, int i2, int i3, long j2) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, a.f24346a.getDescriptor());
            throw null;
        }
        this.f24347a = i3;
        this.b = z;
        this.f24348c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f24347a == cVar.f24347a && this.b == cVar.b && this.f24348c == cVar.f24348c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f24348c) + w.c(Integer.hashCode(this.f24347a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DebuggerLogConfig(logLevel=");
        sb.append(this.f24347a);
        sb.append(", isLoggingEnabled=");
        sb.append(this.b);
        sb.append(", expiryTime=");
        return androidx.activity.a.n(sb, this.f24348c, ')');
    }

    public c(long j2, int i2, boolean z) {
        this.f24347a = i2;
        this.b = z;
        this.f24348c = j2;
    }
}
