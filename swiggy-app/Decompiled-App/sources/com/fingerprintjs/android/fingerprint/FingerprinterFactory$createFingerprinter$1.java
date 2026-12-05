package com.fingerprintjs.android.fingerprint;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.admin.DevicePolicyManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.hardware.input.InputManager;
import android.media.MediaCodecList;
import android.media.RingtoneManager;
import android.os.StatFs;
import com.facebook.appevents.codeless.i;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignalsProvider;
import com.fingerprintjs.android.fingerprint.info_providers.j;
import com.fingerprintjs.android.fingerprint.info_providers.l;
import com.fingerprintjs.android.fingerprint.info_providers.w;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/fingerprintjs/android/fingerprint/e;", "invoke", "()Lcom/fingerprintjs/android/fingerprint/e;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class FingerprinterFactory$createFingerprinter$1 extends Lambda implements Function0<e> {
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FingerprinterFactory$createFingerprinter$1(Context context) {
        super(0);
        this.b = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = d.f16428a;
        com.fingerprintjs.android.fingerprint.info_providers.e eVar = new com.fingerprintjs.android.fingerprint.info_providers.e();
        final Context context = this.b;
        Object objG = i.G(1000L, new Function0<ActivityManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createMemoryInfoProvider$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object systemService = context.getSystemService("activity");
                systemService.getClass();
                return (ActivityManager) systemService;
            }
        });
        if (objG instanceof Result.Failure) {
            objG = null;
        }
        ActivityManager activityManager = (ActivityManager) objG;
        Object objG2 = i.G(1000L, FingerprinterFactory$createMemoryInfoProvider$2.b);
        if (objG2 instanceof Result.Failure) {
            objG2 = null;
        }
        StatFs statFs = (StatFs) objG2;
        Object objG3 = i.G(1000L, new Function0<StatFs>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createMemoryInfoProvider$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                StatFs statFs2 = null;
                File externalFilesDir = context.getExternalFilesDir(null);
                if (externalFilesDir != null) {
                    if (!externalFilesDir.canRead()) {
                        externalFilesDir = null;
                    }
                    if (externalFilesDir != null) {
                        String absolutePath = externalFilesDir.getAbsolutePath();
                        absolutePath.getClass();
                        statFs2 = new StatFs(absolutePath);
                    }
                }
                statFs2.getClass();
                return statFs2;
            }
        });
        if (objG3 instanceof Result.Failure) {
            objG3 = null;
        }
        j jVar = new j(activityManager, statFs, (StatFs) objG3);
        Object objG4 = i.G(1000L, new Function0<SensorManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createSensorDataSource$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object systemService = context.getSystemService("sensor");
                systemService.getClass();
                return (SensorManager) systemService;
            }
        });
        if (objG4 instanceof Result.Failure) {
            objG4 = null;
        }
        com.fingerprintjs.android.fingerprint.info_providers.b bVar = new com.fingerprintjs.android.fingerprint.info_providers.b((SensorManager) objG4);
        Object objG5 = i.G(1000L, new Function0<InputManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createInputDevicesDataSource$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object systemService = context.getSystemService("input");
                systemService.getClass();
                return (InputManager) systemService;
            }
        });
        if (objG5 instanceof Result.Failure) {
            objG5 = null;
        }
        com.fingerprintjs.android.fingerprint.info_providers.b bVar2 = new com.fingerprintjs.android.fingerprint.info_providers.b((InputManager) objG5);
        com.fingerprintjs.android.fingerprint.info_providers.b bVar3 = new com.fingerprintjs.android.fingerprint.info_providers.b(context);
        com.fingerprintjs.android.fingerprint.info_providers.e eVar2 = new com.fingerprintjs.android.fingerprint.info_providers.e();
        Object objG6 = i.G(1000L, new Function0<ActivityManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createGpuInfoProvider$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object systemService = context.getSystemService("activity");
                systemService.getClass();
                return (ActivityManager) systemService;
            }
        });
        if (objG6 instanceof Result.Failure) {
            objG6 = null;
        }
        com.fingerprintjs.android.fingerprint.info_providers.b bVar4 = new com.fingerprintjs.android.fingerprint.info_providers.b((ActivityManager) objG6);
        com.fingerprintjs.android.fingerprint.info_providers.e eVar3 = new com.fingerprintjs.android.fingerprint.info_providers.e();
        Object objG7 = i.G(1000L, FingerprinterFactory$createCodecInfoProvider$1.b);
        if (objG7 instanceof Result.Failure) {
            objG7 = null;
        }
        com.fingerprintjs.android.fingerprint.info_providers.b bVar5 = new com.fingerprintjs.android.fingerprint.info_providers.b((MediaCodecList) objG7);
        Object objG8 = i.G(1000L, new Function0<DevicePolicyManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createDeviceSecurityProvider$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object systemService = context.getSystemService("device_policy");
                systemService.getClass();
                return (DevicePolicyManager) systemService;
            }
        });
        if (objG8 instanceof Result.Failure) {
            objG8 = null;
        }
        DevicePolicyManager devicePolicyManager = (DevicePolicyManager) objG8;
        Object objG9 = i.G(1000L, new Function0<KeyguardManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createDeviceSecurityProvider$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Object systemService = context.getSystemService("keyguard");
                systemService.getClass();
                return (KeyguardManager) systemService;
            }
        });
        if (objG9 instanceof Result.Failure) {
            objG9 = null;
        }
        l lVar = new l(devicePolicyManager, (KeyguardManager) objG9);
        Object objG10 = i.G(1000L, new Function0<PackageManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createPackageManagerDataSource$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PackageManager packageManager = context.getPackageManager();
                packageManager.getClass();
                return packageManager;
            }
        });
        if (objG10 instanceof Result.Failure) {
            objG10 = null;
        }
        w wVar = new w((PackageManager) objG10);
        Object objG11 = i.G(1000L, new Function0<ContentResolver>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createSettingsDataSource$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContentResolver contentResolver = context.getContentResolver();
                contentResolver.getClass();
                return contentResolver;
            }
        });
        if (objG11 instanceof Result.Failure) {
            objG11 = null;
        }
        com.fingerprintjs.android.fingerprint.info_providers.b bVar6 = new com.fingerprintjs.android.fingerprint.info_providers.b((ContentResolver) objG11);
        Object objG12 = i.G(1000L, new Function0<RingtoneManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createDevicePersonalizationDataSource$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new RingtoneManager(context);
            }
        });
        if (objG12 instanceof Result.Failure) {
            objG12 = null;
        }
        RingtoneManager ringtoneManager = (RingtoneManager) objG12;
        Object objG13 = i.G(1000L, new Function0<AssetManager>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createDevicePersonalizationDataSource$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                AssetManager assets = context.getAssets();
                assets.getClass();
                return assets;
            }
        });
        if (objG13 instanceof Result.Failure) {
            objG13 = null;
        }
        AssetManager assetManager = (AssetManager) objG13;
        Object objG14 = i.G(1000L, new Function0<Configuration>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createDevicePersonalizationDataSource$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Resources resources = context.getResources();
                resources.getClass();
                Configuration configuration = resources.getConfiguration();
                configuration.getClass();
                return configuration;
            }
        });
        if (objG14 instanceof Result.Failure) {
            objG14 = null;
        }
        j jVar2 = new j(ringtoneManager, assetManager, (Configuration) objG14);
        Object objG15 = i.G(1000L, new Function0<androidx.core.hardware.fingerprint.b>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createFingerprintSensorStatusProvider$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return new androidx.core.hardware.fingerprint.b(context);
            }
        });
        if (objG15 instanceof Result.Failure) {
            objG15 = null;
        }
        FingerprintingSignalsProvider fingerprintingSignalsProvider = new FingerprintingSignalsProvider(eVar, jVar, bVar, bVar2, bVar3, eVar2, bVar4, eVar3, bVar5, lVar, wVar, bVar6, jVar2, new com.fingerprintjs.android.fingerprint.info_providers.b((androidx.core.hardware.fingerprint.b) objG15));
        Object objG16 = i.G(1000L, new Function0<ContentResolver>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createGsfIdProvider$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContentResolver contentResolver = context.getContentResolver();
                contentResolver.getClass();
                return contentResolver;
            }
        });
        if (objG16 instanceof Result.Failure) {
            objG16 = null;
        }
        com.fingerprintjs.android.fingerprint.device_id_providers.a aVar = new com.fingerprintjs.android.fingerprint.device_id_providers.a((ContentResolver) objG16);
        Object objG17 = i.G(1000L, new Function0<ContentResolver>() { // from class: com.fingerprintjs.android.fingerprint.FingerprinterFactory$createAndroidIdProvider$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ContentResolver contentResolver = context.getContentResolver();
                contentResolver.getClass();
                return contentResolver;
            }
        });
        return new e(fingerprintingSignalsProvider, new com.fingerprintjs.android.fingerprint.device_id_signals.b(aVar, new com.fingerprintjs.android.fingerprint.device_id_providers.a((ContentResolver) (objG17 instanceof Result.Failure ? null : objG17)), new com.fingerprintjs.android.fingerprint.device_id_providers.b()));
    }
}
