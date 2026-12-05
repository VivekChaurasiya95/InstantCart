package androidx.core.os;

import android.os.Build;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b f9796a = new b();
    public static final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9799e;

    static {
        int i2 = Build.VERSION.SDK_INT;
        b = i2 >= 30 ? a.f9795a.a(30) : 0;
        f9797c = i2 >= 30 ? a.f9795a.a(31) : 0;
        f9798d = i2 >= 30 ? a.f9795a.a(33) : 0;
        f9799e = i2 >= 30 ? a.f9795a.a(1000000) : 0;
    }

    private b() {
    }

    public static final boolean a(@NotNull String str, @NotNull String str2) {
        Integer num = 0;
        str.getClass();
        str2.getClass();
        if (!"REL".equals(str2)) {
            Locale locale = Locale.ROOT;
            String upperCase = str2.toUpperCase(locale);
            upperCase.getClass();
            Integer num2 = Intrinsics.e(upperCase, "BAKLAVA") ? num : null;
            String upperCase2 = str.toUpperCase(locale);
            upperCase2.getClass();
            num = Intrinsics.e(upperCase2, "BAKLAVA") ? 0 : null;
            if (num2 == null || num == null) {
                if (num2 == null && num == null) {
                    String upperCase3 = str2.toUpperCase(locale);
                    upperCase3.getClass();
                    String upperCase4 = str.toUpperCase(locale);
                    upperCase4.getClass();
                    if (upperCase3.compareTo(upperCase4) >= 0) {
                        return true;
                    }
                } else if (num2 != null) {
                    return true;
                }
            } else if (num2.intValue() >= num.intValue()) {
                return true;
            }
        }
        return false;
    }

    @kotlin.d
    public static final boolean b() {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            return true;
        }
        if (i2 < 30) {
            return false;
        }
        String str = Build.VERSION.CODENAME;
        str.getClass();
        return a("S", str);
    }
}
