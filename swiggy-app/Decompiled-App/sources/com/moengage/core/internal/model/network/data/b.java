package com.moengage.core.internal.model.network.data;

import com.moengage.core.internal.model.x;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24384a;
    public final x b;

    public b(boolean z, x xVar) {
        this.f24384a = z;
        this.b = xVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f24384a == bVar.f24384a && this.b.equals(bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f24384a) * 31);
    }

    public final String toString() {
        return "DeviceAddResponse(isSuccess=" + this.f24384a + ", tokenState=" + this.b + ')';
    }
}
