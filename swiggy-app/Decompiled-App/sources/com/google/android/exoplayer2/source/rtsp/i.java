package com.google.android.exoplayer2.source.rtsp;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f18743g = new byte[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f18744a;
    public final byte b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18747e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f18748f;

    public i(h hVar) {
        this.f18744a = hVar.f18738a;
        this.b = hVar.b;
        this.f18745c = hVar.f18739c;
        this.f18746d = hVar.f18740d;
        this.f18747e = hVar.f18741e;
        this.f18748f = hVar.f18742f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.b == iVar.b && this.f18745c == iVar.f18745c && this.f18744a == iVar.f18744a && this.f18746d == iVar.f18746d && this.f18747e == iVar.f18747e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = (((((527 + this.b) * 31) + this.f18745c) * 31) + (this.f18744a ? 1 : 0)) * 31;
        long j2 = this.f18746d;
        return ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f18747e;
    }

    public final String toString() {
        Object[] objArr = {Byte.valueOf(this.b), Integer.valueOf(this.f18745c), Long.valueOf(this.f18746d), Integer.valueOf(this.f18747e), Boolean.valueOf(this.f18744a)};
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        return String.format(Locale.US, "RtpPacket(payloadType=%d, seq=%d, timestamp=%d, ssrc=%x, marker=%b)", objArr);
    }
}
