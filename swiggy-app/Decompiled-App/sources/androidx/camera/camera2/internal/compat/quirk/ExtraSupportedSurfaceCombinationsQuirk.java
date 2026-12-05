package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import androidx.appcompat.widget.a1;
import androidx.camera.core.impl.SurfaceConfig$ConfigSize;
import androidx.camera.core.impl.SurfaceConfig$ConfigType;
import androidx.camera.core.impl.c1;
import androidx.camera.core.impl.h;
import androidx.camera.core.impl.r1;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class ExtraSupportedSurfaceCombinationsQuirk implements c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r1 f1006a;
    public static final r1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashSet f1007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashSet f1008d;

    static {
        r1 r1Var = new r1();
        SurfaceConfig$ConfigType surfaceConfig$ConfigType = SurfaceConfig$ConfigType.YUV;
        SurfaceConfig$ConfigSize surfaceConfig$ConfigSize = SurfaceConfig$ConfigSize.VGA;
        r1Var.a(h.a(surfaceConfig$ConfigType, surfaceConfig$ConfigSize));
        SurfaceConfig$ConfigType surfaceConfig$ConfigType2 = SurfaceConfig$ConfigType.PRIV;
        SurfaceConfig$ConfigSize surfaceConfig$ConfigSize2 = SurfaceConfig$ConfigSize.PREVIEW;
        r1Var.a(h.a(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize2));
        SurfaceConfig$ConfigSize surfaceConfig$ConfigSize3 = SurfaceConfig$ConfigSize.MAXIMUM;
        a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize3, 0L, r1Var);
        f1006a = r1Var;
        r1 r1Var2 = new r1();
        r1Var2.a(new h(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize2, 0L));
        r1Var2.a(new h(surfaceConfig$ConfigType2, surfaceConfig$ConfigSize, 0L));
        a1.w(surfaceConfig$ConfigType, surfaceConfig$ConfigSize3, 0L, r1Var2);
        b = r1Var2;
        f1007c = new HashSet(Arrays.asList("PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO"));
        f1008d = new HashSet(Arrays.asList("SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26"));
    }

    public static boolean b() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND)) {
            return false;
        }
        String upperCase = Build.MODEL.toUpperCase(Locale.US);
        Iterator it = f1008d.iterator();
        while (it.hasNext()) {
            if (upperCase.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }
}
