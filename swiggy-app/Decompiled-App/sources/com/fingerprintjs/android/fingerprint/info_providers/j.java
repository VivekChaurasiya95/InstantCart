package com.fingerprintjs.android.fingerprint.info_providers;

import android.app.ActivityManager;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.StatFs;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Result;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements i, r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f16447a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f16448c;

    public /* synthetic */ j(Object obj, Object obj2, Object obj3) {
        this.f16447a = obj;
        this.b = obj2;
        this.f16448c = obj3;
    }

    public String[] a() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<String[]>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DevicePersonalizationInfoProviderImpl$availableLocales$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                AssetManager assetManager = (AssetManager) this.b.b;
                assetManager.getClass();
                String[] locales = assetManager.getLocales();
                locales.getClass();
                ArrayList arrayList = new ArrayList(locales.length);
                for (String str : locales) {
                    arrayList.add(String.valueOf(str));
                }
                return (String[]) arrayList.toArray(new String[0]);
            }
        });
        String[] strArr = new String[0];
        if (objG instanceof Result.Failure) {
            objG = strArr;
        }
        return (String[]) objG;
    }

    public String b() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, DevicePersonalizationInfoProviderImpl$defaultLanguage$1.b);
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public long c() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<Long>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.MemInfoProviderImpl$freeExternalStorageSpace$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                StatFs statFs = (StatFs) this.b.f16448c;
                statFs.getClass();
                return Long.valueOf(statFs.getFreeBytes());
            }
        });
        if (objG instanceof Result.Failure) {
            objG = 0L;
        }
        return ((Number) objG).longValue();
    }

    public long d() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<Long>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.MemInfoProviderImpl$freeInternalStorageSpace$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                StatFs statFs = (StatFs) this.b.b;
                statFs.getClass();
                return Long.valueOf(statFs.getFreeBytes());
            }
        });
        if (objG instanceof Result.Failure) {
            objG = 0L;
        }
        return ((Number) objG).longValue();
    }

    public String e() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DevicePersonalizationInfoProviderImpl$regionCountry$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Configuration configuration = (Configuration) this.b.f16448c;
                configuration.getClass();
                Locale locale = configuration.locale;
                locale.getClass();
                String country = locale.getCountry();
                country.getClass();
                return country;
            }
        });
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public String f() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DevicePersonalizationInfoProviderImpl$ringtoneSource$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                RingtoneManager ringtoneManager = (RingtoneManager) this.b.f16447a;
                ringtoneManager.getClass();
                Uri ringtoneUri = ringtoneManager.getRingtoneUri(0);
                ringtoneUri.getClass();
                String string = ringtoneUri.toString();
                string.getClass();
                return string;
            }
        });
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public String g() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, DevicePersonalizationInfoProviderImpl$timezone$1.b);
        if (objG instanceof Result.Failure) {
            objG = "";
        }
        return (String) objG;
    }

    public long h() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<Long>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.MemInfoProviderImpl$totalExternalStorageSpace$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                StatFs statFs = (StatFs) this.b.f16448c;
                statFs.getClass();
                return Long.valueOf(statFs.getTotalBytes());
            }
        });
        if (objG instanceof Result.Failure) {
            objG = 0L;
        }
        return ((Number) objG).longValue();
    }

    public long i() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<Long>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.MemInfoProviderImpl$totalInternalStorageSpace$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                StatFs statFs = (StatFs) this.b.b;
                statFs.getClass();
                return Long.valueOf(statFs.getTotalBytes());
            }
        });
        if (objG instanceof Result.Failure) {
            objG = 0L;
        }
        return ((Number) objG).longValue();
    }

    public long j() {
        Object objG = com.facebook.appevents.codeless.i.G(1000L, new Function0<Long>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.MemInfoProviderImpl$totalRAM$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ActivityManager activityManager = (ActivityManager) this.b.f16447a;
                activityManager.getClass();
                activityManager.getMemoryInfo(memoryInfo);
                return Long.valueOf(memoryInfo.totalMem);
            }
        });
        if (objG instanceof Result.Failure) {
            objG = 0L;
        }
        return ((Number) objG).longValue();
    }
}
