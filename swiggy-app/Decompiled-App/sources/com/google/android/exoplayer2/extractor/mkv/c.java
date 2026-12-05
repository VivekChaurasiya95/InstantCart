package com.google.android.exoplayer2.extractor.mkv;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.u;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.extractor.w;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public int A;
    public int B;
    public int C;
    public float D;
    public float E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public byte[] N;
    public int O;
    public int P;
    public int Q;
    public long R;
    public long S;
    public w T;
    public boolean U;
    public boolean V;
    public String W;
    public v X;
    public int Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f17320a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f17326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f17327i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u f17328j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte[] f17329k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public DrmInitData f17330l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f17331m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public float s;
    public float t;
    public float u;
    public byte[] v;
    public int w;
    public boolean x;
    public int y;
    public int z;

    public final byte[] a(String str) throws ParserException {
        byte[] bArr = this.f17329k;
        if (bArr != null) {
            return bArr;
        }
        String strValueOf = String.valueOf(str);
        throw ParserException.a(strValueOf.length() != 0 ? "Missing CodecPrivate for codec ".concat(strValueOf) : new String("Missing CodecPrivate for codec "), null);
    }
}
