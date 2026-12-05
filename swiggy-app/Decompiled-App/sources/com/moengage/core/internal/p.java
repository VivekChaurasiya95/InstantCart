package com.moengage.core.internal;

import com.google.mlkit.genai.common.GenAiException;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24486a;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f24486a) {
            case 0:
                return "Core_SdkInstanceManager removeInstance(): Current Instance Count: " + q.b.size();
            case 1:
                return "Core_SdkInstanceManager removeInstance(): Updated Instance Count: " + q.b.size();
            case 2:
                Object obj = q.f24490a;
                return "Core_SdkInstanceManager removeInstance() : ";
            case 3:
                return "Core_AdIdHelper getAdvertisementInfo() : Google Play Services not found.";
            case 4:
                return "Core_AdIdHelper getAdvertisementInfo() : Google Play Services repairing.";
            case 5:
                return "Core_AdIdHelper getAdvertisementInfo() : ";
            case 6:
                return "Core_AuthenticationHandler onAppBackground() : ";
            case 7:
                return "Core_AuthenticationHandler onAuthenticationFailure() : hasInvalidated: false";
            case 8:
                return "Core_AuthenticationHandler notifyOnFailure() : ";
            case 9:
                return "Core_AuthenticationHandler onUserChange(): Authorization is not enabled";
            case 10:
                return "Core_AuthenticationHandler onUserChange(): Removing the cached token";
            case 11:
                return "Core_AuthenticationHandler onUserChange(): ";
            case 12:
                return "Core_AuthenticationHandler invalidateToken() : Current Token: null";
            case 13:
                return "Core_AuthenticationHandler invalidateToken(): Token/UserIdentifier mismatch, not invalidating the token";
            case 14:
                Lazy lazy = com.moengage.core.internal.campaignscore.b.f23999a;
                return "Core_CampaignsCoreManager migrateDatabase() : ";
            case 15:
                return "Core_DataTrackingHandler trackUpdate() : Update already tracked for this version. Will not track again";
            case 16:
                return "Core_PropertiesBuilder putAttrDate() ";
            case 17:
                return "Core_PropertiesBuilder putAttrLocation() ";
            case 18:
                return "Core_PropertiesBuilder putAttrDateEpoch() ";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "Core_ScreenNameTrackingHelper getWhiteListedScreenNames(): Filtering Screen Names";
            case 20:
                return "Core_ScreenNameTrackingHelper getWhiteListedScreenNames(): No Screen names will be tracked.";
            case 21:
                return "Core_DeviceAddHandler retryDeviceRegistrationIfRequired() : Device not registered yet. Will try to register device.";
            case 22:
                return "Core_DeviceAddHandler retryDeviceRegistrationIfRequired() : ";
            case 23:
                return "Core_DeviceAddHandler initiateDeviceAdd() : retrying device add.";
            case 24:
                return "Core_DeviceAddHandler registerGdprOptOut() : ";
            case 25:
                return "Core_DeviceAddHandler registerGdprOptOut() : Device Add is in progress, will send gdpr opt-out after current request completes.";
            case 26:
                return "Core_DeviceAddHandler registerGdprOptOut() : Initiating request to send GDPR opt out.";
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return "Core_DeviceAddHandler registerDevice() : Device add is already in progress, will not make another call.";
            case 28:
                return "Core_DeviceAddHandler registerDevice() : ";
            default:
                return "Core_ReportsHandler onSyncDataFail() : will not track retry count and reason for NETWORK_REQUEST_DISABLED_EXCEPTION_ERROR_CODE";
        }
    }

    public /* synthetic */ p(Object obj, int i2) {
        this.f24486a = i2;
    }
}
