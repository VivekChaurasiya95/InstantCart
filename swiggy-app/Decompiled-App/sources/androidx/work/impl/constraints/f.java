package androidx.work.impl.constraints;

import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12542a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f12543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f12544d;

    public f(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f12542a = z;
        this.b = z2;
        this.f12543c = z3;
        this.f12544d = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f12542a == fVar.f12542a && this.b == fVar.b && this.f12543c == fVar.f12543c && this.f12544d == fVar.f12544d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f12544d) + w.c(w.c(Boolean.hashCode(this.f12542a) * 31, 31, this.b), 31, this.f12543c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetworkState(isConnected=");
        sb.append(this.f12542a);
        sb.append(", isValidated=");
        sb.append(this.b);
        sb.append(", isMetered=");
        sb.append(this.f12543c);
        sb.append(", isNotRoaming=");
        return androidx.camera.camera2.internal.l.x(sb, this.f12544d, ')');
    }
}
