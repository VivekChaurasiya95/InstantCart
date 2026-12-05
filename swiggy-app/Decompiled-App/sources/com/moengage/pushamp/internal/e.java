package com.moengage.pushamp.internal;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.pushbase.push.PushMessageListener;
import com.moengage.richnotification.internal.RichNotificationHandlerImpl;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.apputils.r;
import in.swiggy.android.commons.utils.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.f0;
import kotlin.collections.x;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24631a;

    public /* synthetic */ e(int i2) {
        this.f24631a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        z = false;
        boolean z = false;
        switch (this.f24631a) {
            case 0:
                return "PushAmp_6.3.0_PushAmpController setup() : setting up Controller for instance";
            case 1:
                return "PushAmp_6.3.0_PushAmpModuleManager setupOnAppForeground() : Starting setup for Push Amp module";
            case 2:
                return "PushAmp_6.3.0_PushAmpStateObserver onStateChange(): ";
            case 3:
                return "PushAmp_6.3.0_PushAmpStateObserver onStateChange() : ";
            case 4:
                return "PushAmp_6.3.0_ApiManager fetchCampaignsFromServer() ";
            case 5:
                return "PushBase_9.5.0_MoEPushHelper onPushPermissionGranted() : Below Android 13, ignoring";
            case 6:
                return "PushBase_9.5.0_MoEPushHelper pushPermissionResponse() : ";
            case 7:
                return "PushBase_9.5.0_MoEPushHelper registerMessageListener() : Instance not initialised, cannot process further";
            case 8:
                com.moengage.pushbase.internal.repository.b bVar = new com.moengage.pushbase.internal.repository.b();
                bVar.f24717a = new PushMessageListener();
                return bVar;
            case 9:
                return "PushBase_9.5.0_PushHelper setUpNotificationChannels() : ";
            case 10:
                return "PushBase_9.5.0_PushBaseStateObserver onStateChange(): ";
            case 11:
                return "PushBase_9.5.0_PushBaseStateObserver onStateChange() : ";
            case 12:
                return "PushBase_9.5.0_PermissionHandler updateNotificationPermission() : ";
            case 13:
                return "PushBase_9.5.0_PermissionHandler updatePermissionStateIfRequired(): Updating state.";
            case 14:
                return "PushBase_9.5.0_PermissionHandler updatePermissionStateIfRequired() : ";
            case 15:
                return "PushBase_9.5.0_PermissionHandler onPermissionDenied() : ";
            case 16:
                return "PushBase_9.5.0_PermissionHandler updatePermissionStateAcrossInstances() : ";
            case 17:
                RichNotificationHandlerImpl richNotificationHandlerImpl = com.moengage.pushbase.internal.richnotification.a.f24722a;
                return "PushBase_9.5.0_RichNotificationManager loadHandler() : RichNotification module not found.";
            case 18:
                return "RichPush_6.4.1_RichNotificationObserver handleStateChange() : ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "RichPush_6.4.1_RichNotificationObserver onStateChange() : ";
            case 20:
                return "SDKDebugger_2.2.0DebuggerStateObserver onStateChange() : ";
            case 21:
                String str = CommonAppApplication.c0;
                return n.a(in.swiggy.android.commons.utils.f.b().R0().plus(in.swiggy.android.commons.utils.f.c()));
            case 22:
                int i2 = HomeActivity.r2;
                return Unit.f87273a;
            case 23:
                w1 w1VarD = n.d();
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                return n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
            case 24:
                r rVar = r.f30382a;
                return r.a("video/x-vnd.on2.vp9");
            case 25:
                r rVar2 = r.f30382a;
                return r.a("video/avc");
            case 26:
                try {
                    MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                    if (codecInfos == null) {
                        codecInfos = new MediaCodecInfo[0];
                    }
                    ArrayList arrayList = new ArrayList();
                    for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                        if (!mediaCodecInfo.isEncoder()) {
                            arrayList.add(mediaCodecInfo);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String[] supportedTypes = ((MediaCodecInfo) it.next()).getSupportedTypes();
                        supportedTypes.getClass();
                        f0.u(x.S(supportedTypes), arrayList2);
                    }
                    return CollectionsKt.I0(arrayList2);
                } catch (RuntimeException e2) {
                    w.i("MediaPlatformUtil", e2.getMessage(), e2);
                    return EmptySet.f87282a;
                }
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                Set<String> set = (Set) r.f30385e.getF87262a();
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    for (String str2 : set) {
                        str2.getClass();
                        if (StringsKt.K(str2, "vp9", false)) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 28:
                h1 h1VarD = in.swiggy.android.commons.utils.f.d();
                return n.a(com.airbnb.lottie.compose.a.u(h1VarD, h1VarD).plus(in.swiggy.android.commons.utils.f.b().R0()));
            default:
                Context context = in.swiggy.android.cappingsdk.periodic.module.a.b;
                if (context != null) {
                    return new in.swiggy.android.cappingsdk.periodic.data.a(context);
                }
                defpackage.e.f("Context must be initialized first");
                return null;
        }
    }

    public /* synthetic */ e(Object obj, int i2) {
        this.f24631a = i2;
    }
}
