package com.fingerprintjs.android.fingerprint.info_providers;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16443a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16444c;

    public c(String str, String str2, String str3) {
        str.getClass();
        str3.getClass();
        this.f16443a = str;
        this.b = str2;
        this.f16444c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f16443a, cVar.f16443a) && this.b.equals(cVar.b) && Intrinsics.e(this.f16444c, cVar.f16444c);
    }

    public final int hashCode() {
        return this.f16444c.hashCode() + defpackage.w.b(this.f16443a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraInfo(cameraName=");
        sb.append(this.f16443a);
        sb.append(", cameraType=");
        sb.append(this.b);
        sb.append(", cameraOrientation=");
        return androidx.camera.camera2.internal.l.t(sb, this.f16444c, ')');
    }
}
