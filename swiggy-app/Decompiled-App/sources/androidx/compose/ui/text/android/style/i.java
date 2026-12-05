package androidx.compose.ui.text.android.style;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: loaded from: classes3.dex */
public final class i extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8372a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8373c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8374d;

    public i(float f2, float f3, float f4, int i2) {
        this.f8372a = i2;
        this.b = f2;
        this.f8373c = f3;
        this.f8374d = f4;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f8374d, this.b, this.f8373c, this.f8372a);
    }
}
