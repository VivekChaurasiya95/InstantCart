package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19977g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19979i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f19980j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f19981k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f19982l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19983m;
    public int o;
    public int p;
    public boolean q;
    public boolean r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19972a = Integer.MAX_VALUE;
    public int b = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19973c = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19974d = Integer.MIN_VALUE;
    public final ArrayList n = new ArrayList();

    public final int a() {
        return this.f19978h - this.f19979i;
    }

    public final void b(View view, int i2, int i3, int i4, int i5) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f19972a = Math.min(this.f19972a, (view.getLeft() - flexItem.H0()) - i2);
        this.b = Math.min(this.b, (view.getTop() - flexItem.P()) - i3);
        this.f19973c = Math.max(this.f19973c, view.getRight() + flexItem.g1() + i4);
        this.f19974d = Math.max(this.f19974d, view.getBottom() + flexItem.E0() + i5);
    }
}
