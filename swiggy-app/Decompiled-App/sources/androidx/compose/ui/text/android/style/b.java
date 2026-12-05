package androidx.compose.ui.text.android.style;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import androidx.compose.ui.text.android.o;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements LeadingMarginSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8346a;

    public /* synthetic */ b(int i2) {
        this.f8346a = i2;
    }

    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i2, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7, int i8, boolean z, Layout layout) {
        int lineForOffset;
        switch (this.f8346a) {
            case 0:
                if (layout != null && paint != null && (lineForOffset = layout.getLineForOffset(i7)) == layout.getLineCount() - 1) {
                    ThreadLocal threadLocal = o.f8340a;
                    if (layout.getEllipsisCount(lineForOffset) > 0) {
                        float fG0 = com.google.android.gms.dynamite.f.g0(layout, lineForOffset, paint) + com.google.android.gms.dynamite.f.f0(layout, lineForOffset, paint);
                        if (fG0 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            canvas.getClass();
                            canvas.translate(fG0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            break;
                        }
                    }
                }
                break;
            default:
                canvas.getClass();
                paint.getClass();
                charSequence.getClass();
                if (z) {
                    Paint.Style style = paint.getStyle();
                    float strokeWidth = paint.getStrokeWidth();
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(2.0f);
                    canvas.drawCircle((i3 * 10.0f) + i2 + 30.0f, ((i4 + i6) / 2.0f) - 3.0f, 10.0f, paint);
                    paint.setStyle(style);
                    paint.setStrokeWidth(strokeWidth);
                }
                break;
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        switch (this.f8346a) {
            case 0:
                return 0;
            default:
                return 90;
        }
    }
}
