package com.moengage.campaigns.core.internal.ulink;

import com.google.mlkit.genai.common.GenAiException;
import com.moengage.campaigns.core.internal.CampaignsCoreHandlerImpl;
import com.moengage.core.DataCenter;
import com.moengage.core.internal.m;
import com.moengage.core.internal.q;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23913a;

    public /* synthetic */ e(int i2) {
        this.f23913a = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object[] objArr = 0;
        switch (this.f23913a) {
            case 0:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler syncUniversalLinkClickData(): ";
            case 1:
                return DataCenter._init_$_anonymous_();
            case 2:
                return "Core_Properties addAttribute() : ";
            case 3:
                return "Core_Properties processObjectAttribute() : ";
            case 4:
                return "Core_CoreController registerProcessLifecycleObserver() : ";
            case 5:
                return "Core_CoreController addObserver() : avoiding callback registration";
            case 6:
                return "Core_CoreController addObserver() : observer already registered";
            case 7:
                return "Core_CoreController addObserver() : adding observer";
            case 8:
                return "Core_CoreController addObserver() : ";
            case 9:
                return "Core_CoreController registerProcessLifecycleObserver() : Moving to main thread to register.";
            case 10:
                return "Core_CoreController syncConfig() : ";
            case 11:
                return "Core_CoreController trackAppStatus() : ";
            case 12:
                return "Core_CoreController setUniqueId() : ";
            case 13:
                return "Core_CoreController registerActivityLifecycle() : ";
            case 14:
                return "Core_CoreController registerActivityLifecycle() : avoiding callback registration";
            case 15:
                return "Core_CoreController registerActivityLifecycle() : Observer registered";
            case 16:
                return "Core_CoreController registerActivityLifecycle() : Registering observer.";
            case 17:
                return "Core_MoECoreEvaluator isInteractiveEvent() : ";
            case 18:
                return "Unique Id cannot be empty. Not Accepted";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "Core_MoECoreEvaluator isValidUniqueId() : ";
            case 20:
                return new com.moengage.core.internal.repository.b();
            case 21:
                return new com.moengage.core.internal.storage.a();
            case 22:
                Set set = m.f24197a;
                return "Core_CouponCodeHandler showDialogIfRequired() : ";
            case 23:
                return "Core_SdkInstanceManager addInstanceIfPossible() Current Instance Count: " + q.b.size();
            case 24:
                StringBuilder sb = new StringBuilder("Core_SdkInstanceManager addInstanceIfPossible() Is default instance initialised? ");
                sb.append(q.f24491c != null);
                return sb.toString();
            case 25:
                return "Core_SdkInstanceManager addInstanceIfPossible() Is incoming instance default? true";
            case 26:
                Object obj = q.f24490a;
                return "Core_SdkInstanceManager addInstanceIfPossible() Ignoring instance max limit reached.";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "Core_AnalyticsParser trafficSourceToJson() : ";
            case 28:
                return "Core_AuthenticationHandler initialiseListeners(): Authorization is not enabled";
            default:
                try {
                    Object objNewInstance = CampaignsCoreHandlerImpl.class.newInstance();
                    if (objNewInstance instanceof CampaignsCoreHandlerImpl) {
                        return (CampaignsCoreHandlerImpl) objNewInstance;
                    }
                    return null;
                } catch (Throwable unused) {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(3, null, null, new com.moengage.core.internal.campaignscore.a(objArr == true ? 1 : 0), 6);
                    return null;
                }
        }
    }

    public /* synthetic */ e(Object obj, int i2) {
        this.f23913a = i2;
    }
}
