package com.mixpanel.android.sessionreplay.models;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f23661a;
    public final boolean b;

    public e(boolean z, byte[] bArr) {
        this.f23661a = bArr;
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
        return this.f23661a.equals(eVar.f23661a) && this.b == eVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Arrays.hashCode(this.f23661a) * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("RawScreenshotEvent(data=", Arrays.toString(this.f23661a), ", isInitial=", this.b, ")");
    }
}
