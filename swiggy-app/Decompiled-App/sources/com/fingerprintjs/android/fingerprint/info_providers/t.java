package com.fingerprintjs.android.fingerprint.info_providers;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16452a;

    public t(String str) {
        this.f16452a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && this.f16452a.equals(((t) obj).f16452a);
    }

    public final int hashCode() {
        return this.f16452a.hashCode();
    }

    public final String toString() {
        return this.f16452a;
    }
}
