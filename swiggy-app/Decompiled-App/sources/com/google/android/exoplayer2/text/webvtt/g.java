package com.google.android.exoplayer2.text.webvtt;

import android.text.Layout;
import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f19218c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f19217a = 0;
    public long b = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19219d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f19220e = -3.4028235E38f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19221f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19222g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f19223h = -3.4028235E38f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19224i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f19225j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f19226k = Integer.MIN_VALUE;

    /* JADX WARN: Code duplicated, block: B:20:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0034  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    public final com.google.android.exoplayer2.text.a a() {
        Layout.Alignment alignment;
        float f2 = this.f19223h;
        float f3 = -3.4028235E38f;
        if (f2 == -3.4028235E38f) {
            int i2 = this.f19219d;
            if (i2 != 4) {
                f2 = i2 != 5 ? 0.5f : 1.0f;
            } else {
                f2 = 0.0f;
            }
        }
        int i3 = this.f19224i;
        if (i3 == Integer.MIN_VALUE) {
            int i4 = this.f19219d;
            if (i4 == 1) {
                i3 = 0;
            } else if (i4 == 3) {
                i3 = 2;
            } else if (i4 == 4) {
                i3 = 0;
            } else if (i4 != 5) {
                i3 = 1;
            } else {
                i3 = 2;
            }
        }
        com.google.android.exoplayer2.text.a aVar = new com.google.android.exoplayer2.text.a();
        int i5 = this.f19219d;
        if (i5 == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i5 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i5 == 3) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        } else if (i5 == 4) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i5 != 5) {
            a1.s(34, i5, "Unknown textAlignment: ", "WebvttCueParser");
            alignment = null;
        } else {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        aVar.f18981c = alignment;
        float f4 = this.f19220e;
        int i6 = this.f19221f;
        if (f4 != -3.4028235E38f && i6 == 0 && (f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f4 > 1.0f)) {
            f3 = 1.0f;
        } else if (f4 != -3.4028235E38f) {
            f3 = f4;
        } else if (i6 == 0) {
            f3 = 1.0f;
        }
        aVar.f18983e = f3;
        aVar.f18984f = i6;
        aVar.f18985g = this.f19222g;
        aVar.f18986h = f2;
        aVar.f18987i = i3;
        float f5 = this.f19225j;
        if (i3 == 0) {
            f2 = 1.0f - f2;
        } else if (i3 == 1) {
            f2 = f2 <= 0.5f ? f2 * 2.0f : (1.0f - f2) * 2.0f;
        } else if (i3 != 2) {
            defpackage.e.f(String.valueOf(i3));
            return null;
        }
        aVar.f18990l = Math.min(f5, f2);
        aVar.p = this.f19226k;
        CharSequence charSequence = this.f19218c;
        if (charSequence != null) {
            aVar.f18980a = charSequence;
        }
        return aVar;
    }
}
