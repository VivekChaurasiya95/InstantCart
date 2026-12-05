package com.robinhood.ticker;

import android.content.res.TypedArray;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25424a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f25425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f25426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f25427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f25428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f25430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25431i;

    public final void a(TypedArray typedArray) {
        this.f25424a = typedArray.getInt(a.TickerView_android_gravity, this.f25424a);
        this.b = typedArray.getColor(a.TickerView_android_shadowColor, this.b);
        this.f25425c = typedArray.getFloat(a.TickerView_android_shadowDx, this.f25425c);
        this.f25426d = typedArray.getFloat(a.TickerView_android_shadowDy, this.f25426d);
        this.f25427e = typedArray.getFloat(a.TickerView_android_shadowRadius, this.f25427e);
        this.f25428f = typedArray.getString(a.TickerView_android_text);
        this.f25429g = typedArray.getColor(a.TickerView_android_textColor, this.f25429g);
        this.f25430h = typedArray.getDimension(a.TickerView_android_textSize, this.f25430h);
        this.f25431i = typedArray.getInt(a.TickerView_android_textStyle, this.f25431i);
    }
}
