package androidx.compose.ui.graphics;

import android.graphics.Path;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public static final l a() {
        return new l(new Path());
    }

    public static final Path.Direction b(Path$Direction path$Direction) {
        int i2 = o.f7198a[path$Direction.ordinal()];
        if (i2 == 1) {
            return Path.Direction.CCW;
        }
        if (i2 == 2) {
            return Path.Direction.CW;
        }
        androidx.work.impl.model.p.j();
        return null;
    }

    public static final void c(@NotNull String str) {
        throw new IllegalStateException(str);
    }
}
