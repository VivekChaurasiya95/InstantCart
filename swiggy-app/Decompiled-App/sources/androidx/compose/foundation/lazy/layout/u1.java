package androidx.compose.foundation.lazy.layout;

import android.os.Build;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t1 f4077a;

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    static {
        t1 t1Var;
        String str = Build.FINGERPRINT;
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (Intrinsics.e(lowerCase, "robolectric")) {
                t1Var = new t1();
            } else {
                t1Var = null;
            }
        } else {
            t1Var = null;
        }
        f4077a = t1Var;
    }
}
