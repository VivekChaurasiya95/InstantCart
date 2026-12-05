package androidx.compose.ui.text.android.style;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8377a;
    public final Object b;

    public l(Typeface typeface) {
        this.f8377a = 1;
        typeface.getClass();
        this.b = typeface;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        int i2 = this.f8377a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                textPaint.setTypeface((Typeface) obj);
                break;
            case 1:
                textPaint.getClass();
                textPaint.setTypeface((Typeface) obj);
                break;
            case 2:
                textPaint.setTypeface((Typeface) obj);
                break;
            default:
                textPaint.setFontFeatureSettings((String) obj);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        int i2 = this.f8377a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                textPaint.setTypeface((Typeface) obj);
                break;
            case 1:
                textPaint.getClass();
                textPaint.setTypeface((Typeface) obj);
                break;
            case 2:
                textPaint.setTypeface((Typeface) obj);
                break;
            default:
                textPaint.setFontFeatureSettings((String) obj);
                break;
        }
    }

    public /* synthetic */ l(Object obj, int i2) {
        this.f8377a = i2;
        this.b = obj;
    }
}
