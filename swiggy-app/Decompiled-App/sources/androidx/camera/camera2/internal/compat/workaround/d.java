package androidx.camera.camera2.internal.compat.workaround;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;

/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static void a(int i2, androidx.camera.camera2.impl.a aVar) {
        if (((ImageCapturePixelHDRPlusQuirk) androidx.camera.camera2.internal.compat.quirk.b.f1028a.b(ImageCapturePixelHDRPlusQuirk.class)) == null) {
            return;
        }
        if (i2 == 0) {
            CaptureRequest.Key key = CaptureRequest.CONTROL_ENABLE_ZSL;
            Boolean bool = Boolean.TRUE;
            aVar.b.r(androidx.camera.camera2.impl.b.q0(key), bool);
            return;
        }
        if (i2 != 1) {
            return;
        }
        CaptureRequest.Key key2 = CaptureRequest.CONTROL_ENABLE_ZSL;
        Boolean bool2 = Boolean.FALSE;
        aVar.b.r(androidx.camera.camera2.impl.b.q0(key2), bool2);
    }
}
