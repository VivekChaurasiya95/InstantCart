package androidx.compose.ui.text.android;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.MetricAffectingSpan;
import com.facebook.internal.x;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f8318a;
    public final TextPaint b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f8320d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8321e = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BoringLayout.Metrics f8322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f8324h;

    public g(CharSequence charSequence, TextPaint textPaint, int i2) {
        this.f8318a = charSequence;
        this.b = textPaint;
        this.f8319c = i2;
    }

    public final BoringLayout.Metrics a() {
        if (!this.f8323g) {
            TextDirectionHeuristic textDirectionHeuristicB = o.b(this.f8319c);
            int i2 = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.f8318a;
            TextPaint textPaint = this.b;
            this.f8322f = i2 >= 33 ? androidx.compose.foundation.text.input.internal.h.b(charSequence, textPaint, textDirectionHeuristicB) : in.swiggy.android.widget.instamart.item.kit.marker.c.r(charSequence, textPaint, textDirectionHeuristicB);
            this.f8323g = true;
        }
        return this.f8322f;
    }

    public final CharSequence b() {
        CharSequence charSequence = this.f8324h;
        if (charSequence != null) {
            charSequence.getClass();
            return charSequence;
        }
        CharSequence charSequence2 = this.f8318a;
        if (charSequence2 instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence2;
            if (x.d0(spanned, CharacterStyle.class)) {
                CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(0, charSequence2.length(), CharacterStyle.class);
                if (characterStyleArr != null && characterStyleArr.length != 0) {
                    SpannableString spannableString = null;
                    for (CharacterStyle characterStyle : characterStyleArr) {
                        if (!(characterStyle instanceof MetricAffectingSpan)) {
                            if (spannableString == null) {
                                spannableString = new SpannableString(charSequence2);
                            }
                            spannableString.removeSpan(characterStyle);
                        }
                    }
                    if (spannableString != null) {
                        charSequence2 = spannableString;
                    }
                }
            }
        }
        this.f8324h = charSequence2;
        return charSequence2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Code duplicated, block: B:25:0x005a  */
    public final float c() {
        if (!Float.isNaN(this.f8320d)) {
            return this.f8320d;
        }
        BoringLayout.Metrics metricsA = a();
        float fCeil = metricsA != null ? metricsA.width : -1;
        TextPaint textPaint = this.b;
        if (fCeil < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(b(), 0, b().length(), textPaint));
        }
        if (fCeil != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            CharSequence charSequence = this.f8318a;
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (x.d0(spanned, androidx.compose.ui.text.android.style.e.class) || x.d0(spanned, androidx.compose.ui.text.android.style.d.class)) {
                    fCeil += 0.5f;
                } else if (textPaint.getLetterSpacing() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fCeil += 0.5f;
                }
            } else if (textPaint.getLetterSpacing() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fCeil += 0.5f;
            }
        }
        this.f8320d = fCeil;
        return fCeil;
    }
}
