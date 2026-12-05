package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.c2;

/* JADX INFO: loaded from: classes3.dex */
public final class w extends com.google.android.exoplayer2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c2 f18935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f18937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f18938g;

    public w(c2 c2Var, int i2) {
        super(new i1(i2));
        this.f18935d = c2Var;
        int iH = c2Var.h();
        this.f18936e = iH;
        this.f18937f = c2Var.o();
        this.f18938g = i2;
        if (iH > 0) {
            if (i2 <= Integer.MAX_VALUE / iH) {
                return;
            }
            defpackage.e.f("LoopingMediaSource contains too many periods");
            throw null;
        }
    }

    @Override // com.google.android.exoplayer2.c2
    public final int h() {
        return this.f18936e * this.f18938g;
    }

    @Override // com.google.android.exoplayer2.c2
    public final int o() {
        return this.f18937f * this.f18938g;
    }

    @Override // com.google.android.exoplayer2.a
    public final int q(Object obj) {
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.a
    public final int r(int i2) {
        return i2 / this.f18936e;
    }

    @Override // com.google.android.exoplayer2.a
    public final int s(int i2) {
        return i2 / this.f18937f;
    }

    @Override // com.google.android.exoplayer2.a
    public final Object t(int i2) {
        return Integer.valueOf(i2);
    }

    @Override // com.google.android.exoplayer2.a
    public final int u(int i2) {
        return i2 * this.f18936e;
    }

    @Override // com.google.android.exoplayer2.a
    public final int v(int i2) {
        return i2 * this.f18937f;
    }

    @Override // com.google.android.exoplayer2.a
    public final c2 x(int i2) {
        return this.f18935d;
    }
}
