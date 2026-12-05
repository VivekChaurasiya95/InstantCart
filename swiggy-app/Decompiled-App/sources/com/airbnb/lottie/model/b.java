package com.airbnb.lottie.model;

import android.graphics.PointF;
import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f14332a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f14333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public DocumentData$Justification f14334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f14336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f14337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f14340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14341k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public PointF f14342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PointF f14343m;

    public final int hashCode() {
        int iOrdinal = ((this.f14334d.ordinal() + (((int) (w.b(this.f14332a.hashCode() * 31, 31, this.b) + this.f14333c)) * 31)) * 31) + this.f14335e;
        long jFloatToRawIntBits = Float.floatToRawIntBits(this.f14336f);
        return (((iOrdinal * 31) + ((int) (jFloatToRawIntBits ^ (jFloatToRawIntBits >>> 32)))) * 31) + this.f14338h;
    }
}
