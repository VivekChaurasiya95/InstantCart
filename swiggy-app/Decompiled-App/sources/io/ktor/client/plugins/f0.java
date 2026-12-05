package io.ktor.client.plugins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Long f86009a;
    public final Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f86010c;

    static {
        kotlin.jvm.internal.q.a(f0.class);
        try {
            kotlin.jvm.internal.q.c(f0.class);
        } catch (Throwable unused) {
        }
        if (StringsKt.T("TimeoutConfiguration")) {
            com.google.gson.internal.c.t("Name can't be blank");
        }
    }

    public f0() {
        this.f86009a = 0L;
        this.b = 0L;
        this.f86010c = 0L;
        this.f86009a = null;
        this.b = null;
        this.f86010c = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f0.class != obj.getClass()) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Intrinsics.e(this.f86009a, f0Var.f86009a) && Intrinsics.e(this.b, f0Var.b) && Intrinsics.e(this.f86010c, f0Var.f86010c);
    }

    public final int hashCode() {
        Long l2 = this.f86009a;
        int iHashCode = (l2 != null ? Long.hashCode(l2.longValue()) : 0) * 31;
        Long l3 = this.b;
        int iHashCode2 = (iHashCode + (l3 != null ? Long.hashCode(l3.longValue()) : 0)) * 31;
        Long l4 = this.f86010c;
        return iHashCode2 + (l4 != null ? Long.hashCode(l4.longValue()) : 0);
    }
}
