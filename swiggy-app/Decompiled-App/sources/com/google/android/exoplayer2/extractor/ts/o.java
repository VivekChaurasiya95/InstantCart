package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.extractor.v f17661a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17662c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.google.android.exoplayer2.extractor.x f17665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f17666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17667h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17668i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f17669j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f17671l;
    public long p;
    public long q;
    public boolean r;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray f17663d = new SparseArray();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f17664e = new SparseArray();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public n f17672m = new n();
    public n n = new n();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f17670k = false;
    public boolean o = false;

    public o(com.google.android.exoplayer2.extractor.v vVar, boolean z, boolean z2) {
        this.f17661a = vVar;
        this.b = z;
        this.f17662c = z2;
        byte[] bArr = new byte[128];
        this.f17666g = bArr;
        this.f17665f = new com.google.android.exoplayer2.extractor.x(bArr, 0, 0);
        n nVar = this.n;
        nVar.b = false;
        nVar.f17649a = false;
    }
}
