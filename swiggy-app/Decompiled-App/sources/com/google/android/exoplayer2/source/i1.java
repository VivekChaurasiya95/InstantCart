package com.google.android.exoplayer2.source;

/* JADX INFO: loaded from: classes3.dex */
public final class i1 implements j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18599a;

    public i1(int i2) {
        this.f18599a = i2;
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final j1 a(int i2, int i3) {
        return new i1((this.f18599a - i3) + i2);
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final int b(int i2) {
        int i3 = i2 - 1;
        if (i3 >= 0) {
            return i3;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final int c(int i2) {
        int i3 = i2 + 1;
        if (i3 < this.f18599a) {
            return i3;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final int d() {
        int i2 = this.f18599a;
        if (i2 > 0) {
            return i2 - 1;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final j1 e() {
        return new i1(0);
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final int f() {
        return this.f18599a > 0 ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final j1 g(int i2, int i3) {
        return new i1(this.f18599a + i3);
    }

    @Override // com.google.android.exoplayer2.source.j1
    public final int getLength() {
        return this.f18599a;
    }
}
