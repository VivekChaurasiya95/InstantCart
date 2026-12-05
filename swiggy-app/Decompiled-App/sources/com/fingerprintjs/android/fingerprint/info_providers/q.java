package com.fingerprintjs.android.fingerprint.info_providers;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16451a;
    public final ArrayList b;

    public q(String str, ArrayList arrayList) {
        this.f16451a = str;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f16451a.equals(qVar.f16451a) && this.b.equals(qVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f16451a.hashCode() * 31);
    }

    public final String toString() {
        return "MediaCodecInfo(name=" + this.f16451a + ", capabilities=" + this.b + ')';
    }
}
