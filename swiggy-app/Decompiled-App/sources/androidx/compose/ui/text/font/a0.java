package androidx.compose.ui.text.font;

import android.graphics.Typeface;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements z {
    public static Typeface a(String str, t tVar, int i2) {
        if (i2 == 0 && Intrinsics.e(tVar, t.f8453g) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        return Typeface.create(str == null ? Typeface.DEFAULT : Typeface.create(str, 0), tVar.f8460a, i2 == 1);
    }

    @Override // androidx.compose.ui.text.font.z
    public final Typeface i(v vVar, t tVar, int i2) {
        return a(vVar.f8462f, tVar, i2);
    }

    @Override // androidx.compose.ui.text.font.z
    public final Typeface q(t tVar, int i2) {
        return a(null, tVar, i2);
    }
}
