package com.moengage.core.internal.model.reports;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24456a;
    public final boolean b;

    public b(boolean z, boolean z2) {
        this.f24456a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f24456a == bVar.f24456a && this.b == bVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f24456a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReportAddMeta(shouldCloseConnectionAfterRequest=");
        sb.append(this.f24456a);
        sb.append(", shouldAuthenticateRequest=");
        return l.x(sb, this.b, ')');
    }
}
