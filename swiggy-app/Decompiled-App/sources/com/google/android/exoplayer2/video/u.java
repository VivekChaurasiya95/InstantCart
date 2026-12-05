package com.google.android.exoplayer2.video;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f19905e = new u(1.0f, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19906a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f19908d;

    public u(float f2, int i2, int i3, int i4) {
        this.f19906a = i2;
        this.b = i3;
        this.f19907c = i4;
        this.f19908d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (this.f19906a == uVar.f19906a && this.b == uVar.b && this.f19907c == uVar.f19907c && this.f19908d == uVar.f19908d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f19908d) + ((((((217 + this.f19906a) * 31) + this.b) * 31) + this.f19907c) * 31);
    }
}
