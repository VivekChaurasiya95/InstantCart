package com.payu.crashlogger.request;

import android.os.Build;
import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25116a;
    public final String b;

    public e(String str, String str2) {
        Build.FINGERPRINT.getClass();
        str2.getClass();
        this.f25116a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        String str = Build.FINGERPRINT;
        return Intrinsics.e(str, str) && this.f25116a.equals(eVar.f25116a) && Intrinsics.e(this.b, eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((this.f25116a.hashCode() + (Build.FINGERPRINT.hashCode() * 31)) * 31) + 803262031) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Os(build=");
        sb.append(Build.FINGERPRINT);
        sb.append(", kernel_version=");
        sb.append(this.f25116a);
        sb.append(", name=Android, version=");
        return l.t(sb, this.b, ')');
    }
}
