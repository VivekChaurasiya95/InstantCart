package in.swiggy.android.nux.utils;

import android.app.Application;
import android.content.SharedPreferences;
import android.provider.Settings;
import com.appsflyer.AppsFlyerLib;
import com.bumptech.glide.d;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.internal.appset.zzr;
import com.google.android.gms.tasks.Task;
import defpackage.e;
import in.swiggy.android.commons.utils.w;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.m;
import kotlin.l;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Application f61017a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f61018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f61019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f61020e;

    public c(Application application, dagger.a aVar, dagger.a aVar2, dagger.a aVar3) {
        application.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f61017a = application;
        this.b = aVar;
        this.f61018c = aVar2;
        this.f61019d = aVar3;
        this.f61020e = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 20));
    }

    public final String a() {
        Application application = this.f61017a;
        application.getClass();
        try {
            String string = Settings.Secure.getString(application.getContentResolver(), "android_id");
            string.getClass();
            return string;
        } catch (Exception e2) {
            w.d(e2.getMessage());
            return "";
        }
    }

    public final String b() {
        Task appSetIdInfo = new zzr(this.f61017a).getAppSetIdInfo();
        appSetIdInfo.getClass();
        try {
            String str = ((com.google.android.gms.appset.b) d.v(appSetIdInfo)).f20325a;
            str.getClass();
            return str;
        } catch (Exception e2) {
            w.d(String.valueOf(e2.getMessage()));
            return "";
        }
    }

    public final String c() {
        try {
            String appsFlyerUID = AppsFlyerLib.getInstance().getAppsFlyerUID(this.f61017a);
            return appsFlyerUID == null ? "" : appsFlyerUID;
        } catch (Exception e2) {
            w.i("ThirdPartySDKUtils", "Error getting AppsFlyer ID", e2);
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) {
        ThirdPartySDKUtils$getFirebaseId$1 thirdPartySDKUtils$getFirebaseId$1;
        if (continuationImpl instanceof ThirdPartySDKUtils$getFirebaseId$1) {
            thirdPartySDKUtils$getFirebaseId$1 = (ThirdPartySDKUtils$getFirebaseId$1) continuationImpl;
            int i2 = thirdPartySDKUtils$getFirebaseId$1.f61010c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                thirdPartySDKUtils$getFirebaseId$1.f61010c = i2 - Integer.MIN_VALUE;
            } else {
                thirdPartySDKUtils$getFirebaseId$1 = new ThirdPartySDKUtils$getFirebaseId$1(this, continuationImpl);
            }
        } else {
            thirdPartySDKUtils$getFirebaseId$1 = new ThirdPartySDKUtils$getFirebaseId$1(this, continuationImpl);
        }
        Object objA = thirdPartySDKUtils$getFirebaseId$1.f61009a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = thirdPartySDKUtils$getFirebaseId$1.f61010c;
        if (i3 == 0) {
            l.b(objA);
            thirdPartySDKUtils$getFirebaseId$1.f61010c = 1;
            objA = in.swiggy.android.nux.feature.home.helpers.a.f60592a.a(this.f61017a, thirdPartySDKUtils$getFirebaseId$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objA);
        }
        String str = (String) objA;
        return str == null ? "" : str;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(ContinuationImpl continuationImpl) {
        ThirdPartySDKUtils$storeLaunchHeaders$1 thirdPartySDKUtils$storeLaunchHeaders$1;
        String str;
        Application application;
        String str2;
        String str3;
        if (continuationImpl instanceof ThirdPartySDKUtils$storeLaunchHeaders$1) {
            thirdPartySDKUtils$storeLaunchHeaders$1 = (ThirdPartySDKUtils$storeLaunchHeaders$1) continuationImpl;
            int i2 = thirdPartySDKUtils$storeLaunchHeaders$1.f61014e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                thirdPartySDKUtils$storeLaunchHeaders$1.f61014e = i2 - Integer.MIN_VALUE;
            } else {
                thirdPartySDKUtils$storeLaunchHeaders$1 = new ThirdPartySDKUtils$storeLaunchHeaders$1(this, continuationImpl);
            }
        } else {
            thirdPartySDKUtils$storeLaunchHeaders$1 = new ThirdPartySDKUtils$storeLaunchHeaders$1(this, continuationImpl);
        }
        ThirdPartySDKUtils$storeLaunchHeaders$1 thirdPartySDKUtils$storeLaunchHeaders$2 = thirdPartySDKUtils$storeLaunchHeaders$1;
        Object objD = thirdPartySDKUtils$storeLaunchHeaders$2.f61012c;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = thirdPartySDKUtils$storeLaunchHeaders$2.f61014e;
        try {
            if (i3 == 0) {
                l.b(objD);
                thirdPartySDKUtils$storeLaunchHeaders$2.f61014e = 1;
                objD = d(thirdPartySDKUtils$storeLaunchHeaders$2);
                if (objD != obj) {
                }
                return obj;
            }
            if (i3 == 1) {
                l.b(objD);
            } else {
                if (i3 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                String str4 = thirdPartySDKUtils$storeLaunchHeaders$2.b;
                String str5 = thirdPartySDKUtils$storeLaunchHeaders$2.f61011a;
                l.b(objD);
                str2 = str5;
                str3 = str4;
            }
            String str6 = (String) objD;
            String strA = a();
            String strC = c();
            Object obj2 = this.b.get();
            obj2.getClass();
            str3.getClass();
            str2.getClass();
            str6.getClass();
            ((SharedPreferences) obj2).edit().putString("launch_headers", m.t().c(new in.swiggy.android.tejas.feature.launch.model.network.d(strC, str3, str2, str6, strA))).apply();
            return Unit.f87273a;
            String id = AdvertisingIdClient.getAdvertisingIdInfo(application).getId();
            if (id != null) {
                str = id;
            }
        } catch (Exception e2) {
            w.d(e2.getMessage());
        }
        String str7 = (String) objD;
        str = "";
        application = this.f61017a;
        application.getClass();
        thirdPartySDKUtils$storeLaunchHeaders$2.f61011a = str7;
        thirdPartySDKUtils$storeLaunchHeaders$2.b = str;
        thirdPartySDKUtils$storeLaunchHeaders$2.f61014e = 2;
        objD = b();
        if (objD != obj) {
            str2 = str7;
            str3 = str;
            String str8 = (String) objD;
            String strA2 = a();
            String strC2 = c();
            Object obj3 = this.b.get();
            obj3.getClass();
            str3.getClass();
            str2.getClass();
            str8.getClass();
            ((SharedPreferences) obj3).edit().putString("launch_headers", m.t().c(new in.swiggy.android.tejas.feature.launch.model.network.d(strC2, str3, str2, str8, strA2))).apply();
            return Unit.f87273a;
        }
        return obj;
    }
}
