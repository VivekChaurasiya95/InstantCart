package androidx.camera.core.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.camera.core.q f1423a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new s0(2));
        f1423a = new androidx.camera.core.q(linkedHashSet);
    }

    public static void a(Context context, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar, androidx.camera.core.q qVar) throws CameraValidator$CameraIdListIncorrectException {
        Integer numB;
        int i2 = 0;
        IllegalArgumentException illegalArgumentException = null;
        if (Build.VERSION.SDK_INT >= 34 && androidx.camera.camera2.internal.compat.params.a.a(context) != 0) {
            LinkedHashSet linkedHashSetE = aVar.E();
            if (linkedHashSetE.isEmpty()) {
                throw new CameraValidator$CameraIdListIncorrectException("No cameras available", 0, null);
            }
            in.swiggy.android.instamart_widgets.di.b.s("CameraValidator", "Virtual device with ID: " + androidx.camera.camera2.internal.compat.params.a.a(context) + " has " + linkedHashSetE.size() + " cameras. Skipping validation.");
            return;
        }
        if (qVar != null) {
            try {
                numB = qVar.b();
                if (numB == null) {
                    in.swiggy.android.instamart_widgets.di.b.h0("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e2) {
                in.swiggy.android.instamart_widgets.di.b.v("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e2);
                return;
            }
        } else {
            numB = null;
        }
        in.swiggy.android.instamart_widgets.di.b.s("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + numB);
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (qVar == null || numB.intValue() == 1)) {
                androidx.camera.core.q.f1851c.c(aVar.E());
                i2 = 1;
            }
        } catch (IllegalArgumentException e3) {
            illegalArgumentException = e3;
            in.swiggy.android.instamart_widgets.di.b.i0("CameraValidator", "Camera LENS_FACING_BACK verification failed", illegalArgumentException);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (qVar == null || numB.intValue() == 0)) {
                androidx.camera.core.q.b.c(aVar.E());
                i2++;
            }
        } catch (IllegalArgumentException e4) {
            illegalArgumentException = e4;
            in.swiggy.android.instamart_widgets.di.b.i0("CameraValidator", "Camera LENS_FACING_FRONT verification failed", illegalArgumentException);
        }
        try {
            f1423a.c(aVar.E());
            in.swiggy.android.instamart_widgets.di.b.s("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i2++;
        } catch (IllegalArgumentException unused) {
        }
        if (illegalArgumentException == null) {
            return;
        }
        in.swiggy.android.instamart_widgets.di.b.u("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + aVar.E());
        throw new CameraValidator$CameraIdListIncorrectException("Expected camera missing from device.", i2, illegalArgumentException);
    }
}
