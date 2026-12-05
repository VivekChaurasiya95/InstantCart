package com.swiggy.android.dw.state;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26336a;
    public final z b;

    public j(String str, z zVar) {
        str.getClass();
        zVar.getClass();
        this.f26336a = str;
        this.b = zVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f26336a, jVar.f26336a) && Intrinsics.e(this.b, jVar.b);
    }

    public final int hashCode() {
        return this.b.f88705a.hashCode() + (this.f26336a.hashCode() * 31);
    }

    public final String toString() {
        return "WidgetState(id=" + this.f26336a + ", data=" + this.b + ")";
    }
}
