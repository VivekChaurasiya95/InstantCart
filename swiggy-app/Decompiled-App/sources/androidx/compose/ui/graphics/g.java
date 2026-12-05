package androidx.compose.ui.graphics;

import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final long a(androidx.compose.ui.platform.u uVar) {
        return uVar.getUniqueDrawingId();
    }

    public static void b(Paint paint, int i2) {
        paint.setBlendMode(b.o(i2));
    }
}
