package androidx.compose.ui.platform;

import android.view.View;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {
    public static final void a(@NotNull View view, float f2) {
        view.setRequestedFrameRate(f2);
    }
}
