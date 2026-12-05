package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.ParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17380a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f17382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f17383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17387i;

    public c(com.bumptech.glide.util.a aVar, com.bumptech.glide.util.a aVar2, boolean z) throws ParserException {
        this.f17385g = aVar;
        this.f17384f = aVar2;
        this.f17383e = z;
        aVar2.A(12);
        this.f17380a = aVar2.t();
        aVar.A(12);
        this.f17387i = aVar.t();
        com.facebook.appevents.ml.g.q("first_chunk must be 1", aVar.d() == 1);
        this.b = -1;
    }

    public final boolean a() {
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 == this.f17380a) {
            return false;
        }
        boolean z = this.f17383e;
        com.bumptech.glide.util.a aVar = this.f17384f;
        this.f17382d = z ? aVar.u() : aVar.r();
        if (this.b == this.f17386h) {
            com.bumptech.glide.util.a aVar2 = this.f17385g;
            this.f17381c = aVar2.t();
            aVar2.B(4);
            int i3 = this.f17387i - 1;
            this.f17387i = i3;
            this.f17386h = i3 > 0 ? aVar2.t() - 1 : -1;
        }
        return true;
    }
}
