package androidx.compose.ui.platform;

import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g0 f8040a = new g0();

    public final void a(@NotNull View view, int i2, boolean z) {
        view.setFocusable(i2);
        view.setDefaultFocusHighlightEnabled(z);
    }
}
