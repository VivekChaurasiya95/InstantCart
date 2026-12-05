package com.moengage.core.internal.model.remoteconfig;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f24451a;

    public h(long j2) {
        this.f24451a = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && this.f24451a == ((h) obj).f24451a;
    }

    public final int hashCode() {
        return Long.hashCode(this.f24451a);
    }

    public final String toString() {
        return androidx.activity.a.n(new StringBuilder("RemoteRttConfig(syncInterval="), this.f24451a, ')');
    }
}
