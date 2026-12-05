package in.swiggy.android.dls.typography;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.text.style.TextAppearanceSpan;
import androidx.appcompat.j;
import androidx.core.content.res.m;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/android/dls/typography/TextAppearanceSpanCompat;", "Landroid/text/style/TextAppearanceSpan;", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextAppearanceSpanCompat extends TextAppearanceSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Typeface f45327a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextAppearanceSpanCompat(Context context, int i2) {
        super(context, i2, -1);
        context.getClass();
        if (Build.VERSION.SDK_INT < 28) {
            int[] iArr = j.TextAppearance;
            iArr.getClass();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i2, iArr);
            if (typedArrayObtainStyledAttributes.hasValue(j.TextAppearance_android_fontFamily)) {
                this.f45327a = m.a(context, typedArrayObtainStyledAttributes.getResourceId(j.TextAppearance_android_fontFamily, -1));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.text.style.TextAppearanceSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Typeface typeface;
        textPaint.getClass();
        if (Build.VERSION.SDK_INT < 28 && (typeface = this.f45327a) != null) {
            textPaint.setTypeface(typeface);
        }
        super.updateDrawState(textPaint);
    }

    @Override // android.text.style.TextAppearanceSpan, android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        Typeface typeface;
        textPaint.getClass();
        if (Build.VERSION.SDK_INT < 28 && (typeface = this.f45327a) != null) {
            textPaint.setTypeface(typeface);
        }
        super.updateMeasureState(textPaint);
    }
}
