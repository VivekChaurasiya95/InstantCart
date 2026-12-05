package com.fingerprintjs.android.fingerprint.info_providers;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ConfigurationInfo;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.input.InputManager;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.provider.Settings;
import android.view.InputDevice;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements a, f, m, n, p, y, z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16442a;

    public b(Context context) {
        context.getClass();
        this.f16442a = context;
    }

    public String a() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.BatteryInfoProviderImpl$batteryHealth$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Intent intentRegisterReceiver = ((Context) this.b.f16442a).registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                intentRegisterReceiver.getClass();
                int intExtra = intentRegisterReceiver.getIntExtra("health", -1);
                if (intExtra == -1) {
                    return "";
                }
                switch (intExtra) {
                    case 2:
                        return "good";
                    case 3:
                        return "overheat";
                    case 4:
                        return "dead";
                    case 5:
                        return "over voltage";
                    case 6:
                        return "unspecified failure";
                    case 7:
                        return "cold";
                    default:
                        return "unknown";
                }
            }
        });
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public String b() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.BatteryInfoProviderImpl$batteryTotalCapacity$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws IllegalAccessException, InstantiationException, InvocationTargetException {
                Object objInvoke = Class.forName("com.android.internal.os.PowerProfile").getMethod("getBatteryCapacity", null).invoke(Class.forName("com.android.internal.os.PowerProfile").getConstructor(Context.class).newInstance((Context) this.b.f16442a), null);
                objInvoke.getClass();
                return String.valueOf(((Double) objInvoke).doubleValue());
            }
        });
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public List c() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<List<? extends q>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.CodecInfoProviderImpl$codecsList$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                MediaCodecList mediaCodecList = (MediaCodecList) this.b.f16442a;
                mediaCodecList.getClass();
                MediaCodecInfo[] codecInfos = mediaCodecList.getCodecInfos();
                codecInfos.getClass();
                ArrayList arrayList = new ArrayList(codecInfos.length);
                for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                    mediaCodecInfo.getClass();
                    String name = mediaCodecInfo.getName();
                    name.getClass();
                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                    supportedTypes.getClass();
                    ArrayList arrayList2 = new ArrayList(supportedTypes.length);
                    for (String str : supportedTypes) {
                        arrayList2.add(String.valueOf(str));
                    }
                    arrayList.add(new q(name, arrayList2));
                }
                return arrayList;
            }
        });
        EmptyList emptyList = EmptyList.f87280a;
        if (objG instanceof Result.Failure) {
            objG = emptyList;
        }
        return (List) objG;
    }

    public String d(final String str) {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSourceImpl$extractGlobalSettingsParam$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContentResolver contentResolver = (ContentResolver) this.b.f16442a;
                contentResolver.getClass();
                String string = Settings.Global.getString(contentResolver, str);
                string.getClass();
                return string;
            }
        });
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public String e(final String str) {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSourceImpl$extractSecureSettingsParam$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContentResolver contentResolver = (ContentResolver) this.b.f16442a;
                contentResolver.getClass();
                String string = Settings.Secure.getString(contentResolver, str);
                string.getClass();
                return string;
            }
        });
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public String f(final String str) {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSourceImpl$extractSystemSettingsParam$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContentResolver contentResolver = (ContentResolver) this.b.f16442a;
                contentResolver.getClass();
                String string = Settings.System.getString(contentResolver, str);
                string.getClass();
                return string;
            }
        });
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public List g() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<List<? extends o>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.InputDevicesDataSourceImpl$getInputDeviceData$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                InputManager inputManager = (InputManager) this.b.f16442a;
                inputManager.getClass();
                int[] inputDeviceIds = inputManager.getInputDeviceIds();
                inputDeviceIds.getClass();
                ArrayList arrayList = new ArrayList(inputDeviceIds.length);
                for (int i2 : inputDeviceIds) {
                    InputDevice inputDevice = inputManager.getInputDevice(i2);
                    inputDevice.getClass();
                    String strValueOf = String.valueOf(inputDevice.getVendorId());
                    String name = inputDevice.getName();
                    name.getClass();
                    arrayList.add(new o(name, strValueOf));
                }
                return arrayList;
            }
        });
        EmptyList emptyList = EmptyList.f87280a;
        if (objG instanceof Result.Failure) {
            objG = emptyList;
        }
        return (List) objG;
    }

    public FingerprintSensorStatus h() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<FingerprintSensorStatus>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.FingerprintSensorInfoProviderImpl$getStatus$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                androidx.core.hardware.fingerprint.b bVar = (androidx.core.hardware.fingerprint.b) this.b.f16442a;
                bVar.getClass();
                FingerprintManager fingerprintManagerA = androidx.core.hardware.fingerprint.a.a(bVar.f9793a);
                if (fingerprintManagerA == null || !androidx.core.hardware.fingerprint.a.c(fingerprintManagerA)) {
                    return FingerprintSensorStatus.NOT_SUPPORTED;
                }
                FingerprintManager fingerprintManagerA2 = androidx.core.hardware.fingerprint.a.a(bVar.f9793a);
                return (fingerprintManagerA2 == null || !androidx.core.hardware.fingerprint.a.b(fingerprintManagerA2)) ? FingerprintSensorStatus.SUPPORTED : FingerprintSensorStatus.ENABLED;
            }
        });
        FingerprintSensorStatus fingerprintSensorStatus = FingerprintSensorStatus.UNKNOWN;
        if (objG instanceof Result.Failure) {
            objG = fingerprintSensorStatus;
        }
        return (FingerprintSensorStatus) objG;
    }

    public String i() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.GpuInfoProviderImpl$glesVersion$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ActivityManager activityManager = (ActivityManager) this.b.f16442a;
                activityManager.getClass();
                ConfigurationInfo deviceConfigurationInfo = activityManager.getDeviceConfigurationInfo();
                deviceConfigurationInfo.getClass();
                String glEsVersion = deviceConfigurationInfo.getGlEsVersion();
                glEsVersion.getClass();
                return glEsVersion;
            }
        });
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public List j() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<List<? extends x>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.SensorDataSourceImpl$sensors$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                SensorManager sensorManager = (SensorManager) this.b.f16442a;
                sensorManager.getClass();
                List<Sensor> sensorList = sensorManager.getSensorList(-1);
                sensorList.getClass();
                List<Sensor> list = sensorList;
                ArrayList arrayList = new ArrayList(b0.q(list, 10));
                for (Sensor sensor : list) {
                    sensor.getClass();
                    String name = sensor.getName();
                    name.getClass();
                    String vendor = sensor.getVendor();
                    vendor.getClass();
                    arrayList.add(new x(name, vendor));
                }
                return arrayList;
            }
        });
        EmptyList emptyList = EmptyList.f87280a;
        if (objG instanceof Result.Failure) {
            objG = emptyList;
        }
        return (List) objG;
    }

    public /* synthetic */ b(Object obj) {
        this.f16442a = obj;
    }
}
