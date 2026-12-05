package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.util.Size;
import android.view.Display;
import androidx.camera.camera2.internal.compat.quirk.ExtraCroppingQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import androidx.camera.core.impl.SurfaceConfig$ConfigType;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class s1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Size f1210e = new Size(1920, 1080);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Size f1211f = new Size(320, 240);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Size f1212g = new Size(640, 480);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f1213h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile s1 f1214i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayManager f1215a;
    public volatile Size b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.airbnb.lottie.network.d f1216c = new com.airbnb.lottie.network.d(5);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.h f1217d = new com.google.android.gms.auth.api.signin.internal.h(5);

    public s1(Context context) {
        this.f1215a = (DisplayManager) context.getSystemService("display");
    }

    public static s1 b(Context context) {
        if (f1214i == null) {
            synchronized (f1213h) {
                try {
                    if (f1214i == null) {
                        f1214i = new s1(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f1214i;
    }

    public static Display d(Display[] displayArr, boolean z) {
        Display display = null;
        int i2 = -1;
        for (Display display2 : displayArr) {
            if (!z || display2.getState() != 1) {
                Point point = new Point();
                display2.getRealSize(point);
                int i3 = point.x * point.y;
                if (i3 > i2) {
                    display = display2;
                    i2 = i3;
                }
            }
        }
        return display;
    }

    public final Size a() {
        Size sizeB;
        Point point = new Point();
        c(false).getRealSize(point);
        Size size = new Size(point.x, point.y);
        Size size2 = androidx.camera.core.internal.utils.b.f1684a;
        if (size.getHeight() * size.getWidth() < androidx.camera.core.internal.utils.b.a(f1211f)) {
            size = ((SmallDisplaySizeQuirk) this.f1217d.b) != null ? (Size) SmallDisplaySizeQuirk.f1023a.get(Build.MODEL.toUpperCase(Locale.US)) : null;
            if (size == null) {
                size = f1212g;
            }
        }
        if (size.getHeight() > size.getWidth()) {
            size = new Size(size.getHeight(), size.getWidth());
        }
        int height = size.getHeight() * size.getWidth();
        Size size3 = f1210e;
        if (height > size3.getHeight() * size3.getWidth()) {
            size = size3;
        }
        if (((ExtraCroppingQuirk) this.f1216c.b) != null && (sizeB = ExtraCroppingQuirk.b(SurfaceConfig$ConfigType.PRIV)) != null) {
            if (sizeB.getHeight() * sizeB.getWidth() > size.getHeight() * size.getWidth()) {
                return sizeB;
            }
        }
        return size;
    }

    public final Display c(boolean z) {
        Display[] displays = this.f1215a.getDisplays();
        if (displays.length == 1) {
            return displays[0];
        }
        Display displayD = d(displays, z);
        if (displayD == null && z) {
            displayD = d(displays, false);
        }
        if (displayD != null) {
            return displayD;
        }
        com.google.gson.internal.c.t("No display can be found from the input display manager!");
        return null;
    }

    public final Size e() {
        if (this.b != null) {
            return this.b;
        }
        this.b = a();
        return this.b;
    }
}
