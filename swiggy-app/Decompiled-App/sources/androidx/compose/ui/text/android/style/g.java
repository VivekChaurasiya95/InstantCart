package androidx.compose.ui.text.android.style;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes.dex */
public final class g implements LineHeightSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8351a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f8353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8356g = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8357h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8358i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8359j = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8360k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8361l;

    public g(float f2, int i2, boolean z, boolean z2, float f3, int i3) {
        this.f8351a = f2;
        this.b = i2;
        this.f8352c = z;
        this.f8353d = z2;
        this.f8354e = f3;
        this.f8355f = i3;
        if ((in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO > f3 || f3 > 1.0f) && f3 != -1.0f) {
            androidx.compose.ui.text.internal.a.c("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i2, int i3, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
        double dCeil;
        int i6 = fontMetricsInt.descent;
        int i7 = fontMetricsInt.ascent;
        if (i6 - i7 <= 0) {
            return;
        }
        boolean z = i2 == 0;
        boolean z2 = i3 == this.b;
        int i8 = this.f8355f;
        boolean z3 = this.f8353d;
        boolean z4 = this.f8352c;
        if (z && z2 && z4 && z3 && i8 != 2) {
            return;
        }
        if (this.f8356g == Integer.MIN_VALUE) {
            int i9 = i6 - i7;
            int iCeil = (int) Math.ceil(this.f8351a);
            int i10 = iCeil - i9;
            if (i8 != 1 || i10 > 0) {
                float fAbs = this.f8354e;
                if (fAbs == -1.0f) {
                    fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
                }
                if (i10 <= 0) {
                    dCeil = Math.ceil(i10 * fAbs);
                } else {
                    dCeil = Math.ceil((1.0f - fAbs) * i10);
                }
                int i11 = (int) dCeil;
                int i12 = fontMetricsInt.descent;
                int i13 = i11 + i12;
                this.f8358i = i13;
                int i14 = i13 - iCeil;
                this.f8357h = i14;
                if (i8 == 0 || i10 >= 0) {
                    if (z4) {
                        i14 = fontMetricsInt.ascent;
                    }
                    this.f8356g = i14;
                    if (z3) {
                        i13 = i12;
                    }
                    this.f8359j = i13;
                    this.f8360k = fontMetricsInt.ascent - i14;
                    this.f8361l = i13 - i12;
                } else if (i8 == 2) {
                    int i15 = fontMetricsInt.ascent;
                    this.f8356g = z4 ? Math.max(i15, i14) : Math.min(i15, i14);
                    int i16 = fontMetricsInt.descent;
                    int i17 = this.f8358i;
                    this.f8359j = z3 ? Math.min(i16, i17) : Math.max(i16, i17);
                    this.f8360k = 0;
                    this.f8361l = 0;
                }
            } else {
                int i18 = fontMetricsInt.ascent;
                this.f8357h = i18;
                int i19 = fontMetricsInt.descent;
                this.f8358i = i19;
                this.f8356g = i18;
                this.f8359j = i19;
                this.f8360k = 0;
                this.f8361l = 0;
            }
        }
        fontMetricsInt.ascent = z ? this.f8356g : this.f8357h;
        fontMetricsInt.descent = z2 ? this.f8359j : this.f8358i;
    }
}
