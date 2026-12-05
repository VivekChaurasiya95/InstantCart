package org.brotli.dec;

import androidx.compose.foundation.lazy.staggeredgrid.j;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public final class g {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public byte[] G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public byte[] Y;
    public int b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f90082d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f90085g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f90086h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f90087i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f90088j;
    public int v;
    public int w;
    public int x;
    public byte[] y;
    public byte[] z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f90080a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f90081c = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f90083e = new int[3240];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f90084f = new int[3240];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f90089k = new j();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j f90090l = new j();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j f90091m = new j();
    public final int[] n = new int[3];
    public final int[] o = new int[3];
    public final int[] p = new int[6];
    public final int[] q = {16, 15, 11, 4};
    public int r = 0;
    public int s = 0;
    public int t = 0;
    public boolean u = false;
    public int P = 0;
    public long Q = 0;
    public final byte[] R = new byte[0];
    public int S = 0;

    public static void a(g gVar, InputStream inputStream) {
        int i2;
        int i3 = gVar.f90080a;
        a aVar = gVar.f90081c;
        if (i3 != 0) {
            defpackage.e.f("State MUST be uninitialized");
            return;
        }
        if (aVar.f90054d != null) {
            defpackage.e.f("Bit reader already has associated input stream");
            return;
        }
        in.swiggy.android.widget.compact.item.compose.factory.j jVar = aVar.f90053c;
        byte[] bArr = aVar.f90052a;
        int[] iArr = aVar.b;
        jVar.b = bArr;
        jVar.f69688c = iArr;
        aVar.f90054d = inputStream;
        aVar.f90056f = 0L;
        aVar.f90057g = 64;
        aVar.f90058h = 1024;
        aVar.f90055e = false;
        a.e(aVar);
        a.a(aVar, false);
        a.b(aVar);
        a.b(aVar);
        if (a.d(aVar, 1) == 0) {
            i2 = 16;
        } else {
            int iD = a.d(aVar, 3);
            i2 = 17;
            if (iD != 0) {
                i2 = 17 + iD;
            } else {
                int iD2 = a.d(aVar, 3);
                if (iD2 != 0) {
                    i2 = iD2 + 8;
                }
            }
        }
        if (i2 == 9) {
            f.a("Invalid 'windowBits' code");
            return;
        }
        int i4 = 1 << i2;
        gVar.O = i4;
        gVar.N = i4 - 16;
        gVar.f90080a = 1;
    }
}
