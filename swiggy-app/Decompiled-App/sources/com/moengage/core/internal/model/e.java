package com.moengage.core.internal.model;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24337a;
    public final boolean b;

    public e(boolean z, boolean z2) {
        this.f24337a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f24337a == eVar.f24337a && this.b == eVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f24337a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceIdentifierPreference(isAndroidIdTrackingEnabled=");
        sb.append(this.f24337a);
        sb.append(", isAdIdTrackingEnabled=");
        return androidx.camera.camera2.internal.l.x(sb, this.b, ')');
    }
}
