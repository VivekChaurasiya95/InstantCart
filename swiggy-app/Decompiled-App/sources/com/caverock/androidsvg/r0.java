package com.caverock.androidsvg;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 implements Cloneable {
    public Boolean A;
    public Boolean B;
    public a1 C;
    public Float D;
    public String E;
    public SVG$Style$FillRule F;
    public String G;
    public a1 H;
    public Float I;
    public a1 J;
    public Float K;
    public SVG$Style$VectorEffect L;
    public SVG$Style$RenderQuality M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f15807a = 0;
    public a1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SVG$Style$FillRule f15808c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f15809d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a1 f15810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Float f15811f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d0 f15812g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SVG$Style$LineCap f15813h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SVG$Style$LineJoin f15814i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Float f15815j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d0[] f15816k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public d0 f15817l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Float f15818m;
    public u n;
    public ArrayList o;
    public d0 p;
    public Integer q;
    public SVG$Style$FontStyle r;
    public SVG$Style$TextDecoration s;
    public SVG$Style$TextDirection t;
    public SVG$Style$TextAnchor u;
    public Boolean v;
    public androidx.appcompat.view.f w;
    public String x;
    public String y;
    public String z;

    public static r0 a() {
        r0 r0Var = new r0();
        r0Var.f15807a = -1L;
        u uVar = u.b;
        r0Var.b = uVar;
        SVG$Style$FillRule sVG$Style$FillRule = SVG$Style$FillRule.NonZero;
        r0Var.f15808c = sVG$Style$FillRule;
        Float fValueOf = Float.valueOf(1.0f);
        r0Var.f15809d = fValueOf;
        r0Var.f15810e = null;
        r0Var.f15811f = fValueOf;
        r0Var.f15812g = new d0(1.0f);
        r0Var.f15813h = SVG$Style$LineCap.Butt;
        r0Var.f15814i = SVG$Style$LineJoin.Miter;
        r0Var.f15815j = Float.valueOf(4.0f);
        r0Var.f15816k = null;
        r0Var.f15817l = new d0(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        r0Var.f15818m = fValueOf;
        r0Var.n = uVar;
        r0Var.o = null;
        r0Var.p = new d0(12.0f, SVG$Unit.pt);
        r0Var.q = Integer.valueOf(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST);
        r0Var.r = SVG$Style$FontStyle.Normal;
        r0Var.s = SVG$Style$TextDecoration.None;
        r0Var.t = SVG$Style$TextDirection.LTR;
        r0Var.u = SVG$Style$TextAnchor.Start;
        Boolean bool = Boolean.TRUE;
        r0Var.v = bool;
        r0Var.w = null;
        r0Var.x = null;
        r0Var.y = null;
        r0Var.z = null;
        r0Var.A = bool;
        r0Var.B = bool;
        r0Var.C = uVar;
        r0Var.D = fValueOf;
        r0Var.E = null;
        r0Var.F = sVG$Style$FillRule;
        r0Var.G = null;
        r0Var.H = null;
        r0Var.I = fValueOf;
        r0Var.J = null;
        r0Var.K = fValueOf;
        r0Var.L = SVG$Style$VectorEffect.None;
        r0Var.M = SVG$Style$RenderQuality.auto;
        return r0Var;
    }

    public final Object clone() {
        r0 r0Var = (r0) super.clone();
        d0[] d0VarArr = this.f15816k;
        if (d0VarArr != null) {
            r0Var.f15816k = (d0[]) d0VarArr.clone();
        }
        return r0Var;
    }
}
