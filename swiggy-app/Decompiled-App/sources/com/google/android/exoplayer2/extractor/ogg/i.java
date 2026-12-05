package com.google.android.exoplayer2.extractor.ogg;

import com.google.android.exoplayer2.extractor.l;
import com.google.android.exoplayer2.extractor.v;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i {
    public v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f17510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f17511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f17512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f17513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f17514g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17515h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17516i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f17518k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17519l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f17520m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f17509a = new e();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.google.net.cronet.okhttptransport.b f17517j = new com.google.net.cronet.okhttptransport.b();

    public void a(long j2) {
        this.f17514g = j2;
    }

    public abstract long b(com.bumptech.glide.util.a aVar);

    public abstract boolean c(com.bumptech.glide.util.a aVar, long j2, com.google.net.cronet.okhttptransport.b bVar);

    public void d(boolean z) {
        if (z) {
            this.f17517j = new com.google.net.cronet.okhttptransport.b();
            this.f17513f = 0L;
            this.f17515h = 0;
        } else {
            this.f17515h = 1;
        }
        this.f17512e = -1L;
        this.f17514g = 0L;
    }
}
