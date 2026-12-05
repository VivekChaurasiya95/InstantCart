package com.moengage.core.internal.campaignscore;

import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.logger.g;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23998a;

    public /* synthetic */ a(int i2) {
        this.f23998a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f23998a) {
            case 0:
                Lazy lazy = b.f23999a;
                return "Core_CampaignsCoreManager loadHandler() : CampaignsCore module not found";
            case 1:
                Lazy lazy2 = b.f23999a;
                return "Core_CampaignsCoreManager setup() : ";
            case 2:
                Lazy lazy3 = b.f23999a;
                return "Core_CampaignsCoreManager handleIntent() : ";
            case 3:
                try {
                    Class.forName("com.moengage.cards.core.internal.CardHandlerImpl").newInstance().getClass();
                    throw new ClassCastException();
                } catch (Throwable unused) {
                    Lazy lazy4 = g.f24176c;
                    com.moengage.firebase.a.q(3, null, null, new a(4), 6);
                    return null;
                }
            case 4:
                Lazy lazy5 = com.moengage.core.internal.cards.a.f24000a;
                return "Core_CardManager loadHandler() : Card module not found.";
            case 5:
                Lazy lazy6 = com.moengage.core.internal.cards.a.f24000a;
                return "Core_CardManager syncCampaignsIfRequired(): ";
            case 6:
                try {
                    Class.forName("com.moengage.cards.ui.internal.CardUIHandlerImpl").newInstance();
                    break;
                } catch (Throwable unused2) {
                    Lazy lazy7 = g.f24176c;
                    com.moengage.firebase.a.q(3, null, null, new a(7), 6);
                }
                return null;
            case 7:
                Lazy lazy8 = com.moengage.core.internal.cards.ui.a.f24001a;
                return "Core_CardUIManager loadHandler() : CardsUI module not found";
            case 8:
                return "Core_DataTrackingHandler trackInstall() : Install is already tracked will not be tracked again.";
            case 9:
                return "Core_DataUtils getDeviceInfo(): ";
            case 10:
                return "Core_DataUtils getDeviceInfo(): device info tracking disabled.";
            case 11:
                return "Core_DataUtils getDeviceInfo(): data tracking opted out";
            case 12:
                return "Core_DataUtils writeDataPointToStorage(): user state check failed";
            case 13:
                return "Core_PropertiesBuilder putAttrObject() ";
            case 14:
                return "Core_ScreenNameTrackingHelper trackScreenNames() : Tracking Screen Names ";
            case 15:
                return "getActivities() : ";
            case 16:
                return "Core_DeviceAddHandler initiateDeviceAdd() : ";
            case 17:
                return "Core_DeviceAddHandler initiateDeviceAdd() : App is disabled or Storage and API calls are disabled. Will not make device add call.";
            case 18:
                return "Core_DeviceAddHandler initiateDeviceAdd() : Sdk Instance is not initialised. Will not make device add call.";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "Core_DeviceAddHandler initiateDeviceAdd() : pending or Another request already in progress";
            case 20:
                return "Core_DeviceAddHandler initiateDeviceAdd() : Initiating device add call";
            case 21:
                return "Core_DeviceAddHandler processPendingRequestIfRequired() : User registration flow is not enabled. Will retry device add if required.";
            case 22:
                return "Core_DeviceAddHandler deviceAdd() : App Id not present, cannot make API request.";
            case 23:
                return "Core_DeviceAddHandler deviceAdd() : Account or SDK Disabled.";
            case 24:
                return "Core_DeviceAddHandler deviceAdd() : ";
            case 25:
                return "Core_DeviceAddHandler processPendingRequestIfRequired() : ";
            case 26:
                return "Core_DeviceAddHandler registerToken() : ";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "Core_DeviceAddHandler registerToken() : pending or Another request already in progress";
            case 28:
                return "Core_BatchHelper createBatchesForDataPoints() : Error writing batch";
            default:
                return "Core_BatchHelper createBatchesForDataPoints() : Error deleting data points";
        }
    }

    public /* synthetic */ a(Object obj, int i2) {
        this.f23998a = i2;
    }
}
