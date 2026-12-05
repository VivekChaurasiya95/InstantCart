package androidx.compose.ui.text.android.style;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8375a;
    public final float b;

    public j() {
        this.f8375a = 1;
        this.b = -0.02f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        int i2 = this.f8375a;
        float f2 = this.b;
        switch (i2) {
            case 0:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + f2);
                break;
            default:
                textPaint.getClass();
                textPaint.setLetterSpacing(f2);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        int i2 = this.f8375a;
        float f2 = this.b;
        switch (i2) {
            case 0:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + f2);
                break;
            default:
                textPaint.getClass();
                textPaint.setLetterSpacing(f2);
                break;
        }
    }

    public j(float f2) {
        this.f8375a = 0;
        this.b = f2;
    }
}
