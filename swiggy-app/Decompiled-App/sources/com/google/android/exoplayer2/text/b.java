package com.google.android.exoplayer2.text;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements com.google.android.exoplayer2.g {
    public static final b r = new b("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    public static final com.google.android.exoplayer2.extractor.mp3.d s = new com.google.android.exoplayer2.extractor.mp3.d(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f18992a;
    public final Layout.Alignment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f18993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f18994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f18995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f18996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f18997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f18998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f18999i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f19000j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f19001k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f19002l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f19003m;
    public final int n;
    public final float o;
    public final int p;
    public final float q;

    public b(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f2, int i2, int i3, float f3, int i4, int i5, float f4, float f5, float f6, boolean z, int i6, int i7, float f7) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            com.google.android.exoplayer2.util.c.e(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f18992a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f18992a = charSequence.toString();
        } else {
            this.f18992a = null;
        }
        this.b = alignment;
        this.f18993c = alignment2;
        this.f18994d = bitmap;
        this.f18995e = f2;
        this.f18996f = i2;
        this.f18997g = i3;
        this.f18998h = f3;
        this.f18999i = i4;
        this.f19000j = f5;
        this.f19001k = f6;
        this.f19002l = z;
        this.f19003m = i6;
        this.n = i5;
        this.o = f4;
        this.p = i7;
        this.q = f7;
    }

    public final a a() {
        a aVar = new a();
        aVar.f18980a = this.f18992a;
        aVar.b = this.f18994d;
        aVar.f18981c = this.b;
        aVar.f18982d = this.f18993c;
        aVar.f18983e = this.f18995e;
        aVar.f18984f = this.f18996f;
        aVar.f18985g = this.f18997g;
        aVar.f18986h = this.f18998h;
        aVar.f18987i = this.f18999i;
        aVar.f18988j = this.n;
        aVar.f18989k = this.o;
        aVar.f18990l = this.f19000j;
        aVar.f18991m = this.f19001k;
        aVar.n = this.f19002l;
        aVar.o = this.f19003m;
        aVar.p = this.p;
        aVar.q = this.q;
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (TextUtils.equals(this.f18992a, bVar.f18992a) && this.b == bVar.b && this.f18993c == bVar.f18993c) {
                Bitmap bitmap = bVar.f18994d;
                Bitmap bitmap2 = this.f18994d;
                if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                    if (this.f18995e == bVar.f18995e && this.f18996f == bVar.f18996f && this.f18997g == bVar.f18997g && this.f18998h == bVar.f18998h && this.f18999i == bVar.f18999i && this.f19000j == bVar.f19000j && this.f19001k == bVar.f19001k && this.f19002l == bVar.f19002l && this.f19003m == bVar.f19003m && this.n == bVar.n && this.o == bVar.o && this.p == bVar.p && this.q == bVar.q) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18992a, this.b, this.f18993c, this.f18994d, Float.valueOf(this.f18995e), Integer.valueOf(this.f18996f), Integer.valueOf(this.f18997g), Float.valueOf(this.f18998h), Integer.valueOf(this.f18999i), Float.valueOf(this.f19000j), Float.valueOf(this.f19001k), Boolean.valueOf(this.f19002l), Integer.valueOf(this.f19003m), Integer.valueOf(this.n), Float.valueOf(this.o), Integer.valueOf(this.p), Float.valueOf(this.q)});
    }
}
