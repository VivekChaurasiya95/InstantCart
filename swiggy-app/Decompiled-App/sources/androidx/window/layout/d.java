package androidx.window.layout;

import android.os.Build;
import androidx.window.layout.util.e;
import androidx.window.layout.util.f;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements c {
    public final e b;

    public d() {
        this.b = Build.VERSION.SDK_INT >= 34 ? f.b : androidx.window.layout.util.c.f12327f;
        a0.e(1, 2, 4, 8, 16, 32, 64, 128);
    }
}
