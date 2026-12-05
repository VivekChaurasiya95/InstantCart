package com.moengage.core.internal.model.remoteconfig;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24430a;
    public final Set b;

    public b(long j2, Set set) {
        set.getClass();
        this.f24430a = j2;
        this.b = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f24430a == bVar.f24430a && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.f24430a) * 31);
    }

    public final String toString() {
        return "RemoteAnalyticsConfig(sessionInActiveDuration=" + this.f24430a + ", sourceIdentifiers=" + this.b + ')';
    }
}
