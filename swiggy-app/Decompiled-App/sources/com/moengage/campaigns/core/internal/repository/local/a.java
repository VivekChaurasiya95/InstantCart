package com.moengage.campaigns.core.internal.repository.local;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23905a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f23905a) {
            case 0:
                return "CAMPAIGNS_CORE_1.4.0_LocalRepositoryImpl clearData(): ";
            case 1:
                return "CAMPAIGNS_CORE_1.4.0_LocalRepositoryImpl deleteUniversalLinkClicks(): ";
            case 2:
                return "CAMPAIGNS_CORE_1.4.0_ApiManager syncUniversalLinkClicks(): ";
            case 3:
                return "{CAMPAIGNS_CORE_1.4.0_}RemoteRepositoryImpl syncUniversalLinkClick(): ";
            case 4:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler onAppBackground(): ";
            case 5:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler onAppBackground(): ";
            case 6:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler scheduleRetry(): ";
            case 7:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler scheduleRetry(): scheduling retry not required in background";
            case 8:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler scheduleRetry(): ";
            case 9:
                return "CAMPAIGNS_CORE_1.4.0_Utils isTalkbackEnabled(): Error while checking screen reader status";
            case 10:
                return "Core_MoEAnalyticsHelper setUserAttribute() : ";
            case 11:
                return "Core_ComplianceHelper clearData() : ";
            case 12:
                return "Core_ComplianceHelper updateInstanceConfig() : ";
            case 13:
                return "Core_CoreController logoutUser() : ";
            case 14:
                return "Core_CoreController removeObserverCallbacks(): ";
            case 15:
                return "Core_CoreController unRegisterActivityLifecycle() : ";
            case 16:
                return "Core_CoreController unRegisterActivityLifecycle() : Observer not registered";
            case 17:
                return "Core_CoreController unRegisterActivityLifecycle() : unregistering observer.";
            case 18:
                return "Core_CoreController unRegisterActivityLifecycle(): ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "Core_CoreController removeProcessLifecycleObserver() : observer already removed";
            case 20:
                return "Core_CoreController removeProcessLifecycleObserver() : removing observer";
            case 21:
                return "Core_CoreController removeProcessLifecycleObserver(): ";
            case 22:
                return "Core_CoreController setUserAttribute() : ";
            case 23:
                return "Core_CoreInternalHelper initialiseSDKIfNotInitialised(): workspace id not available in payload";
            case 24:
                return "Core_CoreInternalHelper initialiseSDKIfNotInitialised(): SDK already initialised";
            case 25:
                return "Core_CoreInternalHelper initialiseSDKIfNotInitialised(): No workspace id configured in file";
            case 26:
                return "Core_CoreInternalHelper initialiseSDKIfNotInitialised(): ";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "Core_CoreInternalHelper getWorkspaceIdFromFile(): ";
            case 28:
                return "Core_LogoutHandler trackLogoutEvent() : ";
            default:
                return "Core_LogoutHandler notifyLogoutCompleteListener() : ";
        }
    }
}
