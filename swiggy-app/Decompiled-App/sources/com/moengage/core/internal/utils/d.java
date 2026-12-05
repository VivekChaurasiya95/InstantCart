package com.moengage.core.internal.utils;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.webkit.WebView;
import androidx.compose.foundation.gestures.h;
import androidx.compose.foundation.text.v0;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p;
import androidx.core.app.a1;
import androidx.navigation.internal.i;
import com.moengage.android.Constants;
import com.moengage.campaigns.core.internal.CampaignsCoreHandlerImpl;
import com.moengage.core.internal.model.DeviceType;
import com.moengage.core.internal.push.PushManager;
import com.moengage.core.internal.push.base.PushBaseHandler;
import com.moengage.core.internal.push.fcm.FcmHandler;
import com.moengage.core.internal.push.pushamp.PushAmpHandler;
import com.moengage.core.internal.push.pushkit.PushKitHandler;
import com.moengage.core.internal.security.SecurityHandler;
import com.moengage.core.internal.storage.encrypted.EncryptedStorageHandler;
import com.moengage.core.model.environment.MoEngageEnvironment;
import com.moengage.sdk.debugger.internal.SDKDebuggerHandlerImpl;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final boolean a(Context context) {
        PackageInfo currentWebViewPackage;
        context.getClass();
        context.getClass();
        boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("android.software.webview");
        if (Build.VERSION.SDK_INT < 26) {
            return zHasSystemFeature;
        }
        if (zHasSystemFeature) {
            try {
                currentWebViewPackage = WebView.getCurrentWebViewPackage();
            } catch (Throwable unused) {
                currentWebViewPackage = null;
            }
            if (currentWebViewPackage != null) {
                return true;
            }
        }
        return false;
    }

    public static final Bundle b(Bundle bundle) {
        bundle.getClass();
        try {
            Bundle bundle2 = new Bundle();
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj != null) {
                    if (obj instanceof Integer) {
                        bundle2.putInt(str, ((Number) obj).intValue());
                    } else if (obj instanceof Boolean) {
                        bundle2.putBoolean(str, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof String) {
                        bundle2.putString(str, (String) obj);
                    } else if (obj instanceof Byte) {
                        bundle2.putByte(str, ((Number) obj).byteValue());
                    } else if (obj instanceof Character) {
                        bundle2.putChar(str, ((Character) obj).charValue());
                    } else if (obj instanceof Double) {
                        bundle2.putDouble(str, ((Number) obj).doubleValue());
                    } else if (obj instanceof Float) {
                        bundle2.putFloat(str, ((Number) obj).floatValue());
                    } else if (obj instanceof Long) {
                        bundle2.putLong(str, ((Number) obj).longValue());
                    } else if (obj instanceof Short) {
                        bundle2.putShort(str, ((Number) obj).shortValue());
                    }
                }
            }
            return bundle2;
        } catch (Throwable unused) {
            return new Bundle();
        }
    }

    public static final p c(Context context) {
        String str = "";
        context.getClass();
        int i2 = 0;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            String str2 = packageInfo.versionName;
            if (str2 == null) {
                str2 = "";
            }
            return new p(str2, packageInfo.versionCode);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.c(21), 4);
            return new p(str, i2);
        }
    }

    public static final DeviceType d(Context context) {
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback")) {
            return DeviceType.TV;
        }
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3 ? DeviceType.TABLET : DeviceType.MOBILE;
    }

    public static final String e(String str) {
        if (str == null || StringsKt.T(str) || !x.x(str, "tel:", false)) {
            return str == null ? "" : str;
        }
        String strEncode = Uri.encode(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX);
        strEncode.getClass();
        return x.t(str, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, strEncode, false);
    }

    public static final List f() {
        String str;
        List moduleInfo;
        List moduleInfo2;
        List moduleInfo3;
        List moduleInfo4;
        List moduleInfo5;
        List moduleInfo6;
        List moduleInfo7;
        List moduleInfo8;
        try {
            ListBuilder listBuilderB = z.b();
            try {
                Object obj = Constants.class.getField("SDK_VERSION_NAME").get(null);
                obj.getClass();
                str = (String) obj;
            } catch (Throwable unused) {
                str = null;
            }
            if (str != null) {
                listBuilderB.add(new com.moengage.core.internal.model.p("moe-android-sdk", str, false));
            }
            listBuilderB.add(new com.moengage.core.internal.model.p("core", "8.7.0", true));
            com.moengage.core.internal.cards.a.a();
            List list = EmptyList.f87280a;
            listBuilderB.addAll(list);
            if (com.moengage.core.internal.cards.ui.a.f24001a.getF87262a() != null) {
                throw new ClassCastException();
            }
            listBuilderB.addAll(list);
            EncryptedStorageHandler encryptedStorageHandler = com.moengage.core.internal.storage.encrypted.a.f24594a;
            if (encryptedStorageHandler == null || (moduleInfo = encryptedStorageHandler.getModuleInfo()) == null) {
                moduleInfo = list;
            }
            listBuilderB.addAll(moduleInfo);
            if (com.moengage.core.internal.location.a.f24171a.getF87262a() != null) {
                throw new ClassCastException();
            }
            listBuilderB.addAll(list);
            PushBaseHandler pushBaseHandler = PushManager.f24487a;
            ArrayList arrayList = new ArrayList();
            PushBaseHandler pushBaseHandler2 = PushManager.f24487a;
            if (pushBaseHandler2 != null && (moduleInfo8 = pushBaseHandler2.getModuleInfo()) != null) {
                arrayList.addAll(moduleInfo8);
            }
            PushKitHandler pushKitHandler = (PushKitHandler) PushManager.f24488c.getF87262a();
            if (pushKitHandler != null && (moduleInfo7 = pushKitHandler.getModuleInfo()) != null) {
                arrayList.addAll(moduleInfo7);
            }
            FcmHandler fcmHandler = PushManager.b;
            if (fcmHandler != null && (moduleInfo6 = fcmHandler.getModuleInfo()) != null) {
                arrayList.addAll(moduleInfo6);
            }
            listBuilderB.addAll(arrayList);
            int i2 = com.moengage.core.internal.inapp.a.f24128a;
            listBuilderB.addAll(list);
            int i3 = com.moengage.core.internal.inbox.a.f24129a;
            listBuilderB.addAll(list);
            if (com.moengage.core.internal.inbox.ui.a.f24130a.getF87262a() != null) {
                throw new ClassCastException();
            }
            listBuilderB.addAll(list);
            PushAmpHandler pushAmpHandler = com.moengage.core.internal.push.pushamp.a.f24489a;
            if (pushAmpHandler == null || (moduleInfo2 = pushAmpHandler.getModuleInfo()) == null) {
                moduleInfo2 = list;
            }
            listBuilderB.addAll(moduleInfo2);
            if (com.moengage.core.internal.rtt.a.f24562a.getF87262a() != null) {
                throw new ClassCastException();
            }
            listBuilderB.addAll(list);
            SDKDebuggerHandlerImpl sDKDebuggerHandlerImpl = (SDKDebuggerHandlerImpl) com.moengage.core.internal.debugger.b.f24072a.getF87262a();
            if (sDKDebuggerHandlerImpl == null || (moduleInfo3 = sDKDebuggerHandlerImpl.getModuleInfo()) == null) {
                moduleInfo3 = list;
            }
            listBuilderB.addAll(moduleInfo3);
            SecurityHandler securityHandlerC = com.moengage.core.internal.security.a.c();
            if (securityHandlerC == null || (moduleInfo4 = securityHandlerC.getModuleInfo()) == null) {
                moduleInfo4 = list;
            }
            listBuilderB.addAll(moduleInfo4);
            if (com.moengage.core.internal.triggerevaluator.a.f24602a.getF87262a() != null) {
                throw new ClassCastException();
            }
            listBuilderB.addAll(list);
            CampaignsCoreHandlerImpl campaignsCoreHandlerImpl = (CampaignsCoreHandlerImpl) com.moengage.core.internal.campaignscore.b.f23999a.getF87262a();
            if (campaignsCoreHandlerImpl != null && (moduleInfo5 = campaignsCoreHandlerImpl.getModuleInfo()) != null) {
                list = moduleInfo5;
            }
            listBuilderB.addAll(list);
            return z.a(listBuilderB);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.c(19), 4);
            return EmptyList.f87280a;
        }
    }

    public static PendingIntent g(Context context, int i2, Intent intent) {
        context.getClass();
        PendingIntent activity = PendingIntent.getActivity(context, i2, intent, 201326592);
        activity.getClass();
        return activity;
    }

    public static PendingIntent h(Context context, int i2, Intent intent) {
        context.getClass();
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i2, intent, 201326592);
        broadcast.getClass();
        return broadcast;
    }

    public static PendingIntent i(Context context, int i2, Intent intent) {
        context.getClass();
        PendingIntent service = PendingIntent.getService(context, i2, intent, 201326592);
        service.getClass();
        return service;
    }

    public static final com.moengage.core.model.f j(Context context) {
        Pair pair;
        context.getClass();
        if (context.getPackageManager().hasSystemFeature("android.software.leanback")) {
            pair = new Pair("TV", context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv") ? "FireOS" : "AndroidTV");
        } else {
            pair = new Pair("ANDROID", null);
        }
        return new com.moengage.core.model.f((String) pair.f87263a, (String) pair.b);
    }

    public static final String k() {
        StringBuilder sb = new StringBuilder();
        sb.append(System.currentTimeMillis());
        sb.append('-');
        sb.append(UUID.randomUUID());
        return sb.toString();
    }

    public static final int l() {
        try {
            return Constants.class.getField("SDK_VERSION").getInt(null);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static final String m(String str) {
        str.getClass();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            bytes.getClass();
            byte[] bArrDigest = messageDigest.digest(bytes);
            bArrDigest.getClass();
            return kotlin.collections.x.E(bArrDigest, "", new v0(25), 30);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new i(str, 10), 4);
            return str;
        }
    }

    public static final int n() {
        return (int) (System.nanoTime() % com.newrelic.agent.android.util.Constants.Network.MAX_PAYLOAD_SIZE);
    }

    public static final boolean o(Context context, String str) {
        context.getClass();
        try {
            return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.c(18), 4);
            return false;
        }
    }

    public static final boolean p(Context context) {
        context.getClass();
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    public static final boolean q() {
        try {
            return Intrinsics.e(Looper.myLooper(), Looper.getMainLooper());
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.c(20), 4);
            return false;
        }
    }

    public static final boolean r(Context context) {
        context.getClass();
        return new a1(context).b.areNotificationsEnabled();
    }

    public static final boolean s(MoEngageEnvironment moEngageEnvironment) {
        moEngageEnvironment.getClass();
        int i2 = c.f24606a[moEngageEnvironment.ordinal()];
        if (i2 == 1) {
            return true;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                return com.google.android.play.core.appupdate.b.f22620c;
            }
            androidx.work.impl.model.p.j();
        }
        return false;
    }

    public static final void t(Bundle bundle, String str) {
        Set<String> setKeySet;
        str.getClass();
        if (bundle == null || (setKeySet = bundle.keySet()) == null || setKeySet.isEmpty()) {
            return;
        }
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 15), 7);
        for (String str2 : setKeySet) {
            Object obj = bundle.get(str2);
            if (obj != null) {
                Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new h(8, str, str2, obj), 7);
            }
        }
        Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new com.moengage.campaigns.core.internal.utils.a(str, 16), 7);
    }

    public static final void u(com.moengage.core.internal.logger.g gVar, String str, Bundle bundle) {
        Set<String> setKeySet;
        gVar.getClass();
        str.getClass();
        if (bundle == null || (setKeySet = bundle.keySet()) == null || setKeySet.isEmpty()) {
            return;
        }
        com.moengage.core.internal.logger.g.a(gVar, 0, null, null, new i(str, 12), 7);
        for (String str2 : setKeySet) {
            Object obj = bundle.get(str2);
            if (obj != null) {
                com.moengage.core.internal.logger.g.a(gVar, 0, null, null, new androidx.compose.foundation.relocation.f(2, str, str2, obj), 7);
            }
        }
        com.moengage.core.internal.logger.g.a(gVar, 0, null, null, new i(str, 13), 7);
    }

    public static final void v(Function0 function0) {
        com.moengage.core.internal.system.a aVar = (com.moengage.core.internal.system.a) ((com.moengage.core.internal.system.b) com.moengage.core.internal.global.b.f24117c.getF87262a()).f24601a.getF87262a();
        b bVar = new b(0, function0);
        aVar.getClass();
        aVar.f24600a.post(new androidx.activity.d(17, bVar, aVar));
    }
}
