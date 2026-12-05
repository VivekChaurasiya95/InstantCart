package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class t0 {
    public Long A;
    public Long B;
    public long C;
    public String D;
    public int E;
    public int F;
    public long G;
    public String H;
    public byte[] I;
    public long J;
    public long K;
    public long L;
    public long M;
    public long N;
    public long O;
    public String P;
    public boolean Q;
    public long R;
    public long S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f1 f21634a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f21635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f21636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f21637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f21638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f21639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f21640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f21641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f21642j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f21643k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f21644l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f21645m;
    public long n;
    public boolean o;
    public boolean p;
    public String q;
    public Boolean r;
    public long s;
    public ArrayList t;
    public String u;
    public boolean v;
    public long w;
    public long x;
    public int y;
    public boolean z;

    public t0(f1 f1Var, String str) {
        com.google.android.gms.common.internal.c0.i(f1Var);
        com.google.android.gms.common.internal.c0.f(str);
        this.f21634a = f1Var;
        this.b = str;
        a1 a1Var = f1Var.f21419j;
        f1.d(a1Var);
        a1Var.v();
    }

    public final void A(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.M != j2;
        this.M = j2;
    }

    public final void B(String str) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= !Objects.equals(this.f21638f, str);
        this.f21638f = str;
    }

    public final void C(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.N != j2;
        this.N = j2;
    }

    public final void D(String str) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.Q |= !Objects.equals(this.f21636d, str);
        this.f21636d = str;
    }

    public final void E(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.L != j2;
        this.L = j2;
    }

    public final void F(String str) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= !Objects.equals(this.P, str);
        this.P = str;
    }

    public final void G(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.K != j2;
        this.K = j2;
    }

    public final void H(String str) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= !Objects.equals(this.f21637e, str);
        this.f21637e = str;
    }

    public final void I(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.O != j2;
        this.O = j2;
    }

    public final void J(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.J != j2;
        this.J = j2;
    }

    public final void K(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.n != j2;
        this.n = j2;
    }

    public final void L(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.s != j2;
        this.s = j2;
    }

    public final void M(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.S != j2;
        this.S = j2;
    }

    public final void N(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.f21645m != j2;
        this.f21645m = j2;
    }

    public final long O() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        return this.s;
    }

    public final void P(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.G != j2;
        this.G = j2;
    }

    public final void Q(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.f21641i != j2;
        this.f21641i = j2;
    }

    public final void R(long j2) {
        com.google.android.gms.common.internal.c0.a(j2 >= 0);
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.f21639g != j2;
        this.f21639g = j2;
    }

    public final void S(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.f21640h != j2;
        this.f21640h = j2;
    }

    public final void T(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.x != j2;
        this.x = j2;
    }

    public final void U(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.w != j2;
        this.w = j2;
    }

    public final Boolean V() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        return this.r;
    }

    public final void a(long j2) {
        f1 f1Var = this.f21634a;
        a1 a1Var = f1Var.f21419j;
        h0 h0Var = f1Var.f21418i;
        f1.d(a1Var);
        a1Var.v();
        long j3 = this.f21639g + j2;
        String str = this.b;
        if (j3 > 2147483647L) {
            f1.d(h0Var);
            h0Var.f21446j.c("Bundle index overflow. appId", h0.z(str));
            j3 = j2 - 1;
        }
        long j4 = this.G + 1;
        if (j4 > 2147483647L) {
            f1.d(h0Var);
            h0Var.f21446j.c("Delivery index overflow. appId", h0.z(str));
            j4 = 0;
        }
        this.Q = true;
        this.f21639g = j3;
        this.G = j4;
    }

    public final void b(String str) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.Q |= !Objects.equals(this.q, str);
        this.q = str;
    }

    public final void c(List list) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        if (Objects.equals(this.t, list)) {
            return;
        }
        this.Q = true;
        this.t = list != null ? new ArrayList(list) : null;
    }

    public final String d() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        return this.q;
    }

    public final String e() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        String str = this.P;
        F(null);
        return str;
    }

    public final String f() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        return this.b;
    }

    public final String g() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        return this.f21635c;
    }

    public final String h() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        return this.f21642j;
    }

    public final String i() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        return this.f21638f;
    }

    public final String j() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        return this.f21636d;
    }

    public final String k() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        return this.H;
    }

    public final String l() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        return this.D;
    }

    public final void m() {
        f1 f1Var = this.f21634a;
        a1 a1Var = f1Var.f21419j;
        f1.d(a1Var);
        a1Var.v();
        long j2 = this.f21639g + 1;
        if (j2 > 2147483647L) {
            h0 h0Var = f1Var.f21418i;
            f1.d(h0Var);
            h0Var.f21446j.c("Bundle index overflow. appId", h0.z(this.b));
            j2 = 0;
        }
        this.Q = true;
        this.f21639g = j2;
    }

    public final boolean n() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        return this.p;
    }

    public final boolean o() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        return this.Q;
    }

    public final boolean p() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        return this.v;
    }

    public final void q(int i2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.F != i2;
        this.F = i2;
    }

    public final void r(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.f21643k != j2;
        this.f21643k = j2;
    }

    public final void s(String str) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= !Objects.equals(this.f21635c, str);
        this.f21635c = str;
    }

    public final void t(boolean z) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.o != z;
        this.o = z;
    }

    public final void u(int i2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.E != i2;
        this.E = i2;
    }

    public final void v(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.C != j2;
        this.C = j2;
    }

    public final void w(String str) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= !Objects.equals(this.f21644l, str);
        this.f21644l = str;
    }

    public final void x(long j2) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= this.R != j2;
        this.R = j2;
    }

    public final void y(String str) {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        this.Q |= !Objects.equals(this.f21642j, str);
        this.f21642j = str;
    }

    public final long z() {
        a1 a1Var = this.f21634a.f21419j;
        f1.d(a1Var);
        a1Var.v();
        return this.f21643k;
    }
}
