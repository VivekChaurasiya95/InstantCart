package androidx.compose.ui.text.android.style;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import androidx.work.impl.model.p;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h extends ReplacementSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8362a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8365e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8366f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8367g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Paint.FontMetricsInt f8368h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8369i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8370j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f8371k;

    public h(float f2, int i2, float f3, int i3, androidx.compose.ui.unit.d dVar, int i4) {
        float fU = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float fU2 = i2 == 0 ? dVar.U(com.google.android.gms.dynamite.f.F0(4294967296L, f2)) : 0.0f;
        fU = i3 == 0 ? dVar.U(com.google.android.gms.dynamite.f.F0(4294967296L, f3)) : fU;
        this.f8362a = f2;
        this.b = i2;
        this.f8363c = f3;
        this.f8364d = i3;
        this.f8365e = fU2;
        this.f8366f = fU;
        this.f8367g = i4;
    }

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt fontMetricsInt = this.f8368h;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        Intrinsics.l("fontMetrics");
        throw null;
    }

    public final int b() {
        if (!this.f8371k) {
            androidx.compose.ui.text.internal.a.c("PlaceholderSpan is not laid out yet.");
        }
        return this.f8370j;
    }

    public final int c() {
        if (!this.f8371k) {
            androidx.compose.ui.text.internal.a.c("PlaceholderSpan is not laid out yet.");
        }
        return this.f8369i;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f2, int i4, int i5, int i6, Paint paint) {
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        float f2;
        float f3;
        this.f8371k = true;
        float textSize = paint.getTextSize();
        this.f8368h = paint.getFontMetricsInt();
        if (!(a().descent > a().ascent)) {
            androidx.compose.ui.text.internal.a.a("Invalid fontMetrics: line height can not be negative.");
        }
        int i4 = this.b;
        if (i4 == 0) {
            f2 = this.f8365e;
        } else {
            if (i4 != 1) {
                androidx.compose.ui.text.internal.a.b("Unsupported unit.");
                p.e();
                return 0;
            }
            f2 = this.f8362a * textSize;
        }
        this.f8369i = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.k(f2);
        int i5 = this.f8364d;
        if (i5 == 0) {
            f3 = this.f8366f;
        } else {
            if (i5 != 1) {
                androidx.compose.ui.text.internal.a.b("Unsupported unit.");
                p.e();
                return 0;
            }
            f3 = this.f8363c * textSize;
        }
        this.f8370j = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.k(f3);
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = a().ascent;
            fontMetricsInt.descent = a().descent;
            fontMetricsInt.leading = a().leading;
            switch (this.f8367g) {
                case 0:
                    if (fontMetricsInt.ascent > (-b())) {
                        fontMetricsInt.ascent = -b();
                    }
                    break;
                case 1:
                case 4:
                    if (b() + fontMetricsInt.ascent > fontMetricsInt.descent) {
                        fontMetricsInt.descent = b() + fontMetricsInt.ascent;
                    }
                    break;
                case 2:
                case 5:
                    if (fontMetricsInt.ascent > fontMetricsInt.descent - b()) {
                        fontMetricsInt.ascent = fontMetricsInt.descent - b();
                    }
                    break;
                case 3:
                case 6:
                    if (fontMetricsInt.descent - fontMetricsInt.ascent < b()) {
                        int iB = fontMetricsInt.ascent - ((b() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
                        fontMetricsInt.ascent = iB;
                        fontMetricsInt.descent = b() + iB;
                    }
                    break;
                default:
                    androidx.compose.ui.text.internal.a.a("Unknown verticalAlign.");
                    break;
            }
            fontMetricsInt.top = Math.min(a().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(a().bottom, fontMetricsInt.descent);
        }
        return c();
    }
}
