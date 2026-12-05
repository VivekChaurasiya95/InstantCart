package com.moengage.core.internal.model;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24469a;
    public final boolean b;

    public x(boolean z, boolean z2) {
        this.f24469a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f24469a == xVar.f24469a && this.b == xVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f24469a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TokenState(hasSentFcmToken=");
        sb.append(this.f24469a);
        sb.append(", hasSentSecondaryToken=");
        return androidx.camera.camera2.internal.l.x(sb, this.b, ')');
    }
}
