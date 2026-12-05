package androidx.camera.camera2.internal;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CaptureResult;
import android.view.Surface;
import androidx.camera.core.CameraState$Type;
import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfMode;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.CameraCaptureMetaData$FlashState;
import androidx.camera.core.impl.utils.ExifData$WhiteBalanceMode;
import androidx.lifecycle.MutableLiveData;
import java.nio.BufferUnderflowException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bouncycastle.crypto.digests.Blake2xsDigest;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements androidx.camera.core.impl.m, androidx.camera.core.impl.utils.futures.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f1055a;
    public final Object b;

    public e(Context context, Object obj, LinkedHashSet linkedHashSet) {
        in.swiggy.android.discovery.sheets.a aVar = new in.swiggy.android.discovery.sheets.a(1);
        this.f1055a = new HashMap();
        this.b = aVar;
        androidx.camera.camera2.internal.compat.r rVarA = obj instanceof androidx.camera.camera2.internal.compat.r ? (androidx.camera.camera2.internal.compat.r) obj : androidx.camera.camera2.internal.compat.r.a(context, androidx.camera.core.impl.utils.p.A());
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ((HashMap) this.f1055a).put(str, new h2(context, str, rVarA, (in.swiggy.android.discovery.sheets.a) this.b));
        }
    }

    @Override // androidx.camera.core.impl.m
    public void a(androidx.camera.core.impl.utils.k kVar) {
        String strValueOf;
        CaptureResult captureResult = (CaptureResult) this.b;
        super.a(kVar);
        ArrayList arrayList = kVar.f1612a;
        try {
            Integer num = (Integer) captureResult.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                kVar.d(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
            in.swiggy.android.instamart_widgets.di.b.h0("C2CameraCaptureResult", "Failed to get JPEG orientation.");
        }
        Long l2 = (Long) captureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l2 != null) {
            kVar.c("ExposureTime", String.valueOf(l2.longValue() / 1.0E9d), arrayList);
        }
        Float f2 = (Float) captureResult.get(CaptureResult.LENS_APERTURE);
        if (f2 != null) {
            kVar.c("FNumber", String.valueOf(f2.floatValue()), arrayList);
        }
        Integer numValueOf = (Integer) captureResult.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            Integer num2 = (Integer) captureResult.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
            if (num2 != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num2.intValue() / 100.0f)));
            }
            int iIntValue = numValueOf.intValue();
            kVar.c("SensitivityType", String.valueOf(3), arrayList);
            kVar.c("PhotographicSensitivity", String.valueOf(Math.min(Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, iIntValue)), arrayList);
        }
        Float f3 = (Float) captureResult.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f3 != null) {
            kVar.c("FocalLength", ((long) (f3.floatValue() * 1000.0f)) + "/1000", arrayList);
        }
        Integer num3 = (Integer) captureResult.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            ExifData$WhiteBalanceMode exifData$WhiteBalanceMode = ExifData$WhiteBalanceMode.AUTO;
            if (num3.intValue() == 0) {
                exifData$WhiteBalanceMode = ExifData$WhiteBalanceMode.MANUAL;
            }
            int iOrdinal = exifData$WhiteBalanceMode.ordinal();
            if (iOrdinal != 0) {
                strValueOf = iOrdinal != 1 ? null : String.valueOf(1);
            } else {
                strValueOf = String.valueOf(0);
            }
            kVar.c("WhiteBalance", strValueOf, arrayList);
        }
    }

    @Override // androidx.camera.core.impl.m
    public androidx.camera.core.impl.s1 b() {
        return (androidx.camera.core.impl.s1) this.f1055a;
    }

    @Override // androidx.camera.core.impl.m
    public CameraCaptureMetaData$FlashState c() {
        Integer num = (Integer) ((CaptureResult) this.b).get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return CameraCaptureMetaData$FlashState.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return CameraCaptureMetaData$FlashState.NONE;
        }
        if (iIntValue == 2) {
            return CameraCaptureMetaData$FlashState.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return CameraCaptureMetaData$FlashState.FIRED;
        }
        in.swiggy.android.instamart_widgets.di.b.u("C2CameraCaptureResult", "Undefined flash state: " + num);
        return CameraCaptureMetaData$FlashState.UNKNOWN;
    }

    public void d() {
        io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) this.f1055a;
        if (cVar != null) {
            ((AtomicBoolean) cVar.f85983c).set(true);
            ((ScheduledFuture) cVar.b).cancel(true);
        }
        this.f1055a = null;
    }

    public CameraCaptureMetaData$AfMode e() {
        Integer num = (Integer) ((CaptureResult) this.b).get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return CameraCaptureMetaData$AfMode.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return CameraCaptureMetaData$AfMode.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return CameraCaptureMetaData$AfMode.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                in.swiggy.android.instamart_widgets.di.b.u("C2CameraCaptureResult", "Undefined af mode: " + num);
                return CameraCaptureMetaData$AfMode.UNKNOWN;
            }
        }
        return CameraCaptureMetaData$AfMode.OFF;
    }

    @Override // androidx.camera.core.impl.m
    public long getTimestamp() {
        Long l2 = (Long) ((CaptureResult) this.b).get(CaptureResult.SENSOR_TIMESTAMP);
        if (l2 == null) {
            return -1L;
        }
        return l2.longValue();
    }

    @Override // androidx.camera.core.impl.m
    public CaptureResult n() {
        return (CaptureResult) this.b;
    }

    @Override // androidx.camera.core.impl.m
    public CameraCaptureMetaData$AfState o() {
        Integer num = (Integer) ((CaptureResult) this.b).get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return CameraCaptureMetaData$AfState.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                return CameraCaptureMetaData$AfState.INACTIVE;
            case 1:
            case 3:
                return CameraCaptureMetaData$AfState.SCANNING;
            case 2:
                return CameraCaptureMetaData$AfState.PASSIVE_FOCUSED;
            case 4:
                return CameraCaptureMetaData$AfState.LOCKED_FOCUSED;
            case 5:
                return CameraCaptureMetaData$AfState.LOCKED_NOT_FOCUSED;
            case 6:
                return CameraCaptureMetaData$AfState.PASSIVE_NOT_FOCUSED;
            default:
                in.swiggy.android.instamart_widgets.di.b.u("C2CameraCaptureResult", "Undefined af state: " + num);
                return CameraCaptureMetaData$AfState.UNKNOWN;
        }
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onFailure(Throwable th) {
        throw new IllegalStateException("Future should never fail. Did it get completed by GC?", th);
    }

    @Override // androidx.camera.core.impl.utils.futures.c
    public void onSuccess(Object obj) {
        ((Surface) this.f1055a).release();
        ((SurfaceTexture) this.b).release();
    }

    @Override // androidx.camera.core.impl.m
    public CameraCaptureMetaData$AwbState r() {
        Integer num = (Integer) ((CaptureResult) this.b).get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return CameraCaptureMetaData$AwbState.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return CameraCaptureMetaData$AwbState.INACTIVE;
        }
        if (iIntValue == 1) {
            return CameraCaptureMetaData$AwbState.METERING;
        }
        if (iIntValue == 2) {
            return CameraCaptureMetaData$AwbState.CONVERGED;
        }
        if (iIntValue == 3) {
            return CameraCaptureMetaData$AwbState.LOCKED;
        }
        in.swiggy.android.instamart_widgets.di.b.u("C2CameraCaptureResult", "Undefined awb state: " + num);
        return CameraCaptureMetaData$AwbState.UNKNOWN;
    }

    @Override // androidx.camera.core.impl.m
    public CameraCaptureMetaData$AeState x() {
        Integer num = (Integer) ((CaptureResult) this.b).get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return CameraCaptureMetaData$AeState.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return CameraCaptureMetaData$AeState.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return CameraCaptureMetaData$AeState.CONVERGED;
            }
            if (iIntValue == 3) {
                return CameraCaptureMetaData$AeState.LOCKED;
            }
            if (iIntValue == 4) {
                return CameraCaptureMetaData$AeState.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                in.swiggy.android.instamart_widgets.di.b.u("C2CameraCaptureResult", "Undefined ae state: " + num);
                return CameraCaptureMetaData$AeState.UNKNOWN;
            }
        }
        return CameraCaptureMetaData$AeState.SEARCHING;
    }

    public e(androidx.camera.core.impl.a0 a0Var) {
        this.f1055a = a0Var;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.b = mutableLiveData;
        mutableLiveData.postValue(new androidx.camera.core.d(CameraState$Type.CLOSED, null));
    }

    public /* synthetic */ e(Object obj, Object obj2) {
        this.f1055a = obj;
        this.b = obj2;
    }

    public e(g0 g0Var) {
        this.b = g0Var;
        this.f1055a = null;
    }
}
