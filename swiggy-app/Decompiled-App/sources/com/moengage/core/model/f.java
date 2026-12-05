package com.moengage.core.model;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24613a;
    public final String b;

    public f(String str, String str2) {
        str.getClass();
        this.f24613a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f24613a, fVar.f24613a) && Intrinsics.e(this.b, fVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f24613a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlatformInfo(platformType=");
        sb.append(this.f24613a);
        sb.append(", osType=");
        return l.t(sb, this.b, ')');
    }
}
