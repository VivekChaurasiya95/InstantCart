package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import androidx.compose.ui.graphics.v0;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f8422a = new ThreadLocal();

    public static Typeface a(Typeface typeface, s sVar, Context context) {
        if (typeface == null) {
            return null;
        }
        if (sVar.f8448a.isEmpty()) {
            return typeface;
        }
        ThreadLocal threadLocal = f8422a;
        Paint paint = (Paint) threadLocal.get();
        if (paint == null) {
            paint = new Paint();
            threadLocal.set(paint);
        }
        paint.setFontVariationSettings(null);
        paint.setTypeface(typeface);
        paint.setFontVariationSettings(v0.p(sVar, context));
        return paint.getTypeface();
    }
}
