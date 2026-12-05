package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.impl.SurfaceConfig$ConfigType;
import androidx.camera.core.impl.c1;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class ExtraCroppingQuirk implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f1005a;

    static {
        HashMap map = new HashMap();
        f1005a = map;
        map.put("SM-T580", null);
        map.put("SM-J710MN", new Range(21, 26));
        map.put("SM-A320FL", null);
        map.put("SM-G570M", null);
        map.put("SM-G610F", null);
        map.put("SM-G610M", new Range(21, 26));
    }

    public static Size b(SurfaceConfig$ConfigType surfaceConfig$ConfigType) {
        if (!c()) {
            return null;
        }
        int i2 = c.f1029a[surfaceConfig$ConfigType.ordinal()];
        if (i2 == 1) {
            return new Size(1920, 1080);
        }
        if (i2 == 2) {
            return new Size(1280, 720);
        }
        if (i2 != 3) {
            return null;
        }
        return new Size(3264, 1836);
    }

    public static boolean c() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String str = Build.MODEL;
        Locale locale = Locale.US;
        String upperCase = str.toUpperCase(locale);
        HashMap map = f1005a;
        if (!map.containsKey(upperCase)) {
            return false;
        }
        Range range = (Range) map.get(str.toUpperCase(locale));
        if (range == null) {
            return true;
        }
        return range.contains(Integer.valueOf(Build.VERSION.SDK_INT));
    }
}
