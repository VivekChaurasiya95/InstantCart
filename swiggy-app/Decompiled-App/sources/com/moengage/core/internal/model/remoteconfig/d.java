package com.moengage.core.internal.model.remoteconfig;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24443a;

    public d(boolean z) {
        this.f24443a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f24443a == ((d) obj).f24443a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24443a);
    }

    public final String toString() {
        return l.x(new StringBuilder("RemoteInAppConfig(isStatsEnabled="), this.f24443a, ')');
    }
}
