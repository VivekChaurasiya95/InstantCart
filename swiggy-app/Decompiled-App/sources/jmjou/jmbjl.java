package jmjou;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.compose.ui.graphics.b;
import com.google.android.gms.internal.ads.a;
import krrvc.rcibs;

/* JADX INFO: loaded from: classes8.dex */
public final class jmbjl {
    public static boolean irjuc(@NonNull Activity activity, @NonNull String str) {
        boolean z = b.a(activity, str) == 0;
        rcibs.irjuc("PermissionUtils", a.g("permission status {", str, " : ", z, "}"));
        return z;
    }
}
