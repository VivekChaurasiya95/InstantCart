package androidx.camera.camera2.internal.compat;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class l {
    public final f.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f974c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f973a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public org.jose4j.jwa.e f975d = null;

    public l(CameraCharacteristics cameraCharacteristics, String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.b = new k(cameraCharacteristics);
        } else {
            this.b = new f.b(cameraCharacteristics);
        }
        this.f974c = str;
    }

    public final Object a(CameraCharacteristics.Key key) {
        if (key.equals(CameraCharacteristics.SENSOR_ORIENTATION)) {
            return ((CameraCharacteristics) this.b.f27420a).get(key);
        }
        synchronized (this) {
            try {
                Object obj = this.f973a.get(key);
                if (obj != null) {
                    return obj;
                }
                Object obj2 = ((CameraCharacteristics) this.b.f27420a).get(key);
                if (obj2 != null) {
                    this.f973a.put(key, obj2);
                }
                return obj2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final org.jose4j.jwa.e b() {
        if (this.f975d == null) {
            try {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) a(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                if (streamConfigurationMap == null) {
                    com.google.gson.internal.c.t("StreamConfigurationMap is null!");
                    return null;
                }
                this.f975d = new org.jose4j.jwa.e(streamConfigurationMap, new in.swiggy.android.web.intentChooser.a(this.f974c));
            } catch (AssertionError | NullPointerException e2) {
                com.google.gson.internal.c.t(e2.getMessage());
                return null;
            }
        }
        return this.f975d;
    }

    public final boolean c() {
        if (Build.VERSION.SDK_INT >= 34) {
            int[] iArr = (int[]) ((CameraCharacteristics) this.b.f27420a).get(CameraCharacteristics.CONTROL_AVAILABLE_SETTINGS_OVERRIDES);
            if (iArr != null) {
                for (int i2 : iArr) {
                    if (i2 == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
