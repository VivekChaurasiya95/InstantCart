package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import androidx.camera.camera2.internal.a0;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public class s extends in.swiggy.android.mndutils.n {
    public static boolean S(RuntimeException runtimeException) {
        StackTraceElement[] stackTrace;
        if (Build.VERSION.SDK_INT == 28) {
            if ((!runtimeException.getClass().equals(RuntimeException.class) || (stackTrace = runtimeException.getStackTrace()) == null || stackTrace.length < 0) ? false : "_enableShutterSound".equals(stackTrace[0].getMethodName())) {
                return true;
            }
        }
        return false;
    }

    @Override // in.swiggy.android.mndutils.n
    public void L(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws CameraAccessExceptionCompat {
        try {
            try {
                ((CameraManager) this.b).openCamera(str, executor, stateCallback);
            } catch (SecurityException e2) {
                throw e2;
            }
        } catch (CameraAccessException e3) {
            throw new CameraAccessExceptionCompat(e3);
        } catch (IllegalArgumentException | SecurityException e4) {
        } catch (RuntimeException e5) {
            if (!S(e5)) {
                throw e5;
            }
            throw new CameraAccessExceptionCompat(e5);
        }
    }

    @Override // in.swiggy.android.mndutils.n
    public final void N(androidx.camera.core.impl.utils.executor.k kVar, a0 a0Var) {
        ((CameraManager) this.b).registerAvailabilityCallback(kVar, a0Var);
    }

    @Override // in.swiggy.android.mndutils.n
    public final void R(CameraManager.AvailabilityCallback availabilityCallback) {
        ((CameraManager) this.b).unregisterAvailabilityCallback(availabilityCallback);
    }

    @Override // in.swiggy.android.mndutils.n
    public CameraCharacteristics l(String str) throws CameraAccessExceptionCompat {
        try {
            return super.l(str);
        } catch (RuntimeException e2) {
            if (S(e2)) {
                throw new CameraAccessExceptionCompat(e2);
            }
            throw e2;
        }
    }
}
