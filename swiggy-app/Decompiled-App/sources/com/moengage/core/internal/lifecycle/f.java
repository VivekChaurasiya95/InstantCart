package com.moengage.core.internal.lifecycle;

import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.model.initialisation.InitialisationConfigSource;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.text.x;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24160a;

    public /* synthetic */ f(int i2) {
        this.f24160a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24160a) {
            case 0:
                return "Core_ApplicationLifecycleObserver onResume() : ";
            case 1:
                return "Core_ApplicationLifecycleObserver onCreate() : ";
            case 2:
                return "Core_ApplicationLifecycleObserver onStart() : ";
            case 3:
                return "Core_GlobalApplicationLifecycleHandler onCreate() : ";
            case 4:
                return "Core_GlobalApplicationLifecycleHandler onResume() : ";
            case 5:
                return "Core_GlobalApplicationLifecycleHandler onStart() : ";
            case 6:
                Set set = m.f24167a;
                return "Core_LifecycleManager initialiseObservers() : ";
            case 7:
                Set set2 = m.f24167a;
                return "Core_LifecycleManager addProcessLifecycleObserver() : ";
            case 8:
                Set set3 = m.f24167a;
                return "Core_LifecycleManager addProcessLifecycleObserver() : observer already added";
            case 9:
                Set set4 = m.f24167a;
                return "Core_LifecycleManager addProcessLifecycleObserver() : adding observer";
            case 10:
                Set set5 = m.f24167a;
                return "Core_LifecycleManager registerForApplicationLifecycle() : ";
            case 11:
                Set set6 = m.f24167a;
                return "Core_LifecycleManager onAppForeground() : Application in foreground.";
            case 12:
                Set set7 = m.f24167a;
                return "Core_LifecycleManager onAppForeground() : ";
            case 13:
                Set set8 = m.f24167a;
                return "Core_LifecycleManager onAppForeground() : Executing App foreground task";
            case 14:
                Set set9 = m.f24167a;
                return "Core_LifecycleManager onAppForeground() : Executed App foreground task";
            case 15:
                Set set10 = m.f24167a;
                return "Core_LifecycleManager registerForApplicationLifecycle() : posting on main thread";
            case 16:
                Set set11 = m.f24167a;
                return "Core_LifecycleManager registerActivityLifecycleObserver() : ";
            case 17:
                Set set12 = m.f24167a;
                return "Core_LifecycleManager registerActivityLifecycleObserver() : observer already registered";
            case 18:
                Set set13 = m.f24167a;
                return "Core_LifecycleManager registerActivityLifecycleObserver() : adding observer";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                try {
                    Class.forName("com.moengage.geofence.internal.GeofenceHandlerImpl").newInstance().getClass();
                    throw new ClassCastException();
                } catch (Throwable unused) {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(3, null, null, new f(20), 6);
                    return null;
                }
            case 20:
                Lazy lazy2 = com.moengage.core.internal.location.a.f24171a;
                return "Core_GeoManager loadHandler() :  Geofence module not found.";
            case 21:
                return new com.moengage.core.internal.logger.a();
            case 22:
                return EmptyList.f87280a;
            case 23:
                return EmptyList.f87280a;
            case 24:
                com.moengage.core.internal.logger.m mVar = com.moengage.core.internal.logger.m.f24194a;
                return "Core__RemoteLogManager setupLogger() : ";
            case 25:
                com.moengage.core.internal.logger.m mVar2 = com.moengage.core.internal.logger.m.f24194a;
                return "Core__RemoteLogManager setupSDKDebuggerLogger() : ";
            case 26:
                return com.moengage.core.internal.remoteconfig.d.a();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                String string = UUID.randomUUID().toString();
                string.getClass();
                String upperCase = x.t(string, "-", "", false).toUpperCase(Locale.ROOT);
                upperCase.getClass();
                return upperCase;
            case 28:
                return InitialisationConfigSource._init_$_anonymous_();
            default:
                LinkedHashMap linkedHashMap = com.moengage.core.internal.notifier.c.f24479a;
                return "Core_Notifier notifySdkInitialised() : ";
        }
    }
}
