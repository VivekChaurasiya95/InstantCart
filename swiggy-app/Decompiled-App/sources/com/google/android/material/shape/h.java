package com.google.android.material.shape;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class h extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f22301a;
    public com.google.android.material.elevation.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f22302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ColorStateList f22303d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f22304e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f22305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Rect f22306g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f22307h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f22308i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f22309j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f22310k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f22311l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f22312m;
    public int n;
    public int o;
    public int p;
    public Paint.Style q;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        i iVar = new i(this);
        iVar.f22316e = true;
        return iVar;
    }
}
