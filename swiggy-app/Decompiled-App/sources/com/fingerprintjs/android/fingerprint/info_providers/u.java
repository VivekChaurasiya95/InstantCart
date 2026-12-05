package com.fingerprintjs.android.fingerprint.info_providers;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16453a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f16455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f16456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f16457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f16458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f16459h;

    public u(String str, String str2, int i2, long j2, long j3, String str3, String str4, int i3) {
        this.f16453a = str;
        this.b = str2;
        this.f16454c = i2;
        this.f16455d = j2;
        this.f16456e = j3;
        this.f16457f = str3;
        this.f16458g = str4;
        this.f16459h = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f16453a.equals(uVar.f16453a) && this.b.equals(uVar.b) && this.f16454c == uVar.f16454c && this.f16455d == uVar.f16455d && this.f16456e == uVar.f16456e && this.f16457f.equals(uVar.f16457f) && this.f16458g.equals(uVar.f16458g) && this.f16459h == uVar.f16459h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f16459h) + defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.f16454c, defpackage.w.b(this.f16453a.hashCode() * 31, 31, this.b), 31), 31, this.f16455d), 31, this.f16456e), 31, this.f16457f), 31, this.f16458g);
    }

    public final String toString() {
        return this.f16453a;
    }
}
