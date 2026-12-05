package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f19180a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19183e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f19189k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f19190l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public b r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19184f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19185g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19186h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19187i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19188j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19191m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(g gVar) {
        int i2;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (gVar != null) {
            if (!this.f19181c && gVar.f19181c) {
                this.b = gVar.b;
                this.f19181c = true;
            }
            if (this.f19186h == -1) {
                this.f19186h = gVar.f19186h;
            }
            if (this.f19187i == -1) {
                this.f19187i = gVar.f19187i;
            }
            if (this.f19180a == null && (str = gVar.f19180a) != null) {
                this.f19180a = str;
            }
            if (this.f19184f == -1) {
                this.f19184f = gVar.f19184f;
            }
            if (this.f19185g == -1) {
                this.f19185g = gVar.f19185g;
            }
            if (this.n == -1) {
                this.n = gVar.n;
            }
            if (this.o == null && (alignment2 = gVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = gVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = gVar.q;
            }
            if (this.f19188j == -1) {
                this.f19188j = gVar.f19188j;
                this.f19189k = gVar.f19189k;
            }
            if (this.r == null) {
                this.r = gVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = gVar.s;
            }
            if (!this.f19183e && gVar.f19183e) {
                this.f19182d = gVar.f19182d;
                this.f19183e = true;
            }
            if (this.f19191m != -1 || (i2 = gVar.f19191m) == -1) {
                return;
            }
            this.f19191m = i2;
        }
    }
}
