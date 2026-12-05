package androidx.camera.core.impl;

import android.hardware.camera2.CaptureResult;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public interface m {
    default void a(androidx.camera.core.impl.utils.k kVar) {
        int i2;
        ArrayList arrayList = kVar.f1612a;
        CameraCaptureMetaData$FlashState cameraCaptureMetaData$FlashStateC = c();
        if (cameraCaptureMetaData$FlashStateC == CameraCaptureMetaData$FlashState.UNKNOWN) {
            return;
        }
        int i3 = androidx.camera.core.impl.utils.h.f1605a[cameraCaptureMetaData$FlashStateC.ordinal()];
        if (i3 == 1) {
            i2 = 0;
        } else if (i3 == 2) {
            i2 = 32;
        } else {
            if (i3 != 3) {
                in.swiggy.android.instamart_widgets.di.b.h0("ExifData", "Unknown flash state: " + cameraCaptureMetaData$FlashStateC);
                return;
            }
            i2 = 1;
        }
        if ((i2 & 1) == 1) {
            kVar.c("LightSource", String.valueOf(4), arrayList);
        }
        kVar.c("Flash", String.valueOf(i2), arrayList);
    }

    s1 b();

    CameraCaptureMetaData$FlashState c();

    long getTimestamp();

    default CaptureResult n() {
        return null;
    }

    CameraCaptureMetaData$AfState o();

    CameraCaptureMetaData$AwbState r();

    CameraCaptureMetaData$AeState x();
}
