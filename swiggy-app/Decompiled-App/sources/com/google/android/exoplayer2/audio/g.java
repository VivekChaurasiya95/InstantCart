package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f16972g = new g(0, 0, 1, 1, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16973a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AudioAttributes f16977f;

    public g(int i2, int i3, int i4, int i5, int i6) {
        this.f16973a = i2;
        this.b = i3;
        this.f16974c = i4;
        this.f16975d = i5;
        this.f16976e = i6;
    }

    public final AudioAttributes a() {
        if (this.f16977f == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f16973a).setFlags(this.b).setUsage(this.f16974c);
            int i2 = com.google.android.exoplayer2.util.x.f19759a;
            if (i2 >= 29) {
                e.a(usage, this.f16975d);
            }
            if (i2 >= 32) {
                f.a(usage, this.f16976e);
            }
            this.f16977f = usage.build();
        }
        return this.f16977f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g.class == obj.getClass()) {
            g gVar = (g) obj;
            if (this.f16973a == gVar.f16973a && this.b == gVar.b && this.f16974c == gVar.f16974c && this.f16975d == gVar.f16975d && this.f16976e == gVar.f16976e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((527 + this.f16973a) * 31) + this.b) * 31) + this.f16974c) * 31) + this.f16975d) * 31) + this.f16976e;
    }
}
