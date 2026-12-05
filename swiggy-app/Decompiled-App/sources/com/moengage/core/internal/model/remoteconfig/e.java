package com.moengage.core.internal.model.remoteconfig;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24444a;
    public final boolean b;

    public e(int i2, boolean z) {
        this.f24444a = i2;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f24444a == eVar.f24444a && this.b == eVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.f24444a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoteLogConfig(logLevel=");
        sb.append(this.f24444a);
        sb.append(", isLoggingEnabled=");
        return l.x(sb, this.b, ')');
    }
}
