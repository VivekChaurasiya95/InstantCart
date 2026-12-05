package com.fingerprintjs.android.fingerprint.info_providers;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16450a;
    public final String b;

    public o(String str, String str2) {
        str2.getClass();
        this.f16450a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f16450a.equals(oVar.f16450a) && Intrinsics.e(this.b, oVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f16450a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InputDeviceData(name=");
        sb.append(this.f16450a);
        sb.append(", vendor=");
        return androidx.camera.camera2.internal.l.t(sb, this.b, ')');
    }
}
