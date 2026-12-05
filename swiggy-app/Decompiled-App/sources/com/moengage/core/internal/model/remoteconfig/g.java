package com.moengage.core.internal.model.remoteconfig;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24450a;

    public g(boolean z) {
        this.f24450a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f24450a == ((g) obj).f24450a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24450a);
    }

    public final String toString() {
        return l.x(new StringBuilder("RemoteNetworkConfig(isGzipEnabled="), this.f24450a, ')');
    }
}
