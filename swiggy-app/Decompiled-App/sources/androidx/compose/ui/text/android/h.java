package androidx.compose.ui.text.android;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.compose.runtime.j0;
import in.swiggy.android.utils.c0;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f8325a = new j0(2);

    public static StaticLayout a(CharSequence charSequence, TextPaint textPaint, int i2, int i3, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i4, TextUtils.TruncateAt truncateAt, int i5, int i6, boolean z, int i7, int i8, int i9, int i10) {
        if (i3 < 0) {
            androidx.compose.ui.text.internal.a.a("invalid start value");
        }
        int length = charSequence.length();
        if (i3 < 0 || i3 > length) {
            androidx.compose.ui.text.internal.a.a("invalid end value");
        }
        if (i4 < 0) {
            androidx.compose.ui.text.internal.a.a("invalid maxLines value");
        }
        if (i2 < 0) {
            androidx.compose.ui.text.internal.a.a("invalid width value");
        }
        if (i5 < 0) {
            androidx.compose.ui.text.internal.a.a("invalid ellipsizedWidth value");
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, i3, textPaint, i2);
        builderObtain.setTextDirection(textDirectionHeuristic);
        builderObtain.setAlignment(alignment);
        builderObtain.setMaxLines(i4);
        builderObtain.setEllipsize(truncateAt);
        builderObtain.setEllipsizedWidth(i5);
        builderObtain.setLineSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        builderObtain.setIncludePad(z);
        builderObtain.setBreakStrategy(i7);
        builderObtain.setHyphenationFrequency(i10);
        builderObtain.setIndents(null, null);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 26) {
            i.a(builderObtain, i6);
        }
        if (i11 >= 28) {
            c0.m(builderObtain);
        }
        if (i11 >= 33) {
            j.b(builderObtain, i8, i9);
        }
        if (i11 >= 35) {
            k.a(builderObtain);
        }
        return builderObtain.build();
    }
}
