package androidx.camera.core.impl.utils;

import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
public abstract class SurfaceUtil {
    static {
        System.loadLibrary("surface_util_jni");
    }

    public static com.moengage.core.internal.utils.a a(Surface surface) {
        int[] iArrNativeGetSurfaceInfo = nativeGetSurfaceInfo(surface);
        com.moengage.core.internal.utils.a aVar = new com.moengage.core.internal.utils.a(5);
        int i2 = iArrNativeGetSurfaceInfo[0];
        int i3 = iArrNativeGetSurfaceInfo[1];
        int i4 = iArrNativeGetSurfaceInfo[2];
        return aVar;
    }

    private static native int[] nativeGetSurfaceInfo(Surface surface);
}
