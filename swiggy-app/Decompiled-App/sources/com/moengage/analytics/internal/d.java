package com.moengage.analytics.internal;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23845a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f23845a) {
            case 0:
                return "Core_SessionHandler updateSessionIfRequired() : No saved session, creating a new session.";
            case 1:
                return "Core_SessionHandler updateSessionIfRequired() : updating traffic source";
            case 2:
                return "Core_SessionHandler updateSessionIfRequired() : Cannot update existing session, will create new session if required.";
            case 3:
                return "Core_SessionHandler updateSessionIfRequired() : Previous session expired, creating a new one.";
            case 4:
                return "Core_SessionHandler updateSessionIfRequired() : Source changed, will create a new session";
            case 5:
                return "Core_SessionHandler updateUserSessionIfRequired() : ";
            case 6:
                return "Core_SessionHandler updateUserSessionIfRequired() : ";
            case 7:
                return "Core_SessionHandler onEventTracked() : Non interactive event, return";
            case 8:
                return "Core_SessionHandler onEventTracked() : User attribute tracked, return";
            case 9:
                return "Core_SessionHandler onEventTracked() : Source not processed yet, creating a new session.";
            case 10:
                return "Core_SessionHandler onEventTracked() : App is in foreground, return";
            case 11:
                return "Core_SessionHandler onEventTracked() : No existing session, creating new one.";
            case 12:
                return "Core_EventHandler shouldTrackEvent(): data tracking opted-out";
            case 13:
                return "Core_EventUtil getDataPointJson(): ";
            case 14:
                return "Core_EventUtil formatEventAttributesForEvaluation() : ";
            case 15:
                return "Core_EventUtil transformEventAttributesForEvaluationPackage() : ";
            case 16:
                return "CAMPAIGNS_CORE_1.4.0_CampaignsStateObserver onStateChange() : ";
            case 17:
                return "CAMPAIGNS_CORE_1.4.0_CampaignsCoreRepository getUniversalLinkClick(): 100";
            case 18:
                return "CAMPAIGNS_CORE_1.4.0_LocalRepositoryImpl getUniversalLinkClick(): ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "CAMPAIGNS_CORE_1.4.0_LocalRepositoryImpl getUniversalLinkClick(): cursor is null or empty";
            case 20:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler syncUniversalLinkClickData(): ";
            case 21:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler getUniversalLinkParams(): ";
            case 22:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler getUniversalLinkParams(): required param not available returning null";
            case 23:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler syncUniversalLinkClicksSynchronously(): syncing pending click data ";
            case 24:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler syncUniversalLinkClicksSynchronously(): ";
            case 25:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler handleIntent(): ";
            case 26:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler processIntent():";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler processIntent(): data tracking disabled";
            case 28:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler processIntent(): required param not available";
            default:
                return "CAMPAIGNS_CORE_1.4.0_UniversalLinkClickHandler processIntent(): ";
        }
    }
}
