package com.google.android.exoplayer2.audio;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f16988e = new j(-1, -1, -1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16989a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f16991d;

    public j(int i2, int i3, int i4) {
        this.f16989a = i2;
        this.b = i3;
        this.f16990c = i4;
        this.f16991d = com.google.android.exoplayer2.util.x.B(i4) ? com.google.android.exoplayer2.util.x.u(i4, i3) : -1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(83);
        sb.append("AudioFormat[sampleRate=");
        sb.append(this.f16989a);
        sb.append(", channelCount=");
        sb.append(this.b);
        sb.append(", encoding=");
        sb.append(this.f16990c);
        sb.append(']');
        return sb.toString();
    }
}
