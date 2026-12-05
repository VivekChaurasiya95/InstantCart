package com.facebook.appevents;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.send.DataTransportCrashlyticsReportSender;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.internal.ConfigContainer;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.internal.ObjectConstructor;
import com.google.mlkit.genai.common.GenAiException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements com.facebook.internal.g, com.google.android.datatransport.h, LibraryVersionComponent.VersionExtractor, com.google.android.gms.tasks.e, com.google.android.datatransport.e, com.google.android.gms.tasks.c, com.google.android.gms.tasks.h, ObjectConstructor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16053a;

    public /* synthetic */ h(int i2) {
        this.f16053a = i2;
    }

    public static /* synthetic */ void c() throws RemoteException {
        throw new RemoteException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(int i2, int i3) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i2) + ((Object) " at index ") + i3);
    }

    public static /* synthetic */ void e(int i2, String str) {
        throw new IllegalStateException(str + i2);
    }

    public static /* synthetic */ void f(long j2) {
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + j2);
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void h(Object obj, String str, Object obj2) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    public static /* synthetic */ void i(String str, double d2) {
        throw new IllegalArgumentException(str + d2);
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override // com.google.android.datatransport.h
    public void a(Exception exc) {
    }

    @Override // com.google.android.datatransport.e, io.reactivex.functions.c
    public Object apply(Object obj) {
        return DataTransportCrashlyticsReportSender.lambda$static$0((CrashlyticsReport) obj);
    }

    @Override // com.facebook.internal.g
    public void b(boolean z) {
        switch (this.f16053a) {
            case 0:
                if (z) {
                    com.facebook.appevents.gps.pa.a.a();
                }
                break;
            case 1:
                if (z) {
                    com.facebook.appevents.gps.topics.a.a();
                }
                break;
            case 2:
                if (z) {
                    com.facebook.appevents.restrictivedatafilter.b bVar = com.facebook.appevents.restrictivedatafilter.b.f16214a;
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.restrictivedatafilter.b.class)) {
                        try {
                            com.facebook.appevents.restrictivedatafilter.b.b = true;
                            com.facebook.appevents.restrictivedatafilter.b.f16214a.b();
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.restrictivedatafilter.b.class);
                            return;
                        }
                        break;
                    }
                }
                break;
            case 3:
                if (z) {
                    com.facebook.appevents.ml.f.b();
                }
                break;
            case 4:
                if (z) {
                    com.facebook.appevents.eventdeactivation.b bVar2 = com.facebook.appevents.eventdeactivation.b.f16026a;
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.eventdeactivation.b.class)) {
                        try {
                            com.facebook.appevents.eventdeactivation.b.b = true;
                            com.facebook.appevents.eventdeactivation.b.f16026a.a();
                        } catch (Throwable th2) {
                            com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.eventdeactivation.b.class);
                            return;
                        }
                        break;
                    }
                }
                break;
            default:
                if (z) {
                    com.facebook.appevents.codeless.d dVar = com.facebook.appevents.codeless.d.f15975a;
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.codeless.d.class)) {
                        try {
                            com.facebook.appevents.codeless.d.f15979f.set(true);
                        } catch (Throwable th3) {
                            com.facebook.internal.instrument.crashshield.a.a(th3, com.facebook.appevents.codeless.d.class);
                            return;
                        }
                        break;
                    }
                } else {
                    com.facebook.appevents.codeless.d dVar2 = com.facebook.appevents.codeless.d.f15975a;
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.codeless.d.class)) {
                        try {
                            com.facebook.appevents.codeless.d.f15979f.set(false);
                        } catch (Throwable th4) {
                            com.facebook.internal.instrument.crashshield.a.a(th4, com.facebook.appevents.codeless.d.class);
                        }
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.google.gson.internal.ObjectConstructor
    public Object construct() {
        switch (this.f16053a) {
            case 24:
                return ConstructorConstructor.lambda$newMapConstructor$14();
            case 25:
                return ConstructorConstructor.lambda$newMapConstructor$15();
            case 26:
                return ConstructorConstructor.lambda$newMapConstructor$16();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return ConstructorConstructor.lambda$newMapConstructor$17();
            case 28:
                return ConstructorConstructor.lambda$newMapConstructor$18();
            default:
                return ConstructorConstructor.lambda$newCollectionConstructor$10();
        }
    }

    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public String extract(Object obj) {
        Context context = (Context) obj;
        switch (this.f16053a) {
            case 11:
                return FirebaseCommonRegistrar.lambda$getComponents$0(context);
            case 12:
                return FirebaseCommonRegistrar.lambda$getComponents$1(context);
            case 13:
                return FirebaseCommonRegistrar.lambda$getComponents$2(context);
            default:
                return FirebaseCommonRegistrar.lambda$getComponents$3(context);
        }
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        FirebaseCrashlytics.lambda$init$0(exc);
    }

    @Override // com.google.android.gms.tasks.h
    public Task then(Object obj) {
        switch (this.f16053a) {
            case 18:
                return FirebaseRemoteConfig.lambda$setDefaultsWithStringsMapAsync$7((ConfigContainer) obj);
            default:
                return FirebaseRemoteConfig.lambda$fetch$3((ConfigFetchHandler.FetchResponse) obj);
        }
    }

    @Override // com.google.android.gms.tasks.c
    public Object then(Task task) {
        return FcmBroadcastProcessor.lambda$bindToMessagingService$3(task);
    }
}
