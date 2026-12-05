package androidx.compose.ui.text.android;

import android.graphics.text.LineBreakConfig;
import android.text.StaticLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final boolean a(StaticLayout staticLayout) {
        return staticLayout.isFallbackLineSpacingEnabled();
    }

    public static final void b(StaticLayout.Builder builder, int i2, int i3) {
        builder.setLineBreakConfig(new LineBreakConfig.Builder().setLineBreakStyle(i2).setLineBreakWordStyle(i3).build());
    }
}
