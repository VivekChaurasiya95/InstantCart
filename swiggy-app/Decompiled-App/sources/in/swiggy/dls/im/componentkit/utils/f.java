package in.swiggy.dls.im.componentkit.utils;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f84341a;
    public static final String b = androidx.compose.ui.unit.a.g();

    public static boolean a(SharedPreferences sharedPreferences) {
        Boolean bool;
        sharedPreferences.getClass();
        Boolean bool2 = f84341a;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        if (b(sharedPreferences, "HANDPICKED_TOOLTIP_SESSION_KEY")) {
            bool = Boolean.FALSE;
        } else {
            int i2 = sharedPreferences.getInt("total_user_sessions_count", 0);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putInt("total_user_sessions_count", i2 + 1);
            editorEdit.apply();
            sharedPreferences.edit().putString("HANDPICKED_TOOLTIP_SESSION_KEY", b).apply();
            bool = Boolean.TRUE;
        }
        f84341a = bool;
        return bool.booleanValue();
    }

    public static boolean b(SharedPreferences sharedPreferences, String str) {
        sharedPreferences.getClass();
        return Intrinsics.e(sharedPreferences.getString(str, ""), b);
    }
}
