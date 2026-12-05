package com.moengage.core.internal.model.remoteconfig;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24429a;
    public final long b;

    public a(long j2, boolean z) {
        this.f24429a = z;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f24429a == aVar.f24429a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Boolean.hashCode(this.f24429a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CrashTrackerConfig(status=");
        sb.append(this.f24429a);
        sb.append(", cacheDuration=");
        return androidx.activity.a.n(sb, this.b, ')');
    }
}
