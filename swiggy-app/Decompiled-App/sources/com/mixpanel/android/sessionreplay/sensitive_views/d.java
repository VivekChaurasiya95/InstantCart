package com.mixpanel.android.sessionreplay.sensitive_views;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f23736a;
    public final boolean b;

    public d(Set set, boolean z) {
        set.getClass();
        this.f23736a = set;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f23736a, dVar.f23736a) && this.b == dVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f23736a.hashCode() * 31);
    }

    public final String toString() {
        return "SubviewSummary(boundsSnapshot=" + this.f23736a + ", hasActiveTransition=" + this.b + ")";
    }
}
