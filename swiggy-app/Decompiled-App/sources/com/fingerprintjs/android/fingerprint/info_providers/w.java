package com.fingerprintjs.android.fingerprint.info_providers;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PackageManager f16460a;

    public w(PackageManager packageManager) {
        this.f16460a = packageManager;
    }

    public static final int a(w wVar, PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? (int) packageInfo.getLongVersionCode() : packageInfo.versionCode;
    }

    public final List b() {
        Object objG = com.facebook.appevents.codeless.i.G(3000L, new Function0<List<? extends t>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.PackageManagerDataSourceImpl$getApplicationsList$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PackageManager packageManager = this.b.f16460a;
                packageManager.getClass();
                List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(128);
                installedApplications.getClass();
                List<ApplicationInfo> list = installedApplications;
                ArrayList arrayList = new ArrayList(b0.q(list, 10));
                for (ApplicationInfo applicationInfo : list) {
                    applicationInfo.getClass();
                    String str = applicationInfo.packageName;
                    str.getClass();
                    arrayList.add(new t(str));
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

    public final List c() {
        Object objG = com.facebook.appevents.codeless.i.G(3000L, new Function0<List<? extends u>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.PackageManagerDataSourceImpl$getApplicationsListAllDetails$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PackageInfo packageInfo;
                w wVar = this.b;
                PackageManager packageManager = wVar.f16460a;
                packageManager.getClass();
                List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(128);
                installedApplications.getClass();
                List<ApplicationInfo> list = installedApplications;
                ArrayList arrayList = new ArrayList(b0.q(list, 10));
                for (ApplicationInfo applicationInfo : list) {
                    try {
                        packageInfo = packageManager.getPackageInfo(applicationInfo.packageName, 0);
                    } catch (Exception unused) {
                        packageInfo = null;
                    }
                    applicationInfo.getClass();
                    String str = applicationInfo.packageName;
                    str.getClass();
                    String str2 = packageInfo != null ? packageInfo.versionName : null;
                    String str3 = str2 == null ? "" : str2;
                    int iA = packageInfo != null ? w.a(wVar, packageInfo) : 0;
                    long j2 = packageInfo != null ? packageInfo.firstInstallTime : 0L;
                    long j3 = packageInfo != null ? packageInfo.lastUpdateTime : 0L;
                    String str4 = applicationInfo.sourceDir;
                    String str5 = str4 == null ? "" : str4;
                    String str6 = applicationInfo.dataDir;
                    arrayList.add(new u(str, str3, iA, j2, j3, str5, str6 == null ? "" : str6, applicationInfo.targetSdkVersion));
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

    public final List d() {
        Object objG = com.facebook.appevents.codeless.i.G(3000L, new Function0<List<? extends t>>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.PackageManagerDataSourceImpl$getSystemApplicationsList$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PackageManager packageManager = this.b.f16460a;
                packageManager.getClass();
                List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(128);
                installedApplications.getClass();
                ArrayList<ApplicationInfo> arrayList = new ArrayList();
                for (Object obj : installedApplications) {
                    ApplicationInfo applicationInfo = (ApplicationInfo) obj;
                    applicationInfo.getClass();
                    String str = applicationInfo.sourceDir;
                    str.getClass();
                    if (StringsKt.K(str, "/system/", false)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                for (ApplicationInfo applicationInfo2 : arrayList) {
                    applicationInfo2.getClass();
                    String str2 = applicationInfo2.packageName;
                    str2.getClass();
                    arrayList2.add(new t(str2));
                }
                return arrayList2;
            }
        });
        EmptyList emptyList = EmptyList.f87280a;
        if (objG instanceof Result.Failure) {
            objG = emptyList;
        }
        return (List) objG;
    }
}
