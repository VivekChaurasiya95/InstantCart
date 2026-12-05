package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17881a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17882c;

    public l(int i2, int i3, int i4) {
        this.f17881a = i2;
        this.b = i3;
        this.f17882c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f17881a == lVar.f17881a && this.b == lVar.b && this.f17882c == lVar.f17882c;
    }

    public final int hashCode() {
        return ((((527 + this.f17881a) * 31) + this.b) * 31) + this.f17882c;
    }
}
